// generated with ast extension for cup
// version 0.8
// 18/1/2026 14:29:30


package rs.ac.bg.etf.pp1.ast;

public class EmptyDesStmt extends DesignatorStatement {

    public EmptyDesStmt () {
    }

    public void accept(Visitor visitor) {
        visitor.visit(this);
    }

    public void childrenAccept(Visitor visitor) {
    }

    public void traverseTopDown(Visitor visitor) {
        accept(visitor);
    }

    public void traverseBottomUp(Visitor visitor) {
        accept(visitor);
    }

    public String toString(String tab) {
        StringBuffer buffer=new StringBuffer();
        buffer.append(tab);
        buffer.append("EmptyDesStmt(\n");

        buffer.append(tab);
        buffer.append(") [EmptyDesStmt]");
        return buffer.toString();
    }
}
