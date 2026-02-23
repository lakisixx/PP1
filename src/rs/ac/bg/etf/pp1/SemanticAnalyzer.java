package rs.ac.bg.etf.pp1;


import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.Stack;

import org.apache.log4j.Logger;

import rs.ac.bg.etf.pp1.ast.*;
import rs.etf.pp1.symboltable.*;
import rs.etf.pp1.symboltable.concepts.*;

public class SemanticAnalyzer extends VisitorAdaptor {
	
	public SemanticAnalyzer() {
		Tab.init();
		boolType = new Struct(Struct.Bool);
		Obj boolObj = Tab.insert(Obj.Type, "bool", boolType);
		boolObj.setAdr(-1);
		boolObj.setLevel(-1);
	}
	
	int nVars = 0;
	List<Obj> concreteClasses = new ArrayList<>();
	List<String> abstractClasses = new ArrayList<>();
	
	public class VFTMethodEntry {
	    public Obj method;
	    public List<Obj> nameChars = new ArrayList<>();
	    public Obj terminator;
	    public Obj address;
	}

	public class VFTClassInfo {
	    public Obj classObj;
	    public List<VFTMethodEntry> methods = new ArrayList<>();
	    public Obj vftTerminator;
	}

	public List<VFTClassInfo> vftTableData = new ArrayList<>();
	
	private Struct currentType = null;
	private boolean errorDetected = false;
	Logger log = Logger.getLogger(getClass());
	private Obj currentProg;
	private int constN;
	private Struct constType;
	private Struct boolType;
	private Obj currentMethod = null;
	private Obj mainMethod = null;
	private Struct currentClass = Tab.noType;
	private Struct currentEnum = Tab.noType;
	private int currentEnumValue = 0;
	private HashMap<String,ArrayList<Obj>> abstractMethods = new HashMap<>();
	private String currentClassName = "";
	private String parentClassName = "";
	private Struct currentDesignatorStruct = Tab.noType;
	private Stack<Struct> helperForArray = new Stack<>();
	private Obj designatorMethod = null; 
	private List<Struct> paramList = new ArrayList<>();
	private Stack<Integer> breakStack = new Stack<>();
	private Stack<Integer> continueStack = new Stack<>(); 
	private Stack<List<Integer>> uniqueNumberInSwitch = new Stack<>();
	private boolean negativeTerm = false;
	private Obj currentDesignatorObj = Tab.noObj;
	private Obj classObjVT;
	
	public void report_error(String message, SyntaxNode info) {
		errorDetected = true;
		StringBuilder msg = new StringBuilder(message);
		int line = (info == null) ? 0: info.getLine();
		if(line != 0) {
			msg.append(" na liniji ").append(line);
		}
		log.error(msg.toString());
	}
	public boolean passed() {
		return !errorDetected;
	}
	
	public void report_info(String message, SyntaxNode info) {
		StringBuilder msg = new StringBuilder(message);
		int line = (info == null) ? 0: info.getLine();
		if(line != 0) {
			msg.append(" na liniji ").append(line);
		}
		log.info(msg.toString());
	}
	
	@Override
	public void visit(ProgName p) {
		currentProg = Tab.insert(Obj.Prog, p.getI1(), Tab.noType);
		Tab.openScope();
	}
	
	@Override
	public void visit(Program p) {
	    for (Obj cls : concreteClasses) {
	        VFTClassInfo classInfo = new VFTClassInfo();
	        classInfo.classObj = cls;
	        
	        Obj firstEntry = Tab.noObj;
	        for (Obj method : cls.getType().getMembers()) {
	            if (method.getKind() != Obj.Meth) continue;

	            VFTMethodEntry methodEntry = new VFTMethodEntry();
	            methodEntry.method = method;
	            for (int i = 0; i < method.getName().length(); i++) {
	                Obj charObj = Tab.insert(Obj.Var, cls.getName() + "_" + method.getName() + "_c" + i, Tab.charType);
	                methodEntry.nameChars.add(charObj);
	                if (firstEntry == Tab.noObj) firstEntry = charObj;
	            }
	            methodEntry.terminator = Tab.insert(Obj.Var, cls.getName() + "_" + method.getName() + "_term", Tab.intType);
	            methodEntry.address = Tab.insert(Obj.Var, cls.getName() + "_" + method.getName() + "_adr", Tab.intType);	            
	            classInfo.methods.add(methodEntry);
	        }

	        if (firstEntry != Tab.noObj) {
	            classInfo.vftTerminator = Tab.insert(Obj.Var, cls.getName() + "_VFT_end", Tab.intType);
	            cls.setAdr(firstEntry.getAdr());
	            vftTableData.add(classInfo);
	        }
	    }

	    Tab.chainLocalSymbols(currentProg);
	    nVars = Tab.currentScope.getnVars();
	    Tab.closeScope();

	    if (mainMethod == null) {
	        report_error("Nije definisana main metoda!", p);
	    }
	}
	
	//Constant declarations
	@Override
	public void visit(ConstDefine v) {
		Obj conObj = Tab.find(v.getI1());
		if(conObj != Tab.noObj) {
			report_error("Ime: "+v.getI1()+" vec postoji u datom opsegu!", v);
		}
		else {
			if(constType.assignableTo(currentType)) {
				conObj = Tab.insert(Obj.Con, v.getI1(), currentType);
				conObj.setAdr(constN);
			}
			else {
				report_error("Netacna dodela vrednosti konstanti: "+v.getI1(), v);
			}
		}
		
	}
	@Override
	public void visit(NumConstType n) {
		constN = n.getN1();
		constType = Tab.intType;
	}
	@Override
	public void visit(BoolConstType n) {
		constN = n.getB1();
		constType = boolType;
	}
	@Override
	public void visit(CharConstType n) {
		constN = n.getC1();
		constType = Tab.charType;
	}
	
	//Variable declarations
	@Override
	public void visit(ArrayDecl v) {
		Obj varObj = null;
		if(currentMethod == null && currentClass == Tab.noType) varObj = Tab.find(v.getVarName());
		else varObj = Tab.currentScope().findSymbol(v.getVarName());
		if(currentType.getKind()== Struct.Enum) currentType = Tab.intType;
		if(varObj == null || varObj == Tab.noObj){
			if(currentClass == Tab.noType) {
				varObj = Tab.insert(Obj.Var, v.getVarName(), new Struct(Struct.Array, currentType));
			}
			else{
				if(currentMethod != null) varObj = Tab.insert(Obj.Var, v.getVarName(), new Struct(Struct.Array, currentType));
				else varObj = Tab.insert(Obj.Fld, v.getVarName(), new Struct(Struct.Array, currentType));
				varObj.setLevel(2);
			}
		}
		else report_error("Ime: "+v.getVarName()+" vec postoji u datom opsegu!", v);
	}
	@Override
	public void visit(VariableDecl v) {
		Obj varObj = null;
		if(currentMethod == null && currentClass == Tab.noType) varObj = Tab.find(v.getVarName());
		else varObj = Tab.currentScope().findSymbol(v.getVarName());
		if(currentType.getKind()== Struct.Enum) currentType = Tab.intType;
		if(varObj == null || varObj == Tab.noObj){
			if(currentClass == Tab.noType) {
				varObj = Tab.insert(Obj.Var, v.getVarName(), currentType);
			}
			else {
				if(currentMethod != null) varObj = Tab.insert(Obj.Var, v.getVarName(), currentType);
				else varObj = Tab.insert(Obj.Fld, v.getVarName(), currentType);
				varObj.setLevel(2);
			}
		}
		else report_error("Ime: "+v.getVarName()+" vec postoji u datom opsegu!", v);
	}
	
	//Method declarations
	@Override
	public void visit(MethodName methodName) {
	    if(methodName.getI1().equalsIgnoreCase("main") && Tab.find("main") != Tab.noObj) {
	        report_error("Dvostruka definicija metode main!", methodName);
	    }
	    if(Tab.find(methodName.getI1()) != Tab.noObj){
	        report_error("Ime: "+methodName.getI1()+" vec postoji u datom opsegu!", methodName);
	        return;
	    }
	    if(methodName.getI1().equalsIgnoreCase("main") && currentType != Tab.noType)
	        report_error("Main metoda mora biti void!", methodName);
	    currentMethod = Tab.insert(Obj.Meth, methodName.getI1(), currentType);
	    methodName.obj = currentMethod;
	    Tab.openScope();
	    if(currentClass != Tab.noType) {
	        Obj thisObj = Tab.insert(Obj.Var, "this", currentClass);
	        thisObj.setLevel(2);
	        currentMethod.setFpPos(1);
	    } else {
	        currentMethod.setFpPos(0);
	    }

	    if(methodName.getI1().equalsIgnoreCase("main")) mainMethod = currentMethod;
	}
	//Formal parameters declarations
	@Override
	public void visit(FormArgItemVar v) {
	    if(currentMethod == mainMethod) {
	        report_error("Main metoda ne sme da ima formalne parametre!", v);
	        return;
	    }

	    Obj varObj = Tab.currentScope().findSymbol(v.getI2());
	    if(varObj != null) {
	        report_error("Ime: "+v.getI2()+" vec postoji u datom opsegu!", v);
	        return;
	    }
	    varObj = Tab.insert(Obj.Var, v.getI2(), currentType);
		currentMethod.setLevel(currentMethod.getLevel()+1);
	    if(currentClass != Tab.noType) varObj.setLevel(2);
	}
	@Override
	public void visit(FormArgItemArray v) {
	    if(currentMethod == mainMethod) {
	        report_error("Main metoda ne sme da ima formalne parametre!", v);
	        return;
	    }

	    Obj varObj = Tab.currentScope().findSymbol(v.getI2());
	    if(varObj != null) {
	        report_error("Ime: "+v.getI2()+" vec postoji u datom opsegu!", v);
	        return;
	    }
	    varObj = Tab.insert(Obj.Var, v.getI2(), new Struct(Struct.Array, currentType));
		currentMethod.setLevel(currentMethod.getLevel()+1);
	    if(currentClass != Tab.noType) varObj.setLevel(2);
	}
	
	private boolean methodsHaveSameSignature(Obj m1, Obj m2) {
	    if (!m1.getName().equals(m2.getName()) || m1.getType() != m2.getType()) return false;
	    
	    Iterator<Obj> p1 = m1.getLocalSymbols().iterator();
	    Iterator<Obj> p2 = m2.getLocalSymbols().iterator();
	    
	    while (p1.hasNext() && p2.hasNext()) {
	        Obj param1 = p1.next();
	        Obj param2 = p2.next();
	        if ((!param1.getName().equals("this") || !param2.getName().equals("this")) 
	            && param1.getType() != param2.getType()) return false;
	    }
	    
	    return p1.hasNext() == p2.hasNext();
	}
	
	@Override
	public void visit(MethodDec methodDecl) {	       
		Tab.chainLocalSymbols(currentMethod);
		Tab.closeScope();
    	if(abstractMethods.containsKey(currentClassName)) {
    		List<Obj> ls =  abstractMethods.get(currentClassName);
	    	for(Obj obj: ls) {
	    		if(obj.getName().equals(currentMethod.getName())) {
	    			if(methodsHaveSameSignature(obj, currentMethod)){
		    			abstractMethods.get(currentClassName).remove(obj);
		    			break;
	    			}
	    		}	 
	    	}
    	}
		currentMethod = null;
	}
	@Override
	public void visit(VoidMethod voidMethod) {
		currentType = Tab.noType;
	}
	
