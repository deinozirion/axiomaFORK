/*     */ package com.moulberry.axiom.world_properties;
/*     */ 
/*     */ import com.moulberry.axiom.world_properties.client.ClientWorldProperty;
/*     */ import com.moulberry.axiom.world_properties.client.ClientWorldPropertyButtonArray;
/*     */ import java.util.List;
/*     */ import net.minecraft.class_2540;
/*     */ import net.minecraft.class_2960;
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
/*     */ public final class ButtonArray
/*     */   extends Record
/*     */   implements WorldPropertyWidgetType<Integer>
/*     */ {
/*     */   private final List<String> otherButtons;
/*     */   
/*     */   public ButtonArray(List<String> otherButtons) {
/* 116 */     this.otherButtons = otherButtons; } public final String toString() { // Byte code:
/*     */     //   0: aload_0
/*     */     //   1: <illegal opcode> toString : (Lcom/moulberry/axiom/world_properties/WorldPropertyWidgetType$ButtonArray;)Ljava/lang/String;
/*     */     //   6: areturn
/*     */     // Line number table:
/*     */     //   Java source line number -> byte code offset
/*     */     //   #116	-> 0
/*     */     // Local variable table:
/*     */     //   start	length	slot	name	descriptor
/* 116 */     //   0	7	0	this	Lcom/moulberry/axiom/world_properties/WorldPropertyWidgetType$ButtonArray; } public List<String> otherButtons() { return this.otherButtons; }
/*     */   public final int hashCode() { // Byte code:
/*     */     //   0: aload_0
/*     */     //   1: <illegal opcode> hashCode : (Lcom/moulberry/axiom/world_properties/WorldPropertyWidgetType$ButtonArray;)I
/*     */     //   6: ireturn
/*     */     // Line number table:
/*     */     //   Java source line number -> byte code offset
/*     */     //   #116	-> 0
/*     */     // Local variable table:
/*     */     //   start	length	slot	name	descriptor
/*     */     //   0	7	0	this	Lcom/moulberry/axiom/world_properties/WorldPropertyWidgetType$ButtonArray; }
/*     */   public final boolean equals(Object o) { // Byte code:
/*     */     //   0: aload_0
/*     */     //   1: aload_1
/*     */     //   2: <illegal opcode> equals : (Lcom/moulberry/axiom/world_properties/WorldPropertyWidgetType$ButtonArray;Ljava/lang/Object;)Z
/*     */     //   7: ireturn
/*     */     // Line number table:
/*     */     //   Java source line number -> byte code offset
/*     */     //   #116	-> 0
/*     */     // Local variable table:
/*     */     //   start	length	slot	name	descriptor
/*     */     //   0	8	0	this	Lcom/moulberry/axiom/world_properties/WorldPropertyWidgetType$ButtonArray;
/*     */     //   0	8	1	o	Ljava/lang/Object; } public WorldPropertyDataType<Integer> dataType() {
/* 119 */     return WorldPropertyDataType.INTEGER;
/*     */   }
/*     */ 
/*     */   
/*     */   public ClientWorldProperty<Integer> create(class_2960 id, String name, boolean localizeName, byte[] data) {
/* 124 */     return (ClientWorldProperty<Integer>)new ClientWorldPropertyButtonArray(id, name, localizeName, this.otherButtons);
/*     */   }
/*     */ 
/*     */   
/*     */   public void write(class_2540 friendlyByteBuf) {
/* 129 */     friendlyByteBuf.method_10804(5);
/* 130 */     friendlyByteBuf.method_34062(this.otherButtons, class_2540::method_10814);
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\world_properties\WorldPropertyWidgetType$ButtonArray.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */