/*     */ package com.moulberry.axiom.displayentity;
/*     */ 
/*     */ import com.mojang.serialization.DynamicOps;
/*     */ import net.minecraft.class_2487;
/*     */ import net.minecraft.class_2509;
/*     */ import net.minecraft.class_2520;
/*     */ import net.minecraft.class_4590;
/*     */ import net.minecraft.class_8104;
/*     */ import net.minecraft.class_8113;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ 
/*     */ public interface DisplayEntityObject {
/*     */   String entityType();
/*     */   
/*     */   class_2487 getNbt(boolean paramBoolean);
/*     */   
/*     */   GenericDisplayEntityData genericDisplayEntityData();
/*     */   
/*     */   public static final class GenericDisplayEntityData extends Record { private final float width;
/*     */     private final float height;
/*     */     private final int interpolationDuration;
/*     */     private final int teleportDuration;
/*     */     private final int glowColorOverride;
/*     */     private final class_8113.class_8114 billboardConstraints;
/*     */     private final boolean overrideBrightness;
/*     */     private final int overrideBrightnessBlock;
/*     */     private final int overrideBrightnessSky;
/*     */     private final float shadowRadius;
/*     */     private final float shadowStrength;
/*     */     private final float viewRange;
/*     */     
/*  32 */     public GenericDisplayEntityData(float width, float height, int interpolationDuration, int teleportDuration, int glowColorOverride, class_8113.class_8114 billboardConstraints, boolean overrideBrightness, int overrideBrightnessBlock, int overrideBrightnessSky, float shadowRadius, float shadowStrength, float viewRange) { this.width = width; this.height = height; this.interpolationDuration = interpolationDuration; this.teleportDuration = teleportDuration; this.glowColorOverride = glowColorOverride; this.billboardConstraints = billboardConstraints; this.overrideBrightness = overrideBrightness; this.overrideBrightnessBlock = overrideBrightnessBlock; this.overrideBrightnessSky = overrideBrightnessSky; this.shadowRadius = shadowRadius; this.shadowStrength = shadowStrength; this.viewRange = viewRange; } public final String toString() { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> toString : (Lcom/moulberry/axiom/displayentity/DisplayEntityObject$GenericDisplayEntityData;)Ljava/lang/String;
/*     */       //   6: areturn
/*     */       // Line number table:
/*     */       //   Java source line number -> byte code offset
/*     */       //   #32	-> 0
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*  32 */       //   0	7	0	this	Lcom/moulberry/axiom/displayentity/DisplayEntityObject$GenericDisplayEntityData; } public float width() { return this.width; } public final int hashCode() { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> hashCode : (Lcom/moulberry/axiom/displayentity/DisplayEntityObject$GenericDisplayEntityData;)I
/*     */       //   6: ireturn
/*     */       // Line number table:
/*     */       //   Java source line number -> byte code offset
/*     */       //   #32	-> 0
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lcom/moulberry/axiom/displayentity/DisplayEntityObject$GenericDisplayEntityData; } public final boolean equals(Object o) { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: aload_1
/*     */       //   2: <illegal opcode> equals : (Lcom/moulberry/axiom/displayentity/DisplayEntityObject$GenericDisplayEntityData;Ljava/lang/Object;)Z
/*     */       //   7: ireturn
/*     */       // Line number table:
/*     */       //   Java source line number -> byte code offset
/*     */       //   #32	-> 0
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	8	0	this	Lcom/moulberry/axiom/displayentity/DisplayEntityObject$GenericDisplayEntityData;
/*  32 */       //   0	8	1	o	Ljava/lang/Object; } public float height() { return this.height; } public int interpolationDuration() { return this.interpolationDuration; } public int teleportDuration() { return this.teleportDuration; } public int glowColorOverride() { return this.glowColorOverride; } public class_8113.class_8114 billboardConstraints() { return this.billboardConstraints; } public boolean overrideBrightness() { return this.overrideBrightness; } public int overrideBrightnessBlock() { return this.overrideBrightnessBlock; } public int overrideBrightnessSky() { return this.overrideBrightnessSky; } public float shadowRadius() { return this.shadowRadius; } public float shadowStrength() { return this.shadowStrength; } public float viewRange() { return this.viewRange; }
/*     */ 
/*     */     
/*     */     public void write(class_2487 compoundTag, boolean entityHasBrightness) {
/*  36 */       class_8113.class_8114.field_42410.encodeStart((DynamicOps)class_2509.field_11560, this.billboardConstraints)
/*  37 */         .result().ifPresent(tag -> compoundTag.method_10566("billboard", tag));
/*  38 */       compoundTag.method_10569("interpolation_duration", this.interpolationDuration);
/*  39 */       compoundTag.method_10569("teleport_duration", this.teleportDuration);
/*  40 */       compoundTag.method_10548("view_range", this.viewRange);
/*  41 */       compoundTag.method_10548("shadow_radius", this.shadowRadius);
/*  42 */       compoundTag.method_10548("shadow_strength", this.shadowStrength);
/*  43 */       compoundTag.method_10548("width", this.width);
/*  44 */       compoundTag.method_10548("height", this.height);
/*  45 */       compoundTag.method_10569("glow_color_override", this.glowColorOverride);
/*  46 */       if (this.overrideBrightness) {
/*  47 */         class_8104.field_42263.encodeStart((DynamicOps)class_2509.field_11560, new class_8104(this.overrideBrightnessBlock, this.overrideBrightnessSky))
/*  48 */           .result().ifPresent(tag -> compoundTag.method_10566("brightness", tag));
/*  49 */       } else if (entityHasBrightness) {
/*  50 */         compoundTag.method_10566("brightness", (class_2520)new class_2487());
/*     */       } 
/*     */     } } public static final class DisplayEntityItemObject extends Record implements DisplayEntityObject { private final class_1799 itemStack; private final class_811 itemDisplayContext; private final DisplayEntityObject.GenericDisplayEntityData genericDisplayEntityData; @Nullable
/*     */     private final class_4590 transformation; @Nullable
/*     */     private final class_8104 brightness;
/*  55 */     public DisplayEntityItemObject(class_1799 itemStack, class_811 itemDisplayContext, DisplayEntityObject.GenericDisplayEntityData genericDisplayEntityData, @Nullable class_4590 transformation, @Nullable class_8104 brightness) { this.itemStack = itemStack; this.itemDisplayContext = itemDisplayContext; this.genericDisplayEntityData = genericDisplayEntityData; this.transformation = transformation; this.brightness = brightness; } public final String toString() { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> toString : (Lcom/moulberry/axiom/displayentity/DisplayEntityObject$DisplayEntityItemObject;)Ljava/lang/String;
/*     */       //   6: areturn
/*     */       // Line number table:
/*     */       //   Java source line number -> byte code offset
/*     */       //   #55	-> 0
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lcom/moulberry/axiom/displayentity/DisplayEntityObject$DisplayEntityItemObject; } public final int hashCode() { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> hashCode : (Lcom/moulberry/axiom/displayentity/DisplayEntityObject$DisplayEntityItemObject;)I
/*     */       //   6: ireturn
/*     */       // Line number table:
/*     */       //   Java source line number -> byte code offset
/*     */       //   #55	-> 0
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lcom/moulberry/axiom/displayentity/DisplayEntityObject$DisplayEntityItemObject; } public final boolean equals(Object o) { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: aload_1
/*     */       //   2: <illegal opcode> equals : (Lcom/moulberry/axiom/displayentity/DisplayEntityObject$DisplayEntityItemObject;Ljava/lang/Object;)Z
/*     */       //   7: ireturn
/*     */       // Line number table:
/*     */       //   Java source line number -> byte code offset
/*     */       //   #55	-> 0
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	8	0	this	Lcom/moulberry/axiom/displayentity/DisplayEntityObject$DisplayEntityItemObject;
/*  55 */       //   0	8	1	o	Ljava/lang/Object; } public class_1799 itemStack() { return this.itemStack; } public class_811 itemDisplayContext() { return this.itemDisplayContext; } public DisplayEntityObject.GenericDisplayEntityData genericDisplayEntityData() { return this.genericDisplayEntityData; } @Nullable public class_4590 transformation() { return this.transformation; } @Nullable public class_8104 brightness() { return this.brightness; }
/*     */ 
/*     */     
/*     */     public String entityType() {
/*  59 */       return "item_display";
/*     */     }
/*     */ 
/*     */     
/*     */     public class_2487 getNbt(boolean entityHasBrightness) {
/*  64 */       class_2487 compoundTag = new class_2487();
/*     */       
/*  66 */       class_2520 item = ItemStackDataHelper.save(this.itemStack);
/*     */       
/*  68 */       compoundTag.method_10566("item", item);
/*  69 */       compoundTag.method_10582("item_display", this.itemDisplayContext.method_15434());
/*     */       
/*  71 */       this.genericDisplayEntityData.write(compoundTag, entityHasBrightness);
/*     */       
/*  73 */       if (this.transformation != null) {
/*  74 */         class_4590.field_42533.encodeStart((DynamicOps)class_2509.field_11560, this.transformation).result().ifPresent(tag -> compoundTag.method_10566("transformation", tag));
/*     */       }
/*     */       
/*  77 */       if (this.brightness != null) {
/*  78 */         class_8104.field_42263.encodeStart((DynamicOps)class_2509.field_11560, new class_8104(this.brightness.comp_1240(), this.brightness.comp_1241()))
/*  79 */           .result().ifPresent(tag -> compoundTag.method_10566("brightness", tag));
/*     */       }
/*     */       
/*  82 */       return compoundTag;
/*     */     } }
/*     */   public static final class DisplayEntityBlockObject extends Record implements DisplayEntityObject { private final class_2680 blockState; private final DisplayEntityObject.GenericDisplayEntityData genericDisplayEntityData;
/*     */     
/*  86 */     public DisplayEntityBlockObject(class_2680 blockState, DisplayEntityObject.GenericDisplayEntityData genericDisplayEntityData) { this.blockState = blockState; this.genericDisplayEntityData = genericDisplayEntityData; } public final String toString() { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> toString : (Lcom/moulberry/axiom/displayentity/DisplayEntityObject$DisplayEntityBlockObject;)Ljava/lang/String;
/*     */       //   6: areturn
/*     */       // Line number table:
/*     */       //   Java source line number -> byte code offset
/*     */       //   #86	-> 0
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lcom/moulberry/axiom/displayentity/DisplayEntityObject$DisplayEntityBlockObject; } public final int hashCode() { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> hashCode : (Lcom/moulberry/axiom/displayentity/DisplayEntityObject$DisplayEntityBlockObject;)I
/*     */       //   6: ireturn
/*     */       // Line number table:
/*     */       //   Java source line number -> byte code offset
/*     */       //   #86	-> 0
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lcom/moulberry/axiom/displayentity/DisplayEntityObject$DisplayEntityBlockObject; } public final boolean equals(Object o) { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: aload_1
/*     */       //   2: <illegal opcode> equals : (Lcom/moulberry/axiom/displayentity/DisplayEntityObject$DisplayEntityBlockObject;Ljava/lang/Object;)Z
/*     */       //   7: ireturn
/*     */       // Line number table:
/*     */       //   Java source line number -> byte code offset
/*     */       //   #86	-> 0
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	8	0	this	Lcom/moulberry/axiom/displayentity/DisplayEntityObject$DisplayEntityBlockObject;
/*  86 */       //   0	8	1	o	Ljava/lang/Object; } public class_2680 blockState() { return this.blockState; } public DisplayEntityObject.GenericDisplayEntityData genericDisplayEntityData() { return this.genericDisplayEntityData; }
/*     */     
/*     */     public String entityType() {
/*  89 */       return "block_display";
/*     */     }
/*     */ 
/*     */     
/*     */     public class_2487 getNbt(boolean entityHasBrightness) {
/*  94 */       class_2487 compoundTag = new class_2487();
/*     */       
/*  96 */       compoundTag.method_10566("block_state", (class_2520)class_2512.method_10686(this.blockState));
/*     */       
/*  98 */       this.genericDisplayEntityData.write(compoundTag, entityHasBrightness);
/*     */       
/* 100 */       return compoundTag;
/*     */     } }
/*     */   public static final class DisplayEntityTextObject extends Record implements DisplayEntityObject { private final String text; private final boolean defaultBackground; private final int background; private final int lineWidth; private final class_8113.class_8123.class_8124 alignment; private final boolean seeThrough; private final boolean shadow; private final int textOpacity; private final DisplayEntityObject.GenericDisplayEntityData genericDisplayEntityData;
/*     */     
/* 104 */     public DisplayEntityTextObject(String text, boolean defaultBackground, int background, int lineWidth, class_8113.class_8123.class_8124 alignment, boolean seeThrough, boolean shadow, int textOpacity, DisplayEntityObject.GenericDisplayEntityData genericDisplayEntityData) { this.text = text; this.defaultBackground = defaultBackground; this.background = background; this.lineWidth = lineWidth; this.alignment = alignment; this.seeThrough = seeThrough; this.shadow = shadow; this.textOpacity = textOpacity; this.genericDisplayEntityData = genericDisplayEntityData; } public final String toString() { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> toString : (Lcom/moulberry/axiom/displayentity/DisplayEntityObject$DisplayEntityTextObject;)Ljava/lang/String;
/*     */       //   6: areturn
/*     */       // Line number table:
/*     */       //   Java source line number -> byte code offset
/*     */       //   #104	-> 0
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lcom/moulberry/axiom/displayentity/DisplayEntityObject$DisplayEntityTextObject; } public final int hashCode() { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> hashCode : (Lcom/moulberry/axiom/displayentity/DisplayEntityObject$DisplayEntityTextObject;)I
/*     */       //   6: ireturn
/*     */       // Line number table:
/*     */       //   Java source line number -> byte code offset
/*     */       //   #104	-> 0
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lcom/moulberry/axiom/displayentity/DisplayEntityObject$DisplayEntityTextObject; } public final boolean equals(Object o) { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: aload_1
/*     */       //   2: <illegal opcode> equals : (Lcom/moulberry/axiom/displayentity/DisplayEntityObject$DisplayEntityTextObject;Ljava/lang/Object;)Z
/*     */       //   7: ireturn
/*     */       // Line number table:
/*     */       //   Java source line number -> byte code offset
/*     */       //   #104	-> 0
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	8	0	this	Lcom/moulberry/axiom/displayentity/DisplayEntityObject$DisplayEntityTextObject;
/* 104 */       //   0	8	1	o	Ljava/lang/Object; } public String text() { return this.text; } public boolean defaultBackground() { return this.defaultBackground; } public int background() { return this.background; } public int lineWidth() { return this.lineWidth; } public class_8113.class_8123.class_8124 alignment() { return this.alignment; } public boolean seeThrough() { return this.seeThrough; } public boolean shadow() { return this.shadow; } public int textOpacity() { return this.textOpacity; } public DisplayEntityObject.GenericDisplayEntityData genericDisplayEntityData() { return this.genericDisplayEntityData; }
/*     */ 
/*     */ 
/*     */     
/*     */     public String entityType() {
/* 109 */       return "text_display";
/*     */     }
/*     */ 
/*     */     
/*     */     public class_2487 getNbt(boolean entityHasBrightness) {
/* 114 */       class_2487 compoundTag = new class_2487();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/*     */       try {
/* 125 */         class_2561.class_2562.method_10877(this.text, (class_7225.class_7874)(class_310.method_1551()).field_1724.method_56673());
/*     */ 
/*     */ 
/*     */         
/* 129 */         compoundTag.method_10582("text", this.text);
/* 130 */       } catch (Exception e) {
/* 131 */         compoundTag.method_10582("text", "{\"text\": \"" + this.text.replace("\"", "\\\"") + "\"}");
/*     */       } 
/*     */ 
/*     */       
/* 135 */       compoundTag.method_10569("line_width", this.lineWidth);
/* 136 */       compoundTag.method_10569("background", this.background);
/* 137 */       compoundTag.method_10567("text_opacity", (byte)this.textOpacity);
/* 138 */       compoundTag.method_10556("shadow", this.shadow);
/* 139 */       compoundTag.method_10556("see_through", this.seeThrough);
/* 140 */       compoundTag.method_10556("default_background", this.defaultBackground);
/* 141 */       class_8113.class_8123.class_8124.field_42453.encodeStart((DynamicOps)class_2509.field_11560, this.alignment)
/* 142 */         .result().ifPresent(tag -> compoundTag.method_10566("alignment", tag));
/*     */       
/* 144 */       this.genericDisplayEntityData.write(compoundTag, entityHasBrightness);
/*     */       
/* 146 */       return compoundTag;
/*     */     } }
/*     */ 
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\displayentity\DisplayEntityObject.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */