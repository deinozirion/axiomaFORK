/*    */ package org.luaj.vm2.ast;
/*    */ 
/*    */ import java.util.ArrayList;
/*    */ import java.util.List;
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
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class FuncName
/*    */   extends SyntaxElement
/*    */ {
/*    */   public final Name name;
/*    */   public List<String> dots;
/*    */   public String method;
/*    */   
/*    */   public FuncName(String name) {
/* 40 */     this.name = new Name(name);
/*    */   }
/*    */   
/*    */   public void adddot(String dot) {
/* 44 */     if (this.dots == null)
/* 45 */       this.dots = new ArrayList<>(); 
/* 46 */     this.dots.add(dot);
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\org\luaj\vm2\ast\FuncName.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */