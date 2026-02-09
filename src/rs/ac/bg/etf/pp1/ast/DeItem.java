// generated with ast extension for cup
// version 0.8
// 8/1/2026 15:24:20


package rs.ac.bg.etf.pp1.ast;

public class DeItem extends DesList {

    private DesList DesList;
    private DesItem DesItem;

    public DeItem (DesList DesList, DesItem DesItem) {
        this.DesList=DesList;
        if(DesList!=null) DesList.setParent(this);
        this.DesItem=DesItem;
        if(DesItem!=null) DesItem.setParent(this);
    }

    public DesList getDesList() {
        return DesList;
    }

    public void setDesList(DesList DesList) {
        this.DesList=DesList;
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
        if(DesList!=null) DesList.accept(visitor);
        if(DesItem!=null) DesItem.accept(visitor);
    }

    public void traverseTopDown(Visitor visitor) {
        accept(visitor);
        if(DesList!=null) DesList.traverseTopDown(visitor);
        if(DesItem!=null) DesItem.traverseTopDown(visitor);
    }

    public void traverseBottomUp(Visitor visitor) {
        if(DesList!=null) DesList.traverseBottomUp(visitor);
        if(DesItem!=null) DesItem.traverseBottomUp(visitor);
        accept(visitor);
    }

    public String toString(String tab) {
        StringBuffer buffer=new StringBuffer();
        buffer.append(tab);
        buffer.append("DeItem(\n");

        if(DesList!=null)
            buffer.append(DesList.toString("  "+tab));
        else
            buffer.append(tab+"  null");
        buffer.append("\n");

        if(DesItem!=null)
            buffer.append(DesItem.toString("  "+tab));
        else
            buffer.append(tab+"  null");
        buffer.append("\n");

        buffer.append(tab);
        buffer.append(") [DeItem]");
        return buffer.toString();
    }
}
