/*     */ package com.moulberry.axiom.screen;
/*     */ import com.mojang.brigadier.exceptions.CommandSyntaxException;
/*     */ import com.moulberry.axiom.VersionUtilsNbt;
/*     */ import com.moulberry.axiom.marker.MarkerData;
/*     */ import com.moulberry.axiom.marker.MarkerEntityManipulator;
/*     */ import com.moulberry.axiom.packets.AxiomServerboundManipulateEntity;
/*     */ import com.moulberry.axiom.utils.BooleanWrapper;
/*     */ import com.moulberry.axiom.utils.NbtHelper;
/*     */ import java.util.List;
/*     */ import java.util.UUID;
/*     */ import net.minecraft.class_243;
/*     */ import net.minecraft.class_2487;
/*     */ import net.minecraft.class_2489;
/*     */ import net.minecraft.class_2499;
/*     */ import net.minecraft.class_2519;
/*     */ import net.minecraft.class_2520;
/*     */ import net.minecraft.class_2522;
/*     */ import net.minecraft.class_2561;
/*     */ import net.minecraft.class_2960;
/*     */ import net.minecraft.class_310;
/*     */ import net.minecraft.class_332;
/*     */ import net.minecraft.class_342;
/*     */ import net.minecraft.class_3532;
/*     */ import net.minecraft.class_364;
/*     */ import net.minecraft.class_4185;
/*     */ import net.minecraft.class_5250;
/*     */ import net.minecraft.class_5481;
/*     */ import net.minecraft.class_8016;
/*     */ 
/*     */ public class EditMarkerScreen extends class_437 {
/*  31 */   private static final class_2960 BACKGROUND = class_2960.method_60654("axiom:background");
/*     */   
/*     */   private int leftPos;
/*     */   
/*     */   private int topPos;
/*     */   private int menuWidth;
/*     */   private int menuHeight;
/*     */   private final UUID editingEntityUuid;
/*     */   private class_2487 data;
/*  40 */   private class_2487 hiddenData = new class_2487();
/*  41 */   private class_342 nameEditBox = null;
/*  42 */   private class_342[] regionEditBox = new class_342[6];
/*  43 */   private class_7529 dataEditBox = null;
/*  44 */   private CommandSyntaxException syntaxException = null;
/*     */   
/*     */   public EditMarkerScreen(UUID editingEntityUuid, class_2487 data) {
/*  47 */     super((class_2561)class_2561.method_43470("Marker Entity (" + String.valueOf(editingEntityUuid) + ")"));
/*  48 */     this.editingEntityUuid = editingEntityUuid;
/*  49 */     this.data = data;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean method_25421() {
/*  54 */     return false;
/*     */   }
/*     */ 
/*     */   
/*     */   protected void method_25426() {
/*  59 */     super.method_25426();
/*     */     
/*  61 */     method_37067();
/*  62 */     initMain();
/*     */   }
/*     */   
/*     */   private void initMain() {
/*  66 */     this.menuWidth = 320;
/*  67 */     this.menuHeight = 240;
/*  68 */     this.leftPos = (this.field_22789 - this.menuWidth) / 2;
/*  69 */     this.topPos = (this.field_22790 - this.menuHeight) / 2;
/*     */     
/*  71 */     int x = this.leftPos + 8;
/*  72 */     int y = this.topPos + 17;
/*     */     
/*  74 */     int itemWidth = 143;
/*     */     
/*  76 */     BooleanWrapper updatingTextBoxes = new BooleanWrapper(false);
/*     */     
/*  78 */     method_37063((class_364)new CreateDisplayEntityScreen.BasicStringWidget(x + 1, y + 1, 0, 0, 
/*  79 */           (class_2561)class_2561.method_43470("Name").method_27696(class_2583.field_24360.method_36139(4210752)), this.field_22793));
/*     */     
/*  81 */     y += 10;
/*     */     
/*  83 */     this.nameEditBox = new class_342(this.field_22793, x, y, itemWidth, 20, (class_2561)class_2561.method_43470("Name"));
/*  84 */     this.nameEditBox.method_1852(VersionUtilsNbt.helperCompoundTagGetStringOr(this.data, "name", ""));
/*  85 */     this.nameEditBox.method_1863(string -> {
/*     */           if (closeSanityCheck()) {
/*     */             return;
/*     */           }
/*     */           if (updatingTextBoxes.value)
/*     */             return; 
/*     */           updatingTextBoxes.value = true;
/*     */           if (string.isEmpty()) {
/*     */             if (this.data.method_10545("name"))
/*     */               this.data.method_10551("name"); 
/*     */           } else {
/*     */             this.data.method_10582("name", string);
/*     */           } 
/*     */           updateNbtField();
/*     */           updatingTextBoxes.value = false;
/*     */         });
/* 101 */     method_37063((class_364)this.nameEditBox);
/*     */     
/* 103 */     y += 22;
/*     */     
/* 105 */     method_37063((class_364)class_4185.method_46430((class_2561)class_2561.method_43470("Set Yaw"), button -> {
/*     */             if (closeSanityCheck())
/*     */               return; 
/*     */             if (updatingTextBoxes.value)
/*     */               return; 
/*     */             updatingTextBoxes.value = true;
/*     */             try {
/*     */               MarkerData markerData = MarkerEntityManipulator.getActiveMarkerData();
/*     */               class_243 delta = (class_310.method_1551()).field_1719.method_33571().method_1020(markerData.position());
/*     */               float yaw = class_3532.method_15393((float)(class_3532.method_15349(delta.field_1350, delta.field_1352) * 57.2957763671875D) - 90.0F);
/*     */               yaw = (Math.round(yaw / 15.0F) * 15);
/*     */               this.data.method_10548("yaw", yaw);
/*     */               updateNbtField();
/*     */             } finally {
/*     */               updatingTextBoxes.value = false;
/*     */             } 
/*     */             method_48267();
/* 122 */           }).method_46434(x, y, (itemWidth - 1) / 2, 20).method_46431());
/*     */     
/* 124 */     method_37063((class_364)class_4185.method_46430((class_2561)class_2561.method_43470("Set Pitch"), button -> {
/*     */             if (closeSanityCheck())
/*     */               return; 
/*     */             if (updatingTextBoxes.value)
/*     */               return; 
/*     */             updatingTextBoxes.value = true;
/*     */             try {
/*     */               MarkerData markerData = MarkerEntityManipulator.getActiveMarkerData();
/*     */               class_243 delta = (class_310.method_1551()).field_1719.method_33571().method_1020(markerData.position());
/*     */               double horz = Math.sqrt(delta.field_1352 * delta.field_1352 + delta.field_1350 * delta.field_1350);
/*     */               float pitch = class_3532.method_15393((float)-(class_3532.method_15349(delta.field_1351, horz) * 57.2957763671875D));
/*     */               pitch = (Math.round(pitch / 15.0F) * 15);
/*     */               this.data.method_10548("pitch", pitch);
/*     */               updateNbtField();
/*     */             } finally {
/*     */               updatingTextBoxes.value = false;
/*     */             } 
/*     */             method_48267();
/* 142 */           }).method_46434(x + itemWidth / 2 + 1, y, (itemWidth - 1) / 2, 20).method_46431());
/*     */     
/* 144 */     x = this.leftPos + 8 + itemWidth + 4;
/* 145 */     y = this.topPos + 17;
/* 146 */     itemWidth = 150;
/*     */     
/* 148 */     method_37063((class_364)new CreateDisplayEntityScreen.BasicStringWidget(x + 1, y + 1, 0, 0, 
/* 149 */           (class_2561)class_2561.method_43470("Box").method_27696(class_2583.field_24360.method_36139(4210752)), this.field_22793));
/*     */     
/* 151 */     y += 10;
/*     */     
/* 153 */     class_2499 min = NbtHelper.getList(this.data, "min", 6);
/* 154 */     class_2499 max = NbtHelper.getList(this.data, "max", 6);
/* 155 */     class_2499 minString = NbtHelper.getList(this.data, "min", 8);
/* 156 */     class_2499 maxString = NbtHelper.getList(this.data, "max", 8);
/*     */     
/* 158 */     for (int i = 0; i < 6; i++) {
/* 159 */       int finalI = i;
/* 160 */       String minOrMax = (i < 3) ? "min" : "max";
/* 161 */       int coordIndex = i % 3;
/*     */       
/* 163 */       if (i == 3) y += 22; 
/* 164 */       this.regionEditBox[i] = new class_342(this.field_22793, x + 50 * i % 3, y, 49, 20, (class_2561)class_2561.method_43470("Region"));
/*     */       
/* 166 */       if (i < 3) {
/* 167 */         if (min.size() == 3) {
/* 168 */           this.regionEditBox[i].method_1852(String.format("%.2f", new Object[] { Double.valueOf(VersionUtilsNbt.helperListTagGetDoubleOr(min, coordIndex, 0.0D)) }));
/* 169 */         } else if (minString.size() == 3) {
/* 170 */           this.regionEditBox[i].method_1852(VersionUtilsNbt.helperListTagGetStringOr(minString, coordIndex, ""));
/*     */         }
/*     */       
/* 173 */       } else if (max.size() == 3) {
/* 174 */         this.regionEditBox[i].method_1852(String.format("%.2f", new Object[] { Double.valueOf(VersionUtilsNbt.helperListTagGetDoubleOr(max, coordIndex, 0.0D)) }));
/* 175 */       } else if (maxString.size() == 3) {
/* 176 */         this.regionEditBox[i].method_1852(VersionUtilsNbt.helperListTagGetStringOr(maxString, coordIndex, ""));
/*     */       } 
/*     */ 
/*     */       
/* 180 */       this.regionEditBox[i].method_1863(string -> {
/*     */             try {
/*     */               if (closeSanityCheck()) {
/*     */                 return;
/*     */               }
/*     */               if (updatingTextBoxes.value) {
/*     */                 return;
/*     */               }
/*     */               updatingTextBoxes.value = true;
/*     */               string = string.trim();
/*     */               if (string.isEmpty()) {
/*     */                 boolean allEmpty = true;
/*     */                 for (int k = 0; k < 6; k++) {
/*     */                   if (k != finalI && !this.regionEditBox[k].method_1882().isEmpty()) {
/*     */                     allEmpty = false;
/*     */                     break;
/*     */                   } 
/*     */                 } 
/*     */                 if (allEmpty) {
/*     */                   this.data.method_10551("min");
/*     */                   this.data.method_10551("max");
/*     */                   updateNbtField();
/*     */                 } else if (this.data.method_10545(minOrMax)) {
/*     */                   class_2499 listTag = NbtHelper.getList(this.data, minOrMax, 6);
/*     */                   if (listTag.size() == 3) {
/*     */                     listTag.method_10606(coordIndex, (class_2520)class_2489.method_23241(0.0D));
/*     */                   } else {
/*     */                     listTag = NbtHelper.getList(this.data, minOrMax, 8);
/*     */                     if (listTag.size() == 3) {
/*     */                       listTag.method_10606(coordIndex, (class_2520)class_2519.method_23256("~0.0"));
/*     */                     }
/*     */                   } 
/*     */                   updateNbtField();
/*     */                 } 
/*     */               } else {
/*     */                 double value;
/*     */                 boolean relative = false;
/*     */                 if (string.startsWith("~")) {
/*     */                   relative = true;
/*     */                   string = string.substring(1);
/*     */                 } 
/*     */                 try {
/*     */                   value = Double.parseDouble(string);
/*     */                   this.regionEditBox[finalI].method_1868(-1);
/* 224 */                 } catch (Exception e) {
/*     */                   this.regionEditBox[finalI].method_1868(-65536);
/*     */                   
/*     */                   return;
/*     */                 } 
/*     */                 
/*     */                 if (relative) {
/*     */                   if (this.data.method_10545(minOrMax)) {
/*     */                     class_2499 class_2499 = NbtHelper.getList(this.data, minOrMax, 8);
/*     */                     
/*     */                     if (class_2499.size() == 3) {
/*     */                       class_2499.method_10606(coordIndex, (class_2520)class_2519.method_23256("~" + value));
/*     */                       
/*     */                       updateNbtField();
/*     */                       
/*     */                       return;
/*     */                     } 
/*     */                     class_2499 = NbtHelper.getList(this.data, minOrMax, 6);
/*     */                     if (class_2499.size() == 3) {
/*     */                       class_2499 listStringTag = new class_2499();
/*     */                       listStringTag.add(class_2519.method_23256(String.valueOf(class_2499.method_10611(0))));
/*     */                       listStringTag.add(class_2519.method_23256(String.valueOf(class_2499.method_10611(1))));
/*     */                       listStringTag.add(class_2519.method_23256(String.valueOf(class_2499.method_10611(2))));
/*     */                       listStringTag.method_10606(coordIndex, (class_2520)class_2519.method_23256("~" + value));
/*     */                       this.data.method_10566(minOrMax, (class_2520)listStringTag);
/*     */                       updateNbtField();
/*     */                       return;
/*     */                     } 
/*     */                   } 
/*     */                   class_2499 listTag = new class_2499();
/*     */                   listTag.add(class_2519.method_23256("~0.0"));
/*     */                   listTag.add(class_2519.method_23256("~0.0"));
/*     */                   listTag.add(class_2519.method_23256("~0.0"));
/*     */                   listTag.method_10606(coordIndex, (class_2520)class_2519.method_23256("~" + value));
/*     */                   this.data.method_10566(minOrMax, (class_2520)listTag);
/*     */                   updateNbtField();
/*     */                 } else {
/*     */                   if (this.data.method_10545(minOrMax)) {
/*     */                     class_2499 class_2499 = NbtHelper.getList(this.data, minOrMax, 6);
/*     */                     if (class_2499.size() == 3) {
/*     */                       class_2499.method_10606(coordIndex, (class_2520)class_2489.method_23241(value));
/*     */                       updateNbtField();
/*     */                       return;
/*     */                     } 
/*     */                     class_2499 = NbtHelper.getList(this.data, minOrMax, 8);
/*     */                     if (class_2499.size() == 3) {
/*     */                       boolean hasOtherRelative = false;
/*     */                       for (int j = 0; j < 3; j++) {
/*     */                         if (j != coordIndex && VersionUtilsNbt.helperListTagGetStringOr(class_2499, j, "").trim().startsWith("~")) {
/*     */                           hasOtherRelative = true;
/*     */                           break;
/*     */                         } 
/*     */                       } 
/*     */                       if (hasOtherRelative) {
/*     */                         class_2499.method_10606(coordIndex, (class_2520)class_2519.method_23256(String.valueOf(value)));
/*     */                       } else {
/*     */                         class_2499 listDoubleTag = new class_2499();
/*     */                         try {
/*     */                           listDoubleTag.add(class_2489.method_23241(Double.parseDouble(VersionUtilsNbt.helperListTagGetStringOr(class_2499, 0, ""))));
/* 283 */                         } catch (NumberFormatException e) {
/*     */                           listDoubleTag.add(class_2489.method_23241(0.0D));
/*     */                         } 
/*     */                         try {
/*     */                           listDoubleTag.add(class_2489.method_23241(Double.parseDouble(VersionUtilsNbt.helperListTagGetStringOr(class_2499, 1, ""))));
/* 288 */                         } catch (NumberFormatException e) {
/*     */                           listDoubleTag.add(class_2489.method_23241(0.0D));
/*     */                         } 
/*     */                         try {
/*     */                           listDoubleTag.add(class_2489.method_23241(Double.parseDouble(VersionUtilsNbt.helperListTagGetStringOr(class_2499, 2, ""))));
/* 293 */                         } catch (NumberFormatException e) {
/*     */                           listDoubleTag.add(class_2489.method_23241(0.0D));
/*     */                         } 
/*     */                         
/*     */                         listDoubleTag.method_10606(coordIndex, (class_2520)class_2489.method_23241(value));
/*     */                         this.data.method_10566(minOrMax, (class_2520)listDoubleTag);
/*     */                       } 
/*     */                       updateNbtField();
/*     */                       return;
/*     */                     } 
/*     */                   } 
/*     */                   class_2499 listTag = new class_2499();
/*     */                   listTag.add(class_2489.method_23241(0.0D));
/*     */                   listTag.add(class_2489.method_23241(0.0D));
/*     */                   listTag.add(class_2489.method_23241(0.0D));
/*     */                   listTag.method_10606(coordIndex, (class_2520)class_2489.method_23241(value));
/*     */                   this.data.method_10566(minOrMax, (class_2520)listTag);
/*     */                   updateNbtField();
/*     */                 } 
/*     */               } 
/*     */             } finally {
/*     */               updatingTextBoxes.value = false;
/*     */             } 
/*     */           });
/* 317 */       method_37063((class_364)this.regionEditBox[i]);
/*     */     } 
/*     */     
/* 320 */     x = this.leftPos + 8;
/* 321 */     y += 22;
/*     */ 
/*     */     
/* 324 */     class_5250 class_5250 = class_2561.method_43470("NBT Data");
/*     */ 
/*     */ 
/*     */     
/* 328 */     this.dataEditBox = new class_7529(this.field_22793, x, y, 296, 110, (class_2561)class_5250, (class_2561)class_5250);
/*     */     
/* 330 */     updateNbtField();
/* 331 */     this.dataEditBox.method_44401(string -> {
/*     */           if (closeSanityCheck()) {
/*     */             return;
/*     */           }
/*     */           this.syntaxException = null;
/*     */           try {
/*     */             if (updatingTextBoxes.value)
/*     */               return; 
/*     */             updatingTextBoxes.value = true;
/*     */             this.data = this.hiddenData.method_10553().method_10543(class_2522.method_10718(string));
/*     */             this.nameEditBox.method_1852(VersionUtilsNbt.helperCompoundTagGetStringOr(this.data, "name", ""));
/* 342 */           } catch (CommandSyntaxException syntaxException) {
/*     */             this.syntaxException = syntaxException;
/* 344 */           } catch (Exception e) {
/*     */             e.printStackTrace();
/*     */           } finally {
/*     */             updatingTextBoxes.value = false;
/*     */           } 
/*     */         });
/* 350 */     method_37063((class_364)this.dataEditBox);
/*     */     
/* 352 */     method_37063((class_364)class_4185.method_46430((class_2561)class_2561.method_43470("Cancel"), button -> class_310.method_1551().method_1507(null))
/*     */         
/* 354 */         .method_46434(this.leftPos + 8, this.topPos + this.menuHeight - 20 - 8, 147, 20).method_46431());
/*     */     
/* 356 */     method_37063((class_364)class_4185.method_46430((class_2561)class_2561.method_43470("Done"), button -> method_25419())
/*     */         
/* 358 */         .method_46434(this.leftPos + 8 + 148, this.topPos + this.menuHeight - 20 - 8, 147, 20).method_46431());
/*     */   }
/*     */ 
/*     */   
/*     */   public void method_25419() {
/* 363 */     super.method_25419();
/* 364 */     if (closeSanityCheck())
/*     */       return; 
/* 366 */     class_2487 data = this.data.method_10553();
/* 367 */     data.method_10556("axiom:modify", true);
/*     */     
/* 369 */     class_2487 tag = new class_2487();
/* 370 */     tag.method_10566("data", (class_2520)data);
/*     */     
/* 372 */     (new AxiomServerboundManipulateEntity(List.of(new AxiomServerboundManipulateEntity.ManipulateEntry(this.editingEntityUuid, null, tag))))
/*     */       
/* 374 */       .send();
/*     */   }
/*     */   
/*     */   private void updateNbtField() {
/* 378 */     class_2487 tag = this.data;
/* 379 */     if (!this.hiddenData.method_33133()) {
/* 380 */       this.hiddenData = new class_2487();
/*     */     }
/*     */     
/* 383 */     if (this.data.method_10545("axiom:hide")) {
/* 384 */       class_2499 hiddenTags = NbtHelper.getList(this.data, "axiom:hide", 8);
/* 385 */       if (!hiddenTags.isEmpty()) {
/* 386 */         tag = tag.method_10553();
/* 387 */         for (class_2520 hiddenKey : hiddenTags) {
/* 388 */           String hiddenKeyStr = VersionUtilsNbt.helperTagAsString(hiddenKey).orElse("");
/*     */           
/* 390 */           class_2520 hidden = tag.method_10580(hiddenKeyStr);
/* 391 */           if (hidden != null) {
/* 392 */             tag.method_10551(hiddenKeyStr);
/*     */             
/* 394 */             this.hiddenData.method_10566(hiddenKeyStr, hidden);
/*     */           } 
/*     */         } 
/*     */         
/* 398 */         tag.method_10551("axiom:hide");
/* 399 */         this.hiddenData.method_10566("axiom:hide", (class_2520)hiddenTags);
/*     */       } 
/*     */     } 
/*     */     
/* 403 */     this.dataEditBox.method_44400((new class_5625()).method_32283((class_2520)tag));
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void method_25420(class_332 guiGraphics, int mouseX, int mouseY, float partialTick) {
/* 409 */     super.method_25420(guiGraphics, mouseX, mouseY, partialTick);
/* 410 */     VersionUtilsClient.genericBlitSprite(guiGraphics, Dummy.GUI_TEXTURED, BACKGROUND, this.leftPos, this.topPos, this.menuWidth, this.menuHeight);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void method_25394(class_332 guiGraphics, int mouseX, int mouseY, float partialTick) {
/* 416 */     super.method_25394(guiGraphics, mouseX, mouseY, partialTick);
/* 417 */     if (closeSanityCheck())
/*     */       return; 
/* 419 */     int y = this.topPos + 6;
/*     */ 
/*     */     
/* 422 */     guiGraphics.method_51439(this.field_22793, this.field_22785, this.leftPos + 8, y, -12566464, false);
/*     */     
/* 424 */     if (this.syntaxException != null) {
/* 425 */       String message = this.syntaxException.getRawMessage().getString();
/* 426 */       message = message + " at position " + message;
/*     */       
/* 428 */       List<class_5481> lines = this.field_22793.method_1728((class_5348)class_2561.method_43470(message), this.menuWidth - 32);
/* 429 */       Objects.requireNonNull(this.field_22793); y += 175 + (31 - 9 * lines.size()) / 2;
/*     */       
/* 431 */       for (class_5481 line : lines) {
/* 432 */         guiGraphics.method_51430(this.field_22793, line, this.leftPos + 16, y, -3407872, false);
/* 433 */         Objects.requireNonNull(this.field_22793); y += 9;
/*     */       } 
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean method_25402(double mouseX, double mouseY, int button) {
/* 440 */     if (super.method_25402(mouseX, mouseY, button)) {
/* 441 */       return true;
/*     */     }
/* 443 */     class_8016 componentPath = method_48218();
/* 444 */     if (componentPath != null) {
/* 445 */       componentPath.method_48195(false);
/*     */     }
/* 447 */     return false;
/*     */   }
/*     */ 
/*     */   
/*     */   private boolean closeSanityCheck() {
/* 452 */     MarkerData markerData = MarkerEntityManipulator.getActiveMarkerData();
/* 453 */     if (markerData == null || !markerData.uuid().equals(this.editingEntityUuid)) {
/* 454 */       class_310.method_1551().method_1507(null);
/* 455 */       return true;
/*     */     } 
/* 457 */     return false;
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\screen\EditMarkerScreen.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */