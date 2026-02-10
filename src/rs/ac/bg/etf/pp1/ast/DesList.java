// generated with ast extension for cup
// version 0.8
// 10/1/2026 18:52:14


package rs.ac.bg.etf.pp1.ast;

public class DesList extends Designator {

    private Designator Designator;
    private DesItem DesItem;

    public DesList (Designator Designator, DesItem DesItem) {
        this.Designator=Designator;
        if(Designator!=null) Designator.setParent(this);
        this.DesItem=DesItem;
        if(DesItem!=null) DesItem.setParent(this);
    }

    public Designator getDesignator() {
        return Designator;
    }

    public void setDesignator(Designator Designator) {
        this.Designator=Designator;
    }

    public DesItem getDesItem() {
        return DesItem;
    }

    public void setDesItem(DesItem DesItem) {
        this.DesItem=DesItem;
    }

    public void accept(Visitor visitor) {
        visitor.visit(this);
    }

    public void childrenAccept(Visitor visitor) {
        if(Designator!=null) Designator.accept(visitor);
        if(DesItem!=null) DesItem.accept(visitor);
    }

    public void traverseTopDown(Visitor visitor) {
        accept(visitor);
        if(Designator!=null) Designator.traverseTopDown(visitor);
        if(DesItem!=null) DesItem.traverseTopDown(visitor);
    }

    public void traverseBottomUp(Visitor visitor) {
        if(Designator!=null) Designator.traverseBottomUp(visitor);
        if(DesItem!=null) DesItem.traverseBottomUp(visitor);
        accept(visitor);
    }

    public String toString(String tab) {
        StringBuffer buffer=new StringBuffer();
        buffer.append(tab);
        buffer.append("DesList(\n");

        if(Designator!=null)
            buffer.append(Designator.toString("  "+tab));
        else
            buffer.append(tab+"  null");
        buffer.append("\n");

        if(DesItem!=null)
            buffer.append(DesItem.toString("  "+tab));
        else
            buffer.append(tab+"  null");
        buffer.append("\n");

        buffer.append(tab);
        buffer.append(") [DesList]");
        return buffer.toString();
    }
}
