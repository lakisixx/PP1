// generated with ast extension for cup
// version 0.8
// 17/1/2026 10:11:26


package rs.ac.bg.etf.pp1.ast;

public class AbstractItemDecl extends AbstractClassDecl {

    private AbstractClassName AbstractClassName;
    private ClassExtension ClassExtension;
    private VarList VarList;
    private AsbtractClassMethodDecl AsbtractClassMethodDecl;

    public AbstractItemDecl (AbstractClassName AbstractClassName, ClassExtension ClassExtension, VarList VarList, AsbtractClassMethodDecl AsbtractClassMethodDecl) {
        this.AbstractClassName=AbstractClassName;
        if(AbstractClassName!=null) AbstractClassName.setParent(this);
        this.ClassExtension=ClassExtension;
        if(ClassExtension!=null) ClassExtension.setParent(this);
        this.VarList=VarList;
        if(VarList!=null) VarList.setParent(this);
        this.AsbtractClassMethodDecl=AsbtractClassMethodDecl;
        if(AsbtractClassMethodDecl!=null) AsbtractClassMethodDecl.setParent(this);
    }

    public AbstractClassName getAbstractClassName() {
        return AbstractClassName;
    }

    public void setAbstractClassName(AbstractClassName AbstractClassName) {
        this.AbstractClassName=AbstractClassName;
    }

    public ClassExtension getClassExtension() {
        return ClassExtension;
    }

    public void setClassExtension(ClassExtension ClassExtension) {
        this.ClassExtension=ClassExtension;
    }

    public VarList getVarList() {
        return VarList;
    }

    public void setVarList(VarList VarList) {
        this.VarList=VarList;
    }

    public AsbtractClassMethodDecl getAsbtractClassMethodDecl() {
        return AsbtractClassMethodDecl;
    }

    public void setAsbtractClassMethodDecl(AsbtractClassMethodDecl AsbtractClassMethodDecl) {
        this.AsbtractClassMethodDecl=AsbtractClassMethodDecl;
    }

    public void accept(Visitor visitor) {
        visitor.visit(this);
    }

    public void childrenAccept(Visitor visitor) {
        if(AbstractClassName!=null) AbstractClassName.accept(visitor);
        if(ClassExtension!=null) ClassExtension.accept(visitor);
        if(VarList!=null) VarList.accept(visitor);
        if(AsbtractClassMethodDecl!=null) AsbtractClassMethodDecl.accept(visitor);
    }

    public void traverseTopDown(Visitor visitor) {
        accept(visitor);
        if(AbstractClassName!=null) AbstractClassName.traverseTopDown(visitor);
        if(ClassExtension!=null) ClassExtension.traverseTopDown(visitor);
        if(VarList!=null) VarList.traverseTopDown(visitor);
        if(AsbtractClassMethodDecl!=null) AsbtractClassMethodDecl.traverseTopDown(visitor);
    }

    public void traverseBottomUp(Visitor visitor) {
        if(AbstractClassName!=null) AbstractClassName.traverseBottomUp(visitor);
        if(ClassExtension!=null) ClassExtension.traverseBottomUp(visitor);
        if(VarList!=null) VarList.traverseBottomUp(visitor);
        if(AsbtractClassMethodDecl!=null) AsbtractClassMethodDecl.traverseBottomUp(visitor);
        accept(visitor);
    }

    public String toString(String tab) {
        StringBuffer buffer=new StringBuffer();
        buffer.append(tab);
        buffer.append("AbstractItemDecl(\n");

        if(AbstractClassName!=null)
            buffer.append(AbstractClassName.toString("  "+tab));
        else
            buffer.append(tab+"  null");
        buffer.append("\n");

        if(ClassExtension!=null)
            buffer.append(ClassExtension.toString("  "+tab));
        else
            buffer.append(tab+"  null");
        buffer.append("\n");

        if(VarList!=null)
            buffer.append(VarList.toString("  "+tab));
        else
            buffer.append(tab+"  null");
        buffer.append("\n");

        if(AsbtractClassMethodDecl!=null)
            buffer.append(AsbtractClassMethodDecl.toString("  "+tab));
        else
            buffer.append(tab+"  null");
        buffer.append("\n");

        buffer.append(tab);
        buffer.append(") [AbstractItemDecl]");
        return buffer.toString();
    }
}
