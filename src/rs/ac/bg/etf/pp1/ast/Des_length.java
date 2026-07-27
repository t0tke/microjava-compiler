// generated with ast extension for cup
// version 0.8
// 10/2/2026 20:20:35


package rs.ac.bg.etf.pp1.ast;

public class Des_length extends Designator {

    private DesignatorArrayLength DesignatorArrayLength;

    public Des_length (DesignatorArrayLength DesignatorArrayLength) {
        this.DesignatorArrayLength=DesignatorArrayLength;
        if(DesignatorArrayLength!=null) DesignatorArrayLength.setParent(this);
    }

    public DesignatorArrayLength getDesignatorArrayLength() {
        return DesignatorArrayLength;
    }

    public void setDesignatorArrayLength(DesignatorArrayLength DesignatorArrayLength) {
        this.DesignatorArrayLength=DesignatorArrayLength;
    }

    public void accept(Visitor visitor) {
        visitor.visit(this);
    }

    public void childrenAccept(Visitor visitor) {
        if(DesignatorArrayLength!=null) DesignatorArrayLength.accept(visitor);
    }

    public void traverseTopDown(Visitor visitor) {
        accept(visitor);
        if(DesignatorArrayLength!=null) DesignatorArrayLength.traverseTopDown(visitor);
    }

    public void traverseBottomUp(Visitor visitor) {
        if(DesignatorArrayLength!=null) DesignatorArrayLength.traverseBottomUp(visitor);
        accept(visitor);
    }

    public String toString(String tab) {
        StringBuffer buffer=new StringBuffer();
        buffer.append(tab);
        buffer.append("Des_length(\n");

        if(DesignatorArrayLength!=null)
            buffer.append(DesignatorArrayLength.toString("  "+tab));
        else
            buffer.append(tab+"  null");
        buffer.append("\n");

        buffer.append(tab);
        buffer.append(") [Des_length]");
        return buffer.toString();
    }
}
