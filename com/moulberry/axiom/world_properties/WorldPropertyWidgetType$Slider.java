/*    */ package com.moulberry.axiom.world_properties;
/*    */ 
/*    */ import com.moulberry.axiom.world_properties.client.ClientWorldProperty;
/*    */ import com.moulberry.axiom.world_properties.client.ClientWorldPropertySlider;
/*    */ import net.minecraft.class_2540;
/*    */ import net.minecraft.class_2960;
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
/*    */ 
/*    */ 
/*    */ public final class Slider
/*    */   extends Record
/*    */   implements WorldPropertyWidgetType<Integer>
/*    */ {
/*    */   private final int min;
/*    */   private final int max;
/*    */   
/*    */   public final String toString() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> toString : (Lcom/moulberry/axiom/world_properties/WorldPropertyWidgetType$Slider;)Ljava/lang/String;
/*    */     //   6: areturn
/*    */     // Line number table:
/*    */     //   Java source line number -> byte code offset
/*    */     //   #46	-> 0
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lcom/moulberry/axiom/world_properties/WorldPropertyWidgetType$Slider;
/*    */   }
/*    */   
/*    */   public final int hashCode() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lcom/moulberry/axiom/world_properties/WorldPropertyWidgetType$Slider;)I
/*    */     //   6: ireturn
/*    */     // Line number table:
/*    */     //   Java source line number -> byte code offset
/*    */     //   #46	-> 0
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lcom/moulberry/axiom/world_properties/WorldPropertyWidgetType$Slider;
/*    */   }
/*    */   
/*    */   public final boolean equals(Object o) {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lcom/moulberry/axiom/world_properties/WorldPropertyWidgetType$Slider;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Line number table:
/*    */     //   Java source line number -> byte code offset
/*    */     //   #46	-> 0
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lcom/moulberry/axiom/world_properties/WorldPropertyWidgetType$Slider;
/*    */     //   0	8	1	o	Ljava/lang/Object;
/*    */   }
/*    */   
/*    */   public Slider(int min, int max) {
/* 46 */     this.min = min; this.max = max; } public int min() { return this.min; } public int max() { return this.max; }
/*    */   
/*    */   public WorldPropertyDataType<Integer> dataType() {
/* 49 */     return WorldPropertyDataType.INTEGER;
/*    */   }
/*    */ 
/*    */   
/*    */   public ClientWorldProperty<Integer> create(class_2960 id, String name, boolean localizeName, byte[] data) {
/* 54 */     return (ClientWorldProperty<Integer>)new ClientWorldPropertySlider(id, name, localizeName, dataType().deserialize(data), this.min, this.max);
/*    */   }
/*    */ 
/*    */   
/*    */   public void write(class_2540 friendlyByteBuf) {
/* 59 */     friendlyByteBuf.method_10804(1);
/* 60 */     friendlyByteBuf.method_53002(this.min);
/* 61 */     friendlyByteBuf.method_53002(this.max);
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\world_properties\WorldPropertyWidgetType$Slider.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */