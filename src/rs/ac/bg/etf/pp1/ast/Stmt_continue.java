// generated with ast extension for cup
// version 0.8
// 10/2/2026 20:20:34


package rs.ac.bg.etf.pp1.ast;

public class Stmt_continue extends SingleStatement {

    public Stmt_continue () {
    }

    public void accept(Visitor visitor) {
        visitor.visit(this);
    }

    public void childrenAccept(Visitor visitor) {
    }

    public void traverseTopDown(Visitor visitor) {
        accept(visitor);
    }

    public void traverseBottomUp(Visitor visitor) {
        accept(visitor);
    }

    public String toString(String tab) {
        StringBuffer buffer=new StringBuffer();
        buffer.append(tab);
        buffer.append("Stmt_continue(\n");

        buffer.append(tab);
        buffer.append(") [Stmt_continue]");
        return buffer.toString();
    }
}
