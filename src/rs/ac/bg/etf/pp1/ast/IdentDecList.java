// generated with ast extension for cup
// version 0.8
// 23/1/2026 10:39:44


package rs.ac.bg.etf.pp1.ast;

public class IdentDecList extends IdentDeclList {

    private IdentDeclList IdentDeclList;
    private IdentDecl IdentDecl;

    public IdentDecList (IdentDeclList IdentDeclList, IdentDecl IdentDecl) {
        this.IdentDeclList=IdentDeclList;
        if(IdentDeclList!=null) IdentDeclList.setParent(this);
        this.IdentDecl=IdentDecl;
        if(IdentDecl!=null) IdentDecl.setParent(this);
    }

    public IdentDeclList getIdentDeclList() {
        return IdentDeclList;
    }

    public void setIdentDeclList(IdentDeclList IdentDeclList) {
        this.IdentDeclList=IdentDeclList;
    }

    public IdentDecl getIdentDecl() {
        return IdentDecl;
    }

    public void setIdentDecl(IdentDecl IdentDecl) {
        this.IdentDecl=IdentDecl;
    }

    public void accept(Visitor visitor) {
        visitor.visit(this);
    }

    public void childrenAccept(Visitor visitor) {
        if(IdentDeclList!=null) IdentDeclList.accept(visitor);
        if(IdentDecl!=null) IdentDecl.accept(visitor);
    }

    public void traverseTopDown(Visitor visitor) {
        accept(visitor);
        if(IdentDeclList!=null) IdentDeclList.traverseTopDown(visitor);
        if(IdentDecl!=null) IdentDecl.traverseTopDown(visitor);
    }

    public void traverseBottomUp(Visitor visitor) {
        if(IdentDeclList!=null) IdentDeclList.traverseBottomUp(visitor);
        if(IdentDecl!=null) IdentDecl.traverseBottomUp(visitor);
        accept(visitor);
    }

    public String toString(String tab) {
        StringBuffer buffer=new StringBuffer();
        buffer.append(tab);
        buffer.append("IdentDecList(\n");

        if(IdentDeclList!=null)
            buffer.append(IdentDeclList.toString("  "+tab));
        else
            buffer.append(tab+"  null");
        buffer.append("\n");

        if(IdentDecl!=null)
            buffer.append(IdentDecl.toString("  "+tab));
        else
            buffer.append(tab+"  null");
        buffer.append("\n");

        buffer.append(tab);
        buffer.append(") [IdentDecList]");
        return buffer.toString();
    }
}
