/*     */ package com.moulberry.axiom.marker;
/*     */ public final class MarkerData extends Record {
/*     */   private final UUID uuid;
/*     */   private final class_243 position;
/*     */   @Nullable
/*     */   private final String name;
/*     */   @Nullable
/*     */   private final class_243 minRegion;
/*     */   @Nullable
/*     */   private final class_243 maxRegion;
/*     */   private final int lineArgb;
/*     */   private final float lineThickness;
/*     */   private final int faceArgb;
/*     */   
/*  15 */   public MarkerData(UUID uuid, class_243 position, @Nullable String name, @Nullable class_243 minRegion, @Nullable class_243 maxRegion, int lineArgb, float lineThickness, int faceArgb) { this.uuid = uuid; this.position = position; this.name = name; this.minRegion = minRegion; this.maxRegion = maxRegion; this.lineArgb = lineArgb; this.lineThickness = lineThickness; this.faceArgb = faceArgb; } public final String toString() { // Byte code:
/*     */     //   0: aload_0
/*     */     //   1: <illegal opcode> toString : (Lcom/moulberry/axiom/marker/MarkerData;)Ljava/lang/String;
/*     */     //   6: areturn
/*     */     // Line number table:
/*     */     //   Java source line number -> byte code offset
/*     */     //   #15	-> 0
/*     */     // Local variable table:
/*     */     //   start	length	slot	name	descriptor
/*  15 */     //   0	7	0	this	Lcom/moulberry/axiom/marker/MarkerData; } public UUID uuid() { return this.uuid; } public final int hashCode() { // Byte code:
/*     */     //   0: aload_0
/*     */     //   1: <illegal opcode> hashCode : (Lcom/moulberry/axiom/marker/MarkerData;)I
/*     */     //   6: ireturn
/*     */     // Line number table:
/*     */     //   Java source line number -> byte code offset
/*     */     //   #15	-> 0
/*     */     // Local variable table:
/*     */     //   start	length	slot	name	descriptor
/*     */     //   0	7	0	this	Lcom/moulberry/axiom/marker/MarkerData; } public final boolean equals(Object o) { // Byte code:
/*     */     //   0: aload_0
/*     */     //   1: aload_1
/*     */     //   2: <illegal opcode> equals : (Lcom/moulberry/axiom/marker/MarkerData;Ljava/lang/Object;)Z
/*     */     //   7: ireturn
/*     */     // Line number table:
/*     */     //   Java source line number -> byte code offset
/*     */     //   #15	-> 0
/*     */     // Local variable table:
/*     */     //   start	length	slot	name	descriptor
/*     */     //   0	8	0	this	Lcom/moulberry/axiom/marker/MarkerData;
/*  15 */     //   0	8	1	o	Ljava/lang/Object; } public class_243 position() { return this.position; } @Nullable public String name() { return this.name; } @Nullable public class_243 minRegion() { return this.minRegion; } @Nullable public class_243 maxRegion() { return this.maxRegion; } public int lineArgb() { return this.lineArgb; } public float lineThickness() { return this.lineThickness; } public int faceArgb() { return this.faceArgb; }
/*     */   
/*     */   public static MarkerData read(class_2540 friendlyByteBuf) {
/*  18 */     UUID uuid = friendlyByteBuf.method_10790();
/*  19 */     class_243 position = friendlyByteBuf.method_52996();
/*  20 */     String name = (String)friendlyByteBuf.method_43827(class_2540::method_19772);
/*     */     
/*  22 */     class_243 minRegion = null;
/*  23 */     class_243 maxRegion = null;
/*  24 */     int lineArgb = 0;
/*  25 */     float lineThickness = 0.0F;
/*  26 */     int faceArgb = 0;
/*     */     
/*  28 */     byte flags = friendlyByteBuf.readByte();
/*     */     
/*  30 */     if (flags != 0) {
/*  31 */       minRegion = friendlyByteBuf.method_52996();
/*  32 */       maxRegion = friendlyByteBuf.method_52996();
/*     */       
/*  34 */       if ((flags & 0x2) != 0) {
/*  35 */         lineArgb = friendlyByteBuf.readInt();
/*     */       }
/*     */       
/*  38 */       if ((flags & 0x4) != 0) {
/*  39 */         lineThickness = friendlyByteBuf.readFloat();
/*     */       }
/*     */       
/*  42 */       if ((flags & 0x8) != 0) {
/*  43 */         faceArgb = friendlyByteBuf.readInt();
/*     */       }
/*     */     } 
/*     */     
/*  47 */     return new MarkerData(uuid, position, name, minRegion, maxRegion, lineArgb, lineThickness, faceArgb);
/*     */   }
/*     */   
/*     */   public static void write(class_2540 friendlyByteBuf, MarkerData markerData) {
/*  51 */     friendlyByteBuf.method_10797(markerData.uuid);
/*  52 */     friendlyByteBuf.method_52940(markerData.position.field_1352);
/*  53 */     friendlyByteBuf.method_52940(markerData.position.field_1351);
/*  54 */     friendlyByteBuf.method_52940(markerData.position.field_1350);
/*  55 */     friendlyByteBuf.method_43826(markerData.name, class_2540::method_10814);
/*     */     
/*  57 */     if (markerData.minRegion != null && markerData.maxRegion != null) {
/*  58 */       byte flags = 1;
/*  59 */       if (markerData.lineArgb != 0) flags = (byte)(flags | 0x2); 
/*  60 */       if (markerData.lineThickness != 0.0F) flags = (byte)(flags | 0x4); 
/*  61 */       if (markerData.faceArgb != 0) flags = (byte)(flags | 0x8); 
/*  62 */       friendlyByteBuf.method_52997(flags);
/*     */       
/*  64 */       friendlyByteBuf.method_52940(markerData.minRegion.field_1352);
/*  65 */       friendlyByteBuf.method_52940(markerData.minRegion.field_1351);
/*  66 */       friendlyByteBuf.method_52940(markerData.minRegion.field_1350);
/*  67 */       friendlyByteBuf.method_52940(markerData.maxRegion.field_1352);
/*  68 */       friendlyByteBuf.method_52940(markerData.maxRegion.field_1351);
/*  69 */       friendlyByteBuf.method_52940(markerData.maxRegion.field_1350);
/*     */       
/*  71 */       if (markerData.lineArgb != 0) {
/*  72 */         friendlyByteBuf.method_53002(markerData.lineArgb);
/*     */       }
/*     */       
/*  75 */       if (markerData.lineThickness != 0.0F) {
/*  76 */         friendlyByteBuf.method_52941(markerData.lineThickness);
/*     */       }
/*     */       
/*  79 */       if (markerData.faceArgb != 0) {
/*  80 */         friendlyByteBuf.method_53002(markerData.faceArgb);
/*     */       }
/*     */     } else {
/*  83 */       friendlyByteBuf.method_52997(0);
/*     */     } 
/*     */   }
/*     */   
/*     */   public static MarkerData createFrom(class_6335 marker) {
/*  88 */     class_243 position = marker.method_19538();
/*  89 */     class_2487 data = ((MarkerEntityExt)marker).axiom$getData();
/*     */     
/*  91 */     String name = ((String)VersionUtilsNbt.helperCompoundTagGetString(data, "name").orElse("")).trim();
/*  92 */     if (name.isEmpty()) name = null;
/*     */     
/*  94 */     class_243 minRegion = null;
/*  95 */     class_243 maxRegion = null;
/*  96 */     int lineArgb = 0;
/*  97 */     float lineThickness = 0.0F;
/*  98 */     int faceArgb = 0;
/*     */     
/* 100 */     if (data.method_10545("min") && data.method_10545("max")) {
/*     */       
/* 102 */       class_2499 min = NbtHelper.getList(data, "min", 6);
/* 103 */       if (min.size() == 3) {
/* 104 */         double minX = VersionUtilsNbt.helperListTagGetDoubleOr(min, 0, 0.0D);
/* 105 */         double minY = VersionUtilsNbt.helperListTagGetDoubleOr(min, 1, 0.0D);
/* 106 */         double minZ = VersionUtilsNbt.helperListTagGetDoubleOr(min, 2, 0.0D);
/* 107 */         minRegion = new class_243(minX, minY, minZ);
/*     */       } 
/*     */       
/* 110 */       class_2499 max = NbtHelper.getList(data, "max", 6);
/* 111 */       if (max.size() == 3) {
/* 112 */         double maxX = VersionUtilsNbt.helperListTagGetDoubleOr(max, 0, 0.0D);
/* 113 */         double maxY = VersionUtilsNbt.helperListTagGetDoubleOr(max, 1, 0.0D);
/* 114 */         double maxZ = VersionUtilsNbt.helperListTagGetDoubleOr(max, 2, 0.0D);
/* 115 */         maxRegion = new class_243(maxX, maxY, maxZ);
/*     */       } 
/*     */       
/* 118 */       if (minRegion == null) {
/*     */         
/* 120 */         min = NbtHelper.getList(data, "min", 8);
/* 121 */         if (min.size() == 3) {
/* 122 */           double minX = calculateCoordinate(VersionUtilsNbt.helperListTagGetStringOr(min, 0, ""), position.field_1352);
/* 123 */           double minY = calculateCoordinate(VersionUtilsNbt.helperListTagGetStringOr(min, 1, ""), position.field_1351);
/* 124 */           double minZ = calculateCoordinate(VersionUtilsNbt.helperListTagGetStringOr(min, 2, ""), position.field_1350);
/* 125 */           if (Double.isFinite(minX) && Double.isFinite(minY) && Double.isFinite(minZ)) {
/* 126 */             minRegion = new class_243(minX, minY, minZ);
/*     */           }
/*     */         } 
/*     */       } 
/* 130 */       if (maxRegion == null) {
/*     */         
/* 132 */         max = NbtHelper.getList(data, "max", 8);
/* 133 */         if (max.size() == 3) {
/* 134 */           double maxX = calculateCoordinate(VersionUtilsNbt.helperListTagGetStringOr(max, 0, ""), position.field_1352);
/* 135 */           double maxY = calculateCoordinate(VersionUtilsNbt.helperListTagGetStringOr(max, 1, ""), position.field_1351);
/* 136 */           double maxZ = calculateCoordinate(VersionUtilsNbt.helperListTagGetStringOr(max, 2, ""), position.field_1350);
/* 137 */           if (Double.isFinite(maxX) && Double.isFinite(maxY) && Double.isFinite(maxZ)) {
/* 138 */             maxRegion = new class_243(maxX, maxY, maxZ);
/*     */           }
/*     */         } 
/*     */       } 
/*     */       
/* 143 */       if (minRegion != null && maxRegion != null) {
/* 144 */         lineArgb = VersionUtilsNbt.helperCompoundTagGetIntOr(data, "line_argb", 0);
/* 145 */         lineThickness = VersionUtilsNbt.helperCompoundTagGetIntOr(data, "line_thickness", 0);
/* 146 */         faceArgb = VersionUtilsNbt.helperCompoundTagGetIntOr(data, "face_argb", 0);
/*     */       } 
/*     */     } 
/*     */     
/* 150 */     return new MarkerData(marker.method_5667(), position, name, minRegion, maxRegion, lineArgb, lineThickness, faceArgb);
/*     */   }
/*     */   
/*     */   private static double calculateCoordinate(String coordinate, double position) {
/* 154 */     coordinate = coordinate.trim();
/* 155 */     boolean relative = coordinate.startsWith("~");
/* 156 */     if (relative) {
/* 157 */       coordinate = coordinate.substring(1).trim();
/*     */     }
/*     */     
/*     */     try {
/* 161 */       double value = Double.parseDouble(coordinate);
/* 162 */       if (relative) {
/* 163 */         return position + value;
/*     */       }
/* 165 */       return value;
/*     */     }
/* 167 */     catch (NumberFormatException e) {
/* 168 */       return Double.NaN;
/*     */     } 
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\marker\MarkerData.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */