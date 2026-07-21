/*    */ package com.moulberry.axiom.i18n;
/*    */ 
/*    */ import java.io.ByteArrayInputStream;
/*    */ import java.io.IOException;
/*    */ import java.io.InputStream;
/*    */ import java.util.Map;
/*    */ import java.util.Optional;
/*    */ import java.util.Set;
/*    */ import net.minecraft.class_2561;
/*    */ import net.minecraft.class_2960;
/*    */ import net.minecraft.class_3262;
/*    */ import net.minecraft.class_3264;
/*    */ import net.minecraft.class_5352;
/*    */ import net.minecraft.class_7367;
/*    */ import net.minecraft.class_7677;
/*    */ import net.minecraft.class_9224;
/*    */ import org.jetbrains.annotations.Nullable;
/*    */ 
/*    */ public class LoadedPackResources
/*    */   implements class_3262 {
/*    */   private final String id;
/*    */   private final class_2561 title;
/*    */   private final Map<String, byte[]> data;
/*    */   
/*    */   public LoadedPackResources(String id, class_2561 title, Map<String, byte[]> data) {
/* 26 */     this.id = id;
/* 27 */     this.title = title;
/* 28 */     this.data = data;
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public class_9224 method_56926() {
/* 34 */     return new class_9224(this.id, this.title, class_5352.field_25348, Optional.empty());
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   @Nullable
/*    */   public class_7367<InputStream> method_14410(String... strings) {
/* 41 */     return null;
/*    */   }
/*    */ 
/*    */   
/*    */   @Nullable
/*    */   public class_7367<InputStream> method_14405(class_3264 packType, class_2960 resourceLocation) {
/* 47 */     if (!resourceLocation.method_12836().equals("axiom")) return null;
/*    */     
/* 49 */     byte[] bytes = this.data.get(resourceLocation.method_12832());
/* 50 */     if (bytes != null) {
/* 51 */       return () -> new ByteArrayInputStream(bytes);
/*    */     }
/*    */     
/* 54 */     return null;
/*    */   }
/*    */ 
/*    */   
/*    */   public void method_14408(class_3264 packType, String namespace, String path, class_3262.class_7664 resourceOutput) {
/* 59 */     if (!namespace.equals("axiom"))
/*    */       return; 
/* 61 */     for (Map.Entry<String, byte[]> entry : this.data.entrySet()) {
/* 62 */       if (((String)entry.getKey()).startsWith(path)) {
/* 63 */         resourceOutput.accept(class_2960.method_60655("axiom", entry.getKey()), () -> new ByteArrayInputStream((byte[])entry.getValue()));
/*    */       }
/*    */     } 
/*    */   }
/*    */ 
/*    */   
/*    */   public Set<String> method_14406(class_3264 packType) {
/* 70 */     return Set.of("axiom");
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   @Nullable
/*    */   public <T> T method_14407(class_7677<T> metadataSectionType) throws IOException {
/* 77 */     return null;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public String method_14409() {
/* 89 */     return this.id;
/*    */   }
/*    */   
/*    */   public void close() {}
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\i18n\LoadedPackResources.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */