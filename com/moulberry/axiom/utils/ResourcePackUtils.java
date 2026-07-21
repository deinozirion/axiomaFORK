/*    */ package com.moulberry.axiom.utils;
/*    */ 
/*    */ import java.util.List;
/*    */ import java.util.Optional;
/*    */ import net.minecraft.class_2561;
/*    */ import net.minecraft.class_3262;
/*    */ import net.minecraft.class_3281;
/*    */ import net.minecraft.class_3288;
/*    */ import net.minecraft.class_5352;
/*    */ import net.minecraft.class_7699;
/*    */ import net.minecraft.class_9224;
/*    */ import net.minecraft.class_9225;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class ResourcePackUtils
/*    */ {
/*    */   public static class_3288 createBuiltIn(String id, class_2561 title, final class_3262 resources) {
/* 22 */     class_9224 packLocationInfo = new class_9224(id, title, class_5352.field_25348, Optional.empty());
/* 23 */     class_3288.class_7679 metadata = new class_3288.class_7679(title, class_3281.field_14224, class_7699.method_45397(), List.of());
/* 24 */     class_9225 packSelectionConfig = new class_9225(true, class_3288.class_3289.field_14281, true);
/* 25 */     return new class_3288(packLocationInfo, new class_3288.class_7680()
/*    */         {
/*    */           public class_3262 method_52424(class_9224 packLocationInfo) {
/* 28 */             return resources;
/*    */           }
/*    */ 
/*    */           
/*    */           public class_3262 method_52425(class_9224 packLocationInfo, class_3288.class_7679 metadata) {
/* 33 */             return resources;
/*    */           }
/*    */         },  metadata, packSelectionConfig);
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axio\\utils\ResourcePackUtils.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */