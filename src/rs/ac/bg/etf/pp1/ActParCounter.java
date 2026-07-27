package rs.ac.bg.etf.pp1;

import rs.ac.bg.etf.pp1.ast.*;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Stack;

import rs.etf.pp1.symboltable.concepts.Obj;
import rs.etf.pp1.symboltable.concepts.Struct;

import rs.ac.bg.etf.pp1.ast.VisitorAdaptor;

public class ActParCounter extends VisitorAdaptor {

		List<Struct> finalActParList = new ArrayList<>();
		Stack<List<Struct>> actParLists = new Stack<>();
		
		@Override
		public void visit(ActParListStart actParListStart) {
			actParLists.push(new ArrayList<>());
		}
		
		@Override
		public void visit(ActPars actPars) {
			actParLists.peek().add(actPars.getExpr().struct);
		}
		
		@Override
		public void visit(ActParsList_pars actParsList_pars) {
			finalActParList=actParLists.pop();
		}
		
		@Override
		public void visit(ActParsList_e actParsList_e) {
			finalActParList=actParLists.pop();
		}
}
