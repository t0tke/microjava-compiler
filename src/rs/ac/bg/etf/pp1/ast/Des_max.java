// generated with ast extension for cup
// version 0.8
// 10/2/2026 20:20:35


package rs.ac.bg.etf.pp1.ast;

public class Des_max extends Designator {

    private DesignatorArrayMax DesignatorArrayMax;

    public Des_max (DesignatorArrayMax DesignatorArrayMax) {
        this.DesignatorArrayMax=DesignatorArrayMax;
        if(DesignatorArrayMax!=null) DesignatorArrayMax.setParent(this);
    }

    public DesignatorArrayMax getDesignatorArrayMax() {
        return DesignatorArrayMax;
    }

    public void setDesignatorArrayMax(DesignatorArrayMax DesignatorArrayMax) {
        this.DesignatorArrayMax=DesignatorArrayMax;
    }

    public void accept(Visitor visitor) {
        visitor.visit(this);
    }

    public void childrenAccept(Visitor visitor) {
        if(DesignatorArrayMax!=null) DesignatorArrayMax.accept(visitor);
    }

    public void traverseTopDown(Visitor visitor) {
        accept(visitor);
        if(DesignatorArrayMax!=null) DesignatorArrayMax.traverseTopDown(visitor);
    }

    public void traverseBottomUp(Visitor visitor) {
        if(DesignatorArrayMax!=null) DesignatorArrayMax.traverseBottomUp(visitor);
        accept(visitor);
    }

    public String toString(String tab) {
        StringBuffer buffer=new StringBuffer();
        buffer.append(tab);
        buffer.append("Des_max(\n");

        if(DesignatorArrayMax!=null)
            buffer.append(DesignatorArrayMax.toString("  "+tab));
        else
            buffer.append(tab+"  null");
        buffer.append("\n");

        buffer.append(tab);
        buffer.append(") [Des_max]");
        return buffer.toString();
    }
}
