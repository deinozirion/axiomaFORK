/*     */ package com.moulberry.axiom.world_modification;
/*     */ import com.github.luben.zstd.Zstd;
/*     */ import com.moulberry.axiom.Axiom;
/*     */ import com.moulberry.axiom.ClientEvents;
/*     */ import com.moulberry.axiom.exceptions.FaultyImplementationError;
/*     */ import io.netty.buffer.Unpooled;
/*     */ import it.unimi.dsi.fastutil.ints.Int2ObjectOpenHashMap;
/*     */ import it.unimi.dsi.fastutil.ints.IntArrayList;
/*     */ import java.io.DataOutputStream;
/*     */ import java.io.File;
/*     */ import java.io.IOException;
/*     */ import java.nio.ByteBuffer;
/*     */ import java.nio.channels.SeekableByteChannel;
/*     */ import java.nio.file.CopyOption;
/*     */ import java.nio.file.DirectoryStream;
/*     */ import java.nio.file.Files;
/*     */ import java.nio.file.OpenOption;
/*     */ import java.nio.file.Path;
/*     */ import java.nio.file.StandardCopyOption;
/*     */ import java.nio.file.StandardOpenOption;
/*     */ import java.nio.file.attribute.FileAttribute;
/*     */ import java.util.Arrays;
/*     */ import java.util.Iterator;
/*     */ import java.util.concurrent.locks.Lock;
/*     */ import java.util.concurrent.locks.ReentrantLock;
/*     */ import java.util.regex.Matcher;
/*     */ import java.util.regex.Pattern;
/*     */ import net.minecraft.class_2540;
/*     */ import net.minecraft.class_2561;
/*     */ import net.minecraft.class_3532;
/*     */ import net.minecraft.class_403;
/*     */ 
/*     */ public class HistoryIO {
/*  34 */   private static final Lock lock = new ReentrantLock();
/*  35 */   private static final class_2540 friendlyDirect = new class_2540(Unpooled.directBuffer());
/*     */   
/*     */   private static final String ENTRY_PREFIX = "entry";
/*     */   private static final String CHUNK_PREFIX = "chunk";
/*     */   
/*     */   public static HistoryBuffer<BlockOrBiomeBuffer> loadHistory(Path historyFolder) {
/*  41 */     lock.lock();
/*     */     try {
/*  43 */       if (!Files.exists(historyFolder, new java.nio.file.LinkOption[0])) {
/*  44 */         return new HistoryBuffer();
/*     */       }
/*     */       
/*  47 */       Files.createDirectories(historyFolder, (FileAttribute<?>[])new FileAttribute[0]);
/*  48 */       completePendingTransaction(historyFolder);
/*     */       
/*  50 */       boolean positionMissing = true;
/*  51 */       int position = -1;
/*  52 */       int size = 0;
/*     */       
/*  54 */       ByteBuffer readBuffer = ByteBuffer.allocateDirect(2048);
/*     */       
/*  56 */       Path positionPath = historyFolder.resolve("position");
/*  57 */       if (Files.exists(positionPath, new java.nio.file.LinkOption[0])) {
/*  58 */         try { SeekableByteChannel in = Files.newByteChannel(positionPath, new OpenOption[] { StandardOpenOption.READ }); 
/*  59 */           try { in.read(readBuffer);
/*  60 */             readBuffer.flip();
/*     */             
/*  62 */             class_2540 byteBuf = new class_2540(Unpooled.wrappedBuffer(readBuffer));
/*  63 */             position = byteBuf.readInt();
/*  64 */             size = byteBuf.readInt();
/*  65 */             positionMissing = false;
/*  66 */             if (in != null) in.close();  } catch (Throwable throwable) { if (in != null) try { in.close(); } catch (Throwable throwable1) { throwable.addSuppressed(throwable1); }   throw throwable; }  } catch (Exception exception) {}
/*     */       }
/*     */       
/*  69 */       Int2ObjectOpenHashMap int2ObjectOpenHashMap = new Int2ObjectOpenHashMap();
/*     */       
/*  71 */       Pattern pattern = Pattern.compile("(entry|chunk)(\\d+).hist");
/*     */       
/*  73 */       ByteBuffer decompressionBuffer = null;
/*     */       
/*  75 */       DirectoryStream<Path> ds = Files.newDirectoryStream(historyFolder); 
/*  76 */       try { Iterator<Path> iterator = ds.iterator();
/*  77 */         while (iterator.hasNext()) {
/*  78 */           Path subpath = iterator.next();
/*  79 */           String filename = subpath.getFileName().toString();
/*     */           
/*  81 */           Matcher matcher = pattern.matcher(filename);
/*  82 */           if (!matcher.matches())
/*     */             continue; 
/*  84 */           int fileIndex = Integer.parseInt(matcher.group(2));
/*  85 */           if (fileIndex < 0) throw new FaultyImplementationError();
/*     */           
/*  87 */           String type = matcher.group(1);
/*     */           
/*  89 */           if (type.equals("entry")) {
/*  90 */             if (fileIndex + 1 > size) size = fileIndex + 1; 
/*     */             
/*  92 */             try { SeekableByteChannel in = Files.newByteChannel(subpath, new OpenOption[] { StandardOpenOption.READ }); 
/*  93 */               try { int fileSize = (int)in.size();
/*  94 */                 if (readBuffer.capacity() < fileSize) {
/*  95 */                   readBuffer = ByteBuffer.allocateDirect(fileSize);
/*     */                 } else {
/*  97 */                   readBuffer.clear();
/*     */                 } 
/*     */                 
/* 100 */                 in.read(readBuffer);
/* 101 */                 readBuffer.flip();
/*     */                 
/* 103 */                 class_2540 byteBuf = new class_2540(Unpooled.wrappedBuffer(readBuffer));
/* 104 */                 int2ObjectOpenHashMap.put(fileIndex, HistoryEntry.load(byteBuf));
/* 105 */                 if (in != null) in.close();  } catch (Throwable throwable) { if (in != null) try { in.close(); } catch (Throwable throwable1) { throwable.addSuppressed(throwable1); }   throw throwable; }  } catch (Exception e)
/* 106 */             { e.printStackTrace(); }
/*     */              continue;
/* 108 */           }  if (type.equals("chunk")) {
/* 109 */             int maxPosition = fileIndex * 16 + 15;
/* 110 */             if (maxPosition + 1 > size) size = maxPosition + 1; 
/*     */             
/* 112 */             try { SeekableByteChannel in = Files.newByteChannel(subpath, new OpenOption[] { StandardOpenOption.READ }); 
/* 113 */               try { int fileSize = (int)in.size();
/* 114 */                 if (readBuffer.capacity() < fileSize) {
/* 115 */                   readBuffer = ByteBuffer.allocateDirect(fileSize);
/*     */                 } else {
/* 117 */                   readBuffer.clear();
/*     */                 } 
/*     */                 
/* 120 */                 in.read(readBuffer);
/* 121 */                 readBuffer.flip();
/*     */                 
/* 123 */                 int decompressedSize = (int)Zstd.decompressedSize(readBuffer);
/* 124 */                 if (decompressionBuffer == null || decompressionBuffer.capacity() < decompressedSize) {
/* 125 */                   decompressionBuffer = ByteBuffer.allocateDirect(decompressedSize);
/*     */                 } else {
/* 127 */                   decompressionBuffer.clear();
/*     */                 } 
/*     */                 
/* 130 */                 Zstd.decompress(decompressionBuffer, readBuffer);
/* 131 */                 decompressionBuffer.flip();
/*     */                 
/* 133 */                 class_2540 byteBuf = new class_2540(Unpooled.wrappedBuffer(decompressionBuffer));
/* 134 */                 for (int j = 0; j <= 15; j++) {
/* 135 */                   HistoryEntry<BlockOrBiomeBuffer> historyEntry = HistoryEntry.load(byteBuf);
/* 136 */                   int2ObjectOpenHashMap.put(fileIndex * 16 + j, historyEntry);
/*     */                 } 
/* 138 */                 if (in != null) in.close();  } catch (Throwable throwable) { if (in != null) try { in.close(); } catch (Throwable throwable1) { throwable.addSuppressed(throwable1); }   throw throwable; }  } catch (Exception e)
/* 139 */             { e.printStackTrace(); }
/*     */             
/*     */             continue;
/*     */           } 
/* 143 */           throw new FaultyImplementationError();
/*     */         } 
/*     */         
/* 146 */         if (ds != null) ds.close();  } catch (Throwable throwable) { if (ds != null)
/*     */           try { ds.close(); } catch (Throwable throwable1) { throwable.addSuppressed(throwable1); }   throw throwable; }
/* 148 */        if (int2ObjectOpenHashMap.isEmpty()) {
/* 149 */         return new HistoryBuffer();
/*     */       }
/*     */       
/* 152 */       IntArrayList intArrayList = new IntArrayList();
/*     */       
/* 154 */       DummyBuffer dummy = new DummyBuffer();
/*     */       
/* 156 */       HistoryBuffer<BlockOrBiomeBuffer> historyBuffer = new HistoryBuffer<>();
/* 157 */       for (int i = 0; i < size; i++) {
/* 158 */         HistoryEntry<BlockOrBiomeBuffer> entry = (HistoryEntry<BlockOrBiomeBuffer>)int2ObjectOpenHashMap.get(i);
/* 159 */         if (entry == null) {
/* 160 */           intArrayList.add(i);
/* 161 */           historyBuffer.push(new HistoryEntry<>(dummy, dummy, class_2338.field_10980, "~Corrupted~", 0));
/*     */         }
/*     */         else {
/*     */           
/* 165 */           historyBuffer.push(entry);
/*     */         } 
/*     */       } 
/*     */       
/* 169 */       if (positionMissing) {
/* 170 */         displayWarning(new String[] { "Axiom History", "Error: position file has been corrupted or deleted", "Axiom will try to recover, however some data may be lost" });
/*     */       
/*     */       }
/*     */       else {
/*     */ 
/*     */         
/* 176 */         historyBuffer.unsafeSetPosition(position);
/*     */       } 
/*     */       
/* 179 */       if (!intArrayList.isEmpty()) {
/* 180 */         displayWarning(new String[] { "Axiom History", "Error: " + intArrayList
/*     */               
/* 182 */               .size() + " history entry file(s) have been corrupted or deleted", "It is very likely data has been lost", "Missing history elements: " + 
/*     */               
/* 184 */               Arrays.toString(intArrayList.toIntArray()) });
/*     */       }
/*     */ 
/*     */       
/* 188 */       return historyBuffer;
/* 189 */     } catch (Exception e) {
/* 190 */       displayException(e);
/*     */     } finally {
/* 192 */       lock.unlock();
/*     */     } 
/*     */     
/* 195 */     return new HistoryBuffer<>();
/*     */   }
/*     */   
/*     */   private static void completePendingTransaction(Path historyFolder) throws IOException {
/* 199 */     Path path = historyFolder.resolve("transaction");
/* 200 */     if (Files.exists(path, new java.nio.file.LinkOption[0])) {
/* 201 */       byte[] bytes = Files.readAllBytes(path);
/* 202 */       class_2540 friendlyByteBuf = new class_2540(Unpooled.wrappedBuffer(bytes)); try {
/*     */         int position, oldSize, size;
/* 204 */         byte transactionType = friendlyByteBuf.readByte();
/* 205 */         switch (transactionType) {
/*     */           case 0:
/* 207 */             position = friendlyByteBuf.readInt();
/* 208 */             oldSize = friendlyByteBuf.readInt();
/* 209 */             doPushEntry(historyFolder, position, oldSize);
/*     */             break;
/*     */           case 1:
/* 212 */             position = friendlyByteBuf.readInt();
/* 213 */             size = friendlyByteBuf.readInt();
/* 214 */             doSetPosition(historyFolder, position, size); break;
/*     */           case 2:
/* 216 */             doClear(historyFolder);
/*     */             break;
/*     */         } 
/* 219 */       } catch (Exception exception) {}
/*     */       
/* 221 */       Files.delete(path);
/*     */     } 
/*     */     
/* 224 */     Files.deleteIfExists(historyFolder.resolve("buffer.hist"));
/*     */   }
/*     */   
/*     */   public static void pushEntry(Path historyFolder, HistoryEntry<?> historyEntry, int position, int oldSize) {
/* 228 */     lock.lock();
/*     */     try {
/* 230 */       if (!Files.isDirectory(historyFolder, new java.nio.file.LinkOption[0])) Files.deleteIfExists(historyFolder); 
/* 231 */       Files.createDirectories(historyFolder, (FileAttribute<?>[])new FileAttribute[0]);
/* 232 */       completePendingTransaction(historyFolder);
/*     */       
/* 234 */       friendlyDirect.method_52935();
/* 235 */       historyEntry.save(friendlyDirect);
/* 236 */       ByteBuffer buffer = friendlyDirect.nioBuffer();
/*     */       
/* 238 */       Path bufferPath = historyFolder.resolve("buffer.hist");
/* 239 */       SeekableByteChannel out = Files.newByteChannel(bufferPath, new OpenOption[] { StandardOpenOption.WRITE, StandardOpenOption.CREATE, StandardOpenOption.TRUNCATE_EXISTING, StandardOpenOption.SYNC });
/*     */       
/* 241 */       try { out.write(buffer);
/* 242 */         if (out != null) out.close();  } catch (Throwable throwable) { if (out != null)
/*     */           try { out.close(); } catch (Throwable throwable1) { throwable.addSuppressed(throwable1); }   throw throwable; }
/* 244 */        int transactionIndex = friendlyDirect.writerIndex();
/* 245 */       friendlyDirect.method_52997(0);
/* 246 */       friendlyDirect.method_53002(position);
/* 247 */       friendlyDirect.method_53002(oldSize);
/* 248 */       beginTransaction(historyFolder, friendlyDirect.nioBuffer(transactionIndex, friendlyDirect.writerIndex() - transactionIndex));
/*     */       
/* 250 */       doPushEntry(historyFolder, position, oldSize);
/*     */       
/* 252 */       endTransaction(historyFolder);
/* 253 */     } catch (IOException e) {
/* 254 */       displayException(e);
/*     */     } finally {
/* 256 */       lock.unlock();
/*     */     } 
/*     */   }
/*     */   
/*     */   private static void doPushEntry(Path historyFolder, int position, int oldSize) throws IOException {
/* 261 */     int chunk = position / 16;
/* 262 */     int minPosition = chunk * 16;
/* 263 */     int maxPosition = minPosition + 16;
/* 264 */     int positionWithinChunk = position - minPosition;
/*     */     
/* 266 */     ByteBuffer readBuffer = null;
/* 267 */     Path chunkFile = historyFolder.resolve("chunk" + chunk + ".hist");
/* 268 */     if (Files.exists(chunkFile, new java.nio.file.LinkOption[0])) {
/* 269 */       SeekableByteChannel in = Files.newByteChannel(chunkFile, new OpenOption[] { StandardOpenOption.READ }); 
/* 270 */       try { int fileSize = (int)in.size();
/* 271 */         readBuffer = ByteBuffer.allocateDirect(fileSize);
/*     */         
/* 273 */         in.read(readBuffer);
/* 274 */         readBuffer.flip();
/* 275 */         if (in != null) in.close();  } catch (Throwable throwable) { if (in != null)
/*     */           try { in.close(); } catch (Throwable throwable1) { throwable.addSuppressed(throwable1); }   throw throwable; }
/* 277 */        int decompressedSize = (int)Zstd.decompressedSize(readBuffer);
/* 278 */       ByteBuffer decompressionBuffer = ByteBuffer.allocateDirect(decompressedSize);
/*     */       
/* 280 */       Zstd.decompress(decompressionBuffer, readBuffer);
/* 281 */       decompressionBuffer.flip();
/*     */       
/* 283 */       class_2540 byteBuf = new class_2540(Unpooled.wrappedBuffer(decompressionBuffer));
/* 284 */       for (int i = 0; i <= positionWithinChunk; i++) {
/*     */         
/* 286 */         try { HistoryEntry<BlockOrBiomeBuffer> historyEntry = HistoryEntry.load(byteBuf);
/*     */           
/* 288 */           friendlyDirect.method_52935();
/* 289 */           historyEntry.save(friendlyDirect);
/* 290 */           ByteBuffer buffer = friendlyDirect.nioBuffer();
/*     */           
/* 292 */           Path path = historyFolder.resolve("entry" + minPosition + i + ".hist");
/* 293 */           SeekableByteChannel seekableByteChannel = Files.newByteChannel(path, new OpenOption[] { StandardOpenOption.WRITE, StandardOpenOption.CREATE, StandardOpenOption.TRUNCATE_EXISTING, StandardOpenOption.SYNC });
/*     */           
/* 295 */           try { seekableByteChannel.write(buffer);
/* 296 */             if (seekableByteChannel != null) seekableByteChannel.close();  } catch (Throwable throwable) { if (seekableByteChannel != null)
/* 297 */               try { seekableByteChannel.close(); } catch (Throwable throwable1) { throwable.addSuppressed(throwable1); }   throw throwable; }  } catch (Exception exception)
/* 298 */         { Axiom.LOGGER.error("Failed to load history", exception);
/*     */           
/*     */           break; }
/*     */       
/*     */       } 
/* 303 */       Files.deleteIfExists(chunkFile);
/*     */     } 
/*     */     
/* 306 */     Path bufferPath = historyFolder.resolve("buffer.hist");
/* 307 */     if (Files.exists(bufferPath, new java.nio.file.LinkOption[0])) {
/* 308 */       Path entryPath = historyFolder.resolve("entry" + position + ".hist");
/* 309 */       Files.move(bufferPath, entryPath, new CopyOption[] { StandardCopyOption.REPLACE_EXISTING });
/*     */     } 
/*     */     
/* 312 */     Path positionPath = historyFolder.resolve("position");
/* 313 */     DataOutputStream out = new DataOutputStream(Files.newOutputStream(positionPath, new OpenOption[] { StandardOpenOption.WRITE, StandardOpenOption.CREATE, StandardOpenOption.TRUNCATE_EXISTING, StandardOpenOption.SYNC }));
/*     */     
/* 315 */     try { out.writeInt(position);
/* 316 */       out.writeInt(position + 1);
/* 317 */       out.close(); } catch (Throwable throwable) { try { out.close(); } catch (Throwable throwable1) { throwable.addSuppressed(throwable1); }
/*     */        throw throwable; }
/* 319 */      for (int e = position + 1; e < oldSize; e++) {
/* 320 */       Files.deleteIfExists(historyFolder.resolve("entry" + e + ".hist"));
/*     */     }
/*     */ 
/*     */     
/* 324 */     for (int c = position / 16 + 1; c < (oldSize + 15) / 16; c++) {
/* 325 */       Files.deleteIfExists(historyFolder.resolve("chunk" + c + ".hist"));
/*     */     }
/*     */     
/* 328 */     if (positionWithinChunk == 15) {
/* 329 */       ByteBuffer writeBuffer = ByteBuffer.allocateDirect(2048);
/*     */       
/* 331 */       for (int i = minPosition; i < maxPosition; i++) {
/* 332 */         Path histEntry = historyFolder.resolve("entry" + i + ".hist");
/*     */         
/* 334 */         if (!Files.exists(histEntry, new java.nio.file.LinkOption[0])) {
/*     */           return;
/*     */         }
/*     */         
/* 338 */         try { SeekableByteChannel in = Files.newByteChannel(histEntry, new OpenOption[] { StandardOpenOption.READ }); 
/* 339 */           try { int fileSize = (int)in.size();
/* 340 */             if (readBuffer == null || readBuffer.capacity() < fileSize) {
/* 341 */               readBuffer = ByteBuffer.allocateDirect(fileSize);
/*     */             } else {
/* 343 */               readBuffer.clear();
/*     */             } 
/*     */             
/* 346 */             in.read(readBuffer);
/* 347 */             readBuffer.flip();
/*     */             
/* 349 */             class_2540 byteBuf = new class_2540(Unpooled.wrappedBuffer(readBuffer));
/* 350 */             HistoryEntry.load(byteBuf);
/*     */ 
/*     */             
/* 353 */             int need = writeBuffer.position() + readBuffer.limit();
/* 354 */             if (writeBuffer.capacity() <= need) {
/* 355 */               int newCapacity = Math.max(writeBuffer.capacity() * 2, class_3532.method_15339(need));
/* 356 */               ByteBuffer newWriteBuffer = ByteBuffer.allocateDirect(newCapacity);
/* 357 */               writeBuffer.flip();
/* 358 */               newWriteBuffer.put(writeBuffer);
/* 359 */               writeBuffer = newWriteBuffer;
/*     */             } 
/*     */ 
/*     */             
/* 363 */             writeBuffer.put(readBuffer);
/* 364 */             if (in != null) in.close();  } catch (Throwable throwable) { if (in != null) try { in.close(); } catch (Throwable throwable1) { throwable.addSuppressed(throwable1); }   throw throwable; }  } catch (Exception ex)
/* 365 */         { ex.printStackTrace();
/*     */           
/*     */           return; }
/*     */       
/*     */       } 
/* 370 */       writeBuffer.flip();
/*     */       
/* 372 */       ByteBuffer compressedBuffer = Zstd.compress(writeBuffer, Zstd.defaultCompressionLevel());
/* 373 */       SeekableByteChannel seekableByteChannel = Files.newByteChannel(chunkFile, new OpenOption[] { StandardOpenOption.WRITE, StandardOpenOption.CREATE, StandardOpenOption.TRUNCATE_EXISTING, StandardOpenOption.SYNC });
/*     */       
/* 375 */       try { seekableByteChannel.write(compressedBuffer);
/* 376 */         if (seekableByteChannel != null) seekableByteChannel.close();  } catch (Throwable throwable) { if (seekableByteChannel != null)
/*     */           try { seekableByteChannel.close(); } catch (Throwable throwable1) { throwable.addSuppressed(throwable1); }   throw throwable; }
/* 378 */        for (int j = minPosition; j < maxPosition; j++) {
/* 379 */         Files.deleteIfExists(historyFolder.resolve("entry" + j + ".hist"));
/*     */       }
/*     */     } 
/*     */   }
/*     */   
/*     */   public static void setPosition(Path historyFolder, int position, int size) {
/* 385 */     lock.lock();
/*     */     try {
/* 387 */       if (!Files.isDirectory(historyFolder, new java.nio.file.LinkOption[0])) Files.deleteIfExists(historyFolder); 
/* 388 */       Files.createDirectories(historyFolder, (FileAttribute<?>[])new FileAttribute[0]);
/* 389 */       completePendingTransaction(historyFolder);
/*     */       
/* 391 */       friendlyDirect.method_52935();
/* 392 */       friendlyDirect.method_52997(1);
/* 393 */       friendlyDirect.method_53002(position);
/* 394 */       friendlyDirect.method_53002(size);
/* 395 */       beginTransaction(historyFolder, friendlyDirect.nioBuffer());
/*     */       
/* 397 */       doSetPosition(historyFolder, position, size);
/*     */       
/* 399 */       endTransaction(historyFolder);
/* 400 */     } catch (IOException e) {
/* 401 */       displayException(e);
/*     */     } finally {
/* 403 */       lock.unlock();
/*     */     } 
/*     */   }
/*     */   
/*     */   private static void doSetPosition(Path historyFolder, int position, int size) throws IOException {
/* 408 */     Path positionPath = historyFolder.resolve("position");
/* 409 */     DataOutputStream out = new DataOutputStream(Files.newOutputStream(positionPath, new OpenOption[] { StandardOpenOption.WRITE, StandardOpenOption.CREATE, StandardOpenOption.TRUNCATE_EXISTING, StandardOpenOption.SYNC }));
/*     */     
/* 411 */     try { out.writeInt(position);
/* 412 */       out.writeInt(size);
/* 413 */       out.close(); }
/*     */     catch (Throwable throwable) { try { out.close(); }
/*     */       catch (Throwable throwable1) { throwable.addSuppressed(throwable1); }
/*     */        throw throwable; }
/* 417 */      } public static void clear(Path historyFolder) { lock.lock();
/*     */     try {
/* 419 */       if (!Files.exists(historyFolder, new java.nio.file.LinkOption[0])) {
/*     */         return;
/*     */       }
/* 422 */       if (!Files.isDirectory(historyFolder, new java.nio.file.LinkOption[0])) Files.deleteIfExists(historyFolder); 
/* 423 */       Files.createDirectories(historyFolder, (FileAttribute<?>[])new FileAttribute[0]);
/* 424 */       completePendingTransaction(historyFolder);
/*     */       
/* 426 */       friendlyDirect.method_52935();
/* 427 */       friendlyDirect.method_52997(2);
/* 428 */       beginTransaction(historyFolder, friendlyDirect.nioBuffer());
/*     */       
/* 430 */       doClear(historyFolder);
/*     */       
/* 432 */       endTransaction(historyFolder);
/* 433 */     } catch (IOException e) {
/* 434 */       displayException(e);
/*     */     } finally {
/* 436 */       lock.unlock();
/*     */     }  }
/*     */ 
/*     */   
/*     */   private static void doClear(Path historyFolder) throws IOException {
/* 441 */     for (File file : historyFolder.toFile().listFiles()) {
/* 442 */       if (!file.isDirectory() && !file.getName().contains("transaction")) {
/* 443 */         file.delete();
/*     */       }
/*     */     } 
/*     */   }
/*     */   
/*     */   private static void beginTransaction(Path historyFolder, ByteBuffer byteBuffer) throws IOException {
/* 449 */     Path path = historyFolder.resolve("transaction");
/* 450 */     SeekableByteChannel out = Files.newByteChannel(path, new OpenOption[] { StandardOpenOption.WRITE, StandardOpenOption.CREATE_NEW, StandardOpenOption.SYNC }); 
/* 451 */     try { out.write(byteBuffer);
/* 452 */       if (out != null) out.close();  } catch (Throwable throwable) { if (out != null)
/*     */         try { out.close(); }
/*     */         catch (Throwable throwable1) { throwable.addSuppressed(throwable1); }
/*     */           throw throwable; }
/* 456 */      } private static void endTransaction(Path historyFolder) throws IOException { Path path = historyFolder.resolve("transaction");
/* 457 */     Files.delete(path); }
/*     */ 
/*     */   
/*     */   private static void displayException(Exception e) {
/* 461 */     StringBuilder builder = new StringBuilder();
/* 462 */     builder.append("An error occured while updating history").append("\n\n");
/* 463 */     builder.append(e);
/* 464 */     for (StackTraceElement element : e.getStackTrace()) {
/* 465 */       builder.append("\n\tat ").append(element);
/*     */     }
/*     */     
/* 468 */     Axiom.LOGGER.error("HistoryIO Exception: " + String.valueOf(builder));
/*     */ 
/*     */ 
/*     */     
/* 472 */     ClientEvents.pendingAlertScreen = new class_403(() -> {  }(class_2561)class_2561.method_43470("Axiom"), (class_2561)class_2561.method_43470(builder.toString()));
/*     */   }
/*     */   
/*     */   private static void displayWarning(String... warning) {
/* 476 */     StringBuilder builder = new StringBuilder();
/* 477 */     for (String s : warning) {
/* 478 */       builder.append(s).append("\n");
/*     */     }
/*     */     
/* 481 */     Axiom.LOGGER.error("HistoryIO Warning: " + String.valueOf(builder));
/*     */ 
/*     */ 
/*     */     
/* 485 */     ClientEvents.pendingAlertScreen = new class_403(() -> {  }(class_2561)class_2561.method_43470("Axiom"), (class_2561)class_2561.method_43470(builder.toString()));
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\world_modification\HistoryIO.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */