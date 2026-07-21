/*    */ package com.moulberry.axiom.world_properties;
/*    */ public final class WorldPropertyCategory extends Record {
/*    */   private final String name;
/*    */   private final boolean localizeName;
/*    */   
/*  6 */   public WorldPropertyCategory(String name, boolean localizeName) { this.name = name; this.localizeName = localizeName; } public final String toString() { // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> toString : (Lcom/moulberry/axiom/world_properties/WorldPropertyCategory;)Ljava/lang/String;
/*    */     //   6: areturn
/*    */     // Line number table:
/*    */     //   Java source line number -> byte code offset
/*    */     //   #6	-> 0
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*  6 */     //   0	7	0	this	Lcom/moulberry/axiom/world_properties/WorldPropertyCategory; } public String name() { return this.name; } public final int hashCode() { // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lcom/moulberry/axiom/world_properties/WorldPropertyCategory;)I
/*    */     //   6: ireturn
/*    */     // Line number table:
/*    */     //   Java source line number -> byte code offset
/*    */     //   #6	-> 0
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lcom/moulberry/axiom/world_properties/WorldPropertyCategory; } public final boolean equals(Object o) { // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lcom/moulberry/axiom/world_properties/WorldPropertyCategory;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Line number table:
/*    */     //   Java source line number -> byte code offset
/*    */     //   #6	-> 0
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lcom/moulberry/axiom/world_properties/WorldPropertyCategory;
/*  6 */     //   0	8	1	o	Ljava/lang/Object; } public boolean localizeName() { return this.localizeName; }
/*    */   
/*    */   public String getLocalizedName() {
/*  9 */     if (this.localizeName) {
/* 10 */       return AxiomI18n.get(this.name);
/*    */     }
/* 12 */     return this.name;
/*    */   }
/*    */ 
/*    */   
/*    */   public void write(class_2540 friendlyByteBuf) {
/* 17 */     friendlyByteBuf.method_10814(this.name);
/* 18 */     friendlyByteBuf.method_52964(this.localizeName);
/*    */   }
/*    */   
/*    */   public static WorldPropertyCategory read(class_2540 friendlyByteBuf) {
/* 22 */     return new WorldPropertyCategory(friendlyByteBuf
/* 23 */         .method_19772(), friendlyByteBuf
/* 24 */         .readBoolean());
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\world_properties\WorldPropertyCategory.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */