// generated with ast extension for cup
// version 0.8
// 10/2/2026 20:20:34


package rs.ac.bg.etf.pp1.ast;

public class Stmt_foreach extends SingleStatement {

    private ForeachBegin ForeachBegin;
    private ForeachLoop ForeachLoop;
    private ForeachBodyStart ForeachBodyStart;
    private Statement Statement;

    public Stmt_foreach (ForeachBegin ForeachBegin, ForeachLoop ForeachLoop, ForeachBodyStart ForeachBodyStart, Statement Statement) {
        this.ForeachBegin=ForeachBegin;
        if(ForeachBegin!=null) ForeachBegin.setParent(this);
        this.ForeachLoop=ForeachLoop;
        if(ForeachLoop!=null) ForeachLoop.setParent(this);
        this.ForeachBodyStart=ForeachBodyStart;
        if(ForeachBodyStart!=null) ForeachBodyStart.setParent(this);
        this.Statement=Statement;
        if(Statement!=null) Statement.setParent(this);
    }

    public ForeachBegin getForeachBegin() {
        return ForeachBegin;
    }

    public void setForeachBegin(ForeachBegin ForeachBegin) {
        this.ForeachBegin=ForeachBegin;
    }

    public ForeachLoop getForeachLoop() {
        return ForeachLoop;
    }

    public void setForeachLoop(ForeachLoop ForeachLoop) {
        this.ForeachLoop=ForeachLoop;
    }

    public ForeachBodyStart getForeachBodyStart() {
        return ForeachBodyStart;
    }

    public void setForeachBodyStart(ForeachBodyStart ForeachBodyStart) {
        this.ForeachBodyStart=ForeachBodyStart;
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
        if(ForeachBegin!=null) ForeachBegin.accept(visitor);
        if(ForeachLoop!=null) ForeachLoop.accept(visitor);
        if(ForeachBodyStart!=null) ForeachBodyStart.accept(visitor);
        if(Statement!=null) Statement.accept(visitor);
    }

    public void traverseTopDown(Visitor visitor) {
        accept(visitor);
        if(ForeachBegin!=null) ForeachBegin.traverseTopDown(visitor);
        if(ForeachLoop!=null) ForeachLoop.traverseTopDown(visitor);
        if(ForeachBodyStart!=null) ForeachBodyStart.traverseTopDown(visitor);
        if(Statement!=null) Statement.traverseTopDown(visitor);
    }

    public void traverseBottomUp(Visitor visitor) {
        if(ForeachBegin!=null) ForeachBegin.traverseBottomUp(visitor);
        if(ForeachLoop!=null) ForeachLoop.traverseBottomUp(visitor);
        if(ForeachBodyStart!=null) ForeachBodyStart.traverseBottomUp(visitor);
        if(Statement!=null) Statement.traverseBottomUp(visitor);
        accept(visitor);
    }

    public String toString(String tab) {
        StringBuffer buffer=new StringBuffer();
        buffer.append(tab);
        buffer.append("Stmt_foreach(\n");

        if(ForeachBegin!=null)
            buffer.append(ForeachBegin.toString("  "+tab));
        else
            buffer.append(tab+"  null");
        buffer.append("\n");

        if(ForeachLoop!=null)
            buffer.append(ForeachLoop.toString("  "+tab));
        else
            buffer.append(tab+"  null");
        buffer.append("\n");

        if(ForeachBodyStart!=null)
            buffer.append(ForeachBodyStart.toString("  "+tab));
        else
            buffer.append(tab+"  null");
        buffer.append("\n");

        if(Statement!=null)
            buffer.append(Statement.toString("  "+tab));
        else
            buffer.append(tab+"  null");
        buffer.append("\n");

        buffer.append(tab);
        buffer.append(") [Stmt_foreach]");
        return buffer.toString();
    }
}
