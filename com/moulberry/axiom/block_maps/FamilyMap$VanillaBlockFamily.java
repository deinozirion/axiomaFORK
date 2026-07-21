/*    */ package com.moulberry.axiom.block_maps;
/*    */ 
/*    */ import java.util.Map;
/*    */ import net.minecraft.class_2248;
/*    */ import net.minecraft.class_5794;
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
/*    */ final class VanillaBlockFamily
/*    */   extends Record
/*    */   implements FamilyMap.AxiomBlockFamily
/*    */ {
/*    */   private final class_5794 family;
/*    */   private final Map<FamilyMap.AxiomBlockVariant, class_2248> additionalVariants;
/*    */   
/*    */   public final String toString() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> toString : (Lcom/moulberry/axiom/block_maps/FamilyMap$VanillaBlockFamily;)Ljava/lang/String;
/*    */     //   6: areturn
/*    */     // Line number table:
/*    */     //   Java source line number -> byte code offset
/*    */     //   #48	-> 0
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lcom/moulberry/axiom/block_maps/FamilyMap$VanillaBlockFamily;
/*    */   }
/*    */   
/*    */   public final int hashCode() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lcom/moulberry/axiom/block_maps/FamilyMap$VanillaBlockFamily;)I
/*    */     //   6: ireturn
/*    */     // Line number table:
/*    */     //   Java source line number -> byte code offset
/*    */     //   #48	-> 0
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lcom/moulberry/axiom/block_maps/FamilyMap$VanillaBlockFamily;
/*    */   }
/*    */   
/*    */   public final boolean equals(Object o) {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lcom/moulberry/axiom/block_maps/FamilyMap$VanillaBlockFamily;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Line number table:
/*    */     //   Java source line number -> byte code offset
/*    */     //   #48	-> 0
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lcom/moulberry/axiom/block_maps/FamilyMap$VanillaBlockFamily;
/*    */     //   0	8	1	o	Ljava/lang/Object;
/*    */   }
/*    */   
/*    */   private VanillaBlockFamily(class_5794 family, Map<FamilyMap.AxiomBlockVariant, class_2248> additionalVariants) {
/* 48 */     this.family = family; this.additionalVariants = additionalVariants; } public class_5794 family() { return this.family; } public Map<FamilyMap.AxiomBlockVariant, class_2248> additionalVariants() { return this.additionalVariants; }
/*    */   
/*    */   public class_2248 getBaseBlock() {
/* 51 */     return this.family.method_33469();
/*    */   }
/*    */ 
/*    */   
/*    */   @Nullable
/*    */   public class_2248 getVariant(FamilyMap.AxiomBlockVariant variant) {
/* 57 */     if (variant instanceof FamilyMap.VanillaBlockVariant) { FamilyMap.VanillaBlockVariant vanilla = (FamilyMap.VanillaBlockVariant)variant;
/* 58 */       class_2248 block = this.family.method_33470(vanilla.variant);
/* 59 */       if (block != null) {
/* 60 */         return block;
/*    */       } }
/*    */     
/* 63 */     return this.additionalVariants.get(variant);
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\block_maps\FamilyMap$VanillaBlockFamily.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */