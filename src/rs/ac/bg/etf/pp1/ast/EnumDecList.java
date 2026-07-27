// generated with ast extension for cup
// version 0.8
// 10/2/2026 20:20:34


package rs.ac.bg.etf.pp1.ast;

public class EnumDecList implements SyntaxNode {

    private SyntaxNode parent;
    private int line;
    private EnumDecName EnumDecName;
    private EnumDec EnumDec;
    private EnumDecMore EnumDecMore;

    public EnumDecList (EnumDecName EnumDecName, EnumDec EnumDec, EnumDecMore EnumDecMore) {
        this.EnumDecName=EnumDecName;
        if(EnumDecName!=null) EnumDecName.setParent(this);
        this.EnumDec=EnumDec;
        if(EnumDec!=null) EnumDec.setParent(this);
        this.EnumDecMore=EnumDecMore;
        if(EnumDecMore!=null) EnumDecMore.setParent(this);
    }

    public EnumDecName getEnumDecName() {
        return EnumDecName;
    }

    public void setEnumDecName(EnumDecName EnumDecName) {
        this.EnumDecName=EnumDecName;
    }

    public EnumDec getEnumDec() {
        return EnumDec;
    }

    public void setEnumDec(EnumDec EnumDec) {
        this.EnumDec=EnumDec;
    }

    public EnumDecMore getEnumDecMore() {
        return EnumDecMore;
    }

    public void setEnumDecMore(EnumDecMore EnumDecMore) {
        this.EnumDecMore=EnumDecMore;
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
        if(EnumDecName!=null) EnumDecName.accept(visitor);
        if(EnumDec!=null) EnumDec.accept(visitor);
        if(EnumDecMore!=null) EnumDecMore.accept(visitor);
    }

    public void traverseTopDown(Visitor visitor) {
        accept(visitor);
        if(EnumDecName!=null) EnumDecName.traverseTopDown(visitor);
        if(EnumDec!=null) EnumDec.traverseTopDown(visitor);
        if(EnumDecMore!=null) EnumDecMore.traverseTopDown(visitor);
    }

    public void traverseBottomUp(Visitor visitor) {
        if(EnumDecName!=null) EnumDecName.traverseBottomUp(visitor);
        if(EnumDec!=null) EnumDec.traverseBottomUp(visitor);
        if(EnumDecMore!=null) EnumDecMore.traverseBottomUp(visitor);
        accept(visitor);
    }

    public String toString(String tab) {
        StringBuffer buffer=new StringBuffer();
        buffer.append(tab);
        buffer.append("EnumDecList(\n");

        if(EnumDecName!=null)
            buffer.append(EnumDecName.toString("  "+tab));
        else
            buffer.append(tab+"  null");
        buffer.append("\n");

        if(EnumDec!=null)
            buffer.append(EnumDec.toString("  "+tab));
        else
            buffer.append(tab+"  null");
        buffer.append("\n");

        if(EnumDecMore!=null)
            buffer.append(EnumDecMore.toString("  "+tab));
        else
            buffer.append(tab+"  null");
        buffer.append("\n");

        buffer.append(tab);
        buffer.append(") [EnumDecList]");
        return buffer.toString();
    }
}
