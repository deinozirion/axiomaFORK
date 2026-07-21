/*     */ package com.moulberry.axiom.tools.terraform.decoration;
/*     */ 
/*     */ import com.moulberry.axiom.Axiom;
/*     */ import com.moulberry.axiom.custom_blocks.CustomBlockState;
/*     */ import com.moulberry.axiom.custom_blocks.ServerCustomBlocks;
/*     */ import com.moulberry.axiom.editor.ImGuiHelper;
/*     */ import com.moulberry.axiom.editor.widgets.SelectBlockWidget;
/*     */ import com.moulberry.axiom.i18n.AxiomI18n;
/*     */ import com.moulberry.axiom.mask.MaskContext;
/*     */ import com.moulberry.axiom.mask.MaskElement;
/*     */ import com.moulberry.axiom.noise.SimplexNoise;
/*     */ import com.moulberry.axiom.noise.WhiteNoise;
/*     */ import com.moulberry.axiom.render.regions.ChunkedBlockRegion;
/*     */ import com.moulberry.axiom.tools.terraform.ClentaminatorDecorationPlacer;
/*     */ import com.moulberry.axiom.tools.terraform.ClentaminatorSettings;
/*     */ import imgui.ImGui;
/*     */ import net.minecraft.class_1922;
/*     */ import net.minecraft.class_2246;
/*     */ import net.minecraft.class_2487;
/*     */ import net.minecraft.class_2680;
/*     */ import net.minecraft.class_2741;
/*     */ import net.minecraft.class_2756;
/*     */ import net.minecraft.class_2769;
/*     */ 
/*     */ public class GrassyDecorationPlacer
/*     */   implements ClentaminatorDecorationPlacer {
/*  27 */   private static final SelectBlockWidget selectBlockWidget = new SelectBlockWidget(false);
/*     */   
/*     */   public static class Settings implements ClentaminatorSettings {
/*  30 */     private final float[] grassiness = new float[] { 0.5F };
/*     */     private boolean allowTallGrass = true;
/*  32 */     private CustomBlockState shortState = (CustomBlockState)class_2246.field_10479.method_9564();
/*  33 */     private CustomBlockState tallState = (CustomBlockState)class_2246.field_10214.method_9564();
/*     */ 
/*     */     
/*     */     public void displayImguiOptions() {
/*  37 */       ImGui.sliderFloat(AxiomI18n.get("axiom.tool.clentaminator.grassiness"), this.grassiness, 0.0F, 1.0F);
/*  38 */       if (ImGui.checkbox(AxiomI18n.get("axiom.tool.clentaminator.allow_tall_grass"), this.allowTallGrass)) {
/*  39 */         this.allowTallGrass = !this.allowTallGrass;
/*     */       }
/*     */       
/*  42 */       GrassyDecorationPlacer.selectBlockWidget.setFilter(ClentaminatorDecorationPlacer.DECORATION_FILTER);
/*  43 */       this.shortState = ImGuiHelper.blockStateWidget(GrassyDecorationPlacer.selectBlockWidget, this.shortState, 
/*  44 */           AxiomI18n.get("axiom.tool.clentaminator.grass_block"), 0);
/*  45 */       if (this.allowTallGrass) {
/*  46 */         this.tallState = ImGuiHelper.blockStateWidget(GrassyDecorationPlacer.selectBlockWidget, this.tallState, 
/*  47 */             AxiomI18n.get("axiom.tool.clentaminator.tall_grass_block"), 1);
/*     */       }
/*     */     }
/*     */ 
/*     */     
/*     */     public void writeSettings(class_2487 tag) {
/*  53 */       tag.method_10548("GrassGrassiness", this.grassiness[0]);
/*  54 */       tag.method_10556("GrassAllowTallGrass", this.allowTallGrass);
/*  55 */       tag.method_10582("GrassBlock", ServerCustomBlocks.serialize(this.shortState));
/*  56 */       tag.method_10582("GrassTallBlock", ServerCustomBlocks.serialize(this.tallState));
/*     */     }
/*     */   }
/*     */   
/*  60 */   private final WhiteNoise whiteNoiseBase = new WhiteNoise(1705875030L);
/*  61 */   private final SimplexNoise simplexNoise = new SimplexNoise(-523106418L);
/*  62 */   private final WhiteNoise whiteNoise = new WhiteNoise(-1413739262L);
/*  63 */   private final WhiteNoise whiteNoiseTall = new WhiteNoise(1200178343L);
/*     */   
/*     */   private final float grassiness;
/*     */   
/*     */   private final boolean allowTallGrass;
/*     */   
/*     */   private final class_2680 shortState;
/*     */   private final class_2680 tallState;
/*  71 */   private final boolean tallGrassIsActuallyNotTall = Axiom.configuration.internal.tallGrassIsActuallyNotTall;
/*     */   
/*     */   public GrassyDecorationPlacer(Settings settings) {
/*  74 */     this.grassiness = settings.grassiness[0];
/*  75 */     this.allowTallGrass = settings.allowTallGrass;
/*  76 */     this.shortState = settings.shortState.getVanillaState();
/*  77 */     this.tallState = settings.tallState.getVanillaState();
/*     */   }
/*     */ 
/*     */   
/*     */   public void place(class_1922 blockGetter, ChunkedBlockRegion blockRegion, MaskElement element, MaskContext maskContext, int x, int y, int z) {
/*  82 */     float whiteBase = this.whiteNoiseBase.evaluate(x, z);
/*  83 */     if (whiteBase > this.grassiness)
/*     */       return; 
/*  85 */     float simplex = this.simplexNoise.evaluate((x / 12.0F), (z / 12.0F));
/*  86 */     float white = this.whiteNoise.evaluate(x, z);
/*     */     
/*  88 */     float transformed = (white < 0.5D) ? (float)Math.sqrt((white / 2.0F)) : (1.0F - (float)Math.sqrt(((1.0F - white) / 2.0F)));
/*     */     
/*  90 */     if (simplex < transformed / 2.0F && this.allowTallGrass) {
/*  91 */       if (this.whiteNoiseTall.evaluate(x, z) < 0.2F && element.test(maskContext.reset(), x, y + 1, z)) {
/*  92 */         blockRegion.addBlock(x, y, z, (class_2680)this.tallState
/*  93 */             .method_47968((class_2769)class_2741.field_12533, (Comparable)class_2756.field_12607));
/*  94 */         if (!this.tallGrassIsActuallyNotTall) {
/*  95 */           blockRegion.addBlock(x, y + 1, z, (class_2680)this.tallState
/*  96 */               .method_47968((class_2769)class_2741.field_12533, (Comparable)class_2756.field_12609));
/*     */         }
/*     */       } else {
/*  99 */         blockRegion.addBlock(x, y, z, this.shortState);
/*     */       } 
/* 101 */     } else if (simplex < transformed) {
/* 102 */       blockRegion.addBlock(x, y, z, this.shortState);
/*     */     } 
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\tools\terraform\decoration\GrassyDecorationPlacer.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */