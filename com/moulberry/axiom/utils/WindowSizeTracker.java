/*    */ package com.moulberry.axiom.utils;
/*    */ 
/*    */ import net.minecraft.class_1041;
/*    */ import org.lwjgl.glfw.GLFW;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class WindowSizeTracker
/*    */ {
/*    */   private static int lastFramebufferWidth;
/*    */   private static int lastFramebufferHeight;
/*    */   private static int realFramebufferWidth;
/*    */   private static int realFramebufferHeight;
/*    */   
/*    */   public static int getWidth(class_1041 window) {
/* 20 */     if (lastFramebufferWidth != window.field_5181) {
/* 21 */       recalculate(window);
/*    */     }
/*    */     
/* 24 */     return realFramebufferWidth;
/*    */   }
/*    */ 
/*    */   
/*    */   public static int getHeight(class_1041 window) {
/* 29 */     if (lastFramebufferHeight != window.field_5196) {
/* 30 */       recalculate(window);
/*    */     }
/*    */     
/* 33 */     return realFramebufferHeight;
/*    */   }
/*    */   
/*    */   public static void dirty() {
/* 37 */     lastFramebufferWidth = 0;
/* 38 */     lastFramebufferHeight = 0;
/*    */   }
/*    */ 
/*    */   
/*    */   private static void recalculate(class_1041 window) {
/* 43 */     int[] width = new int[1];
/* 44 */     int[] height = new int[1];
/* 45 */     GLFW.glfwGetFramebufferSize(window.method_4490(), width, height);
/* 46 */     realFramebufferWidth = (width[0] > 0) ? width[0] : 1;
/* 47 */     realFramebufferHeight = (height[0] > 0) ? height[0] : 1;
/*    */ 
/*    */     
/* 50 */     lastFramebufferWidth = window.field_5181;
/* 51 */     lastFramebufferHeight = window.field_5196;
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axio\\utils\WindowSizeTracker.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */