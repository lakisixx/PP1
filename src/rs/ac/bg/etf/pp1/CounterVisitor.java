package rs.ac.bg.etf.pp1;

import rs.ac.bg.etf.pp1.ast.*;

public class CounterVisitor extends VisitorAdaptor {
	
	protected int count;
	public int getCount() {
		return count;
	}
	
	public static class FormParamCounter extends CounterVisitor{
		
		public void visit(FormParItem f) {
			count++;
		}
		public void visit(AddArg f) {
			count++;
		}
	}
	
	public static class VarCounter extends CounterVisitor{
			
		public void visit(VariableDecl f) {
			count++;
		}
		public void visit(ArrayDecl f) {
			count++;
		}
	}
}
