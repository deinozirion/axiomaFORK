/*     */ package com.moulberry.axiom.displayentity;
/*     */ 
/*     */ import com.mojang.serialization.DynamicOps;
/*     */ import net.minecraft.class_2487;
/*     */ import net.minecraft.class_2509;
/*     */ import net.minecraft.class_2520;
/*     */ import net.minecraft.class_2561;
/*     */ import net.minecraft.class_310;
/*     */ import net.minecraft.class_7225;
/*     */ import net.minecraft.class_8113;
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
/*     */ public final class DisplayEntityTextObject
/*     */   extends Record
/*     */   implements DisplayEntityObject
/*     */ {
/*     */   private final String text;
/*     */   private final boolean defaultBackground;
/*     */   private final int background;
/*     */   private final int lineWidth;
/*     */   private final class_8113.class_8123.class_8124 alignment;
/*     */   private final boolean seeThrough;
/*     */   private final boolean shadow;
/*     */   private final int textOpacity;
/*     */   private final DisplayEntityObject.GenericDisplayEntityData genericDisplayEntityData;
/*     */   
/*     */   public final String toString() {
/*     */     // Byte code:
/*     */     //   0: aload_0
/*     */     //   1: <illegal opcode> toString : (Lcom/moulberry/axiom/displayentity/DisplayEntityObject$DisplayEntityTextObject;)Ljava/lang/String;
/*     */     //   6: areturn
/*     */     // Line number table:
/*     */     //   Java source line number -> byte code offset
/*     */     //   #104	-> 0
/*     */     // Local variable table:
/*     */     //   start	length	slot	name	descriptor
/*     */     //   0	7	0	this	Lcom/moulberry/axiom/displayentity/DisplayEntityObject$DisplayEntityTextObject;
/*     */   }
/*     */   
/*     */   public final int hashCode() {
/*     */     // Byte code:
/*     */     //   0: aload_0
/*     */     //   1: <illegal opcode> hashCode : (Lcom/moulberry/axiom/displayentity/DisplayEntityObject$DisplayEntityTextObject;)I
/*     */     //   6: ireturn
/*     */     // Line number table:
/*     */     //   Java source line number -> byte code offset
/*     */     //   #104	-> 0
/*     */     // Local variable table:
/*     */     //   start	length	slot	name	descriptor
/*     */     //   0	7	0	this	Lcom/moulberry/axiom/displayentity/DisplayEntityObject$DisplayEntityTextObject;
/*     */   }
/*     */   
/*     */   public final boolean equals(Object o) {
/*     */     // Byte code:
/*     */     //   0: aload_0
/*     */     //   1: aload_1
/*     */     //   2: <illegal opcode> equals : (Lcom/moulberry/axiom/displayentity/DisplayEntityObject$DisplayEntityTextObject;Ljava/lang/Object;)Z
/*     */     //   7: ireturn
/*     */     // Line number table:
/*     */     //   Java source line number -> byte code offset
/*     */     //   #104	-> 0
/*     */     // Local variable table:
/*     */     //   start	length	slot	name	descriptor
/*     */     //   0	8	0	this	Lcom/moulberry/axiom/displayentity/DisplayEntityObject$DisplayEntityTextObject;
/*     */     //   0	8	1	o	Ljava/lang/Object;
/*     */   }
/*     */   
/*     */   public DisplayEntityTextObject(String text, boolean defaultBackground, int background, int lineWidth, class_8113.class_8123.class_8124 alignment, boolean seeThrough, boolean shadow, int textOpacity, DisplayEntityObject.GenericDisplayEntityData genericDisplayEntityData) {
/* 104 */     this.text = text; this.defaultBackground = defaultBackground; this.background = background; this.lineWidth = lineWidth; this.alignment = alignment; this.seeThrough = seeThrough; this.shadow = shadow; this.textOpacity = textOpacity; this.genericDisplayEntityData = genericDisplayEntityData; } public String text() { return this.text; } public boolean defaultBackground() { return this.defaultBackground; } public int background() { return this.background; } public int lineWidth() { return this.lineWidth; } public class_8113.class_8123.class_8124 alignment() { return this.alignment; } public boolean seeThrough() { return this.seeThrough; } public boolean shadow() { return this.shadow; } public int textOpacity() { return this.textOpacity; } public DisplayEntityObject.GenericDisplayEntityData genericDisplayEntityData() { return this.genericDisplayEntityData; }
/*     */ 
/*     */ 
/*     */   
/*     */   public String entityType() {
/* 109 */     return "text_display";
/*     */   }
/*     */ 
/*     */   
/*     */   public class_2487 getNbt(boolean entityHasBrightness) {
/* 114 */     class_2487 compoundTag = new class_2487();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     try {
/* 125 */       class_2561.class_2562.method_10877(this.text, (class_7225.class_7874)(class_310.method_1551()).field_1724.method_56673());
/*     */ 
/*     */ 
/*     */       
/* 129 */       compoundTag.method_10582("text", this.text);
/* 130 */     } catch (Exception e) {
/* 131 */       compoundTag.method_10582("text", "{\"text\": \"" + this.text.replace("\"", "\\\"") + "\"}");
/*     */     } 
/*     */ 
/*     */     
/* 135 */     compoundTag.method_10569("line_width", this.lineWidth);
/* 136 */     compoundTag.method_10569("background", this.background);
/* 137 */     compoundTag.method_10567("text_opacity", (byte)this.textOpacity);
/* 138 */     compoundTag.method_10556("shadow", this.shadow);
/* 139 */     compoundTag.method_10556("see_through", this.seeThrough);
/* 140 */     compoundTag.method_10556("default_background", this.defaultBackground);
/* 141 */     class_8113.class_8123.class_8124.field_42453.encodeStart((DynamicOps)class_2509.field_11560, this.alignment)
/* 142 */       .result().ifPresent(tag -> compoundTag.method_10566("alignment", tag));
/*     */     
/* 144 */     this.genericDisplayEntityData.write(compoundTag, entityHasBrightness);
/*     */     
/* 146 */     return compoundTag;
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\displayentity\DisplayEntityObject$DisplayEntityTextObject.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */