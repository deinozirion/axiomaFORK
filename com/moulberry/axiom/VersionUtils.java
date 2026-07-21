/*     */ package com.moulberry.axiom;
/*     */ import com.mojang.brigadier.exceptions.CommandSyntaxException;
/*     */ import com.mojang.serialization.DataResult;
/*     */ import java.io.IOException;
/*     */ import java.io.InputStream;
/*     */ import java.nio.file.Path;
/*     */ import java.util.Optional;
/*     */ import java.util.Set;
/*     */ import java.util.function.Function;
/*     */ import net.minecraft.class_1255;
/*     */ import net.minecraft.class_1269;
/*     */ import net.minecraft.class_1297;
/*     */ import net.minecraft.class_1299;
/*     */ import net.minecraft.class_1657;
/*     */ import net.minecraft.class_1661;
/*     */ import net.minecraft.class_1799;
/*     */ import net.minecraft.class_1922;
/*     */ import net.minecraft.class_1937;
/*     */ import net.minecraft.class_2248;
/*     */ import net.minecraft.class_2338;
/*     */ import net.minecraft.class_2350;
/*     */ import net.minecraft.class_2378;
/*     */ import net.minecraft.class_243;
/*     */ import net.minecraft.class_2487;
/*     */ import net.minecraft.class_2505;
/*     */ import net.minecraft.class_2507;
/*     */ import net.minecraft.class_2540;
/*     */ import net.minecraft.class_2561;
/*     */ import net.minecraft.class_2586;
/*     */ import net.minecraft.class_2680;
/*     */ import net.minecraft.class_2709;
/*     */ import net.minecraft.class_2769;
/*     */ import net.minecraft.class_2818;
/*     */ import net.minecraft.class_2960;
/*     */ import net.minecraft.class_3218;
/*     */ import net.minecraft.class_3730;
/*     */ import net.minecraft.class_4538;
/*     */ import net.minecraft.class_4590;
/*     */ import net.minecraft.class_5321;
/*     */ import net.minecraft.class_5455;
/*     */ import net.minecraft.class_5539;
/*     */ import net.minecraft.class_6862;
/*     */ import net.minecraft.class_7225;
/*     */ import net.minecraft.class_7922;
/*     */ import org.joml.Matrix4f;
/*     */ import org.joml.Matrix4fc;
/*     */ 
/*     */ public class VersionUtils {
/*     */   public static <T extends Comparable<T>> List<T> helperGetPossibleValues(class_2769<T> property) {
/*  50 */     return property.method_11898();
/*     */   }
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
/*     */   public static boolean canInteractWithBlock(class_1657 player, class_2338 blockPos, double leniency) {
/*  64 */     return player.method_56093(blockPos, leniency);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static boolean legacyCanInteractWithBlock(class_1657 player, class_2338 blockPos, double leniency) {
/*  71 */     double distance = player.method_55754() + leniency; return 
/*  72 */       ((new class_238(blockPos)).method_49271(player.method_33571()) < distance * distance);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static String Component_tryCollapseToString(class_2561 component) {
/*  78 */     return component.method_54160();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static String legacyTryCollapseToString(class_2561 component) {
/*  86 */     return component.method_54160();
/*     */   }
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
/*     */   public static boolean Player_hasInfiniteMaterials(class_1657 player) {
/* 100 */     return player.method_56992();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static class_4590 Transformation_new(Matrix4fc matrix4fc) throws CommandSyntaxException {
/* 111 */     return helperTransformationNew(matrix4fc);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static class_4590 helperTransformationNew(Matrix4fc matrix4fc) {
/* 119 */     if (matrix4fc instanceof Matrix4f) { Matrix4f matrix = (Matrix4f)matrix4fc;
/* 120 */       return new class_4590(matrix); }
/*     */     
/* 122 */     return new class_4590(new Matrix4f(matrix4fc));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static class_2487 TagParser_parseCompoundFully(String compound) throws CommandSyntaxException {
/* 132 */     return class_2522.method_10718(compound);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static int Inventory_getSelectedSlot(class_1661 inventory) {
/* 141 */     return inventory.field_7545;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static class_2248 DefaultedRegistry_getBlock(class_7922<class_2248> registry, class_2960 resourceLocation) {
/* 148 */     return (class_2248)registry.method_63535(resourceLocation);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void Inventory_setSelectedSlot(class_1661 inventory, int slot) {
/* 157 */     inventory.method_61496(slot);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void Inventory_addAndPickItem(class_1661 inventory, class_1799 itemStack) {
/* 166 */     inventory.method_65126(itemStack);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static class_243 BlockState_getOffset(class_2680 blockState, class_2338 blockPos) {
/* 175 */     return blockState.method_26226(blockPos);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static class_265 BlockState_getFaceOcclusionShape(class_2680 blockState, class_2350 direction) {
/* 184 */     return blockState.method_26173(direction);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static class_1297 EntityType_loadEntityRecursive(class_2487 tag, class_1937 level, class_3730 spawnReason, Function<class_1297, class_1297> function) {
/* 193 */     return class_1299.method_17842(tag, level, spawnReason, function);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static class_1297 genericLoadEntityRecursive(class_2487 tag, class_1937 level, class_3730 spawnReason, Function<class_1297, class_1297> function) {
/* 201 */     return class_1299.method_17842(tag, level, spawnReason, function);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private static void schedule(class_1255 blockableEventLoop, Runnable runnable) {
/* 211 */     blockableEventLoop.method_63588(runnable);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private static Optional<class_6885.class_6888> Registry_getTag(class_2378 registry, class_6862 key) {
/* 221 */     return registry.method_46733(key);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private static Optional<class_6880.class_6883> Registry_getReference(class_2378 registry, class_5321 key) {
/* 231 */     return registry.method_46746(key);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private static Optional<class_2378> RegistryAccess_lookup(class_5455 registryAccess, class_5321 key) {
/* 241 */     return registryAccess.method_46759(key);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private static boolean BlockState_isSolidRender(class_2680 blockState) {
/* 250 */     return blockState.method_26216();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void LevelChunk_markUnsaved(class_2818 levelChunk) {
/* 259 */     levelChunk.method_65063();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static <T> class_7225<T> createLookup(class_2378<T> registry) {
/* 267 */     return (class_7225<T>)registry;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static boolean hasDifferentLightProperties(class_1922 blockGetter, class_2338 blockPos, class_2680 blockState, class_2680 blockState2) {
/* 275 */     return class_3558.method_51561(blockState, blockState2);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static boolean shouldSwing(class_1269 interactionResult) {
/* 283 */     if (interactionResult instanceof class_1269.class_9860) { class_1269.class_9860 success = (class_1269.class_9860)interactionResult;
/* 284 */       return (success.comp_2909() == class_1269.class_9861.field_52427); }
/*     */     
/* 286 */     return false;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static boolean shouldRenderFace(class_2680 blockState, class_1922 blockGetter, class_2338 blockPos, class_2350 direction, class_2338 neighborPosition) {
/* 294 */     return class_2248.method_9607(blockState, blockGetter.method_8320(neighborPosition), direction);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void Entity_teleportTo(class_1297 entity, class_3218 serverLevel, double x, double y, double z, Set<class_2709> set, float yaw, float pitch, boolean stopSpectating) {
/* 303 */     entity.method_48105(serverLevel, x, y, z, set, yaw, pitch, stopSpectating);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void genericTeleportTo(class_1297 entity, class_3218 serverLevel, double x, double y, double z, Set<class_2709> set, float yaw, float pitch, boolean stopSpectating) {
/* 311 */     entity.method_48105(serverLevel, x, y, z, set, yaw, pitch, stopSpectating);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private static int LevelHeightAccessor_getMinSectionY(class_5539 levelAccessor) {
/* 320 */     return levelAccessor.method_32891();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private static int LevelHeightAccessor_getMaxSectionY(class_5539 levelAccessor) {
/* 329 */     return levelAccessor.method_31597();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private static int LevelHeightAccessor_getMinY(class_5539 levelAccessor) {
/* 338 */     return levelAccessor.method_31607();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private static int LevelHeightAccessor_getMaxY(class_5539 levelAccessor) {
/* 347 */     return levelAccessor.method_31600();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private static int LevelReader_getMinY(class_4538 levelReader) {
/* 356 */     return levelReader.method_31607();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private static class_2960 ResourceLocation_fromNamespaceAndPath(String namespace, String path) {
/* 365 */     return class_2960.method_60655(namespace, path);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private static class_2960 ResourceLocation_parse(String string) {
/* 374 */     return class_2960.method_60654(string);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private static double Player_blockInteractionRange(class_1657 player) {
/* 383 */     return player.method_55754();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private static class_5455 Entity_registryAccess(class_1297 entity) {
/* 392 */     return entity.method_56673();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void helperLoadBlockEntity(class_2586 blockEntity, class_2487 tag, class_7225.class_7874 provider) {
/* 400 */     throw new UnsupportedOperationException();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private static class_2487 BlockEntity_saveWithoutMetadata(class_2586 blockEntity, class_7225.class_7874 provider) {
/* 409 */     return blockEntity.method_38244(provider);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static <R> R getOrThrow(DataResult<R> dataResult) {
/* 417 */     return (R)dataResult.getOrThrow();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static <T> T wasteFirst(Object ignore, T object) {
/* 424 */     return object;
/*     */   }
/*     */   
/*     */   public static <T> T wasteSecond(T object, Object ignore) {
/* 428 */     return object;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private static class_243 readVec3(class_2540 friendlyByteBuf) {
/* 434 */     return friendlyByteBuf.method_52996();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static class_243 helperReadVec3(class_2540 friendlyByteBuf) {
/* 441 */     return new class_243(friendlyByteBuf.readDouble(), friendlyByteBuf.readDouble(), friendlyByteBuf.readDouble());
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private static String Display_TAG_POS_ROT_INTERPOLATION_DURATION() {
/* 447 */     return "teleport_duration";
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private static String Display_TAG_TRANSFORMATION_INTERPOLATION_DURATION() {
/* 456 */     return "interpolation_duration";
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private static class_2487 readCompressedNbt(Path path) throws IOException {
/* 465 */     return class_2507.method_30613(path, class_2505.method_53898());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private static class_2487 readCompressedNbt(InputStream inputStream) throws IOException {
/* 474 */     return class_2507.method_10629(inputStream, class_2505.method_53898());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private static void writeCompressedNbt(class_2487 tag, Path path) throws IOException {
/* 483 */     class_2507.method_30614(tag, path);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private static class_2248 Block_SHORT_GRASS() {
/* 492 */     return class_2246.field_10479;
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\VersionUtils.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */