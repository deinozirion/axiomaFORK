/*    */ package com.moulberry.axiom.operations;
/*    */ 
/*    */ 
/*    */ public final class Information extends Record {
/*    */   private final List<AnalyzeBlocksOperation.InformationEntry> list;
/*    */   private final int total;
/*    */   
/*    */   public final String toString() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> toString : (Lcom/moulberry/axiom/operations/AnalyzeBlocksOperation$Information;)Ljava/lang/String;
/*    */     //   6: areturn
/*    */     // Line number table:
/*    */     //   Java source line number -> byte code offset
/*    */     //   #20	-> 0
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lcom/moulberry/axiom/operations/AnalyzeBlocksOperation$Information;
/*    */   }
/*    */   
/*    */   public final int hashCode() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lcom/moulberry/axiom/operations/AnalyzeBlocksOperation$Information;)I
/*    */     //   6: ireturn
/*    */     // Line number table:
/*    */     //   Java source line number -> byte code offset
/*    */     //   #20	-> 0
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lcom/moulberry/axiom/operations/AnalyzeBlocksOperation$Information;
/*    */   }
/*    */   
/*    */   public final boolean equals(Object o) {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lcom/moulberry/axiom/operations/AnalyzeBlocksOperation$Information;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Line number table:
/*    */     //   Java source line number -> byte code offset
/*    */     //   #20	-> 0
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lcom/moulberry/axiom/operations/AnalyzeBlocksOperation$Information;
/*    */     //   0	8	1	o	Ljava/lang/Object;
/*    */   }
/*    */   
/* 20 */   public Information(List<AnalyzeBlocksOperation.InformationEntry> list, int total) { this.list = list; this.total = total; } public List<AnalyzeBlocksOperation.InformationEntry> list() { return this.list; } public int total() { return this.total; }
/*    */    public Information(Map<CustomBlock, IntWrapper> map) {
/* 22 */     this(sort(map));
/*    */   }
/*    */   
/*    */   public Information(List<AnalyzeBlocksOperation.InformationEntry> list) {
/* 26 */     this(list, count(list));
/*    */   }
/*    */   
/*    */   private static int count(List<AnalyzeBlocksOperation.InformationEntry> list) {
/* 30 */     int count = 0;
/* 31 */     for (AnalyzeBlocksOperation.InformationEntry informationEntry : list) {
/* 32 */       count += informationEntry.count();
/*    */     }
/* 34 */     return count;
/*    */   }
/*    */   
/*    */   private static List<AnalyzeBlocksOperation.InformationEntry> sort(Map<CustomBlock, IntWrapper> map) {
/* 38 */     List<AnalyzeBlocksOperation.InformationEntry> list = new ArrayList<>();
/* 39 */     for (Map.Entry<CustomBlock, IntWrapper> entry : map.entrySet()) {
/* 40 */       list.add(new AnalyzeBlocksOperation.InformationEntry(entry.getKey(), ((IntWrapper)entry.getValue()).value));
/*    */     }
/* 42 */     list.sort(Comparator.comparingInt(k -> -k.count));
/* 43 */     return list;
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\operations\AnalyzeBlocksOperation$Information.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */