// generated with ast extension for cup
// version 0.8
// 10/2/2026 20:20:35


package rs.ac.bg.etf.pp1.ast;

public class ActParsList_pars extends ActParsList {

    private ActParListStart ActParListStart;
    private ActPars ActPars;
    private ActParsMore ActParsMore;

    public ActParsList_pars (ActParListStart ActParListStart, ActPars ActPars, ActParsMore ActParsMore) {
        this.ActParListStart=ActParListStart;
        if(ActParListStart!=null) ActParListStart.setParent(this);
        this.ActPars=ActPars;
        if(ActPars!=null) ActPars.setParent(this);
        this.ActParsMore=ActParsMore;
        if(ActParsMore!=null) ActParsMore.setParent(this);
    }

    public ActParListStart getActParListStart() {
        return ActParListStart;
    }

    public void setActParListStart(ActParListStart ActParListStart) {
        this.ActParListStart=ActParListStart;
    }

    public ActPars getActPars() {
        return ActPars;
    }

    public void setActPars(ActPars ActPars) {
        this.ActPars=ActPars;
    }

    public ActParsMore getActParsMore() {
        return ActParsMore;
    }

    public void setActParsMore(ActParsMore ActParsMore) {
        this.ActParsMore=ActParsMore;
    }

    public void accept(Visitor visitor) {
        visitor.visit(this);
    }

    public void childrenAccept(Visitor visitor) {
        if(ActParListStart!=null) ActParListStart.accept(visitor);
        if(ActPars!=null) ActPars.accept(visitor);
        if(ActParsMore!=null) ActParsMore.accept(visitor);
    }

    public void traverseTopDown(Visitor visitor) {
        accept(visitor);
        if(ActParListStart!=null) ActParListStart.traverseTopDown(visitor);
        if(ActPars!=null) ActPars.traverseTopDown(visitor);
        if(ActParsMore!=null) ActParsMore.traverseTopDown(visitor);
    }

    public void traverseBottomUp(Visitor visitor) {
        if(ActParListStart!=null) ActParListStart.traverseBottomUp(visitor);
        if(ActPars!=null) ActPars.traverseBottomUp(visitor);
        if(ActParsMore!=null) ActParsMore.traverseBottomUp(visitor);
        accept(visitor);
    }

    public String toString(String tab) {
        StringBuffer buffer=new StringBuffer();
        buffer.append(tab);
        buffer.append("ActParsList_pars(\n");

        if(ActParListStart!=null)
            buffer.append(ActParListStart.toString("  "+tab));
        else
            buffer.append(tab+"  null");
        buffer.append("\n");

        if(ActPars!=null)
            buffer.append(ActPars.toString("  "+tab));
        else
            buffer.append(tab+"  null");
        buffer.append("\n");

        if(ActParsMore!=null)
            buffer.append(ActParsMore.toString("  "+tab));
        else
            buffer.append(tab+"  null");
        buffer.append("\n");

        buffer.append(tab);
        buffer.append(") [ActParsList_pars]");
        return buffer.toString();
    }
}
