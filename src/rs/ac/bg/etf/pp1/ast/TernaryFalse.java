// generated with ast extension for cup
// version 0.8
// 20/1/2026 13:55:20


package rs.ac.bg.etf.pp1.ast;

public class TernaryFalse implements SyntaxNode {

    private SyntaxNode parent;
    private int line;
    public TernaryFalse () {
    }

    public SyntaxNode getParent() {
        return parent;
    }

    public void setParent(SyntaxNode parent) {
        this.parent=parent;
    }

    public int getLine() {
        return line;
    }

    public void setLine(int line) {
        this.line=line;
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
        buffer.append("TernaryFalse(\n");

        buffer.append(tab);
        buffer.append(") [TernaryFalse]");
        return buffer.toString();
    }
}
