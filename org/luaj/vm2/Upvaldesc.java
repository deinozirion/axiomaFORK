/*    */ package org.luaj.vm2;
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
/*    */ public class Upvaldesc
/*    */ {
/*    */   public LuaString name;
/*    */   public final boolean instack;
/*    */   public final short idx;
/*    */   
/*    */   public Upvaldesc(LuaString name, boolean instack, int idx) {
/* 36 */     this.name = name;
/* 37 */     this.instack = instack;
/* 38 */     this.idx = (short)idx;
/*    */   }
/*    */ 
/*    */   
/*    */   public String toString() {
/* 43 */     return "" + this.idx + this.idx + (this.instack ? " instack " : " closed ");
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\org\luaj\vm2\Upvaldesc.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */