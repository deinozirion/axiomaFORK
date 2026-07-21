/*    */ package com.moulberry.axiom.utils;
/*    */ 
/*    */ import com.google.gson.Gson;
/*    */ import net.minecraft.class_2487;
/*    */ import net.minecraft.class_2561;
/*    */ import net.minecraft.class_2586;
/*    */ import net.minecraft.class_5455;
/*    */ import net.minecraft.class_7225;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class SerializationUtils
/*    */ {
/* 20 */   private static final Gson GSON = new Gson();
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public static String componentToJson(class_2561 component, class_5455 registryAccess) {
/* 29 */     return class_2561.class_2562.method_10867(component, (class_7225.class_7874)registryAccess);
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
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public static class_2561 jsonToComponent(String json, class_5455 registryAccess) {
/* 50 */     return (class_2561)class_2561.class_2562.method_10877(json, (class_7225.class_7874)registryAccess);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public static void loadBlockEntity(class_2586 blockEntity, class_2487 compoundTag, class_5455 registryAccess) {
/* 61 */     blockEntity.method_58690(compoundTag, (class_7225.class_7874)registryAccess);
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axio\\utils\SerializationUtils.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */