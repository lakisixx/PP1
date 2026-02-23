// generated with ast extension for cup
// version 0.8
// 23/1/2026 10:39:44


package rs.ac.bg.etf.pp1.ast;

public class AddActionPar extends ActParItem {

    private ActParItem ActParItem;
    private Comma Comma;
    private Expr Expr;

    public AddActionPar (ActParItem ActParItem, Comma Comma, Expr Expr) {
        this.ActParItem=ActParItem;
        if(ActParItem!=null) ActParItem.setParent(this);
        this.Comma=Comma;
        if(Comma!=null) Comma.setParent(this);
        this.Expr=Expr;
        if(Expr!=null) Expr.setParent(this);
    }

    public ActParItem getActParItem() {
        return ActParItem;
    }

    public void setActParItem(ActParItem ActParItem) {
        this.ActParItem=ActParItem;
    }

    public Comma getComma() {
        return Comma;
    }

    public void setComma(Comma Comma) {
        this.Comma=Comma;
    }

    public Expr getExpr() {
        return Expr;
    }

    public void setExpr(Expr Expr) {
        this.Expr=Expr;
    }

    public void accept(Visitor visitor) {
        visitor.visit(this);
    }

    public void childrenAccept(Visitor visitor) {
        if(ActParItem!=null) ActParItem.accept(visitor);
        if(Comma!=null) Comma.accept(visitor);
        if(Expr!=null) Expr.accept(visitor);
    }

    public void traverseTopDown(Visitor visitor) {
        accept(visitor);
        if(ActParItem!=null) ActParItem.traverseTopDown(visitor);
        if(Comma!=null) Comma.traverseTopDown(visitor);
        if(Expr!=null) Expr.traverseTopDown(visitor);
    }

    public void traverseBottomUp(Visitor visitor) {
        if(ActParItem!=null) ActParItem.traverseBottomUp(visitor);
        if(Comma!=null) Comma.traverseBottomUp(visitor);
        if(Expr!=null) Expr.traverseBottomUp(visitor);
        accept(visitor);
    }

    public String toString(String tab) {
        StringBuffer buffer=new StringBuffer();
        buffer.append(tab);
        buffer.append("AddActionPar(\n");

        if(ActParItem!=null)
            buffer.append(ActParItem.toString("  "+tab));
        else
            buffer.append(tab+"  null");
        buffer.append("\n");

        if(Comma!=null)
            buffer.append(Comma.toString("  "+tab));
        else
            buffer.append(tab+"  null");
        buffer.append("\n");

        if(Expr!=null)
            buffer.append(Expr.toString("  "+tab));
        else
            buffer.append(tab+"  null");
        buffer.append("\n");

        buffer.append(tab);
        buffer.append(") [AddActionPar]");
        return buffer.toString();
    }
}
