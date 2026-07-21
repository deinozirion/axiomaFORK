/*     */ package com.moulberry.axiom.screen;
/*     */ 
/*     */ import com.moulberry.axiom.Axiom;
/*     */ import com.moulberry.axiom.Dummy;
/*     */ import com.moulberry.axiom.VersionUtilsClient;
/*     */ import net.minecraft.class_124;
/*     */ import net.minecraft.class_2561;
/*     */ import net.minecraft.class_2960;
/*     */ import net.minecraft.class_310;
/*     */ import net.minecraft.class_332;
/*     */ import net.minecraft.class_339;
/*     */ import net.minecraft.class_364;
/*     */ import net.minecraft.class_437;
/*     */ import net.minecraft.class_5676;
/*     */ import net.minecraft.class_7919;
/*     */ import net.minecraft.class_8016;
/*     */ 
/*     */ public class EditBlockAttributesScreen extends class_437 {
/*  19 */   private static final class_2960 BACKGROUND = class_2960.method_60654("axiom:background");
/*     */   
/*     */   private int leftPos;
/*     */   
/*     */   private int topPos;
/*     */   private int menuWidth;
/*     */   private int menuHeight;
/*     */   private boolean reloadWorld = false;
/*     */   
/*     */   public EditBlockAttributesScreen() {
/*  29 */     super((class_2561)class_2561.method_43470("Edit Block Attributes"));
/*     */   }
/*     */ 
/*     */   
/*     */   protected void method_25426() {
/*  34 */     super.method_25426();
/*     */     
/*  36 */     this.menuWidth = 195;
/*  37 */     this.menuHeight = 155;
/*  38 */     this.leftPos = (this.field_22789 - this.menuWidth) / 2;
/*  39 */     this.topPos = (this.field_22790 - this.menuHeight) / 2;
/*     */     
/*  41 */     int x = this.leftPos + 8;
/*  42 */     int y = this.topPos + 17;
/*     */     
/*  44 */     class_339 widget = (class_339)method_37063((class_364)class_5676.method_32613(Axiom.configuration.blockAttributes.showCollisionMesh).method_32617(x, y, 179, 20, 
/*  45 */           (class_2561)class_2561.method_43471("axiom.block_attributes.show_collision_mesh"), (button, bool) -> Axiom.configuration.blockAttributes.showCollisionMesh = bool.booleanValue()));
/*     */ 
/*     */ 
/*     */     
/*  49 */     widget.method_47400(createTooltip("axiom.block_attributes.show_collision_mesh"));
/*     */     
/*  51 */     y += 22;
/*     */     
/*  53 */     widget = (class_339)method_37063((class_364)class_5676.method_32613(Axiom.configuration.blockAttributes.showLightBlocks).method_32617(x, y, 179, 20, 
/*  54 */           (class_2561)class_2561.method_43471("axiom.block_attributes.show_light_blocks"), (button, bool) -> {
/*     */             Axiom.configuration.blockAttributes.showLightBlocks = bool.booleanValue();
/*     */             
/*     */             this.reloadWorld = true;
/*     */           }));
/*  59 */     widget.method_47400(createTooltip("axiom.block_attributes.show_light_blocks"));
/*     */     
/*  61 */     y += 22;
/*     */     
/*  63 */     widget = (class_339)method_37063((class_364)class_5676.method_32613(Axiom.configuration.blockAttributes.showStructureVoidBlocks).method_32617(x, y, 179, 20, 
/*  64 */           (class_2561)class_2561.method_43471("axiom.block_attributes.show_structure_void_blocks"), (button, bool) -> {
/*     */             Axiom.configuration.blockAttributes.showStructureVoidBlocks = bool.booleanValue();
/*     */             
/*     */             this.reloadWorld = true;
/*     */           }));
/*  69 */     widget.method_47400(createTooltip("axiom.block_attributes.show_structure_void_blocks"));
/*     */     
/*  71 */     y += 22;
/*     */     
/*  73 */     widget = (class_339)method_37063((class_364)class_5676.method_32613(Axiom.configuration.blockAttributes.expandHitboxesToFullCube).method_32617(x, y, 179, 20, 
/*  74 */           (class_2561)class_2561.method_43471("axiom.block_attributes.expand_hitboxes_to_full_cube"), (button, bool) -> Axiom.configuration.blockAttributes.expandHitboxesToFullCube = bool.booleanValue()));
/*     */ 
/*     */ 
/*     */     
/*  78 */     widget.method_47400(createTooltip("axiom.block_attributes.expand_hitboxes_to_full_cube"));
/*     */     
/*  80 */     y += 22;
/*     */     
/*  82 */     widget = (class_339)method_37063((class_364)class_5676.method_32613(Axiom.configuration.blockAttributes.makeFluidHitboxesSolid).method_32617(x, y, 179, 20, 
/*  83 */           (class_2561)class_2561.method_43471("axiom.block_attributes.make_fluid_hitboxes_solid"), (button, bool) -> Axiom.configuration.blockAttributes.makeFluidHitboxesSolid = bool.booleanValue()));
/*     */ 
/*     */ 
/*     */     
/*  87 */     widget.method_47400(createTooltip("axiom.block_attributes.make_fluid_hitboxes_solid"));
/*     */     
/*  89 */     y += 22;
/*     */     
/*  91 */     widget = (class_339)method_37063((class_364)class_5676.method_32613(Axiom.configuration.blockAttributes.preventInteractions).method_32617(x, y, 179, 20, 
/*  92 */           (class_2561)class_2561.method_43471("axiom.block_attributes.prevent_interactions"), (button, bool) -> Axiom.configuration.blockAttributes.preventInteractions = bool.booleanValue()));
/*     */ 
/*     */ 
/*     */     
/*  96 */     widget.method_47400(createTooltip("axiom.block_attributes.prevent_interactions"));
/*     */   }
/*     */   
/*     */   private static class_7919 createTooltip(String key) {
/* 100 */     return class_7919.method_47407((class_2561)class_2561.method_43473()
/* 101 */         .method_10852((class_2561)class_2561.method_43471(key).method_27692(class_124.field_1054))
/* 102 */         .method_10852((class_2561)class_2561.method_43470("\n"))
/* 103 */         .method_10852((class_2561)class_2561.method_43471(key + ".description")));
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void method_25420(class_332 guiGraphics, int mouseX, int mouseY, float partialTick) {
/* 109 */     super.method_25420(guiGraphics, mouseX, mouseY, partialTick);
/* 110 */     VersionUtilsClient.genericBlitSprite(guiGraphics, Dummy.GUI_TEXTURED, BACKGROUND, this.leftPos, this.topPos, this.menuWidth, this.menuHeight);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void method_25394(class_332 guiGraphics, int i, int j, float f) {
/* 116 */     super.method_25394(guiGraphics, i, j, f);
/*     */     
/* 118 */     guiGraphics.method_51433(this.field_22793, "Edit Block Attributes", this.leftPos + 8, this.topPos + 6, -12566464, false);
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean method_25402(double mouseX, double mouseY, int button) {
/* 123 */     if (super.method_25402(mouseX, mouseY, button)) {
/* 124 */       return true;
/*     */     }
/* 126 */     class_8016 componentPath = method_48218();
/* 127 */     if (componentPath != null) {
/* 128 */       componentPath.method_48195(false);
/*     */     }
/* 130 */     return false;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void method_25419() {
/* 136 */     super.method_25419();
/*     */     
/* 138 */     if (this.reloadWorld)
/* 139 */       (class_310.method_1551()).field_1769.method_3279(); 
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\screen\EditBlockAttributesScreen.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */