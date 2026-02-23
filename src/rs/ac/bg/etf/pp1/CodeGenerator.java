package rs.ac.bg.etf.pp1;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Stack;

import rs.ac.bg.etf.pp1.SemanticAnalyzer.VFTClassInfo;
import rs.ac.bg.etf.pp1.SemanticAnalyzer.VFTMethodEntry;
import rs.ac.bg.etf.pp1.ast.*;
import rs.etf.pp1.mj.runtime.Code;
import rs.etf.pp1.symboltable.Tab;
import rs.etf.pp1.symboltable.concepts.Obj;
import rs.etf.pp1.symboltable.concepts.Scope;
import rs.etf.pp1.symboltable.concepts.Struct;

public class CodeGenerator extends VisitorAdaptor {
	private int mainPc;
	private boolean length = false;
	
	public int getMainPc() {
		return mainPc;
	}
	
	private static int fieldSize = 4;
	
	private List<VFTClassInfo> vftMetadata;
	private Stack<Integer> isVirtual = new Stack<>();

    public CodeGenerator(List<VFTClassInfo> vftMetadata) {
    	this.vftMetadata = vftMetadata;
    }

	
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
			for (VFTClassInfo cls : vftMetadata) {
			    for (VFTMethodEntry meth : cls.methods) {

			        String nameStr = meth.method.getName();

			        for (int i = 0; i < nameStr.length(); i++) {
			            Code.loadConst(nameStr.charAt(i));
			            Code.put(Code.putstatic);
			            Code.put2(meth.nameChars.get(i).getAdr());
			        }

			        Code.loadConst(-1);
			        Code.put(Code.putstatic);
			        Code.put2(meth.terminator.getAdr());

			        Code.loadConst(findEffectiveAddress(cls.classObj.getType(), meth.method.getName()));
			        Code.put(Code.putstatic);
			        Code.put2(meth.address.getAdr());
			    }
			    Code.loadConst(-2);
			    Code.put(Code.putstatic);
			    Code.put2(cls.vftTerminator.getAdr());
			}

		}
		methodName.obj.setAdr(Code.pc);
		Code.put(Code.enter);
		Code.put(methodName.obj.getLevel());
		Code.put(methodName.obj.getLocalSymbols().size());
		
	}
	public int findEffectiveAddress(Struct cls, String name) {
	    Obj meth = cls.getMembersTable().searchKey(name);
	    if (meth != null && meth.getKind() == Obj.Meth && meth.getAdr() != 0) {
	        return meth.getAdr();
	    }
	    if (cls.getElemType() != null) {
	        return findEffectiveAddress(cls.getElemType(), name);
	    }
	    return 0;
	}
	
	@Override
	public void visit(DesArrayName d) {
		Code.load(d.obj);
		if(!checkingCondition) return;
		expDepth++;
	}
	@Override
	public void visit(DesIdentArrayName d) {
		Code.load(d.obj);
		if(!checkingCondition) return;
		expDepth++;
	}
	@Override
	public void visit(DesignatorFactor designatorFactor) {
		if(length) {
			length = false;
			Code.put(Code.arraylength);
		}
		else {
			Code.load(designatorFactor.getDesignatorObj().obj);
		}
	}
	@Override
	public void visit(DesignatorIdent d) {
		if(!(d.getParent() instanceof DesignatorObj)&& !(d.getParent() instanceof ReadStmt)) {
			Code.load(d.obj);
		}
		if(d.getParent() instanceof DesignatorObj) {
			for(Obj o: d.obj.getLocalSymbols()) {
				if(o.getName().equals("this")) Code.put(Code.load_n+0);
				return;
			}
		}
		if(d.getParent() instanceof DesignatorObj) {
			if(d.obj.getKind() == Obj.Fld) Code.put(Code.load_n+0);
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
		if(!(d.getParent() instanceof DesignatorObj) && !(d.getParent() instanceof ReadStmt)) {
			Code.load(d.obj);
		}
		if(!checkingCondition) return;
		expDepth--;
	}
	@Override
	public void visit(DesArrayItem d) {
		DesList parent = (DesList) d.getParent();
		if(parent.getParent() instanceof DesList) {
			Code.load(d.obj);
		}
		if(!checkingCondition) return;
		expDepth--;
	}
	@Override
	public void visit(TermItem s) {
		if(s.getUnary() instanceof UnaryMinus) {
			Code.put(Code.neg);
		}
	}	
	
	@Override
	public void visit(VirtualCall v) {
		if(v.getParent() instanceof Action) {
			Action a = (Action) v.getParent();
			for(Obj o: a.getDesignatorObj().obj.getLocalSymbols()) {
				if(!o.getName().equals("this")) return;
				Code.put(Code.dup);
				isVirtual.push(1);
				return;
			}
		}
		else {
			DesignatorActionFactor a = (DesignatorActionFactor) v.getParent();
			for(Obj o: a.getDesignatorObj().obj.getLocalSymbols()) {
				if(!o.getName().equals("this")) return;
				Code.put(Code.dup);
				isVirtual.push(1);
				return;
			}
		}
	}
	@Override
	public void visit(Comma c) {
		if(isVirtual.empty()) return;
		Code.put(Code.dup_x1);
		Code.put(Code.pop);
	}
	@Override
	public void visit(ActionParameters a) {
		if(isVirtual.empty()) return;
		Code.put(Code.dup_x1);
		Code.put(Code.pop);
	}
	
	@Override
	public void visit(Action a) {
	    Obj methObj = a.getDesignatorObj().obj;

	    if (methObj == Tab.ordObj || methObj == Tab.chrObj) {
	        Code.put(Code.pop);
	        return;
	    }
	    if (!isVirtual.isEmpty()) {
	    	Code.put(Code.getfield);
            Code.put2(0);
	        Code.put(Code.invokevirtual);
	        String name = methObj.getName();
	        for (int i = 0; i < name.length(); i++) {
	            Code.put4(name.charAt(i));
	        }
	        Code.put4(-1);
	        isVirtual.pop();
	    } else {
	        int offset = methObj.getAdr() - Code.pc;
	        Code.put(Code.call);
	        Code.put2(offset);
	    }

	    if (methObj.getType() != Tab.noType) {
	        Code.put(Code.pop);
	    }
	}
	
	@Override
	public void visit(DesignatorActionFactor a) {
		Obj methObj = a.getDesignatorObj().obj;
	    
	    if (methObj == Tab.ordObj || methObj == Tab.chrObj) {
	        return;
	    }
	    for (Obj sym : methObj.getLocalSymbols()) {
	        if ("this".equals(sym.getName())) {
	            Code.put(Code.getfield);
	            Code.put2(0);
	            break;
	        }
	    }
	    
	    if (!isVirtual.isEmpty()) {
	    	Code.put(Code.invokevirtual);
	        String name = methObj.getName();
	        for (int i = 0; i < name.length(); i++) {
	            Code.put4(name.charAt(i));
	        }
	        Code.put4(-1);
	        isVirtual.pop();
	        
	    } else {
	        int offset = methObj.getAdr() - Code.pc;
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
		Code.put(Code.dup);
		int vftStaticAddr = -1;
	    for (VFTClassInfo info : vftMetadata) {
	        if (info.classObj.getType() == s) {
	            vftStaticAddr = info.classObj.getAdr();
	            break;
	        }
	    }
	    
	    Code.loadConst(vftStaticAddr);
	    Code.put(Code.putfield);
	    Code.put2(0);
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
		Code.loadConst(3);
	}
	//Jumps If, else
	
	private Stack<Integer> skipAnd = new Stack<>();
	private Stack<Integer> skipCondition = new Stack<>();
	private Stack<Integer> skipThen = new Stack<>();
	private Stack<Integer> skipElse = new Stack<>();
	private boolean checkingCondition = false;
	private int expDepth = 0;
	
	private int returnRelop(Relop rop) {
		if(rop instanceof Equals) return Code.eq;
		if(rop instanceof NotEqual) return Code.ne;
		if(rop instanceof Bigger) return Code.gt;
		if(rop instanceof Less) return Code.lt;
		if(rop instanceof BiggerOrEqual) return Code.ge;
		if(rop instanceof LessOrEqual) return Code.le;
		return 0;
	}
	@Override
	public void visit(IfConditionEnd i) {
		checkingCondition = false;
	}
	@Override
	public void visit(WithoutElse e) {
		Code.fixup(skipThen.pop());
	}
	@Override
	public void visit(Else e) {
		Code.putJump(0);
		skipElse.push( Code.pc -2);
		Code.fixup(skipThen.pop());
	}
	@Override
	public void visit(WithElse e) {
		Code.fixup(skipElse.pop());		
	}
	
	@Override
	public void visit(SimpleExpression s) {
		if(!checkingCondition) return;
		if(expDepth != 0) return;
		Code.loadConst(0);
		Code.putFalseJump(Code.ne, 0);
		skipAnd.push(Code.pc-2);
	}
	@Override
	public void visit(SimpleExprRelop s) {
		if(!checkingCondition) return;
		if(expDepth != 0) return;
		int code = returnRelop(s.getRelop());
		Code.putFalseJump(code, 0);
		skipAnd.push(Code.pc-2);
	}
	@Override
	public void visit(CondTerm ct) {
		if(!checkingCondition) return;
		Code.putJump(0);
		skipCondition.push(Code.pc-2);
		while(!skipAnd.empty()) {
			Code.fixup(skipAnd.pop());
		}
	}
	@Override
	public void visit(Condition c) {
		if(!checkingCondition) return;
		Code.putJump(0);
		skipThen.push(Code.pc-2);
		while(!skipCondition.empty()) {
			Code.fixup(skipCondition.pop());
		}
	}
	@Override
	public void visit(Dont d) {
		Condition c = (Condition) d.getParent();
		if(checkingCondition) return;
		if(c.getParent() instanceof ExpressionSimple) {
			checkingCondition = false;
		}
		else checkingCondition = true;
		if(c.getParent() instanceof ForStmt) {
			forConditionStack.push(Code.pc);
		}
		
	}
	@Override
	public void visit(TernaryTrue t) {
		checkingCondition = false;
	}
	@Override
	public void visit(TernaryFalse t) {
		Code.putJump(0);
		skipElse.push( Code.pc -2);
		Code.fixup(skipThen.pop());
	}
	@Override
	public void visit(RelExpCondition r) {
		Code.fixup(skipElse.pop());
	}
	
	// For
	private Stack<Integer> forConditionStack = new Stack<>();
	private Stack<Integer> forDesignatorStack = new Stack<>();
	private Stack<Integer> forStmtStack = new Stack<>();
	private Stack<Stack<Integer>> breakStack = new Stack<>();
	
	@Override
	public void visit(ForStart f) {
		breakStack.push(new Stack<>());
	}
	
	@Override
	public void visit(ForDes f) {
		checkingCondition = false;
		Code.putJump(0);
		forStmtStack.push(Code.pc-2);
		forDesignatorStack.push(Code.pc);
	}
	@Override
	public void visit(ForBody f) {
		Code.putJump(forConditionStack.pop());
		Code.fixup(forStmtStack.pop());
	}
	
	@Override
	public void visit(ForStmt f) {
		Code.putJump(forDesignatorStack.pop());
		Code.fixup(skipThen.pop());
		while (!breakStack.peek().isEmpty()) {
		    Code.fixup(breakStack.peek().pop());
		}
		breakStack.pop();
	}
	@Override
	public void visit(BreakStmt b) {
		Code.putJump(0);
		breakStack.peek().push(Code.pc-2);
	}
	@Override
	public void visit(ContinueStmt s) {
		if(!switchContinue.isEmpty()) Code.put(Code.pop);
		Code.putJump(forDesignatorStack.peek());
	}
	
	// Switch
	private Stack<Integer> nextCaseCheckStack = new Stack<>();
	private Stack<Integer> fallthroughJumpStack = new Stack<>();
	private Stack<Integer> switchContinue = new Stack<>();

	@Override
	public void visit(SwitchStart s) {
	    breakStack.push(new Stack<>());
	    nextCaseCheckStack.push(0); 
	    fallthroughJumpStack.push(0);
	    switchContinue.push(0);
	}

	@Override
	public void visit(CaseLabel c) {
	    int prevCheck = nextCaseCheckStack.pop();
	    if (prevCheck != 0) {
	        Code.fixup(prevCheck);
	    }
	    Code.put(Code.dup);
	    Code.loadConst(c.getN1());
	    Code.putFalseJump(Code.eq, 0);
	    nextCaseCheckStack.push(Code.pc - 2);
	    int prevFallthrough = fallthroughJumpStack.pop();
	    if (prevFallthrough != 0) {
	        Code.fixup(prevFallthrough);
	    }
	    fallthroughJumpStack.push(0); 
	}

	@Override
	public void visit(CaseStmt c) {
	    Code.putJump(0);
	    fallthroughJumpStack.pop();
	    fallthroughJumpStack.push(Code.pc-2);
	}

	@Override
	public void visit(SwitchStmt s) {
	    int lastCheck = nextCaseCheckStack.pop();
	    if (lastCheck != 0) Code.fixup(lastCheck);
	    int lastFallthrough = fallthroughJumpStack.pop();
	    if (lastFallthrough != 0) Code.fixup(lastFallthrough);
	    while (!breakStack.peek().isEmpty()) {
	        Code.fixup(breakStack.peek().pop());
	    }
	    Code.put(Code.pop);
	    breakStack.pop();
	}
	
}