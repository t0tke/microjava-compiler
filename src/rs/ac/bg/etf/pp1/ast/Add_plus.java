// generated with ast extension for cup
// version 0.8
// 10/2/2026 20:20:35


package rs.ac.bg.etf.pp1.ast;

public class Add_plus extends Addop {

    public Add_plus () {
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
        buffer.append("Add_plus(\n");

        buffer.append(tab);
        buffer.append(") [Add_plus]");
        return buffer.toString();
    }
}
