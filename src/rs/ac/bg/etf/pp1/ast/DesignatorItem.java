// generated with ast extension for cup
// version 0.8
// 11/1/2026 19:19:45


package rs.ac.bg.etf.pp1.ast;

public class DesignatorItem extends DesignatorStatement {

    private DesignatorObj DesignatorObj;
    private DesignatorType DesignatorType;

    public DesignatorItem (DesignatorObj DesignatorObj, DesignatorType DesignatorType) {
        this.DesignatorObj=DesignatorObj;
        if(DesignatorObj!=null) DesignatorObj.setParent(this);
        this.DesignatorType=DesignatorType;
        if(DesignatorType!=null) DesignatorType.setParent(this);
    }

    public DesignatorObj getDesignatorObj() {
        return DesignatorObj;
    }

    public void setDesignatorObj(DesignatorObj DesignatorObj) {
        this.DesignatorObj=DesignatorObj;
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
        if(DesignatorObj!=null) DesignatorObj.accept(visitor);
        if(DesignatorType!=null) DesignatorType.accept(visitor);
    }

    public void traverseTopDown(Visitor visitor) {
        accept(visitor);
        if(DesignatorObj!=null) DesignatorObj.traverseTopDown(visitor);
        if(DesignatorType!=null) DesignatorType.traverseTopDown(visitor);
    }

    public void traverseBottomUp(Visitor visitor) {
        if(DesignatorObj!=null) DesignatorObj.traverseBottomUp(visitor);
        if(DesignatorType!=null) DesignatorType.traverseBottomUp(visitor);
        accept(visitor);
    }

    public String toString(String tab) {
        StringBuffer buffer=new StringBuffer();
        buffer.append(tab);
        buffer.append("DesignatorItem(\n");

        if(DesignatorObj!=null)
            buffer.append(DesignatorObj.toString("  "+tab));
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
