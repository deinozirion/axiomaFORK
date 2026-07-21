/*     */ package com.moulberry.axiom.tools.terraform.decoration;
/*     */ 
/*     */ import com.moulberry.axiom.custom_blocks.CustomBlockState;
/*     */ import com.moulberry.axiom.custom_blocks.ServerCustomBlocks;
/*     */ import com.moulberry.axiom.editor.ImGuiHelper;
/*     */ import com.moulberry.axiom.editor.widgets.SelectBlockWidget;
/*     */ import com.moulberry.axiom.i18n.AxiomI18n;
/*     */ import com.moulberry.axiom.mask.MaskContext;
/*     */ import com.moulberry.axiom.mask.MaskElement;
/*     */ import com.moulberry.axiom.noise.MetaballNoise;
/*     */ import com.moulberry.axiom.noise.SimplexNoise;
/*     */ import com.moulberry.axiom.render.regions.ChunkedBlockRegion;
/*     */ import com.moulberry.axiom.tools.terraform.ClentaminatorDecorationPlacer;
/*     */ import com.moulberry.axiom.tools.terraform.ClentaminatorSettings;
/*     */ import imgui.ImGui;
/*     */ import java.util.function.Predicate;
/*     */ import net.minecraft.class_1922;
/*     */ import net.minecraft.class_2246;
/*     */ import net.minecraft.class_2338;
/*     */ import net.minecraft.class_2487;
/*     */ import net.minecraft.class_2680;
/*     */ import net.minecraft.class_2758;
/*     */ import net.minecraft.class_2769;
/*     */ 
/*     */ 
/*     */ 
/*     */ public class CropsDecorationPlacer
/*     */   implements ClentaminatorDecorationPlacer
/*     */ {
/*  30 */   private static final SelectBlockWidget selectBlockWidget = new SelectBlockWidget(false); static {
/*  31 */     cropsFilter = (customBlockState -> (customBlockState instanceof com.moulberry.axiom.custom_blocks.CustomBlockStateImplementation) ? (
/*     */ 
/*     */       
/*  34 */       (!customBlockState.getVanillaState().method_51366() && findAgeProperty(customBlockState) != null)) : (customBlockState.getCustomBlock() instanceof net.minecraft.class_2302));
/*     */   }
/*     */   
/*     */   private static final Predicate<CustomBlockState> cropsFilter;
/*     */   
/*     */   public static class Settings
/*     */     implements ClentaminatorSettings
/*     */   {
/*  42 */     private CustomBlockState cropState = (CustomBlockState)class_2246.field_10293.method_9564();
/*     */     
/*     */     private boolean alwaysFullyGrown = false;
/*     */     
/*     */     public void displayImguiOptions() {
/*  47 */       CropsDecorationPlacer.selectBlockWidget.setFilter(CropsDecorationPlacer.cropsFilter);
/*  48 */       this.cropState = ImGuiHelper.blockStateWidget(CropsDecorationPlacer.selectBlockWidget, this.cropState, 
/*  49 */           AxiomI18n.get("axiom.tool.clentaminator.crop_type"), 0);
/*     */       
/*  51 */       if (ImGui.checkbox(AxiomI18n.get("axiom.tool.clentaminator.fully_grown"), this.alwaysFullyGrown)) {
/*  52 */         this.alwaysFullyGrown = !this.alwaysFullyGrown;
/*     */       }
/*     */     }
/*     */ 
/*     */     
/*     */     public void writeSettings(class_2487 tag) {
/*  58 */       tag.method_10582("CropType", ServerCustomBlocks.serialize(this.cropState));
/*  59 */       tag.method_10556("CropAlwaysFullyGrown", this.alwaysFullyGrown);
/*     */     }
/*     */   }
/*     */   
/*  63 */   private final class_2338.class_2339 mutableBlockPos = new class_2338.class_2339();
/*  64 */   private final MetaballNoise growthNoise = new MetaballNoise(987654321L, 1.0F, 0.8F);
/*  65 */   private final SimplexNoise blendNoise = new SimplexNoise(123456789L);
/*     */   
/*     */   private final class_2758 ageProperty;
/*     */   private final CustomBlockState cropState;
/*     */   private final boolean alwaysFullyGrown;
/*     */   private final boolean forcePlaceCrop;
/*     */   
/*     */   public CropsDecorationPlacer(Settings settings, boolean forcePlaceCrop) {
/*  73 */     this.cropState = settings.cropState;
/*  74 */     this.alwaysFullyGrown = settings.alwaysFullyGrown;
/*  75 */     this.forcePlaceCrop = forcePlaceCrop;
/*     */     
/*  77 */     this.ageProperty = findAgeProperty(this.cropState);
/*     */   }
/*     */   
/*     */   private static class_2758 findAgeProperty(CustomBlockState blockState) {
/*  81 */     for (class_2769<?> property : (Iterable<class_2769<?>>)blockState.getProperties()) {
/*  82 */       if (property instanceof class_2758) { class_2758 integerProperty = (class_2758)property; if (property
/*  83 */           .method_11899().equalsIgnoreCase("age"))
/*  84 */           return integerProperty;  }
/*     */     
/*     */     } 
/*  87 */     return null;
/*     */   }
/*     */ 
/*     */   
/*     */   public void place(class_1922 blockGetter, ChunkedBlockRegion blockRegion, MaskElement element, MaskContext maskContext, int x, int y, int z) {
/*  92 */     class_2680 belowState = blockGetter.method_8320((class_2338)this.mutableBlockPos.method_10103(x, y - 1, z));
/*  93 */     boolean shouldPlace = (this.forcePlaceCrop || belowState.method_27852(class_2246.field_10362));
/*     */     
/*  95 */     if (shouldPlace)
/*  96 */       if (this.ageProperty == null) {
/*  97 */         blockRegion.addBlock(x, y, z, this.cropState.getVanillaState());
/*  98 */       } else if (this.alwaysFullyGrown) {
/*  99 */         blockRegion.addBlock(x, y, z, this.cropState.setPropertyUnsafe((class_2769)this.ageProperty, Integer.valueOf(this.ageProperty.field_37656)).getVanillaState());
/*     */       } else {
/* 101 */         float growthStageValue = 1.0F - this.growthNoise.evaluate((x / 8.0F), (z / 8.0F));
/* 102 */         float blendFactor = this.blendNoise.evaluate(((x * 3) / 5.0F), ((z * 3) / 5.0F));
/* 103 */         growthStageValue = (float)(growthStageValue + blendFactor * 0.2D);
/*     */         
/* 105 */         if (growthStageValue > 1.0F) growthStageValue = 1.0F; 
/* 106 */         if (growthStageValue < 0.0F) growthStageValue = 0.0F;
/*     */         
/* 108 */         int age = this.ageProperty.field_37655 + Math.round((this.ageProperty.field_37656 - this.ageProperty.field_37655) * growthStageValue);
/* 109 */         blockRegion.addBlock(x, y, z, this.cropState.setPropertyUnsafe((class_2769)this.ageProperty, Integer.valueOf(age)).getVanillaState());
/*     */       }  
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\tools\terraform\decoration\CropsDecorationPlacer.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */