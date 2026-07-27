// generated with ast extension for cup
// version 0.8
// 10/2/2026 20:20:34


package rs.ac.bg.etf.pp1.ast;

public class EnumDecMore_more extends EnumDecMore {

    private EnumDec EnumDec;
    private EnumDecMore EnumDecMore;

    public EnumDecMore_more (EnumDec EnumDec, EnumDecMore EnumDecMore) {
        this.EnumDec=EnumDec;
        if(EnumDec!=null) EnumDec.setParent(this);
        this.EnumDecMore=EnumDecMore;
        if(EnumDecMore!=null) EnumDecMore.setParent(this);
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

    public void accept(Visitor visitor) {
        visitor.visit(this);
    }

    public void childrenAccept(Visitor visitor) {
        if(EnumDec!=null) EnumDec.accept(visitor);
        if(EnumDecMore!=null) EnumDecMore.accept(visitor);
    }

    public void traverseTopDown(Visitor visitor) {
        accept(visitor);
        if(EnumDec!=null) EnumDec.traverseTopDown(visitor);
        if(EnumDecMore!=null) EnumDecMore.traverseTopDown(visitor);
    }

    public void traverseBottomUp(Visitor visitor) {
        if(EnumDec!=null) EnumDec.traverseBottomUp(visitor);
        if(EnumDecMore!=null) EnumDecMore.traverseBottomUp(visitor);
        accept(visitor);
    }

    public String toString(String tab) {
        StringBuffer buffer=new StringBuffer();
        buffer.append(tab);
        buffer.append("EnumDecMore_more(\n");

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
        buffer.append(") [EnumDecMore_more]");
        return buffer.toString();
    }
}
