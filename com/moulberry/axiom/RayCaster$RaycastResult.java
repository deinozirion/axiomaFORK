/*    */ package com.moulberry.axiom;
/*    */ 
/*    */ import net.minecraft.class_2338;
/*    */ import net.minecraft.class_2350;
/*    */ import net.minecraft.class_243;
/*    */ 
/*    */ 
/*    */ 
/*    */ public final class RaycastResult
/*    */   extends Record
/*    */ {
/*    */   private final class_2338 blockPos;
/*    */   private final class_243 worldPos;
/*    */   private final class_2350 direction;
/*    */   private final boolean isSelection;
/*    */   
/*    */   public final String toString() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> toString : (Lcom/moulberry/axiom/RayCaster$RaycastResult;)Ljava/lang/String;
/*    */     //   6: areturn
/*    */     // Line number table:
/*    */     //   Java source line number -> byte code offset
/*    */     //   #30	-> 0
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lcom/moulberry/axiom/RayCaster$RaycastResult;
/*    */   }
/*    */   
/*    */   public final int hashCode() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lcom/moulberry/axiom/RayCaster$RaycastResult;)I
/*    */     //   6: ireturn
/*    */     // Line number table:
/*    */     //   Java source line number -> byte code offset
/*    */     //   #30	-> 0
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lcom/moulberry/axiom/RayCaster$RaycastResult;
/*    */   }
/*    */   
/*    */   public final boolean equals(Object o) {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lcom/moulberry/axiom/RayCaster$RaycastResult;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Line number table:
/*    */     //   Java source line number -> byte code offset
/*    */     //   #30	-> 0
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lcom/moulberry/axiom/RayCaster$RaycastResult;
/*    */     //   0	8	1	o	Ljava/lang/Object;
/*    */   }
/*    */   
/*    */   public class_2338 blockPos() {
/* 30 */     return this.blockPos; } public class_243 worldPos() { return this.worldPos; } public class_2350 direction() { return this.direction; } public boolean isSelection() { return this.isSelection; }
/*    */   
/* 32 */   public RaycastResult(class_2338 blockPos, class_243 worldPos, class_2350 direction, boolean isSelection) { blockPos = blockPos.method_10062();
/*    */     this.blockPos = blockPos;
/*    */     this.worldPos = worldPos;
/*    */     this.direction = direction;
/* 36 */     this.isSelection = isSelection; } public class_243 getPositionWithinBlock() { double x = Math.max(this.blockPos.method_10263() + 0.01D, Math.min(this.blockPos.method_10263() + 0.99D, this.worldPos.field_1352));
/* 37 */     double y = Math.max(this.blockPos.method_10264() + 0.01D, Math.min(this.blockPos.method_10264() + 0.99D, this.worldPos.field_1351));
/* 38 */     double z = Math.max(this.blockPos.method_10260() + 0.01D, Math.min(this.blockPos.method_10260() + 0.99D, this.worldPos.field_1350));
/* 39 */     return new class_243(x, y, z); }
/*    */ 
/*    */   
/*    */   public class_2338 getBlockPos() {
/* 43 */     return blockPos();
/*    */   }
/*    */   
/*    */   public class_2350 getDirection() {
/* 47 */     return direction();
/*    */   }
/*    */   
/*    */   public class_243 getLocation() {
/* 51 */     return worldPos();
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\RayCaster$RaycastResult.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */