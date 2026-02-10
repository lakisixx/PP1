// generated with ast extension for cup
// version 0.8
// 10/1/2026 18:52:14


package rs.ac.bg.etf.pp1.ast;

public class AddFactorTerm extends FactorTerm {

    private FactorTerm FactorTerm;
    private Mulop Mulop;
    private Factor Factor;

    public AddFactorTerm (FactorTerm FactorTerm, Mulop Mulop, Factor Factor) {
        this.FactorTerm=FactorTerm;
        if(FactorTerm!=null) FactorTerm.setParent(this);
        this.Mulop=Mulop;
        if(Mulop!=null) Mulop.setParent(this);
        this.Factor=Factor;
        if(Factor!=null) Factor.setParent(this);
    }

    public FactorTerm getFactorTerm() {
        return FactorTerm;
    }

    public void setFactorTerm(FactorTerm FactorTerm) {
        this.FactorTerm=FactorTerm;
    }

    public Mulop getMulop() {
        return Mulop;
    }

    public void setMulop(Mulop Mulop) {
        this.Mulop=Mulop;
    }

    public Factor getFactor() {
        return Factor;
    }

    public void setFactor(Factor Factor) {
        this.Factor=Factor;
    }

    public void accept(Visitor visitor) {
        visitor.visit(this);
    }

    public void childrenAccept(Visitor visitor) {
        if(FactorTerm!=null) FactorTerm.accept(visitor);
        if(Mulop!=null) Mulop.accept(visitor);
        if(Factor!=null) Factor.accept(visitor);
    }

    public void traverseTopDown(Visitor visitor) {
        accept(visitor);
        if(FactorTerm!=null) FactorTerm.traverseTopDown(visitor);
        if(Mulop!=null) Mulop.traverseTopDown(visitor);
        if(Factor!=null) Factor.traverseTopDown(visitor);
    }

    public void traverseBottomUp(Visitor visitor) {
        if(FactorTerm!=null) FactorTerm.traverseBottomUp(visitor);
        if(Mulop!=null) Mulop.traverseBottomUp(visitor);
        if(Factor!=null) Factor.traverseBottomUp(visitor);
        accept(visitor);
    }

    public String toString(String tab) {
        StringBuffer buffer=new StringBuffer();
        buffer.append(tab);
        buffer.append("AddFactorTerm(\n");

        if(FactorTerm!=null)
            buffer.append(FactorTerm.toString("  "+tab));
        else
            buffer.append(tab+"  null");
        buffer.append("\n");

        if(Mulop!=null)
            buffer.append(Mulop.toString("  "+tab));
        else
            buffer.append(tab+"  null");
        buffer.append("\n");

        if(Factor!=null)
            buffer.append(Factor.toString("  "+tab));
        else
            buffer.append(tab+"  null");
        buffer.append("\n");

        buffer.append(tab);
        buffer.append(") [AddFactorTerm]");
        return buffer.toString();
    }
}
