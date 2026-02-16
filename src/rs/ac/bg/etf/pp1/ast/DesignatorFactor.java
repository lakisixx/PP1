// generated with ast extension for cup
// version 0.8
// 16/1/2026 17:35:36


package rs.ac.bg.etf.pp1.ast;

public class DesignatorFactor extends Factor {

    private DesignatorObj DesignatorObj;

    public DesignatorFactor (DesignatorObj DesignatorObj) {
        this.DesignatorObj=DesignatorObj;
        if(DesignatorObj!=null) DesignatorObj.setParent(this);
    }

    public DesignatorObj getDesignatorObj() {
        return DesignatorObj;
    }

    public void setDesignatorObj(DesignatorObj DesignatorObj) {
        this.DesignatorObj=DesignatorObj;
    }

    public void accept(Visitor visitor) {
        visitor.visit(this);
    }

    public void childrenAccept(Visitor visitor) {
        if(DesignatorObj!=null) DesignatorObj.accept(visitor);
    }

    public void traverseTopDown(Visitor visitor) {
        accept(visitor);
        if(DesignatorObj!=null) DesignatorObj.traverseTopDown(visitor);
    }

    public void traverseBottomUp(Visitor visitor) {
        if(DesignatorObj!=null) DesignatorObj.traverseBottomUp(visitor);
        accept(visitor);
    }

    public String toString(String tab) {
        StringBuffer buffer=new StringBuffer();
        buffer.append(tab);
        buffer.append("DesignatorFactor(\n");

        if(DesignatorObj!=null)
            buffer.append(DesignatorObj.toString("  "+tab));
        else
            buffer.append(tab+"  null");
        buffer.append("\n");

        buffer.append(tab);
        buffer.append(") [DesignatorFactor]");
        return buffer.toString();
    }
}
