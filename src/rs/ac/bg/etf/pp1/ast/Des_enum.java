// generated with ast extension for cup
// version 0.8
// 10/2/2026 20:20:35


package rs.ac.bg.etf.pp1.ast;

public class Des_enum extends Designator {

    private DesignatorEnumName DesignatorEnumName;
    private String I2;

    public Des_enum (DesignatorEnumName DesignatorEnumName, String I2) {
        this.DesignatorEnumName=DesignatorEnumName;
        if(DesignatorEnumName!=null) DesignatorEnumName.setParent(this);
        this.I2=I2;
    }

    public DesignatorEnumName getDesignatorEnumName() {
        return DesignatorEnumName;
    }

    public void setDesignatorEnumName(DesignatorEnumName DesignatorEnumName) {
        this.DesignatorEnumName=DesignatorEnumName;
    }

    public String getI2() {
        return I2;
    }

    public void setI2(String I2) {
        this.I2=I2;
    }

    public void accept(Visitor visitor) {
        visitor.visit(this);
    }

    public void childrenAccept(Visitor visitor) {
        if(DesignatorEnumName!=null) DesignatorEnumName.accept(visitor);
    }

    public void traverseTopDown(Visitor visitor) {
        accept(visitor);
        if(DesignatorEnumName!=null) DesignatorEnumName.traverseTopDown(visitor);
    }

    public void traverseBottomUp(Visitor visitor) {
        if(DesignatorEnumName!=null) DesignatorEnumName.traverseBottomUp(visitor);
        accept(visitor);
    }

    public String toString(String tab) {
        StringBuffer buffer=new StringBuffer();
        buffer.append(tab);
        buffer.append("Des_enum(\n");

        if(DesignatorEnumName!=null)
            buffer.append(DesignatorEnumName.toString("  "+tab));
        else
            buffer.append(tab+"  null");
        buffer.append("\n");

        buffer.append(" "+tab+I2);
        buffer.append("\n");

        buffer.append(tab);
        buffer.append(") [Des_enum]");
        return buffer.toString();
    }
}
