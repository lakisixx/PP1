// generated with ast extension for cup
// version 0.8
// 8/1/2026 15:24:20


package rs.ac.bg.etf.pp1.ast;

public class NoTermItem extends TermList {

    public NoTermItem () {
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
        buffer.append("NoTermItem(\n");

        buffer.append(tab);
        buffer.append(") [NoTermItem]");
        return buffer.toString();
    }
}
