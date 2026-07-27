package rs.ac.bg.etf.pp1;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Stack;

import org.apache.log4j.Logger;

import rs.ac.bg.etf.pp1.ast.*;
import rs.etf.pp1.mj.runtime.Code;
import rs.etf.pp1.symboltable.Tab;
import rs.etf.pp1.symboltable.concepts.Obj;
import rs.etf.pp1.symboltable.concepts.Struct;

public class SemAnalyzer extends VisitorAdaptor {
	
	private boolean errorDetected = false;
	Logger log = Logger.getLogger(getClass());
	private Obj currentProgram;
	private Struct currentType;
	private int constant;
	private Struct constantType;
	private Struct boolType = Tab.find("bool").getType();
	private Obj currentMethod;
	private Obj mainMethod;
	private Obj currentEnum;
	private Integer enumVal;
	private boolean returnHappend;
	private int inCase = 0;
	private int loopCnt = 0;
	private Stack<HashSet<Integer>> switchCases = new Stack<>();
	int nVars;
	private Stack<String> gotoStack = new Stack();
	private int loopCntForeach = 0;
	public HashMap<ForeachLoop, Obj> foreachCounterObjs = new HashMap<>();
	private int doWhileCnt;
	
	private String foreachCounterName(ForeachLoop node) {
	    return "$foreach_i_" + node.getLine() + "_" + node.getI1();
	}
	
	
	/* =========================================================
	 * LOG MESSAGES
	 * ========================================================= */
	
	public void report_error(String message, SyntaxNode info) {
    	errorDetected = true;
    	StringBuilder msg = new StringBuilder(message); 
    	int line = (info == null) ? 0 : info.getLine();
    	if (line != 0)
            msg.append (" na liniji ").append(line);
        log.error(msg.toString());
    }
	
	public void report_info(String message, SyntaxNode info) {
    	StringBuilder msg = new StringBuilder(message); 
    	int line = (info == null) ? 0 : info.getLine();
    	if (line != 0)
            msg.append (" na liniji ").append(line);
        log.info(msg.toString());
    }
	
	public boolean passed() {
		return !errorDetected;
	}
	
	
	/* =========================================================
	 * SEMANTIC PASS CODE
	 * ========================================================= */
	
	@Override
	public void visit(ProgramName programName) {
		currentProgram = Tab.insert(Obj.Prog, programName.getI1(), Tab.noType);
		Tab.openScope();
	}
	
	@Override
	public void visit(Program program) {
		nVars = Tab.currentScope().getnVars();
		Tab.chainLocalSymbols(currentProgram);
		Tab.closeScope();
		currentProgram=null; 
		
		if (mainMethod == null || mainMethod.getLevel() > 0) {
			report_error("Program nema adekvatnu main metodu", program);
		} 
	}
	
	
	/* =========================================================
	 * CONST DECLARATIONS
	 * ========================================================= */
	
	@Override
	public void visit(ConDec conDec) {
		Obj conObj = Tab.find(conDec.getI1());
		if(conObj != Tab.noObj) {
			report_error("Dvostruka definicija konstante: " + conDec.getI1(), conDec);
		}
		else {
			if(constantType.assignableTo(currentType)) {
				conObj = Tab.insert(Obj.Con, conDec.getI1(), currentType);
				conObj.setAdr(constant);
			}	
			else {
				report_error("Neadekvatna dodela konstanti: " + conDec.getI1(), conDec);
			}
		}
	}
	
	@Override
	public void visit(Const_n constant_n) {
		constant = constant_n.getN1();
		constantType = Tab.intType;
	}
	
	@Override
	public void visit(Const_c constant_c) {
		constant = constant_c.getC1();
		constantType = Tab.charType;
	}
	
	@Override
	public void visit(Const_b constant_b) {
		constant = constant_b.getB1();
		constantType = boolType;
	}
	
	
	/* =========================================================
	 * VAR DECLARATIONS
	 * ========================================================= */
	
	@Override
	public void visit(VarDec_var varDec_var) {
		Obj varObj=null;
		if(currentMethod == null)
			varObj = Tab.find(varDec_var.getI1());
		else
			varObj = Tab.currentScope().findSymbol(varDec_var.getI1());

		if(varObj == null || varObj == Tab.noObj) {
			varObj = Tab.insert(Obj.Var, varDec_var.getI1(), currentType);
		}
		else {
			report_error("Dvostruka definicija promenljiva: " + varDec_var.getI1(), varDec_var);
		}
	}
	
	@Override
	public void visit(VarDec_array varDec_array) {
		Obj varObj=null;
		if(currentMethod == null)
			varObj = Tab.find(varDec_array.getI1());
		else
			varObj = Tab.currentScope().findSymbol(varDec_array.getI1());
		
		if(varObj == null || varObj == Tab.noObj) {
			varObj = Tab.insert(Obj.Var, varDec_array.getI1(), new Struct(Struct.Array, currentType));
		}
		else {
			report_error("Dvostruka definicija promenljiva: " + varDec_array.getI1(), varDec_array);
		}
	}
	
	
	/* =========================================================
	 * ENUM DECLARATIONS
	 * ========================================================= */
	
	@Override
	public void visit(EnumDecName enumDecName) {
		currentEnum = Tab.find(enumDecName.getI1());
		if(currentEnum != Tab.noObj) {
			report_error("Dvostruka definicija enuma: " + enumDecName.getI1(), enumDecName);
		}
		else {
			currentEnum = Tab.insert(Obj.Type, enumDecName.getI1(), new Struct(Struct.Enum));
		}
		enumVal = 0;
		Tab.openScope();
	}
	
	@Override
	public void visit(EnumDecList enumDecList) {
		Tab.chainLocalSymbols(currentEnum);
		Tab.closeScope();
		currentEnum = null;
	}
	
	@Override
	public void visit(EnumDec enumDec) {
		Obj varObj = null;
		if (currentEnum == null) {
			report_error("Semanticka greska. [EnumDecl]", enumDec);
		} else
			varObj = Tab.currentScope().findSymbol(enumDec.getI1());
		
		if (varObj == null || varObj == Tab.noObj) {
			
			if (Tab.currentScope().getLocals() != null) {
				for (Obj o : Tab.currentScope().getLocals().symbols()) {
					if (o.getAdr() == enumVal)
						report_error("Enum vrednost vec postoji:", enumDec);
				}
			}
			
			varObj = Tab.insert(Obj.Con, enumDec.getI1(), Tab.intType);
			varObj.setAdr(enumVal);
			enumVal++;
			

		} else {
			report_error("Dvostruka definicija enum parametra: " + enumDec.getI1(), enumDec);
		}
	}
	
	@Override
	public void visit(EnumAssignNumber_assign enumAssignNumber_assign) {
		enumVal = enumAssignNumber_assign.getN1();
	}
	
	
	/* =========================================================
	 * METHOD DECLARATIONS
	 * ========================================================= */
	
	@Override
	public void visit(MethRetAndName_void methRetAndName_void) {
		methRetAndName_void.obj = currentMethod = Tab.insert(Obj.Meth, methRetAndName_void.getI1(), Tab.noType);
		if (methRetAndName_void.getI1().equalsIgnoreCase("main")) {
			mainMethod = currentMethod;
		} 
		Tab.openScope();
	}
	
	@Override
	public void visit(MethRetAndName_type methRetAndName_type) {
		methRetAndName_type.obj = currentMethod = Tab.insert(Obj.Meth, methRetAndName_type.getI2(), currentType);
		Tab.openScope();
	}
	
	@Override
	public void visit(MethodDec methodDec) {
		
		for (String label : gotoStack) {
	        if (Tab.currentScope().findSymbol(label) == null) {
	            report_error("Labela na koju se skace ne postoji: " + label, methodDec);
	            break;
	        }
	    }
	    gotoStack.removeAllElements();
		
		Tab.chainLocalSymbols(currentMethod);
		Tab.closeScope();
		if(currentMethod.getType() != Tab.noType && !returnHappend) {
			report_error("Ne postoji iskaz return unutar metode: " + currentMethod.getName(), methodDec);
		}
		returnHappend = false;
		currentMethod = null;
	}
	
	
	/* =========================================================
	 * FORMS DECLARATIONS
	 * ========================================================= */
	
	@Override
	public void visit(FormsPar_var formsPar_var) {
		Obj varObj=null;
		if(currentMethod == null)
			report_error("Semanticka greska. [FormsPar_var]", formsPar_var);
		else
			varObj = Tab.currentScope().findSymbol(formsPar_var.getI2());

		if(varObj == null || varObj == Tab.noObj) {
			varObj = Tab.insert(Obj.Var, formsPar_var.getI2(), currentType);
			varObj.setFpPos(1);
			currentMethod.setLevel(currentMethod.getLevel()+1);
		}
		else {
			report_error("Dvostruka definicija formalnog parametra: " + formsPar_var.getI2(), formsPar_var);
		}
	} 
	
	@Override
	public void visit(FormsPar_array formsPar_array) {
		Obj varObj=null;
		if(currentMethod == null)
			report_error("Semanticka greska. [FormsPar_array]", formsPar_array);
		else
			varObj = Tab.currentScope().findSymbol(formsPar_array.getI2());
		
		if(varObj == null || varObj == Tab.noObj) {
			varObj = Tab.insert(Obj.Var, formsPar_array.getI2(), new Struct(Struct.Array, currentType));
			varObj.setFpPos(1);
			currentMethod.setLevel(currentMethod.getLevel()+1);
		}
		else {
			report_error("Dvostruka definicija promenljiva: " + formsPar_array.getI2(), formsPar_array);
		}
	}
	
	@Override
	public void visit(Type type) {
		Obj typeObj = Tab.find(type.getI1());
		if(typeObj == Tab.noObj) {
			report_error("Nepostojeci tip podatka: " + type.getI1(), type);
			type.struct = currentType = Tab.noType;
		}
		else if(typeObj.getKind() != Obj.Type) {
			report_error("Neadekvatan tip podatka: " + type.getI1(), type);
			type.struct = currentType = Tab.noType;
		}
		else {
			type.struct = currentType = typeObj.getType();
			if (typeObj.getType().getKind() == Struct.Enum) {
				type.struct = currentType = Tab.intType;
			}
		}
	}
	
	
	/* =========================================================
	 * CONTECST CONDITIONS
	 * ========================================================= */
	
	//DESIGNATOR
	@Override
	public void visit(Des_var des_var) {
		Obj varObj = Tab.find(des_var.getI1());
		if(varObj == Tab.noObj) {
			report_error("Pristup nedefinisanoj promenljivoj: " + des_var.getI1(), des_var);
			des_var.obj=Tab.noObj;
		}
		else if(varObj.getKind() != Obj.Var && varObj.getKind() != Obj.Con && varObj.getKind() != Obj.Meth) {
			report_error("Neadekvatna promenljiva: " + des_var.getI1(), des_var);
			des_var.obj=Tab.noObj;
		}
		else {
			des_var.obj=varObj;
			if (varObj.getFpPos() == 1) {
				report_info("Koriscenje formalnog parametra " + varObj.getName(), des_var);
			} 
			else if (varObj.getKind() == Obj.Con) {
				report_info("Koriscenje simbolicke konstante " + varObj.getName(), des_var);
			}
			else if (varObj.getLevel() == 0 && varObj.getKind() != Obj.Meth) {
				report_info("Koriscenje globalne promenljive " + varObj.getName(), des_var);
			}
			else if(varObj.getKind() != Obj.Meth){
				report_info("Koriscenje lokalne promenljive " + varObj.getName(), des_var);
			}
		}
	}
	
	@Override
	public void visit(DesignatorArrayName designatorArrayName) {
		Obj arrObj = Tab.find(designatorArrayName.getI1());
		if(arrObj == Tab.noObj) {
			report_error("Pristup nedefinisanoj promenljivoj niza: " + designatorArrayName.getI1(), designatorArrayName);
			designatorArrayName.obj=Tab.noObj;
		}
		else if(arrObj.getKind() != Obj.Var || arrObj.getType().getKind() != Struct.Array) {
			report_error("Neadekvatna promenljiva niza: " + designatorArrayName.getI1(), designatorArrayName);
			designatorArrayName.obj=Tab.noObj;
		}
		else {
			designatorArrayName.obj=arrObj;
			if (arrObj.getFpPos() == 1) {
				report_info("Koriscenje formalnog parametra " + arrObj.getName(), designatorArrayName);
			}
		}
	}
	
	@Override
	public void visit(Des_elem des_elem){
		Obj arrObj = des_elem.getDesignatorArrayName().obj;
		if(arrObj == Tab.noObj)
			des_elem.obj = Tab.noObj;
		else if(!des_elem.getExpr().struct.equals(Tab.intType)) {
			report_error("Indeksiranje sa ne int vrednosti. ", des_elem);
			des_elem.obj = Tab.noObj;
		}
		else {
			des_elem.obj = new Obj(Obj.Elem, arrObj.getName() + "[$]", arrObj.getType().getElemType());
			report_info("Pristup elementu niza: " + arrObj.getName() + "[Kind: " + des_elem.obj.getKind() + "]", des_elem);
			
		}
	}
	
	@Override
	public void visit(DesignatorEnumName designatorEnumName) {
		Obj enumObj = Tab.find(designatorEnumName.getI1());
		if(enumObj == Tab.noObj) {
			report_error("Pristup nedefinisanoj promenljivoj enuma: " + designatorEnumName.getI1(), designatorEnumName);
			designatorEnumName.obj=Tab.noObj;
		}
		else if(enumObj.getKind() != Obj.Type || enumObj.getType().getKind() != Struct.Enum) {
			report_error("Neadekvatna promenljiva enuma: " + designatorEnumName.getI1(), designatorEnumName);
			designatorEnumName.obj=Tab.noObj;
		}
		else {
			designatorEnumName.obj=enumObj;
		}
	}
	
	@Override
	public void visit(Des_enum des_enum){
		Obj enumObj = des_enum.getDesignatorEnumName().obj;
		if(enumObj == Tab.noObj)
			des_enum.obj = Tab.noObj;
		else {
			boolean found = false;
			for (Obj o: enumObj.getLocalSymbols()) {
				if (o.getName().equalsIgnoreCase(des_enum.getI2())) {
					found = true;
					des_enum.obj = o;
					report_info("Koriscenje simbolicke konstante enum-a " + enumObj.getName() + "." + o.getName(), des_enum);
					break;
				}
			}
			if (!found) {
				report_error("Konstanta sa tim imenom ne postoji u tom enumu.", des_enum);
				des_enum.obj = Tab.noObj;
			}
		}
	}
	
	@Override
	public void visit(DesignatorArrayLength designatorArrayLength) {
		Obj arrObj = Tab.find(designatorArrayLength.getI1());
		if(arrObj == Tab.noObj || arrObj.getKind() != Obj.Var || arrObj.getType().getKind() != Struct.Array) {
			report_error("Length se moze odrediti samo za niz: " + designatorArrayLength.getI1(), designatorArrayLength);
			designatorArrayLength.obj = Tab.noObj;
		}
		else {
			designatorArrayLength.obj = arrObj;
			if (arrObj.getFpPos() == 1) {
				report_info("Koriscenje formalnog parametra " + arrObj.getName(), designatorArrayLength);
			}
		}
	}
	
	@Override
	public void visit(Des_length des_length) {
		Obj lengthObj = des_length.getDesignatorArrayLength().obj;
		if(lengthObj == Tab.noObj) {
			des_length.obj = Tab.noObj;
		} 
		else {
			des_length.obj = new Obj(Obj.Con, lengthObj.getName() + ".length", Tab.intType);
		}
	}
	
	@Override
	public void visit(DesignatorArrayMax designatorArrayMax) {
		Obj arrObj = Tab.find(designatorArrayMax.getI1());
		if (arrObj == Tab.noObj || arrObj.getKind() != Obj.Var || arrObj.getType().getKind() != Struct.Array) {
			report_error("Length se moze odrediti samo za niz: " + designatorArrayMax.getI1(), designatorArrayMax);
			designatorArrayMax.obj = Tab.noObj;
		}
		else {
			designatorArrayMax.obj = arrObj;//new Obj(Obj.Con, arrObj.getName() + ".length", Tab.intType);
			if (arrObj.getFpPos() == 1) {
				report_info("Koriscenje formalnog parametra " + arrObj.getName(), designatorArrayMax);
			}
		}
	}

	@Override
	public void visit(Des_max des_max) {
		Obj lengthObj = des_max.getDesignatorArrayMax().obj;
		if(lengthObj == Tab.noObj) {
			des_max.obj = Tab.noObj;
		} 
		else {
			des_max.obj = new Obj(Obj.Con, lengthObj.getName() + ".length", Tab.intType);//lengthObj;
		}
	}
	
	@Override
	public void visit(DesignatorArraySum designatorArraySum) {
		Obj arrObj = Tab.find(designatorArraySum.getI1());
		if (arrObj == Tab.noObj || arrObj.getKind() != Obj.Var || arrObj.getType().getKind() != Struct.Array) {
			report_error("Length se moze odrediti samo za niz: " + designatorArraySum.getI1(), designatorArraySum);
			designatorArraySum.obj = Tab.noObj;
		}
		else {
			designatorArraySum.obj = arrObj;//new Obj(Obj.Con, arrObj.getName() + ".length", Tab.intType);
			if (arrObj.getFpPos() == 1) {
				report_info("Koriscenje formalnog parametra " + arrObj.getName(), designatorArraySum);
			}
		}
	}

	@Override
	public void visit(Des_sum des_sum) {
		Obj lengthObj = des_sum.getDesignatorArraySum().obj;
		if(lengthObj == Tab.noObj) {
			des_sum.obj = Tab.noObj;
		} 
		else {
			des_sum.obj = new Obj(Obj.Con, lengthObj.getName() + ".length", Tab.intType);//lengthObj;
		}
	}
	
	/* =========================================================
	 * FACTOR SUB
	 * ========================================================= */
	@Override
	public void visit(FSub_char fSub_char) {
		fSub_char.struct= Tab.charType;
	}
	
	@Override
	public void visit(FSub_num fSub_num) {
		fSub_num.struct= Tab.intType;
	}
	
	@Override
	public void visit(FSub_bool fSub_bool) {
		fSub_bool.struct= boolType;
	}
	
	@Override
	public void visit(FSub_des fSub_des) {
		fSub_des.struct = fSub_des.getDesignator().obj.getType();
	}
	
	@Override
	public void visit(FSub_newArr fSub_newArr) {
		if(!fSub_newArr.getExpr().struct.equals(Tab.intType)) {
			report_error("Velicina niza nije int tipa.", fSub_newArr);
			fSub_newArr.struct = Tab.noType;
		}
		else 
			fSub_newArr.struct=new Struct(Struct.Array, currentType);
	}
	
	@Override
	public void visit(FSub_expr fSub_expr) {
		fSub_expr.struct=fSub_expr.getExpr().struct;
	}
	
	@Override
	public void visit(FSub_meth fSub_meth) {
		Obj methObj = fSub_meth.getDesignator().obj;
		if(fSub_meth.getDesignator().obj.getKind()!=Obj.Meth) {
			report_error("Poziv neadekvatne metode: " + fSub_meth.getDesignator().obj.getName(), fSub_meth);
			fSub_meth.struct=Tab.noType;
		}
		else {
			fSub_meth.struct= fSub_meth.getDesignator().obj.getType();
			List<Struct> fpList = new ArrayList<>();
			for(Obj local: fSub_meth.getDesignator().obj.getLocalSymbols()) 
				if (local.getKind() == Obj.Var && local.getLevel() == 1 && (local.getFpPos() == 1 || methObj.getName().equals("chr") || methObj.getName().equals("ord") || methObj.getName().equals("len")))
					fpList.add(local.getType());
			
			ActParCounter apc = new ActParCounter();
			fSub_meth.getActParsList().traverseBottomUp(apc);
			List<Struct> apList = apc.finalActParList;
			
			try {
				if(fpList.size() != apList.size())
					throw new Exception("Greska velicina");
				for(int i=0;i<fpList.size();i++) {
					Struct fps = fpList.get(i);
					Struct aps = apList.get(i);
					if(!aps.assignableTo(fps)) 
						throw new Exception("Greska tipovi");
				}
				
				report_info("Poziv globalne metode " + methObj.getName(), fSub_meth);
				
			}catch (Exception e) {
				report_error("["+ e.getMessage() + "]" + " Nekompatibilnost parametara pri pozivu metode: " + fSub_meth.getDesignator().obj.getName(), fSub_meth);
			}
		}
	}
	
	/* =========================================================
	 * FACTOR
	 * ========================================================= */
	@Override
	public void visit(Factor factor) {
		if(factor.getUnary() instanceof Unary_minus) {
			if(factor.getFactorSub().struct.equals(Tab.intType))
				factor.struct = Tab.intType;
			else {
				report_error("Negacija ne int vrednosti", factor);
				factor.struct = Tab.noType;
			}
		}
		else
			factor.struct = factor.getFactorSub().struct;
	}
	
	/* =========================================================
	 * EXPR
	 * ========================================================= */
	@Override
	public void visit(MulopFactorList_factor mulopFactorList_factor) {
		mulopFactorList_factor.struct=mulopFactorList_factor.getFactor().struct;
	}
	
	@Override
	public void visit(MulopFactorList_mul mulopFactorList_mul) {
		Struct left = mulopFactorList_mul.getMulopFactorList().struct;
		Struct right = mulopFactorList_mul.getFactor().struct;
		if(left.equals(Tab.intType) && right.equals(Tab.intType)) {
			mulopFactorList_mul.struct=Tab.intType;
		}
		else {
			report_error("Mulop operacija ne int vrednosti. ", mulopFactorList_mul);
			mulopFactorList_mul.struct=Tab.noType;
		}
	}
	
	@Override
	public void visit(Term term) {
		term.struct=term.getMulopFactorList().struct;
	}
	
	@Override
	public void visit(AddopTermList_term addopTermList_term) {
		addopTermList_term.struct=addopTermList_term.getTerm().struct;
	}
	
	@Override
	public void visit(AddopTermList_add addopTermList_add) {
		Struct left = addopTermList_add.getAddopTermList().struct;
		Struct right = addopTermList_add.getTerm().struct;
		if(left.equals(Tab.intType) && right.equals(Tab.intType)) {
			addopTermList_add.struct=Tab.intType;
		}
		else {
			report_error("Addop operacija ne int vrednosti. ", addopTermList_add);
			addopTermList_add.struct=Tab.noType;
		}
	}
	
	@Override
	public void visit(ExprNoTern exprNoTern) {
		exprNoTern.struct=exprNoTern.getAddopTermList().struct;
	}
	
	@Override
	public void visit(Expr_simple expr_simple) {
		expr_simple.struct=expr_simple.getExprNoTern().struct;
	}
	
	@Override
	public void visit(Expr_tern expr_tern) {
		if (!expr_tern.getExpr().struct.equals(expr_tern.getExpr1().struct)) {
			report_error("Obe vrednosti ternarnog operatora treba da budu istog tipa.", expr_tern);
		} 
		expr_tern.struct = expr_tern.getExpr().struct;
	}
	
	
	/* =========================================================
	 * DESIGNATOR STATEMENT
	 * ========================================================= */
	
	@Override
	public void visit(DesStmt_assign desStmt_assign) {
		int kind = desStmt_assign.getDesignator().obj.getKind();
		if(kind != Obj.Var && kind != Obj.Elem) 
			report_error("Dodela u neadekvatnu promenljivu: " + desStmt_assign.getDesignator().obj.getName(), desStmt_assign);
		else if(!desStmt_assign.getExpr().struct.assignableTo(desStmt_assign.getDesignator().obj.getType()))
			report_error("Neadekvatna dodela vrednosti u promenljivu: " + desStmt_assign.getDesignator().obj.getName(), desStmt_assign);
	}
	
	@Override
	public void visit(DesStmt_inc desStmt_inc) {
		int kind = desStmt_inc.getDesignator().obj.getKind();
		if(kind != Obj.Var && kind != Obj.Elem) 
			report_error("Inkrement neadekvatne promenljive: " + desStmt_inc.getDesignator().obj.getName(), desStmt_inc);
		else if(!desStmt_inc.getDesignator().obj.getType().equals(Tab.intType))
			report_error("Inkrement ne int promenljive: " + desStmt_inc.getDesignator().obj.getName(), desStmt_inc);
	}
	
	@Override
	public void visit(DesStmt_dec desStmt_dec) {
		int kind = desStmt_dec.getDesignator().obj.getKind();
		if(kind != Obj.Var && kind != Obj.Elem) 
			report_error("Dekrement neadekvatne promenljive: " + desStmt_dec.getDesignator().obj.getName(), desStmt_dec);
		else if(!desStmt_dec.getDesignator().obj.getType().equals(Tab.intType))
			report_error("Dekrement ne int promenljive: " + desStmt_dec.getDesignator().obj.getName(), desStmt_dec);
	}
	
	@Override
	public void visit(DesStmt_meth desStmt_meth) {
		Obj methObj = desStmt_meth.getDesignator().obj;
		if(desStmt_meth.getDesignator().obj.getKind()!=Obj.Meth) {
			report_error("Poziv neadekvatne metode: " + desStmt_meth.getDesignator().obj.getName(), desStmt_meth);
		}
		else {
			List<Struct> fpList = new ArrayList<>();
			for(Obj local: desStmt_meth.getDesignator().obj.getLocalSymbols()) 
				if (local.getKind() == Obj.Var && local.getLevel() == 1 && (local.getFpPos() == 1 || methObj.getName().equals("chr") || methObj.getName().equals("ord") || methObj.getName().equals("len"))) 
					fpList.add(local.getType());
			
			ActParCounter apc = new ActParCounter();
			desStmt_meth.getActParsList().traverseBottomUp(apc);
			List<Struct> apList = apc.finalActParList;
			
			try {
				if(fpList.size() != apList.size())
					throw new Exception("Greska velicina");
				for(int i=0;i<fpList.size();i++) {
					Struct fps = fpList.get(i);
					Struct aps = apList.get(i);
					if(!aps.assignableTo(fps)) 
						throw new Exception("Greska tipovi");
				}
				
				report_info("Poziv globalne metode " + methObj.getName(), desStmt_meth);
				
			}catch (Exception e) {
				report_error("["+ e.getMessage() + "]" + " Nekompatibilnost parametara pri pozivu metode: " + desStmt_meth.getDesignator().obj.getName(), desStmt_meth);
			}
		}
	}
	
	
	/* =========================================================
	 * SingleStatement
	 * ========================================================= */
	
	//GOTO
	
	@Override
	public void visit(Stmt_label stmt_label) {
		Obj labelObj = Tab.currentScope().findSymbol(stmt_label.getI1());

		if(labelObj == null) {
			Tab.insert(Obj.Con, stmt_label.getI1(), Tab.noType);
		}
		else {
			report_error("Dvostruka definicija labele: " + stmt_label.getI1(), stmt_label);
		}
	}
	
	@Override
	public void visit(Stmt_goto stmt_goto) {
		gotoStack.push(stmt_goto.getI1());
	}
	
	@Override
	public void visit(Stmt_read stmt_read) {
		int kind = stmt_read.getDesignator().obj.getKind();
		Struct type=stmt_read.getDesignator().obj.getType();
		if(kind != Obj.Var && kind != Obj.Elem) 
			report_error("Read operacija neadekvatne promenljive: " + stmt_read.getDesignator().obj.getName(), stmt_read);
		else if(!type.equals(Tab.intType) && !type.equals(Tab.charType) && !type.equals(boolType))
			report_error("Read operacija ne int/char/bool promenljive: " + stmt_read.getDesignator().obj.getName(), stmt_read);
	}
	
	@Override
	public void visit(Stmt_print stmt_print) {
		Struct type=stmt_print.getExpr().struct;
		if(!type.equals(Tab.intType) && !type.equals(Tab.charType) && !type.equals(boolType))
			report_error("Print operacija ne int/char/bool izraza", stmt_print);
	}
	
	@Override
	public void visit(Stmt_printW stmt_printW) {
		Struct type=stmt_printW.getExpr().struct;
		if(!type.equals(Tab.intType) && !type.equals(Tab.charType) && !type.equals(boolType))
			report_error("Print operacija ne int/char/bool izraza", stmt_printW);
	}
	
	@Override
	public void visit(Stmt_return stmt_return) {
		returnHappend=true;
		if(currentMethod.getType() != Tab.noType) {
			report_error("Dogodio se nevalidan return iskaz unutar metode: " + currentMethod.getName(), stmt_return);
		}
	}
	
	@Override
	public void visit(Stmt_returnE stmt_returnE) {
		returnHappend=true;
		if(!currentMethod.getType().equals(stmt_returnE.getExpr().struct)) {
			report_error("Dogodio se nevalidan return iskaz unutar metode: " + currentMethod.getName(), stmt_returnE);
		}
	}
	
	//FOR
	
	@Override
	public void visit(ForBegin forBegin) {
		loopCnt++;
	}
	
	@Override
	public void visit(Stmt_for stmt_for) {
		loopCnt--;
	}
	
	//CONTINUE + BREAK
	
	@Override
	public void visit(Stmt_break stmt_break) {
		if(loopCnt == 0 && inCase == 0 && loopCntForeach==0 && doWhileCnt==0) {
			report_error("Break naredba se nije desila u okviru for-a ili case-a.", stmt_break);
		}
	}
	
	@Override
	public void visit(Stmt_continue stmt_continue) {
		if(loopCnt == 0 && inCase == 0 && loopCntForeach==0 && doWhileCnt==0) {
			report_error("Continue naredba se nije desila u okviru for-a.", stmt_continue);
		}
	}
	
	//SWITCH
	
	@Override
	public void visit(SwitchBegin switchBegin) {
		switchCases.push(new HashSet<>());
	}
	
	@Override
	public void visit(SwCase swCase) {
		inCase--;
	}
	
	@Override
	public void visit(CaseBegin_case caseBegin_case){
		inCase++;
		if(switchCases.peek().contains(caseBegin_case.getN1()))
			report_error("Numeracija case-a vec postoji: " + caseBegin_case.getN1(), caseBegin_case);
		else switchCases.peek().add(caseBegin_case.getN1());
	}
	
	@Override
	public void visit(CaseBegin_default caseBegin_default){
		inCase++;
	}
	
	@Override
	public void visit(Stmt_switch stmt_switch) {
		switchCases.pop();
	}
	
	//FOREACH
	@Override
	public void visit(ForeachLoop foreachLoop) {
		if(foreachLoop.getDesignator().obj.getType().getKind() != Struct.Array ||  foreachLoop.getDesignator().obj == Tab.noObj) {
			report_error("Pokusavas da obilazis ne niz", foreachLoop);
		}
		else {
			foreachLoop.obj = Tab.insert(Obj.Var, foreachLoop.getI1(), foreachLoop.getDesignator().obj.getType().getElemType());
	        Obj counterObj = Tab.insert(Obj.Var, foreachCounterName(foreachLoop), Tab.intType);
	        foreachCounterObjs.put(foreachLoop, counterObj); // sam node kao kljuc!
	        loopCntForeach++;
		}
		
	}
	
	@Override
	public void visit(Stmt_foreach stmt_foreach) {
		loopCntForeach--;
	}
	
	// DOWHILE
	
	@Override
	public void visit(DoWhileStart doWhileStart) {
		doWhileCnt++;
	}
	
	@Override
	public void visit(Stmt_dowhile stmt_dowhile) {
		doWhileCnt--;
	}
	
	
	
	/* =========================================================
	 * Condition
	 * ========================================================= */
	
	@Override
	public void visit(CondFact_expr condFact_expr) {
		if(!condFact_expr.getExprNoTern().struct.equals(boolType)) {
			report_error("Logicki operand nije tipa bool. ", condFact_expr);
			condFact_expr.struct=Tab.noType;
		}
		else
			condFact_expr.struct=boolType;
	}
	
	@Override
	public void visit(CondFact_relop condFact_relop) {
		Struct left=condFact_relop.getExprNoTern().struct;
		Struct right=condFact_relop.getExprNoTern1().struct;
		if(left.compatibleWith(right)) {
			if(left.isRefType() || right.isRefType()) {
				if(condFact_relop.getRelop() instanceof Rel_eq || condFact_relop.getRelop() instanceof Rel_neq)
					condFact_relop.struct=boolType;
				else {
					report_error("Poredjenje ref tipova sa neadekvatnim relacionim operatorom", condFact_relop);
					condFact_relop.struct=Tab.noType;
				}
			}
			else 
				condFact_relop.struct=boolType;
		}
		else {
			report_error("Logicki operandi nisu kompatibilni. ", condFact_relop);
			condFact_relop.struct=Tab.noType;
		}
	}
	
	@Override
	public void visit(CondFactList_cf condFactList_cf) {
		condFactList_cf.struct=condFactList_cf.getCondFact().struct;
	}
	
	@Override
	public void visit(CondFactList_and condFactList_and) {
		Struct left = condFactList_and.getCondFactList().struct;
		Struct right = condFactList_and.getCondFact().struct;
		if(left.equals(boolType) && right.equals(boolType)) {
			condFactList_and.struct=boolType;
		}
		else {
			report_error("AND operacija ne bool vrednosti. ", condFactList_and);
			condFactList_and.struct=Tab.noType;
		}
	}
	
	@Override
	public void visit(CondTerm condTerm) {
		condTerm.struct=condTerm.getCondFactList().struct;
	}
	
	@Override
	public void visit(CondTermList_ct condTermList_ct) {
		condTermList_ct.struct=condTermList_ct.getCondTerm().struct;
	}
	
	@Override
	public void visit(CondTermList_or condTermList_or) {
		Struct left = condTermList_or.getCondTermList().struct;
		Struct right = condTermList_or.getCondTerm().struct;
		if(left.equals(boolType) && right.equals(boolType)) {
			condTermList_or.struct=boolType;
		}
		else {
			report_error("OR operacija ne bool vrednosti. ", condTermList_or);
			condTermList_or.struct=Tab.noType;
		}
	}
	
	@Override
	public void visit(Condition condition) {
		condition.struct=condition.getCondTermList().struct;
		if(!condition.struct.equals(boolType)) {
			report_error("Uslov nije tipa bool.", condition);
		}
	}
	
	
}