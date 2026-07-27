// generated with ast extension for cup
// version 0.8
// 10/2/2026 20:20:35


package rs.ac.bg.etf.pp1.ast;

public class CondFact_relop extends CondFact {

    private ExprNoTern ExprNoTern;
    private Relop Relop;
    private ExprNoTern ExprNoTern1;

    public CondFact_relop (ExprNoTern ExprNoTern, Relop Relop, ExprNoTern ExprNoTern1) {
        this.ExprNoTern=ExprNoTern;
        if(ExprNoTern!=null) ExprNoTern.setParent(this);
        this.Relop=Relop;
        if(Relop!=null) Relop.setParent(this);
        this.ExprNoTern1=ExprNoTern1;
        if(ExprNoTern1!=null) ExprNoTern1.setParent(this);
    }

    public ExprNoTern getExprNoTern() {
        return ExprNoTern;
    }

    public void setExprNoTern(ExprNoTern ExprNoTern) {
        this.ExprNoTern=ExprNoTern;
    }

    public Relop getRelop() {
        return Relop;
    }

    public void setRelop(Relop Relop) {
        this.Relop=Relop;
    }

    public ExprNoTern getExprNoTern1() {
        return ExprNoTern1;
    }

    public void setExprNoTern1(ExprNoTern ExprNoTern1) {
        this.ExprNoTern1=ExprNoTern1;
    }

    public void accept(Visitor visitor) {
        visitor.visit(this);
    }

    public void childrenAccept(Visitor visitor) {
        if(ExprNoTern!=null) ExprNoTern.accept(visitor);
        if(Relop!=null) Relop.accept(visitor);
        if(ExprNoTern1!=null) ExprNoTern1.accept(visitor);
    }

    public void traverseTopDown(Visitor visitor) {
        accept(visitor);
        if(ExprNoTern!=null) ExprNoTern.traverseTopDown(visitor);
        if(Relop!=null) Relop.traverseTopDown(visitor);
        if(ExprNoTern1!=null) ExprNoTern1.traverseTopDown(visitor);
    }

    public void traverseBottomUp(Visitor visitor) {
        if(ExprNoTern!=null) ExprNoTern.traverseBottomUp(visitor);
        if(Relop!=null) Relop.traverseBottomUp(visitor);
        if(ExprNoTern1!=null) ExprNoTern1.traverseBottomUp(visitor);
        accept(visitor);
    }

    public String toString(String tab) {
        StringBuffer buffer=new StringBuffer();
        buffer.append(tab);
        buffer.append("CondFact_relop(\n");

        if(ExprNoTern!=null)
            buffer.append(ExprNoTern.toString("  "+tab));
        else
            buffer.append(tab+"  null");
        buffer.append("\n");

        if(Relop!=null)
            buffer.append(Relop.toString("  "+tab));
        else
            buffer.append(tab+"  null");
        buffer.append("\n");

        if(ExprNoTern1!=null)
            buffer.append(ExprNoTern1.toString("  "+tab));
        else
            buffer.append(tab+"  null");
        buffer.append("\n");

        buffer.append(tab);
        buffer.append(") [CondFact_relop]");
        return buffer.toString();
    }
}
