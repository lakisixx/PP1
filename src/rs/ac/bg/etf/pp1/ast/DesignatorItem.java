// generated with ast extension for cup
// version 0.8
// 23/1/2026 10:39:44


package rs.ac.bg.etf.pp1.ast;

public class DesignatorItem extends DesignatorStatement {

    private DesignatorType DesignatorType;

    public DesignatorItem (DesignatorType DesignatorType) {
        this.DesignatorType=DesignatorType;
        if(DesignatorType!=null) DesignatorType.setParent(this);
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
        if(DesignatorType!=null) DesignatorType.accept(visitor);
    }

    public void traverseTopDown(Visitor visitor) {
        accept(visitor);
        if(DesignatorType!=null) DesignatorType.traverseTopDown(visitor);
    }

    public void traverseBottomUp(Visitor visitor) {
        if(DesignatorType!=null) DesignatorType.traverseBottomUp(visitor);
        accept(visitor);
    }

    public String toString(String tab) {
        StringBuffer buffer=new StringBuffer();
        buffer.append(tab);
        buffer.append("DesignatorItem(\n");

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
