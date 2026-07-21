/*     */ package com.moulberry.axiom.buildertools;
/*     */ 
/*     */ import com.moulberry.axiom.capabilities.BuildSymmetry;
/*     */ import com.moulberry.axiom.editor.keybinds.Keybinds;
/*     */ import com.moulberry.axiom.i18n.AxiomI18n;
/*     */ import com.moulberry.axiom.restrictions.AxiomPermission;
/*     */ import java.util.EnumSet;
/*     */ import java.util.Locale;
/*     */ import java.util.Objects;
/*     */ import net.minecraft.class_2338;
/*     */ import net.minecraft.class_2350;
/*     */ import net.minecraft.class_239;
/*     */ import net.minecraft.class_243;
/*     */ import net.minecraft.class_310;
/*     */ import net.minecraft.class_332;
/*     */ import net.minecraft.class_4184;
/*     */ import net.minecraft.class_4587;
/*     */ import org.joml.Matrix4f;
/*     */ import org.lwjgl.glfw.GLFW;
/*     */ 
/*     */ public class MirrorBuilderTool
/*     */   implements BuilderTool
/*     */ {
/*     */   public void renderScreen(class_332 guiGraphics, int screenWidth, int screenHeight, float partialTick) {
/*  25 */     if (!BuildSymmetry.isActive()) {
/*  26 */       BuilderTool.renderKeybindHelp(guiGraphics, screenWidth, screenHeight, 
/*  27 */           AxiomI18n.get("axiom.buildertool.setup_symmetry.place_symmetry"), (class_310.method_1551()).field_1690.field_1904, 0);
/*     */     } else {
/*  29 */       BuilderTool.renderKeybindHelp(guiGraphics, screenWidth, screenHeight, 
/*  30 */           AxiomI18n.get("axiom.buildertool.setup_symmetry.move_symmetry"), (class_310.method_1551()).field_1690.field_1904, 0);
/*     */       
/*  32 */       int leftKey = class_310.field_1703 ? 343 : 341;
/*  33 */       int rightKey = class_310.field_1703 ? 347 : 345;
/*     */       
/*  35 */       long window = class_310.method_1551().method_22683().method_4490();
/*  36 */       if (GLFW.glfwGetKey(window, leftKey) != 0 || GLFW.glfwGetKey(window, rightKey) != 0) {
/*  37 */         BuilderTool.renderKeybindHelp(guiGraphics, screenWidth, screenHeight, 
/*  38 */             AxiomI18n.get("axiom.buildertool.setup_symmetry.nudge_symmetry"), (class_310.method_1551()).field_1690.field_1871, 1);
/*  39 */       } else if (class_310.field_1703) {
/*  40 */         BuilderTool.renderKeybindHelp(guiGraphics, screenWidth, screenHeight, 
/*  41 */             AxiomI18n.get("axiom.buildertool.setup_symmetry.cmd_nudge_symmetry"), (class_310.method_1551()).field_1690.field_1871, 1);
/*     */       } else {
/*  43 */         BuilderTool.renderKeybindHelp(guiGraphics, screenWidth, screenHeight, 
/*  44 */             AxiomI18n.get("axiom.buildertool.setup_symmetry.ctrl_nudge_symmetry"), (class_310.method_1551()).field_1690.field_1871, 1);
/*     */       } 
/*     */       
/*  47 */       class_310 mc = class_310.method_1551();
/*  48 */       Objects.requireNonNull(mc.field_1772); int y = screenHeight / 2 + (9 + 4) * 3;
/*  49 */       String text = "[DEL] " + AxiomI18n.get("axiom.widget.clear");
/*  50 */       int width = mc.field_1772.method_1727(text);
/*  51 */       guiGraphics.method_25303(mc.field_1772, text, screenWidth / 2 - width / 2, y, -2130706433);
/*     */ 
/*     */       
/*  54 */       Objects.requireNonNull(mc.field_1772); y = screenHeight / 2 + (9 + 4) * 4;
/*     */       
/*  56 */       String flipAxis = getLookAxis().method_15434().toUpperCase(Locale.ROOT);
/*     */       
/*  58 */       text = "[" + Keybinds.FLIP_PLACEMENT.shortKeyIdentifier() + "] " + AxiomI18n.get("axiom.buildertool.setup_symmetry.flip", new Object[] { flipAxis });
/*  59 */       width = mc.field_1772.method_1727(text);
/*  60 */       guiGraphics.method_25303(mc.field_1772, text, screenWidth / 2 - width / 2, y, -2130706433);
/*     */ 
/*     */       
/*  63 */       Objects.requireNonNull(mc.field_1772); y = screenHeight / 2 + (9 + 4) * 5;
/*     */       
/*  65 */       text = "[" + Keybinds.ROTATE_PLACEMENT.shortKeyIdentifier() + "] " + AxiomI18n.get("axiom.buildertool.setup_symmetry.rotate", new Object[] { "Y" });
/*  66 */       width = mc.field_1772.method_1727(text);
/*  67 */       guiGraphics.method_25303(mc.field_1772, text, screenWidth / 2 - width / 2, y, -2130706433);
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public void renderWorld(class_4184 camera, long time, class_4587 matrices, Matrix4f projection) {}
/*     */ 
/*     */   
/*     */   private class_2350.class_2351 getLookAxis() {
/*  76 */     class_2350 direction = BuilderTool.calculateDirection();
/*  77 */     return direction.method_10166();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void handleInput(boolean nudgeForwards, boolean nudgeBackwards) {}
/*     */ 
/*     */   
/*     */   public void leftClick(class_239 hitResult) {
/*  86 */     rightClick(hitResult);
/*     */   }
/*     */ 
/*     */   
/*     */   public void rightClick(class_239 hitResult) {
/*  91 */     if (hitResult.method_17783() == class_239.class_240.field_1332) {
/*  92 */       BuildSymmetry.setSymmetryPoint(hitResult.method_17784());
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void middleClick(class_239 hitResult) {}
/*     */ 
/*     */   
/*     */   public boolean scroll(int scroll) {
/* 102 */     long window = class_310.method_1551().method_22683().method_4490();
/* 103 */     int leftKey = class_310.field_1703 ? 343 : 341;
/* 104 */     int rightKey = class_310.field_1703 ? 347 : 345;
/*     */     
/* 106 */     if (BuildSymmetry.isActive() && (GLFW.glfwGetKey(window, leftKey) != 0 || GLFW.glfwGetKey(window, rightKey) != 0)) {
/* 107 */       class_2350 direction = BuilderTool.calculateDirection();
/*     */       
/* 109 */       class_243 symmetry = BuildSymmetry.getSymmetryPoint();
/* 110 */       if (symmetry == null) return false;
/*     */       
/* 112 */       symmetry = symmetry.method_1031((direction
/* 113 */           .method_10148() * Math.signum(scroll) * 0.5F), (direction
/* 114 */           .method_10164() * Math.signum(scroll) * 0.5F), (direction
/* 115 */           .method_10165() * Math.signum(scroll) * 0.5F));
/*     */ 
/*     */       
/* 118 */       BuildSymmetry.setSymmetryPoint(symmetry);
/*     */       
/* 120 */       return true;
/*     */     } 
/* 122 */     return false;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean shouldRenderBlockOutline(class_2338 blockPos) {
/* 127 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   public String getName() {
/* 132 */     return AxiomI18n.get("axiom.buildertool.setup_symmetry");
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void reset(boolean apply) {}
/*     */ 
/*     */   
/*     */   public EnumSet<AxiomPermission> requiredPermissions() {
/* 141 */     return EnumSet.of(AxiomPermission.BUILDERTOOL_SETUPSYMMETRY, AxiomPermission.BUILD_PLACE);
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\buildertools\MirrorBuilderTool.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */