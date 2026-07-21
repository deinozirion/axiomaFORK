/*     */ package org.luaj.vm2.lib.jse;
/*     */ 
/*     */ import java.io.IOException;
/*     */ import java.io.InputStream;
/*     */ import java.io.OutputStream;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ final class CopyThread
/*     */   extends Thread
/*     */ {
/*     */   private final OutputStream output;
/*     */   private final OutputStream ownedOutput;
/*     */   private final InputStream ownedInput;
/*     */   private final InputStream input;
/*     */   
/*     */   private CopyThread(OutputStream output, OutputStream ownedOutput, InputStream ownedInput, InputStream input) {
/* 117 */     this.output = output;
/* 118 */     this.ownedOutput = ownedOutput;
/* 119 */     this.ownedInput = ownedInput;
/* 120 */     this.input = input;
/*     */   }
/*     */ 
/*     */   
/*     */   public void run() {
/*     */     try {
/* 126 */       byte[] buf = new byte[1024];
/*     */       try {
/*     */         int r;
/* 129 */         while ((r = this.input.read(buf)) >= 0) {
/* 130 */           this.output.write(buf, 0, r);
/*     */         }
/*     */       } finally {
/* 133 */         if (this.ownedInput != null)
/* 134 */           this.ownedInput.close(); 
/* 135 */         if (this.ownedOutput != null)
/* 136 */           this.ownedOutput.close(); 
/*     */       } 
/* 138 */     } catch (IOException e) {
/* 139 */       e.printStackTrace();
/*     */     } 
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\org\luaj\vm2\lib\jse\JseProcess$CopyThread.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */