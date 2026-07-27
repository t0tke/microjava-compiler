package rs.ac.bg.etf.pp1;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Stack;

import rs.ac.bg.etf.pp1.ast.*;
import rs.etf.pp1.mj.runtime.Code;
import rs.etf.pp1.symboltable.Tab;
import rs.etf.pp1.symboltable.concepts.Obj;
import rs.etf.pp1.symboltable.concepts.Struct;

public class CodeGenerator extends VisitorAdaptor {
	
	/* =========================================================
	 *  OSNOVNA PODESAVANJA
	 * ========================================================= */
	
	public HashMap<ForeachLoop, Obj> foreachCounterObjs = new HashMap<>();
	
	private int mainPC;
	
	public int getMainPC() {
		return this.mainPC;
	}
	
	
	/* =========================================================
	 *  DEKLARACIJE METODA
	 * =========================================================
	 *  - cuvanje pocetne adrese metode
	 *  - prepoznavanje main metode
	 *  - generisanje enter / exit / return instrukcija
	 * ========================================================= */
	
	@Override
	public void visit(MethRetAndName_type methRetAndName_type) {
		methRetAndName_type.obj.setAdr(Code.pc);
		
		if (methRetAndName_type.getI2().equalsIgnoreCase("main"))
			this.mainPC = Code.pc;
		
		Code.put(Code.enter);
		Code.put(methRetAndName_type.obj.getLevel());               // b1 = broj formalnih parametara
		Code.put(methRetAndName_type.obj.getLocalSymbols().size()); // b2 = broj lokalnih promenljivih
	}
	
	@Override
	public void visit(MethRetAndName_void methRetAndName_void) {
		methRetAndName_void.obj.setAdr(Code.pc);
		
		if (methRetAndName_void.getI1().equalsIgnoreCase("main"))
			this.mainPC = Code.pc;
		
		Code.put(Code.enter);
		Code.put(methRetAndName_void.obj.getLevel());               // b1 = broj formalnih parametara
		Code.put(methRetAndName_void.obj.getLocalSymbols().size()); // b2 = broj lokalnih promenljivih
	}
	
	@Override
	public void visit(MethodDec methodDec) {
		Code.put(Code.exit);
		Code.put(Code.return_);
	}
	
	
	/* =========================================================
	 *  DESIGNATOR STATEMENTS
	 * =========================================================
	 *  - dodela
	 *  - inkrement/dekrement
	 *  - poziv metode kao statement
	 * ========================================================= */
	
	@Override
	public void visit(DesStmt_assign desStmt_assign) {
		Code.store(desStmt_assign.getDesignator().obj);
	}
	
	@Override
	public void visit(DesStmt_inc desStmt_inc) {
		if (desStmt_inc.getDesignator().obj.getKind() == Obj.Elem)
			Code.put(Code.dup2); // za element niza cuvamo adresu i indeks
		
		Code.load(desStmt_inc.getDesignator().obj);
		Code.loadConst(1);
		Code.put(Code.add);
		Code.store(desStmt_inc.getDesignator().obj);
	}
	
	@Override
	public void visit(DesStmt_meth desStmt_meth) {
		String functionName = desStmt_meth.getDesignator().obj.getName();
		
		if (functionName.equals("len")) {
			Code.put(Code.arraylength);
		}
		else if (!functionName.equals("ord") && !functionName.equals("chr")) {
			int offset = desStmt_meth.getDesignator().obj.getAdr() - Code.pc;
			Code.put(Code.call);
			Code.put2(offset);
			
			// ako metoda vraca vrednost, a poziv je statement, rezultat se skida sa steka
			if (desStmt_meth.getDesignator().obj.getType() != Tab.noType)
				Code.put(Code.pop);
		}
	}
	
	@Override
	public void visit(DesStmt_dec desStmt_dec) {
		if (desStmt_dec.getDesignator().obj.getKind() == Obj.Elem)
			Code.put(Code.dup2); // za element niza cuvamo adresu i indeks
		
		Code.load(desStmt_dec.getDesignator().obj);
		Code.loadConst(1);
		Code.put(Code.sub);
		Code.store(desStmt_dec.getDesignator().obj);
	}
	
	
	/* =========================================================
	 *  SINGLE STATEMENTS
	 * =========================================================
	 *  - print
	 *  - return
	 *  - read
	 *  - break / continue / for / switch su dole odvojeni
	 *  - goto
	 *  - foreach
	 *  - dowhile
	 * ========================================================= */
	
	@Override
	public void visit(Stmt_print stmt_print) {
		Code.loadConst(0);
		
		if (stmt_print.getExpr().struct.equals(Tab.charType)) {
			Code.put(Code.bprint);
		}
		else {
			Code.put(Code.print);
		}
	}
	
	@Override
	public void visit(Stmt_printW stmt_printW) {
		Code.loadConst(stmt_printW.getN2());
		
		if (stmt_printW.getExpr().struct.equals(Tab.charType)) {
			Code.put(Code.bprint);
		}
		else {
			Code.put(Code.print);
		}
	}
	
	@Override
	public void visit(Stmt_return stmt_return) {
		Code.put(Code.exit);
		Code.put(Code.return_);
	}
	
	@Override
	public void visit(Stmt_returnE stmt_returnE) {
		Code.put(Code.exit);
		Code.put(Code.return_);
	}
	
	@Override
	public void visit(Stmt_read stmt_read) {
		if (stmt_read.getDesignator().obj.getType().equals(Tab.charType))
			Code.put(Code.bread);
		else
			Code.put(Code.read);
		
		Code.store(stmt_read.getDesignator().obj);
	}
	
	
	/* =========================================================
	 *  ARITMETICKI IZRAZI
	 * =========================================================
	 *  - sabiranje/oduzimanje
	 *  - mnozenje/deljenje/mod
	 *  - unarni minus
	 * ========================================================= */
	
	@Override
	public void visit(AddopTermList_add addopTermList_add) {
		if (addopTermList_add.getAddop() instanceof Add_plus) {
			Code.put(Code.add);
		}
		else if (addopTermList_add.getAddop() instanceof Add_minus) {
			Code.put(Code.sub);
		}
	}
	
	@Override
	public void visit(MulopFactorList_mul mulopFactorList_mul) {
		if (mulopFactorList_mul.getMulop() instanceof Mul_mul) {
			Code.put(Code.mul);
		}
		else if (mulopFactorList_mul.getMulop() instanceof Mul_div) {
			Code.put(Code.div);
		}
		else if (mulopFactorList_mul.getMulop() instanceof Mul_mod) {
			Code.put(Code.rem);
		}
	}
	
	@Override
	public void visit(Factor factor) {
		if (factor.getUnary() instanceof Unary_minus)
			Code.put(Code.neg);
	}
	
	
	/* =========================================================
	 *  FAKTORI
	 * =========================================================
	 *  - konstante
	 *  - designator
	 *  - poziv metode u izrazu
	 *  - new array
	 * ========================================================= */
	
	@Override
	public void visit(FSub_num fSub_num) {
		Code.loadConst(fSub_num.getN1());
	}
	
	@Override
	public void visit(FSub_char fSub_char) {
		Code.loadConst(fSub_char.getC1());
	}
	
	@Override
	public void visit(FSub_bool fSub_bool) {
		Code.loadConst(fSub_bool.getB1());
	}
	
	@Override
	public void visit(FSub_des fSub_des) {
		if (!(fSub_des.getDesignator() instanceof Des_length) && !(fSub_des.getDesignator() instanceof Des_max) && !(fSub_des.getDesignator() instanceof Des_sum)) {
			Code.load(fSub_des.getDesignator().obj);
		}
	}
	
	@Override
	public void visit(FSub_meth fSub_meth) {
		String functionName = fSub_meth.getDesignator().obj.getName();
		
		if (functionName.equals("len")) {
			Code.put(Code.arraylength);
		}
		else if (!functionName.equals("ord") && !functionName.equals("chr")) {
			int offset = fSub_meth.getDesignator().obj.getAdr() - Code.pc;
			Code.put(Code.call);
			Code.put2(offset);
		}
	}
	
	@Override
	public void visit(FSub_newArr fSub_newArr) {
		Code.put(Code.newarray);
		
		if (fSub_newArr.getType().struct.equals(Tab.charType))
			Code.put(0); // char niz
		else
			Code.put(1); // int / bool / enum niz
	}
	
	
	/* =========================================================
	 *  DESIGNATORI
	 * =========================================================
	 *  - ucitavanje imena niza
	 *  - ucitavanje length designatora
	 *  - max array
	 * ========================================================= */
	
	@Override
	public void visit(DesignatorArrayName designatorArrayName) {
		Code.load(designatorArrayName.obj);
	}
	
	@Override
	public void visit(DesignatorArrayLength designatorArrayLength) {
		Code.load(designatorArrayLength.obj);
	}
	
	@Override
	public void visit(Des_length des_length) {
		Code.put(Code.arraylength);
	}
	
	@Override
	public void visit(Des_sum des_sum) {
	    Obj arrObj = des_sum.getDesignatorArraySum().obj;

	    // na steku drzimo: [sum, i]
	    Code.loadConst(0);   // [sum=0]
	    Code.loadConst(0);   // [sum=0, i=0]

	    int loopStart = Code.pc;

	    // uslov: i < arr.length
	    // [sum, i]
	    Code.put(Code.dup);          // [sum, i, i]
	    Code.load(arrObj);           // [sum, i, i, arr]
	    Code.put(Code.arraylength);  // [sum, i, i, len]
	    Code.putFalseJump(Code.lt, 0);
	    int exitJump = Code.pc - 2;

	    // telo: sum = sum + arr[i]
	    // trenutno je opet [sum, i]

	    Code.put(Code.dup);          // [sum, i, i]
	    Code.load(arrObj);           // [sum, i, i, arr]
	    Code.put(Code.dup_x1);       // [sum, i, arr, i, arr]
	    Code.put(Code.pop);          // [sum, i, arr, i]

	    if (arrObj.getType().getElemType().getKind() == Struct.Char) {
	        Code.put(Code.baload);   // [sum, i, arr[i]]
	    } else {
	        Code.put(Code.aload);    // [sum, i, arr[i]]
	    }

	    // od [sum, i, arr[i]] napravi [sum + arr[i], i]

	    Code.put(Code.dup_x1);       // [sum, arr[i], i, arr[i]]
	    Code.put(Code.pop);          // [sum, arr[i], i]

	    Code.put(Code.dup_x2);       // [i, sum, arr[i], i]
	    Code.put(Code.pop);          // [i, sum, arr[i]]

	    Code.put(Code.add);          // [i, sum+arr[i]]

	    Code.put(Code.dup_x1);       // [sum+arr[i], i, sum+arr[i]]
	    Code.put(Code.pop);          // [sum+arr[i], i]

	    // i = i + 1
	    Code.loadConst(1);           // [sum, i, 1]
	    Code.put(Code.add);          // [sum, i+1]

	    Code.putJump(loopStart);

	    Code.fixup(exitJump);

	    // ostavi samo sum na steku
	    Code.put(Code.pop);          // [sum]
	}
	
	// Max
	@Override
	public void visit(Des_max des_max) {
	    Obj arrObj = des_max.getDesignatorArrayMax().obj;
	    
	    Code.load(arrObj);              // Na steku: [niz]
	    Code.put(Code.dup);             // Na steku: [niz, niz]
	    Code.loadConst(0);              // Na steku: [niz, niz, 0]
	    Code.put(Code.aload);           // Na steku: [niz, max] (max = niz[0])
	    
	    Code.loadConst(1);              // Na steku: [niz, max, 1] (indeks i = 1)
	    
	    // 3. Markeri za petlju
	   int loopStart = Code.pc;        // Početak provere uslova (i < len)
	    
	    // Provera uslova: i < arraylength
	    Code.put(Code.dup);             // Stek: [niz, max, i, i]
	    Code.load(arrObj);              // Stek: [niz, max, i, i, niz]
	    Code.put(Code.arraylength);     // Stek: [niz, max, i, i, len]
	    
	    Code.putFalseJump(Code.lt, 0);  // Ako i >= len, skačemo na kraj
	    int exitJump = Code.pc - 2;
	    
	    // 4. Telo petlje: provera da li je niz[i] > max
	    Code.put(Code.dup2);            // Stek: [niz, max, i, max, i]
	    Code.load(arrObj);              // Stek: [niz, max, i, max, i, niz]
	    Code.put(Code.dup_x1);          // Stek: [niz, max, i, max, niz, i, niz]
	    Code.put(Code.pop);             // Stek: [niz, max, i, max, niz, i]
	    Code.put(Code.aload);           // Stek: [niz, max, i, max, niz[i]]
	    
	    Code.putFalseJump(Code.lt, 0);  // Ako je max <= niz[i], preskoči ažuriranje
	    int skipUpdate = Code.pc - 2;
	    
	    // Ažuriranje maksimuma			Stek: [niz, max, i]
	    Code.put(Code.dup);             // Stek: [niz, max, i, i]
	    Code.load(arrObj);              // Stek: [niz, max, i, i, niz]
	    Code.put(Code.dup_x1);          // Stek: [niz, max, i, niz, i, niz]
	    Code.put(Code.pop);          	// Stek: [niz, max, i, niz, i]
	    Code.put(Code.aload);           // Stek: [niz, max, i, niz[i]]
	    Code.put(Code.dup_x2);          // Stek: [niz, niz[i], max, i, niz[i]]
	    Code.put(Code.pop);             // Stek: [niz, niz[i], max, i]
	    Code.put(Code.dup_x1);          // Stek: [niz, niz[i], i, max, i]
	    Code.put(Code.pop);             // Stek: [niz, niz[i], i, max]
	    Code.put(Code.pop);             // Stek: [niz, niz[i], i]
	    // (Ovo gore je kompleksno, lakše je koristiti lokalne promenljive ako imaš slobodnih)
	    
	    Code.fixup(skipUpdate);
	    
	    // 5. Inkrement brojača i povratak na početak
	    Code.loadConst(1);
	    Code.put(Code.add);             // i = i + 1
	    Code.putJump(loopStart);  // Stek: [niz, niz[i], i+1]
	    
	    // 6. Kraj petlje
	    Code.fixup(exitJump);
	    
	    // Čišćenje steka: ostavljamo samo krajnji MAX
	    Code.put(Code.pop);             // Stek: [niz, max]
	    Code.put(Code.dup_x1);          // Stek: [max, niz, max]
	    Code.put(Code.pop);             // Skinemo i
	    Code.put(Code.pop);             // Skinemo niz
	    // Rezultat: na vrhu steka ostaje samo MAX
	    	
	    
	}
	
	/* =========================================================
	 *  CONDITION / IF-ELSE / TERNARNI OPERATOR
	 * =========================================================
	 *  skipCondFact  - false skokovi unutar jednog AND dela
	 *  skipCondition - true skokovi svih CondTerm-ova ka THEN delu
	 *  skipThen      - skok ka ELSE / kraju if-a
	 *  skipElse      - skok preko ELSE dela / ternarnog else dela
	 * ========================================================= */
	
	private Stack<Integer> skipCondFact = new Stack<>();
	private Stack<Integer> skipCondition = new Stack<>();
	private Stack<Integer> skipThen = new Stack<>();
	private Stack<Integer> skipElse = new Stack<>();
	
	private int returnRelop(Relop relop) {
		if (relop instanceof Rel_eq) return Code.eq;
		else if (relop instanceof Rel_neq) return Code.ne;
		else if (relop instanceof Rel_gt) return Code.gt;
		else if (relop instanceof Rel_ge) return Code.ge;
		else if (relop instanceof Rel_lt) return Code.lt;
		else if (relop instanceof Rel_le) return Code.le;
		else return 0;
	}
	
	@Override
	public void visit(CondFact_expr condFact_expr) {
		Code.loadConst(0);
		Code.putFalseJump(Code.ne, 0); // skok ako je izraz netacan
		skipCondFact.push(Code.pc - 2);
		//tacni
	}
	
	@Override
	public void visit(CondFact_relop condFact_relop) {
		Code.putFalseJump(returnRelop(condFact_relop.getRelop()), 0); // skok ako je relacija netacna
		skipCondFact.push(Code.pc - 2);
		//tacni
	}
	
	@Override
	public void visit(CondTerm condTerm) {
		//tacni
		Code.putJump(0);
		skipCondition.push(Code.pc - 2);
		
		// netacni
		while (!skipCondFact.empty()) {
			Code.fixup(skipCondFact.pop());
		}
	}
	
	@Override
	public void visit(Condition condition) {
		//netacni
		Code.putJump(0);
		skipThen.push(Code.pc - 2);
		
		//tacni
		while (!skipCondition.empty()) {
			Code.fixup(skipCondition.pop());
		}
	}
	
	@Override
	public void visit(Else_none else_none) {
		Code.fixup(skipThen.pop());
		//netacni+tacni
	}
	
	@Override
	public void visit(ElseKeyword else_) {
		//tacni
		Code.putJump(0);
		skipElse.push(Code.pc - 2);
		
		Code.fixup(skipThen.pop());
		//netacni
	}
	
	@Override
	public void visit(Else_exist else_exist) {
		Code.fixup(skipElse.pop());
		//tacni+netacni
	}
	
	
	/* =========================================================
	 *  FOR PETLJA
	 * =========================================================
	 *  skipUpdatePatch - prvi prolaz preskace update i ide pravo u telo
	 * ========================================================= */
	
	private static class ForContext {
		int condPc;
		int updatePc;
		int skipUpdatePatch;
	}

	private Stack<ForContext> forStack = new Stack<>();
	
	@Override
	public void visit(ForBegin forBegin) {
		forStack.push(new ForContext());
		breakJump.push(new ArrayList<>());
		continueJump.push(new ArrayList<>());
	}

	@Override
	public void visit(ForCondBegin forCondBegin) {
		ForContext ctx = forStack.peek();
		ctx.condPc = Code.pc;
	}

	@Override
	public void visit(ForUpdateBegin forUpdateBegin) {
		ForContext ctx = forStack.peek();

		// prvi prolaz ne izvrsava update, nego odmah ide u telo
		Code.putJump(0);
		ctx.skipUpdatePatch = Code.pc - 2;

		// odavde pocinje update deo
		ctx.updatePc = Code.pc;
	}

	@Override
	public void visit(ForBodyBegin forBodyBegin) {
		ForContext ctx = forStack.peek();

		// nakon update dela vraca se na proveru uslova
		Code.putJump(ctx.condPc);

		// sada znamo gde pocinje telo, pa fixup-ujemo skok koji je preskakao update
		Code.fixup(ctx.skipUpdatePatch);
	}

	@Override
	public void visit(Stmt_for stmt_for) {
		ForContext ctx = forStack.pop();
		
		// svi continue skokovi vode na update deo
		while (!continueJump.peek().isEmpty())
			Code.fixup(continueJump.peek().remove(0));
		continueJump.pop();

		// kraj tela ide u update deo
		Code.putJump(ctx.updatePc);
		
		if(stmt_for.getForCondition() instanceof ForCond_cond) {
			Code.fixup(skipThen.pop());
		}
		
		// svi break skokovi izlaze iz petlje
		while (!breakJump.peek().isEmpty())
			Code.fixup(breakJump.peek().remove(0));
		breakJump.pop();
	}
	
	/* =========================================================
	 *  FOREACH
	 * =========================================================
	 * ========================================================= */
	 
	private static class ForEachContext {
	    Obj counterObj;      // sam Obj za Code.load/store
		int foreachLoopAdr;
		int skipBody;
	}

	private Stack<ForEachContext> foreachStack = new Stack<>();
	
	
	@Override
	public void visit(ForeachBegin foreachBegin) {
		foreachStack.push(new ForEachContext());
		breakJump.push(new ArrayList<>());
		continueJump.push(new ArrayList<>());
	}
	
	@Override
	public void visit(ForeachLoop foreachLoop) {
		ForEachContext ctx = foreachStack.peek();
	    
	    Obj counterObj = foreachCounterObjs.get(foreachLoop);
	    ctx.counterObj = counterObj;
	    
	    Code.loadConst(0);
	    Code.store(counterObj);
	    
	    ctx.foreachLoopAdr = Code.pc;
	    
	    // i < arr.length
	    Code.load(counterObj);
	    Code.load(foreachLoop.getDesignator().obj);
	    Code.put(Code.arraylength);
	    Code.putFalseJump(Code.lt, 0);
	    ctx.skipBody = Code.pc - 2;
	    
	    //var = arr[i]
	    Code.load(foreachLoop.getDesignator().obj);
	    Code.load(counterObj);
	    if (foreachLoop.getDesignator().obj.getType().getElemType().equals(Tab.charType))
	        Code.put(Code.baload);
	    else
	        Code.put(Code.aload);
	    Code.store(foreachLoop.obj);
	}
	
	
	@Override
	public void visit(Stmt_foreach stmt_foreach) {
	    ForEachContext ctx = foreachStack.peek();
	    
	    while (!continueJump.peek().isEmpty())
	        Code.fixup(continueJump.peek().remove(0));
	    continueJump.pop();
	    
	    // i++
	    Code.load(ctx.counterObj);
	    Code.loadConst(1);
	    Code.put(Code.add);
	    Code.store(ctx.counterObj);
	    
	    // vrati se na pocetak petlje
	    Code.putJump(ctx.foreachLoopAdr);
	    
	    // izlaz iz petlje
	    Code.fixup(ctx.skipBody);
	    
	    while (!breakJump.peek().isEmpty())
	        Code.fixup(breakJump.peek().remove(0));
	    breakJump.pop();
	    
	    foreachStack.pop(); 
	}
	
	
	/* =========================================================
	 *  BREAK / CONTINUE PODRSKA
	 * =========================================================
	 *  breakJump    - lista svih break skokova za tekuci for/switch
	 *  continueJump - lista svih continue skokova za tekuci for
	 * ========================================================= */
	
	private Stack<List<Integer>> breakJump = new Stack<>();
	private Stack<List<Integer>> continueJump = new Stack<>();
	
	@Override
	public void visit(Stmt_break stmt_break) {
	    Code.putJump(0);
	    breakJump.peek().add(Code.pc - 2);
	}
	
	@Override
	public void visit(Stmt_continue stmt_continue) {
		Code.putJump(0);
		continueJump.peek().add(Code.pc - 2);
	}
	
	
	/* =========================================================
	 *  SWITCH
	 * ========================================================= */
	
	private static class SwitchCaseInfo {
		int value;
		int bodyPc;

		SwitchCaseInfo(int value, int bodyPc) {
			this.value = value;
			this.bodyPc = bodyPc;
		}
	}

	private static class SwitchContext {
		List<SwitchCaseInfo> cases = new ArrayList<>();
		Integer defaultPc = null;

		int dispatchEntryJump; 
		int endGuardJump;      // zastita da se ne upadne u dispatch ponovo
	}

	private Stack<SwitchContext> switchStack = new Stack<>();
	
	@Override
	public void visit(SwitchBegin switchBegin) {
	    switchStack.push(new SwitchContext());
	    breakJump.push(new ArrayList<>());
	}
	
	@Override
	public void visit(CaseList_e caseList_e) {
		SwitchContext ctx = switchStack.peek();
		Code.putJump(0);
		ctx.dispatchEntryJump = Code.pc - 2;
	}
	
	@Override
	public void visit(CaseBegin_case caseBegin_case) {
		SwitchContext ctx = switchStack.peek();
		ctx.cases.add(new SwitchCaseInfo(caseBegin_case.getN1(), Code.pc));
	}

	@Override
	public void visit(CaseBegin_default caseBegin_default) {
		SwitchContext ctx = switchStack.peek();
		ctx.defaultPc = Code.pc;
	}
	
	@Override
	public void visit(Stmt_switch stmt_switch) {
		SwitchContext ctx = switchStack.pop();
		
		Code.putJump(0);
		ctx.endGuardJump = Code.pc - 2;


		Code.fixup(ctx.dispatchEntryJump);

		for (SwitchCaseInfo c : ctx.cases) {
			Code.put(Code.dup);            // expr, expr
			Code.loadConst(c.value);      // expr, expr, value
			Code.putFalseJump(Code.eq, 0);// ako expr != value, idi na sledeci test
			int nextCaseTest = Code.pc - 2;

			Code.put(Code.pop);  
			Code.putJump(c.bodyPc);       

			Code.fixup(nextCaseTest);
		}

		// nijedan case nije pogodjen
		Code.put(Code.pop); 

		if (ctx.defaultPc != null) {
			Code.putJump(ctx.defaultPc);
		}

		Code.fixup(ctx.endGuardJump);

		while (!breakJump.peek().isEmpty()) {
			Code.fixup(breakJump.peek().remove(0));
		}
		breakJump.pop();
	}
	
	//GOTO
	
	private HashMap<String, Integer> labelJump = new HashMap<>();
	private HashMap<String, List<Integer>> unresolvedJumps = new HashMap<>();

	@Override
	public void visit(Stmt_label stmt_label) {
	    String label = stmt_label.getI1();

	    // zapamti adresu labele
	    labelJump.put(label, Code.pc);

	    // ako je neko ranije skakao na ovu labelu, sada fixup
	    if (unresolvedJumps.containsKey(label)) {
	        for (Integer adr : unresolvedJumps.get(label)) {
	            Code.fixup(adr);
	        }
	        unresolvedJumps.remove(label);
	    }
	}

	@Override
	public void visit(Stmt_goto stmt_goto) {
	    String label = stmt_goto.getI1();

	    // ako labela vec postoji, skoci odmah
	    if (labelJump.containsKey(label)) {
	        Code.putJump(labelJump.get(label));
	    } else {
	        // inace ostavi prazno mesto pa zapamti da ceka tu labelu
	        Code.putJump(0);
	        if (!unresolvedJumps.containsKey(label)) {
	            unresolvedJumps.put(label, new ArrayList<>());
	        }
	        unresolvedJumps.get(label).add(Code.pc - 2);
	    }
	}
	
	
	/* =========================================================
	 *  TERNARNI OPERATOR
	 * =========================================================
	 *  - koristi istu logiku grananja kao if-else
	 * ========================================================= */
	
	@Override
	public void visit(ColonElse colonElse) {
		Code.putJump(0);
		skipElse.push(Code.pc - 2);
		Code.fixup(skipThen.pop());
	}
		
	@Override
	public void visit(Expr_tern expr_tern) {
		Code.fixup(skipElse.pop());
	}
	
	/* =========================================================
	 *  DOWHILE
	 * =========================================================
	 *  - koristi istu logiku grananja kao if-else
	 * ========================================================= */
	
	private static class DoWhileContext {
		int conditionPC;
		int bodyPC;
	}
	
	private Stack<DoWhileContext> doWhileStack = new Stack<>();
	
	@Override
	public void visit(DoWhileStart doWhileStart) {
		doWhileStack.push(new DoWhileContext());
		doWhileStack.peek().bodyPC=Code.pc;
		
		breakJump.push(new ArrayList<>());
	    continueJump.push(new ArrayList<>());
	}
	
	@Override
	public void visit(StartDoWhileCondition startDoWhileCondition) {
		doWhileStack.peek().conditionPC=Code.pc;
	}
	
	@Override
	public void visit(Stmt_dowhile stmt_dowhile) {
		
		Code.putJump(doWhileStack.peek().bodyPC);
		
	    while (!continueJump.peek().isEmpty())
	        Code.fixup(continueJump.peek().remove(0));
	    continueJump.pop();

	    Code.putJump(doWhileStack.peek().conditionPC);
	    
	    Code.fixup(skipThen.pop());

	    while (!breakJump.peek().isEmpty())
	        Code.fixup(breakJump.peek().remove(0));
	    breakJump.pop();

	    doWhileStack.pop();
	}
}