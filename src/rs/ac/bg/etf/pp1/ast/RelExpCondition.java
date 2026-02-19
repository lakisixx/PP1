// generated with ast extension for cup
// version 0.8
// 19/1/2026 21:56:54


package rs.ac.bg.etf.pp1.ast;

public class RelExpCondition extends Expr {

    private Condition Condition;
    private TernaryTrue TernaryTrue;
    private Expr Expr;
    private TernaryFalse TernaryFalse;
    private Expr Expr1;

    public RelExpCondition (Condition Condition, TernaryTrue TernaryTrue, Expr Expr, TernaryFalse TernaryFalse, Expr Expr1) {
        this.Condition=Condition;
        if(Condition!=null) Condition.setParent(this);
        this.TernaryTrue=TernaryTrue;
        if(TernaryTrue!=null) TernaryTrue.setParent(this);
        this.Expr=Expr;
        if(Expr!=null) Expr.setParent(this);
        this.TernaryFalse=TernaryFalse;
        if(TernaryFalse!=null) TernaryFalse.setParent(this);
        this.Expr1=Expr1;
        if(Expr1!=null) Expr1.setParent(this);
    }

    public Condition getCondition() {
        return Condition;
    }

    public void setCondition(Condition Condition) {
        this.Condition=Condition;
    }

    public TernaryTrue getTernaryTrue() {
        return TernaryTrue;
    }

    public void setTernaryTrue(TernaryTrue TernaryTrue) {
        this.TernaryTrue=TernaryTrue;
    }

    public Expr getExpr() {
        return Expr;
    }

    public void setExpr(Expr Expr) {
        this.Expr=Expr;
    }

    public TernaryFalse getTernaryFalse() {
        return TernaryFalse;
    }

    public void setTernaryFalse(TernaryFalse TernaryFalse) {
        this.TernaryFalse=TernaryFalse;
    }

    public Expr getExpr1() {
        return Expr1;
    }

    public void setExpr1(Expr Expr1) {
        this.Expr1=Expr1;
    }

    public void accept(Visitor visitor) {
        visitor.visit(this);
    }

    public void childrenAccept(Visitor visitor) {
        if(Condition!=null) Condition.accept(visitor);
        if(TernaryTrue!=null) TernaryTrue.accept(visitor);
        if(Expr!=null) Expr.accept(visitor);
        if(TernaryFalse!=null) TernaryFalse.accept(visitor);
        if(Expr1!=null) Expr1.accept(visitor);
    }

    public void traverseTopDown(Visitor visitor) {
        accept(visitor);
        if(Condition!=null) Condition.traverseTopDown(visitor);
        if(TernaryTrue!=null) TernaryTrue.traverseTopDown(visitor);
        if(Expr!=null) Expr.traverseTopDown(visitor);
        if(TernaryFalse!=null) TernaryFalse.traverseTopDown(visitor);
        if(Expr1!=null) Expr1.traverseTopDown(visitor);
    }

    public void traverseBottomUp(Visitor visitor) {
        if(Condition!=null) Condition.traverseBottomUp(visitor);
        if(TernaryTrue!=null) TernaryTrue.traverseBottomUp(visitor);
        if(Expr!=null) Expr.traverseBottomUp(visitor);
        if(TernaryFalse!=null) TernaryFalse.traverseBottomUp(visitor);
        if(Expr1!=null) Expr1.traverseBottomUp(visitor);
        accept(visitor);
    }

    public String toString(String tab) {
        StringBuffer buffer=new StringBuffer();
        buffer.append(tab);
        buffer.append("RelExpCondition(\n");

        if(Condition!=null)
            buffer.append(Condition.toString("  "+tab));
        else
            buffer.append(tab+"  null");
        buffer.append("\n");

        if(TernaryTrue!=null)
            buffer.append(TernaryTrue.toString("  "+tab));
        else
            buffer.append(tab+"  null");
        buffer.append("\n");

        if(Expr!=null)
            buffer.append(Expr.toString("  "+tab));
        else
            buffer.append(tab+"  null");
        buffer.append("\n");

        if(TernaryFalse!=null)
            buffer.append(TernaryFalse.toString("  "+tab));
        else
            buffer.append(tab+"  null");
        buffer.append("\n");

        if(Expr1!=null)
            buffer.append(Expr1.toString("  "+tab));
        else
            buffer.append(tab+"  null");
        buffer.append("\n");

        buffer.append(tab);
        buffer.append(") [RelExpCondition]");
        return buffer.toString();
    }
}
