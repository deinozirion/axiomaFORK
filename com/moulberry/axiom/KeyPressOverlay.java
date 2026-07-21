/*     */ package com.moulberry.axiom;
/*     */ 
/*     */ import com.moulberry.axiom.i18n.AxiomI18n;
/*     */ import it.unimi.dsi.fastutil.ints.Int2IntLinkedOpenHashMap;
/*     */ import it.unimi.dsi.fastutil.ints.Int2IntMap;
/*     */ import it.unimi.dsi.fastutil.ints.IntLinkedOpenHashSet;
/*     */ import it.unimi.dsi.fastutil.ints.IntSet;
/*     */ import it.unimi.dsi.fastutil.objects.ObjectIterator;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ import net.minecraft.class_327;
/*     */ import net.minecraft.class_3675;
/*     */ 
/*     */ 
/*     */ 
/*     */ public class KeyPressOverlay
/*     */ {
/*     */   public static final int SCROLL_UP = -200;
/*     */   public static final int SCROLL_DOWN = -201;
/*     */   public static final int SCROLL_LEFT = -202;
/*     */   public static final int SCROLL_RIGHT = -203;
/*  22 */   private static Int2IntMap visuallyPressed = (Int2IntMap)new Int2IntLinkedOpenHashMap();
/*  23 */   private static final IntSet currentlyPressed = (IntSet)new IntLinkedOpenHashSet();
/*     */   
/*     */   public static void addKey(int key) {
/*  26 */     if (currentlyPressed.add(key)) {
/*  27 */       visuallyPressed.put(key, 20);
/*  28 */       visuallyPressed.keySet().removeIf(k -> !currentlyPressed.contains(k));
/*     */     } 
/*     */   }
/*     */   
/*     */   public static void removeKey(int key) {
/*  33 */     currentlyPressed.remove(key);
/*     */   }
/*     */   public static final class StringWithOpacity extends Record { private final String string; private final int opacity; private final int width;
/*  36 */     public StringWithOpacity(String string, int opacity, int width) { this.string = string; this.opacity = opacity; this.width = width; } public final String toString() { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> toString : (Lcom/moulberry/axiom/KeyPressOverlay$StringWithOpacity;)Ljava/lang/String;
/*     */       //   6: areturn
/*     */       // Line number table:
/*     */       //   Java source line number -> byte code offset
/*     */       //   #36	-> 0
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*  36 */       //   0	7	0	this	Lcom/moulberry/axiom/KeyPressOverlay$StringWithOpacity; } public String string() { return this.string; } public final int hashCode() { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> hashCode : (Lcom/moulberry/axiom/KeyPressOverlay$StringWithOpacity;)I
/*     */       //   6: ireturn
/*     */       // Line number table:
/*     */       //   Java source line number -> byte code offset
/*     */       //   #36	-> 0
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*  36 */       //   0	7	0	this	Lcom/moulberry/axiom/KeyPressOverlay$StringWithOpacity; } public int opacity() { return this.opacity; } public final boolean equals(Object o) { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: aload_1
/*     */       //   2: <illegal opcode> equals : (Lcom/moulberry/axiom/KeyPressOverlay$StringWithOpacity;Ljava/lang/Object;)Z
/*     */       //   7: ireturn
/*     */       // Line number table:
/*     */       //   Java source line number -> byte code offset
/*     */       //   #36	-> 0
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	8	0	this	Lcom/moulberry/axiom/KeyPressOverlay$StringWithOpacity;
/*  36 */       //   0	8	1	o	Ljava/lang/Object; } public int width() { return this.width; }
/*     */      } public static List<StringWithOpacity> getStrings(class_327 font) {
/*  38 */     if (visuallyPressed.isEmpty()) return List.of();
/*     */     
/*  40 */     List<StringWithOpacity> strings = new ArrayList<>();
/*     */     
/*  42 */     StringBuilder builder = new StringBuilder();
/*  43 */     boolean empty = true;
/*     */     
/*  45 */     int builderOpacity = 255;
/*  46 */     for (ObjectIterator<Int2IntMap.Entry> objectIterator = visuallyPressed.int2IntEntrySet().iterator(); objectIterator.hasNext(); ) { Int2IntMap.Entry entry = objectIterator.next();
/*  47 */       int opacity = entry.getIntValue() * 255 / 20;
/*     */       
/*  49 */       if (builderOpacity != opacity) {
/*  50 */         if (!builder.isEmpty()) {
/*  51 */           String string = builder.toString();
/*  52 */           strings.add(new StringWithOpacity(string, builderOpacity, font.method_1727(string)));
/*  53 */           builder.setLength(0);
/*     */         } 
/*  55 */         builderOpacity = opacity;
/*     */       } 
/*     */       
/*  58 */       if (!empty) {
/*  59 */         builder.append("+");
/*     */       } else {
/*  61 */         empty = false;
/*     */       } 
/*     */       
/*  64 */       builder.append(getKeyString(entry.getIntKey())); }
/*     */ 
/*     */     
/*  67 */     if (!builder.isEmpty()) {
/*  68 */       String string = builder.toString();
/*  69 */       strings.add(new StringWithOpacity(builder.toString(), builderOpacity, font.method_1727(string)));
/*     */     } 
/*     */     
/*  72 */     return strings;
/*     */   }
/*     */   
/*     */   private static String getKeyString(int key) {
/*  76 */     if (key < 0) {
/*  77 */       if (key == -200)
/*  78 */         return AxiomI18n.get("axiom.key.scroll_up"); 
/*  79 */       if (key == -201)
/*  80 */         return AxiomI18n.get("axiom.key.scroll_down"); 
/*  81 */       if (key == -202)
/*  82 */         return AxiomI18n.get("axiom.key.scroll_left"); 
/*  83 */       if (key == -203) {
/*  84 */         return AxiomI18n.get("axiom.key.scroll_right");
/*     */       }
/*  86 */       return class_3675.class_307.field_1672.method_1447(-key - 1).method_27445().getString();
/*     */     } 
/*     */     
/*  89 */     return class_3675.method_15985(key, -1).method_27445().getString();
/*     */   }
/*     */ 
/*     */   
/*     */   public static void tick() {
/*  94 */     Int2IntLinkedOpenHashMap int2IntLinkedOpenHashMap = new Int2IntLinkedOpenHashMap();
/*  95 */     for (ObjectIterator<Int2IntMap.Entry> objectIterator = visuallyPressed.int2IntEntrySet().iterator(); objectIterator.hasNext(); ) { Int2IntMap.Entry entry = objectIterator.next();
/*  96 */       boolean isCurrentlyPressed = currentlyPressed.contains(entry.getIntKey());
/*     */       
/*  98 */       if (isCurrentlyPressed) {
/*  99 */         int2IntLinkedOpenHashMap.put(entry.getIntKey(), 20); continue;
/*     */       } 
/* 101 */       int newValue = entry.getIntValue() - 1;
/* 102 */       if (newValue > 0) {
/* 103 */         int2IntLinkedOpenHashMap.put(entry.getIntKey(), newValue);
/*     */       } }
/*     */ 
/*     */     
/* 107 */     visuallyPressed = (Int2IntMap)int2IntLinkedOpenHashMap;
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\KeyPressOverlay.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */