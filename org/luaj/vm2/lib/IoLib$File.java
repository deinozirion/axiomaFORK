/*     */ package org.luaj.vm2.lib;
/*     */ 
/*     */ import java.io.EOFException;
/*     */ import java.io.IOException;
/*     */ import org.luaj.vm2.LuaString;
/*     */ import org.luaj.vm2.LuaValue;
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
/*     */ public abstract class File
/*     */   extends LuaValue
/*     */ {
/*     */   public abstract void write(LuaString paramLuaString) throws IOException;
/*     */   
/*     */   public abstract void flush() throws IOException;
/*     */   
/*     */   public abstract boolean isstdfile();
/*     */   
/*     */   public abstract void close() throws IOException;
/*     */   
/*     */   public abstract boolean isclosed();
/*     */   
/*     */   public abstract int seek(String paramString, int paramInt) throws IOException;
/*     */   
/*     */   public abstract void setvbuf(String paramString, int paramInt);
/*     */   
/*     */   public abstract int remaining() throws IOException;
/*     */   
/*     */   public abstract int peek() throws IOException, EOFException;
/*     */   
/*     */   public abstract int read() throws IOException, EOFException;
/*     */   
/*     */   public abstract int read(byte[] paramArrayOfbyte, int paramInt1, int paramInt2) throws IOException;
/*     */   
/*     */   public boolean eof() throws IOException {
/*     */     try {
/* 121 */       return (peek() < 0);
/* 122 */     } catch (EOFException e) {
/* 123 */       return true;
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public LuaValue get(LuaValue key) {
/* 130 */     return IoLib.this.filemethods.get(key);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public int type() {
/* 136 */     return 7;
/*     */   }
/*     */ 
/*     */   
/*     */   public String typename() {
/* 141 */     return "userdata";
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public String tojstring() {
/* 147 */     return "file: " + Integer.toHexString(hashCode());
/*     */   }
/*     */ 
/*     */   
/*     */   public void finalize() {
/* 152 */     if (!isclosed())
/*     */       try {
/* 154 */         close();
/* 155 */       } catch (IOException iOException) {} 
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\org\luaj\vm2\lib\IoLib$File.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */