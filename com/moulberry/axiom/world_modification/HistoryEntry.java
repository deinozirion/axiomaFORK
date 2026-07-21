/*    */ package com.moulberry.axiom.world_modification;
/*    */ public final class HistoryEntry<T> extends Record {
/*    */   private final T forwards;
/*    */   private final T backwards;
/*    */   private final class_2338 origin;
/*    */   private final String description;
/*    */   private final int bytes;
/*    */   private final int modifiers;
/*    */   private final AdditionalUndoOperation additionalUndoOperation;
/*    */   
/* 11 */   public HistoryEntry(T forwards, T backwards, class_2338 origin, String description, int bytes, int modifiers, AdditionalUndoOperation additionalUndoOperation) { this.forwards = forwards; this.backwards = backwards; this.origin = origin; this.description = description; this.bytes = bytes; this.modifiers = modifiers; this.additionalUndoOperation = additionalUndoOperation; } public final String toString() { // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> toString : (Lcom/moulberry/axiom/world_modification/HistoryEntry;)Ljava/lang/String;
/*    */     //   6: areturn
/*    */     // Line number table:
/*    */     //   Java source line number -> byte code offset
/*    */     //   #11	-> 0
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lcom/moulberry/axiom/world_modification/HistoryEntry;
/*    */     // Local variable type table:
/*    */     //   start	length	slot	name	signature
/* 11 */     //   0	7	0	this	Lcom/moulberry/axiom/world_modification/HistoryEntry<TT;>; } public T forwards() { return this.forwards; } public final int hashCode() { // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lcom/moulberry/axiom/world_modification/HistoryEntry;)I
/*    */     //   6: ireturn
/*    */     // Line number table:
/*    */     //   Java source line number -> byte code offset
/*    */     //   #11	-> 0
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lcom/moulberry/axiom/world_modification/HistoryEntry;
/*    */     // Local variable type table:
/*    */     //   start	length	slot	name	signature
/*    */     //   0	7	0	this	Lcom/moulberry/axiom/world_modification/HistoryEntry<TT;>; } public final boolean equals(Object o) { // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lcom/moulberry/axiom/world_modification/HistoryEntry;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Line number table:
/*    */     //   Java source line number -> byte code offset
/*    */     //   #11	-> 0
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lcom/moulberry/axiom/world_modification/HistoryEntry;
/*    */     //   0	8	1	o	Ljava/lang/Object;
/*    */     // Local variable type table:
/*    */     //   start	length	slot	name	signature
/* 11 */     //   0	8	0	this	Lcom/moulberry/axiom/world_modification/HistoryEntry<TT;>; } public T backwards() { return this.backwards; } public class_2338 origin() { return this.origin; } public String description() { return this.description; } public int bytes() { return this.bytes; } public int modifiers() { return this.modifiers; } public AdditionalUndoOperation additionalUndoOperation() { return this.additionalUndoOperation; }
/*    */ 
/*    */ 
/*    */   
/* 15 */   public static int MODIFIER_PASTE = 1;
/*    */   
/* 17 */   public static int MODIFIER_CUT = 2;
/*    */   
/* 19 */   public static int MODIFIER_SELECT_ON_BACKSTEP = 4;
/*    */   
/* 21 */   public static int MODIFIER_CAN_BE_UNDONE_INGAME = 8;
/* 22 */   private static int MODIFIER_SAVE_WITH_VOID_AIR_AS_EMPTY = 16;
/*    */ 
/*    */   
/* 25 */   public static int MODIFIER_KEEP_EXISTING = 65536;
/*    */   
/*    */   public HistoryEntry(T forwards, T backwards, class_2338 origin, String description, int modifiers) {
/* 28 */     this(forwards, backwards, origin, description, calculateBytes(forwards, backwards), modifiers, null);
/*    */   }
/*    */   
/*    */   public HistoryEntry(T forwards, T backwards, class_2338 origin, String description, int modifiers, AdditionalUndoOperation additionalUndoOperation) {
/* 32 */     this(forwards, backwards, origin, description, calculateBytes(forwards, backwards), modifiers, additionalUndoOperation);
/*    */   }
/*    */   
/*    */   public void save(class_2540 out) {
/* 36 */     out.method_10807(this.origin);
/* 37 */     out.method_10814(this.description);
/* 38 */     out.method_52997(this.modifiers | MODIFIER_SAVE_WITH_VOID_AIR_AS_EMPTY);
/* 39 */     out.method_53002(DFUHelper.DATA_VERSION);
/*    */     
/* 41 */     T t = this.forwards; if (t instanceof BlockBuffer) { BlockBuffer blockBuffer = (BlockBuffer)t;
/* 42 */       out.method_52997(0);
/* 43 */       blockBuffer.saveNBT(out, class_2246.field_10243.method_9564());
/* 44 */       ((BlockBuffer)this.backwards).saveNBT(out, class_2246.field_10243.method_9564()); }
/* 45 */     else { t = this.forwards; if (t instanceof BiomeBuffer) { BiomeBuffer biomeBuffer = (BiomeBuffer)t;
/* 46 */         out.method_52997(1);
/* 47 */         biomeBuffer.save(out);
/* 48 */         ((BiomeBuffer)this.backwards).save(out); }
/*    */       else
/* 50 */       { throw new FaultyImplementationError("Unknown buffer type: " + String.valueOf(this.forwards.getClass())); }
/*    */        }
/*    */      } public static HistoryEntry<BlockOrBiomeBuffer> load(class_2540 friendlyByteBuf) { BlockBuffer blockBuffer1; BiomeBuffer forwards;
/*    */     BlockBuffer blockBuffer2;
/*    */     BiomeBuffer backwards;
/* 55 */     class_2338 origin = friendlyByteBuf.method_10811();
/* 56 */     String description = friendlyByteBuf.method_19772();
/* 57 */     int modifiers = friendlyByteBuf.readByte();
/* 58 */     int dataVersion = friendlyByteBuf.readInt();
/*    */     
/* 60 */     class_2680 emptyState = class_2246.field_10369.method_9564();
/* 61 */     if ((modifiers & MODIFIER_SAVE_WITH_VOID_AIR_AS_EMPTY) != 0) {
/* 62 */       modifiers &= MODIFIER_SAVE_WITH_VOID_AIR_AS_EMPTY ^ 0xFFFFFFFF;
/* 63 */       emptyState = class_2246.field_10243.method_9564();
/*    */     } 
/*    */     
/* 66 */     int bufferType = friendlyByteBuf.readByte();
/* 67 */     switch (bufferType) {
/*    */       case 0:
/* 69 */         blockBuffer1 = BlockBuffer.loadNBT(friendlyByteBuf, dataVersion, emptyState);
/* 70 */         blockBuffer2 = BlockBuffer.loadNBT(friendlyByteBuf, dataVersion, emptyState);
/* 71 */         return new HistoryEntry<>(blockBuffer1, blockBuffer2, origin, description, modifiers);
/*    */       
/*    */       case 1:
/* 74 */         forwards = BiomeBuffer.load(friendlyByteBuf);
/* 75 */         backwards = BiomeBuffer.load(friendlyByteBuf);
/* 76 */         return new HistoryEntry<>(forwards, backwards, origin, description, modifiers);
/*    */     } 
/* 78 */     throw new FaultyImplementationError("Unknown buffer type: " + bufferType); }
/*    */ 
/*    */ 
/*    */   
/*    */   public boolean hasModifier(int modifier) {
/* 83 */     return ((this.modifiers & modifier) != 0);
/*    */   }
/*    */   
/*    */   private static <T> int calculateBytes(T forwards, T backwards) {
/* 87 */     if (forwards instanceof BlockBuffer) { BlockBuffer blockBuffer = (BlockBuffer)forwards;
/* 88 */       return blockBuffer.estimateSizeInRAM() + ((BlockBuffer)backwards).estimateSizeInRAM(); }
/*    */     
/* 90 */     return 0;
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\world_modification\HistoryEntry.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */