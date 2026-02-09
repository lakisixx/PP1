// generated with ast extension for cup
// version 0.8
// 8/1/2026 15:24:20


package rs.ac.bg.etf.pp1.ast;

public class Terms extends Term {

    private Factor Factor;
    private FactorTerm FactorTerm;

    public Terms (Factor Factor, FactorTerm FactorTerm) {
        this.Factor=Factor;
        if(Factor!=null) Factor.setParent(this);
        this.FactorTerm=FactorTerm;
        if(FactorTerm!=null) FactorTerm.setParent(this);
    }

    public Factor getFactor() {
        return Factor;
    }

    public void setFactor(Factor Factor) {
        this.Factor=Factor;
    }

    public FactorTerm getFactorTerm() {
        return FactorTerm;
    }

    public void setFactorTerm(FactorTerm FactorTerm) {
        this.FactorTerm=FactorTerm;
    }

    public void accept(Visitor visitor) {
        visitor.visit(this);
    }

    public void childrenAccept(Visitor visitor) {
        if(Factor!=null) Factor.accept(visitor);
        if(FactorTerm!=null) FactorTerm.accept(visitor);
    }

    public void traverseTopDown(Visitor visitor) {
        accept(visitor);
        if(Factor!=null) Factor.traverseTopDown(visitor);
        if(FactorTerm!=null) FactorTerm.traverseTopDown(visitor);
    }

    public void traverseBottomUp(Visitor visitor) {
        if(Factor!=null) Factor.traverseBottomUp(visitor);
        if(FactorTerm!=null) FactorTerm.traverseBottomUp(visitor);
        accept(visitor);
    }

    public String toString(String tab) {
        StringBuffer buffer=new StringBuffer();
        buffer.append(tab);
        buffer.append("Terms(\n");

        if(Factor!=null)
            buffer.append(Factor.toString("  "+tab));
        else
            buffer.append(tab+"  null");
        buffer.append("\n");

        if(FactorTerm!=null)
            buffer.append(FactorTerm.toString("  "+tab));
        else
            buffer.append(tab+"  null");
        buffer.append("\n");

        buffer.append(tab);
        buffer.append(") [Terms]");
        return buffer.toString();
    }
}
