// generated with ast extension for cup
// version 0.8
// 8/1/2026 15:24:19


package rs.ac.bg.etf.pp1.ast;

public class NoActPar extends ActPar {

    public NoActPar () {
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
        buffer.append("NoActPar(\n");

        buffer.append(tab);
        buffer.append(") [NoActPar]");
        return buffer.toString();
    }
}
