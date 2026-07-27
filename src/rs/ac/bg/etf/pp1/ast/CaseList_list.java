// generated with ast extension for cup
// version 0.8
// 10/2/2026 20:20:35


package rs.ac.bg.etf.pp1.ast;

public class CaseList_list extends CaseList {

    private CaseList CaseList;
    private SwCase SwCase;

    public CaseList_list (CaseList CaseList, SwCase SwCase) {
        this.CaseList=CaseList;
        if(CaseList!=null) CaseList.setParent(this);
        this.SwCase=SwCase;
        if(SwCase!=null) SwCase.setParent(this);
    }

    public CaseList getCaseList() {
        return CaseList;
    }

    public void setCaseList(CaseList CaseList) {
        this.CaseList=CaseList;
    }

    public SwCase getSwCase() {
        return SwCase;
    }

    public void setSwCase(SwCase SwCase) {
        this.SwCase=SwCase;
    }

    public void accept(Visitor visitor) {
        visitor.visit(this);
    }

    public void childrenAccept(Visitor visitor) {
        if(CaseList!=null) CaseList.accept(visitor);
        if(SwCase!=null) SwCase.accept(visitor);
    }

    public void traverseTopDown(Visitor visitor) {
        accept(visitor);
        if(CaseList!=null) CaseList.traverseTopDown(visitor);
        if(SwCase!=null) SwCase.traverseTopDown(visitor);
    }

    public void traverseBottomUp(Visitor visitor) {
        if(CaseList!=null) CaseList.traverseBottomUp(visitor);
        if(SwCase!=null) SwCase.traverseBottomUp(visitor);
        accept(visitor);
    }

    public String toString(String tab) {
        StringBuffer buffer=new StringBuffer();
        buffer.append(tab);
        buffer.append("CaseList_list(\n");

        if(CaseList!=null)
            buffer.append(CaseList.toString("  "+tab));
        else
            buffer.append(tab+"  null");
        buffer.append("\n");

        if(SwCase!=null)
            buffer.append(SwCase.toString("  "+tab));
        else
            buffer.append(tab+"  null");
        buffer.append("\n");

        buffer.append(tab);
        buffer.append(") [CaseList_list]");
        return buffer.toString();
    }
}
