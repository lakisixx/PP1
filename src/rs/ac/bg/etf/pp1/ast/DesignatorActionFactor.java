// generated with ast extension for cup
// version 0.8
// 16/1/2026 17:35:36


package rs.ac.bg.etf.pp1.ast;

public class DesignatorActionFactor extends Factor {

    private DesignatorObj DesignatorObj;
    private ActPars ActPars;

    public DesignatorActionFactor (DesignatorObj DesignatorObj, ActPars ActPars) {
        this.DesignatorObj=DesignatorObj;
        if(DesignatorObj!=null) DesignatorObj.setParent(this);
        this.ActPars=ActPars;
        if(ActPars!=null) ActPars.setParent(this);
    }

    public DesignatorObj getDesignatorObj() {
        return DesignatorObj;
    }

    public void setDesignatorObj(DesignatorObj DesignatorObj) {
        this.DesignatorObj=DesignatorObj;
    }

    public ActPars getActPars() {
        return ActPars;
    }

    public void setActPars(ActPars ActPars) {
        this.ActPars=ActPars;
    }

    public void accept(Visitor visitor) {
        visitor.visit(this);
    }

    public void childrenAccept(Visitor visitor) {
        if(DesignatorObj!=null) DesignatorObj.accept(visitor);
        if(ActPars!=null) ActPars.accept(visitor);
    }

    public void traverseTopDown(Visitor visitor) {
        accept(visitor);
        if(DesignatorObj!=null) DesignatorObj.traverseTopDown(visitor);
        if(ActPars!=null) ActPars.traverseTopDown(visitor);
    }

    public void traverseBottomUp(Visitor visitor) {
        if(DesignatorObj!=null) DesignatorObj.traverseBottomUp(visitor);
        if(ActPars!=null) ActPars.traverseBottomUp(visitor);
        accept(visitor);
    }

    public String toString(String tab) {
        StringBuffer buffer=new StringBuffer();
        buffer.append(tab);
        buffer.append("DesignatorActionFactor(\n");

        if(DesignatorObj!=null)
            buffer.append(DesignatorObj.toString("  "+tab));
        else
            buffer.append(tab+"  null");
        buffer.append("\n");

        if(ActPars!=null)
            buffer.append(ActPars.toString("  "+tab));
        else
            buffer.append(tab+"  null");
        buffer.append("\n");

        buffer.append(tab);
        buffer.append(") [DesignatorActionFactor]");
        return buffer.toString();
    }
}