	//Class declarations
	@Override
	public void visit(ClassName className) {
		Obj classObj = Tab.find(className.getI1());
		if(classObj != Tab.noObj) {
			report_error("Ime: "+className.getI1()+" vec postoji u datom opsegu!", className);
		}
		else {
			currentClass = new Struct(Struct.Class);
			currentClassName = className.getI1();
			abstractMethods.put(currentClassName, new ArrayList<>());
			classObj = Tab.insert(Obj.Type, className.getI1(), currentClass);
			classObjVT = classObj;
			Tab.openScope();
			Obj vftFld = Tab.insert(Obj.Fld, "vft", Tab.intType);
			vftFld.setLevel(2);
		}
	}
	@Override
	public void visit(ClassItemDecl classItem) {
		Struct parentClass = currentClass.getElemType();
		if(!abstractMethods.get(currentClassName).isEmpty()) report_error("Nisu implementirane sve apstraktne metode! Ozanciti klasu apstraktnom ili implementirati!", classItem);
		if(parentClass !=Tab.noType) {
			for(Obj o: parentClass.getMembers()) {
				if(o.getKind() != Obj.Meth) continue;
				for(Obj o1: currentClass.getMembers()) {
					if(o1.getKind() != Obj.Meth) continue;
					if(methodsHaveSameSignature(o1, o))
						break;
				}
				Obj method = Tab.insert(Obj.Meth, o.getName(), o.getType());
				method.setLevel(o.getLevel());
				Tab.openScope();
				for(Obj params: o.getLocalSymbols()) {
					Struct m = params.getName().equals("this") ? currentClass : params.getType();
					Obj x = Tab.insert(params.getKind(), params.getName(), m);
					x.setLevel(params.getLevel());
					x.setFpPos(params.getFpPos());
				}
				Tab.chainLocalSymbols(method);
				Tab.closeScope();				
			}
		}
		Tab.chainLocalSymbols(currentClass);
		concreteClasses.add(classObjVT);
		Tab.closeScope();
		currentClass = Tab.noType;
		currentClassName = "";
	}
	//Extension
	@Override
	public void visit(Extends classExtension) {
		currentClass.setElementType(currentType);
		if(currentType.getKind() != Struct.Class) {
			report_error("Not possible to extend from non-class type", classExtension);
		}
		for(Obj obj: currentType.getMembers()) {
			if(obj.getKind() != Obj.Meth) {
				Obj fldObj = Tab.insert(obj.getKind(), obj.getName(), obj.getType());
				fldObj.setLevel(2);
			}
			else {
				if(abstractMethods.get(parentClassName).contains(obj)) abstractMethods.get(currentClassName).add(obj);
			}
		}
	}
	@Override
	public void visit(NoExtend classExtension) {
		currentClass.setElementType(Tab.noType);
	}
	
	
	//Abstract class declarations
	@Override
	public void visit(AbstractClassName name) {
		Obj classObj = Tab.find(name.getI1());
		if(classObj != Tab.noObj) {
			report_error("Ime: "+name.getI1()+" vec postoji u datom opsegu!", name);
		}
		else {
			currentClass = new Struct(Struct.Class);
			classObj = Tab.insert(Obj.Type, name.getI1(), currentClass);
			concreteClasses.add(classObj);
			currentClassName = name.getI1();
			abstractMethods.put(currentClassName, new ArrayList<>());
			abstractClasses.add(currentClassName);
			Tab.openScope();
			Obj vftFld = Tab.insert(Obj.Fld, "vft", Tab.intType);
			vftFld.setLevel(2);
		}
	}
	
	@Override
	public void visit(AbstractItemDecl abstractItem) {
		Struct parentClass = currentClass.getElemType();
		if(parentClass !=Tab.noType) {
			for(Obj o: parentClass.getMembers()) {
				if(o.getKind() != Obj.Meth) continue;
				for(Obj o1: currentClass.getMembers()) {
					if(o1.getKind() != Obj.Meth) continue;
					if(methodsHaveSameSignature(o1, o))
						break;
				}
				Obj method = Tab.insert(Obj.Meth, o.getName(), o.getType());
				method.setLevel(o.getLevel());
				Tab.openScope();
				for(Obj params: o.getLocalSymbols()) {
					Struct m = params.getName().equals("this") ? currentClass : params.getType();
					Obj x = Tab.insert(params.getKind(), params.getName(), m);
					x.setLevel(params.getLevel());
					x.setFpPos(params.getFpPos());
				}
				Tab.chainLocalSymbols(method);
				Tab.closeScope();				
			}
		}
		Tab.chainLocalSymbols(currentClass);
		Tab.closeScope();
		currentClass = Tab.noType;
		currentClassName = "";
	}
	
	//Abstract methods
	@Override
	public void visit(AbsMethodDec absmethod) {
		Tab.chainLocalSymbols(currentMethod);
		Tab.closeScope();
		abstractMethods.get(currentClassName).add(currentMethod);
		currentMethod = null;
	}
	
	//Enum declarations
	@Override
	public void visit(EnumName enumName) {
		Obj enumObj = Tab.find(enumName.getI1());
		if(enumObj != Tab.noObj) {
			report_error("Ime: "+enumName.getI1()+" vec postoji u datom opsegu!", enumName);
		}
		else {
			currentEnum = new Struct(Struct.Enum);
			currentEnumValue = 0;
			enumObj = Tab.insert(Obj.Type, enumName.getI1(), currentEnum);
			Tab.openScope();
		}
	}
	@Override
	public void visit(EnumNonAssignedItem enumItem) {
		Obj value = Tab.currentScope.findSymbol(enumItem.getI1());
		if(value != null) {
			report_error("Konstante enuma moraju da imaju razlicite nazive!", enumItem);
		}
		Obj enumObj = Tab.insert(Obj.Con, enumItem.getI1(), Tab.intType);
		enumObj.setAdr(currentEnumValue);
		currentEnumValue++;
	}
	@Override
	public void visit(EnumAssignedItem enumItem) {
		Obj value = Tab.currentScope.findSymbol(enumItem.getI1());
		if(value != null) {
			report_error("Konstante enuma moraju da imaju razlicite nazive!", enumItem);
		}
		Obj enumObj = Tab.insert(Obj.Con, enumItem.getI1(), Tab.intType);
		enumObj.setAdr(enumItem.getN2());
		currentEnumValue = enumItem.getN2()+1;
	}
	@Override
	public void visit(EnumDeclList enumDec) {
		Tab.chainLocalSymbols(currentEnum);
		Tab.closeScope();
		currentEnum = Tab.noType;
		currentEnumValue = 0;
	}
	
	//Determining type
	@Override
	public void visit(Type type) {
		Obj typeObj = Tab.find(type.getTypeName());
		if(typeObj == Tab.noObj) {
			report_error("Nepostojeci tip podatka: "+type.getTypeName(), type);
			currentType = Tab.noType;
		}
		else if(typeObj.getKind() != Obj.Type) {
			report_error("Neadekvatan tip podatka: "+type.getTypeName(), type);
		}
		else {
			currentType = typeObj.getType();
			parentClassName = type.getTypeName();
			type.struct = currentType;
		}
	}
	
	//Context
	
	//Factor
	@Override
	public void visit(CharFactor charFactor) {
		charFactor.struct = Tab.charType;
	}
	@Override
	public void visit(NumFactor numFactor) {
		numFactor.struct = Tab.intType;
	}
	@Override
	public void visit(BoolFactor numFactor) {
		numFactor.struct =	boolType;
	}
	@Override
	public void visit(DesignatorFactor d) {
		d.struct = currentDesignatorStruct;
	}
	@Override
	public void visit(DesignatorActionFactor d) {
		d.struct = d.getDesignatorObj().obj.getType();
	}
	@Override
	public void visit(CondTerm f) {
		f.struct = f.getConditionFactors().struct;
	}
	@Override
	public void visit(ExprFactor e) {
		e.struct = e.getExpr().struct;
	}
	@Override
	public void visit(NewFactorArray a) {
		if(!a.getExpr().struct.equals(Tab.intType)) {
			report_error("Izraz za velicinu niza mora biti tipa int!", a);
		}
		a.struct = new Struct(Struct.Array, currentType);
	}
	@Override
	public void visit(NewFactor n) {
		if(currentType.getKind() != Struct.Class) {
			report_error("Nije moguce instancirati tip koji nije klasa!", n);
		}
		if(abstractClasses.contains(n.getType().getTypeName())) {
			report_error("Nije moguce instancirati apstraktnu klasu!",n);
		}
		n.struct = currentType;
	}
	
	@Override
	public void visit(AddFactorTerm term) {
	    Struct left = term.getFactorTerm().struct;
	    Struct right = term.getFactor().struct;
	    if(left == right) {
	        term.struct = left;
	    } else {
	        term.struct = Tab.noType;
	        report_error("Greska! Tipovi se ne podudaraju!", term);
	    }
	}
	@Override
	public void visit(FactorTermItem term) {
		term.struct = term.getFactor().struct;
	}
	@Override
	public void visit(Terms term) {
		term.struct = term.getFactorTerm().struct;
	}
	@Override
	public void visit(TermListItem term) {
		if(term.getTermList().struct.equals(term.getTerm().struct)) {
			term.struct = term.getTerm().struct;
		}
		else{
			term.struct = Tab.noType;
			report_error("Greska! Tipovi se ne podudaraju!", term);
		}
	}
	@Override
	public void visit(TermItem termItem) {
		termItem.struct = termItem.getTerm().struct;
	}
	@Override
	public void visit(SimpleExpr s) {
		if(negativeTerm && !s.getTermList().struct.equals(Tab.intType)) {
			report_error("Izraz mora biti tipa int za unarni minus!", s);
		}
		s.struct = s.getTermList().struct;
		negativeTerm = false;
	}
	@Override
	public void visit(UnaryMinus m) {
		negativeTerm = true;
	}
	@Override
	public void visit(SimpleExpression simpleE) {
		simpleE.struct = simpleE.getSimpleExpr().struct;
	}
	@Override
	public void visit(SimpleExprRelop e) {
		if(!e.getSimpleExpr().struct.compatibleWith(e.getSimpleExpr1().struct)) {
			report_error("Nije moguce porediti tipove!", e);
		}
		e.struct = boolType;
	}
	@Override
	public void visit(CondFactList c) {
		if(c.getConditionFactors().struct.equals(c.getRelExpr().struct)) {
			c.struct = boolType;
		}
		else {
			c.struct = Tab.noType;
			report_error("Greska! Tipovi se ne podudaraju!", c);
		}
	}
	@Override
	public void visit(ConditionFact c) {
		c.struct = c.getRelExpr().struct;
	}
	@Override
	public void visit(CondTermsList c) {
		if(c.getCondTerm().struct.equals(c.getCondExp().struct)) {
			c.struct = boolType;
		}
		else {
			c.struct = Tab.noType;
			report_error("Greska! Tipovi se ne podudaraju!", c);
		}
	}
	@Override
	public void visit(Condition c) {
		c.struct = c.getCondExp().struct;;
	}
	@Override
	public void visit(ConditionTerm c) {
		c.struct = c.getCondTerm().struct;
	}
	@Override
	public void visit(ExpressionSimple e) {
		e.struct = e.getCondition().struct;
	}
	@Override
	public void visit(RelExpCondition e) {
		if(!e.getCondition().struct.equals(boolType)) {
			report_error("Uslov mora biti tipa bool!", e);
		}
		if(e.getExpr().struct != e.getExpr1().struct) {
			report_error("Izrazi u ternarnom operatoru moraju biti istog tipa!", e);
		}
		e.struct = e.getExpr().struct;
	}
	
	@Override
	public void visit(DesignatorIdent d) {
		Obj dObj = Tab.find(d.getI1());
		if(dObj == Tab.noObj) {
			if(currentClass != Tab.noType) {
				Struct parent = currentClass.getElemType();
				for(Obj o: parent.getMembers()) {
					if(o.getName().equals(d.getI1())) {
						d.obj = o;
						currentDesignatorStruct = o.getType();
						if(o.getKind() == Obj.Meth) designatorMethod = o;
						return;
					}
				}
			}
			report_error("Promenljiva nije deklarisana pre koriscena!", d);
			d.obj = Tab.noObj;
		}
		else {
			d.obj = dObj;
			if(dObj.getKind() == Obj.Meth) designatorMethod = dObj;
			currentDesignatorStruct = dObj.getType();
		}
	}
	@Override
	public void visit(DesignatorObj d) {
		d.obj = d.getDesignator().obj;
	}
	@Override
	public void visit(DesList l) {
		if(l.getDesItem().obj == Tab.noObj) {
			l.obj = l.getDesignator().obj;
		}
		else l.obj = l.getDesItem().obj;
	}
	@Override
	public void visit(DesIdentItem d) {
		if(currentDesignatorStruct.getKind() != Struct.Class && currentDesignatorStruct.getKind() != Struct.Enum) {
			report_error("Pokusavate da pristupite polju identifikatora koji nije tipa klase ili enuma!", d);
		}
		if(currentDesignatorStruct.getKind() == Struct.Class) {
			if(currentClass == Tab.noType) {
				for(Obj o: currentDesignatorStruct.getMembers()) {
					if(o.getName().equals(d.getI1())) {
						currentDesignatorStruct = o.getType();
						if(o.getKind() == Obj.Meth) designatorMethod = o;
						d.obj = o;
						return;
					}
				}
				report_error("Klase nema identifikator sa datim imenom!", d);
			}
			else {
				Obj sym = Tab.currentScope.getOuter().findSymbol(d.getI1());
				if(sym == null) {
					Struct parent = currentClass.getElemType();
					for(Obj o: parent.getMembers()) {
						if(o.getName().equals(d.getI1())) {
							d.obj = o;
							currentDesignatorStruct = o.getType();
							if(o.getKind() == Obj.Meth) designatorMethod = o;
							return;
						}
					}
					report_error("Klase nema identifikator sa datim imenom!", d);
				}
				else {
					if(sym.getKind()==Obj.Meth) designatorMethod = sym;
					currentDesignatorStruct = sym.getType();
					d.obj = sym;
				}
			}
		}
		else {
			for(Obj o: currentDesignatorStruct.getMembers()) {
				if(o.getName().equals(d.getI1())) {
					d.obj = o;
					currentDesignatorStruct = Tab.intType;
					return;
				}
			}
			report_error("Enum nema identifikator sa datim imenom!", d);
		}
	}
	@Override
	public void visit(DesLengthItem d) {
		if(currentDesignatorStruct.getKind() != Struct.Array) {
			report_error("Polje length moguce samo pozvati za nizove!", d);
		}
		d.obj = Tab.noObj;
		currentDesignatorStruct = Tab.intType;
	}
	@Override
	public void visit(DesArrayName d) {
	    Obj arrObj = Tab.find(d.getI1());
	    if(arrObj == Tab.noObj) {
	    	report_error("Promenljiva nije definisana!", d);
	    	d.obj = Tab.noObj;
	    }
	    else if(arrObj.getKind() != Obj.Var && arrObj.getType().getKind() != Struct.Array) {
	    	report_error("Promenljiva nije niz!", d);
	    	d.obj = Tab.noObj;
	    }
	    else d.obj = arrObj;
	}
	@Override
	public void visit(DesIdentArrayName d) {
		Obj arrObj = Tab.noObj;
		for(Obj o: currentDesignatorStruct.getMembers()) {
			if(o.getName().equals(d.getI1())) arrObj = o;
		}
	    if(arrObj == Tab.noObj) {
	    	report_error("Promenljiva nije definisana!", d);
	    	d.obj = Tab.noObj;
	    }
	    else if(arrObj.getKind() != Obj.Var && arrObj.getType().getKind() != Struct.Array) {
	    	report_error("Promenljiva nije niz!", d);
	    	d.obj = Tab.noObj;
	    }
	    else d.obj = arrObj;
	}
	@Override
	public void visit(DesArrayItem d) {
		Obj arrObj = d.getDesIdentArrayName().obj;
		if(arrObj == Tab.noObj) {
			d.obj = Tab.noObj;
		}
		else if(!d.getExpr().struct.equals(Tab.intType)) {
			report_error("Indeksiranje iskljucivo moguce sa int!", d);
			d.obj = Tab.noObj;
		}
		else {
			currentDesignatorStruct = arrObj.getType().getElemType();
			d.obj = new Obj(Obj.Elem, arrObj.getName()+"[$]", arrObj.getType().getElemType());
		}
	}
	@Override
	public void visit(DesignatorIdentArray d) {
		Obj arrObj = d.getDesArrayName().obj;
		if(arrObj == Tab.noObj) {
			d.obj = Tab.noObj;
		}
		else if(!d.getExpr().struct.equals(Tab.intType)) {
			report_error("Indeksiranje iskljucivo moguce sa int!", d);
			d.obj = Tab.noObj;
		}
		else {
			currentDesignatorStruct = arrObj.getType().getElemType();
			d.obj = new Obj(Obj.Elem, arrObj.getName()+"[$]", arrObj.getType().getElemType());
		}
	}
	
	@Override
	public void visit(DesignatorAssignment d) {
	    if(currentDesignatorStruct == null || d.getExpr().struct == null) {
	        report_error("Tip nije definisan!", d);
	    } else {
	        if(currentDesignatorStruct.getKind() == Struct.Enum) {
	        	if(d.getExpr().struct == currentDesignatorStruct || 
	        	           d.getExpr().struct == Tab.intType) {
	        	            return;
	        	 }
	        } else if(!d.getExpr().struct.assignableTo(currentDesignatorStruct)) {
	            report_error("Nije moguca dodela vrednosti!", d);
	        }
	    }
	}
	@Override
	public void visit(Designator d) {
		d.obj = currentDesignatorObj;
	}
	@Override
	public void visit(Increment inc) {
		if(currentDesignatorStruct.getKind() != Struct.Array && currentDesignatorStruct != Tab.intType) {
			report_error("Operacija inkrement dozvoljena iskljucivo za tipove int i nizove!", inc);
		}
	}
	@Override
	public void visit(Decrement dec) {
		if(currentDesignatorStruct.getKind() != Struct.Array && currentDesignatorStruct != Tab.intType) {
			report_error("Operacija inkrement dozvoljena iskljucivo za tipove int i nizove!", dec);
		}
	}
	@Override
	public void visit(Action a) {
		if(designatorMethod == null) {
			report_error("Nije dozvoljeno pozivati nesto sto nije metode ili funckija!", a);
		}
		designatorMethod = null;
	}
	@Override
	public void visit(CallWithNoParams n) {
		if (designatorMethod == null) {
		    report_error("Ovo nije poziv metode!", n);
		    return;
		}
		if(designatorMethod.getLevel() == 1) {
			for(Obj o: designatorMethod.getLocalSymbols()) {
				if(o.getName().equals("this")) return;
				else {
					report_error("Poziv metode ne odgovara potpisu!", n);
					return;
				}
			}
		}
		else if(designatorMethod.getLevel() == 0) return;
		report_error("Poziv metode ne odgovara potpisu!", n);
	}
	@Override
	public void visit(ActionParExpr a) {
		paramList.add(a.getExpr().struct);
	}
	@Override
	public void visit(AddActionPar a) {
		paramList.add(a.getExpr().struct);
	}
	@Override
	public void visit(ActionParameters a) {
		try {
			int i = 0;
			for(Obj o: designatorMethod.getLocalSymbols()) {
				if(o.getName().equals("this"))continue;
				if(i == designatorMethod.getLevel()) break;
				if(!o.getType().assignableTo(paramList.get(i))){
					report_error("Prosledjen pogresan tip parametra!", a);
					paramList.clear();
					return;
				}
				i++;
			}
		} catch(Exception e) {
			report_error("Ne odgovara broj argumenata!", a);
		}
		finally {
			paramList.clear();
		}
	}
	
	//Statement
	@Override
	public void visit(IfStmt s) {
		if(!s.getCondition().struct.equals(boolType)) {
			report_error("Uslov mora biti tipa bool!", s);
		}
	}
	@Override
	public void visit(RetVoidStmt s) {
		if(currentMethod == null) {
			report_error("Return ne sme biti pozvan van metode ili funckije!", s);
			return;
		}
		if(currentMethod.getType() != Tab.noType) {
			report_error("Ocekuje se izraz! Metoda nije void!", s);
		}
	}
	@Override
	public void visit(RetStmt s) {
		if(currentMethod == null) {
			report_error("Return ne sme biti pozvan van metode ili funckije!", s);
			return;
		}
		if(!currentMethod.getType().equals(s.getExpr().struct)) {
			report_error("Izraz u return naredbi se ne poklapa sa ocekivanom povratnom vrednoscu!", s);
		}
	}
	@Override
	public void visit(ForStart fS) {
		breakStack.push(fS.getLine());
		continueStack.push(fS.getLine());
	}
	@Override
	public void visit(SwitchStart fS) {
		uniqueNumberInSwitch.push(new ArrayList<>());
		breakStack.push(fS.getLine());
	}
	@Override
	public void visit(BreakStmt b) {
		if(breakStack.isEmpty()) {
			report_error("Break naredba napisana izvan for petlje ili switch-a!", b);
		}
	}
	@Override
	public void visit(ContinueStmt c) {
		if(continueStack.isEmpty()) {
			report_error("Continue naredba napisana izvan for petlje!", c);
		}
	}
	@Override
	public void visit(ReadStmt read) {
		Struct allowed = currentDesignatorStruct;
		if(!allowed.equals(Tab.intType) && !allowed.equals(Tab.charType) && !allowed.equals(boolType)) {
			report_error("Moguce iskljucivo citati podatke koji su tipa int, bool, char!", read);
		}
	}
	@Override
	public void visit(PrintStmt print) {
		Struct allowed = print.getExpr().struct;
		if(!allowed.equals(Tab.intType) && !allowed.equals(Tab.charType) && !allowed.equals(boolType)) {
			report_error("Moguce iskljucivo ispisati podatke koji su tipa int, bool, char!", print);
		}
	}
	@Override
	public void visit(SwitchStmt s) {
		if(!s.getExpr().struct.equals(Tab.intType)) {
			report_error("Izraz u switch naredbi mora biti tipa int!", s);
		}
		uniqueNumberInSwitch.pop();
		breakStack.pop();
	}
	@Override
	public void visit(CaseLabel c) {
		if(uniqueNumberInSwitch.peek().contains(c.getN1())) {
			report_error("Ne sme postojati vise case grana sa istom celobrojnom konstantom!", c);
		}
		uniqueNumberInSwitch.peek().add(c.getN1());
	}
	@Override
	public void visit(ForStmt f) {
		if(!f.getCondition().struct.equals(boolType)) {
			report_error("Uslov mora biti tipa bool!", f);
		}
		breakStack.pop();
		continueStack.pop();
	}
	
}
