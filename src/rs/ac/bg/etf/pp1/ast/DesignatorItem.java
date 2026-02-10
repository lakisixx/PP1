// generated with ast extension for cup
// version 0.8
// 10/1/2026 11:10:45


package rs.ac.bg.etf.pp1.ast;

public class DesignatorItem extends DesignatorStatement {

    private Designator Designator;
    private DesignatorType DesignatorType;

    public DesignatorItem (Designator Designator, DesignatorType DesignatorType) {
        this.Designator=Designator;
        if(Designator!=null) Designator.setParent(this);
        this.DesignatorType=DesignatorType;
        if(DesignatorType!=null) DesignatorType.setParent(this);
    }

    public Designator getDesignator() {
        return Designator;
    }

    public void setDesignator(Designator Designator) {
        this.Designator=Designator;
    }

    public DesignatorType getDesignatorType() {
        return DesignatorType;
    }

    public void setDesignatorType(DesignatorType DesignatorType) {
        this.DesignatorType=DesignatorType;
    }

    public void accept(Visitor visitor) {
        visitor.visit(this);
    }

    public void childrenAccept(Visitor visitor) {
        if(Designator!=null) Designator.accept(visitor);
        if(DesignatorType!=null) DesignatorType.accept(visitor);
    }

    public void traverseTopDown(Visitor visitor) {
        accept(visitor);
        if(Designator!=null) Designator.traverseTopDown(visitor);
        if(DesignatorType!=null) DesignatorType.traverseTopDown(visitor);
    }

    public void traverseBottomUp(Visitor visitor) {
        if(Designator!=null) Designator.traverseBottomUp(visitor);
        if(DesignatorType!=null) DesignatorType.traverseBottomUp(visitor);
        accept(visitor);
    }

    public String toString(String tab) {
        StringBuffer buffer=new StringBuffer();
        buffer.append(tab);
        buffer.append("DesignatorItem(\n");

        if(Designator!=null)
            buffer.append(Designator.toString("  "+tab));
        else
            buffer.append(tab+"  null");
        buffer.append("\n");

        if(DesignatorType!=null)
            buffer.append(DesignatorType.toString("  "+tab));
        else
            buffer.append(tab+"  null");
        buffer.append("\n");

        buffer.append(tab);
        buffer.append(") [DesignatorItem]");
        return buffer.toString();
    }
}
