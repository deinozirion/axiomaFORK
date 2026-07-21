/*    */ package com.moulberry.axiom.utils;
/*    */ 
/*    */ import com.moulberry.axiom.VersionUtilsNbt;
/*    */ import java.util.UUID;
/*    */ import net.minecraft.class_2487;
/*    */ import net.minecraft.class_2499;
/*    */ import net.minecraft.class_4844;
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
/*    */ public class NbtHelper
/*    */ {
/*    */   public static class_2499 getList(class_2487 tag, String key, int type) {
/* 24 */     return tag.method_10554(key, type);
/*    */   }
/*    */ 
/*    */   
/*    */   public static void putUUID(class_2487 tag, String key, UUID uuid) {
/* 29 */     tag.method_10539(key, class_4844.method_26275(uuid));
/*    */   }
/*    */   
/*    */   public static UUID getUUID(class_2487 tag, String key) {
/* 33 */     return class_4844.method_26276(VersionUtilsNbt.helperCompoundTagGetIntArray(tag, key).orElse(new int[] { 0, 0, 0, 0 }));
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axio\\utils\NbtHelper.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */