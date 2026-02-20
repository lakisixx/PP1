// generated with ast extension for cup
// version 0.8
// 20/1/2026 13:55:19


package rs.ac.bg.etf.pp1.ast;

public class CaseStmt extends CaseListItem {

    private CaseLabel CaseLabel;
    private StatementList StatementList;

    public CaseStmt (CaseLabel CaseLabel, StatementList StatementList) {
        this.CaseLabel=CaseLabel;
        if(CaseLabel!=null) CaseLabel.setParent(this);
        this.StatementList=StatementList;
        if(StatementList!=null) StatementList.setParent(this);
    }

    public CaseLabel getCaseLabel() {
        return CaseLabel;
    }

    public void setCaseLabel(CaseLabel CaseLabel) {
        this.CaseLabel=CaseLabel;
    }

    public StatementList getStatementList() {
        return StatementList;
    }

    public void setStatementList(StatementList StatementList) {
        this.StatementList=StatementList;
    }

    public void accept(Visitor visitor) {
        visitor.visit(this);
    }

    public void childrenAccept(Visitor visitor) {
        if(CaseLabel!=null) CaseLabel.accept(visitor);
        if(StatementList!=null) StatementList.accept(visitor);
    }

    public void traverseTopDown(Visitor visitor) {
        accept(visitor);
        if(CaseLabel!=null) CaseLabel.traverseTopDown(visitor);
        if(StatementList!=null) StatementList.traverseTopDown(visitor);
    }

    public void traverseBottomUp(Visitor visitor) {
        if(CaseLabel!=null) CaseLabel.traverseBottomUp(visitor);
        if(StatementList!=null) StatementList.traverseBottomUp(visitor);
        accept(visitor);
    }

    public String toString(String tab) {
        StringBuffer buffer=new StringBuffer();
        buffer.append(tab);
        buffer.append("CaseStmt(\n");

        if(CaseLabel!=null)
            buffer.append(CaseLabel.toString("  "+tab));
        else
            buffer.append(tab+"  null");
        buffer.append("\n");

        if(StatementList!=null)
            buffer.append(StatementList.toString("  "+tab));
        else
            buffer.append(tab+"  null");
        buffer.append("\n");

        buffer.append(tab);
        buffer.append(") [CaseStmt]");
        return buffer.toString();
    }
}
