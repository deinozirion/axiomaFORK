/*     */ package com.moulberry.axiom.tools.generator;
/*     */ 
/*     */ import com.moulberry.axiom.RayCaster;
/*     */ import com.moulberry.axiom.UserAction;
/*     */ import com.moulberry.axiom.editor.ImGuiHelper;
/*     */ import com.moulberry.axiom.i18n.AxiomI18n;
/*     */ import com.moulberry.axiom.render.regions.ChunkedBlockRegion;
/*     */ import com.moulberry.axiom.restrictions.AxiomPermission;
/*     */ import com.moulberry.axiom.tools.Tool;
/*     */ import com.moulberry.axiom.utils.RegionHelper;
/*     */ import java.text.NumberFormat;
/*     */ import java.util.EnumSet;
/*     */ import net.minecraft.class_1937;
/*     */ import net.minecraft.class_2338;
/*     */ import net.minecraft.class_2487;
/*     */ import net.minecraft.class_310;
/*     */ import net.minecraft.class_4184;
/*     */ import net.minecraft.class_4587;
/*     */ import org.joml.Matrix4f;
/*     */ 
/*     */ public class GeneratorTool
/*     */   implements Tool
/*     */ {
/*  24 */   private int[] generationType = new int[] { 0 };
/*     */ 
/*     */ 
/*     */   
/*     */   public void reset() {}
/*     */ 
/*     */   
/*     */   public UserAction.ActionResult callAction(UserAction action, Object object) {
/*  32 */     switch (action) {
/*     */       case RIGHT_MOUSE:
/*  34 */         rightClick();
/*  35 */         return UserAction.ActionResult.USED_STOP;
/*     */     } 
/*     */     
/*  38 */     return UserAction.ActionResult.NOT_HANDLED;
/*     */   }
/*     */ 
/*     */   
/*     */   public void rightClick() {
/*     */     ChunkedBlockRegion chunkedBlockRegion;
/*  44 */     RayCaster.RaycastResult result = Tool.raycastBlock();
/*  45 */     if (result == null) {
/*     */       return;
/*     */     }
/*     */     
/*  49 */     class_2338 start = result.blockPos();
/*     */ 
/*     */ 
/*     */     
/*  53 */     int type = this.generationType[0];
/*  54 */     if (type == 0) {
/*  55 */       chunkedBlockRegion = TreeGeneration.generateAsh((class_1937)(class_310.method_1551()).field_1687, start
/*  56 */           .method_10093(result.direction()));
/*  57 */     } else if (type == 1) {
/*  58 */       chunkedBlockRegion = TreeGeneration.generateCyprus((class_1937)(class_310.method_1551()).field_1687, start
/*  59 */           .method_10093(result.direction()));
/*     */     } else {
/*     */       return;
/*     */     } 
/*     */     
/*  64 */     int count = chunkedBlockRegion.count();
/*  65 */     if (count == 0)
/*     */       return; 
/*  67 */     String countString = NumberFormat.getInstance().format(count);
/*  68 */     String historyDescription = AxiomI18n.get("axiom.history_description.floodfilled", new Object[] { countString });
/*  69 */     RegionHelper.pushBlockRegionChange(chunkedBlockRegion, historyDescription);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void render(class_4184 camera, float tickDelta, long time, class_4587 matrices, Matrix4f projection) {}
/*     */ 
/*     */ 
/*     */   
/*     */   public void displayImguiOptions() {
/*  79 */     ImGuiHelper.combo("Type", this.generationType, new String[] { "Ash", "Cyprus" });
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String name() {
/*  87 */     return "Generator";
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void writeSettings(class_2487 tag) {}
/*     */ 
/*     */ 
/*     */   
/*     */   public void loadSettings(class_2487 tag) {}
/*     */ 
/*     */   
/*     */   public char iconChar() {
/* 100 */     return '';
/*     */   }
/*     */ 
/*     */   
/*     */   public String keybindId() {
/* 105 */     return "generator";
/*     */   }
/*     */ 
/*     */   
/*     */   public EnumSet<AxiomPermission> requiredPermissions() {
/* 110 */     throw new UnsupportedOperationException();
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\tools\generator\GeneratorTool.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */