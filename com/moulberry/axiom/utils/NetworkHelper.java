/*    */ package com.moulberry.axiom.utils;
/*    */ 
/*    */ import java.util.Objects;
/*    */ import net.minecraft.class_1792;
/*    */ import net.minecraft.class_1799;
/*    */ import net.minecraft.class_2248;
/*    */ import net.minecraft.class_2540;
/*    */ import net.minecraft.class_2680;
/*    */ import net.minecraft.class_7923;
/*    */ 
/*    */ 
/*    */ public class NetworkHelper
/*    */ {
/*    */   public static class_1799 readItemStack(class_2540 friendlyByteBuf) {
/* 15 */     return (class_1799)class_1799.field_49268.decode(friendlyByteBuf);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public static void writeItemStack(class_2540 friendlyByteBuf, class_1799 itemStack) {
/* 23 */     class_1799.field_49268.encode(friendlyByteBuf, itemStack);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public static class_2680 readBlockStateByIdOrString(class_2540 friendlyByteBuf) {
/* 30 */     int id = friendlyByteBuf.method_10816();
/* 31 */     if (id != -1) {
/* 32 */       return class_2248.method_9531(id);
/*    */     }
/*    */     
/* 35 */     String asString = friendlyByteBuf.method_19772();
/* 36 */     return BlockHelper.readVanillaStateByString(asString);
/*    */   }
/*    */ 
/*    */   
/*    */   public static class_2680 readBlockState(class_2540 friendlyByteBuf) {
/* 41 */     Objects.requireNonNull(class_2248.field_10651); return (class_2680)friendlyByteBuf.method_52962(class_2248.field_10651::method_10200);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public static void writeBlockState(class_2540 friendlyByteBuf, class_2680 blockState) {
/* 49 */     Objects.requireNonNull(class_2248.field_10651); friendlyByteBuf.method_52963(class_2248.field_10651::method_56158, blockState);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public static class_2248 readBlock(class_2540 friendlyByteBuf) {
/* 57 */     Objects.requireNonNull(class_7923.field_41175); return (class_2248)friendlyByteBuf.method_52962(class_7923.field_41175::method_10200);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public static void writeBlock(class_2540 friendlyByteBuf, class_2248 block) {
/* 65 */     Objects.requireNonNull(class_7923.field_41175); friendlyByteBuf.method_52963(class_7923.field_41175::method_56158, block);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public static class_1792 readItem(class_2540 friendlyByteBuf) {
/* 73 */     Objects.requireNonNull(class_7923.field_41178); return (class_1792)friendlyByteBuf.method_52962(class_7923.field_41178::method_10200);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public static void writeItem(class_2540 friendlyByteBuf, class_1792 item) {
/* 81 */     Objects.requireNonNull(class_7923.field_41178); friendlyByteBuf.method_52963(class_7923.field_41178::method_56158, item);
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axio\\utils\NetworkHelper.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */