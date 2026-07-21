/*    */ package com.moulberry.axiom.mask.elements;
/*    */ 
/*    */ import com.moulberry.axiom.mask.MaskContext;
/*    */ import com.moulberry.axiom.mask.MaskElement;
/*    */ 
/*    */ public class LuaMaskElement
/*    */   implements MaskElement {
/*    */   private final String script;
/*    */   
/*    */   public LuaMaskElement(String script) {
/* 11 */     this.script = script;
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean test(MaskContext context, int x, int y, int z) {
/* 16 */     return context.runScript(this, x, y, z);
/*    */   }
/*    */   
/*    */   public String getScript() {
/* 20 */     return this.script;
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\mask\elements\LuaMaskElement.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */