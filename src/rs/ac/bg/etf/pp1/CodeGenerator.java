package rs.ac.bg.etf.pp1;

import rs.ac.bg.etf.pp1.ast.*;
import rs.etf.pp1.mj.runtime.Code;
import rs.etf.pp1.symboltable.Tab;
import rs.etf.pp1.symboltable.concepts.Obj;
import rs.etf.pp1.symboltable.concepts.Struct;

public class CodeGenerator extends VisitorAdaptor {
	private int mainPc;
	private boolean length = false;
	
	public int getMainPc() {
		return mainPc;
	}
	
	private Obj desObj = Tab.noObj;
	private static int fieldSize = 4;

	
	@Override
	public void visit(PrintStmt printStmt) {
		if(printStmt.getExpr().struct == Tab.intType) {
			Code.put(Code.print);
		}
		else {
			Code.put(Code.bprint);
		}
	}
	@Override
	public void visit(NumFactor number) {
		Obj con = Tab.insert(Obj.Con, "$", number.struct);
		con.setLevel(0);
		con.setAdr(number.getN1());
		Code.load(con);
	}
	
	@Override
	public void visit(CharFactor charF) {
		Obj con = Tab.insert(Obj.Con, "$", charF.struct);
		con.setLevel(0);
		con.setAdr(charF.getC1());
		Code.load(con);
	}
	@Override
	public void visit(BoolFactor b) {
		Obj con = Tab.insert(Obj.Con, "$", b.struct);
		con.setLevel(0);
		con.setAdr(b.getB1());
		Code.load(con);
	}
	
	@Override
	public void visit(MethodName methodName) {
		
		if("main".equalsIgnoreCase(methodName.getI1())) {
			mainPc = Code.pc;
		}
		methodName.obj.setAdr(Code.pc);
				
		Code.put(Code.enter);
		Code.put(methodName.obj.getLevel());
		Code.put(methodName.obj.getLocalSymbols().size());
		
	}
	
	@Override
	public void visit(DesArrayName d) {
		Code.load(d.obj);
	}
	@Override
	public void visit(DesIdentArrayName d) {
		Code.load(d.obj);
	}
	@Override
	public void visit(DesignatorFactor designatorFactor) {
		Code.load(designatorFactor.getDesignatorObj().obj);
		if(length) {
			length = false;
			Code.put(Code.arraylength);
		}
	}
	@Override
	public void visit(DesignatorIdent d) {
		if(!(d.getParent() instanceof DesignatorObj)) {
			Code.load(d.obj);
		}
	}
	@Override
	public void visit(DesLengthItem d) {
		length = true;
	}
	@Override
	public void visit(DesignatorAssignment a) {
		Code.store(a.getDesignatorObj().obj);
	}
	@Override
	public void visit(DesIdentItem d) {
		DesList parent = (DesList) d.getParent();
		if(parent.getParent() instanceof DesList) {
			Code.load(d.obj);
		}
	}
	@Override
	public void visit(DesignatorIdentArray d) {
		if(!(d.getParent() instanceof DesignatorObj)) {
			Code.load(d.obj);
		}
	}
	@Override
	public void visit(DesArrayItem d) {
		DesList parent = (DesList) d.getParent();
		if(parent.getParent() instanceof DesList) {
			Code.load(d.obj);
		}
	}
	@Override
	public void visit(TermItem s) {
		if(s.getUnary() instanceof UnaryMinus) {
			Code.put(Code.neg);
		}
	}
	
	@Override
	public void visit(Action a) {
		if(a.getDesignatorObj().obj == Tab.ordObj || a.getDesignatorObj().obj == Tab.chrObj) {
					
		}
		else{
			int offset = a.getDesignatorObj().obj.getAdr()-Code.pc;
			Code.put(Code.call);
			Code.put2(offset);
		}
		if(a.getDesignatorObj().obj.getType() != Tab.noType) {
			Code.put(Code.pop);
		}
	}
	
	@Override
	public void visit(DesignatorActionFactor a) {
		if(a.getDesignatorObj().obj == Tab.ordObj || a.getDesignatorObj().obj == Tab.chrObj) {
			
		}
		else{
			int offset = a.getDesignatorObj().obj.getAdr()-Code.pc;
			Code.put(Code.call);
			Code.put2(offset);
		}
	}
	
	
	@Override
	public void visit(Increment inc) {
		if(inc.getDesignatorObj().obj.getKind() == Obj.Elem) {
			Code.put(Code.dup2);
		}
		else if(inc.getDesignatorObj().obj.getKind() == Obj.Fld) {
			Code.put(Code.dup);
		}
		Code.load(inc.getDesignatorObj().obj);
		Code.loadConst(1);
		Code.put(Code.add);
		Code.store(inc.getDesignatorObj().obj);
	}
	@Override
	public void visit(Decrement dec) {
		if(dec.getDesignatorObj().obj.getKind() == Obj.Elem) {
			Code.put(Code.dup2);
		}
		else if(dec.getDesignatorObj().obj.getKind() == Obj.Fld) {
			Code.put(Code.dup);
		}
		Code.load(dec.getDesignatorObj().obj);
		Code.loadConst(1);
		Code.put(Code.sub);
		Code.store(dec.getDesignatorObj().obj);
	}
	
	@Override
	public void visit(MethodDec m) {
		Code.put(Code.exit);
		Code.put(Code.return_);
	}
	
	@Override
	public void visit(RetStmt ret) {
		Code.put(Code.exit);
		Code.put(Code.return_);
	}
	@Override
	public void visit(RetVoidStmt ret) {
		Code.put(Code.exit);
		Code.put(Code.return_);
	}
	@Override
	public void visit(TermListItem t) {
		if(t.getAddop() instanceof Plus) {
			Code.put(Code.add);
		}
		else if(t.getAddop() instanceof Minus) {
			Code.put(Code.sub);
		}
	}
	@Override
	public void visit(NewFactorArray n) {
		Code.put(Code.newarray);
		if(n.getType().struct == Tab.charType) {
			Code.put(0);
		}
		else {
			Code.put(1);
		}
	}
	@Override
	public void visit(NewFactor n) {
		Code.put(Code.new_);
		Struct s = n.getType().struct;
		Code.put2(s.getNumberOfFields() * fieldSize);
	}
	
	@Override
	public void visit(AddFactorTerm a) {
		if(a.getMulop() instanceof Mul) {
			Code.put(Code.mul);
		}
		else if(a.getMulop() instanceof Div) {
			Code.put(Code.div);
		}
		else if(a.getMulop() instanceof Mod) {
			Code.put(Code.rem);
		}
	}
	
	@Override
	public void visit(ReadStmt s) {
		if(s.getDesignator().obj.getType() == Tab.charType) {
			Code.put(Code.bread);
		}
		else {
			Code.put(Code.read);
		}
		Code.store(s.getDesignator().obj);
	}
	@Override
	public void visit(PrintNumConst p) {
		Code.loadConst(p.getN1());
	}
	@Override
	public void visit(NoNumPrint p) {
		Code.loadConst(2);
	}
}