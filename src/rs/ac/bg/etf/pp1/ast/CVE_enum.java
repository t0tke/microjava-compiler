// generated with ast extension for cup
// version 0.8
// 10/2/2026 20:20:34


package rs.ac.bg.etf.pp1.ast;

public class CVE_enum extends ConVarEnumDecList {

    private ConVarEnumDecList ConVarEnumDecList;
    private EnumDecList EnumDecList;

    public CVE_enum (ConVarEnumDecList ConVarEnumDecList, EnumDecList EnumDecList) {
        this.ConVarEnumDecList=ConVarEnumDecList;
        if(ConVarEnumDecList!=null) ConVarEnumDecList.setParent(this);
        this.EnumDecList=EnumDecList;
        if(EnumDecList!=null) EnumDecList.setParent(this);
    }

    public ConVarEnumDecList getConVarEnumDecList() {
        return ConVarEnumDecList;
    }

    public void setConVarEnumDecList(ConVarEnumDecList ConVarEnumDecList) {
        this.ConVarEnumDecList=ConVarEnumDecList;
    }

    public EnumDecList getEnumDecList() {
        return EnumDecList;
    }

    public void setEnumDecList(EnumDecList EnumDecList) {
        this.EnumDecList=EnumDecList;
    }

    public void accept(Visitor visitor) {
        visitor.visit(this);
    }

    public void childrenAccept(Visitor visitor) {
        if(ConVarEnumDecList!=null) ConVarEnumDecList.accept(visitor);
        if(EnumDecList!=null) EnumDecList.accept(visitor);
    }

    public void traverseTopDown(Visitor visitor) {
        accept(visitor);
        if(ConVarEnumDecList!=null) ConVarEnumDecList.traverseTopDown(visitor);
        if(EnumDecList!=null) EnumDecList.traverseTopDown(visitor);
    }

    public void traverseBottomUp(Visitor visitor) {
        if(ConVarEnumDecList!=null) ConVarEnumDecList.traverseBottomUp(visitor);
        if(EnumDecList!=null) EnumDecList.traverseBottomUp(visitor);
        accept(visitor);
    }

    public String toString(String tab) {
        StringBuffer buffer=new StringBuffer();
        buffer.append(tab);
        buffer.append("CVE_enum(\n");

        if(ConVarEnumDecList!=null)
            buffer.append(ConVarEnumDecList.toString("  "+tab));
        else
            buffer.append(tab+"  null");
        buffer.append("\n");

        if(EnumDecList!=null)
            buffer.append(EnumDecList.toString("  "+tab));
        else
            buffer.append(tab+"  null");
        buffer.append("\n");

        buffer.append(tab);
        buffer.append(") [CVE_enum]");
        return buffer.toString();
    }
}
