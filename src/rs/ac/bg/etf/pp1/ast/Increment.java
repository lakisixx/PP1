// generated with ast extension for cup
// version 0.8
// 9/1/2026 14:51:38


package rs.ac.bg.etf.pp1.ast;

public class Increment extends DesignatorType {

    public Increment () {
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
        buffer.append("Increment(\n");

        buffer.append(tab);
        buffer.append(") [Increment]");
        return buffer.toString();
    }
}
