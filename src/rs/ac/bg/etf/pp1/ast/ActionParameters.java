// generated with ast extension for cup
// version 0.8
// 16/1/2026 17:35:36


package rs.ac.bg.etf.pp1.ast;

public class ActionParameters extends ActPars {

    private ActParItem ActParItem;

    public ActionParameters (ActParItem ActParItem) {
        this.ActParItem=ActParItem;
        if(ActParItem!=null) ActParItem.setParent(this);
    }

    public ActParItem getActParItem() {
        return ActParItem;
    }

    public void setActParItem(ActParItem ActParItem) {
        this.ActParItem=ActParItem;
    }

    public void accept(Visitor visitor) {
        visitor.visit(this);
    }

    public void childrenAccept(Visitor visitor) {
        if(ActParItem!=null) ActParItem.accept(visitor);
    }

    public void traverseTopDown(Visitor visitor) {
        accept(visitor);
        if(ActParItem!=null) ActParItem.traverseTopDown(visitor);
    }

    public void traverseBottomUp(Visitor visitor) {
        if(ActParItem!=null) ActParItem.traverseBottomUp(visitor);
        accept(visitor);
    }

    public String toString(String tab) {
        StringBuffer buffer=new StringBuffer();
        buffer.append(tab);
        buffer.append("ActionParameters(\n");

        if(ActParItem!=null)
            buffer.append(ActParItem.toString("  "+tab));
        else
            buffer.append(tab+"  null");
        buffer.append("\n");

        buffer.append(tab);
        buffer.append(") [ActionParameters]");
        return buffer.toString();
    }
}
