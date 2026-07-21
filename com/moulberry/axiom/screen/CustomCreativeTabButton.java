/*    */ package com.moulberry.axiom.screen;
/*    */ 
/*    */ import com.moulberry.axiom.Dummy;
/*    */ import com.moulberry.axiom.VersionUtilsClient;
/*    */ import net.minecraft.class_1799;
/*    */ import net.minecraft.class_2561;
/*    */ import net.minecraft.class_2960;
/*    */ import net.minecraft.class_310;
/*    */ import net.minecraft.class_332;
/*    */ import net.minecraft.class_4264;
/*    */ import net.minecraft.class_6382;
/*    */ 
/*    */ 
/*    */ public class CustomCreativeTabButton
/*    */   extends class_4264
/*    */ {
/* 17 */   private static final class_2960 ACTIVE = class_2960.method_60654("axiom:custom_tab_active");
/* 18 */   private static final class_2960 INACTIVE = class_2960.method_60654("axiom:custom_tab_inactive");
/*    */   
/*    */   private final Runnable onPress;
/*    */   private final class_1799 displayItemStack;
/*    */   
/*    */   public CustomCreativeTabButton(int x, int y, int w, int h, class_2561 component, class_1799 displayItemStack, Runnable onPress) {
/* 24 */     super(x, y, w, h, component);
/* 25 */     this.displayItemStack = displayItemStack;
/* 26 */     this.onPress = onPress;
/*    */   }
/*    */ 
/*    */   
/*    */   protected void method_47399(class_6382 narrationElementOutput) {}
/*    */ 
/*    */   
/*    */   public void method_25306() {
/* 34 */     this.onPress.run();
/*    */   }
/*    */ 
/*    */   
/*    */   protected void method_48579(class_332 guiGraphics, int mouseX, int mouseY, float partialTick) {
/* 39 */     class_2960 location = this.field_22763 ? INACTIVE : ACTIVE;
/*    */     
/* 41 */     VersionUtilsClient.genericBlitSprite(guiGraphics, Dummy.GUI_TEXTURED, location, method_46426(), method_46427(), method_25368(), method_25364());
/*    */     
/* 43 */     guiGraphics.method_51445(this.displayItemStack, method_46426() + method_25368() / 2 - 8, method_46427() + method_25364() / 2 - 8);
/*    */     
/* 45 */     if (method_49606())
/* 46 */       guiGraphics.method_51438((class_310.method_1551()).field_1772, method_25369(), mouseX, mouseY); 
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\screen\CustomCreativeTabButton.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */