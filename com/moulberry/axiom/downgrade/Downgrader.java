/*     */ package com.moulberry.axiom.downgrade;
/*     */ 
/*     */ import com.google.gson.Gson;
/*     */ import com.google.gson.JsonElement;
/*     */ import com.google.gson.JsonObject;
/*     */ import com.google.gson.JsonPrimitive;
/*     */ import com.moulberry.axiom.exceptions.FaultyImplementationError;
/*     */ import com.moulberry.axiom.utils.DFUHelper;
/*     */ import java.io.InputStream;
/*     */ import java.net.URL;
/*     */ import java.net.URLConnection;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ import java.util.Map;
/*     */ 
/*     */ 
/*     */ 
/*     */ public class Downgrader
/*     */ {
/*  20 */   private final List<JsonObject> downgradeMaps = new ArrayList<>();
/*     */   
/*     */   public Downgrader(DowngradeVersion targetVersion) {
/*  23 */     int currentDataVersion = DFUHelper.DATA_VERSION;
/*     */     
/*  25 */     DowngradeVersion currentVersion = null;
/*  26 */     for (DowngradeVersion value : DowngradeVersion.values()) {
/*  27 */       if (value.getMinDataVersion() <= currentDataVersion && currentDataVersion <= value.getMaxDataVersion()) {
/*  28 */         currentVersion = value;
/*     */         
/*     */         break;
/*     */       } 
/*     */     } 
/*  33 */     if (currentVersion == null) {
/*  34 */       throw new FaultyImplementationError("Unable to find current version");
/*     */     }
/*     */     
/*  37 */     Gson gson = new Gson();
/*     */     
/*  39 */     while (currentVersion != targetVersion) {
/*  40 */       DowngradeVersion to = null;
/*  41 */       for (Map.Entry<DowngradeVersion, String> entry : currentVersion.getDowngradeMap().entrySet()) {
/*  42 */         if (((DowngradeVersion)entry.getKey()).getMaxDataVersion() >= targetVersion.getMaxDataVersion() && (
/*  43 */           to == null || to.getMaxDataVersion() > ((DowngradeVersion)entry.getKey()).getMaxDataVersion())) {
/*  44 */           to = entry.getKey();
/*     */         }
/*     */       } 
/*  47 */       if (to == null) {
/*  48 */         throw new FaultyImplementationError("Unable to downgrade " + currentVersion.getVersionString() + " to " + targetVersion
/*  49 */             .getVersionString());
/*     */       }
/*  51 */       String downgradeFile = currentVersion.getDowngradeMap().get(to);
/*     */ 
/*     */       
/*  54 */       try { URL url = Downgrader.class.getClassLoader().getResource("downgrade/" + downgradeFile + ".json");
/*     */         
/*  56 */         URLConnection connection = url.openConnection();
/*  57 */         connection.setUseCaches(false);
/*  58 */         InputStream is = connection.getInputStream(); 
/*  59 */         try { byte[] bytes = is.readAllBytes();
/*  60 */           this.downgradeMaps.add((JsonObject)gson.fromJson(new String(bytes), JsonObject.class));
/*  61 */           if (is != null) is.close();  } catch (Throwable throwable) { if (is != null)
/*  62 */             try { is.close(); } catch (Throwable throwable1) { throwable.addSuppressed(throwable1); }   throw throwable; }  } catch (Exception e)
/*  63 */       { throw new RuntimeException(e); }
/*     */ 
/*     */       
/*  66 */       currentVersion = to;
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public String downgrade(String state) {
/*  72 */     String block = state.split("\\[")[0];
/*     */     
/*  74 */     boolean bestEffort = false;
/*     */     
/*  76 */     for (JsonObject downgradeMap : this.downgradeMaps) {
/*  77 */       JsonElement downgradeOperation = downgradeMap.get(state);
/*     */       
/*  79 */       if (downgradeOperation == null && !state.equals(block)) {
/*  80 */         downgradeOperation = downgradeMap.get(block);
/*     */       }
/*     */       
/*  83 */       if (downgradeOperation == null)
/*  84 */         return ""; 
/*  85 */       if (downgradeOperation.isJsonPrimitive()) {
/*  86 */         JsonPrimitive primitive = downgradeOperation.getAsJsonPrimitive();
/*  87 */         if (primitive.isBoolean()) {
/*  88 */           if (primitive.getAsBoolean()) {
/*     */             continue;
/*     */           }
/*  91 */           return null;
/*     */         } 
/*  93 */         if (primitive.isString()) {
/*  94 */           state = primitive.getAsString();
/*  95 */           if (state.startsWith("?")) {
/*  96 */             bestEffort = true;
/*  97 */             state = state.substring(1);
/*     */           } 
/*  99 */           block = state.split("\\[")[0];
/*     */           
/*     */           continue;
/*     */         } 
/*     */       } 
/* 104 */       throw new RuntimeException();
/*     */     } 
/*     */     
/* 107 */     if (bestEffort) {
/* 108 */       return "?" + state;
/*     */     }
/* 110 */     return state;
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\downgrade\Downgrader.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */