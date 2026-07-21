/*    */ package com.moulberry.axiom.core_rendering;
/*    */ public final class AxiomBufferUsage extends Record { private final int usageFlags;
/*    */   private static final int USAGE_MAP_READ = 1;
/*    */   
/*  5 */   public AxiomBufferUsage(int usageFlags) { this.usageFlags = usageFlags; } private static final int USAGE_MAP_WRITE = 2; private static final int USAGE_HINT_CLIENT_STORAGE = 4; public int usageFlags() { return this.usageFlags; }
/*    */   
/*    */   public final String toString() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> toString : (Lcom/moulberry/axiom/core_rendering/AxiomBufferUsage;)Ljava/lang/String;
/*    */     //   6: areturn
/*    */     // Line number table:
/*    */     //   Java source line number -> byte code offset
/*    */     //   #5	-> 0
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lcom/moulberry/axiom/core_rendering/AxiomBufferUsage;
/*    */   }
/*    */   
/*    */   public final int hashCode() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lcom/moulberry/axiom/core_rendering/AxiomBufferUsage;)I
/*    */     //   6: ireturn
/*    */     // Line number table:
/*    */     //   Java source line number -> byte code offset
/*    */     //   #5	-> 0
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lcom/moulberry/axiom/core_rendering/AxiomBufferUsage;
/*    */   }
/*    */   
/*    */   public final boolean equals(Object o) {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lcom/moulberry/axiom/core_rendering/AxiomBufferUsage;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Line number table:
/*    */     //   Java source line number -> byte code offset
/*    */     //   #5	-> 0
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lcom/moulberry/axiom/core_rendering/AxiomBufferUsage;
/*    */     //   0	8	1	o	Ljava/lang/Object;
/*    */   }
/*    */   
/* 19 */   public static AxiomBufferUsage STREAM_READ = new AxiomBufferUsage(5);
/* 20 */   public static AxiomBufferUsage STATIC_READ = new AxiomBufferUsage(1);
/* 21 */   public static AxiomBufferUsage STREAM_WRITE = new AxiomBufferUsage(6);
/* 22 */   public static AxiomBufferUsage STATIC_WRITE = new AxiomBufferUsage(2);
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public class_8555 bufferUsage() {
/* 31 */     boolean dynamic = ((this.usageFlags & 0x4) != 0);
/* 32 */     if ((this.usageFlags & 0x1) != 0)
/* 33 */       return dynamic ? class_8555.field_54344 : class_8555.field_54342; 
/* 34 */     if ((this.usageFlags & 0x2) != 0) {
/* 35 */       return dynamic ? class_8555.field_54341 : class_8555.field_54340;
/*    */     }
/* 37 */     return class_8555.field_54340;
/*    */   } }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\core_rendering\AxiomBufferUsage.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */