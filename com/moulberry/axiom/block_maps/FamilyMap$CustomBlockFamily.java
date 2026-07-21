/*    */ package com.moulberry.axiom.block_maps;
/*    */ 
/*    */ import java.util.Map;
/*    */ import net.minecraft.class_2248;
/*    */ import org.jetbrains.annotations.Nullable;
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
/*    */ final class CustomBlockFamily
/*    */   extends Record
/*    */   implements FamilyMap.AxiomBlockFamily
/*    */ {
/*    */   private final class_2248 base;
/*    */   private final Map<FamilyMap.AxiomBlockVariant, class_2248> variants;
/*    */   
/*    */   public final String toString() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> toString : (Lcom/moulberry/axiom/block_maps/FamilyMap$CustomBlockFamily;)Ljava/lang/String;
/*    */     //   6: areturn
/*    */     // Line number table:
/*    */     //   Java source line number -> byte code offset
/*    */     //   #67	-> 0
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lcom/moulberry/axiom/block_maps/FamilyMap$CustomBlockFamily;
/*    */   }
/*    */   
/*    */   public final int hashCode() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lcom/moulberry/axiom/block_maps/FamilyMap$CustomBlockFamily;)I
/*    */     //   6: ireturn
/*    */     // Line number table:
/*    */     //   Java source line number -> byte code offset
/*    */     //   #67	-> 0
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lcom/moulberry/axiom/block_maps/FamilyMap$CustomBlockFamily;
/*    */   }
/*    */   
/*    */   public final boolean equals(Object o) {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lcom/moulberry/axiom/block_maps/FamilyMap$CustomBlockFamily;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Line number table:
/*    */     //   Java source line number -> byte code offset
/*    */     //   #67	-> 0
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lcom/moulberry/axiom/block_maps/FamilyMap$CustomBlockFamily;
/*    */     //   0	8	1	o	Ljava/lang/Object;
/*    */   }
/*    */   
/*    */   private CustomBlockFamily(class_2248 base, Map<FamilyMap.AxiomBlockVariant, class_2248> variants) {
/* 67 */     this.base = base; this.variants = variants; } public class_2248 base() { return this.base; } public Map<FamilyMap.AxiomBlockVariant, class_2248> variants() { return this.variants; }
/*    */   
/*    */   public class_2248 getBaseBlock() {
/* 70 */     return this.base;
/*    */   }
/*    */ 
/*    */   
/*    */   @Nullable
/*    */   public class_2248 getVariant(FamilyMap.AxiomBlockVariant variant) {
/* 76 */     return this.variants.get(variant);
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\block_maps\FamilyMap$CustomBlockFamily.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */