// generated with ast extension for cup
// version 0.8
// 23/1/2026 10:39:44


package rs.ac.bg.etf.pp1.ast;

public class FormArgError extends FormArg {

    private FormArg FormArg;

    public FormArgError (FormArg FormArg) {
        this.FormArg=FormArg;
        if(FormArg!=null) FormArg.setParent(this);
    }

    public FormArg getFormArg() {
        return FormArg;
    }

    public void setFormArg(FormArg FormArg) {
        this.FormArg=FormArg;
    }

    public void accept(Visitor visitor) {
        visitor.visit(this);
    }

    public void childrenAccept(Visitor visitor) {
        if(FormArg!=null) FormArg.accept(visitor);
    }

    public void traverseTopDown(Visitor visitor) {
        accept(visitor);
        if(FormArg!=null) FormArg.traverseTopDown(visitor);
    }

    public void traverseBottomUp(Visitor visitor) {
        if(FormArg!=null) FormArg.traverseBottomUp(visitor);
        accept(visitor);
    }

    public String toString(String tab) {
        StringBuffer buffer=new StringBuffer();
        buffer.append(tab);
        buffer.append("FormArgError(\n");

        if(FormArg!=null)
            buffer.append(FormArg.toString("  "+tab));
        else
            buffer.append(tab+"  null");
        buffer.append("\n");

        buffer.append(tab);
        buffer.append(") [FormArgError]");
        return buffer.toString();
    }
}
