/*     */ package com.moulberry.axiom;
/*     */ import com.moulberry.axiom.utils.ARGB32;
/*     */ import java.lang.ref.WeakReference;
/*     */ import java.util.ArrayList;
/*     */ import java.util.HashMap;
/*     */ import java.util.List;
/*     */ import java.util.Map;
/*     */ import java.util.Optional;
/*     */ import net.minecraft.class_1959;
/*     */ import net.minecraft.class_1972;
/*     */ import net.minecraft.class_2378;
/*     */ import net.minecraft.class_2477;
/*     */ import net.minecraft.class_2960;
/*     */ import net.minecraft.class_5321;
/*     */ import net.minecraft.class_634;
/*     */ import net.minecraft.class_6880;
/*     */ import net.minecraft.class_7924;
/*     */ 
/*     */ public class BiomeDataManager {
/*  20 */   private static final BiomeDataManager INSTANCE = new BiomeDataManager(); public static final class BiomeDataEntry extends Record { private final class_5321<class_1959> key; private final String prettyName; private final int colour;
/*  21 */     public BiomeDataEntry(class_5321<class_1959> key, String prettyName, int colour) { this.key = key; this.prettyName = prettyName; this.colour = colour; } public final String toString() { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> toString : (Lcom/moulberry/axiom/BiomeDataManager$BiomeDataEntry;)Ljava/lang/String;
/*     */       //   6: areturn
/*     */       // Line number table:
/*     */       //   Java source line number -> byte code offset
/*     */       //   #21	-> 0
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*  21 */       //   0	7	0	this	Lcom/moulberry/axiom/BiomeDataManager$BiomeDataEntry; } public class_5321<class_1959> key() { return this.key; } public final int hashCode() { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> hashCode : (Lcom/moulberry/axiom/BiomeDataManager$BiomeDataEntry;)I
/*     */       //   6: ireturn
/*     */       // Line number table:
/*     */       //   Java source line number -> byte code offset
/*     */       //   #21	-> 0
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lcom/moulberry/axiom/BiomeDataManager$BiomeDataEntry; } public final boolean equals(Object o) { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: aload_1
/*     */       //   2: <illegal opcode> equals : (Lcom/moulberry/axiom/BiomeDataManager$BiomeDataEntry;Ljava/lang/Object;)Z
/*     */       //   7: ireturn
/*     */       // Line number table:
/*     */       //   Java source line number -> byte code offset
/*     */       //   #21	-> 0
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	8	0	this	Lcom/moulberry/axiom/BiomeDataManager$BiomeDataEntry;
/*  21 */       //   0	8	1	o	Ljava/lang/Object; } public String prettyName() { return this.prettyName; } public int colour() { return this.colour; }
/*     */      }
/*  23 */   private WeakReference<class_2378<class_1959>> biomeRegistryReference = null;
/*  24 */   private List<BiomeDataEntry> biomes = new ArrayList<>();
/*  25 */   private Map<class_5321<class_1959>, BiomeDataEntry> biomeMap = new HashMap<>();
/*     */   
/*     */   private boolean justRefreshed = false;
/*     */   
/*     */   public static BiomeDataManager get() {
/*  30 */     class_634 connection = class_310.method_1551().method_1562();
/*  31 */     Optional<class_2378<class_1959>> registry = (connection == null) ? Optional.<class_2378<class_1959>>empty() : connection.method_29091().method_46759(class_7924.field_41236);
/*     */     
/*  33 */     if (registry.isEmpty()) {
/*  34 */       return null;
/*     */     }
/*     */     
/*  37 */     INSTANCE.justRefreshed = false;
/*     */     
/*  39 */     class_2378<class_1959> currentRegistry = registry.get();
/*  40 */     if (INSTANCE.biomeRegistryReference == null || !INSTANCE.biomeRegistryReference.refersTo(currentRegistry)) {
/*  41 */       INSTANCE.refresh(currentRegistry);
/*     */     }
/*     */     
/*  44 */     return INSTANCE;
/*     */   }
/*     */   
/*     */   private void refresh(class_2378<class_1959> registry) {
/*  48 */     this.biomes.clear();
/*  49 */     this.biomeMap.clear();
/*  50 */     this.biomeRegistryReference = new WeakReference<>(registry);
/*     */     
/*  52 */     int plainsFog = ((class_1959)((class_6880.class_6883)registry.method_46746(class_1972.field_9451).orElseThrow()).comp_349()).method_24376();
/*  53 */     int plainsFogRed = ARGB32.red(plainsFog);
/*  54 */     int plainsFogGreen = ARGB32.green(plainsFog);
/*  55 */     int plainsFogBlue = ARGB32.blue(plainsFog);
/*     */     
/*  57 */     for (Map.Entry<class_5321<class_1959>, class_1959> entry : (Iterable<Map.Entry<class_5321<class_1959>, class_1959>>)registry.method_29722()) {
/*  58 */       int i; class_5321<class_1959> biomeKey = entry.getKey();
/*  59 */       String biomeKeyPath = biomeKey.method_29177().method_12832();
/*     */       
/*  61 */       class_2960 location = biomeKey.method_29177();
/*  62 */       String biomeTranslationKey = "biome." + location.method_12836() + "." + location.method_12832();
/*  63 */       String biomeString = class_2477.method_10517().method_4679(biomeTranslationKey, 
/*  64 */           StringUtils.convertResourceToPretty(location));
/*     */       
/*  66 */       class_1959 biome = entry.getValue();
/*     */ 
/*     */ 
/*     */       
/*  70 */       int biomeFog = biome.method_24376();
/*  71 */       int biomeFogRed = ARGB32.red(biomeFog);
/*  72 */       int biomeFogGreen = ARGB32.green(biomeFog);
/*  73 */       int biomeFogBlue = ARGB32.blue(biomeFog);
/*     */       
/*  75 */       int redDistance = plainsFogRed - biomeFogRed;
/*  76 */       int greenDistance = plainsFogGreen - biomeFogGreen;
/*  77 */       int blueDistance = plainsFogBlue - biomeFogBlue;
/*  78 */       double biomeFogDistance = Math.sqrt((redDistance * redDistance + greenDistance * greenDistance + blueDistance * blueDistance));
/*     */       
/*  80 */       if (biomeFogDistance > 200.0D) {
/*  81 */         i = biomeFog;
/*  82 */       } else if (biomeKeyPath.contains("ocean") || biomeKeyPath.contains("river")) {
/*  83 */         i = biome.method_8687();
/*     */       } else {
/*  85 */         i = biome.method_8698();
/*     */       } 
/*     */       
/*  88 */       if (biomeKey == class_1972.field_9473) {
/*  89 */         i = 0;
/*  90 */       } else if (biomeKey == class_1972.field_9434) {
/*  91 */         i = 16177072;
/*  92 */       } else if (biomeKey == class_1972.field_28107) {
/*  93 */         i = 8743515;
/*  94 */       } else if (biomeKey == class_1972.field_29218) {
/*  95 */         i = 3800852;
/*  96 */       } else if (biomeKey == class_1972.field_37543) {
/*  97 */         i = 1052688;
/*  98 */       } else if (biomeKey == class_1972.field_9462) {
/*  99 */         i = 8676244;
/* 100 */       } else if (biomeKey == class_1972.field_42720) {
/* 101 */         i = 16764128;
/* 102 */       } else if (biomeKey == class_1972.field_9424) {
/* 103 */         i = 16772039;
/* 104 */       } else if (biomeKey == class_1972.field_9414) {
/* 105 */         i = 12641781;
/* 106 */       } else if (biomeKey == class_1972.field_9440) {
/* 107 */         i = 8388352;
/* 108 */       } else if (biomeKey == class_1972.field_9471) {
/* 109 */         i = 5664066;
/* 110 */       } else if (biomeKey == class_1972.field_38748) {
/* 111 */         i = 5217576;
/* 112 */       } else if (biomeKey == class_1972.field_9415) {
/* 113 */         i = 16753920;
/* 114 */       } else if (biomeKey == class_1972.field_9461) {
/* 115 */         i = 6949386;
/* 116 */       } else if (biomeKey == class_1972.field_22076) {
/* 117 */         i = 14666;
/* 118 */       } else if (biomeKey == class_1972.field_22077) {
/* 119 */         i = 9109504;
/* 120 */       } else if (biomeKey == class_1972.field_22075) {
/* 121 */         i = 4251856;
/* 122 */       } else if (biomeKey == class_1972.field_23859) {
/* 123 */         i = 6908265;
/* 124 */       } else if (biomeKey == class_1972.field_9411 || biomeKey == class_1972.field_9465 || biomeKey == class_1972.field_9442 || biomeKey == class_1972.field_9447 || biomeKey == class_1972.field_9457) {
/*     */         
/* 126 */         i = 13148872;
/* 127 */       } else if (biomeKey == class_1972.field_34472) {
/* 128 */         i = 13428479;
/* 129 */       } else if (biomeKey == class_1972.field_34471) {
/* 130 */         i = 11788543;
/* 131 */       } else if (biomeKey == class_1972.field_35115) {
/* 132 */         i = 10079487;
/* 133 */       } else if (biomeKey == class_1972.field_34474) {
/* 134 */         i = 8437759;
/* 135 */       } else if (biomeKey == class_1972.field_9454) {
/* 136 */         i = 6730495;
/* 137 */       } else if (biomeKey == class_1972.field_9478) {
/* 138 */         i = 5089023;
/* 139 */       } else if (biomeKey == class_1972.field_9453) {
/* 140 */         i = 1674751;
/*     */       } 
/*     */       
/* 143 */       BiomeDataEntry biomeDataEntry = new BiomeDataEntry(biomeKey, biomeString, i);
/*     */       
/* 145 */       this.biomes.add(biomeDataEntry);
/* 146 */       this.biomeMap.put(biomeKey, biomeDataEntry);
/*     */     } 
/*     */     
/* 149 */     this.biomes.sort(Comparator.comparing(k -> k.key().method_29177().toString()));
/*     */     
/* 151 */     this.justRefreshed = true;
/*     */   }
/*     */   
/*     */   public BiomeDataEntry getData(class_5321<class_1959> key) {
/* 155 */     return this.biomeMap.get(key);
/*     */   }
/*     */   
/*     */   public List<BiomeDataEntry> biomes() {
/* 159 */     return this.biomes;
/*     */   }
/*     */   
/*     */   public boolean justRefreshed() {
/* 163 */     return this.justRefreshed;
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\BiomeDataManager.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */