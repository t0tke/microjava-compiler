// generated with ast extension for cup
// version 0.8
// 10/2/2026 20:20:34


package rs.ac.bg.etf.pp1.ast;

public class MethodDec implements SyntaxNode {

    private SyntaxNode parent;
    private int line;
    private MethRetAndName MethRetAndName;
    private FormsParList FormsParList;
    private MultiVarDecList MultiVarDecList;
    private StatementList StatementList;

    public MethodDec (MethRetAndName MethRetAndName, FormsParList FormsParList, MultiVarDecList MultiVarDecList, StatementList StatementList) {
        this.MethRetAndName=MethRetAndName;
        if(MethRetAndName!=null) MethRetAndName.setParent(this);
        this.FormsParList=FormsParList;
        if(FormsParList!=null) FormsParList.setParent(this);
        this.MultiVarDecList=MultiVarDecList;
        if(MultiVarDecList!=null) MultiVarDecList.setParent(this);
        this.StatementList=StatementList;
        if(StatementList!=null) StatementList.setParent(this);
    }

    public MethRetAndName getMethRetAndName() {
        return MethRetAndName;
    }

    public void setMethRetAndName(MethRetAndName MethRetAndName) {
        this.MethRetAndName=MethRetAndName;
    }

    public FormsParList getFormsParList() {
        return FormsParList;
    }

    public void setFormsParList(FormsParList FormsParList) {
        this.FormsParList=FormsParList;
    }

    public MultiVarDecList getMultiVarDecList() {
        return MultiVarDecList;
    }

    public void setMultiVarDecList(MultiVarDecList MultiVarDecList) {
        this.MultiVarDecList=MultiVarDecList;
    }

    public StatementList getStatementList() {
        return StatementList;
    }

    public void setStatementList(StatementList StatementList) {
        this.StatementList=StatementList;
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
        if(MethRetAndName!=null) MethRetAndName.accept(visitor);
        if(FormsParList!=null) FormsParList.accept(visitor);
        if(MultiVarDecList!=null) MultiVarDecList.accept(visitor);
        if(StatementList!=null) StatementList.accept(visitor);
    }

    public void traverseTopDown(Visitor visitor) {
        accept(visitor);
        if(MethRetAndName!=null) MethRetAndName.traverseTopDown(visitor);
        if(FormsParList!=null) FormsParList.traverseTopDown(visitor);
        if(MultiVarDecList!=null) MultiVarDecList.traverseTopDown(visitor);
        if(StatementList!=null) StatementList.traverseTopDown(visitor);
    }

    public void traverseBottomUp(Visitor visitor) {
        if(MethRetAndName!=null) MethRetAndName.traverseBottomUp(visitor);
        if(FormsParList!=null) FormsParList.traverseBottomUp(visitor);
        if(MultiVarDecList!=null) MultiVarDecList.traverseBottomUp(visitor);
        if(StatementList!=null) StatementList.traverseBottomUp(visitor);
        accept(visitor);
    }

    public String toString(String tab) {
        StringBuffer buffer=new StringBuffer();
        buffer.append(tab);
        buffer.append("MethodDec(\n");

        if(MethRetAndName!=null)
            buffer.append(MethRetAndName.toString("  "+tab));
        else
            buffer.append(tab+"  null");
        buffer.append("\n");

        if(FormsParList!=null)
            buffer.append(FormsParList.toString("  "+tab));
        else
            buffer.append(tab+"  null");
        buffer.append("\n");

        if(MultiVarDecList!=null)
            buffer.append(MultiVarDecList.toString("  "+tab));
        else
            buffer.append(tab+"  null");
        buffer.append("\n");

        if(StatementList!=null)
            buffer.append(StatementList.toString("  "+tab));
        else
            buffer.append(tab+"  null");
        buffer.append("\n");

        buffer.append(tab);
        buffer.append(") [MethodDec]");
        return buffer.toString();
    }
}
