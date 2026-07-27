// generated with ast extension for cup
// version 0.8
// 10/2/2026 20:20:34


package rs.ac.bg.etf.pp1.ast;

public class MultiVarDecList_more extends MultiVarDecList {

    private MultiVarDecList MultiVarDecList;
    private VarDecList VarDecList;

    public MultiVarDecList_more (MultiVarDecList MultiVarDecList, VarDecList VarDecList) {
        this.MultiVarDecList=MultiVarDecList;
        if(MultiVarDecList!=null) MultiVarDecList.setParent(this);
        this.VarDecList=VarDecList;
        if(VarDecList!=null) VarDecList.setParent(this);
    }

    public MultiVarDecList getMultiVarDecList() {
        return MultiVarDecList;
    }

    public void setMultiVarDecList(MultiVarDecList MultiVarDecList) {
        this.MultiVarDecList=MultiVarDecList;
    }

    public VarDecList getVarDecList() {
        return VarDecList;
    }

    public void setVarDecList(VarDecList VarDecList) {
        this.VarDecList=VarDecList;
    }

    public void accept(Visitor visitor) {
        visitor.visit(this);
    }

    public void childrenAccept(Visitor visitor) {
        if(MultiVarDecList!=null) MultiVarDecList.accept(visitor);
        if(VarDecList!=null) VarDecList.accept(visitor);
    }

    public void traverseTopDown(Visitor visitor) {
        accept(visitor);
        if(MultiVarDecList!=null) MultiVarDecList.traverseTopDown(visitor);
        if(VarDecList!=null) VarDecList.traverseTopDown(visitor);
    }

    public void traverseBottomUp(Visitor visitor) {
        if(MultiVarDecList!=null) MultiVarDecList.traverseBottomUp(visitor);
        if(VarDecList!=null) VarDecList.traverseBottomUp(visitor);
        accept(visitor);
    }

    public String toString(String tab) {
        StringBuffer buffer=new StringBuffer();
        buffer.append(tab);
        buffer.append("MultiVarDecList_more(\n");

        if(MultiVarDecList!=null)
            buffer.append(MultiVarDecList.toString("  "+tab));
        else
            buffer.append(tab+"  null");
        buffer.append("\n");

        if(VarDecList!=null)
            buffer.append(VarDecList.toString("  "+tab));
        else
            buffer.append(tab+"  null");
        buffer.append("\n");

        buffer.append(tab);
        buffer.append(") [MultiVarDecList_more]");
        return buffer.toString();
    }
}
