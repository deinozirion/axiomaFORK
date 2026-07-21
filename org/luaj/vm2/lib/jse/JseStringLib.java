/*    */ package org.luaj.vm2.lib.jse;
/*    */ 
/*    */ import org.luaj.vm2.lib.StringLib;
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
/*    */ public class JseStringLib
/*    */   extends StringLib
/*    */ {
/*    */   protected String format(String src, double x) {
/*    */     String out;
/*    */     try {
/* 34 */       out = String.format(src, new Object[] { Double.valueOf(x) });
/* 35 */     } catch (Throwable e) {
/* 36 */       out = super.format(src, x);
/*    */     } 
/* 38 */     return out;
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\org\luaj\vm2\lib\jse\JseStringLib.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */