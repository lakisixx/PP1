// generated with ast extension for cup
// version 0.8
// 20/1/2026 13:55:19


package rs.ac.bg.etf.pp1.ast;

public class FormParItem extends FormParsList {

    private FormArgItem FormArgItem;
    private FormArg FormArg;

    public FormParItem (FormArgItem FormArgItem, FormArg FormArg) {
        this.FormArgItem=FormArgItem;
        if(FormArgItem!=null) FormArgItem.setParent(this);
        this.FormArg=FormArg;
        if(FormArg!=null) FormArg.setParent(this);
    }

    public FormArgItem getFormArgItem() {
        return FormArgItem;
    }

    public void setFormArgItem(FormArgItem FormArgItem) {
        this.FormArgItem=FormArgItem;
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
        if(FormArgItem!=null) FormArgItem.accept(visitor);
        if(FormArg!=null) FormArg.accept(visitor);
    }

    public void traverseTopDown(Visitor visitor) {
        accept(visitor);
        if(FormArgItem!=null) FormArgItem.traverseTopDown(visitor);
        if(FormArg!=null) FormArg.traverseTopDown(visitor);
    }

    public void traverseBottomUp(Visitor visitor) {
        if(FormArgItem!=null) FormArgItem.traverseBottomUp(visitor);
        if(FormArg!=null) FormArg.traverseBottomUp(visitor);
        accept(visitor);
    }

    public String toString(String tab) {
        StringBuffer buffer=new StringBuffer();
        buffer.append(tab);
        buffer.append("FormParItem(\n");

        if(FormArgItem!=null)
            buffer.append(FormArgItem.toString("  "+tab));
        else
            buffer.append(tab+"  null");
        buffer.append("\n");

        if(FormArg!=null)
            buffer.append(FormArg.toString("  "+tab));
        else
            buffer.append(tab+"  null");
        buffer.append("\n");

        buffer.append(tab);
        buffer.append(") [FormParItem]");
        return buffer.toString();
    }
}
