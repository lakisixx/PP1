// generated with ast extension for cup
// version 0.8
// 10/1/2026 18:52:14


package rs.ac.bg.etf.pp1.ast;

public class AddArg extends FormArg {

    private FormArg FormArg;
    private FormArgItem FormArgItem;

    public AddArg (FormArg FormArg, FormArgItem FormArgItem) {
        this.FormArg=FormArg;
        if(FormArg!=null) FormArg.setParent(this);
        this.FormArgItem=FormArgItem;
        if(FormArgItem!=null) FormArgItem.setParent(this);
    }

    public FormArg getFormArg() {
        return FormArg;
    }

    public void setFormArg(FormArg FormArg) {
        this.FormArg=FormArg;
    }

    public FormArgItem getFormArgItem() {
        return FormArgItem;
    }

    public void setFormArgItem(FormArgItem FormArgItem) {
        this.FormArgItem=FormArgItem;
    }

    public void accept(Visitor visitor) {
        visitor.visit(this);
    }

    public void childrenAccept(Visitor visitor) {
        if(FormArg!=null) FormArg.accept(visitor);
        if(FormArgItem!=null) FormArgItem.accept(visitor);
    }

    public void traverseTopDown(Visitor visitor) {
        accept(visitor);
        if(FormArg!=null) FormArg.traverseTopDown(visitor);
        if(FormArgItem!=null) FormArgItem.traverseTopDown(visitor);
    }

    public void traverseBottomUp(Visitor visitor) {
        if(FormArg!=null) FormArg.traverseBottomUp(visitor);
        if(FormArgItem!=null) FormArgItem.traverseBottomUp(visitor);
        accept(visitor);
    }

    public String toString(String tab) {
        StringBuffer buffer=new StringBuffer();
        buffer.append(tab);
        buffer.append("AddArg(\n");

        if(FormArg!=null)
            buffer.append(FormArg.toString("  "+tab));
        else
            buffer.append(tab+"  null");
        buffer.append("\n");

        if(FormArgItem!=null)
            buffer.append(FormArgItem.toString("  "+tab));
        else
            buffer.append(tab+"  null");
        buffer.append("\n");

        buffer.append(tab);
        buffer.append(") [AddArg]");
        return buffer.toString();
    }
}
