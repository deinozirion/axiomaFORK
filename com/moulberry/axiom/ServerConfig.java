/*    */ package com.moulberry.axiom;
/*    */ public final class ServerConfig extends Record { private final int setBufferMaxSize;
/*    */   private final int blueprintVersion;
/*    */   private final Set<class_2248> blocksWithCustomData;
/*    */   private final Set<class_2248> ignoreRotationSet;
/*    */   
/*    */   public final String toString() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> toString : (Lcom/moulberry/axiom/ServerConfig;)Ljava/lang/String;
/*    */     //   6: areturn
/*    */     // Line number table:
/*    */     //   Java source line number -> byte code offset
/*    */     //   #15	-> 0
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lcom/moulberry/axiom/ServerConfig;
/*    */   }
/*    */   
/*    */   public final int hashCode() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lcom/moulberry/axiom/ServerConfig;)I
/*    */     //   6: ireturn
/*    */     // Line number table:
/*    */     //   Java source line number -> byte code offset
/*    */     //   #15	-> 0
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lcom/moulberry/axiom/ServerConfig;
/*    */   }
/*    */   
/* 15 */   public ServerConfig(int setBufferMaxSize, int blueprintVersion, Set<class_2248> blocksWithCustomData, Set<class_2248> ignoreRotationSet) { this.setBufferMaxSize = setBufferMaxSize; this.blueprintVersion = blueprintVersion; this.blocksWithCustomData = blocksWithCustomData; this.ignoreRotationSet = ignoreRotationSet; } public final boolean equals(Object o) { // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lcom/moulberry/axiom/ServerConfig;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Line number table:
/*    */     //   Java source line number -> byte code offset
/*    */     //   #15	-> 0
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lcom/moulberry/axiom/ServerConfig;
/* 15 */     //   0	8	1	o	Ljava/lang/Object; } public int setBufferMaxSize() { return this.setBufferMaxSize; } public int blueprintVersion() { return this.blueprintVersion; } public Set<class_2248> blocksWithCustomData() { return this.blocksWithCustomData; } public Set<class_2248> ignoreRotationSet() { return this.ignoreRotationSet; }
/*    */   
/*    */   public static ServerConfig createDefault() {
/* 18 */     return new ServerConfig(1048576, 2, Set.of(), Set.of());
/*    */   }
/*    */   
/*    */   public void write(class_2540 buf) {
/* 22 */     buf.method_53002(this.setBufferMaxSize);
/* 23 */     buf.method_10804(this.blueprintVersion);
/* 24 */     buf.method_34062(this.blocksWithCustomData, NetworkHelper::writeBlock);
/* 25 */     buf.method_34062(this.ignoreRotationSet, NetworkHelper::writeBlock);
/*    */   }
/*    */   
/*    */   public static ServerConfig read(class_2540 buf) {
/* 29 */     int setBufferMaxSize = buf.readInt();
/* 30 */     int blueprintVersion = buf.method_10816();
/* 31 */     Set<class_2248> blockWithCustomData = (Set<class_2248>)buf.method_34068(java.util.HashSet::new, NetworkHelper::readBlock);
/* 32 */     Set<class_2248> ignoreRotationSet = (Set<class_2248>)buf.method_34068(java.util.HashSet::new, NetworkHelper::readBlock);
/*    */     
/* 34 */     return new ServerConfig(setBufferMaxSize, blueprintVersion, blockWithCustomData, ignoreRotationSet);
/*    */   } }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\ServerConfig.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */