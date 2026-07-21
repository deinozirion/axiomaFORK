/*    */ package org.luaj.vm2.ast;
/*    */ 
/*    */ import java.util.ArrayList;
/*    */ import java.util.List;
/*    */ import org.luaj.vm2.LuaString;
/*    */ import org.luaj.vm2.LuaValue;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class FuncArgs
/*    */   extends SyntaxElement
/*    */ {
/*    */   public final List<Exp> exps;
/*    */   
/*    */   public static FuncArgs explist(List<Exp> explist) {
/* 35 */     return new FuncArgs(explist);
/*    */   }
/*    */ 
/*    */   
/*    */   public static FuncArgs tableconstructor(TableConstructor table) {
/* 40 */     return new FuncArgs(table);
/*    */   }
/*    */ 
/*    */   
/*    */   public static FuncArgs string(LuaString string) {
/* 45 */     return new FuncArgs(string);
/*    */   }
/*    */   
/*    */   public FuncArgs(List<Exp> exps) {
/* 49 */     this.exps = exps;
/*    */   }
/*    */   
/*    */   public FuncArgs(LuaString string) {
/* 53 */     this.exps = new ArrayList<>();
/* 54 */     this.exps.add(Exp.constant((LuaValue)string));
/*    */   }
/*    */   
/*    */   public FuncArgs(TableConstructor table) {
/* 58 */     this.exps = new ArrayList<>();
/* 59 */     this.exps.add(table);
/*    */   }
/*    */   
/*    */   public void accept(Visitor visitor) {
/* 63 */     visitor.visit(this);
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\org\luaj\vm2\ast\FuncArgs.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */