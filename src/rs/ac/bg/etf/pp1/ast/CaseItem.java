// generated with ast extension for cup
// version 0.8
// 10/1/2026 11:10:45


package rs.ac.bg.etf.pp1.ast;

public class CaseItem extends CaseList {

    private CaseList CaseList;
    private CaseListItem CaseListItem;

    public CaseItem (CaseList CaseList, CaseListItem CaseListItem) {
        this.CaseList=CaseList;
        if(CaseList!=null) CaseList.setParent(this);
        this.CaseListItem=CaseListItem;
        if(CaseListItem!=null) CaseListItem.setParent(this);
    }

    public CaseList getCaseList() {
        return CaseList;
    }

    public void setCaseList(CaseList CaseList) {
        this.CaseList=CaseList;
    }

    public CaseListItem getCaseListItem() {
        return CaseListItem;
    }

    public void setCaseListItem(CaseListItem CaseListItem) {
        this.CaseListItem=CaseListItem;
    }

    public void accept(Visitor visitor) {
        visitor.visit(this);
    }

    public void childrenAccept(Visitor visitor) {
        if(CaseList!=null) CaseList.accept(visitor);
        if(CaseListItem!=null) CaseListItem.accept(visitor);
    }

    public void traverseTopDown(Visitor visitor) {
        accept(visitor);
        if(CaseList!=null) CaseList.traverseTopDown(visitor);
        if(CaseListItem!=null) CaseListItem.traverseTopDown(visitor);
    }

    public void traverseBottomUp(Visitor visitor) {
        if(CaseList!=null) CaseList.traverseBottomUp(visitor);
        if(CaseListItem!=null) CaseListItem.traverseBottomUp(visitor);
        accept(visitor);
    }

    public String toString(String tab) {
        StringBuffer buffer=new StringBuffer();
        buffer.append(tab);
        buffer.append("CaseItem(\n");

        if(CaseList!=null)
            buffer.append(CaseList.toString("  "+tab));
        else
            buffer.append(tab+"  null");
        buffer.append("\n");

        if(CaseListItem!=null)
            buffer.append(CaseListItem.toString("  "+tab));
        else
            buffer.append(tab+"  null");
        buffer.append("\n");

        buffer.append(tab);
        buffer.append(") [CaseItem]");
        return buffer.toString();
    }
}
