/*     */ package com.moulberry.axiom.displayentity;
/*     */ 
/*     */ import net.minecraft.class_2487;
/*     */ import net.minecraft.class_2512;
/*     */ import net.minecraft.class_2520;
/*     */ import net.minecraft.class_2680;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public final class DisplayEntityBlockObject
/*     */   extends Record
/*     */   implements DisplayEntityObject
/*     */ {
/*     */   private final class_2680 blockState;
/*     */   private final DisplayEntityObject.GenericDisplayEntityData genericDisplayEntityData;
/*     */   
/*     */   public final String toString() {
/*     */     // Byte code:
/*     */     //   0: aload_0
/*     */     //   1: <illegal opcode> toString : (Lcom/moulberry/axiom/displayentity/DisplayEntityObject$DisplayEntityBlockObject;)Ljava/lang/String;
/*     */     //   6: areturn
/*     */     // Line number table:
/*     */     //   Java source line number -> byte code offset
/*     */     //   #86	-> 0
/*     */     // Local variable table:
/*     */     //   start	length	slot	name	descriptor
/*     */     //   0	7	0	this	Lcom/moulberry/axiom/displayentity/DisplayEntityObject$DisplayEntityBlockObject;
/*     */   }
/*     */   
/*     */   public final int hashCode() {
/*     */     // Byte code:
/*     */     //   0: aload_0
/*     */     //   1: <illegal opcode> hashCode : (Lcom/moulberry/axiom/displayentity/DisplayEntityObject$DisplayEntityBlockObject;)I
/*     */     //   6: ireturn
/*     */     // Line number table:
/*     */     //   Java source line number -> byte code offset
/*     */     //   #86	-> 0
/*     */     // Local variable table:
/*     */     //   start	length	slot	name	descriptor
/*     */     //   0	7	0	this	Lcom/moulberry/axiom/displayentity/DisplayEntityObject$DisplayEntityBlockObject;
/*     */   }
/*     */   
/*     */   public final boolean equals(Object o) {
/*     */     // Byte code:
/*     */     //   0: aload_0
/*     */     //   1: aload_1
/*     */     //   2: <illegal opcode> equals : (Lcom/moulberry/axiom/displayentity/DisplayEntityObject$DisplayEntityBlockObject;Ljava/lang/Object;)Z
/*     */     //   7: ireturn
/*     */     // Line number table:
/*     */     //   Java source line number -> byte code offset
/*     */     //   #86	-> 0
/*     */     // Local variable table:
/*     */     //   start	length	slot	name	descriptor
/*     */     //   0	8	0	this	Lcom/moulberry/axiom/displayentity/DisplayEntityObject$DisplayEntityBlockObject;
/*     */     //   0	8	1	o	Ljava/lang/Object;
/*     */   }
/*     */   
/*     */   public DisplayEntityBlockObject(class_2680 blockState, DisplayEntityObject.GenericDisplayEntityData genericDisplayEntityData) {
/*  86 */     this.blockState = blockState; this.genericDisplayEntityData = genericDisplayEntityData; } public class_2680 blockState() { return this.blockState; } public DisplayEntityObject.GenericDisplayEntityData genericDisplayEntityData() { return this.genericDisplayEntityData; }
/*     */   
/*     */   public String entityType() {
/*  89 */     return "block_display";
/*     */   }
/*     */ 
/*     */   
/*     */   public class_2487 getNbt(boolean entityHasBrightness) {
/*  94 */     class_2487 compoundTag = new class_2487();
/*     */     
/*  96 */     compoundTag.method_10566("block_state", (class_2520)class_2512.method_10686(this.blockState));
/*     */     
/*  98 */     this.genericDisplayEntityData.write(compoundTag, entityHasBrightness);
/*     */     
/* 100 */     return compoundTag;
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\displayentity\DisplayEntityObject$DisplayEntityBlockObject.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */