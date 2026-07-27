// generated with ast extension for cup
// version 0.8
// 10/2/2026 20:20:34


package rs.ac.bg.etf.pp1.ast;

public class Stmt_for extends SingleStatement {

    private ForBegin ForBegin;
    private ForDesignatorStmt ForDesignatorStmt;
    private ForCondBegin ForCondBegin;
    private ForCondition ForCondition;
    private ForUpdateBegin ForUpdateBegin;
    private ForDesignatorStmt ForDesignatorStmt1;
    private ForBodyBegin ForBodyBegin;
    private Statement Statement;

    public Stmt_for (ForBegin ForBegin, ForDesignatorStmt ForDesignatorStmt, ForCondBegin ForCondBegin, ForCondition ForCondition, ForUpdateBegin ForUpdateBegin, ForDesignatorStmt ForDesignatorStmt1, ForBodyBegin ForBodyBegin, Statement Statement) {
        this.ForBegin=ForBegin;
        if(ForBegin!=null) ForBegin.setParent(this);
        this.ForDesignatorStmt=ForDesignatorStmt;
        if(ForDesignatorStmt!=null) ForDesignatorStmt.setParent(this);
        this.ForCondBegin=ForCondBegin;
        if(ForCondBegin!=null) ForCondBegin.setParent(this);
        this.ForCondition=ForCondition;
        if(ForCondition!=null) ForCondition.setParent(this);
        this.ForUpdateBegin=ForUpdateBegin;
        if(ForUpdateBegin!=null) ForUpdateBegin.setParent(this);
        this.ForDesignatorStmt1=ForDesignatorStmt1;
        if(ForDesignatorStmt1!=null) ForDesignatorStmt1.setParent(this);
        this.ForBodyBegin=ForBodyBegin;
        if(ForBodyBegin!=null) ForBodyBegin.setParent(this);
        this.Statement=Statement;
        if(Statement!=null) Statement.setParent(this);
    }

    public ForBegin getForBegin() {
        return ForBegin;
    }

    public void setForBegin(ForBegin ForBegin) {
        this.ForBegin=ForBegin;
    }

    public ForDesignatorStmt getForDesignatorStmt() {
        return ForDesignatorStmt;
    }

    public void setForDesignatorStmt(ForDesignatorStmt ForDesignatorStmt) {
        this.ForDesignatorStmt=ForDesignatorStmt;
    }

    public ForCondBegin getForCondBegin() {
        return ForCondBegin;
    }

    public void setForCondBegin(ForCondBegin ForCondBegin) {
        this.ForCondBegin=ForCondBegin;
    }

    public ForCondition getForCondition() {
        return ForCondition;
    }

    public void setForCondition(ForCondition ForCondition) {
        this.ForCondition=ForCondition;
    }

    public ForUpdateBegin getForUpdateBegin() {
        return ForUpdateBegin;
    }

    public void setForUpdateBegin(ForUpdateBegin ForUpdateBegin) {
        this.ForUpdateBegin=ForUpdateBegin;
    }

    public ForDesignatorStmt getForDesignatorStmt1() {
        return ForDesignatorStmt1;
    }

    public void setForDesignatorStmt1(ForDesignatorStmt ForDesignatorStmt1) {
        this.ForDesignatorStmt1=ForDesignatorStmt1;
    }

    public ForBodyBegin getForBodyBegin() {
        return ForBodyBegin;
    }

    public void setForBodyBegin(ForBodyBegin ForBodyBegin) {
        this.ForBodyBegin=ForBodyBegin;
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
        if(ForBegin!=null) ForBegin.accept(visitor);
        if(ForDesignatorStmt!=null) ForDesignatorStmt.accept(visitor);
        if(ForCondBegin!=null) ForCondBegin.accept(visitor);
        if(ForCondition!=null) ForCondition.accept(visitor);
        if(ForUpdateBegin!=null) ForUpdateBegin.accept(visitor);
        if(ForDesignatorStmt1!=null) ForDesignatorStmt1.accept(visitor);
        if(ForBodyBegin!=null) ForBodyBegin.accept(visitor);
        if(Statement!=null) Statement.accept(visitor);
    }

    public void traverseTopDown(Visitor visitor) {
        accept(visitor);
        if(ForBegin!=null) ForBegin.traverseTopDown(visitor);
        if(ForDesignatorStmt!=null) ForDesignatorStmt.traverseTopDown(visitor);
        if(ForCondBegin!=null) ForCondBegin.traverseTopDown(visitor);
        if(ForCondition!=null) ForCondition.traverseTopDown(visitor);
        if(ForUpdateBegin!=null) ForUpdateBegin.traverseTopDown(visitor);
        if(ForDesignatorStmt1!=null) ForDesignatorStmt1.traverseTopDown(visitor);
        if(ForBodyBegin!=null) ForBodyBegin.traverseTopDown(visitor);
        if(Statement!=null) Statement.traverseTopDown(visitor);
    }

    public void traverseBottomUp(Visitor visitor) {
        if(ForBegin!=null) ForBegin.traverseBottomUp(visitor);
        if(ForDesignatorStmt!=null) ForDesignatorStmt.traverseBottomUp(visitor);
        if(ForCondBegin!=null) ForCondBegin.traverseBottomUp(visitor);
        if(ForCondition!=null) ForCondition.traverseBottomUp(visitor);
        if(ForUpdateBegin!=null) ForUpdateBegin.traverseBottomUp(visitor);
        if(ForDesignatorStmt1!=null) ForDesignatorStmt1.traverseBottomUp(visitor);
        if(ForBodyBegin!=null) ForBodyBegin.traverseBottomUp(visitor);
        if(Statement!=null) Statement.traverseBottomUp(visitor);
        accept(visitor);
    }

    public String toString(String tab) {
        StringBuffer buffer=new StringBuffer();
        buffer.append(tab);
        buffer.append("Stmt_for(\n");

        if(ForBegin!=null)
            buffer.append(ForBegin.toString("  "+tab));
        else
            buffer.append(tab+"  null");
        buffer.append("\n");

        if(ForDesignatorStmt!=null)
            buffer.append(ForDesignatorStmt.toString("  "+tab));
        else
            buffer.append(tab+"  null");
        buffer.append("\n");

        if(ForCondBegin!=null)
            buffer.append(ForCondBegin.toString("  "+tab));
        else
            buffer.append(tab+"  null");
        buffer.append("\n");

        if(ForCondition!=null)
            buffer.append(ForCondition.toString("  "+tab));
        else
            buffer.append(tab+"  null");
        buffer.append("\n");

        if(ForUpdateBegin!=null)
            buffer.append(ForUpdateBegin.toString("  "+tab));
        else
            buffer.append(tab+"  null");
        buffer.append("\n");

        if(ForDesignatorStmt1!=null)
            buffer.append(ForDesignatorStmt1.toString("  "+tab));
        else
            buffer.append(tab+"  null");
        buffer.append("\n");

        if(ForBodyBegin!=null)
            buffer.append(ForBodyBegin.toString("  "+tab));
        else
            buffer.append(tab+"  null");
        buffer.append("\n");

        if(Statement!=null)
            buffer.append(Statement.toString("  "+tab));
        else
            buffer.append(tab+"  null");
        buffer.append("\n");

        buffer.append(tab);
        buffer.append(") [Stmt_for]");
        return buffer.toString();
    }
}
