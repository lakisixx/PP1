// generated with ast extension for cup
// version 0.8
// 20/1/2026 13:55:19


package rs.ac.bg.etf.pp1.ast;

public class CondFactList extends ConditionFactors {

    private ConditionFactors ConditionFactors;
    private RelExpr RelExpr;

    public CondFactList (ConditionFactors ConditionFactors, RelExpr RelExpr) {
        this.ConditionFactors=ConditionFactors;
        if(ConditionFactors!=null) ConditionFactors.setParent(this);
        this.RelExpr=RelExpr;
        if(RelExpr!=null) RelExpr.setParent(this);
    }

    public ConditionFactors getConditionFactors() {
        return ConditionFactors;
    }

    public void setConditionFactors(ConditionFactors ConditionFactors) {
        this.ConditionFactors=ConditionFactors;
    }

    public RelExpr getRelExpr() {
        return RelExpr;
    }

    public void setRelExpr(RelExpr RelExpr) {
        this.RelExpr=RelExpr;
    }

    public void accept(Visitor visitor) {
        visitor.visit(this);
    }

    public void childrenAccept(Visitor visitor) {
        if(ConditionFactors!=null) ConditionFactors.accept(visitor);
        if(RelExpr!=null) RelExpr.accept(visitor);
    }

    public void traverseTopDown(Visitor visitor) {
        accept(visitor);
        if(ConditionFactors!=null) ConditionFactors.traverseTopDown(visitor);
        if(RelExpr!=null) RelExpr.traverseTopDown(visitor);
    }

    public void traverseBottomUp(Visitor visitor) {
        if(ConditionFactors!=null) ConditionFactors.traverseBottomUp(visitor);
        if(RelExpr!=null) RelExpr.traverseBottomUp(visitor);
        accept(visitor);
    }

    public String toString(String tab) {
        StringBuffer buffer=new StringBuffer();
        buffer.append(tab);
        buffer.append("CondFactList(\n");

        if(ConditionFactors!=null)
            buffer.append(ConditionFactors.toString("  "+tab));
        else
            buffer.append(tab+"  null");
        buffer.append("\n");

        if(RelExpr!=null)
            buffer.append(RelExpr.toString("  "+tab));
        else
            buffer.append(tab+"  null");
        buffer.append("\n");

        buffer.append(tab);
        buffer.append(") [CondFactList]");
        return buffer.toString();
    }
}
