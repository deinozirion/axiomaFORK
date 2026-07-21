/*    */ package com.moulberry.axiom.editor.styles;
/*    */ 
/*    */ import it.unimi.dsi.fastutil.ints.Int2FloatMap;
/*    */ import it.unimi.dsi.fastutil.ints.Int2FloatRBTreeMap;
/*    */ import it.unimi.dsi.fastutil.ints.Int2IntMap;
/*    */ import it.unimi.dsi.fastutil.ints.Int2IntRBTreeMap;
/*    */ import it.unimi.dsi.fastutil.objects.ObjectIterator;
/*    */ import net.minecraft.class_2540;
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
/*    */ public final class ModifiedStyleValues
/*    */   extends Record
/*    */ {
/*    */   private final Int2IntMap changedColors;
/*    */   private final Int2FloatMap changedVars;
/*    */   
/*    */   public final String toString() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> toString : (Lcom/moulberry/axiom/editor/styles/StyleHelper$ModifiedStyleValues;)Ljava/lang/String;
/*    */     //   6: areturn
/*    */     // Line number table:
/*    */     //   Java source line number -> byte code offset
/*    */     //   #64	-> 0
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lcom/moulberry/axiom/editor/styles/StyleHelper$ModifiedStyleValues;
/*    */   }
/*    */   
/*    */   public final int hashCode() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lcom/moulberry/axiom/editor/styles/StyleHelper$ModifiedStyleValues;)I
/*    */     //   6: ireturn
/*    */     // Line number table:
/*    */     //   Java source line number -> byte code offset
/*    */     //   #64	-> 0
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lcom/moulberry/axiom/editor/styles/StyleHelper$ModifiedStyleValues;
/*    */   }
/*    */   
/*    */   public final boolean equals(Object o) {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lcom/moulberry/axiom/editor/styles/StyleHelper$ModifiedStyleValues;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Line number table:
/*    */     //   Java source line number -> byte code offset
/*    */     //   #64	-> 0
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lcom/moulberry/axiom/editor/styles/StyleHelper$ModifiedStyleValues;
/*    */     //   0	8	1	o	Ljava/lang/Object;
/*    */   }
/*    */   
/*    */   public ModifiedStyleValues(Int2IntMap changedColors, Int2FloatMap changedVars) {
/* 64 */     this.changedColors = changedColors; this.changedVars = changedVars; } public Int2IntMap changedColors() { return this.changedColors; } public Int2FloatMap changedVars() { return this.changedVars; }
/*    */    public void write(class_2540 byteBuf) {
/* 66 */     byteBuf.method_10804(this.changedColors.size()); ObjectIterator<Int2IntMap.Entry> objectIterator;
/* 67 */     for (objectIterator = this.changedColors.int2IntEntrySet().iterator(); objectIterator.hasNext(); ) { Int2IntMap.Entry entry = objectIterator.next();
/* 68 */       byteBuf.method_10804(entry.getIntKey());
/* 69 */       byteBuf.method_53002(entry.getIntValue()); }
/*    */ 
/*    */     
/* 72 */     byteBuf.method_10804(this.changedVars.size());
/* 73 */     for (objectIterator = this.changedVars.int2FloatEntrySet().iterator(); objectIterator.hasNext(); ) { Int2FloatMap.Entry entry = (Int2FloatMap.Entry)objectIterator.next();
/* 74 */       byteBuf.method_10804(entry.getIntKey());
/* 75 */       byteBuf.method_52941(entry.getFloatValue()); }
/*    */   
/*    */   }
/*    */   @Nullable
/*    */   public static ModifiedStyleValues read(class_2540 byteBuf) {
/*    */     try {
/* 81 */       Int2IntRBTreeMap int2IntRBTreeMap = new Int2IntRBTreeMap();
/* 82 */       int changedColorCount = byteBuf.method_10816();
/* 83 */       for (int i = 0; i < changedColorCount; i++) {
/* 84 */         int2IntRBTreeMap.put(byteBuf.method_10816(), byteBuf.readInt());
/*    */       }
/*    */       
/* 87 */       Int2FloatRBTreeMap int2FloatRBTreeMap = new Int2FloatRBTreeMap();
/* 88 */       int changedVarCount = byteBuf.method_10816();
/* 89 */       for (int j = 0; j < changedVarCount; j++) {
/* 90 */         int2FloatRBTreeMap.put(byteBuf.method_10816(), byteBuf.readFloat());
/*    */       }
/* 92 */       return new ModifiedStyleValues((Int2IntMap)int2IntRBTreeMap, (Int2FloatMap)int2FloatRBTreeMap);
/* 93 */     } catch (Exception e) {
/* 94 */       return null;
/*    */     } 
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\editor\styles\StyleHelper$ModifiedStyleValues.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */