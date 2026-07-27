// generated with ast extension for cup
// version 0.8
// 10/2/2026 20:20:35


package rs.ac.bg.etf.pp1.ast;

public class Else_exist extends ElseStmt {

    private ElseKeyword ElseKeyword;
    private Statement Statement;

    public Else_exist (ElseKeyword ElseKeyword, Statement Statement) {
        this.ElseKeyword=ElseKeyword;
        if(ElseKeyword!=null) ElseKeyword.setParent(this);
        this.Statement=Statement;
        if(Statement!=null) Statement.setParent(this);
    }

    public ElseKeyword getElseKeyword() {
        return ElseKeyword;
    }

    public void setElseKeyword(ElseKeyword ElseKeyword) {
        this.ElseKeyword=ElseKeyword;
    }

    public Statement getStatement() {
        return Statement;
    }

    public void setStatement(Statement Statement) {
        this.Statement=Statement;
    }

    public void accept(Visitor visitor) {
        visitor.visit(this);
    }

    public void childrenAccept(Visitor visitor) {
        if(ElseKeyword!=null) ElseKeyword.accept(visitor);
        if(Statement!=null) Statement.accept(visitor);
    }

    public void traverseTopDown(Visitor visitor) {
        accept(visitor);
        if(ElseKeyword!=null) ElseKeyword.traverseTopDown(visitor);
        if(Statement!=null) Statement.traverseTopDown(visitor);
    }

    public void traverseBottomUp(Visitor visitor) {
        if(ElseKeyword!=null) ElseKeyword.traverseBottomUp(visitor);
        if(Statement!=null) Statement.traverseBottomUp(visitor);
        accept(visitor);
    }

    public String toString(String tab) {
        StringBuffer buffer=new StringBuffer();
        buffer.append(tab);
        buffer.append("Else_exist(\n");

        if(ElseKeyword!=null)
            buffer.append(ElseKeyword.toString("  "+tab));
        else
            buffer.append(tab+"  null");
        buffer.append("\n");

        if(Statement!=null)
            buffer.append(Statement.toString("  "+tab));
        else
            buffer.append(tab+"  null");
        buffer.append("\n");

        buffer.append(tab);
        buffer.append(") [Else_exist]");
        return buffer.toString();
    }
}
