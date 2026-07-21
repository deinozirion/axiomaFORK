/*    */ package com.moulberry.axiom.editor.windows.clipboard;
/*    */ public final class PathWrapper extends Record {
/*    */   private final Path real;
/*    */   private final String fakePath;
/*    */   
/*  6 */   public PathWrapper(Path real, String fakePath) { this.real = real; this.fakePath = fakePath; } public Path real() { return this.real; } public final String toString() { // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> toString : (Lcom/moulberry/axiom/editor/windows/clipboard/PathWrapper;)Ljava/lang/String;
/*    */     //   6: areturn
/*    */     // Line number table:
/*    */     //   Java source line number -> byte code offset
/*    */     //   #6	-> 0
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*  6 */     //   0	7	0	this	Lcom/moulberry/axiom/editor/windows/clipboard/PathWrapper; } public String fakePath() { return this.fakePath; }
/*    */   
/*    */   public String getFileName() {
/*  9 */     if (this.real != null) {
/* 10 */       return this.real.getFileName().toString();
/*    */     }
/* 12 */     String[] split = this.fakePath.split("/");
/* 13 */     return split[split.length - 1];
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public boolean equals(Object o) {
/* 19 */     if (this == o) return true; 
/* 20 */     if (o == null || getClass() != o.getClass()) return false;
/*    */     
/* 22 */     PathWrapper that = (PathWrapper)o;
/*    */     
/* 24 */     if (!Objects.equals(this.real, that.real)) return false; 
/* 25 */     return Objects.equals(this.fakePath, that.fakePath);
/*    */   }
/*    */ 
/*    */   
/*    */   public int hashCode() {
/* 30 */     int result = (this.real != null) ? this.real.hashCode() : 0;
/* 31 */     result = 31 * result + ((this.fakePath != null) ? this.fakePath.hashCode() : 0);
/* 32 */     return result;
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\editor\windows\clipboard\PathWrapper.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */