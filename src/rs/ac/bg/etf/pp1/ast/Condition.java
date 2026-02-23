// generated with ast extension for cup
// version 0.8
// 23/1/2026 10:39:44


package rs.ac.bg.etf.pp1.ast;

public class Condition implements SyntaxNode {

    private SyntaxNode parent;
    private int line;
    public rs.etf.pp1.symboltable.concepts.Struct struct = null;

    private Dont Dont;
    private CondExp CondExp;

    public Condition (Dont Dont, CondExp CondExp) {
        this.Dont=Dont;
        if(Dont!=null) Dont.setParent(this);
        this.CondExp=CondExp;
        if(CondExp!=null) CondExp.setParent(this);
    }

    public Dont getDont() {
        return Dont;
    }

    public void setDont(Dont Dont) {
        this.Dont=Dont;
    }

    public CondExp getCondExp() {
        return CondExp;
    }

    public void setCondExp(CondExp CondExp) {
        this.CondExp=CondExp;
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
        if(Dont!=null) Dont.accept(visitor);
        if(CondExp!=null) CondExp.accept(visitor);
    }

    public void traverseTopDown(Visitor visitor) {
        accept(visitor);
        if(Dont!=null) Dont.traverseTopDown(visitor);
        if(CondExp!=null) CondExp.traverseTopDown(visitor);
    }

    public void traverseBottomUp(Visitor visitor) {
        if(Dont!=null) Dont.traverseBottomUp(visitor);
        if(CondExp!=null) CondExp.traverseBottomUp(visitor);
        accept(visitor);
    }

    public String toString(String tab) {
        StringBuffer buffer=new StringBuffer();
        buffer.append(tab);
        buffer.append("Condition(\n");

        if(Dont!=null)
            buffer.append(Dont.toString("  "+tab));
        else
            buffer.append(tab+"  null");
        buffer.append("\n");

        if(CondExp!=null)
            buffer.append(CondExp.toString("  "+tab));
        else
            buffer.append(tab+"  null");
        buffer.append("\n");

        buffer.append(tab);
        buffer.append(") [Condition]");
        return buffer.toString();
    }
}
