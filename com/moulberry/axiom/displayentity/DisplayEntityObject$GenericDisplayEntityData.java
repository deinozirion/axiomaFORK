/*    */ package com.moulberry.axiom.displayentity;
/*    */ 
/*    */ import net.minecraft.class_2487;
/*    */ import net.minecraft.class_2520;
/*    */ 
/*    */ public final class GenericDisplayEntityData extends Record {
/*    */   private final float width;
/*    */   private final float height;
/*    */   private final int interpolationDuration;
/*    */   private final int teleportDuration;
/*    */   private final int glowColorOverride;
/*    */   private final class_8113.class_8114 billboardConstraints;
/*    */   private final boolean overrideBrightness;
/*    */   private final int overrideBrightnessBlock;
/*    */   private final int overrideBrightnessSky;
/*    */   private final float shadowRadius;
/*    */   private final float shadowStrength;
/*    */   private final float viewRange;
/*    */   
/*    */   public final String toString() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> toString : (Lcom/moulberry/axiom/displayentity/DisplayEntityObject$GenericDisplayEntityData;)Ljava/lang/String;
/*    */     //   6: areturn
/*    */     // Line number table:
/*    */     //   Java source line number -> byte code offset
/*    */     //   #32	-> 0
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lcom/moulberry/axiom/displayentity/DisplayEntityObject$GenericDisplayEntityData;
/*    */   }
/*    */   
/*    */   public final int hashCode() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lcom/moulberry/axiom/displayentity/DisplayEntityObject$GenericDisplayEntityData;)I
/*    */     //   6: ireturn
/*    */     // Line number table:
/*    */     //   Java source line number -> byte code offset
/*    */     //   #32	-> 0
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lcom/moulberry/axiom/displayentity/DisplayEntityObject$GenericDisplayEntityData;
/*    */   }
/*    */   
/*    */   public final boolean equals(Object o) {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lcom/moulberry/axiom/displayentity/DisplayEntityObject$GenericDisplayEntityData;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Line number table:
/*    */     //   Java source line number -> byte code offset
/*    */     //   #32	-> 0
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lcom/moulberry/axiom/displayentity/DisplayEntityObject$GenericDisplayEntityData;
/*    */     //   0	8	1	o	Ljava/lang/Object;
/*    */   }
/*    */   
/* 32 */   public GenericDisplayEntityData(float width, float height, int interpolationDuration, int teleportDuration, int glowColorOverride, class_8113.class_8114 billboardConstraints, boolean overrideBrightness, int overrideBrightnessBlock, int overrideBrightnessSky, float shadowRadius, float shadowStrength, float viewRange) { this.width = width; this.height = height; this.interpolationDuration = interpolationDuration; this.teleportDuration = teleportDuration; this.glowColorOverride = glowColorOverride; this.billboardConstraints = billboardConstraints; this.overrideBrightness = overrideBrightness; this.overrideBrightnessBlock = overrideBrightnessBlock; this.overrideBrightnessSky = overrideBrightnessSky; this.shadowRadius = shadowRadius; this.shadowStrength = shadowStrength; this.viewRange = viewRange; } public float width() { return this.width; } public float height() { return this.height; } public int interpolationDuration() { return this.interpolationDuration; } public int teleportDuration() { return this.teleportDuration; } public int glowColorOverride() { return this.glowColorOverride; } public class_8113.class_8114 billboardConstraints() { return this.billboardConstraints; } public boolean overrideBrightness() { return this.overrideBrightness; } public int overrideBrightnessBlock() { return this.overrideBrightnessBlock; } public int overrideBrightnessSky() { return this.overrideBrightnessSky; } public float shadowRadius() { return this.shadowRadius; } public float shadowStrength() { return this.shadowStrength; } public float viewRange() { return this.viewRange; }
/*    */ 
/*    */   
/*    */   public void write(class_2487 compoundTag, boolean entityHasBrightness) {
/* 36 */     class_8113.class_8114.field_42410.encodeStart((DynamicOps)class_2509.field_11560, this.billboardConstraints)
/* 37 */       .result().ifPresent(tag -> compoundTag.method_10566("billboard", tag));
/* 38 */     compoundTag.method_10569("interpolation_duration", this.interpolationDuration);
/* 39 */     compoundTag.method_10569("teleport_duration", this.teleportDuration);
/* 40 */     compoundTag.method_10548("view_range", this.viewRange);
/* 41 */     compoundTag.method_10548("shadow_radius", this.shadowRadius);
/* 42 */     compoundTag.method_10548("shadow_strength", this.shadowStrength);
/* 43 */     compoundTag.method_10548("width", this.width);
/* 44 */     compoundTag.method_10548("height", this.height);
/* 45 */     compoundTag.method_10569("glow_color_override", this.glowColorOverride);
/* 46 */     if (this.overrideBrightness) {
/* 47 */       class_8104.field_42263.encodeStart((DynamicOps)class_2509.field_11560, new class_8104(this.overrideBrightnessBlock, this.overrideBrightnessSky))
/* 48 */         .result().ifPresent(tag -> compoundTag.method_10566("brightness", tag));
/* 49 */     } else if (entityHasBrightness) {
/* 50 */       compoundTag.method_10566("brightness", (class_2520)new class_2487());
/*    */     } 
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\displayentity\DisplayEntityObject$GenericDisplayEntityData.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */