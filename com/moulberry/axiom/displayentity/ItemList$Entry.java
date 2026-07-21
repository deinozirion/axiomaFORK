/*    */ package com.moulberry.axiom.displayentity;
/*    */ 
/*    */ import net.minecraft.class_1799;
/*    */ import net.minecraft.class_2960;
/*    */ import net.minecraft.class_4590;
/*    */ import net.minecraft.class_8104;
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
/*    */ public final class Entry
/*    */   extends Record
/*    */ {
/*    */   private final class_1799 itemStack;
/*    */   private final class_2960 location;
/*    */   private final String searchKey;
/*    */   @Nullable
/*    */   private final class_4590 defaultItemDisplayTransformation;
/*    */   @Nullable
/*    */   private final class_8104 defaultItemDisplayBrightness;
/*    */   
/*    */   public final String toString() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> toString : (Lcom/moulberry/axiom/displayentity/ItemList$Entry;)Ljava/lang/String;
/*    */     //   6: areturn
/*    */     // Line number table:
/*    */     //   Java source line number -> byte code offset
/*    */     //   #53	-> 0
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lcom/moulberry/axiom/displayentity/ItemList$Entry;
/*    */   }
/*    */   
/*    */   public final int hashCode() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lcom/moulberry/axiom/displayentity/ItemList$Entry;)I
/*    */     //   6: ireturn
/*    */     // Line number table:
/*    */     //   Java source line number -> byte code offset
/*    */     //   #53	-> 0
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lcom/moulberry/axiom/displayentity/ItemList$Entry;
/*    */   }
/*    */   
/*    */   public final boolean equals(Object o) {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lcom/moulberry/axiom/displayentity/ItemList$Entry;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Line number table:
/*    */     //   Java source line number -> byte code offset
/*    */     //   #53	-> 0
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lcom/moulberry/axiom/displayentity/ItemList$Entry;
/*    */     //   0	8	1	o	Ljava/lang/Object;
/*    */   }
/*    */   
/*    */   public Entry(class_1799 itemStack, class_2960 location, String searchKey, @Nullable class_4590 defaultItemDisplayTransformation, @Nullable class_8104 defaultItemDisplayBrightness) {
/* 53 */     this.itemStack = itemStack; this.location = location; this.searchKey = searchKey; this.defaultItemDisplayTransformation = defaultItemDisplayTransformation; this.defaultItemDisplayBrightness = defaultItemDisplayBrightness; } public class_1799 itemStack() { return this.itemStack; } public class_2960 location() { return this.location; } public String searchKey() { return this.searchKey; } @Nullable public class_4590 defaultItemDisplayTransformation() { return this.defaultItemDisplayTransformation; } @Nullable public class_8104 defaultItemDisplayBrightness() { return this.defaultItemDisplayBrightness; }
/*    */ 
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\displayentity\ItemList$Entry.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */