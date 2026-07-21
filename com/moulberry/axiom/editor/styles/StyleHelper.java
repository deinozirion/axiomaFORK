/*     */ package com.moulberry.axiom.editor.styles;
/*     */ import imgui.ImGuiStyle;
/*     */ import io.netty.buffer.Unpooled;
/*     */ import it.unimi.dsi.fastutil.ints.Int2FloatMap;
/*     */ import it.unimi.dsi.fastutil.ints.Int2FloatRBTreeMap;
/*     */ import it.unimi.dsi.fastutil.ints.Int2IntMap;
/*     */ import it.unimi.dsi.fastutil.ints.Int2IntRBTreeMap;
/*     */ import it.unimi.dsi.fastutil.objects.ObjectIterator;
/*     */ import java.util.List;
/*     */ import net.minecraft.class_2540;
/*     */ 
/*     */ public class StyleHelper {
/*     */   public static final class Theme extends Record {
/*     */     private final String name;
/*     */     private final String baseTheme;
/*     */     private final StyleHelper.ModifiedStyleValues values;
/*     */     
/*  18 */     public Theme(String name, String baseTheme, StyleHelper.ModifiedStyleValues values) { this.name = name; this.baseTheme = baseTheme; this.values = values; } public final String toString() { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> toString : (Lcom/moulberry/axiom/editor/styles/StyleHelper$Theme;)Ljava/lang/String;
/*     */       //   6: areturn
/*     */       // Line number table:
/*     */       //   Java source line number -> byte code offset
/*     */       //   #18	-> 0
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*  18 */       //   0	7	0	this	Lcom/moulberry/axiom/editor/styles/StyleHelper$Theme; } public String name() { return this.name; } public final int hashCode() { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> hashCode : (Lcom/moulberry/axiom/editor/styles/StyleHelper$Theme;)I
/*     */       //   6: ireturn
/*     */       // Line number table:
/*     */       //   Java source line number -> byte code offset
/*     */       //   #18	-> 0
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lcom/moulberry/axiom/editor/styles/StyleHelper$Theme; } public final boolean equals(Object o) { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: aload_1
/*     */       //   2: <illegal opcode> equals : (Lcom/moulberry/axiom/editor/styles/StyleHelper$Theme;Ljava/lang/Object;)Z
/*     */       //   7: ireturn
/*     */       // Line number table:
/*     */       //   Java source line number -> byte code offset
/*     */       //   #18	-> 0
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	8	0	this	Lcom/moulberry/axiom/editor/styles/StyleHelper$Theme;
/*  18 */       //   0	8	1	o	Ljava/lang/Object; } public String baseTheme() { return this.baseTheme; } public StyleHelper.ModifiedStyleValues values() { return this.values; }
/*     */      public String convertToBase64() {
/*  20 */       class_2540 friendlyByteBuf = new class_2540(Unpooled.buffer());
/*  21 */       friendlyByteBuf.method_52998(31325);
/*     */       
/*  23 */       friendlyByteBuf.method_52997(0);
/*     */       
/*  25 */       friendlyByteBuf.method_10788(this.name, 64);
/*  26 */       friendlyByteBuf.method_10788(this.baseTheme, 64);
/*  27 */       this.values.write(friendlyByteBuf);
/*     */       
/*  29 */       byte[] bytes = new byte[friendlyByteBuf.writerIndex()];
/*  30 */       friendlyByteBuf.method_52952(0, bytes);
/*  31 */       return "AS" + Base64.getEncoder().encodeToString(bytes);
/*     */     }
/*     */     @Nullable
/*     */     public static Theme convertFromBase64(String base64) {
/*     */       try {
/*  36 */         if (!base64.startsWith("AS")) {
/*  37 */           return null;
/*     */         }
/*  39 */         base64 = base64.substring(2);
/*     */         
/*  41 */         byte[] bytes = Base64.getDecoder().decode(base64);
/*  42 */         class_2540 byteBuf = new class_2540(Unpooled.wrappedBuffer(bytes));
/*  43 */         if (byteBuf.readShort() != 31325) {
/*  44 */           return null;
/*     */         }
/*     */         
/*  47 */         byteBuf.readByte();
/*     */         
/*  49 */         String name = byteBuf.method_10800(64);
/*  50 */         String baseTheme = byteBuf.method_10800(64);
/*     */         
/*  52 */         StyleHelper.ModifiedStyleValues modifiedStyleValues = StyleHelper.ModifiedStyleValues.read(byteBuf);
/*  53 */         if (modifiedStyleValues == null) {
/*  54 */           return null;
/*     */         }
/*     */         
/*  57 */         return new Theme(name, baseTheme, modifiedStyleValues);
/*  58 */       } catch (Exception e) {
/*  59 */         return null;
/*     */       } 
/*     */     }
/*     */   } public static interface VarSetter1 { void set(ImGuiStyle param1ImGuiStyle, float param1Float); }
/*     */   public static final class ModifiedStyleValues extends Record { private final Int2IntMap changedColors; private final Int2FloatMap changedVars;
/*  64 */     public ModifiedStyleValues(Int2IntMap changedColors, Int2FloatMap changedVars) { this.changedColors = changedColors; this.changedVars = changedVars; } public final String toString() { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> toString : (Lcom/moulberry/axiom/editor/styles/StyleHelper$ModifiedStyleValues;)Ljava/lang/String;
/*     */       //   6: areturn
/*     */       // Line number table:
/*     */       //   Java source line number -> byte code offset
/*     */       //   #64	-> 0
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lcom/moulberry/axiom/editor/styles/StyleHelper$ModifiedStyleValues; } public final int hashCode() { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> hashCode : (Lcom/moulberry/axiom/editor/styles/StyleHelper$ModifiedStyleValues;)I
/*     */       //   6: ireturn
/*     */       // Line number table:
/*     */       //   Java source line number -> byte code offset
/*     */       //   #64	-> 0
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lcom/moulberry/axiom/editor/styles/StyleHelper$ModifiedStyleValues; } public final boolean equals(Object o) { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: aload_1
/*     */       //   2: <illegal opcode> equals : (Lcom/moulberry/axiom/editor/styles/StyleHelper$ModifiedStyleValues;Ljava/lang/Object;)Z
/*     */       //   7: ireturn
/*     */       // Line number table:
/*     */       //   Java source line number -> byte code offset
/*     */       //   #64	-> 0
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	8	0	this	Lcom/moulberry/axiom/editor/styles/StyleHelper$ModifiedStyleValues;
/*  64 */       //   0	8	1	o	Ljava/lang/Object; } public Int2IntMap changedColors() { return this.changedColors; } public Int2FloatMap changedVars() { return this.changedVars; }
/*     */      public void write(class_2540 byteBuf) {
/*  66 */       byteBuf.method_10804(this.changedColors.size()); ObjectIterator<Int2IntMap.Entry> objectIterator;
/*  67 */       for (objectIterator = this.changedColors.int2IntEntrySet().iterator(); objectIterator.hasNext(); ) { Int2IntMap.Entry entry = objectIterator.next();
/*  68 */         byteBuf.method_10804(entry.getIntKey());
/*  69 */         byteBuf.method_53002(entry.getIntValue()); }
/*     */ 
/*     */       
/*  72 */       byteBuf.method_10804(this.changedVars.size());
/*  73 */       for (objectIterator = this.changedVars.int2FloatEntrySet().iterator(); objectIterator.hasNext(); ) { Int2FloatMap.Entry entry = (Int2FloatMap.Entry)objectIterator.next();
/*  74 */         byteBuf.method_10804(entry.getIntKey());
/*  75 */         byteBuf.method_52941(entry.getFloatValue()); }
/*     */     
/*     */     }
/*     */     @Nullable
/*     */     public static ModifiedStyleValues read(class_2540 byteBuf) {
/*     */       try {
/*  81 */         Int2IntRBTreeMap int2IntRBTreeMap = new Int2IntRBTreeMap();
/*  82 */         int changedColorCount = byteBuf.method_10816();
/*  83 */         for (int i = 0; i < changedColorCount; i++) {
/*  84 */           int2IntRBTreeMap.put(byteBuf.method_10816(), byteBuf.readInt());
/*     */         }
/*     */         
/*  87 */         Int2FloatRBTreeMap int2FloatRBTreeMap = new Int2FloatRBTreeMap();
/*  88 */         int changedVarCount = byteBuf.method_10816();
/*  89 */         for (int j = 0; j < changedVarCount; j++) {
/*  90 */           int2FloatRBTreeMap.put(byteBuf.method_10816(), byteBuf.readFloat());
/*     */         }
/*  92 */         return new ModifiedStyleValues((Int2IntMap)int2IntRBTreeMap, (Int2FloatMap)int2FloatRBTreeMap);
/*  93 */       } catch (Exception e) {
/*  94 */         return null;
/*     */       } 
/*     */     } }
/*     */ 
/*     */   
/*     */   public static ModifiedStyleValues calcModifiedStyleValues(ImGuiStyle base, ImGuiStyle current) {
/* 100 */     Int2IntRBTreeMap int2IntRBTreeMap = new Int2IntRBTreeMap();
/* 101 */     float[][] baseColors = base.getColors();
/* 102 */     float[][] currentColors = current.getColors();
/* 103 */     for (int i = 0; i < baseColors.length; i++) {
/* 104 */       int baseColor = convertToInt(baseColors[i]);
/* 105 */       int currentColor = convertToInt(currentColors[i]);
/*     */       
/* 107 */       if (baseColor != currentColor) {
/* 108 */         int2IntRBTreeMap.put(i, currentColor);
/*     */       }
/*     */     } 
/*     */     
/* 112 */     Int2FloatRBTreeMap int2FloatRBTreeMap = new Int2FloatRBTreeMap();
/* 113 */     for (int j = 0; j < VAR_GETTERS.size(); j++) {
/* 114 */       VarGetter1 getter = VAR_GETTERS.get(j);
/* 115 */       float baseValue = getter.get(base);
/* 116 */       float currentValue = getter.get(current);
/* 117 */       if (baseValue != currentValue) {
/* 118 */         int2FloatRBTreeMap.put(j, currentValue);
/*     */       }
/*     */     } 
/* 121 */     return new ModifiedStyleValues((Int2IntMap)int2IntRBTreeMap, (Int2FloatMap)int2FloatRBTreeMap);
/*     */   }
/*     */   
/*     */   private static int convertToInt(float[] rgba) {
/* 125 */     return ImGui.colorConvertFloat4ToU32(rgba[0], rgba[1], rgba[2], rgba[3]);
/*     */   }
/*     */   public static void applyModifiedStyleValues(ImGuiStyle current, ModifiedStyleValues modifiedStyleValues) {
/*     */     ObjectIterator<Int2IntMap.Entry> objectIterator;
/* 129 */     for (objectIterator = modifiedStyleValues.changedColors.int2IntEntrySet().iterator(); objectIterator.hasNext(); ) { Int2IntMap.Entry entry = objectIterator.next();
/* 130 */       current.setColor(entry.getIntKey(), entry.getIntValue()); }
/*     */     
/* 132 */     for (objectIterator = modifiedStyleValues.changedVars.int2FloatEntrySet().iterator(); objectIterator.hasNext(); ) { Int2FloatMap.Entry entry = (Int2FloatMap.Entry)objectIterator.next();
/* 133 */       ((VarSetter1)VAR_SETTERS.get(entry.getIntKey())).set(current, entry.getFloatValue()); }
/*     */   
/*     */   }
/*     */   
/*     */   public static void copyStyleValues(ImGuiStyle base, ImGuiStyle current) {
/* 138 */     current.setColors(base.getColors());
/* 139 */     current.setWindowBorderSize(base.getWindowBorderSize());
/* 140 */     current.setChildBorderSize(base.getChildBorderSize());
/* 141 */     current.setPopupBorderSize(base.getPopupBorderSize());
/* 142 */     current.setFrameBorderSize(base.getFrameBorderSize());
/* 143 */     current.setTabBorderSize(base.getTabBorderSize());
/* 144 */     current.setWindowRounding(base.getWindowRounding());
/* 145 */     current.setChildRounding(base.getChildRounding());
/* 146 */     current.setPopupRounding(base.getPopupRounding());
/* 147 */     current.setFrameRounding(base.getFrameRounding());
/* 148 */     current.setTabRounding(base.getTabRounding());
/* 149 */     current.setScrollbarRounding(base.getScrollbarRounding());
/* 150 */     current.setGrabRounding(base.getGrabRounding());
/*     */   }
/*     */   
/* 153 */   private static final List<VarGetter1> VAR_GETTERS = List.of((Object[])new VarGetter1[] { ImGuiStyle::getWindowBorderSize, ImGuiStyle::getChildBorderSize, ImGuiStyle::getPopupBorderSize, ImGuiStyle::getFrameBorderSize, ImGuiStyle::getTabBorderSize, ImGuiStyle::getWindowRounding, ImGuiStyle::getChildRounding, ImGuiStyle::getPopupRounding, ImGuiStyle::getFrameRounding, ImGuiStyle::getTabRounding, ImGuiStyle::getScrollbarRounding, ImGuiStyle::getGrabRounding });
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
/* 168 */   private static final List<VarSetter1> VAR_SETTERS = List.of((Object[])new VarSetter1[] { ImGuiStyle::setWindowBorderSize, ImGuiStyle::setChildBorderSize, ImGuiStyle::setPopupBorderSize, ImGuiStyle::setFrameBorderSize, ImGuiStyle::setTabBorderSize, ImGuiStyle::setWindowRounding, ImGuiStyle::setChildRounding, ImGuiStyle::setPopupRounding, ImGuiStyle::setFrameRounding, ImGuiStyle::setTabRounding, ImGuiStyle::setScrollbarRounding, ImGuiStyle::setGrabRounding });
/*     */   
/*     */   public static interface VarGetter1 {
/*     */     float get(ImGuiStyle param1ImGuiStyle);
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\editor\styles\StyleHelper.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */