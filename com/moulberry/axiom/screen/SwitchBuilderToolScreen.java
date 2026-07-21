/*     */ package com.moulberry.axiom.screen;
/*     */ 
/*     */ import com.moulberry.axiom.AxiomClient;
/*     */ import com.moulberry.axiom.VersionUtilsClient;
/*     */ import com.moulberry.axiom.buildertools.BuilderTool;
/*     */ import com.moulberry.axiom.buildertools.BuilderToolManager;
/*     */ import com.moulberry.axiom.restrictions.AxiomPermission;
/*     */ import net.minecraft.class_1297;
/*     */ import net.minecraft.class_1306;
/*     */ import net.minecraft.class_1657;
/*     */ import net.minecraft.class_2561;
/*     */ import net.minecraft.class_2960;
/*     */ import net.minecraft.class_310;
/*     */ import net.minecraft.class_332;
/*     */ import net.minecraft.class_364;
/*     */ import net.minecraft.class_437;
/*     */ import net.minecraft.class_5250;
/*     */ import net.minecraft.class_5676;
/*     */ 
/*     */ public class SwitchBuilderToolScreen extends class_437 {
/*  21 */   private static final class_2960 TOOL_SWAPPER_LOCATION = class_2960.method_60654("axiom:gui/tool_swapper.png");
/*     */   
/*  23 */   private double accumulatedScroll = 0.0D;
/*     */   
/*     */   public SwitchBuilderToolScreen() {
/*  26 */     super((class_2561)class_2561.method_43470("Switch Tool"));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void method_25420(class_332 guiGraphics, int i, int j, float f) {}
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected void method_25426() {
/*  38 */     super.method_25426();
/*     */     
/*  40 */     class_5250 class_52501 = class_2561.method_43470("Copy Air");
/*  41 */     method_37063((class_364)class_5676.method_32613(BuilderToolManager.copyAir).method_32617(this.field_22789 / 2 - 91, this.field_22790 - 44, 182, 20, (class_2561)class_52501, (button, bool) -> BuilderToolManager.copyAir = bool.booleanValue()));
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*  47 */     class_5250 class_52502 = class_2561.method_43470("Copy Entities");
/*  48 */     if (!AxiomClient.hasPermission(AxiomPermission.ENTITY_REQUESTDATA)) {
/*  49 */       class_5676<Boolean> widget = (class_5676<Boolean>)method_37063((class_364)class_5676.method_32613(false).method_32617(this.field_22789 / 2 - 91, this.field_22790 - 66, 182, 20, (class_2561)class_52502, (button, bool) -> {
/*     */             
/*     */             }));
/*  52 */       widget.field_22763 = false;
/*     */     } else {
/*  54 */       method_37063((class_364)class_5676.method_32613(BuilderToolManager.copyEntities).method_32617(this.field_22789 / 2 - 91, this.field_22790 - 66, 182, 20, (class_2561)class_52502, (button, bool) -> BuilderToolManager.copyEntities = bool.booleanValue()));
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*  61 */     class_5250 class_52503 = class_2561.method_43470("Keep Existing");
/*  62 */     method_37063((class_364)class_5676.method_32613(BuilderToolManager.keepExisting).method_32617(this.field_22789 / 2 - 91, this.field_22790 - 88, 182, 20, (class_2561)class_52503, (button, bool) -> BuilderToolManager.keepExisting = bool.booleanValue()));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void method_25394(class_332 guiGraphics, int mouseX, int mouseY, float partialTick) {
/*     */     class_1657 player;
/*  71 */     super.method_25394(guiGraphics, mouseX, mouseY, partialTick);
/*     */     
/*  73 */     class_1297 class_1297 = class_310.method_1551().method_1560(); if (class_1297 instanceof class_1657) { player = (class_1657)class_1297; }
/*     */     else
/*     */     { return; }
/*     */     
/*  77 */     int mid = this.field_22789 / 2;
/*  78 */     int slotCount = BuilderToolManager.getToolCount();
/*  79 */     int slot = BuilderToolManager.getToolSlotSelected();
/*  80 */     String string = BuilderToolManager.getToolName(slot);
/*     */     
/*  82 */     if (player.method_6068() == class_1306.field_6182) {
/*  83 */       VersionUtilsClient.blit256(guiGraphics, TOOL_SWAPPER_LOCATION, mid - 91 - 29, this.field_22790 - 2 - slotCount * 20, 0, 0, 22, 2 + slotCount * 20);
/*  84 */       VersionUtilsClient.blit256(guiGraphics, TOOL_SWAPPER_LOCATION, mid - 91 - 30, this.field_22790 - 23 - 20 * slot, 22, 0, 24, 24);
/*     */       
/*  86 */       int width = this.field_22793.method_1727(string);
/*  87 */       guiGraphics.method_25303(this.field_22793, string, mid - 91 - 31 - width, this.field_22790 - 15 - 20 * slot, -1);
/*     */       
/*  89 */       for (int i = 0; i < slotCount; i++) {
/*  90 */         int x = mid - 91 - 26;
/*  91 */         int y = this.field_22790 - 19 - 20 * i;
/*  92 */         VersionUtilsClient.blit256(guiGraphics, TOOL_SWAPPER_LOCATION, x, y, 46 + 16 * i, 0, 16, 16);
/*     */         
/*  94 */         BuilderTool tool = BuilderToolManager.getToolForIndex(i);
/*  95 */         if (!AxiomClient.hasPermissions(tool.requiredPermissions())) {
/*  96 */           guiGraphics.method_25294(x, y, x + 16, y + 16, -1442840576);
/*     */         }
/*     */       } 
/*     */     } else {
/* 100 */       VersionUtilsClient.blit256(guiGraphics, TOOL_SWAPPER_LOCATION, mid + 98, this.field_22790 - 2 - slotCount * 20, 0, 0, 22, 2 + slotCount * 20);
/* 101 */       VersionUtilsClient.blit256(guiGraphics, TOOL_SWAPPER_LOCATION, mid + 98 - 1, this.field_22790 - 23 - 20 * slot, 22, 0, 24, 24);
/*     */       
/* 103 */       guiGraphics.method_25303(this.field_22793, string, mid + 98 + 24, this.field_22790 - 15 - 20 * slot, -1);
/*     */       
/* 105 */       for (int i = 0; i < slotCount; i++) {
/* 106 */         int x = mid + 101;
/* 107 */         int y = this.field_22790 - 19 - 20 * i;
/* 108 */         VersionUtilsClient.blit256(guiGraphics, TOOL_SWAPPER_LOCATION, x, y, 46 + 16 * i, 0, 16, 16);
/*     */         
/* 110 */         BuilderTool tool = BuilderToolManager.getToolForIndex(i);
/* 111 */         if (!AxiomClient.hasPermissions(tool.requiredPermissions())) {
/* 112 */           guiGraphics.method_25294(x, y, x + 16, y + 16, -1442840576);
/*     */         }
/*     */       } 
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean method_25406(double d, double e, int i) {
/* 120 */     method_48267();
/* 121 */     return super.method_25406(d, e, i);
/*     */   }
/*     */   
/*     */   public boolean method_25402(double mouseX, double mouseY, int button) {
/*     */     class_1657 player;
/* 126 */     class_1297 class_1297 = class_310.method_1551().method_1560(); if (class_1297 instanceof class_1657) { player = (class_1657)class_1297; }
/* 127 */     else { return super.method_25402(mouseX, mouseY, button); }
/*     */ 
/*     */     
/* 130 */     int mid = this.field_22789 / 2;
/*     */     
/* 132 */     if (player.method_6068() == class_1306.field_6182) {
/* 133 */       if (mouseX >= (mid - 91 - 29) && mouseX <= (mid - 91 - 7)) {
/* 134 */         int slot = (int)(this.field_22790 - mouseY - 1.0D) / 20;
/* 135 */         if (slot >= 0 && slot < BuilderToolManager.getToolCount()) {
/* 136 */           BuilderToolManager.setToolSlotSelected(slot);
/*     */         }
/*     */       }
/*     */     
/* 140 */     } else if (mouseX >= (mid + 98) && mouseX <= (mid + 120)) {
/* 141 */       int slot = (int)(this.field_22790 - mouseY - 1.0D) / 20;
/* 142 */       if (slot >= 0 && slot < BuilderToolManager.getToolCount()) {
/* 143 */         BuilderToolManager.setToolSlotSelected(slot);
/*     */       }
/*     */     } 
/*     */ 
/*     */ 
/*     */     
/* 149 */     return super.method_25402(mouseX, mouseY, button);
/*     */   }
/*     */   
/*     */   public void slotSelected(int slot) {
/* 153 */     if (slot < BuilderToolManager.getToolCount()) {
/* 154 */       BuilderToolManager.setToolSlotSelected(slot);
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean method_25401(double mouseX, double mouseY, double scrollX, double scrollY) {
/* 164 */     if (this.accumulatedScroll != 0.0D && Math.signum(scrollY) != Math.signum(this.accumulatedScroll)) {
/* 165 */       this.accumulatedScroll = 0.0D;
/*     */     }
/* 167 */     this.accumulatedScroll += scrollY;
/* 168 */     int i = (int)this.accumulatedScroll;
/* 169 */     if (i == 0) return true;
/*     */     
/* 171 */     int slot = BuilderToolManager.getToolSlotSelected();
/*     */     
/* 173 */     int count = BuilderToolManager.getToolCount();
/*     */     
/* 175 */     int start = slot;
/*     */     while (true) {
/* 177 */       slot = (int)(slot + Math.signum(i));
/* 178 */       if (slot < 0) slot += count; 
/* 179 */       if (slot >= count) slot -= count;
/*     */       
/* 181 */       if (slot == start) {
/*     */         break;
/*     */       }
/*     */       
/* 185 */       if (AxiomClient.hasPermissions(BuilderToolManager.getToolForIndex(slot).requiredPermissions())) {
/* 186 */         BuilderToolManager.setToolSlotSelected(slot);
/*     */         
/*     */         break;
/*     */       } 
/*     */     } 
/* 191 */     return true;
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\screen\SwitchBuilderToolScreen.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */