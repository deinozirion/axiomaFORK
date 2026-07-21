/*     */ package org.luaj.vm2.lib.jse;
/*     */ 
/*     */ import java.io.BufferedInputStream;
/*     */ import java.io.IOException;
/*     */ import java.io.InputStream;
/*     */ import java.io.OutputStream;
/*     */ import java.io.RandomAccessFile;
/*     */ import org.luaj.vm2.LuaString;
/*     */ import org.luaj.vm2.lib.IoLib;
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
/*     */ final class FileImpl
/*     */   extends IoLib.File
/*     */ {
/*     */   private final RandomAccessFile file;
/*     */   private final InputStream is;
/*     */   private final OutputStream os;
/*     */   private boolean closed = false;
/*     */   private boolean nobuffer = false;
/*     */   
/*     */   private FileImpl(RandomAccessFile file, InputStream is, OutputStream os) {
/* 139 */     super(paramJseIoLib);
/* 140 */     this.file = file;
/* 141 */     this.is = (is != null) ? (is.markSupported() ? is : new BufferedInputStream(is)) : null;
/* 142 */     this.os = os;
/*     */   }
/*     */   
/*     */   private FileImpl(RandomAccessFile f) {
/* 146 */     this(f, null, null);
/*     */   }
/*     */   
/*     */   private FileImpl(InputStream i) {
/* 150 */     this(null, i, null);
/*     */   }
/*     */   
/*     */   private FileImpl(OutputStream o) {
/* 154 */     this(null, null, o);
/*     */   }
/*     */ 
/*     */   
/*     */   public String tojstring() {
/* 159 */     return "file (" + (this.closed ? "closed" : String.valueOf(hashCode())) + ")";
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean isstdfile() {
/* 164 */     return (this.file == null);
/*     */   }
/*     */ 
/*     */   
/*     */   public void close() throws IOException {
/* 169 */     this.closed = true;
/* 170 */     if (this.file != null) {
/* 171 */       this.file.close();
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   public void flush() throws IOException {
/* 177 */     if (this.os != null) {
/* 178 */       this.os.flush();
/*     */     }
/*     */   }
/*     */   
/*     */   public void write(LuaString s) throws IOException {
/* 183 */     if (this.os != null) {
/* 184 */       this.os.write(s.m_bytes, s.m_offset, s.m_length);
/* 185 */     } else if (this.file != null) {
/* 186 */       this.file.write(s.m_bytes, s.m_offset, s.m_length);
/*     */     } else {
/* 188 */       JseIoLib.notimplemented();
/* 189 */     }  if (this.nobuffer) {
/* 190 */       flush();
/*     */     }
/*     */   }
/*     */   
/*     */   public boolean isclosed() {
/* 195 */     return this.closed;
/*     */   }
/*     */ 
/*     */   
/*     */   public int seek(String option, int pos) throws IOException {
/* 200 */     if (this.file != null) {
/* 201 */       if ("set".equals(option)) {
/* 202 */         this.file.seek(pos);
/* 203 */       } else if ("end".equals(option)) {
/* 204 */         this.file.seek(this.file.length() + pos);
/*     */       } else {
/* 206 */         this.file.seek(this.file.getFilePointer() + pos);
/*     */       } 
/* 208 */       return (int)this.file.getFilePointer();
/*     */     } 
/* 210 */     JseIoLib.notimplemented();
/* 211 */     return 0;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setvbuf(String mode, int size) {
/* 216 */     this.nobuffer = "no".equals(mode);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public int remaining() throws IOException {
/* 222 */     return (this.file != null) ? (int)(this.file.length() - this.file.getFilePointer()) : -1;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public int peek() throws IOException {
/* 228 */     if (this.is != null) {
/* 229 */       this.is.mark(1);
/* 230 */       int c = this.is.read();
/* 231 */       this.is.reset();
/* 232 */       return c;
/* 233 */     }  if (this.file != null) {
/* 234 */       long fp = this.file.getFilePointer();
/* 235 */       int c = this.file.read();
/* 236 */       this.file.seek(fp);
/* 237 */       return c;
/*     */     } 
/* 239 */     JseIoLib.notimplemented();
/* 240 */     return 0;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public int read() throws IOException {
/* 246 */     if (this.is != null)
/* 247 */       return this.is.read(); 
/* 248 */     if (this.file != null) {
/* 249 */       return this.file.read();
/*     */     }
/* 251 */     JseIoLib.notimplemented();
/* 252 */     return 0;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public int read(byte[] bytes, int offset, int length) throws IOException {
/* 258 */     if (this.file != null)
/* 259 */       return this.file.read(bytes, offset, length); 
/* 260 */     if (this.is != null) {
/* 261 */       return this.is.read(bytes, offset, length);
/*     */     }
/* 263 */     JseIoLib.notimplemented();
/*     */     
/* 265 */     return length;
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\org\luaj\vm2\lib\jse\JseIoLib$FileImpl.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */