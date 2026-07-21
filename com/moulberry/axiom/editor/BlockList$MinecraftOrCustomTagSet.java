/*    */ package com.moulberry.axiom.editor;
/*    */ 
/*    */ import java.util.List;
/*    */ import java.util.Set;
/*    */ import net.minecraft.class_2248;
/*    */ import net.minecraft.class_2960;
/*    */ import net.minecraft.class_6885;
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
/*    */ public final class MinecraftOrCustomTagSet
/*    */   extends Record
/*    */ {
/*    */   private final class_2960 name;
/*    */   @Nullable
/*    */   private final class_6885<class_2248> minecraft;
/*    */   @Nullable
/*    */   private final List<class_2960> customList;
/*    */   @Nullable
/*    */   private final Set<class_2960> customSet;
/*    */   
/*    */   @Nullable
/*    */   public Set<class_2960> customSet() {
/* 38 */     return this.customSet; } @Nullable public List<class_2960> customList() { return this.customList; } @Nullable public class_6885<class_2248> minecraft() { return this.minecraft; } public class_2960 name() { return this.name; } public final boolean equals(Object o) { // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lcom/moulberry/axiom/editor/BlockList$MinecraftOrCustomTagSet;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Line number table:
/*    */     //   Java source line number -> byte code offset
/*    */     //   #38	-> 0
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lcom/moulberry/axiom/editor/BlockList$MinecraftOrCustomTagSet;
/* 38 */     //   0	8	1	o	Ljava/lang/Object; } public MinecraftOrCustomTagSet(class_2960 name, @Nullable class_6885<class_2248> minecraft, @Nullable List<class_2960> customList, @Nullable Set<class_2960> customSet) { this.name = name; this.minecraft = minecraft; this.customList = customList; this.customSet = customSet; }
/*    */   public final int hashCode() { // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lcom/moulberry/axiom/editor/BlockList$MinecraftOrCustomTagSet;)I
/*    */     //   6: ireturn
/*    */     // Line number table:
/*    */     //   Java source line number -> byte code offset
/*    */     //   #38	-> 0
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lcom/moulberry/axiom/editor/BlockList$MinecraftOrCustomTagSet; }
/*    */   public final String toString() { // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> toString : (Lcom/moulberry/axiom/editor/BlockList$MinecraftOrCustomTagSet;)Ljava/lang/String;
/*    */     //   6: areturn
/*    */     // Line number table:
/*    */     //   Java source line number -> byte code offset
/*    */     //   #38	-> 0
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/* 40 */     //   0	7	0	this	Lcom/moulberry/axiom/editor/BlockList$MinecraftOrCustomTagSet; } public MinecraftOrCustomTagSet(class_2960 name, @Nullable class_6885<class_2248> minecraft, @Nullable Set<class_2960> customSet) { this(name, minecraft, BlockList.sortedList(customSet), customSet); }
/*    */ 
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\editor\BlockList$MinecraftOrCustomTagSet.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */