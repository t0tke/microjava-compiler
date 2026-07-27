// generated with ast extension for cup
// version 0.8
// 10/2/2026 20:20:34


package rs.ac.bg.etf.pp1.ast;

public class EnumDec implements SyntaxNode {

    private SyntaxNode parent;
    private int line;
    private String I1;
    private EnumAssignNumber EnumAssignNumber;

    public EnumDec (String I1, EnumAssignNumber EnumAssignNumber) {
        this.I1=I1;
        this.EnumAssignNumber=EnumAssignNumber;
        if(EnumAssignNumber!=null) EnumAssignNumber.setParent(this);
    }

    public String getI1() {
        return I1;
    }

    public void setI1(String I1) {
        this.I1=I1;
    }

    public EnumAssignNumber getEnumAssignNumber() {
        return EnumAssignNumber;
    }

    public void setEnumAssignNumber(EnumAssignNumber EnumAssignNumber) {
        this.EnumAssignNumber=EnumAssignNumber;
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
        if(EnumAssignNumber!=null) EnumAssignNumber.accept(visitor);
    }

    public void traverseTopDown(Visitor visitor) {
        accept(visitor);
        if(EnumAssignNumber!=null) EnumAssignNumber.traverseTopDown(visitor);
    }

    public void traverseBottomUp(Visitor visitor) {
        if(EnumAssignNumber!=null) EnumAssignNumber.traverseBottomUp(visitor);
        accept(visitor);
    }

    public String toString(String tab) {
        StringBuffer buffer=new StringBuffer();
        buffer.append(tab);
        buffer.append("EnumDec(\n");

        buffer.append(" "+tab+I1);
        buffer.append("\n");

        if(EnumAssignNumber!=null)
            buffer.append(EnumAssignNumber.toString("  "+tab));
        else
            buffer.append(tab+"  null");
        buffer.append("\n");

        buffer.append(tab);
        buffer.append(") [EnumDec]");
        return buffer.toString();
    }
}
