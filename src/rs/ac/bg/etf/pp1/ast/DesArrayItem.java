// generated with ast extension for cup
// version 0.8
// 19/1/2026 21:56:54


package rs.ac.bg.etf.pp1.ast;

public class DesArrayItem extends DesItem {

    private DesIdentArrayName DesIdentArrayName;
    private Expr Expr;

    public DesArrayItem (DesIdentArrayName DesIdentArrayName, Expr Expr) {
        this.DesIdentArrayName=DesIdentArrayName;
        if(DesIdentArrayName!=null) DesIdentArrayName.setParent(this);
        this.Expr=Expr;
        if(Expr!=null) Expr.setParent(this);
    }

    public DesIdentArrayName getDesIdentArrayName() {
        return DesIdentArrayName;
    }

    public void setDesIdentArrayName(DesIdentArrayName DesIdentArrayName) {
        this.DesIdentArrayName=DesIdentArrayName;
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
        if(DesIdentArrayName!=null) DesIdentArrayName.accept(visitor);
        if(Expr!=null) Expr.accept(visitor);
    }

    public void traverseTopDown(Visitor visitor) {
        accept(visitor);
        if(DesIdentArrayName!=null) DesIdentArrayName.traverseTopDown(visitor);
        if(Expr!=null) Expr.traverseTopDown(visitor);
    }

    public void traverseBottomUp(Visitor visitor) {
        if(DesIdentArrayName!=null) DesIdentArrayName.traverseBottomUp(visitor);
        if(Expr!=null) Expr.traverseBottomUp(visitor);
        accept(visitor);
    }

    public String toString(String tab) {
        StringBuffer buffer=new StringBuffer();
        buffer.append(tab);
        buffer.append("DesArrayItem(\n");

        if(DesIdentArrayName!=null)
            buffer.append(DesIdentArrayName.toString("  "+tab));
        else
            buffer.append(tab+"  null");
        buffer.append("\n");

        if(Expr!=null)
            buffer.append(Expr.toString("  "+tab));
        else
            buffer.append(tab+"  null");
        buffer.append("\n");

        buffer.append(tab);
        buffer.append(") [DesArrayItem]");
        return buffer.toString();
    }
}
