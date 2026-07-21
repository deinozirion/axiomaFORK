/*     */ package com.moulberry.axiom.screen;
/*     */ import com.mojang.blaze3d.systems.RenderSystem;
/*     */ import com.moulberry.axiom.Axiom;
/*     */ import com.moulberry.axiom.AxiomClient;
/*     */ import com.moulberry.axiom.ClientEvents;
/*     */ import com.moulberry.axiom.ContextMenuManager;
/*     */ import com.moulberry.axiom.HotbarManager;
/*     */ import com.moulberry.axiom.VersionUtilsClient;
/*     */ import com.moulberry.axiom.capabilities.Capability;
/*     */ import com.moulberry.axiom.configuration.FlightDirection;
/*     */ import com.moulberry.axiom.displayentity.DisplayEntityObject;
/*     */ import com.moulberry.axiom.integration.ServerIntegration;
/*     */ import com.moulberry.axiom.restrictions.AxiomPermission;
/*     */ import java.time.temporal.ChronoUnit;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ import net.minecraft.class_1109;
/*     */ import net.minecraft.class_1113;
/*     */ import net.minecraft.class_1304;
/*     */ import net.minecraft.class_1306;
/*     */ import net.minecraft.class_1656;
/*     */ import net.minecraft.class_1657;
/*     */ import net.minecraft.class_1799;
/*     */ import net.minecraft.class_1934;
/*     */ import net.minecraft.class_2561;
/*     */ import net.minecraft.class_2960;
/*     */ import net.minecraft.class_310;
/*     */ import net.minecraft.class_332;
/*     */ import net.minecraft.class_339;
/*     */ import net.minecraft.class_3417;
/*     */ import net.minecraft.class_3532;
/*     */ import net.minecraft.class_357;
/*     */ import net.minecraft.class_364;
/*     */ import net.minecraft.class_4185;
/*     */ import net.minecraft.class_5250;
/*     */ import net.minecraft.class_5348;
/*     */ import net.minecraft.class_5481;
/*     */ import net.minecraft.class_5676;
/*     */ import net.minecraft.class_6880;
/*     */ import net.minecraft.class_746;
/*     */ 
/*     */ public class SwitchHotbarScreen extends class_437 {
/*  43 */   private static final class_2960 HOTBAR_OFFHAND_LEFT_SPRITE = class_2960.method_60654("hud/hotbar_offhand_left");
/*  44 */   private static final class_2960 HOTBAR_OFFHAND_RIGHT_SPRITE = class_2960.method_60654("hud/hotbar_offhand_right");
/*  45 */   private static final class_2960 HOTBAR_SWAPPER_LOCATION = class_2960.method_60654("axiom:gui/hotbar_swapper.png");
/*     */   
/*     */   private static final int GRABBED_FROM_OFFHAND = 1000;
/*     */   
/*     */   private int selectedHotbarIndex;
/*  50 */   private double accumulatedScroll = 0.0D;
/*  51 */   private int grabbedFrom = -1;
/*  52 */   private class_1799 grabbedItemStack = class_1799.field_8037;
/*  53 */   private int clickedElementType = -1;
/*  54 */   private long clickedElementTime = -1L;
/*  55 */   private int clickedButton = -1;
/*     */   
/*  57 */   private int lastMouseX = 0;
/*  58 */   private int lastMouseY = 0;
/*  59 */   private long lastMouseMoveTime = -1L;
/*  60 */   private int hoveredCapability = -1;
/*     */   
/*     */   private boolean preventHover = false;
/*     */   private boolean optionsOpen = false;
/*  64 */   private class_4185 updateButton = null;
/*     */   
/*  66 */   private final List<class_339> mainWidgets = new ArrayList<>();
/*  67 */   private final List<class_339> optionsWidgets = new ArrayList<>();
/*     */   
/*  69 */   private class_339 selectedHotbarPageDownButton = null;
/*     */   
/*     */   public SwitchHotbarScreen() {
/*  72 */     super((class_2561)class_2561.method_43470("Switch Toolbar"));
/*  73 */     this.selectedHotbarIndex = HotbarManager.getActiveHotbarIndex();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean method_25401(double mouseX, double mouseY, double scrollX, double scrollY) {
/*  82 */     if (this.accumulatedScroll != 0.0D && Math.signum(scrollY) != Math.signum(this.accumulatedScroll)) {
/*  83 */       this.accumulatedScroll = 0.0D;
/*     */     }
/*  85 */     this.accumulatedScroll += scrollY;
/*  86 */     int i = (int)this.accumulatedScroll;
/*  87 */     if (i == 0) return true;
/*     */     
/*  89 */     if (AxiomClient.hasPermission(AxiomPermission.PLAYER_HOTBAR)) {
/*  90 */       this.selectedHotbarIndex = (int)(this.selectedHotbarIndex + Math.signum(i));
/*  91 */       if (this.selectedHotbarIndex < 0) this.selectedHotbarIndex = 0; 
/*     */     } 
/*  93 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   protected void method_25426() {
/*  98 */     super.method_25426();
/*     */     
/* 100 */     class_4185 survivalWidget = (class_4185)method_37063((class_364)class_4185.method_46430((class_2561)class_2561.method_43471("selectWorld.gameMode.survival"), button -> ServerIntegration.changeGameMode(class_1934.field_9215))
/*     */         
/* 102 */         .method_46434(this.field_22789 / 2 - 91, this.field_22790 - 182 - 21, 60, 20).method_46431());
/* 103 */     if (!AxiomClient.hasPermission(AxiomPermission.PLAYER_GAMEMODE_SURVIVAL)) {
/* 104 */       survivalWidget.field_22763 = false;
/*     */     }
/* 106 */     class_4185 spectatorWidget = (class_4185)method_37063((class_364)class_4185.method_46430((class_2561)class_2561.method_43471("selectWorld.gameMode.spectator"), button -> ServerIntegration.changeGameMode(class_1934.field_9219))
/*     */         
/* 108 */         .method_46434(this.field_22789 / 2 - 30, this.field_22790 - 182 - 21, 60, 20).method_46431());
/* 109 */     if (!AxiomClient.hasPermission(AxiomPermission.PLAYER_GAMEMODE_SPECTATOR)) {
/* 110 */       spectatorWidget.field_22763 = false;
/*     */     }
/* 112 */     class_4185 adventureWidget = (class_4185)method_37063((class_364)class_4185.method_46430((class_2561)class_2561.method_43471("selectWorld.gameMode.adventure"), button -> ServerIntegration.changeGameMode(class_1934.field_9216))
/*     */         
/* 114 */         .method_46434(this.field_22789 / 2 + 31, this.field_22790 - 182 - 21, 60, 20).method_46431());
/* 115 */     if (!AxiomClient.hasPermission(AxiomPermission.PLAYER_GAMEMODE_ADVENTURE)) {
/* 116 */       adventureWidget.field_22763 = false;
/*     */     }
/* 118 */     this.mainWidgets.add(survivalWidget);
/* 119 */     this.mainWidgets.add(spectatorWidget);
/* 120 */     this.mainWidgets.add(adventureWidget);
/*     */     
/* 122 */     this.mainWidgets.add((class_339)method_37063((class_364)class_4185.method_46430((class_2561)class_2561.method_43471("axiom.contextmenu.edit_block_attributes"), button -> {
/*     */               ContextMenuManager.getInstance().close();
/*     */               class_310.method_1551().method_1507(new EditBlockAttributesScreen());
/* 125 */             }).method_46434(this.field_22789 / 2 - 91, this.field_22790 - 182 - 42, 182, 20).method_46431()));
/*     */     
/* 127 */     class_4185 createDisplayEntityWidget = (class_4185)method_37063((class_364)class_4185.method_46430((class_2561)class_2561.method_43471("axiom.contextmenu.create_display_entity"), button -> {
/*     */             ContextMenuManager.getInstance().close();
/*     */ 
/*     */             
/*     */             class_310.method_1551().method_1507(new CreateDisplayEntityScreen(null, (), false));
/* 132 */           }).method_46434(this.field_22789 / 2 - 91, this.field_22790 - 182 - 63, 182, 20).method_46431());
/* 133 */     if (!ClientEvents.serverSupportsProtocol(SupportedProtocol.CREATE_ENTITY)) {
/* 134 */       createDisplayEntityWidget.field_22763 = false;
/*     */     }
/* 136 */     this.mainWidgets.add(createDisplayEntityWidget);
/*     */     
/* 138 */     if (ClientEvents.updateMessage != null) {
/* 139 */       this.mainWidgets.add((class_339)method_37063(
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */             
/* 145 */             (class_364)(this.updateButton = class_4185.method_46430((class_2561)class_2561.method_43470("Axiom Update Available!"), button -> { try { class_156.method_668().method_673(new URI("https://axiom.moulberry.com/download")); } catch (Exception exception) {} ClientEvents.updateMessage = null; Axiom.configuration.internal.nextUpdateNag = System.currentTimeMillis() + ChronoUnit.DAYS.getDuration().getSeconds() * 3000L; }).method_46434(this.field_22789 / 2 - 91, this.field_22790 - 182 - 84, 182, 20).method_46431())));
/*     */     }
/*     */ 
/*     */     
/* 149 */     int hotbarPageX = this.field_22789 / 2 + 91 + 5;
/* 150 */     if ((class_310.method_1551()).field_1724 != null && (class_310.method_1551()).field_1724.method_6068() == class_1306.field_6182) {
/* 151 */       hotbarPageX = this.field_22789 / 2 - 91 - 5 - 26;
/*     */     }
/* 153 */     class_4185 selectedHotbarPageUpButton = (class_4185)method_37063((class_364)class_4185.method_46430((class_2561)class_2561.method_43470("⬆"), button -> this.selectedHotbarIndex = (this.selectedHotbarIndex / 9 + 1) * 9)
/*     */         
/* 155 */         .method_46434(hotbarPageX, this.field_22790 - 182 + 14, 12, 12).method_46431());
/* 156 */     if (!AxiomClient.hasPermission(AxiomPermission.PLAYER_HOTBAR)) {
/* 157 */       selectedHotbarPageUpButton.field_22763 = false;
/*     */     }
/* 159 */     this.mainWidgets.add(selectedHotbarPageUpButton);
/* 160 */     this
/*     */       
/* 162 */       .selectedHotbarPageDownButton = (class_339)class_4185.method_46430((class_2561)class_2561.method_43470("⬇"), button -> this.selectedHotbarIndex = Math.max(0, this.selectedHotbarIndex / 9 - 1) * 9).method_46434(hotbarPageX + 14, this.field_22790 - 182 + 14, 12, 12).method_46431();
/* 163 */     if (!AxiomClient.hasPermission(AxiomPermission.PLAYER_HOTBAR)) {
/* 164 */       this.selectedHotbarPageDownButton.field_22763 = false;
/*     */     }
/* 166 */     this.mainWidgets.add((class_339)method_37063((class_364)this.selectedHotbarPageDownButton));
/*     */     
/* 168 */     float momentum = Axiom.configuration.movement.flightMomentum;
/* 169 */     this.optionsWidgets.add((class_339)method_37063((class_364)new class_357(this.field_22789 / 2 - 91, this.field_22790 - 22, 182, 20, 
/* 170 */             (class_2561)class_2561.method_43469("axiom.contextmenu.flight_momentum", new Object[] { Float.valueOf(momentum) }), (momentum / 100.0F))
/*     */           {
/*     */             protected void method_25346() {
/* 173 */               float momentum = Axiom.configuration.movement.flightMomentum;
/* 174 */               method_25355((class_2561)class_2561.method_43469("axiom.contextmenu.flight_momentum", new Object[] { Float.valueOf(momentum) }));
/*     */             }
/*     */ 
/*     */             
/*     */             protected void method_25344() {
/* 179 */               Axiom.configuration.movement.flightMomentum = (int)(class_3532.method_15350(this.field_22753, 0.0D, 1.0D) * 100.0D);
/*     */             }
/*     */           }));
/*     */     
/* 183 */     this.optionsWidgets.add((class_339)method_37063((class_364)class_5676.method_32606(v -> ((Boolean)v).booleanValue() ? (class_2561)class_2561.method_43471("axiom.contextmenu.flight_direction.camera") : (class_2561)class_2561.method_43471("axiom.contextmenu.flight_direction.horizontal"))
/*     */           
/* 185 */           .method_32624(new Object[] { Boolean.valueOf(true), Boolean.valueOf(false)
/* 186 */             }).method_32619(Boolean.valueOf((Axiom.configuration.movement.flightDirection == FlightDirection.CAMERA)))
/* 187 */           .method_32617(this.field_22789 / 2 - 91, this.field_22790 - 44, 182, 20, (class_2561)class_2561.method_43471("axiom.contextmenu.flight_direction"), (button, value) -> {
/*     */               if (((Boolean)value).booleanValue()) {
/*     */                 Axiom.configuration.movement.flightDirection = FlightDirection.CAMERA;
/*     */               } else {
/*     */                 Axiom.configuration.movement.flightDirection = FlightDirection.HORIZONTAL;
/*     */               } 
/*     */             })));
/*     */ 
/*     */     
/* 196 */     boolean typeReplace = Axiom.configuration.capabilities.typeReplace;
/* 197 */     class_5250 class_52501 = class_2561.method_43471("axiom.contextmenu.type_replace");
/* 198 */     this.optionsWidgets.add((class_339)method_37063((class_364)class_5676.method_32613(typeReplace).method_32617(this.field_22789 / 2 - 91, this.field_22790 - 66, 182, 20, (class_2561)class_52501, (button, bool) -> Axiom.configuration.capabilities.typeReplace = bool.booleanValue())));
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 204 */     float minBrightness = Axiom.configuration.visuals.minBrightness;
/* 205 */     this.optionsWidgets.add((class_339)method_37063((class_364)new class_357(this.field_22789 / 2 - 91, this.field_22790 - 88, 182, 20, 
/* 206 */             (class_2561)class_2561.method_43469("axiom.contextmenu.min_brightness", new Object[] { Float.valueOf(minBrightness) }), (minBrightness / 100.0F))
/*     */           {
/*     */             protected void method_25346() {
/* 209 */               float minBrightness = Axiom.configuration.visuals.minBrightness;
/* 210 */               method_25355((class_2561)class_2561.method_43469("axiom.contextmenu.min_brightness", new Object[] { Float.valueOf(minBrightness) }));
/*     */             }
/*     */ 
/*     */             
/*     */             protected void method_25344() {
/* 215 */               Axiom.configuration.visuals.minBrightness = (int)(class_3532.method_15350(this.field_22753, 0.0D, 1.0D) * 100.0D);
/*     */             }
/*     */           }));
/*     */     
/* 219 */     float liquidOpacity = Axiom.configuration.visuals.liquidOpacity;
/* 220 */     this.optionsWidgets.add((class_339)method_37063((class_364)new class_357(this.field_22789 / 2 - 91, this.field_22790 - 110, 182, 20, 
/* 221 */             (class_2561)class_2561.method_43469("axiom.contextmenu.liquid_opacity", new Object[] { Float.valueOf(liquidOpacity) }), (liquidOpacity / 100.0F))
/*     */           {
/*     */             protected void method_25346() {
/* 224 */               float liquidOpacity = Axiom.configuration.visuals.liquidOpacity;
/* 225 */               method_25355((class_2561)class_2561.method_43469("axiom.contextmenu.liquid_opacity", new Object[] { Float.valueOf(liquidOpacity) }));
/*     */             }
/*     */ 
/*     */             
/*     */             protected void method_25344() {
/* 230 */               Axiom.configuration.visuals.liquidOpacity = (int)(class_3532.method_15350(this.field_22753, 0.0D, 1.0D) * 100.0D);
/*     */             }
/*     */           }));
/*     */     
/* 234 */     boolean keypressOverlay = Axiom.configuration.visuals.keypressOverlay;
/* 235 */     class_5250 class_52502 = class_2561.method_43471("axiom.editorui.mainmenu.view.show_key_presses");
/* 236 */     this.optionsWidgets.add((class_339)method_37063((class_364)class_5676.method_32613(keypressOverlay).method_32617(this.field_22789 / 2 - 91, this.field_22790 - 132, 182, 20, (class_2561)class_52502, (button, bool) -> Axiom.configuration.visuals.keypressOverlay = bool.booleanValue())));
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 242 */     float infiniteReachLimit = Axiom.configuration.capabilities.infiniteReachLimit;
/* 243 */     if (infiniteReachLimit < 5.0F) {
/* 244 */       infiniteReachLimit = 1.0F;
/*     */     } else {
/* 246 */       infiniteReachLimit = (infiniteReachLimit - 5.0F) / 96.0F;
/*     */     } 
/* 248 */     this.optionsWidgets.add((class_339)method_37063((class_364)new class_357(this.field_22789 / 2 - 91, this.field_22790 - 154, 182, 20, class_5244.field_39003, infiniteReachLimit)
/*     */           {
/*     */ 
/*     */ 
/*     */ 
/*     */             
/*     */             protected void method_25346()
/*     */             {
/* 256 */               int infiniteReachLimit = Axiom.configuration.capabilities.infiniteReachLimit;
/* 257 */               if (infiniteReachLimit < 0) {
/* 258 */                 method_25355((class_2561)class_2561.method_43471("axiom.contextmenu.infinite_reach_limit_none"));
/*     */               } else {
/* 260 */                 method_25355((class_2561)class_2561.method_43469("axiom.contextmenu.infinite_reach_limit", new Object[] { Integer.valueOf(infiniteReachLimit) }));
/*     */               } 
/*     */             }
/*     */ 
/*     */             
/*     */             protected void method_25344() {
/* 266 */               int value = (int)(this.field_22753 * 96.0D + 5.0D);
/* 267 */               if (value < 5) value = 5; 
/* 268 */               if (value > 100) {
/* 269 */                 Axiom.configuration.capabilities.infiniteReachLimit = -1;
/*     */               } else {
/* 271 */                 Axiom.configuration.capabilities.infiniteReachLimit = value;
/*     */               } 
/*     */             }
/*     */           }));
/*     */     
/* 276 */     boolean showKeyHints = Axiom.configuration.visuals.showKeyHints;
/* 277 */     class_5250 class_52503 = class_2561.method_43471("axiom.contextmenu.show_key_hints");
/* 278 */     this.optionsWidgets.add((class_339)method_37063((class_364)class_5676.method_32613(showKeyHints).method_32617(this.field_22789 / 2 - 91, this.field_22790 - 176, 182, 20, (class_2561)class_52503, (button, bool) -> Axiom.configuration.visuals.showKeyHints = bool.booleanValue())));
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 284 */     boolean showDisplayEntities = Axiom.configuration.entityManipulation.showDisplayEntities;
/* 285 */     class_5250 class_52504 = class_2561.method_43471("axiom.contextmenu.show_display_entity_gizmos");
/* 286 */     this.optionsWidgets.add((class_339)method_37063((class_364)class_5676.method_32613(showDisplayEntities).method_32617(this.field_22789 / 2 - 91, this.field_22790 - 198, 182, 20, (class_2561)class_52504, (button, bool) -> Axiom.configuration.entityManipulation.showDisplayEntities = bool.booleanValue())));
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 292 */     boolean showMarkerEntities = Axiom.configuration.entityManipulation.showMarkerEntities;
/* 293 */     class_5250 class_52505 = class_2561.method_43471("axiom.contextmenu.show_marker_entity_gizmos");
/* 294 */     this.optionsWidgets.add((class_339)method_37063((class_364)class_5676.method_32613(showMarkerEntities).method_32617(this.field_22789 / 2 - 91, this.field_22790 - 220, 182, 20, (class_2561)class_52505, (button, bool) -> Axiom.configuration.entityManipulation.showMarkerEntities = bool.booleanValue())));
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 300 */     this.mainWidgets.forEach(widget -> widget.field_22764 = !this.optionsOpen);
/* 301 */     this.optionsWidgets.forEach(widget -> widget.field_22764 = this.optionsOpen);
/*     */   }
/*     */ 
/*     */   
/*     */   public void method_25419() {
/* 306 */     HotbarManager.setActiveHotbarIndex(this.selectedHotbarIndex);
/*     */     
/* 308 */     if (!this.grabbedItemStack.method_7960()) {
/* 309 */       if (this.grabbedFrom == 1000) {
/* 310 */         if (this.field_22787 != null && this.field_22787.field_1724 != null) {
/* 311 */           this.field_22787.field_1724.method_5673(class_1304.field_6171, this.grabbedItemStack);
/*     */         }
/* 313 */       } else if (this.grabbedFrom >= 0) {
/* 314 */         HotbarManager.setItemStack(this.grabbedFrom / 9 + this.selectedHotbarIndex / 9 * 9, this.grabbedFrom % 9, this.grabbedItemStack);
/*     */       } 
/*     */     }
/*     */     
/* 318 */     class_746 player = (class_310.method_1551()).field_1724;
/* 319 */     if (player != null) {
/* 320 */       HotbarManager.trySave(player, false);
/*     */     }
/*     */   }
/*     */   
/*     */   public void slotSelected(int index) {
/* 325 */     if (AxiomClient.hasPermission(AxiomPermission.PLAYER_HOTBAR)) {
/* 326 */       this.selectedHotbarIndex = this.selectedHotbarIndex / 9 * 9 + index;
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   public void method_25420(class_332 guiGraphics, int i, int j, float f) {}
/*     */ 
/*     */   
/*     */   public void method_25394(class_332 guiGraphics, int mouseX, int mouseY, float f) {
/*     */     int mainX, offX;
/*     */     float flyAmount;
/*     */     String textDisplay;
/* 338 */     super.method_25394(guiGraphics, mouseX, mouseY, f);
/*     */     
/* 340 */     if (this.selectedHotbarPageDownButton != null) {
/* 341 */       this.selectedHotbarPageDownButton.field_22763 = (this.selectedHotbarIndex >= 9);
/*     */     }
/*     */     
/* 344 */     if (this.lastMouseX != mouseX || this.lastMouseY != mouseY) {
/* 345 */       this.lastMouseX = mouseX;
/* 346 */       this.lastMouseY = mouseY;
/* 347 */       this.lastMouseMoveTime = System.currentTimeMillis();
/* 348 */       this.preventHover = false;
/*     */     } 
/*     */     
/* 351 */     if (this.field_22787 == null)
/* 352 */       return;  class_746 class_746 = this.field_22787.field_1724;
/* 353 */     if (class_746 == null)
/*     */       return; 
/* 355 */     List<class_2561> tooltipToRender = null;
/*     */     
/* 357 */     AxiomRenderer.setShaderColour(1.0F, 1.0F, 1.0F, 1.0F);
/*     */     
/* 359 */     class_1306 humanoidArm = class_746.method_6068();
/*     */     
/* 361 */     int centerX = this.field_22789 / 2;
/*     */     
/* 363 */     if (humanoidArm == class_1306.field_6182) {
/* 364 */       mainX = centerX - 109;
/* 365 */       offX = centerX + 109;
/*     */     } else {
/* 367 */       mainX = centerX + 109;
/* 368 */       offX = centerX - 109;
/*     */     } 
/*     */ 
/*     */     
/* 372 */     int flySpeedControlLeft = mainX - 8;
/* 373 */     int flySpeedControlTop = this.field_22790 - 138;
/*     */     
/* 375 */     boolean canAdjustSpeed = AxiomClient.hasPermission(AxiomPermission.PLAYER_SPEED);
/*     */     
/* 377 */     boolean flySpeedHoveredX = (canAdjustSpeed && mouseX >= flySpeedControlLeft && mouseX <= flySpeedControlLeft + 16);
/* 378 */     boolean increaseHovered = (flySpeedHoveredX && mouseY >= flySpeedControlTop && mouseY <= flySpeedControlTop + 14);
/* 379 */     boolean decreaseHovered = (flySpeedHoveredX && mouseY >= flySpeedControlTop + 78 && mouseY <= flySpeedControlTop + 78 + 14);
/*     */ 
/*     */     
/* 382 */     class_1656 abilities = class_746.method_31549();
/* 383 */     if (canAdjustSpeed) {
/* 384 */       if (increaseHovered && this.clickedElementType == 1 && System.currentTimeMillis() - this.clickedElementTime > 300L) {
/* 385 */         if (abilities.method_7252() < 0.5F) {
/* 386 */           ServerIntegration.changeFlySpeed(Math.min(0.5F, abilities.method_7252() + ((this.clickedButton == 1) ? 0.005F : 5.0E-4F)));
/*     */         }
/* 388 */       } else if (decreaseHovered && this.clickedElementType == 2 && System.currentTimeMillis() - this.clickedElementTime > 300L) {
/* 389 */         if (abilities.method_7252() > 0.05F) {
/* 390 */           ServerIntegration.changeFlySpeed(Math.max(0.05F, abilities.method_7252() - ((this.clickedButton == 1) ? 0.005F : 5.0E-4F)));
/*     */         }
/* 392 */       } else if (this.clickedElementType == 3) {
/* 393 */         float mouseYF = (float)this.field_22787.field_1729.method_1604() * this.field_22787.method_22683().method_4502() / this.field_22787.method_22683().method_4507();
/*     */         
/* 395 */         float barAmount = ((flySpeedControlTop + 78) - mouseYF) / 64.0F;
/* 396 */         barAmount = Math.max(0.0F, Math.min(1.0F, barAmount));
/*     */         
/* 398 */         float flyingSpeed = 1.0F + 8.99F * barAmount * barAmount;
/* 399 */         ServerIntegration.changeFlySpeed(flyingSpeed * 0.05F);
/*     */       } 
/*     */     }
/*     */ 
/*     */     
/* 404 */     float flySpeed = abilities.method_7252() / 0.05F;
/*     */     
/* 406 */     if (flySpeed <= 1.0F) {
/* 407 */       flyAmount = 0.0F;
/*     */     } else {
/* 409 */       flyAmount = (float)Math.sqrt(((flySpeed - 1.0F) / 8.99F));
/* 410 */       if (flyAmount > 1.0F) flyAmount = 1.0F;
/*     */     
/*     */     } 
/*     */ 
/*     */     
/* 415 */     if (flySpeed > 9.99999D && flySpeed < 10.00001D) {
/* 416 */       textDisplay = "999%";
/*     */     } else {
/* 418 */       textDisplay = "" + Math.round(flySpeed * 100.0F) + "%";
/*     */     } 
/* 420 */     guiGraphics.method_25303(this.field_22787.field_1772, textDisplay, flySpeedControlLeft + 9 - this.field_22787.field_1772.method_1727(textDisplay) / 2, flySpeedControlTop - 10, -1);
/*     */ 
/*     */     
/* 423 */     RenderSystem.enableBlend();
/* 424 */     RenderSystem.defaultBlendFunc();
/*     */ 
/*     */ 
/*     */     
/* 428 */     int increaseOffset = (this.clickedElementType == 3) ? 0 : ((flyAmount >= 0.99999D) ? 16 : (increaseHovered ? 32 : 0));
/* 429 */     VersionUtilsClient.blit256(guiGraphics, HOTBAR_SWAPPER_LOCATION, flySpeedControlLeft, flySpeedControlTop, increaseOffset, 164, 16, 14);
/*     */ 
/*     */     
/* 432 */     int decreaseOffset = (this.clickedElementType == 3) ? 16 : ((flyAmount <= 1.0E-5D) ? 0 : (decreaseHovered ? 32 : 16));
/* 433 */     VersionUtilsClient.blit256(guiGraphics, HOTBAR_SWAPPER_LOCATION, flySpeedControlLeft, flySpeedControlTop + 78, decreaseOffset, 242, 16, 14);
/*     */ 
/*     */     
/* 436 */     int flyAmountI = 64 - (int)Math.floor((flyAmount * 64.0F));
/* 437 */     VersionUtilsClient.blit256(guiGraphics, HOTBAR_SWAPPER_LOCATION, flySpeedControlLeft, flySpeedControlTop + 14, 0, 177, 16, flyAmountI);
/* 438 */     VersionUtilsClient.blit256(guiGraphics, HOTBAR_SWAPPER_LOCATION, flySpeedControlLeft, flySpeedControlTop + 14 + flyAmountI, 16, 177 + flyAmountI, 16, 64 - flyAmountI);
/*     */     
/* 440 */     if (!canAdjustSpeed) {
/* 441 */       guiGraphics.method_25294(flySpeedControlLeft, flySpeedControlTop, flySpeedControlLeft + 16, flySpeedControlTop + 92, -1442840576);
/*     */     }
/*     */ 
/*     */     
/* 445 */     RenderSystem.enableBlend();
/* 446 */     RenderSystem.defaultBlendFunc();
/*     */ 
/*     */ 
/*     */     
/* 450 */     boolean toolboxHovered = (mouseX >= mainX - 10 && mouseX <= mainX + 10 && mouseY >= this.field_22790 - 44 && mouseY <= this.field_22790 - 24);
/* 451 */     VersionUtilsClient.blit256(guiGraphics, HOTBAR_SWAPPER_LOCATION, mainX - 10, this.field_22790 - 44, this.optionsOpen ? 236 : 216, toolboxHovered ? 20 : 0, 20, 20);
/* 452 */     VersionUtilsClient.blit256(guiGraphics, HOTBAR_SWAPPER_LOCATION, mainX - 8, this.field_22790 - 42, 0, 104, 16, 16);
/*     */ 
/*     */     
/* 455 */     int index = 0;
/* 456 */     for (Capability capability : Capability.values()) {
/* 457 */       boolean hovered = (mouseX >= offX - 10 && mouseX <= offX + 10 && mouseY >= this.field_22790 - 44 - 22 * index && mouseY <= this.field_22790 - 24 - 22 * index);
/* 458 */       boolean active = capability.isEnabled();
/*     */       
/* 460 */       if (this.hoveredCapability == index) {
/* 461 */         if (!hovered || this.preventHover) {
/* 462 */           this.hoveredCapability = -1;
/* 463 */         } else if (!capability.allowedByServer()) {
/* 464 */           tooltipToRender = List.of(class_2561.method_43470("This capability has been disabled by the server").method_27692(class_124.field_1061));
/*     */         } else {
/* 466 */           tooltipToRender = List.of(capability.title, capability.description);
/*     */         } 
/* 468 */       } else if (hovered && System.currentTimeMillis() - this.lastMouseMoveTime > 300L && !this.preventHover) {
/* 469 */         this.hoveredCapability = index;
/*     */       } 
/*     */       
/* 472 */       VersionUtilsClient.blit256(guiGraphics, HOTBAR_SWAPPER_LOCATION, offX - 10, this.field_22790 - 44 - 22 * index, active ? 236 : 216, hovered ? 20 : 0, 20, 20);
/* 473 */       VersionUtilsClient.blit256(guiGraphics, HOTBAR_SWAPPER_LOCATION, offX - 8, this.field_22790 - 42 - 22 * index, 16 * index, active ? 24 : 40, 16, 16);
/*     */       
/* 475 */       index++;
/*     */     } 
/*     */     
/* 478 */     if (!this.optionsOpen) {
/*     */ 
/*     */       
/* 481 */       guiGraphics.method_51448().method_22903();
/* 482 */       guiGraphics.method_51448().method_46416(0.0F, 0.0F, -90.0F);
/*     */       
/* 484 */       VersionUtilsClient.blit256(guiGraphics, HOTBAR_SWAPPER_LOCATION, centerX - 91, this.field_22790 - 182, 74, 74, 182, 182);
/*     */       
/* 486 */       guiGraphics.method_51448().method_22909();
/*     */ 
/*     */ 
/*     */       
/* 490 */       VersionUtilsClient.blit256(guiGraphics, HOTBAR_SWAPPER_LOCATION, centerX - 91 - 1, this.field_22790 - 22 - 1 - 20 * this.selectedHotbarIndex % 9, 0, 0, 184, 24);
/*     */       
/* 492 */       if (!AxiomClient.hasPermission(AxiomPermission.PLAYER_HOTBAR)) {
/* 493 */         guiGraphics.method_25294(centerX - 91, this.field_22790 - 182, centerX + 91, this.field_22790 - 23, -1442840576);
/*     */       }
/*     */     } 
/*     */ 
/*     */     
/* 498 */     String pageString = "Page " + this.selectedHotbarIndex / 9 + 1;
/* 499 */     if (humanoidArm == class_1306.field_6182) {
/* 500 */       int pageStringWidth = this.field_22787.field_1772.method_1727(pageString);
/* 501 */       guiGraphics.method_25303(this.field_22787.field_1772, pageString, this.field_22789 / 2 - 91 - 2 - pageStringWidth, this.field_22790 - 182 + 4, -1);
/*     */     } else {
/*     */       
/* 504 */       guiGraphics.method_25303(this.field_22787.field_1772, pageString, this.field_22789 / 2 + 91 + 2, this.field_22790 - 182 + 4, -1);
/*     */     } 
/*     */ 
/*     */ 
/*     */     
/* 509 */     if (!this.grabbedItemStack.method_7960() && mouseX >= mainX - 11 && mouseX <= mainX + 13 && mouseY >= this.field_22790 - 22 && mouseY <= this.field_22790) {
/*     */       
/* 511 */       VersionUtilsClient.blit256(guiGraphics, HOTBAR_SWAPPER_LOCATION, mainX - 11, this.field_22790 - 22, 22, 142, 22, 22);
/*     */     } else {
/* 513 */       VersionUtilsClient.blit256(guiGraphics, HOTBAR_SWAPPER_LOCATION, mainX - 11, this.field_22790 - 22, 0, 142, 22, 22);
/*     */     } 
/*     */ 
/*     */     
/* 517 */     class_1799 offHandItem = class_746.method_6079();
/* 518 */     if (humanoidArm == class_1306.field_6182) {
/*     */       
/* 520 */       VersionUtilsClient.genericBlitSprite(guiGraphics, Dummy.GUI_TEXTURED, HOTBAR_OFFHAND_LEFT_SPRITE, offX - 11, this.field_22790 - 23, 29, 24);
/*     */     
/*     */     }
/*     */     else {
/*     */ 
/*     */       
/* 526 */       VersionUtilsClient.genericBlitSprite(guiGraphics, Dummy.GUI_TEXTURED, HOTBAR_OFFHAND_RIGHT_SPRITE, offX - 18, this.field_22790 - 23, 29, 24);
/*     */     } 
/*     */ 
/*     */ 
/*     */     
/* 531 */     if (this.grabbedItemStack.method_7960() || this.grabbedFrom != 1000) {
/* 532 */       renderSlot(guiGraphics, offX - 8, this.field_22790 - 19, (class_1657)class_746, offHandItem, 0);
/*     */     }
/* 534 */     if (mouseX >= offX - 8 && mouseX <= offX + 8 && mouseY >= this.field_22790 - 19 && mouseY <= this.field_22790 - 3 && (
/* 535 */       !this.grabbedItemStack.method_7960() || !offHandItem.method_7960())) {
/* 536 */       renderSlotHover(guiGraphics, offX - 8, this.field_22790 - 19);
/*     */     }
/*     */     
/* 539 */     if (!this.optionsOpen) {
/* 540 */       int hoveredHotbar = Math.floorDiv(this.field_22790 - mouseY, 20);
/* 541 */       int hoveredSlot = Math.floorDiv(mouseX - centerX - 90, 20);
/* 542 */       if (!AxiomClient.hasPermission(AxiomPermission.PLAYER_HOTBAR) && hoveredHotbar != this.selectedHotbarIndex % 9) {
/* 543 */         hoveredHotbar = -1;
/*     */       }
/* 545 */       for (int hotbar = 8; hotbar >= 0; hotbar--) {
/* 546 */         for (int item = 0; item < 9; item++) {
/* 547 */           int x = centerX - 90 + item * 20 + 2;
/* 548 */           int y = this.field_22790 - 16 - 3 - 20 * hotbar;
/*     */           
/* 550 */           class_1799 itemStack = HotbarManager.getItemStack(hotbar + this.selectedHotbarIndex / 9 * 9, item);
/*     */           
/* 552 */           if (this.grabbedItemStack.method_7960() || this.grabbedFrom != hotbar * 9 + item) {
/* 553 */             renderSlot(guiGraphics, x, y, (class_1657)class_746, itemStack, 0);
/*     */           }
/*     */           
/* 556 */           if (hotbar == hoveredHotbar && item == hoveredSlot && (!this.grabbedItemStack.method_7960() || !itemStack.method_7960())) {
/* 557 */             renderSlotHover(guiGraphics, x, y);
/*     */           }
/*     */         } 
/*     */       } 
/*     */     } 
/*     */     
/* 563 */     if (!this.grabbedItemStack.method_7960()) {
/* 564 */       renderSlot(guiGraphics, mouseX - 8, mouseY - 8, (class_1657)class_746, this.grabbedItemStack, 500);
/*     */     }
/*     */     
/* 567 */     if (mouseX >= mainX - 11 && mouseX <= mainX + 13 && mouseY >= this.field_22790 - 22 && mouseY <= this.field_22790)
/*     */     {
/* 569 */       tooltipToRender = List.of(class_2561.method_43471("inventory.binSlot"));
/*     */     }
/*     */     
/* 572 */     if (tooltipToRender != null) {
/* 573 */       List<class_5481> sequences = new ArrayList<>();
/* 574 */       for (class_2561 text : tooltipToRender) {
/* 575 */         sequences.addAll(this.field_22787.field_1772.method_1728((class_5348)text, Math.max(this.field_22789 / 2, 200)));
/*     */       }
/* 577 */       guiGraphics.method_51447(this.field_22793, sequences, mouseX, mouseY);
/* 578 */     } else if (ClientEvents.updateMessage != null && this.updateButton != null && this.updateButton.method_49606()) {
/* 579 */       List<class_5481> sequences = new ArrayList<>();
/* 580 */       for (String text : ClientEvents.updateMessage.split("\n")) {
/* 581 */         sequences.addAll(this.field_22787.field_1772.method_1728((class_5348)class_2561.method_43470(text), Math.max(this.field_22789 / 2, 200)));
/*     */       }
/* 583 */       guiGraphics.method_51447(this.field_22793, sequences, mouseX, mouseY);
/*     */     } 
/*     */ 
/*     */     
/* 587 */     RenderSystem.disableBlend();
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean method_25402(double mouseX, double mouseY, int mouseButton) {
/*     */     int mainX, offX;
/* 593 */     this.clickedElementType = 0;
/* 594 */     this.clickedElementTime = System.currentTimeMillis();
/* 595 */     this.clickedButton = mouseButton;
/* 596 */     if (mouseButton == 0) this.preventHover = true;
/*     */     
/* 598 */     if (this.field_22787 == null) return false; 
/* 599 */     class_746 class_746 = this.field_22787.field_1724;
/* 600 */     if (class_746 == null) return false;
/*     */     
/* 602 */     int centerX = this.field_22789 / 2;
/*     */     
/* 604 */     if (class_746.method_6068() == class_1306.field_6182) {
/* 605 */       mainX = centerX - 109;
/* 606 */       offX = centerX + 109;
/*     */     } else {
/* 608 */       mainX = centerX + 109;
/* 609 */       offX = centerX - 109;
/*     */     } 
/*     */ 
/*     */     
/* 613 */     int flySpeedControlLeft = mainX - 8;
/* 614 */     int flySpeedControlTop = this.field_22790 - 138;
/*     */     
/* 616 */     if (AxiomClient.hasPermission(AxiomPermission.PLAYER_SPEED) && 
/* 617 */       mouseX >= flySpeedControlLeft && mouseX <= (flySpeedControlLeft + 16)) {
/* 618 */       class_1656 abilities = (class_310.method_1551()).field_1724.method_31549();
/* 619 */       float amount = (mouseButton == 1) ? 0.05F : 0.005F;
/* 620 */       if ((int)mouseY >= flySpeedControlTop && (int)mouseY <= flySpeedControlTop + 14) {
/* 621 */         if (abilities.method_7252() < 0.5F) {
/* 622 */           class_310.method_1551().method_1483().method_4873((class_1113)class_1109.method_47978((class_6880)class_3417.field_15015, 1.0F));
/* 623 */           ServerIntegration.changeFlySpeed(Math.min(0.5F, Math.round(abilities.method_7252() / amount + 1.0F) * amount));
/*     */         } 
/* 625 */         this.clickedElementType = 1;
/* 626 */         return true;
/*     */       } 
/* 628 */       if ((int)mouseY >= flySpeedControlTop + 78 && (int)mouseY <= flySpeedControlTop + 78 + 14) {
/* 629 */         if (abilities.method_7252() > 0.05F) {
/* 630 */           class_310.method_1551().method_1483().method_4873((class_1113)class_1109.method_47978((class_6880)class_3417.field_15015, 1.0F));
/* 631 */           ServerIntegration.changeFlySpeed(Math.max(0.05F, Math.round(abilities.method_7252() / amount - 1.0F) * amount));
/*     */         } 
/* 633 */         this.clickedElementType = 2;
/* 634 */         return true;
/*     */       } 
/* 636 */       if (mouseY > (flySpeedControlTop + 14) && mouseY < (flySpeedControlTop + 78)) {
/* 637 */         this.clickedElementType = 3;
/* 638 */         return true;
/*     */       } 
/*     */     } 
/*     */ 
/*     */ 
/*     */     
/* 644 */     boolean toolboxHovered = (mouseX >= (mainX - 10) && mouseX <= (mainX + 10) && mouseY >= (this.field_22790 - 44) && mouseY <= (this.field_22790 - 24));
/* 645 */     if (toolboxHovered) {
/* 646 */       this.optionsOpen = !this.optionsOpen;
/*     */       
/* 648 */       this.mainWidgets.forEach(widget -> widget.field_22764 = !this.optionsOpen);
/* 649 */       this.optionsWidgets.forEach(widget -> widget.field_22764 = this.optionsOpen);
/*     */     } 
/*     */ 
/*     */     
/* 653 */     if (mouseButton == 0) {
/* 654 */       int index = 0;
/* 655 */       for (Capability capability : Capability.values()) {
/* 656 */         boolean hovered = (mouseX >= (offX - 10) && mouseX <= (offX + 10) && mouseY >= (this.field_22790 - 44 - 22 * index) && mouseY <= (this.field_22790 - 24 - 22 * index));
/*     */         
/* 658 */         if (hovered) {
/* 659 */           capability.toggle();
/* 660 */           class_310.method_1551().method_1483().method_4873((class_1113)class_1109.method_47978((class_6880)class_3417.field_15015, 1.0F));
/* 661 */           return true;
/*     */         } 
/*     */         
/* 664 */         index++;
/*     */       } 
/*     */     } 
/*     */ 
/*     */     
/* 669 */     if (mouseX >= (mainX - 11) && mouseX <= (mainX + 13) && mouseY >= (this.field_22790 - 22) && mouseY <= this.field_22790) {
/*     */       
/* 671 */       if (!this.grabbedItemStack.method_7960()) {
/* 672 */         if (this.grabbedFrom == 1000) {
/* 673 */           class_746.method_5673(class_1304.field_6171, class_1799.field_8037);
/* 674 */           (class_310.method_1551()).field_1761.method_2909(class_1799.field_8037, 45);
/* 675 */           ((class_1657)class_746).field_7498.method_7623();
/*     */         } else {
/* 677 */           HotbarManager.setItemStack(this.grabbedFrom / 9 + this.selectedHotbarIndex / 9 * 9, this.grabbedFrom % 9, class_1799.field_8037);
/*     */         } 
/* 679 */         this.grabbedFrom = -1;
/* 680 */         this.grabbedItemStack = class_1799.field_8037;
/* 681 */       } else if (class_437.method_25442()) {
/*     */         
/* 683 */         for (int i = 0; i < 9; i++) {
/* 684 */           class_746.method_31548().method_5447(i, class_1799.field_8037);
/* 685 */           (class_310.method_1551()).field_1761.method_2909(class_1799.field_8037, 36 + i);
/*     */         } 
/* 687 */         ((class_1657)class_746).field_7498.method_7623();
/*     */         
/* 689 */         HotbarManager.clearPage();
/* 690 */         this.selectedHotbarIndex = HotbarManager.getActiveHotbarIndex();
/*     */       } 
/* 692 */       return true;
/*     */     } 
/*     */ 
/*     */     
/* 696 */     if (mouseX >= (offX - 8) && mouseX <= (offX + 8) && mouseY >= (this.field_22790 - 19) && mouseY <= (this.field_22790 - 3)) {
/* 697 */       class_1799 oldItemStack = class_746.method_6079();
/*     */       
/* 699 */       if (!this.grabbedItemStack.method_7960()) {
/* 700 */         class_746.method_5673(class_1304.field_6171, this.grabbedItemStack);
/* 701 */         (class_310.method_1551()).field_1761.method_2909(this.grabbedItemStack, 45);
/*     */         
/* 703 */         if (this.grabbedFrom == 1000) {
/* 704 */           this.grabbedFrom = -1;
/* 705 */           this.grabbedItemStack = class_1799.field_8037;
/*     */         } else {
/* 707 */           this.grabbedItemStack = oldItemStack;
/*     */         } 
/* 709 */       } else if (!oldItemStack.method_7960()) {
/* 710 */         this.grabbedFrom = 1000;
/* 711 */         this.grabbedItemStack = oldItemStack;
/* 712 */         class_746.method_5673(class_1304.field_6171, class_1799.field_8037);
/* 713 */         (class_310.method_1551()).field_1761.method_2909(class_1799.field_8037, 45);
/*     */       } 
/*     */       
/* 716 */       ((class_1657)class_746).field_7498.method_7623();
/* 717 */       return true;
/*     */     } 
/*     */ 
/*     */     
/* 721 */     if (!this.optionsOpen) {
/* 722 */       int hoveredHotbar = Math.floorDiv(this.field_22790 - (int)mouseY, 20);
/* 723 */       int hoveredSlot = Math.floorDiv((int)mouseX - centerX - 90, 20);
/*     */       
/* 725 */       if ((AxiomClient.hasPermission(AxiomPermission.PLAYER_HOTBAR) || hoveredHotbar == this.selectedHotbarIndex % 9) && 
/* 726 */         hoveredHotbar >= 0 && hoveredHotbar <= 8 && hoveredSlot >= 0 && hoveredSlot <= 8) {
/* 727 */         class_1799 oldItemStack = HotbarManager.getItemStack(hoveredHotbar + this.selectedHotbarIndex / 9 * 9, hoveredSlot);
/*     */         
/* 729 */         if (!this.grabbedItemStack.method_7960()) {
/* 730 */           if (this.grabbedFrom == hoveredHotbar * 9 + hoveredSlot) {
/* 731 */             this.grabbedFrom = -1;
/* 732 */             HotbarManager.setItemStack(hoveredHotbar + this.selectedHotbarIndex / 9 * 9, hoveredSlot, this.grabbedItemStack);
/* 733 */             this.grabbedItemStack = class_1799.field_8037;
/*     */           } else {
/* 735 */             HotbarManager.setItemStack(hoveredHotbar + this.selectedHotbarIndex / 9 * 9, hoveredSlot, this.grabbedItemStack);
/* 736 */             this.grabbedItemStack = oldItemStack;
/*     */           } 
/* 738 */         } else if (!oldItemStack.method_7960()) {
/* 739 */           this.grabbedFrom = hoveredHotbar * 9 + hoveredSlot;
/* 740 */           this.grabbedItemStack = oldItemStack;
/* 741 */           HotbarManager.setItemStack(hoveredHotbar + this.selectedHotbarIndex / 9 * 9, hoveredSlot, class_1799.field_8037);
/*     */         } else {
/* 743 */           this.selectedHotbarIndex = this.selectedHotbarIndex / 9 * 9 + hoveredHotbar;
/*     */         } 
/*     */         
/* 746 */         return true;
/*     */       } 
/*     */     } 
/*     */ 
/*     */ 
/*     */     
/* 752 */     return super.method_25402(mouseX, mouseY, mouseButton);
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean method_25406(double d, double e, int i) {
/* 757 */     this.clickedElementType = -1;
/* 758 */     this.clickedButton = -1;
/* 759 */     this.mainWidgets.forEach(widget -> widget.method_25365(false));
/* 760 */     this.optionsWidgets.forEach(widget -> widget.method_25365(false));
/* 761 */     return super.method_25406(d, e, i);
/*     */   }
/*     */ 
/*     */   
/*     */   private void renderSlotHover(class_332 guiGraphics, int x, int y) {
/* 766 */     RenderSystem.disableDepthTest();
/* 767 */     RenderSystem.colorMask(true, true, true, false);
/*     */     
/* 769 */     guiGraphics.method_25294(x, y, x + 16, y + 16, -2130706433);
/*     */     
/* 771 */     RenderSystem.colorMask(true, true, true, true);
/* 772 */     RenderSystem.enableDepthTest();
/*     */   }
/*     */ 
/*     */   
/*     */   private void renderSlot(class_332 guiGraphics, int x, int y, class_1657 player, class_1799 itemStack, int offset) {
/* 777 */     if (itemStack.method_7960() || this.field_22787 == null) {
/*     */       return;
/*     */     }
/*     */ 
/*     */     
/* 782 */     if (offset != 0) {
/* 783 */       guiGraphics.method_51448().method_22903();
/* 784 */       guiGraphics.method_51448().method_46416(0.0F, 0.0F, offset);
/*     */     } 
/*     */ 
/*     */     
/* 788 */     guiGraphics.method_51423((class_1309)player, itemStack, x, y, offset);
/*     */     
/* 790 */     ShaderManager.enablePositionColorShader();
/*     */     
/* 792 */     guiGraphics.method_51431(this.field_22787.field_1772, itemStack, x, y);
/*     */ 
/*     */     
/* 795 */     if (offset != 0)
/* 796 */       guiGraphics.method_51448().method_22909(); 
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\screen\SwitchHotbarScreen.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */