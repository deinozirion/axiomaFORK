/*    */ package com.moulberry.axiom.blueprint;
/*    */ 
/*    */ import java.util.Map;
/*    */ 
/*    */ public final class ServerBlueprintRegistry extends Record {
/*    */   private final Map<String, RawBlueprint> blueprints;
/*    */   
/*  8 */   public ServerBlueprintRegistry(Map<String, RawBlueprint> blueprints) { this.blueprints = blueprints; } public final String toString() { // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> toString : (Lcom/moulberry/axiom/blueprint/ServerBlueprintRegistry;)Ljava/lang/String;
/*    */     //   6: areturn
/*    */     // Line number table:
/*    */     //   Java source line number -> byte code offset
/*    */     //   #8	-> 0
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*  8 */     //   0	7	0	this	Lcom/moulberry/axiom/blueprint/ServerBlueprintRegistry; } public Map<String, RawBlueprint> blueprints() { return this.blueprints; }
/*    */   public final int hashCode() { // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lcom/moulberry/axiom/blueprint/ServerBlueprintRegistry;)I
/*    */     //   6: ireturn
/*    */     // Line number table:
/*    */     //   Java source line number -> byte code offset
/*    */     //   #8	-> 0
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lcom/moulberry/axiom/blueprint/ServerBlueprintRegistry; }
/*    */   public final boolean equals(Object o) { // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lcom/moulberry/axiom/blueprint/ServerBlueprintRegistry;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Line number table:
/*    */     //   Java source line number -> byte code offset
/*    */     //   #8	-> 0
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lcom/moulberry/axiom/blueprint/ServerBlueprintRegistry;
/*    */     //   0	8	1	o	Ljava/lang/Object; } public void writeManifest(class_2540 friendlyByteBuf) {
/* 11 */     for (Map.Entry<String, RawBlueprint> entry : this.blueprints.entrySet()) {
/* 12 */       friendlyByteBuf.method_10814(entry.getKey());
/* 13 */       RawBlueprint.writeHeader(friendlyByteBuf, entry.getValue());
/*    */     } 
/* 15 */     friendlyByteBuf.method_10814("");
/*    */   }
/*    */   
/*    */   public static ServerBlueprintRegistry readManifest(class_2540 friendlyByteBuf) {
/* 19 */     Map<String, RawBlueprint> blueprints = new HashMap<>();
/*    */     
/*    */     while (true) {
/* 22 */       String path = friendlyByteBuf.method_19772();
/* 23 */       if (path.isEmpty()) {
/* 24 */         return new ServerBlueprintRegistry(blueprints);
/*    */       }
/*    */       
/* 27 */       blueprints.put(path, RawBlueprint.readHeader(friendlyByteBuf));
/*    */     } 
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\blueprint\ServerBlueprintRegistry.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */