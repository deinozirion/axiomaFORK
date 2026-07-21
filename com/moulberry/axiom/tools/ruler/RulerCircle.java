/*     */ package com.moulberry.axiom.tools.ruler;
/*     */ 
/*     */ import com.moulberry.axiom.collections.Position2dSet;
/*     */ import com.moulberry.axiom.funcinterfaces.BiIntConsumer;
/*     */ import com.moulberry.axiom.gizmo.Gizmo;
/*     */ import net.minecraft.class_2338;
/*     */ import net.minecraft.class_2350;
/*     */ import net.minecraft.class_2382;
/*     */ import net.minecraft.class_243;
/*     */ import net.minecraft.class_2680;
/*     */ import net.minecraft.class_287;
/*     */ import net.minecraft.class_4184;
/*     */ import net.minecraft.class_4587;
/*     */ import net.minecraft.class_638;
/*     */ 
/*     */ public final class RulerCircle extends Record {
/*     */   private final Gizmo center;
/*     */   private final class_2382 offset;
/*     */   private final class_2350.class_2351 axis;
/*     */   
/*  21 */   public RulerCircle(Gizmo center, class_2382 offset, class_2350.class_2351 axis) { this.center = center; this.offset = offset; this.axis = axis; } public final String toString() { // Byte code:
/*     */     //   0: aload_0
/*     */     //   1: <illegal opcode> toString : (Lcom/moulberry/axiom/tools/ruler/RulerCircle;)Ljava/lang/String;
/*     */     //   6: areturn
/*     */     // Line number table:
/*     */     //   Java source line number -> byte code offset
/*     */     //   #21	-> 0
/*     */     // Local variable table:
/*     */     //   start	length	slot	name	descriptor
/*  21 */     //   0	7	0	this	Lcom/moulberry/axiom/tools/ruler/RulerCircle; } public Gizmo center() { return this.center; } public final int hashCode() { // Byte code:
/*     */     //   0: aload_0
/*     */     //   1: <illegal opcode> hashCode : (Lcom/moulberry/axiom/tools/ruler/RulerCircle;)I
/*     */     //   6: ireturn
/*     */     // Line number table:
/*     */     //   Java source line number -> byte code offset
/*     */     //   #21	-> 0
/*     */     // Local variable table:
/*     */     //   start	length	slot	name	descriptor
/*     */     //   0	7	0	this	Lcom/moulberry/axiom/tools/ruler/RulerCircle; } public final boolean equals(Object o) { // Byte code:
/*     */     //   0: aload_0
/*     */     //   1: aload_1
/*     */     //   2: <illegal opcode> equals : (Lcom/moulberry/axiom/tools/ruler/RulerCircle;Ljava/lang/Object;)Z
/*     */     //   7: ireturn
/*     */     // Line number table:
/*     */     //   Java source line number -> byte code offset
/*     */     //   #21	-> 0
/*     */     // Local variable table:
/*     */     //   start	length	slot	name	descriptor
/*     */     //   0	8	0	this	Lcom/moulberry/axiom/tools/ruler/RulerCircle;
/*  21 */     //   0	8	1	o	Ljava/lang/Object; } public class_2382 offset() { return this.offset; } public class_2350.class_2351 axis() { return this.axis; }
/*     */   
/*     */   public RulerCircle(class_2338 center, class_2338 edge, class_2350.class_2351 axis) {
/*  24 */     this(new Gizmo(center), (class_2382)edge.method_10059((class_2382)center), axis);
/*     */   }
/*     */   
/*     */   public int radius() {
/*  28 */     int dx = this.offset.method_10263();
/*  29 */     int dy = this.offset.method_10264();
/*  30 */     int dz = this.offset.method_10260();
/*  31 */     return (int)(Math.sqrt((dx * dx + dy * dy + dz * dz)) + 0.3499999940395355D);
/*     */   }
/*     */   
/*  34 */   private static final Int2IntMap blockCountCache = (Int2IntMap)new Int2IntOpenHashMap();
/*     */   public int blockCount() {
/*  36 */     int r = radius();
/*  37 */     if (blockCountCache.containsKey(r)) {
/*  38 */       return blockCountCache.get(r);
/*     */     }
/*  40 */     Position2dSet set = new Position2dSet();
/*  41 */     Objects.requireNonNull(set); forEachBlock(r, set::add);
/*  42 */     int count = set.count();
/*  43 */     blockCountCache.put(r, count);
/*  44 */     return count;
/*     */   }
/*     */ 
/*     */   
/*     */   public void drawLineFromCenterToEdge(class_287 bufferBuilder, class_4587.class_4665 pose, class_243 origin) {
/*  49 */     class_243 from = center().getTargetVec();
/*  50 */     class_243 to = from.method_1031(offset().method_10263(), offset().method_10264(), offset().method_10260());
/*     */     
/*  52 */     Shapes.line(bufferBuilder, pose, 1.0F, 1.0F, 1.0F, from.method_1020(origin), to.method_1020(origin));
/*     */   }
/*     */   
/*     */   public void drawCircle(class_4184 camera, class_4587 matrices, class_638 level, class_287 bufferBuilder, int colour, class_243 origin) {
/*  56 */     class_2338 centerPos = center().getTargetPosition();
/*     */ 
/*     */     
/*  59 */     drawBlockOutline(camera, matrices, level, bufferBuilder, centerPos, colour, origin);
/*     */ 
/*     */     
/*  62 */     class_2338.class_2339 point = new class_2338.class_2339();
/*  63 */     forEachBlock(radius(), (x, y) -> {
/*     */           switch (axis()) {
/*     */             case field_11048:
/*     */               point.method_10103(centerPos.method_10263(), centerPos.method_10264() + x, centerPos.method_10260() + y); break;
/*     */             case field_11052:
/*     */               point.method_10103(centerPos.method_10263() + x, centerPos.method_10264(), centerPos.method_10260() + y); break;
/*     */             case field_11051:
/*     */               point.method_10103(centerPos.method_10263() + x, centerPos.method_10264() + y, centerPos.method_10260());
/*     */               break;
/*     */           } 
/*     */           drawBlockOutline(camera, matrices, level, bufferBuilder, (class_2338)point, colour, origin);
/*  74 */         }); } private static void drawBlockOutline(class_4184 camera, class_4587 matrices, class_638 level, class_287 bufferBuilder, class_2338 point, int colour, class_243 origin) { class_2680 blockState = level.method_8320(point);
/*  75 */     class_265 voxelShape = blockState.method_26172((class_1922)level, point, class_3726.method_16195(camera.method_19331()));
/*     */     
/*  77 */     matrices.method_22903();
/*  78 */     matrices.method_22904(point.method_10263() - origin.field_1352, point.method_10264() - origin.field_1351, point.method_10260() - origin.field_1350);
/*  79 */     Shapes.blockOutline(bufferBuilder, matrices.method_23760(), voxelShape, colour);
/*  80 */     matrices.method_22909(); }
/*     */ 
/*     */   
/*     */   private static void forEachBlock(int r, BiIntConsumer consumer) {
/*  84 */     int t1 = r / 16;
/*  85 */     int x = r;
/*  86 */     int y = 0;
/*  87 */     while (x >= y) {
/*  88 */       consumer.accept(x, y);
/*  89 */       consumer.accept(-x, y);
/*  90 */       consumer.accept(x, -y);
/*  91 */       consumer.accept(-x, -y);
/*  92 */       consumer.accept(y, x);
/*  93 */       consumer.accept(-y, x);
/*  94 */       consumer.accept(y, -x);
/*  95 */       consumer.accept(-y, -x);
/*     */       
/*  97 */       y++;
/*  98 */       t1 += y;
/*  99 */       int t2 = t1 - x;
/* 100 */       if (t2 >= 0) {
/* 101 */         t1 = t2;
/* 102 */         x--;
/*     */       } 
/*     */     } 
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\tools\ruler\RulerCircle.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */