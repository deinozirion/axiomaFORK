/*     */ package com.moulberry.axiom.buildertools;
/*     */ 
/*     */ import com.moulberry.axiom.collections.PositionSet;
/*     */ import com.moulberry.axiom.editor.keybinds.Keybinds;
/*     */ import com.moulberry.axiom.i18n.AxiomI18n;
/*     */ import com.moulberry.axiom.render.EffectRenderer;
/*     */ import com.moulberry.axiom.restrictions.AxiomPermission;
/*     */ import com.moulberry.axiom.tools.magic_select.MagicSelectionPreciseTask;
/*     */ import com.moulberry.axiom.utils.Box;
/*     */ import com.moulberry.axiom.utils.RegionHelper;
/*     */ import com.moulberry.axiom.world_modification.HistoryEntry;
/*     */ import java.text.NumberFormat;
/*     */ import java.util.EnumSet;
/*     */ import java.util.Locale;
/*     */ import java.util.Objects;
/*     */ import net.minecraft.class_1937;
/*     */ import net.minecraft.class_2246;
/*     */ import net.minecraft.class_2338;
/*     */ import net.minecraft.class_239;
/*     */ import net.minecraft.class_243;
/*     */ import net.minecraft.class_310;
/*     */ import net.minecraft.class_332;
/*     */ import net.minecraft.class_3965;
/*     */ import net.minecraft.class_4184;
/*     */ import net.minecraft.class_4587;
/*     */ import net.minecraft.class_638;
/*     */ import org.joml.Matrix4f;
/*     */ 
/*     */ 
/*     */ public class EraseBuilderTool
/*     */   implements BuilderTool
/*     */ {
/*  33 */   private class_2338.class_2339 pos1 = null;
/*  34 */   private class_2338.class_2339 pos2 = null;
/*     */ 
/*     */   
/*     */   public void renderScreen(class_332 guiGraphics, int screenWidth, int screenHeight, float partialTick) {
/*  38 */     if (this.pos1 == null) {
/*  39 */       BuilderTool.renderKeybindHelp(guiGraphics, screenWidth, screenHeight, 
/*  40 */           AxiomI18n.get("axiom.buildertool.erase.erase_box"), (class_310.method_1551()).field_1690.field_1886, 0);
/*  41 */       BuilderTool.renderKeybindHelp(guiGraphics, screenWidth, screenHeight, 
/*  42 */           AxiomI18n.get("axiom.buildertool.erase.erase_connected"), (class_310.method_1551()).field_1690.field_1904, 1);
/*  43 */     } else if (this.pos2 == null) {
/*  44 */       BuilderTool.renderKeybindHelp(guiGraphics, screenWidth, screenHeight, 
/*  45 */           AxiomI18n.get("axiom.buildertool.second_point"), (class_310.method_1551()).field_1690.field_1904, 0);
/*     */     } else {
/*  47 */       class_310 mc = class_310.method_1551();
/*  48 */       Objects.requireNonNull(mc.field_1772); int y = screenHeight / 2 + 9 + 4;
/*  49 */       String text = "[" + Keybinds.BUILDER_TOOL_DELETE.longKeyIdentifier().toUpperCase(Locale.ROOT) + "] " + AxiomI18n.get("axiom.buildertool.erase.delete");
/*  50 */       int width = mc.field_1772.method_1727(text);
/*  51 */       guiGraphics.method_25303(mc.field_1772, text, screenWidth / 2 - width / 2, y, -2130706433);
/*     */       
/*  53 */       BuilderTool.renderKeybindHelp(guiGraphics, screenWidth, screenHeight, 
/*  54 */           AxiomI18n.get("axiom.buildertool.scroll_extend"), (class_310.method_1551()).field_1690.field_1871, 1);
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public void renderWorld(class_4184 camera, long time, class_4587 matrices, Matrix4f projection) {
/*  60 */     if (this.pos1 != null && this.pos2 != null) {
/*  61 */       int minX = Math.min(this.pos1.method_10263(), this.pos2.method_10263());
/*  62 */       int minY = Math.min(this.pos1.method_10264(), this.pos2.method_10264());
/*  63 */       int minZ = Math.min(this.pos1.method_10260(), this.pos2.method_10260());
/*  64 */       int maxX = Math.max(this.pos1.method_10263(), this.pos2.method_10263());
/*  65 */       int maxY = Math.max(this.pos1.method_10264(), this.pos2.method_10264());
/*  66 */       int maxZ = Math.max(this.pos1.method_10260(), this.pos2.method_10260());
/*     */       
/*  68 */       BuilderTool.renderBoxWithArrow(null, camera, time, matrices, projection, minX, minY, minZ, maxX, maxY, maxZ);
/*     */       
/*  70 */       class_638 class_638 = (class_310.method_1551()).field_1687;
/*  71 */       if (class_638 == null)
/*  72 */         return;  if ((class_310.method_1551()).field_1755 == null && Keybinds.BUILDER_TOOL_DELETE.isDown()) {
/*  73 */         BuilderTool.delete((class_2338)this.pos1, (class_2338)this.pos2);
/*     */         
/*  75 */         this.pos1 = null;
/*  76 */         this.pos2 = null;
/*     */       } 
/*  78 */     } else if (this.pos1 != null) {
/*  79 */       float x = this.pos1.method_10263();
/*  80 */       float y = this.pos1.method_10264();
/*  81 */       float z = this.pos1.method_10260();
/*     */       
/*  83 */       EffectRenderer.renderBoundingBox(camera, time, matrices, new class_243(x, y, z), new class_243((x + 1.0F), (y + 1.0F), (z + 1.0F)), 3);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean setPos1(class_2338 position) {
/*  90 */     this.pos1 = position.method_25503();
/*  91 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean setPos2(class_2338 position) {
/*  96 */     this.pos2 = position.method_25503();
/*  97 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   public void leftClick(class_239 hitResult) {
/* 102 */     if (hitResult.method_17783() == class_239.class_240.field_1332) {
/* 103 */       this.pos1 = ((class_3965)hitResult).method_17777().method_25503();
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   public void rightClick(class_239 hitResult) {
/* 109 */     if (hitResult.method_17783() == class_239.class_240.field_1332 && hitResult instanceof class_3965) { class_3965 blockHitResult = (class_3965)hitResult;
/* 110 */       if (this.pos1 != null) {
/* 111 */         this.pos2 = ((class_3965)hitResult).method_17777().method_25503();
/*     */       } else {
/* 113 */         class_2338 hit = blockHitResult.method_17777();
/*     */         
/* 115 */         MagicSelectionPreciseTask task = new MagicSelectionPreciseTask(new PositionSet(), (class_1937)(class_310.method_1551()).field_1687, hit, 0);
/* 116 */         task.fill(128);
/*     */         
/* 118 */         String countString = NumberFormat.getInstance().format(task.positionSet.count());
/* 119 */         String historyDescription = AxiomI18n.get("axiom.history_description.deleted", new Object[] { countString });
/* 120 */         RegionHelper.pushPositionSetRegionChangeWithNBT(task.positionSet, class_2246.field_10124.method_9564(), hit, historyDescription, HistoryEntry.MODIFIER_CAN_BE_UNDONE_INGAME, null);
/*     */       }  }
/*     */   
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void middleClick(class_239 hitResult) {
/* 128 */     if (hitResult.method_17783() == class_239.class_240.field_1332 && hitResult instanceof class_3965) { class_3965 blockHitResult = (class_3965)hitResult;
/* 129 */       if (this.pos1 == null) {
/* 130 */         this.pos1 = blockHitResult.method_17777().method_25503();
/* 131 */       } else if (this.pos2 == null) {
/* 132 */         this.pos2 = blockHitResult.method_17777().method_25503();
/*     */       } else {
/* 134 */         class_2338 pos = blockHitResult.method_17777();
/* 135 */         BuilderTool.extend(pos, this.pos1, this.pos2);
/*     */       }  }
/*     */   
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean scroll(int scroll) {
/* 142 */     return false;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean shouldRenderBlockOutline(class_2338 blockPos) {
/* 147 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   public String getName() {
/* 152 */     return AxiomI18n.get("axiom.buildertool.erase");
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean canBeReset() {
/* 157 */     return (this.pos1 != null || this.pos2 != null);
/*     */   }
/*     */ 
/*     */   
/*     */   public void reset(boolean apply) {
/* 162 */     this.pos1 = null;
/* 163 */     this.pos2 = null;
/*     */   }
/*     */ 
/*     */   
/*     */   public Box getBox() {
/* 168 */     if (this.pos1 == null) return null; 
/* 169 */     return new Box((class_2338)this.pos1, (class_2338)this.pos2);
/*     */   }
/*     */ 
/*     */   
/*     */   public void setBox(Box box) {
/* 174 */     this.pos1 = box.pos1().method_25503();
/* 175 */     this.pos2 = (box.pos2() == null) ? null : box.pos2().method_25503();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public EnumSet<AxiomPermission> requiredPermissions() {
/* 181 */     return EnumSet.of(AxiomPermission.BUILDERTOOL_ERASE, AxiomPermission.BUILD_SECTION);
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\buildertools\EraseBuilderTool.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */