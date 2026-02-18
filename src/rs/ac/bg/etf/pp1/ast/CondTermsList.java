// generated with ast extension for cup
// version 0.8
// 18/1/2026 14:29:30


package rs.ac.bg.etf.pp1.ast;

public class CondTermsList extends CondExp {

    private CondExp CondExp;
    private CondTerm CondTerm;

    public CondTermsList (CondExp CondExp, CondTerm CondTerm) {
        this.CondExp=CondExp;
        if(CondExp!=null) CondExp.setParent(this);
        this.CondTerm=CondTerm;
        if(CondTerm!=null) CondTerm.setParent(this);
    }

    public CondExp getCondExp() {
        return CondExp;
    }

    public void setCondExp(CondExp CondExp) {
        this.CondExp=CondExp;
    }

    public CondTerm getCondTerm() {
        return CondTerm;
    }

    public void setCondTerm(CondTerm CondTerm) {
        this.CondTerm=CondTerm;
    }

    public void accept(Visitor visitor) {
        visitor.visit(this);
    }

    public void childrenAccept(Visitor visitor) {
        if(CondExp!=null) CondExp.accept(visitor);
        if(CondTerm!=null) CondTerm.accept(visitor);
    }

    public void traverseTopDown(Visitor visitor) {
        accept(visitor);
        if(CondExp!=null) CondExp.traverseTopDown(visitor);
        if(CondTerm!=null) CondTerm.traverseTopDown(visitor);
    }

    public void traverseBottomUp(Visitor visitor) {
        if(CondExp!=null) CondExp.traverseBottomUp(visitor);
        if(CondTerm!=null) CondTerm.traverseBottomUp(visitor);
        accept(visitor);
    }

    public String toString(String tab) {
        StringBuffer buffer=new StringBuffer();
        buffer.append(tab);
        buffer.append("CondTermsList(\n");

        if(CondExp!=null)
            buffer.append(CondExp.toString("  "+tab));
        else
            buffer.append(tab+"  null");
        buffer.append("\n");

        if(CondTerm!=null)
            buffer.append(CondTerm.toString("  "+tab));
        else
            buffer.append(tab+"  null");
        buffer.append("\n");

        buffer.append(tab);
        buffer.append(") [CondTermsList]");
        return buffer.toString();
    }
}
