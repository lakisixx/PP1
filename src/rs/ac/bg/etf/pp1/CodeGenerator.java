package rs.ac.bg.etf.pp1;

import rs.ac.bg.etf.pp1.ast.*;
import rs.etf.pp1.mj.runtime.Code;
import rs.etf.pp1.symboltable.Tab;
import rs.etf.pp1.symboltable.concepts.Obj;

public class CodeGenerator extends VisitorAdaptor {
	private int mainPc;
	
	public int getMainPc() {
		return mainPc;
	}
	
	@Override
	public void visit(PrintStmt printStmt) {
		if(printStmt.getExpr().struct == Tab.intType) {
			Code.loadConst(5);
			Code.put(Code.print);
		}
		else {
			Code.loadConst(1);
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
	public void visit(MethodName methodName) {
		
		if("main".equalsIgnoreCase(methodName.getI1())) {
			mainPc = Code.pc;
		}
		methodName.obj.setAdr(Code.pc);
		
		int argumentCounter = methodName.obj.getLevel();
		int varCounter = methodName.obj.getLocalSymbols().size()-argumentCounter;
		
		Code.put(Code.enter);
		Code.put(argumentCounter);
		Code.put(argumentCounter+varCounter);
		
	}
	
	@Override
	public void visit(MethodDec m) {
		Code.put(Code.exit);
		Code.put(Code.return_);
	}
	@Override
	public void visit(DesignatorObj d) {
		if(d.getParent() instanceof DesignatorFactor) {
			Code.load(d.obj);
		}
		else if(d.getParent() instanceof DesignatorActionFactor) {
			
		}
		else Code.store(d.obj);
	}
}
