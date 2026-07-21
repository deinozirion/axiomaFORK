/*     */ package com.moulberry.axiom.editor.views;
/*     */ 
/*     */ import com.moulberry.axiom.VersionUtilsNbt;
/*     */ import com.moulberry.axiom.packets.AxiomServerboundTeleport;
/*     */ import com.moulberry.axiom.utils.NbtHelper;
/*     */ import java.util.UUID;
/*     */ import net.minecraft.class_1657;
/*     */ import net.minecraft.class_1937;
/*     */ import net.minecraft.class_243;
/*     */ import net.minecraft.class_2487;
/*     */ import net.minecraft.class_2960;
/*     */ import net.minecraft.class_5321;
/*     */ import net.minecraft.class_7924;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public final class View
/*     */ {
/*     */   public String name;
/*     */   public final UUID uuid;
/*     */   public boolean pinLevel = false;
/*     */   public boolean pinLocation = false;
/*  26 */   private class_5321<class_1937> level = null;
/*  27 */   private class_243 position = null;
/*     */   private float yaw;
/*     */   private float pitch;
/*     */   private boolean active = false;
/*     */   
/*     */   public View(String name, UUID uuid, @Nullable class_1657 player) {
/*  33 */     this.name = name;
/*  34 */     this.uuid = uuid;
/*     */     
/*  36 */     if (player != null) {
/*  37 */       this.position = player.method_19538();
/*  38 */       this.yaw = player.method_36454();
/*  39 */       this.pitch = player.method_36455();
/*  40 */       this.level = player.method_37908().method_27983();
/*     */     } 
/*     */   }
/*     */   
/*     */   public void teleportPinned(class_1657 player) {
/*  45 */     if (player != null && this.level == null) {
/*  46 */       this.level = player.method_37908().method_27983();
/*     */     }
/*  48 */     if (this.position != null && this.level != null && this.pinLevel && this.pinLocation) {
/*  49 */       (new AxiomServerboundTeleport(this.level, this.position.field_1352, this.position.field_1351, this.position.field_1350, this.yaw, this.pitch)).send();
/*     */     }
/*     */   }
/*     */   
/*     */   public void markInactive() {
/*  54 */     if (this.active) {
/*  55 */       this.active = false;
/*     */     }
/*     */   }
/*     */   
/*     */   public void markActive(class_1657 player) {
/*  60 */     if (this.active) {
/*  61 */       if (!this.uuid.equals(ViewManager.activeView)) {
/*  62 */         ViewManager.activeView = this.uuid;
/*  63 */         ViewManager.activeFrames = 0;
/*  64 */         ViewManager.dirty();
/*  65 */       } else if (ViewManager.activeFrames < 5) {
/*  66 */         ViewManager.activeFrames++;
/*     */       } else {
/*  68 */         if (player == null)
/*  69 */           return;  class_5321<class_1937> currentDimension = player.method_37908().method_27983();
/*  70 */         if (!this.pinLevel || this.level == null) {
/*  71 */           this.level = currentDimension;
/*     */         }
/*  73 */         if ((!this.pinLevel || !this.pinLocation || this.position == null) && (
/*  74 */           currentDimension.equals(this.level) || this.position == null)) {
/*  75 */           this.position = player.method_19538();
/*  76 */           this.yaw = player.method_36454();
/*  77 */           this.pitch = player.method_36455();
/*     */         } 
/*     */       } 
/*     */     } else {
/*     */       
/*  82 */       this.active = true;
/*     */       
/*  84 */       if (!this.uuid.equals(ViewManager.activeView)) {
/*  85 */         ViewManager.activeView = this.uuid;
/*  86 */         ViewManager.activeFrames = 0;
/*  87 */         ViewManager.dirty();
/*     */         
/*  89 */         if (player != null && this.level == null) {
/*  90 */           this.level = player.method_37908().method_27983();
/*     */         }
/*  92 */         if (this.position != null && this.level != null) {
/*  93 */           (new AxiomServerboundTeleport(this.level, this.position.field_1352, this.position.field_1351, this.position.field_1350, this.yaw, this.pitch)).send();
/*     */         }
/*     */       } 
/*     */     } 
/*     */   }
/*     */   
/*     */   public class_2487 save() {
/* 100 */     class_2487 tag = new class_2487();
/* 101 */     tag.method_10582("Name", this.name);
/* 102 */     NbtHelper.putUUID(tag, "UUID", this.uuid);
/*     */     
/* 104 */     tag.method_10556("PinLevel", this.pinLevel);
/* 105 */     if (this.pinLevel && this.level != null) {
/* 106 */       tag.method_10582("Level", this.level.method_29177().toString());
/*     */     }
/*     */     
/* 109 */     tag.method_10556("PinLocation", this.pinLocation);
/* 110 */     if (this.position != null) {
/* 111 */       tag.method_10549("X", this.position.field_1352);
/* 112 */       tag.method_10549("Y", this.position.field_1351);
/* 113 */       tag.method_10549("Z", this.position.field_1350);
/* 114 */       tag.method_10549("Yaw", this.yaw);
/* 115 */       tag.method_10549("Pitch", this.pitch);
/*     */     } 
/*     */     
/* 118 */     return tag;
/*     */   }
/*     */   
/*     */   public static View load(class_2487 tag) {
/* 122 */     String name = VersionUtilsNbt.helperCompoundTagGetStringOr(tag, "Name", "");
/* 123 */     UUID uuid = NbtHelper.getUUID(tag, "UUID");
/*     */     
/* 125 */     View view = new View(name, uuid, null);
/*     */     
/* 127 */     view.pinLevel = VersionUtilsNbt.helperCompoundTagGetBooleanOr(tag, "PinLevel", false);
/* 128 */     String level = VersionUtilsNbt.helperCompoundTagGetStringOr(tag, "Level", "");
/* 129 */     if (level.isEmpty()) {
/* 130 */       view.level = class_5321.method_29179(class_7924.field_41223, class_2960.method_60654(level));
/*     */     }
/*     */     
/* 133 */     view.pinLocation = VersionUtilsNbt.helperCompoundTagGetBooleanOr(tag, "PinLocation", false);
/* 134 */     if (tag.method_10545("X") && tag.method_10545("Y") && tag.method_10545("Z")) {
/* 135 */       double x = VersionUtilsNbt.helperCompoundTagGetDoubleOr(tag, "X", 0.0D);
/* 136 */       double y = VersionUtilsNbt.helperCompoundTagGetDoubleOr(tag, "Y", 0.0D);
/* 137 */       double z = VersionUtilsNbt.helperCompoundTagGetDoubleOr(tag, "Z", 0.0D);
/* 138 */       view.position = new class_243(x, y, z);
/* 139 */       view.yaw = VersionUtilsNbt.helperCompoundTagGetFloatOr(tag, "Yaw", 0.0F);
/* 140 */       view.pitch = VersionUtilsNbt.helperCompoundTagGetFloatOr(tag, "Pitch", 0.0F);
/*     */     } 
/*     */     
/* 143 */     return view;
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\editor\views\View.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */