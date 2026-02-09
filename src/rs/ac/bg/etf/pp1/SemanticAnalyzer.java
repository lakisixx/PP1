package rs.ac.bg.etf.pp1;


import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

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
	
	private Struct currentType = null;
	private String currentIdent;
	private boolean errorDetected = false;
	int vardeclCount = 0;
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
	private List<String> abstractClasses = new ArrayList<>();
	private String parentClassName;
	
	public void report_error(String message, SyntaxNode info) {
		errorDetected = true;
		StringBuilder msg = new StringBuilder(message);
		int line = (info == null) ? 0: info.getLine();
		if(line != 0) {
			msg.append(" na liniji ").append(line);
		}
		log.error(msg.toString());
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
		Tab.chainLocalSymbols(currentProg);
		Tab.closeScope();
		if(mainMethod == null) {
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
		if(varObj == null || varObj == Tab.noObj){
			if(currentClass == Tab.noType) {
				varObj = Tab.insert(Obj.Var, v.getVarName(), new Struct(Struct.Array, currentType));
				if(currentMethod != null) varObj.setLevel(2);
			}
			else{
				varObj = Tab.insert(Obj.Fld, v.getVarName(), new Struct(Struct.Array, currentType));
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
		if(varObj == null || varObj == Tab.noObj){
			if(currentClass == Tab.noType) {
				varObj = Tab.insert(Obj.Var, v.getVarName(), currentType);
				if(currentMethod != null) varObj.setLevel(2);
			}
			else {
				varObj = Tab.insert(Obj.Fld, v.getVarName(), currentType);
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
	    if(currentClass != Tab.noType) currentMethod.setLevel(2);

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
			Tab.openScope();
		}
	}
	@Override
	public void visit(ClassItemDecl classItem) {
		Struct parentClass = currentClass.getElemType();
		if(!abstractMethods.get(currentClassName).isEmpty()) report_error("Nisu implementirane sve apstraktne metode! Ozanciti klasu apstraktnom ili implementirati!", classItem);
		Tab.chainLocalSymbols(currentClass);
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
			currentClassName = name.getI1();
			abstractMethods.put(currentClassName, new ArrayList<>());
			abstractClasses.add(currentClassName);
			Tab.openScope();
		}
	}
	
	@Override
	public void visit(AbstractItemDecl abstractItem) {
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
	/*@Override
	public void visit(SimpleExpr simpleExpr) {
		if(simpleExpr.getUnary() instanceof UnaryMinus) {
			if(simpleExpr.getTerm().struct != Tab.intType) {
				report_error("Unarni minus je dozvoljen iskljucivo za tip int!", simpleExpr);
			}
			simpleExpr.struct = simpleExpr.getTerm().struct;
		}
	}*/
	@Override
	public void visit(AddFactorTerm term) {
		if(term.getFactorTerm().struct == term.getFactor().struct) {
			term.struct = term.getFactorTerm().struct;
		}
		else{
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
		if(term.getTermList().struct == term.getTerm().struct) {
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
	public void visit(SimpleExpression simpleE) {
		simpleE.struct = simpleE.getSimpleExpr().struct;
	}
	@Override
	public void visit(SimpleExprRelop e) {
		e.struct = boolType;
	}
	@Override
	public void visit(CondFactList c) {
		if(c.getCondTerm().struct == c.getRelExpr().struct) {
			c.struct = c.getRelExpr().struct;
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
		if(c.getCondTerm().struct == c.getCondition().struct) {
			c.struct = c.getCondTerm().struct;
		}
		else {
			c.struct = Tab.noType;
			report_error("Greska! Tipovi se ne podudaraju!", c);
		}
	}
	@Override
	public void visit(ConditionTerm c) {
		c.struct = c.getCondTerm().struct;
	}
}
