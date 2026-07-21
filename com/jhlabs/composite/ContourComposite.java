/*    */ package com.jhlabs.composite;
/*    */ 
/*    */ import java.awt.Composite;
/*    */ import java.awt.CompositeContext;
/*    */ import java.awt.RenderingHints;
/*    */ import java.awt.image.ColorModel;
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
/*    */ public final class ContourComposite
/*    */   implements Composite
/*    */ {
/*    */   private int offset;
/*    */   
/*    */   public ContourComposite(int offset) {
/* 32 */     this.offset = offset;
/*    */   }
/*    */   
/*    */   public CompositeContext createContext(ColorModel srcColorModel, ColorModel dstColorModel, RenderingHints hints) {
/* 36 */     return new ContourCompositeContext(this.offset, srcColorModel, dstColorModel);
/*    */   }
/*    */   
/*    */   public int hashCode() {
/* 40 */     return 0;
/*    */   }
/*    */   
/*    */   public boolean equals(Object o) {
/* 44 */     if (!(o instanceof ContourComposite))
/* 45 */       return false; 
/* 46 */     return true;
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\jhlabs\composite\ContourComposite.class
 * Java compiler version: 1 (45.3)
 * JD-Core Version:       1.1.3
 */