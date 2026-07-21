/*     */ package com.moulberry.axiom.utils;
/*     */ 
/*     */ import com.moulberry.axiom.VersionUtilsNbt;
/*     */ import com.moulberry.axiom.packets.AxiomServerboundManipulateEntity;
/*     */ import com.moulberry.axiom.packets.AxiomServerboundSpawnEntity;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ import java.util.UUID;
/*     */ import net.minecraft.class_1297;
/*     */ import net.minecraft.class_243;
/*     */ import net.minecraft.class_2487;
/*     */ import net.minecraft.class_2489;
/*     */ import net.minecraft.class_2494;
/*     */ import net.minecraft.class_2499;
/*     */ import net.minecraft.class_2520;
/*     */ import net.minecraft.class_3532;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ import org.joml.Vector2f;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class EntityDataUtils
/*     */ {
/*     */   public static class_2487 saveWithoutId(class_1297 entity) {
/*  33 */     return entity.method_5647(new class_2487());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   public static class_2487 saveRoot(class_1297 entity) {
/*  42 */     class_2487 tag = new class_2487();
/*  43 */     return entity.method_5662(tag) ? tag : null;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   public static class_2487 saveAsPassenger(class_1297 entity) {
/*  52 */     class_2487 tag = new class_2487();
/*  53 */     return entity.method_5786(tag) ? tag : null;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void load(class_1297 entity, class_2487 compoundTag) {
/*  62 */     entity.method_5651(compoundTag);
/*     */   }
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   public static class_243 getEntityPosition(class_2487 entity) {
/*  68 */     if (entity.method_10545("TileX") && entity.method_10545("TileY") && entity.method_10545("TileZ")) {
/*  69 */       int tileX = VersionUtilsNbt.helperCompoundTagGetIntOr(entity, "TileX", 0);
/*  70 */       int tileY = VersionUtilsNbt.helperCompoundTagGetIntOr(entity, "TileY", 0);
/*  71 */       int tileZ = VersionUtilsNbt.helperCompoundTagGetIntOr(entity, "TileZ", 0);
/*  72 */       return new class_243(tileX + 0.5D, tileY + 0.5D, tileZ + 0.5D);
/*     */     } 
/*     */     
/*  75 */     if (entity.method_10545("Pos")) {
/*  76 */       class_2499 listTag = NbtHelper.getList(entity, "Pos", 6);
/*  77 */       if (listTag.size() == 3) {
/*  78 */         return new class_243(
/*  79 */             VersionUtilsNbt.helperListTagGetDoubleOr(listTag, 0, 0.0D), 
/*  80 */             VersionUtilsNbt.helperListTagGetDoubleOr(listTag, 1, 0.0D), 
/*  81 */             VersionUtilsNbt.helperListTagGetDoubleOr(listTag, 2, 0.0D));
/*     */       }
/*     */     } 
/*     */     
/*  85 */     return null;
/*     */   }
/*     */   
/*     */   public static void setEntityPosition(class_2487 entity, class_243 vec3) {
/*  89 */     if (entity.method_10545("TileX") && entity.method_10545("TileY") && entity.method_10545("TileZ")) {
/*  90 */       entity.method_10569("TileX", (int)Math.floor(vec3.field_1352));
/*  91 */       entity.method_10569("TileY", (int)Math.floor(vec3.field_1351));
/*  92 */       entity.method_10569("TileZ", (int)Math.floor(vec3.field_1350));
/*     */       
/*     */       return;
/*     */     } 
/*  96 */     class_2499 position = new class_2499();
/*  97 */     position.add(class_2489.method_23241(vec3.field_1352));
/*  98 */     position.add(class_2489.method_23241(vec3.field_1351));
/*  99 */     position.add(class_2489.method_23241(vec3.field_1350));
/* 100 */     entity.method_10566("Pos", (class_2520)position);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static boolean cloneEntity(UUID newUuid, class_2487 entity, class_243 translation, IntMatrix rotationMatrix, List<AxiomServerboundSpawnEntity.SpawnEntry> spawnEntries, List<AxiomServerboundManipulateEntity.ManipulateEntry> manipulateEntries, List<UUID> allUuids) {
/* 107 */     class_243 position = getEntityPosition(entity);
/* 108 */     if (position == null) {
/* 109 */       return false;
/*     */     }
/*     */     
/* 112 */     double x = position.field_1352 - 0.5D;
/* 113 */     double y = position.field_1351 - 0.5D;
/* 114 */     double z = position.field_1350 - 0.5D;
/*     */     
/* 116 */     Vector2f rotation = getEntityRotation(entity);
/* 117 */     float yaw = (rotation == null) ? 0.0F : rotation.x;
/* 118 */     float pitch = (rotation == null) ? 0.0F : rotation.y;
/*     */     
/* 120 */     if (rotationMatrix == null || rotationMatrix.isIdentity()) {
/* 121 */       position = new class_243(x + translation.field_1352 + 0.5D, y + translation.field_1351 + 0.5D, z + translation.field_1350 + 0.5D);
/*     */     } else {
/* 123 */       double nx = rotationMatrix.transformDoubleX(x, y, z);
/* 124 */       double ny = rotationMatrix.transformDoubleY(x, y, z);
/* 125 */       double nz = rotationMatrix.transformDoubleZ(x, y, z);
/*     */       
/* 127 */       position = new class_243(nx + translation.field_1352 + 0.5D, ny + translation.field_1351 + 0.5D, nz + translation.field_1350 + 0.5D);
/*     */       
/* 129 */       double pitchRadians = Math.toRadians(pitch);
/* 130 */       double yawRadians = Math.toRadians(-yaw);
/* 131 */       double cosYaw = Math.cos(yawRadians);
/* 132 */       double sinYaw = Math.sin(yawRadians);
/* 133 */       double cosPitch = Math.cos(pitchRadians);
/* 134 */       double sinPitch = Math.sin(pitchRadians);
/* 135 */       class_243 viewVector = new class_243(sinYaw * cosPitch, -sinPitch, cosYaw * cosPitch);
/*     */       
/* 137 */       double viewX = rotationMatrix.transformDoubleX(viewVector.field_1352, viewVector.field_1351, viewVector.field_1350);
/* 138 */       double viewY = rotationMatrix.transformDoubleY(viewVector.field_1352, viewVector.field_1351, viewVector.field_1350);
/* 139 */       double viewZ = rotationMatrix.transformDoubleZ(viewVector.field_1352, viewVector.field_1351, viewVector.field_1350);
/*     */       
/* 141 */       double viewXZ = Math.sqrt(viewX * viewX + viewZ * viewZ);
/* 142 */       pitch = class_3532.method_15393((float)-(class_3532.method_15349(viewY, viewXZ) * 57.2957763671875D));
/* 143 */       yaw = class_3532.method_15393((float)(class_3532.method_15349(viewZ, viewX) * 57.2957763671875D) - 90.0F);
/* 144 */       pitch = Math.round(pitch * 256.0F) / 256.0F;
/* 145 */       yaw = Math.round(yaw * 256.0F) / 256.0F;
/*     */     } 
/*     */     
/* 148 */     List<UUID> childrenUuids = new ArrayList<>();
/* 149 */     for (class_2487 child : splitChildren(entity)) {
/* 150 */       UUID childUuid = UUID.randomUUID();
/* 151 */       if (cloneEntity(childUuid, child, translation, rotationMatrix, spawnEntries, manipulateEntries, allUuids)) {
/* 152 */         childrenUuids.add(childUuid);
/*     */       }
/*     */     } 
/*     */     
/* 156 */     spawnEntries.add(new AxiomServerboundSpawnEntity.SpawnEntry(newUuid, position, yaw, pitch, null, entity));
/* 157 */     if (!childrenUuids.isEmpty()) {
/* 158 */       manipulateEntries.add(new AxiomServerboundManipulateEntity.ManipulateEntry(newUuid, AxiomServerboundManipulateEntity.PassengerManipulation.ADD_LIST, childrenUuids));
/*     */     }
/*     */     
/* 161 */     allUuids.add(newUuid);
/* 162 */     return true;
/*     */   }
/*     */   
/*     */   public static void applyMatrixToEntity(class_2487 entity, IntMatrix matrix) {
/* 166 */     if (matrix == null || matrix.isIdentity()) {
/*     */       return;
/*     */     }
/*     */     
/* 170 */     class_243 position = getEntityPosition(entity);
/* 171 */     if (position == null) {
/*     */       return;
/*     */     }
/*     */     
/* 175 */     double x = position.field_1352 - 0.5D;
/* 176 */     double y = position.field_1351 - 0.5D;
/* 177 */     double z = position.field_1350 - 0.5D;
/*     */     
/* 179 */     Vector2f rotation = getEntityRotation(entity);
/* 180 */     float yaw = (rotation == null) ? 0.0F : rotation.x;
/* 181 */     float pitch = (rotation == null) ? 0.0F : rotation.y;
/*     */     
/* 183 */     double nx = matrix.transformDoubleX(x, y, z);
/* 184 */     double ny = matrix.transformDoubleY(x, y, z);
/* 185 */     double nz = matrix.transformDoubleZ(x, y, z);
/*     */     
/* 187 */     position = new class_243(nx + 0.5D, ny + 0.5D, nz + 0.5D);
/*     */     
/* 189 */     double pitchRadians = Math.toRadians(pitch);
/* 190 */     double yawRadians = Math.toRadians(-yaw);
/* 191 */     double cosYaw = Math.cos(yawRadians);
/* 192 */     double sinYaw = Math.sin(yawRadians);
/* 193 */     double cosPitch = Math.cos(pitchRadians);
/* 194 */     double sinPitch = Math.sin(pitchRadians);
/* 195 */     class_243 viewVector = new class_243(sinYaw * cosPitch, -sinPitch, cosYaw * cosPitch);
/*     */     
/* 197 */     double viewX = matrix.transformDoubleX(viewVector.field_1352, viewVector.field_1351, viewVector.field_1350);
/* 198 */     double viewY = matrix.transformDoubleY(viewVector.field_1352, viewVector.field_1351, viewVector.field_1350);
/* 199 */     double viewZ = matrix.transformDoubleZ(viewVector.field_1352, viewVector.field_1351, viewVector.field_1350);
/*     */     
/* 201 */     double viewXZ = Math.sqrt(viewX * viewX + viewZ * viewZ);
/* 202 */     pitch = class_3532.method_15393((float)-(class_3532.method_15349(viewY, viewXZ) * 57.2957763671875D));
/* 203 */     yaw = class_3532.method_15393((float)(class_3532.method_15349(viewZ, viewX) * 57.2957763671875D) - 90.0F);
/* 204 */     pitch = Math.round(pitch * 256.0F) / 256.0F;
/* 205 */     yaw = Math.round(yaw * 256.0F) / 256.0F;
/*     */     
/* 207 */     setEntityPosition(entity, position);
/* 208 */     setEntityRotation(entity, new Vector2f(yaw, pitch));
/*     */     
/* 210 */     for (class_2487 child : getChildren(entity)) {
/* 211 */       applyMatrixToEntity(child, matrix);
/*     */     }
/*     */   }
/*     */   
/*     */   public static List<class_2487> splitChildren(class_2487 entity) {
/* 216 */     if (entity.method_10545("Passengers")) {
/* 217 */       class_2499 listTag = NbtHelper.getList(entity, "Passengers", 10);
/* 218 */       if (!listTag.isEmpty()) {
/* 219 */         List<class_2487> children = new ArrayList<>();
/* 220 */         for (class_2520 tag : listTag) {
/* 221 */           children.add((class_2487)tag);
/*     */         }
/* 223 */         entity.method_10551("Passengers");
/* 224 */         return children;
/*     */       } 
/*     */     } 
/*     */ 
/*     */     
/* 229 */     return List.of();
/*     */   }
/*     */   
/*     */   public static List<class_2487> getChildren(class_2487 entity) {
/* 233 */     if (entity.method_10545("Passengers")) {
/* 234 */       class_2499 listTag = NbtHelper.getList(entity, "Passengers", 10);
/* 235 */       if (!listTag.isEmpty()) {
/* 236 */         List<class_2487> children = new ArrayList<>();
/* 237 */         for (class_2520 tag : listTag) {
/* 238 */           children.add((class_2487)tag);
/*     */         }
/* 240 */         return children;
/*     */       } 
/*     */     } 
/*     */     
/* 244 */     return List.of();
/*     */   }
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   public static Vector2f getEntityRotation(class_2487 entity) {
/* 250 */     if (entity.method_10545("Rotation")) {
/* 251 */       class_2499 listTag = NbtHelper.getList(entity, "Rotation", 5);
/* 252 */       if (listTag.size() == 2) {
/* 253 */         return new Vector2f(VersionUtilsNbt.helperListTagGetFloatOr(listTag, 0, 0.0F), VersionUtilsNbt.helperListTagGetFloatOr(listTag, 1, 0.0F));
/*     */       }
/*     */     } 
/* 256 */     return null;
/*     */   }
/*     */   
/*     */   public static void setEntityRotation(class_2487 entity, Vector2f vector2f) {
/* 260 */     class_2499 rotation = new class_2499();
/* 261 */     rotation.add(class_2494.method_23244(vector2f.x));
/* 262 */     rotation.add(class_2494.method_23244(vector2f.y));
/* 263 */     entity.method_10566("Rotation", (class_2520)rotation);
/*     */   }
/*     */   
/*     */   public static void offsetEntityRecursive(class_2487 entity, class_243 offset) {
/* 267 */     if (entity.method_10545("Pos")) {
/* 268 */       class_2499 listTag = NbtHelper.getList(entity, "Pos", 6);
/* 269 */       if (listTag.size() == 3) {
/* 270 */         listTag.method_10535(0, (class_2520)class_2489.method_23241(VersionUtilsNbt.helperListTagGetDoubleOr(listTag, 0, 0.0D) + offset.field_1352));
/* 271 */         listTag.method_10535(1, (class_2520)class_2489.method_23241(VersionUtilsNbt.helperListTagGetDoubleOr(listTag, 1, 0.0D) + offset.field_1351));
/* 272 */         listTag.method_10535(2, (class_2520)class_2489.method_23241(VersionUtilsNbt.helperListTagGetDoubleOr(listTag, 2, 0.0D) + offset.field_1350));
/*     */       } 
/*     */     } 
/* 275 */     if (entity.method_10545("TileX")) {
/* 276 */       entity.method_10569("TileX", VersionUtilsNbt.helperCompoundTagGetIntOr(entity, "TileX", 0) + (int)Math.round(offset.field_1352));
/*     */     }
/* 278 */     if (entity.method_10545("TileY")) {
/* 279 */       entity.method_10569("TileY", VersionUtilsNbt.helperCompoundTagGetIntOr(entity, "TileY", 0) + (int)Math.round(offset.field_1351));
/*     */     }
/* 281 */     if (entity.method_10545("TileZ")) {
/* 282 */       entity.method_10569("TileZ", VersionUtilsNbt.helperCompoundTagGetIntOr(entity, "TileZ", 0) + (int)Math.round(offset.field_1350));
/*     */     }
/*     */     
/* 285 */     if (entity.method_10545("Passengers")) {
/* 286 */       class_2499 listTag = NbtHelper.getList(entity, "Passengers", 10);
/* 287 */       for (class_2520 tag : listTag)
/* 288 */         offsetEntityRecursive((class_2487)tag, offset); 
/*     */     } 
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axio\\utils\EntityDataUtils.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */