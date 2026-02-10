// generated with ast extension for cup
// version 0.8
// 10/1/2026 11:10:45


package rs.ac.bg.etf.pp1.ast;

public class AbsClassMethodItem extends AbstractClassMethodList {

    private AbstractClassMethodList AbstractClassMethodList;
    private AbstractClassMethodItem AbstractClassMethodItem;

    public AbsClassMethodItem (AbstractClassMethodList AbstractClassMethodList, AbstractClassMethodItem AbstractClassMethodItem) {
        this.AbstractClassMethodList=AbstractClassMethodList;
        if(AbstractClassMethodList!=null) AbstractClassMethodList.setParent(this);
        this.AbstractClassMethodItem=AbstractClassMethodItem;
        if(AbstractClassMethodItem!=null) AbstractClassMethodItem.setParent(this);
    }

    public AbstractClassMethodList getAbstractClassMethodList() {
        return AbstractClassMethodList;
    }

    public void setAbstractClassMethodList(AbstractClassMethodList AbstractClassMethodList) {
        this.AbstractClassMethodList=AbstractClassMethodList;
    }

    public AbstractClassMethodItem getAbstractClassMethodItem() {
        return AbstractClassMethodItem;
    }

    public void setAbstractClassMethodItem(AbstractClassMethodItem AbstractClassMethodItem) {
        this.AbstractClassMethodItem=AbstractClassMethodItem;
    }

    public void accept(Visitor visitor) {
        visitor.visit(this);
    }

    public void childrenAccept(Visitor visitor) {
        if(AbstractClassMethodList!=null) AbstractClassMethodList.accept(visitor);
        if(AbstractClassMethodItem!=null) AbstractClassMethodItem.accept(visitor);
    }

    public void traverseTopDown(Visitor visitor) {
        accept(visitor);
        if(AbstractClassMethodList!=null) AbstractClassMethodList.traverseTopDown(visitor);
        if(AbstractClassMethodItem!=null) AbstractClassMethodItem.traverseTopDown(visitor);
    }

    public void traverseBottomUp(Visitor visitor) {
        if(AbstractClassMethodList!=null) AbstractClassMethodList.traverseBottomUp(visitor);
        if(AbstractClassMethodItem!=null) AbstractClassMethodItem.traverseBottomUp(visitor);
        accept(visitor);
    }

    public String toString(String tab) {
        StringBuffer buffer=new StringBuffer();
        buffer.append(tab);
        buffer.append("AbsClassMethodItem(\n");

        if(AbstractClassMethodList!=null)
            buffer.append(AbstractClassMethodList.toString("  "+tab));
        else
            buffer.append(tab+"  null");
        buffer.append("\n");

        if(AbstractClassMethodItem!=null)
            buffer.append(AbstractClassMethodItem.toString("  "+tab));
        else
            buffer.append(tab+"  null");
        buffer.append("\n");

        buffer.append(tab);
        buffer.append(") [AbsClassMethodItem]");
        return buffer.toString();
    }
}
