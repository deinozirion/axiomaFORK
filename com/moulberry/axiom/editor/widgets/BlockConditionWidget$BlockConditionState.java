/*    */ package com.moulberry.axiom.editor.widgets;
/*    */ 
/*    */ import com.moulberry.axiom.custom_blocks.CustomBlock;
/*    */ import com.moulberry.axiom.editor.BlockList;
/*    */ import com.moulberry.axiom.utils.BlockCondition;
/*    */ import java.util.Map;
/*    */ import net.minecraft.class_2769;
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
/*    */ public final class BlockConditionState
/*    */   extends Record
/*    */ {
/*    */   private final CustomBlock block;
/*    */   private final Map<class_2769<?>, Comparable<?>> selectedProperties;
/*    */   private final BlockList.MinecraftOrCustomTagSet tag;
/*    */   
/*    */   public final String toString() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> toString : (Lcom/moulberry/axiom/editor/widgets/BlockConditionWidget$BlockConditionState;)Ljava/lang/String;
/*    */     //   6: areturn
/*    */     // Line number table:
/*    */     //   Java source line number -> byte code offset
/*    */     //   #43	-> 0
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lcom/moulberry/axiom/editor/widgets/BlockConditionWidget$BlockConditionState;
/*    */   }
/*    */   
/*    */   public final int hashCode() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lcom/moulberry/axiom/editor/widgets/BlockConditionWidget$BlockConditionState;)I
/*    */     //   6: ireturn
/*    */     // Line number table:
/*    */     //   Java source line number -> byte code offset
/*    */     //   #43	-> 0
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lcom/moulberry/axiom/editor/widgets/BlockConditionWidget$BlockConditionState;
/*    */   }
/*    */   
/*    */   public final boolean equals(Object o) {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lcom/moulberry/axiom/editor/widgets/BlockConditionWidget$BlockConditionState;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Line number table:
/*    */     //   Java source line number -> byte code offset
/*    */     //   #43	-> 0
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lcom/moulberry/axiom/editor/widgets/BlockConditionWidget$BlockConditionState;
/*    */     //   0	8	1	o	Ljava/lang/Object;
/*    */   }
/*    */   
/*    */   public BlockConditionState(CustomBlock block, Map<class_2769<?>, Comparable<?>> selectedProperties, BlockList.MinecraftOrCustomTagSet tag) {
/* 43 */     this.block = block; this.selectedProperties = selectedProperties; this.tag = tag; } public CustomBlock block() { return this.block; } public Map<class_2769<?>, Comparable<?>> selectedProperties() { return this.selectedProperties; } public BlockList.MinecraftOrCustomTagSet tag() { return this.tag; }
/*    */    public BlockCondition createCondition() {
/* 45 */     return BlockConditionWidget.createCondition(this.block, this.selectedProperties, this.tag);
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\editor\widgets\BlockConditionWidget$BlockConditionState.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */