/*    */ package com.moulberry.axiom.displayentity;
/*    */ 
/*    */ import com.mojang.serialization.DynamicOps;
/*    */ import com.moulberry.axiom.utils.ItemStackDataHelper;
/*    */ import net.minecraft.class_1799;
/*    */ import net.minecraft.class_2487;
/*    */ import net.minecraft.class_2509;
/*    */ import net.minecraft.class_2520;
/*    */ import net.minecraft.class_4590;
/*    */ import net.minecraft.class_8104;
/*    */ import net.minecraft.class_811;
/*    */ import org.jetbrains.annotations.Nullable;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public final class DisplayEntityItemObject
/*    */   extends Record
/*    */   implements DisplayEntityObject
/*    */ {
/*    */   private final class_1799 itemStack;
/*    */   private final class_811 itemDisplayContext;
/*    */   private final DisplayEntityObject.GenericDisplayEntityData genericDisplayEntityData;
/*    */   @Nullable
/*    */   private final class_4590 transformation;
/*    */   @Nullable
/*    */   private final class_8104 brightness;
/*    */   
/*    */   public final String toString() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> toString : (Lcom/moulberry/axiom/displayentity/DisplayEntityObject$DisplayEntityItemObject;)Ljava/lang/String;
/*    */     //   6: areturn
/*    */     // Line number table:
/*    */     //   Java source line number -> byte code offset
/*    */     //   #55	-> 0
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lcom/moulberry/axiom/displayentity/DisplayEntityObject$DisplayEntityItemObject;
/*    */   }
/*    */   
/*    */   public final int hashCode() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lcom/moulberry/axiom/displayentity/DisplayEntityObject$DisplayEntityItemObject;)I
/*    */     //   6: ireturn
/*    */     // Line number table:
/*    */     //   Java source line number -> byte code offset
/*    */     //   #55	-> 0
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lcom/moulberry/axiom/displayentity/DisplayEntityObject$DisplayEntityItemObject;
/*    */   }
/*    */   
/*    */   public final boolean equals(Object o) {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lcom/moulberry/axiom/displayentity/DisplayEntityObject$DisplayEntityItemObject;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Line number table:
/*    */     //   Java source line number -> byte code offset
/*    */     //   #55	-> 0
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lcom/moulberry/axiom/displayentity/DisplayEntityObject$DisplayEntityItemObject;
/*    */     //   0	8	1	o	Ljava/lang/Object;
/*    */   }
/*    */   
/*    */   public DisplayEntityItemObject(class_1799 itemStack, class_811 itemDisplayContext, DisplayEntityObject.GenericDisplayEntityData genericDisplayEntityData, @Nullable class_4590 transformation, @Nullable class_8104 brightness) {
/* 55 */     this.itemStack = itemStack; this.itemDisplayContext = itemDisplayContext; this.genericDisplayEntityData = genericDisplayEntityData; this.transformation = transformation; this.brightness = brightness; } public class_1799 itemStack() { return this.itemStack; } public class_811 itemDisplayContext() { return this.itemDisplayContext; } public DisplayEntityObject.GenericDisplayEntityData genericDisplayEntityData() { return this.genericDisplayEntityData; } @Nullable public class_4590 transformation() { return this.transformation; } @Nullable public class_8104 brightness() { return this.brightness; }
/*    */ 
/*    */   
/*    */   public String entityType() {
/* 59 */     return "item_display";
/*    */   }
/*    */ 
/*    */   
/*    */   public class_2487 getNbt(boolean entityHasBrightness) {
/* 64 */     class_2487 compoundTag = new class_2487();
/*    */     
/* 66 */     class_2520 item = ItemStackDataHelper.save(this.itemStack);
/*    */     
/* 68 */     compoundTag.method_10566("item", item);
/* 69 */     compoundTag.method_10582("item_display", this.itemDisplayContext.method_15434());
/*    */     
/* 71 */     this.genericDisplayEntityData.write(compoundTag, entityHasBrightness);
/*    */     
/* 73 */     if (this.transformation != null) {
/* 74 */       class_4590.field_42533.encodeStart((DynamicOps)class_2509.field_11560, this.transformation).result().ifPresent(tag -> compoundTag.method_10566("transformation", tag));
/*    */     }
/*    */     
/* 77 */     if (this.brightness != null) {
/* 78 */       class_8104.field_42263.encodeStart((DynamicOps)class_2509.field_11560, new class_8104(this.brightness.comp_1240(), this.brightness.comp_1241()))
/* 79 */         .result().ifPresent(tag -> compoundTag.method_10566("brightness", tag));
/*    */     }
/*    */     
/* 82 */     return compoundTag;
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\displayentity\DisplayEntityObject$DisplayEntityItemObject.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */