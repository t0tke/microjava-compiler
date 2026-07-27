// generated with ast extension for cup
// version 0.8
// 10/2/2026 20:20:35


package rs.ac.bg.etf.pp1.ast;

public class SwCase implements SyntaxNode {

    private SyntaxNode parent;
    private int line;
    private CaseBegin CaseBegin;
    private StatementList StatementList;
    private CaseEnd CaseEnd;

    public SwCase (CaseBegin CaseBegin, StatementList StatementList, CaseEnd CaseEnd) {
        this.CaseBegin=CaseBegin;
        if(CaseBegin!=null) CaseBegin.setParent(this);
        this.StatementList=StatementList;
        if(StatementList!=null) StatementList.setParent(this);
        this.CaseEnd=CaseEnd;
        if(CaseEnd!=null) CaseEnd.setParent(this);
    }

    public CaseBegin getCaseBegin() {
        return CaseBegin;
    }

    public void setCaseBegin(CaseBegin CaseBegin) {
        this.CaseBegin=CaseBegin;
    }

    public StatementList getStatementList() {
        return StatementList;
    }

    public void setStatementList(StatementList StatementList) {
        this.StatementList=StatementList;
    }

    public CaseEnd getCaseEnd() {
        return CaseEnd;
    }

    public void setCaseEnd(CaseEnd CaseEnd) {
        this.CaseEnd=CaseEnd;
    }

    public SyntaxNode getParent() {
        return parent;
    }

    public void setParent(SyntaxNode parent) {
        this.parent=parent;
    }

    public int getLine() {
        return line;
    }

    public void setLine(int line) {
        this.line=line;
    }

    public void accept(Visitor visitor) {
        visitor.visit(this);
    }

    public void childrenAccept(Visitor visitor) {
        if(CaseBegin!=null) CaseBegin.accept(visitor);
        if(StatementList!=null) StatementList.accept(visitor);
        if(CaseEnd!=null) CaseEnd.accept(visitor);
    }

    public void traverseTopDown(Visitor visitor) {
        accept(visitor);
        if(CaseBegin!=null) CaseBegin.traverseTopDown(visitor);
        if(StatementList!=null) StatementList.traverseTopDown(visitor);
        if(CaseEnd!=null) CaseEnd.traverseTopDown(visitor);
    }

    public void traverseBottomUp(Visitor visitor) {
        if(CaseBegin!=null) CaseBegin.traverseBottomUp(visitor);
        if(StatementList!=null) StatementList.traverseBottomUp(visitor);
        if(CaseEnd!=null) CaseEnd.traverseBottomUp(visitor);
        accept(visitor);
    }

    public String toString(String tab) {
        StringBuffer buffer=new StringBuffer();
        buffer.append(tab);
        buffer.append("SwCase(\n");

        if(CaseBegin!=null)
            buffer.append(CaseBegin.toString("  "+tab));
        else
            buffer.append(tab+"  null");
        buffer.append("\n");

        if(StatementList!=null)
            buffer.append(StatementList.toString("  "+tab));
        else
            buffer.append(tab+"  null");
        buffer.append("\n");

        if(CaseEnd!=null)
            buffer.append(CaseEnd.toString("  "+tab));
        else
            buffer.append(tab+"  null");
        buffer.append("\n");

        buffer.append(tab);
        buffer.append(") [SwCase]");
        return buffer.toString();
    }
}
