// generated with ast extension for cup
// version 0.8
// 10/2/2026 20:20:34


package rs.ac.bg.etf.pp1.ast;

public class ConDecMore_more extends ConDecMore {

    private ConDec ConDec;
    private ConDecMore ConDecMore;

    public ConDecMore_more (ConDec ConDec, ConDecMore ConDecMore) {
        this.ConDec=ConDec;
        if(ConDec!=null) ConDec.setParent(this);
        this.ConDecMore=ConDecMore;
        if(ConDecMore!=null) ConDecMore.setParent(this);
    }

    public ConDec getConDec() {
        return ConDec;
    }

    public void setConDec(ConDec ConDec) {
        this.ConDec=ConDec;
    }

    public ConDecMore getConDecMore() {
        return ConDecMore;
    }

    public void setConDecMore(ConDecMore ConDecMore) {
        this.ConDecMore=ConDecMore;
    }

    public void accept(Visitor visitor) {
        visitor.visit(this);
    }

    public void childrenAccept(Visitor visitor) {
        if(ConDec!=null) ConDec.accept(visitor);
        if(ConDecMore!=null) ConDecMore.accept(visitor);
    }

    public void traverseTopDown(Visitor visitor) {
        accept(visitor);
        if(ConDec!=null) ConDec.traverseTopDown(visitor);
        if(ConDecMore!=null) ConDecMore.traverseTopDown(visitor);
    }

    public void traverseBottomUp(Visitor visitor) {
        if(ConDec!=null) ConDec.traverseBottomUp(visitor);
        if(ConDecMore!=null) ConDecMore.traverseBottomUp(visitor);
        accept(visitor);
    }

    public String toString(String tab) {
        StringBuffer buffer=new StringBuffer();
        buffer.append(tab);
        buffer.append("ConDecMore_more(\n");

        if(ConDec!=null)
            buffer.append(ConDec.toString("  "+tab));
        else
            buffer.append(tab+"  null");
        buffer.append("\n");

        if(ConDecMore!=null)
            buffer.append(ConDecMore.toString("  "+tab));
        else
            buffer.append(tab+"  null");
        buffer.append("\n");

        buffer.append(tab);
        buffer.append(") [ConDecMore_more]");
        return buffer.toString();
    }
}
