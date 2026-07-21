/*     */ package org.apache.bcel.classfile;
/*     */ 
/*     */ import java.io.DataInput;
/*     */ import java.io.DataOutputStream;
/*     */ import java.io.IOException;
/*     */ import java.util.HashMap;
/*     */ import java.util.LinkedHashMap;
/*     */ import java.util.Map;
/*     */ import java.util.Objects;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public final class ConstantUtf8
/*     */   extends Constant
/*     */ {
/*     */   private static volatile int considered;
/*     */   private static volatile int created;
/*     */   private static volatile int hits;
/*     */   private static volatile int skipped;
/*     */   private static final String SYS_PROP_CACHE_MAX_ENTRIES = "bcel.maxcached";
/*     */   private static final String SYS_PROP_CACHE_MAX_ENTRY_SIZE = "bcel.maxcached.size";
/*     */   private static final String SYS_PROP_STATISTICS = "bcel.statistics";
/*     */   private final String value;
/*     */   
/*     */   private static class Cache
/*     */   {
/*  62 */     private static final boolean BCEL_STATISTICS = Boolean.getBoolean("bcel.statistics");
/*  63 */     private static final int MAX_ENTRIES = Integer.getInteger("bcel.maxcached", 0).intValue();
/*  64 */     private static final int INITIAL_CAPACITY = (int)(MAX_ENTRIES / 0.75D);
/*     */     
/*  66 */     private static final HashMap<String, ConstantUtf8> CACHE = new LinkedHashMap<String, ConstantUtf8>(INITIAL_CAPACITY, 0.75F, true)
/*     */       {
/*     */         private static final long serialVersionUID = -8506975356158971766L;
/*     */ 
/*     */         
/*     */         protected boolean removeEldestEntry(Map.Entry<String, ConstantUtf8> eldest) {
/*  72 */           return (size() > ConstantUtf8.Cache.MAX_ENTRIES);
/*     */         }
/*     */       };
/*     */ 
/*     */     
/*  77 */     private static final int MAX_ENTRY_SIZE = Integer.getInteger("bcel.maxcached.size", 200).intValue();
/*     */     
/*     */     static boolean isEnabled() {
/*  80 */       return (MAX_ENTRIES > 0 && MAX_ENTRY_SIZE > 0);
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   static {
/*  96 */     if (Cache.BCEL_STATISTICS) {
/*  97 */       Runtime.getRuntime().addShutdownHook(new Thread(ConstantUtf8::printStats));
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static synchronized void clearCache() {
/* 107 */     Cache.CACHE.clear();
/*     */   }
/*     */ 
/*     */   
/*     */   static synchronized void clearStats() {
/* 112 */     hits = considered = skipped = created = 0;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static ConstantUtf8 getCachedInstance(String value) {
/* 126 */     if (value.length() > Cache.MAX_ENTRY_SIZE) {
/* 127 */       skipped++;
/* 128 */       return new ConstantUtf8(value);
/*     */     } 
/* 130 */     considered++;
/* 131 */     synchronized (ConstantUtf8.class) {
/* 132 */       ConstantUtf8 result = (ConstantUtf8)Cache.CACHE.get(value);
/* 133 */       if (result != null) {
/* 134 */         hits++;
/* 135 */         return result;
/*     */       } 
/* 137 */       result = new ConstantUtf8(value);
/* 138 */       Cache.CACHE.put(value, result);
/* 139 */       return result;
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static ConstantUtf8 getInstance(DataInput dataInput) throws IOException {
/* 155 */     return getInstance(dataInput.readUTF());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static ConstantUtf8 getInstance(String value) {
/* 169 */     return Cache.isEnabled() ? getCachedInstance(value) : new ConstantUtf8(value);
/*     */   }
/*     */ 
/*     */   
/*     */   static void printStats() {
/* 174 */     String prefix = "[Apache Commons BCEL]";
/* 175 */     System.err.printf("%s Cache hit %,d/%,d, %d skipped.%n", new Object[] { "[Apache Commons BCEL]", Integer.valueOf(hits), Integer.valueOf(considered), Integer.valueOf(skipped) });
/* 176 */     System.err.printf("%s Total of %,d ConstantUtf8 objects created.%n", new Object[] { "[Apache Commons BCEL]", Integer.valueOf(created) });
/* 177 */     System.err.printf("%s Configuration: %s=%,d, %s=%,d.%n", new Object[] { "[Apache Commons BCEL]", "bcel.maxcached", Integer.valueOf(Cache.access$000()), "bcel.maxcached.size", 
/* 178 */           Integer.valueOf(Cache.access$300()) });
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public ConstantUtf8(ConstantUtf8 constantUtf8) {
/* 189 */     this(constantUtf8.getBytes());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   ConstantUtf8(DataInput dataInput) throws IOException {
/* 199 */     super((byte)1);
/* 200 */     this.value = dataInput.readUTF();
/* 201 */     created++;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public ConstantUtf8(String value) {
/* 208 */     super((byte)1);
/* 209 */     this.value = Objects.<String>requireNonNull(value, "value");
/* 210 */     created++;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void accept(Visitor v) {
/* 221 */     v.visitConstantUtf8(this);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void dump(DataOutputStream file) throws IOException {
/* 232 */     file.writeByte(getTag());
/* 233 */     file.writeUTF(this.value);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getBytes() {
/* 240 */     return this.value;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   @java.lang.Deprecated
/*     */   public void setBytes(String bytes) {
/* 249 */     throw new UnsupportedOperationException();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String toString() {
/* 257 */     return super.toString() + "(\"" + Utility.replace(this.value, "\n", "\\n") + "\")";
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\org\apache\bcel\classfile\ConstantUtf8.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */