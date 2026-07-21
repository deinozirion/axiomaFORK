/*     */ package com.moulberry.axiom.editor.clipboard_installation;
/*     */ import com.moulberry.axiom.utils.Authorization;
/*     */ import java.io.BufferedInputStream;
/*     */ import java.io.IOException;
/*     */ import java.net.HttpURLConnection;
/*     */ import java.net.URL;
/*     */ import java.util.Arrays;
/*     */ import java.util.List;
/*     */ import java.util.function.Consumer;
/*     */ 
/*     */ public interface ClipboardInstallationTask {
/*     */   void renderConfirmationPopup();
/*     */   
/*     */   void start();
/*     */   
/*     */   float progress();
/*     */   
/*     */   boolean isFinished();
/*     */   
/*     */   Exception getException();
/*     */   
/*     */   static int checkStatusCode(URL url) throws IOException {
/*  23 */     HttpURLConnection httpURLConnection = (HttpURLConnection)url.openConnection();
/*  24 */     httpURLConnection.setRequestProperty("User-Agent", Authorization.getUserAgent());
/*  25 */     httpURLConnection.setRequestMethod("GET");
/*  26 */     return httpURLConnection.getResponseCode();
/*     */   }
/*     */   
/*     */   static byte[] downloadWithProgress(URL url, Consumer<Float> progress) throws IOException {
/*  30 */     HttpURLConnection httpURLConnection = null;
/*     */     try {
/*  32 */       httpURLConnection = (HttpURLConnection)url.openConnection();
/*  33 */       httpURLConnection.setRequestProperty("User-Agent", Authorization.getUserAgent());
/*  34 */       httpURLConnection.setRequestMethod("GET");
/*  35 */       long completeFileSize = httpURLConnection.getContentLength();
/*     */       
/*  37 */       progress.accept(Float.valueOf(0.17F));
/*     */       
/*  39 */       BufferedInputStream in = new BufferedInputStream(httpURLConnection.getInputStream()); 
/*  40 */       try { int n; List<byte[]> bufs = null;
/*  41 */         byte[] result = null;
/*  42 */         int total = 0;
/*     */ 
/*     */         
/*     */         do {
/*  46 */           byte[] buf = new byte[16384];
/*     */           
/*  48 */           int nread = 0;
/*  49 */           while ((n = in.read(buf, nread, buf.length - nread)) > 0) {
/*  50 */             nread += n;
/*     */           }
/*     */           
/*  53 */           if (nread <= 0)
/*  54 */             continue;  if (2147483639 - total < nread) {
/*  55 */             throw new OutOfMemoryError("Required array size too large");
/*     */           }
/*     */           
/*  58 */           if (nread < buf.length) {
/*  59 */             buf = Arrays.copyOfRange(buf, 0, nread);
/*     */           }
/*     */           
/*  62 */           total += nread;
/*  63 */           if (completeFileSize > 0L) {
/*  64 */             progress.accept(Float.valueOf(0.3F + 0.7F * (float)(total / completeFileSize)));
/*     */           }
/*     */           
/*  67 */           if (result == null) {
/*  68 */             result = buf;
/*     */           } else {
/*  70 */             if (bufs == null) {
/*  71 */               bufs = (List)new ArrayList<>();
/*  72 */               bufs.add(result);
/*     */             } 
/*     */             
/*  75 */             bufs.add(buf);
/*     */           }
/*     */         
/*  78 */         } while (n >= 0);
/*     */         
/*  80 */         if (bufs == null)
/*  81 */         { if (result == null)
/*  82 */           { byte[] arrayOfByte2 = new byte[0];
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */             
/* 100 */             in.close(); return arrayOfByte2; }  byte[] arrayOfByte = (result.length == total) ? result : Arrays.copyOf(result, total); in.close(); return arrayOfByte; }  result = new byte[total]; int offset = 0; int remaining = total; for (byte[] b : bufs) { int count = Math.min(b.length, remaining); System.arraycopy(b, 0, result, offset, count); offset += count; remaining -= count; }  byte[] arrayOfByte1 = result; in.close(); return arrayOfByte1; } catch (Throwable throwable) { try { in.close(); } catch (Throwable throwable1) { throwable.addSuppressed(throwable1); }  throw throwable; } 
/* 101 */     } catch (Exception e) {
/* 102 */       if (httpURLConnection != null) {
/* 103 */         httpURLConnection.disconnect();
/*     */       }
/*     */       
/* 106 */       throw e;
/*     */     } 
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\editor\clipboard_installation\ClipboardInstallationTask.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */