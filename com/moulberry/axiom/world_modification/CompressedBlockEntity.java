/*    */ package com.moulberry.axiom.world_modification;
/*    */ 
/*    */ import java.io.IOException;
/*    */ import java.io.InputStream;
/*    */ import net.minecraft.class_2540;
/*    */ 
/*    */ public final class CompressedBlockEntity extends Record {
/*    */   private final int originalSize;
/*    */   private final byte compressionDict;
/*    */   private final byte[] compressed;
/*    */   private static final ZstdDictCompress zstdDictCompress;
/*    */   private static final ZstdDictDecompress zstdDictDecompress;
/*    */   
/* 14 */   public CompressedBlockEntity(int originalSize, byte compressionDict, byte[] compressed) { this.originalSize = originalSize; this.compressionDict = compressionDict; this.compressed = compressed; } public final String toString() { // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> toString : (Lcom/moulberry/axiom/world_modification/CompressedBlockEntity;)Ljava/lang/String;
/*    */     //   6: areturn
/*    */     // Line number table:
/*    */     //   Java source line number -> byte code offset
/*    */     //   #14	-> 0
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/* 14 */     //   0	7	0	this	Lcom/moulberry/axiom/world_modification/CompressedBlockEntity; } public int originalSize() { return this.originalSize; } public final int hashCode() { // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lcom/moulberry/axiom/world_modification/CompressedBlockEntity;)I
/*    */     //   6: ireturn
/*    */     // Line number table:
/*    */     //   Java source line number -> byte code offset
/*    */     //   #14	-> 0
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lcom/moulberry/axiom/world_modification/CompressedBlockEntity; } public final boolean equals(Object o) { // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lcom/moulberry/axiom/world_modification/CompressedBlockEntity;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Line number table:
/*    */     //   Java source line number -> byte code offset
/*    */     //   #14	-> 0
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lcom/moulberry/axiom/world_modification/CompressedBlockEntity;
/* 14 */     //   0	8	1	o	Ljava/lang/Object; } public byte compressionDict() { return this.compressionDict; } public byte[] compressed() { return this.compressed; }
/*    */ 
/*    */ 
/*    */   
/*    */   static {
/*    */     
/* 20 */     try { URL url = CompressedBlockEntity.class.getClassLoader().getResource("zstd_dictionaries/block_entities_v1.dict");
/*    */       
/* 22 */       URLConnection connection = url.openConnection();
/* 23 */       connection.setUseCaches(false);
/* 24 */       InputStream is = connection.getInputStream(); 
/* 25 */       try { byte[] bytes = is.readAllBytes();
/* 26 */         zstdDictCompress = new ZstdDictCompress(bytes, Zstd.defaultCompressionLevel());
/* 27 */         zstdDictDecompress = new ZstdDictDecompress(bytes);
/* 28 */         if (is != null) is.close();  } catch (Throwable throwable) { if (is != null)
/* 29 */           try { is.close(); } catch (Throwable throwable1) { throwable.addSuppressed(throwable1); }   throw throwable; }  } catch (Exception e)
/* 30 */     { throw new RuntimeException(e); }
/*    */   
/*    */   }
/*    */   
/*    */   public static CompressedBlockEntity compress(class_2487 tag, ByteArrayOutputStream baos) {
/*    */     try {
/* 36 */       baos.reset();
/* 37 */       DataOutputStream dos = new DataOutputStream(baos);
/* 38 */       class_2507.method_10628(tag, dos);
/* 39 */       byte[] uncompressed = baos.toByteArray();
/* 40 */       byte[] compressed = Zstd.compress(uncompressed, zstdDictCompress);
/* 41 */       return new CompressedBlockEntity(uncompressed.length, (byte)0, compressed);
/* 42 */     } catch (IOException e) {
/* 43 */       throw new RuntimeException(e);
/*    */     } 
/*    */   }
/*    */   
/*    */   public class_2487 decompress() {
/* 48 */     if (this.compressionDict != 0) throw new UnsupportedOperationException("Unknown compression dict: " + this.compressionDict);
/*    */     
/*    */     try {
/* 51 */       byte[] nbt = Zstd.decompress(this.compressed, zstdDictDecompress, this.originalSize);
/* 52 */       return class_2507.method_10627(new DataInputStream(new ByteArrayInputStream(nbt)));
/* 53 */     } catch (IOException e) {
/* 54 */       throw new RuntimeException(e);
/*    */     } 
/*    */   }
/*    */   
/*    */   public static CompressedBlockEntity read(class_2540 friendlyByteBuf) {
/* 59 */     int originalSize = friendlyByteBuf.method_10816();
/* 60 */     byte compressionDict = friendlyByteBuf.readByte();
/* 61 */     byte[] compressed = friendlyByteBuf.method_10795();
/* 62 */     return new CompressedBlockEntity(originalSize, compressionDict, compressed);
/*    */   }
/*    */   
/*    */   public void write(class_2540 friendlyByteBuf) {
/* 66 */     friendlyByteBuf.method_10804(this.originalSize);
/* 67 */     friendlyByteBuf.method_52997(this.compressionDict);
/* 68 */     friendlyByteBuf.method_10813(this.compressed);
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\world_modification\CompressedBlockEntity.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */