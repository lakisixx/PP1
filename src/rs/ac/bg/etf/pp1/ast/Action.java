// generated with ast extension for cup
// version 0.8
// 19/1/2026 21:56:54


package rs.ac.bg.etf.pp1.ast;

public class Action extends DesignatorType {

    private DesignatorObj DesignatorObj;
    private VirtualCall VirtualCall;
    private ActPars ActPars;

    public Action (DesignatorObj DesignatorObj, VirtualCall VirtualCall, ActPars ActPars) {
        this.DesignatorObj=DesignatorObj;
        if(DesignatorObj!=null) DesignatorObj.setParent(this);
        this.VirtualCall=VirtualCall;
        if(VirtualCall!=null) VirtualCall.setParent(this);
        this.ActPars=ActPars;
        if(ActPars!=null) ActPars.setParent(this);
    }

    public DesignatorObj getDesignatorObj() {
        return DesignatorObj;
    }

    public void setDesignatorObj(DesignatorObj DesignatorObj) {
        this.DesignatorObj=DesignatorObj;
    }

    public VirtualCall getVirtualCall() {
        return VirtualCall;
    }

    public void setVirtualCall(VirtualCall VirtualCall) {
        this.VirtualCall=VirtualCall;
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
        if(VirtualCall!=null) VirtualCall.accept(visitor);
        if(ActPars!=null) ActPars.accept(visitor);
    }

    public void traverseTopDown(Visitor visitor) {
        accept(visitor);
        if(DesignatorObj!=null) DesignatorObj.traverseTopDown(visitor);
        if(VirtualCall!=null) VirtualCall.traverseTopDown(visitor);
        if(ActPars!=null) ActPars.traverseTopDown(visitor);
    }

    public void traverseBottomUp(Visitor visitor) {
        if(DesignatorObj!=null) DesignatorObj.traverseBottomUp(visitor);
        if(VirtualCall!=null) VirtualCall.traverseBottomUp(visitor);
        if(ActPars!=null) ActPars.traverseBottomUp(visitor);
        accept(visitor);
    }

    public String toString(String tab) {
        StringBuffer buffer=new StringBuffer();
        buffer.append(tab);
        buffer.append("Action(\n");

        if(DesignatorObj!=null)
            buffer.append(DesignatorObj.toString("  "+tab));
        else
            buffer.append(tab+"  null");
        buffer.append("\n");

        if(VirtualCall!=null)
            buffer.append(VirtualCall.toString("  "+tab));
        else
            buffer.append(tab+"  null");
        buffer.append("\n");

        if(ActPars!=null)
            buffer.append(ActPars.toString("  "+tab));
        else
            buffer.append(tab+"  null");
        buffer.append("\n");

        buffer.append(tab);
        buffer.append(") [Action]");
        return buffer.toString();
    }
}
