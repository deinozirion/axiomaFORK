/*     */ package com.moulberry.axiom.world_properties;
/*     */ import com.moulberry.axiom.world_properties.client.ClientWorldProperty;
/*     */ import com.moulberry.axiom.world_properties.client.ClientWorldPropertyTime;
/*     */ import java.util.List;
/*     */ import net.minecraft.class_2540;
/*     */ import net.minecraft.class_2960;
/*     */ import net.minecraft.class_3902;
/*     */ 
/*     */ public interface WorldPropertyWidgetType<T> {
/*     */   WorldPropertyDataType<T> dataType();
/*     */   
/*     */   ClientWorldProperty<T> create(class_2960 paramclass_2960, String paramString, boolean paramBoolean, byte[] paramArrayOfbyte);
/*     */   
/*     */   void write(class_2540 paramclass_2540);
/*     */   
/*     */   static WorldPropertyWidgetType<?> read(class_2540 friendlyByteBuf) {
/*  17 */     int type = friendlyByteBuf.method_10816();
/*  18 */     switch (type) { case 0: 
/*     */       case 1: 
/*     */       case 2: 
/*     */       case 3: 
/*     */       case 4:
/*     */       
/*     */       case 5:
/*  25 */        }  throw new RuntimeException("Unknown widget type: " + type);
/*     */   }
/*     */ 
/*     */   
/*  29 */   public static final WorldPropertyWidgetType<Boolean> CHECKBOX = new WorldPropertyWidgetType<Boolean>()
/*     */     {
/*     */       public WorldPropertyDataType<Boolean> dataType() {
/*  32 */         return WorldPropertyDataType.BOOLEAN;
/*     */       }
/*     */ 
/*     */       
/*     */       public ClientWorldProperty<Boolean> create(class_2960 id, String name, boolean localizeName, byte[] data) {
/*  37 */         return (ClientWorldProperty<Boolean>)new ClientWorldPropertyCheckbox(id, name, localizeName, dataType().deserialize(data));
/*     */       }
/*     */ 
/*     */       
/*     */       public void write(class_2540 friendlyByteBuf) {
/*  42 */         friendlyByteBuf.method_10804(0);
/*     */       }
/*     */     };
/*     */   public static final class Slider extends Record implements WorldPropertyWidgetType<Integer> { private final int min; private final int max;
/*  46 */     public Slider(int min, int max) { this.min = min; this.max = max; } public final String toString() { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> toString : (Lcom/moulberry/axiom/world_properties/WorldPropertyWidgetType$Slider;)Ljava/lang/String;
/*     */       //   6: areturn
/*     */       // Line number table:
/*     */       //   Java source line number -> byte code offset
/*     */       //   #46	-> 0
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*  46 */       //   0	7	0	this	Lcom/moulberry/axiom/world_properties/WorldPropertyWidgetType$Slider; } public int min() { return this.min; } public final int hashCode() { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> hashCode : (Lcom/moulberry/axiom/world_properties/WorldPropertyWidgetType$Slider;)I
/*     */       //   6: ireturn
/*     */       // Line number table:
/*     */       //   Java source line number -> byte code offset
/*     */       //   #46	-> 0
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lcom/moulberry/axiom/world_properties/WorldPropertyWidgetType$Slider; } public final boolean equals(Object o) { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: aload_1
/*     */       //   2: <illegal opcode> equals : (Lcom/moulberry/axiom/world_properties/WorldPropertyWidgetType$Slider;Ljava/lang/Object;)Z
/*     */       //   7: ireturn
/*     */       // Line number table:
/*     */       //   Java source line number -> byte code offset
/*     */       //   #46	-> 0
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	8	0	this	Lcom/moulberry/axiom/world_properties/WorldPropertyWidgetType$Slider;
/*  46 */       //   0	8	1	o	Ljava/lang/Object; } public int max() { return this.max; }
/*     */     
/*     */     public WorldPropertyDataType<Integer> dataType() {
/*  49 */       return WorldPropertyDataType.INTEGER;
/*     */     }
/*     */ 
/*     */     
/*     */     public ClientWorldProperty<Integer> create(class_2960 id, String name, boolean localizeName, byte[] data) {
/*  54 */       return (ClientWorldProperty<Integer>)new ClientWorldPropertySlider(id, name, localizeName, dataType().deserialize(data), this.min, this.max);
/*     */     }
/*     */ 
/*     */     
/*     */     public void write(class_2540 friendlyByteBuf) {
/*  59 */       friendlyByteBuf.method_10804(1);
/*  60 */       friendlyByteBuf.method_53002(this.min);
/*  61 */       friendlyByteBuf.method_53002(this.max);
/*     */     } }
/*     */ 
/*     */   
/*  65 */   public static final WorldPropertyWidgetType<String> TEXTBOX = new WorldPropertyWidgetType<String>()
/*     */     {
/*     */       public WorldPropertyDataType<String> dataType() {
/*  68 */         return WorldPropertyDataType.STRING;
/*     */       }
/*     */ 
/*     */       
/*     */       public ClientWorldProperty<String> create(class_2960 id, String name, boolean localizeName, byte[] data) {
/*  73 */         return (ClientWorldProperty<String>)new ClientWorldPropertyTextbox(id, name, localizeName, dataType().deserialize(data));
/*     */       }
/*     */ 
/*     */       
/*     */       public void write(class_2540 friendlyByteBuf) {
/*  78 */         friendlyByteBuf.method_10804(2);
/*     */       }
/*     */     };
/*     */   
/*  82 */   public static final WorldPropertyWidgetType<class_3902> TIME = new WorldPropertyWidgetType<class_3902>()
/*     */     {
/*     */       public WorldPropertyDataType<class_3902> dataType() {
/*  85 */         return WorldPropertyDataType.EMPTY;
/*     */       }
/*     */ 
/*     */       
/*     */       public ClientWorldProperty<class_3902> create(class_2960 id, String name, boolean localizeName, byte[] data) {
/*  90 */         return (ClientWorldProperty<class_3902>)new ClientWorldPropertyTime(id, name, localizeName);
/*     */       }
/*     */ 
/*     */       
/*     */       public void write(class_2540 friendlyByteBuf) {
/*  95 */         friendlyByteBuf.method_10804(3);
/*     */       }
/*     */     };
/*     */   
/*  99 */   public static final WorldPropertyWidgetType<class_3902> BUTTON = new WorldPropertyWidgetType<class_3902>()
/*     */     {
/*     */       public WorldPropertyDataType<class_3902> dataType() {
/* 102 */         return WorldPropertyDataType.EMPTY;
/*     */       }
/*     */ 
/*     */       
/*     */       public ClientWorldProperty<class_3902> create(class_2960 id, String name, boolean localizeName, byte[] data) {
/* 107 */         return (ClientWorldProperty<class_3902>)new ClientWorldPropertyButton(id, name, localizeName);
/*     */       }
/*     */ 
/*     */       
/*     */       public void write(class_2540 friendlyByteBuf) {
/* 112 */         friendlyByteBuf.method_10804(4);
/*     */       }
/*     */     };
/*     */   public static final class ButtonArray extends Record implements WorldPropertyWidgetType<Integer> { private final List<String> otherButtons;
/* 116 */     public ButtonArray(List<String> otherButtons) { this.otherButtons = otherButtons; } public final String toString() { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> toString : (Lcom/moulberry/axiom/world_properties/WorldPropertyWidgetType$ButtonArray;)Ljava/lang/String;
/*     */       //   6: areturn
/*     */       // Line number table:
/*     */       //   Java source line number -> byte code offset
/*     */       //   #116	-> 0
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lcom/moulberry/axiom/world_properties/WorldPropertyWidgetType$ButtonArray; } public final int hashCode() { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> hashCode : (Lcom/moulberry/axiom/world_properties/WorldPropertyWidgetType$ButtonArray;)I
/*     */       //   6: ireturn
/*     */       // Line number table:
/*     */       //   Java source line number -> byte code offset
/*     */       //   #116	-> 0
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lcom/moulberry/axiom/world_properties/WorldPropertyWidgetType$ButtonArray; } public final boolean equals(Object o) { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: aload_1
/*     */       //   2: <illegal opcode> equals : (Lcom/moulberry/axiom/world_properties/WorldPropertyWidgetType$ButtonArray;Ljava/lang/Object;)Z
/*     */       //   7: ireturn
/*     */       // Line number table:
/*     */       //   Java source line number -> byte code offset
/*     */       //   #116	-> 0
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	8	0	this	Lcom/moulberry/axiom/world_properties/WorldPropertyWidgetType$ButtonArray;
/* 116 */       //   0	8	1	o	Ljava/lang/Object; } public List<String> otherButtons() { return this.otherButtons; }
/*     */     
/*     */     public WorldPropertyDataType<Integer> dataType() {
/* 119 */       return WorldPropertyDataType.INTEGER;
/*     */     }
/*     */ 
/*     */     
/*     */     public ClientWorldProperty<Integer> create(class_2960 id, String name, boolean localizeName, byte[] data) {
/* 124 */       return (ClientWorldProperty<Integer>)new ClientWorldPropertyButtonArray(id, name, localizeName, this.otherButtons);
/*     */     }
/*     */ 
/*     */     
/*     */     public void write(class_2540 friendlyByteBuf) {
/* 129 */       friendlyByteBuf.method_10804(5);
/* 130 */       friendlyByteBuf.method_34062(this.otherButtons, class_2540::method_10814);
/*     */     } }
/*     */ 
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\world_properties\WorldPropertyWidgetType.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */