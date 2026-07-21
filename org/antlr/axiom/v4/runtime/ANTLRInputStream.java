/*     */ package org.antlr.axiom.v4.runtime;
/*     */ 
/*     */ import java.io.IOException;
/*     */ import java.io.InputStream;
/*     */ import java.io.InputStreamReader;
/*     */ import java.io.Reader;
/*     */ import java.util.Arrays;
/*     */ import org.antlr.axiom.v4.runtime.misc.Interval;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class ANTLRInputStream
/*     */   implements CharStream
/*     */ {
/*     */   public static final int READ_BUFFER_SIZE = 1024;
/*     */   public static final int INITIAL_BUFFER_SIZE = 1024;
/*     */   protected char[] data;
/*     */   protected int n;
/*  36 */   protected int p = 0;
/*     */   
/*     */   public String name;
/*     */ 
/*     */   
/*     */   public ANTLRInputStream() {}
/*     */ 
/*     */   
/*     */   public ANTLRInputStream(String input) {
/*  45 */     this.data = input.toCharArray();
/*  46 */     this.n = input.length();
/*     */   }
/*     */ 
/*     */   
/*     */   public ANTLRInputStream(char[] data, int numberOfActualCharsInArray) {
/*  51 */     this.data = data;
/*  52 */     this.n = numberOfActualCharsInArray;
/*     */   }
/*     */   
/*     */   public ANTLRInputStream(Reader r) throws IOException {
/*  56 */     this(r, 1024, 1024);
/*     */   }
/*     */   
/*     */   public ANTLRInputStream(Reader r, int initialSize) throws IOException {
/*  60 */     this(r, initialSize, 1024);
/*     */   }
/*     */   
/*     */   public ANTLRInputStream(Reader r, int initialSize, int readChunkSize) throws IOException {
/*  64 */     load(r, initialSize, readChunkSize);
/*     */   }
/*     */   
/*     */   public ANTLRInputStream(InputStream input) throws IOException {
/*  68 */     this(new InputStreamReader(input), 1024);
/*     */   }
/*     */   
/*     */   public ANTLRInputStream(InputStream input, int initialSize) throws IOException {
/*  72 */     this(new InputStreamReader(input), initialSize);
/*     */   }
/*     */   
/*     */   public ANTLRInputStream(InputStream input, int initialSize, int readChunkSize) throws IOException {
/*  76 */     this(new InputStreamReader(input), initialSize, readChunkSize);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void load(Reader r, int size, int readChunkSize) throws IOException {
/*  82 */     if (r == null) {
/*     */       return;
/*     */     }
/*  85 */     if (size <= 0) {
/*  86 */       size = 1024;
/*     */     }
/*  88 */     if (readChunkSize <= 0) {
/*  89 */       readChunkSize = 1024;
/*     */     }
/*     */ 
/*     */     
/*     */     try {
/*  94 */       this.data = new char[size];
/*     */       
/*  96 */       int numRead = 0;
/*  97 */       int p = 0;
/*     */       do {
/*  99 */         if (p + readChunkSize > this.data.length)
/*     */         {
/* 101 */           this.data = Arrays.copyOf(this.data, this.data.length * 2);
/*     */         }
/* 103 */         numRead = r.read(this.data, p, readChunkSize);
/*     */         
/* 105 */         p += numRead;
/* 106 */       } while (numRead != -1);
/*     */ 
/*     */       
/* 109 */       this.n = p + 1;
/*     */     }
/*     */     finally {
/*     */       
/* 113 */       r.close();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void reset() {
/* 122 */     this.p = 0;
/*     */   }
/*     */ 
/*     */   
/*     */   public void consume() {
/* 127 */     if (this.p >= this.n) {
/* 128 */       assert LA(1) == -1;
/* 129 */       throw new IllegalStateException("cannot consume EOF");
/*     */     } 
/*     */ 
/*     */     
/* 133 */     if (this.p < this.n) {
/* 134 */       this.p++;
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public int LA(int i) {
/* 141 */     if (i == 0) {
/* 142 */       return 0;
/*     */     }
/* 144 */     if (i < 0) {
/* 145 */       i++;
/* 146 */       if (this.p + i - 1 < 0) {
/* 147 */         return -1;
/*     */       }
/*     */     } 
/*     */     
/* 151 */     if (this.p + i - 1 >= this.n)
/*     */     {
/* 153 */       return -1;
/*     */     }
/*     */ 
/*     */     
/* 157 */     return this.data[this.p + i - 1];
/*     */   }
/*     */   
/*     */   public int LT(int i) {
/* 161 */     return LA(i);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int index() {
/* 170 */     return this.p;
/*     */   }
/*     */ 
/*     */   
/*     */   public int size() {
/* 175 */     return this.n;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public int mark() {
/* 181 */     return -1;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void release(int marker) {}
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void seek(int index) {
/* 193 */     if (index <= this.p) {
/* 194 */       this.p = index;
/*     */       
/*     */       return;
/*     */     } 
/* 198 */     index = Math.min(index, this.n);
/* 199 */     while (this.p < index) {
/* 200 */       consume();
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   public String getText(Interval interval) {
/* 206 */     int start = interval.a;
/* 207 */     int stop = interval.b;
/* 208 */     if (stop >= this.n) stop = this.n - 1; 
/* 209 */     int count = stop - start + 1;
/* 210 */     if (start >= this.n) return "";
/*     */ 
/*     */ 
/*     */     
/* 214 */     return new String(this.data, start, count);
/*     */   }
/*     */ 
/*     */   
/*     */   public String getSourceName() {
/* 219 */     if (this.name == null || this.name.isEmpty()) {
/* 220 */       return "<unknown>";
/*     */     }
/*     */     
/* 223 */     return this.name;
/*     */   }
/*     */   
/*     */   public String toString() {
/* 227 */     return new String(this.data);
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\org\antlr\axiom\v4\runtime\ANTLRInputStream.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */