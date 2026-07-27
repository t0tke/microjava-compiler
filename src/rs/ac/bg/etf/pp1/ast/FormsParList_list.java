// generated with ast extension for cup
// version 0.8
// 10/2/2026 20:20:34


package rs.ac.bg.etf.pp1.ast;

public class FormsParList_list extends FormsParList {

    private FormsPar FormsPar;
    private FormsParMore FormsParMore;

    public FormsParList_list (FormsPar FormsPar, FormsParMore FormsParMore) {
        this.FormsPar=FormsPar;
        if(FormsPar!=null) FormsPar.setParent(this);
        this.FormsParMore=FormsParMore;
        if(FormsParMore!=null) FormsParMore.setParent(this);
    }

    public FormsPar getFormsPar() {
        return FormsPar;
    }

    public void setFormsPar(FormsPar FormsPar) {
        this.FormsPar=FormsPar;
    }

    public FormsParMore getFormsParMore() {
        return FormsParMore;
    }

    public void setFormsParMore(FormsParMore FormsParMore) {
        this.FormsParMore=FormsParMore;
    }

    public void accept(Visitor visitor) {
        visitor.visit(this);
    }

    public void childrenAccept(Visitor visitor) {
        if(FormsPar!=null) FormsPar.accept(visitor);
        if(FormsParMore!=null) FormsParMore.accept(visitor);
    }

    public void traverseTopDown(Visitor visitor) {
        accept(visitor);
        if(FormsPar!=null) FormsPar.traverseTopDown(visitor);
        if(FormsParMore!=null) FormsParMore.traverseTopDown(visitor);
    }

    public void traverseBottomUp(Visitor visitor) {
        if(FormsPar!=null) FormsPar.traverseBottomUp(visitor);
        if(FormsParMore!=null) FormsParMore.traverseBottomUp(visitor);
        accept(visitor);
    }

    public String toString(String tab) {
        StringBuffer buffer=new StringBuffer();
        buffer.append(tab);
        buffer.append("FormsParList_list(\n");

        if(FormsPar!=null)
            buffer.append(FormsPar.toString("  "+tab));
        else
            buffer.append(tab+"  null");
        buffer.append("\n");

        if(FormsParMore!=null)
            buffer.append(FormsParMore.toString("  "+tab));
        else
            buffer.append(tab+"  null");
        buffer.append("\n");

        buffer.append(tab);
        buffer.append(") [FormsParList_list]");
        return buffer.toString();
    }
}
