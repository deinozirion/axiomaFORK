/*     */ package com.moulberry.axiom.displayentity;
/*     */ import com.mojang.serialization.DynamicOps;
/*     */ import com.moulberry.axiom.VersionUtils;
/*     */ import com.moulberry.axiom.mixin.DisplayAccessor;
/*     */ import com.moulberry.axiom.packets.AxiomServerboundManipulateEntity;
/*     */ import com.moulberry.axiom.packets.AxiomServerboundSpawnEntity;
/*     */ import com.moulberry.axiom.utils.EntityDataUtils;
/*     */ import java.util.ArrayList;
/*     */ import java.util.Iterator;
/*     */ import java.util.List;
/*     */ import java.util.UUID;
/*     */ import net.minecraft.class_1297;
/*     */ import net.minecraft.class_1299;
/*     */ import net.minecraft.class_243;
/*     */ import net.minecraft.class_2487;
/*     */ import net.minecraft.class_2494;
/*     */ import net.minecraft.class_2497;
/*     */ import net.minecraft.class_2499;
/*     */ import net.minecraft.class_2509;
/*     */ import net.minecraft.class_2520;
/*     */ import net.minecraft.class_2561;
/*     */ import net.minecraft.class_2945;
/*     */ import net.minecraft.class_4590;
/*     */ import net.minecraft.class_5625;
/*     */ import net.minecraft.class_746;
/*     */ import net.minecraft.class_8104;
/*     */ import net.minecraft.class_811;
/*     */ import net.minecraft.class_8113;
/*     */ import org.joml.Matrix4f;
/*     */ import org.joml.Matrix4fc;
/*     */ import org.joml.Quaternionf;
/*     */ import org.joml.Vector3f;
/*     */ 
/*     */ public class DisplayEntityHelper {
/*     */   public static void spawnAtPlayer(DisplayEntityObject object, class_746 player) {
/*  36 */     spawnAt(object, player.method_19538().method_1031(0.0D, 0.5D, 0.0D));
/*     */   }
/*     */   
/*     */   public static void spawnAt(DisplayEntityObject object, class_243 position) {
/*  40 */     class_2487 tag = object.getNbt(false);
/*  41 */     tag.method_10582("id", object.entityType());
/*     */     
/*  43 */     if (object instanceof DisplayEntityObject.DisplayEntityBlockObject) {
/*  44 */       class_4590 transformation = new class_4590(new Vector3f(-0.5F, -0.5F, -0.5F), new Quaternionf(), new Vector3f(1.0F, 1.0F, 1.0F), new Quaternionf());
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/*  50 */       class_4590.field_42533.encodeStart((DynamicOps)class_2509.field_11560, transformation)
/*  51 */         .result().ifPresent(t -> tag.method_10566("transformation", t));
/*     */     } 
/*     */     
/*  54 */     (new AxiomServerboundSpawnEntity(List.of(new AxiomServerboundSpawnEntity.SpawnEntry(
/*  55 */             UUID.randomUUID(), position, 0.0F, 0.0F, null, tag)))).send();
/*     */   }
/*     */   
/*     */   public static void applyTransformation(class_8113 display, Matrix4f matrix4f) {
/*  59 */     class_2487 compoundTag = new class_2487();
/*     */     
/*  61 */     class_4590 transformation = VersionUtils.helperTransformationNew((Matrix4fc)matrix4f);
/*  62 */     transformation.method_22937();
/*  63 */     class_4590.field_42533.encodeStart((DynamicOps)class_2509.field_11560, transformation).result()
/*  64 */       .ifPresent(tag -> compoundTag.method_10566("transformation", tag));
/*     */     
/*  66 */     (new AxiomServerboundManipulateEntity(List.of(new AxiomServerboundManipulateEntity.ManipulateEntry(display
/*  67 */             .method_5667(), null, compoundTag))))
/*  68 */       .send();
/*     */   }
/*     */   
/*     */   public static void applyBrightness(class_8113 display, @NotNull class_8104 brightness) {
/*  72 */     class_2487 compoundTag = new class_2487();
/*     */     
/*  74 */     class_8104.field_42263.encodeStart((DynamicOps)class_2509.field_11560, brightness).result().ifPresent(tag -> compoundTag.method_10566("brightness", tag));
/*     */     
/*  76 */     (new AxiomServerboundManipulateEntity(List.of(new AxiomServerboundManipulateEntity.ManipulateEntry(display
/*  77 */             .method_5667(), null, compoundTag))))
/*  78 */       .send();
/*     */   }
/*     */   
/*     */   public static void spawnAtWithTransformation(DisplayEntityObject object, class_243 position, Matrix4f matrix4f) {
/*  82 */     class_2487 compoundTag = object.getNbt(false);
/*  83 */     compoundTag.method_10582("id", object.entityType());
/*     */     
/*  85 */     class_4590 transformation = VersionUtils.helperTransformationNew((Matrix4fc)matrix4f);
/*  86 */     transformation.method_22937();
/*  87 */     class_4590.field_42533.encodeStart((DynamicOps)class_2509.field_11560, transformation).result()
/*  88 */       .ifPresent(tag -> compoundTag.method_10566("transformation", tag));
/*     */     
/*  90 */     (new AxiomServerboundSpawnEntity(List.of(new AxiomServerboundSpawnEntity.SpawnEntry(
/*  91 */             UUID.randomUUID(), position, 0.0F, 0.0F, null, compoundTag)))).send();
/*     */   }
/*     */   
/*     */   public static void killRecursive(class_8113 display) {
/*  95 */     if (display.method_31481())
/*     */       return; 
/*  97 */     List<UUID> toKill = new ArrayList<>();
/*     */     
/*  99 */     addUuidOfSelfAndChildren(display, toKill);
/*     */     
/* 101 */     (new AxiomServerboundDeleteEntity(toKill)).send();
/*     */   }
/*     */   
/*     */   private static void addUuidOfSelfAndChildren(class_8113 display, List<UUID> uuids) {
/* 105 */     if (!display.method_31481()) {
/* 106 */       uuids.add(display.method_5667());
/*     */       
/* 108 */       for (class_1297 passenger : display.method_5685()) {
/* 109 */         if (passenger instanceof class_8113) { class_8113 displayPassenger = (class_8113)passenger;
/* 110 */           addUuidOfSelfAndChildren(displayPassenger, uuids); }
/*     */       
/*     */       } 
/*     */     } 
/*     */   }
/*     */   
/*     */   public static void applyDataTo(class_8113 display, DisplayEntityObject object) {
/* 117 */     if (!display.method_31481()) {
/* 118 */       (new AxiomServerboundManipulateEntity(List.of(new AxiomServerboundManipulateEntity.ManipulateEntry(display
/* 119 */               .method_5667(), null, object.getNbt((((Integer)display.method_5841().method_12789(class_8113.field_42369)).intValue() != -1))))))
/* 120 */         .send();
/*     */     }
/*     */   }
/*     */   
/*     */   @Nullable
/*     */   public static class_2487 getDisplayEntityTagWithId(class_8113 display) {
/* 126 */     class_2487 tag = EntityDataUtils.saveAsPassenger((class_1297)display);
/* 127 */     if (tag == null) {
/* 128 */       return null;
/*     */     }
/* 130 */     processDisplayEntityTag(tag);
/* 131 */     return tag;
/*     */   }
/*     */   
/*     */   public static String getSummonCommandForDisplay(class_8113 display) {
/* 135 */     class_2487 tag = EntityDataUtils.saveWithoutId((class_1297)display);
/* 136 */     processDisplayEntityTag(tag);
/*     */     
/* 138 */     String nbt = (new class_5625("", 0, new ArrayList())).method_32283((class_2520)tag);
/* 139 */     return "/summon " + String.valueOf(class_1299.method_5890(display.method_5864())) + " ~ ~ ~ " + nbt;
/*     */   }
/*     */   
/*     */   public static String getInterpolateCommandForDisplay(class_8113 display) {
/* 143 */     class_2487 tag = EntityDataUtils.saveWithoutId((class_1297)display);
/*     */     
/* 145 */     class_2487 transformation = tag.method_10562("transformation");
/*     */     
/* 147 */     class_2487 interpolateTag = new class_2487();
/* 148 */     interpolateTag.method_10566("start_interpolation", (class_2520)class_2497.method_23247(-1));
/* 149 */     interpolateTag.method_10566("transformation", (class_2520)transformation);
/*     */     
/* 151 */     String nbt = (new class_5625("", 0, new ArrayList())).method_32283((class_2520)interpolateTag);
/* 152 */     return "/data merge entity " + display.method_5845() + " " + nbt;
/*     */   }
/*     */   
/* 155 */   private static final class_2520 DEFAULT_TRANSFORMATION = class_4590.field_42533.encodeStart((DynamicOps)class_2509.field_11560, class_4590.method_22931()).result().get();
/* 156 */   private static final class_2520 DEFAULT_BILLBOARD = class_8113.class_8114.field_42410.encodeStart((DynamicOps)class_2509.field_11560, class_8113.class_8114.field_42406).result().get();
/* 157 */   private static final class_2520 DEFAULT_ITEM_DISPLAY = class_811.field_42468.encodeStart((DynamicOps)class_2509.field_11560, class_811.field_4315).result().get();
/* 158 */   private static final List<String> VALID_PASSENGER_IDS = List.of(class_1299.method_5890(class_1299.field_42456).toString(), 
/* 159 */       class_1299.method_5890(class_1299.field_42460).toString(), class_1299.method_5890(class_1299.field_42457).toString());
/*     */ 
/*     */   
/*     */   private static void processDisplayEntityTag(class_2487 tag) {
/* 163 */     tag.method_10551("Pos");
/* 164 */     tag.method_10551("UUID");
/*     */ 
/*     */     
/* 167 */     removeIfMatches(tag, "Motion", (class_2520)newDoubleList(new double[] { 0.0D, 0.0D, 0.0D }));
/* 168 */     removeIfMatches(tag, "Rotation", (class_2520)newFloatList(new float[] { 0.0F, 0.0F }));
/* 169 */     removeIfMatches(tag, "Invulnerable", (class_2520)class_2481.method_23234(false));
/*     */ 
/*     */     
/* 172 */     tag.method_10551("fall_distance");
/* 173 */     tag.method_10551("Fire");
/* 174 */     tag.method_10551("Air");
/* 175 */     tag.method_10551("OnGround");
/* 176 */     tag.method_10551("PortalCooldown");
/*     */ 
/*     */     
/* 179 */     removeIfMatches(tag, "transformation", DEFAULT_TRANSFORMATION);
/* 180 */     removeIfMatches(tag, "billboard", DEFAULT_BILLBOARD);
/* 181 */     removeIfMatches(tag, "interpolation_duration", (class_2520)class_2497.method_23247(0));
/* 182 */     removeIfMatches(tag, "teleport_duration", (class_2520)class_2497.method_23247(0));
/* 183 */     removeIfMatches(tag, "view_range", (class_2520)class_2494.method_23244(1.0F));
/* 184 */     removeIfMatches(tag, "shadow_radius", (class_2520)class_2494.method_23244(0.0F));
/* 185 */     removeIfMatches(tag, "shadow_strength", (class_2520)class_2494.method_23244(1.0F));
/* 186 */     removeIfMatches(tag, "width", (class_2520)class_2494.method_23244(0.0F));
/* 187 */     removeIfMatches(tag, "height", (class_2520)class_2494.method_23244(0.0F));
/* 188 */     removeIfMatches(tag, "glow_color_override", (class_2520)class_2497.method_23247(-1));
/*     */     
/* 190 */     removeIfMatches(tag, "item_display", DEFAULT_ITEM_DISPLAY);
/*     */ 
/*     */     
/* 193 */     class_2499 passengers = NbtHelper.getList(tag, "Passengers", 10);
/* 194 */     Iterator<class_2520> iterator = passengers.iterator();
/* 195 */     while (iterator.hasNext()) {
/* 196 */       class_2487 passenger = (class_2487)iterator.next();
/* 197 */       String id = VersionUtilsNbt.helperCompoundTagGetStringOr(passenger, "id", "");
/*     */       
/* 199 */       if (id.isEmpty() || !VALID_PASSENGER_IDS.contains(id)) {
/* 200 */         iterator.remove();
/*     */         
/*     */         continue;
/*     */       } 
/* 204 */       processDisplayEntityTag(passenger);
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   private static void removeIfMatches(class_2487 tag, String key, class_2520 value) {
/* 210 */     class_2520 existing = tag.method_10580(key);
/* 211 */     if (existing == null)
/*     */       return; 
/* 213 */     if (existing.equals(value)) {
/* 214 */       tag.method_10551(key);
/*     */     }
/*     */   }
/*     */   
/*     */   private static class_2499 newDoubleList(double... ds) {
/* 219 */     class_2499 listTag = new class_2499();
/* 220 */     for (double d : ds) {
/* 221 */       listTag.add(class_2489.method_23241(d));
/*     */     }
/* 223 */     return listTag;
/*     */   }
/*     */   
/*     */   private static class_2499 newFloatList(float... fs) {
/* 227 */     class_2499 listTag = new class_2499();
/* 228 */     for (float f : fs) {
/* 229 */       listTag.add(class_2494.method_23244(f));
/*     */     }
/* 231 */     return listTag;
/*     */   }
/*     */   
/*     */   public static DisplayEntityObject getObjectFromEntity(class_8113 display) {
/* 235 */     class_2945 data = display.method_5841();
/*     */     
/* 237 */     int brightnessData = ((Integer)data.method_12789(class_8113.field_42369)).intValue();
/* 238 */     class_8104 brightness = (brightnessData != -1) ? class_8104.method_48764(brightnessData) : null;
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 256 */     DisplayEntityObject.GenericDisplayEntityData genericDisplayEntityData = new DisplayEntityObject.GenericDisplayEntityData(((Float)data.method_12789(class_8113.field_42373)).floatValue(), ((Float)data.method_12789(class_8113.field_42374)).floatValue(), ((Integer)data.method_12789(DisplayAccessor.getDataTransformationInterpolationDurationId())).intValue(), ((Integer)data.method_12789(DisplayAccessor.getDataPosRotInterpolationId())).intValue(), ((Integer)data.method_12789(class_8113.field_42375)).intValue(), class_8113.class_8114.field_42411.apply(((Byte)data.method_12789(class_8113.field_42368)).byteValue()), (brightness != null), (brightness == null) ? 0 : brightness.comp_1240(), (brightness == null) ? 0 : brightness.comp_1241(), ((Float)data.method_12789(class_8113.field_42371)).floatValue(), ((Float)data.method_12789(class_8113.field_42372)).floatValue(), ((Float)data.method_12789(class_8113.field_42370)).floatValue());
/*     */ 
/*     */     
/* 259 */     if (display instanceof class_8113.class_8122) {
/* 260 */       return new DisplayEntityObject.DisplayEntityItemObject((class_1799)data
/* 261 */           .method_12789(class_8113.class_8122.field_42423), class_811.field_42469
/* 262 */           .apply(((Byte)data.method_12789(class_8113.class_8122.field_42424)).byteValue()), genericDisplayEntityData, null, null);
/*     */     }
/*     */     
/* 265 */     if (display instanceof class_8113.class_8115) {
/* 266 */       return new DisplayEntityObject.DisplayEntityBlockObject((class_2680)data
/* 267 */           .method_12789(class_8113.class_8115.field_42416), genericDisplayEntityData);
/*     */     }
/*     */     
/* 270 */     if (display instanceof class_8113.class_8123) {
/* 271 */       String json; byte flags = ((Byte)data.method_12789(class_8113.class_8123.field_42439)).byteValue();
/* 272 */       boolean shadow = ((flags & 0x1) != 0);
/* 273 */       boolean seeThrough = ((flags & 0x2) != 0);
/* 274 */       boolean useDefaultBackground = ((flags & 0x4) != 0);
/* 275 */       class_8113.class_8123.class_8124 align = class_8113.class_8123.method_48902(flags);
/*     */ 
/*     */       
/* 278 */       class_2561 component = (class_2561)data.method_12789(class_8113.class_8123.field_42435);
/* 279 */       String collapsed = component.method_54160();
/* 280 */       if (collapsed != null) {
/* 281 */         json = collapsed;
/*     */       } else {
/* 283 */         json = SerializationUtils.componentToJson((class_2561)data.method_12789(class_8113.class_8123.field_42435), display.method_56673());
/*     */       } 
/*     */       
/* 286 */       return new DisplayEntityObject.DisplayEntityTextObject(json, useDefaultBackground, ((Integer)data
/*     */ 
/*     */           
/* 289 */           .method_12789(class_8113.class_8123.field_42437)).intValue(), ((Integer)data
/* 290 */           .method_12789(class_8113.class_8123.field_42436)).intValue(), align, seeThrough, shadow, ((Byte)data
/*     */ 
/*     */ 
/*     */           
/* 294 */           .method_12789(class_8113.class_8123.field_42438)).byteValue(), genericDisplayEntityData);
/*     */     } 
/*     */ 
/*     */     
/* 298 */     throw new FaultyImplementationError();
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\displayentity\DisplayEntityHelper.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */