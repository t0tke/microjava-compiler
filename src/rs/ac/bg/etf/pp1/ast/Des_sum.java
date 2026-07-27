// generated with ast extension for cup
// version 0.8
// 10/2/2026 20:20:35


package rs.ac.bg.etf.pp1.ast;

public class Des_sum extends Designator {

    private DesignatorArraySum DesignatorArraySum;

    public Des_sum (DesignatorArraySum DesignatorArraySum) {
        this.DesignatorArraySum=DesignatorArraySum;
        if(DesignatorArraySum!=null) DesignatorArraySum.setParent(this);
    }

    public DesignatorArraySum getDesignatorArraySum() {
        return DesignatorArraySum;
    }

    public void setDesignatorArraySum(DesignatorArraySum DesignatorArraySum) {
        this.DesignatorArraySum=DesignatorArraySum;
    }

    public void accept(Visitor visitor) {
        visitor.visit(this);
    }

    public void childrenAccept(Visitor visitor) {
        if(DesignatorArraySum!=null) DesignatorArraySum.accept(visitor);
    }

    public void traverseTopDown(Visitor visitor) {
        accept(visitor);
        if(DesignatorArraySum!=null) DesignatorArraySum.traverseTopDown(visitor);
    }

    public void traverseBottomUp(Visitor visitor) {
        if(DesignatorArraySum!=null) DesignatorArraySum.traverseBottomUp(visitor);
        accept(visitor);
    }

    public String toString(String tab) {
        StringBuffer buffer=new StringBuffer();
        buffer.append(tab);
        buffer.append("Des_sum(\n");

        if(DesignatorArraySum!=null)
            buffer.append(DesignatorArraySum.toString("  "+tab));
        else
            buffer.append(tab+"  null");
        buffer.append("\n");

        buffer.append(tab);
        buffer.append(") [Des_sum]");
        return buffer.toString();
    }
}
