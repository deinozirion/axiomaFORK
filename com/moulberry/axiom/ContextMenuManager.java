/*    */ package com.moulberry.axiom;
/*    */ 
/*    */ import com.moulberry.axiom.screen.SwitchBuilderToolScreen;
/*    */ import com.moulberry.axiom.screen.SwitchHotbarScreen;
/*    */ import net.minecraft.class_310;
/*    */ import net.minecraft.class_332;
/*    */ import net.minecraft.class_437;
/*    */ 
/*    */ 
/*    */ public class ContextMenuManager
/*    */ {
/* 12 */   private static final ContextMenuManager INSTANCE = new ContextMenuManager();
/*    */   public static ContextMenuManager getInstance() {
/* 14 */     return INSTANCE;
/*    */   }
/*    */   private int lastScreenWidth;
/* 17 */   private int lastScreenHeight = 0;
/*    */   private class_437 activeScreen;
/*    */   
/*    */   public void open(class_437 screen) {
/* 21 */     if (this.activeScreen == null) {
/* 22 */       (class_310.method_1551()).field_1729.method_1610();
/*    */     }
/*    */     
/* 25 */     (class_310.method_1551()).field_1690.field_1904.method_23481(false);
/* 26 */     (class_310.method_1551()).field_1690.field_1886.method_23481(false);
/*    */     
/* 28 */     this.activeScreen = screen;
/* 29 */     this.activeScreen.method_25423(class_310.method_1551(), this.lastScreenWidth, this.lastScreenHeight);
/*    */   }
/*    */   
/*    */   public void close() {
/* 33 */     if (this.activeScreen != null) {
/* 34 */       this.activeScreen.method_25419();
/* 35 */       this.activeScreen = null;
/*    */       
/* 37 */       (class_310.method_1551()).field_1729.method_1612();
/*    */     } 
/*    */   }
/*    */   
/*    */   public boolean isActive() {
/* 42 */     return (this.activeScreen != null);
/*    */   }
/*    */   
/*    */   public class_437 getActiveScreen() {
/* 46 */     return this.activeScreen;
/*    */   }
/*    */   
/*    */   public void slotSelected(int index) {
/* 50 */     class_437 class_4371 = this.activeScreen; if (class_4371 instanceof SwitchHotbarScreen) { SwitchHotbarScreen switchHotbarScreen = (SwitchHotbarScreen)class_4371;
/* 51 */       switchHotbarScreen.slotSelected(index); }
/* 52 */      class_4371 = this.activeScreen; if (class_4371 instanceof SwitchBuilderToolScreen) { SwitchBuilderToolScreen switchBuilderToolScreen = (SwitchBuilderToolScreen)class_4371;
/* 53 */       switchBuilderToolScreen.slotSelected(index); }
/*    */   
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean mouseScrolled(double mouseX, double mouseY, double scrollX, double scrollY) {
/* 59 */     return this.activeScreen.method_25401(mouseX, mouseY, scrollX, scrollY);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void mouseClicked(double mx, double my, int button) {
/* 68 */     this.activeScreen.method_25402(mx, my, button);
/*    */   }
/*    */   
/*    */   public void mouseReleased(double mx, double my, int button) {
/* 72 */     this.activeScreen.method_25406(mx, my, button);
/*    */   }
/*    */   
/*    */   public void mouseMoved(double mx, double my) {
/* 76 */     this.activeScreen.method_16014(mx, my);
/*    */   }
/*    */   
/*    */   public void mouseDragged(double mx, double my, int button, double dx, double dy) {
/* 80 */     this.activeScreen.method_25403(mx, my, button, dx, dy);
/*    */   }
/*    */   
/*    */   public void render(class_332 guiGraphics, int screenWidth, int screenHeight, float partialTick) {
/* 84 */     if (this.activeScreen != null) {
/* 85 */       if (this.lastScreenWidth != screenWidth || this.lastScreenHeight != screenHeight) {
/* 86 */         this.activeScreen.method_25410(class_310.method_1551(), screenWidth, screenHeight);
/*    */       }
/*    */       
/* 89 */       class_310 client = class_310.method_1551();
/* 90 */       int mx = (int)(client.field_1729.method_1603() * client.method_22683().method_4486() / client.method_22683().method_4480());
/* 91 */       int my = (int)(client.field_1729.method_1604() * client.method_22683().method_4502() / client.method_22683().method_4507());
/* 92 */       this.activeScreen.method_25394(guiGraphics, mx, my, partialTick);
/*    */     } 
/*    */     
/* 95 */     this.lastScreenWidth = screenWidth;
/* 96 */     this.lastScreenHeight = screenHeight;
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\ContextMenuManager.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */