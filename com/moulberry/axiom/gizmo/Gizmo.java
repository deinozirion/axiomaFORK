/*      */ package com.moulberry.axiom.gizmo;
/*      */ 
/*      */ import com.moulberry.axiom.core_rendering.AxiomRenderPipelines;
/*      */ import com.moulberry.axiom.render.VertexConsumerProvider;
/*      */ import com.moulberry.axiom.tools.Tool;
/*      */ import com.moulberry.axiom.utils.PositionUtils;
/*      */ import net.minecraft.class_2338;
/*      */ import net.minecraft.class_2350;
/*      */ import net.minecraft.class_2374;
/*      */ import net.minecraft.class_2382;
/*      */ import net.minecraft.class_243;
/*      */ import net.minecraft.class_287;
/*      */ import net.minecraft.class_290;
/*      */ import net.minecraft.class_293;
/*      */ import net.minecraft.class_310;
/*      */ import net.minecraft.class_3532;
/*      */ import net.minecraft.class_4184;
/*      */ import net.minecraft.class_4587;
/*      */ import net.minecraft.class_746;
/*      */ import org.jetbrains.annotations.Nullable;
/*      */ import org.joml.Intersectiond;
/*      */ import org.joml.Matrix4f;
/*      */ import org.joml.Quaternionf;
/*      */ import org.joml.Vector2d;
/*      */ import org.joml.Vector3d;
/*      */ import org.joml.Vector3dc;
/*      */ import org.joml.Vector3f;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ public class Gizmo
/*      */ {
/*      */   private class_243 targetPositionVec;
/*      */   private class_243 interpFromPosition;
/*   41 */   private float interpAmount = 0.0F;
/*   42 */   private long lastTime = 0L;
/*   43 */   private float axisMarkerTime = 0.0F;
/*      */   
/*   45 */   private GizmoTarget clickedTarget = null;
/*   46 */   private GizmoTarget hoveredTarget = null;
/*      */   
/*      */   private class_243 offsetFromBlockPos;
/*      */   
/*      */   public boolean enableRotation = false;
/*      */   public boolean yAxisRotationOnly = false;
/*      */   public boolean enableScale = false;
/*   53 */   public float rotationSnapRadians = 1.5707964F;
/*      */   public boolean enableAxes = true;
/*   55 */   public Quaternionf localRotation = null;
/*   56 */   public int translationSnapping = 1;
/*   57 */   public float minVisualScale = 10.0F;
/*      */   
/*   59 */   public int centerColour = 16777215;
/*      */   
/*   61 */   private float lockedDistanceMultiplier = -1.0F; private boolean plusX = true; private boolean plusY = true;
/*      */   private boolean plusZ = true;
/*      */   private boolean targetPlusX = true;
/*      */   private boolean targetPlusY = true;
/*      */   private boolean targetPlusZ = true;
/*      */   
/*      */   public static final class GizmoRotation extends Record { private final class_2350.class_2351 axis;
/*      */     private final float radians;
/*      */     
/*   70 */     public GizmoRotation(class_2350.class_2351 axis, float radians) { this.axis = axis; this.radians = radians; } public final String toString() { // Byte code:
/*      */       //   0: aload_0
/*      */       //   1: <illegal opcode> toString : (Lcom/moulberry/axiom/gizmo/Gizmo$GizmoRotation;)Ljava/lang/String;
/*      */       //   6: areturn
/*      */       // Line number table:
/*      */       //   Java source line number -> byte code offset
/*      */       //   #70	-> 0
/*      */       // Local variable table:
/*      */       //   start	length	slot	name	descriptor
/*   70 */       //   0	7	0	this	Lcom/moulberry/axiom/gizmo/Gizmo$GizmoRotation; } public class_2350.class_2351 axis() { return this.axis; } public final int hashCode() { // Byte code:
/*      */       //   0: aload_0
/*      */       //   1: <illegal opcode> hashCode : (Lcom/moulberry/axiom/gizmo/Gizmo$GizmoRotation;)I
/*      */       //   6: ireturn
/*      */       // Line number table:
/*      */       //   Java source line number -> byte code offset
/*      */       //   #70	-> 0
/*      */       // Local variable table:
/*      */       //   start	length	slot	name	descriptor
/*      */       //   0	7	0	this	Lcom/moulberry/axiom/gizmo/Gizmo$GizmoRotation; } public final boolean equals(Object o) { // Byte code:
/*      */       //   0: aload_0
/*      */       //   1: aload_1
/*      */       //   2: <illegal opcode> equals : (Lcom/moulberry/axiom/gizmo/Gizmo$GizmoRotation;Ljava/lang/Object;)Z
/*      */       //   7: ireturn
/*      */       // Line number table:
/*      */       //   Java source line number -> byte code offset
/*      */       //   #70	-> 0
/*      */       // Local variable table:
/*      */       //   start	length	slot	name	descriptor
/*      */       //   0	8	0	this	Lcom/moulberry/axiom/gizmo/Gizmo$GizmoRotation;
/*   70 */       //   0	8	1	o	Ljava/lang/Object; } public float radians() { return this.radians; }
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*      */     public Quaternionf toQuaternion() {
/*      */       // Byte code:
/*      */       //   0: getstatic com/moulberry/axiom/gizmo/Gizmo$1.$SwitchMap$net$minecraft$core$Direction$Axis : [I
/*      */       //   3: aload_0
/*      */       //   4: getfield axis : Lnet/minecraft/class_2350$class_2351;
/*      */       //   7: invokevirtual ordinal : ()I
/*      */       //   10: iaload
/*      */       //   11: tableswitch default -> 36, 1 -> 44, 2 -> 61, 3 -> 78
/*      */       //   36: new java/lang/IncompatibleClassChangeError
/*      */       //   39: dup
/*      */       //   40: invokespecial <init> : ()V
/*      */       //   43: athrow
/*      */       //   44: new org/joml/Quaternionf
/*      */       //   47: dup
/*      */       //   48: invokespecial <init> : ()V
/*      */       //   51: aload_0
/*      */       //   52: getfield radians : F
/*      */       //   55: invokevirtual rotateX : (F)Lorg/joml/Quaternionf;
/*      */       //   58: goto -> 92
/*      */       //   61: new org/joml/Quaternionf
/*      */       //   64: dup
/*      */       //   65: invokespecial <init> : ()V
/*      */       //   68: aload_0
/*      */       //   69: getfield radians : F
/*      */       //   72: invokevirtual rotateY : (F)Lorg/joml/Quaternionf;
/*      */       //   75: goto -> 92
/*      */       //   78: new org/joml/Quaternionf
/*      */       //   81: dup
/*      */       //   82: invokespecial <init> : ()V
/*      */       //   85: aload_0
/*      */       //   86: getfield radians : F
/*      */       //   89: invokevirtual rotateZ : (F)Lorg/joml/Quaternionf;
/*      */       //   92: areturn
/*      */       // Line number table:
/*      */       //   Java source line number -> byte code offset
/*      */       //   #72	-> 0
/*      */       //   #73	-> 44
/*      */       //   #74	-> 61
/*      */       //   #75	-> 78
/*      */       //   #72	-> 92
/*      */       // Local variable table:
/*      */       //   start	length	slot	name	descriptor
/*      */       //   0	93	0	this	Lcom/moulberry/axiom/gizmo/Gizmo$GizmoRotation;
/*      */     } }
/*      */ 
/*      */   
/*   80 */   private GizmoRotation rotation = null;
/*      */   public static final class GizmoScale extends Record { private final class_2350.class_2351 axis; private final boolean scaleAll; private final float scale;
/*   82 */     public GizmoScale(class_2350.class_2351 axis, boolean scaleAll, float scale) { this.axis = axis; this.scaleAll = scaleAll; this.scale = scale; } public final String toString() { // Byte code:
/*      */       //   0: aload_0
/*      */       //   1: <illegal opcode> toString : (Lcom/moulberry/axiom/gizmo/Gizmo$GizmoScale;)Ljava/lang/String;
/*      */       //   6: areturn
/*      */       // Line number table:
/*      */       //   Java source line number -> byte code offset
/*      */       //   #82	-> 0
/*      */       // Local variable table:
/*      */       //   start	length	slot	name	descriptor
/*      */       //   0	7	0	this	Lcom/moulberry/axiom/gizmo/Gizmo$GizmoScale; } public final int hashCode() { // Byte code:
/*      */       //   0: aload_0
/*      */       //   1: <illegal opcode> hashCode : (Lcom/moulberry/axiom/gizmo/Gizmo$GizmoScale;)I
/*      */       //   6: ireturn
/*      */       // Line number table:
/*      */       //   Java source line number -> byte code offset
/*      */       //   #82	-> 0
/*      */       // Local variable table:
/*      */       //   start	length	slot	name	descriptor
/*      */       //   0	7	0	this	Lcom/moulberry/axiom/gizmo/Gizmo$GizmoScale; } public final boolean equals(Object o) { // Byte code:
/*      */       //   0: aload_0
/*      */       //   1: aload_1
/*      */       //   2: <illegal opcode> equals : (Lcom/moulberry/axiom/gizmo/Gizmo$GizmoScale;Ljava/lang/Object;)Z
/*      */       //   7: ireturn
/*      */       // Line number table:
/*      */       //   Java source line number -> byte code offset
/*      */       //   #82	-> 0
/*      */       // Local variable table:
/*      */       //   start	length	slot	name	descriptor
/*      */       //   0	8	0	this	Lcom/moulberry/axiom/gizmo/Gizmo$GizmoScale;
/*   82 */       //   0	8	1	o	Ljava/lang/Object; } public class_2350.class_2351 axis() { return this.axis; } public boolean scaleAll() { return this.scaleAll; } public float scale() { return this.scale; }
/*      */      public float getScaleX() {
/*   84 */       return (this.scaleAll || this.axis == class_2350.class_2351.field_11048) ? this.scale : 1.0F;
/*      */     }
/*      */     public float getScaleY() {
/*   87 */       return (this.scaleAll || this.axis == class_2350.class_2351.field_11052) ? this.scale : 1.0F;
/*      */     }
/*      */     public float getScaleZ() {
/*   90 */       return (this.scaleAll || this.axis == class_2350.class_2351.field_11051) ? this.scale : 1.0F;
/*      */     } }
/*      */   
/*   93 */   private GizmoScale scale = null;
/*      */   
/*      */   public Gizmo(class_2338 target) {
/*   96 */     this(target, class_243.field_1353);
/*      */   }
/*      */   
/*      */   public Gizmo(class_2338 target, class_243 offsetFromBlockPos) {
/*  100 */     this.targetPositionVec = class_243.method_24953((class_2382)target);
/*  101 */     this.interpFromPosition = class_243.method_24954((class_2382)target);
/*  102 */     this.offsetFromBlockPos = offsetFromBlockPos;
/*      */   }
/*      */   
/*      */   public Gizmo(class_243 target) {
/*  106 */     this(target, class_243.field_1353);
/*      */   }
/*      */   
/*      */   public Gizmo(class_243 target, class_243 offsetFromBlockPos) {
/*  110 */     this.targetPositionVec = target;
/*  111 */     this.interpFromPosition = target.method_1023(0.5D, 0.5D, 0.5D);
/*  112 */     this.offsetFromBlockPos = offsetFromBlockPos;
/*      */   }
/*      */   
/*      */   public class_2338 getTargetPosition() {
/*  116 */     return class_2338.method_49638((class_2374)this.targetPositionVec);
/*      */   }
/*      */   
/*      */   public class_243 getTargetVec() {
/*  120 */     return this.targetPositionVec;
/*      */   }
/*      */   @Nullable
/*      */   public Quaternionf peekRotation() {
/*  124 */     return (this.rotation == null) ? null : this.rotation.toQuaternion();
/*      */   }
/*      */   @Nullable
/*      */   public GizmoRotation peekGizmoRotation() {
/*  128 */     return this.rotation;
/*      */   }
/*      */   
/*      */   public GizmoRotation popRotation() {
/*  132 */     if (isGrabbed() || this.rotation == null) return null; 
/*  133 */     GizmoRotation rotation = this.rotation;
/*  134 */     this.rotation = null;
/*  135 */     this.clickedTarget = null;
/*  136 */     return rotation;
/*      */   }
/*      */   @Nullable
/*      */   public GizmoScale peekScale() {
/*  140 */     return this.scale;
/*      */   }
/*      */   
/*      */   public GizmoScale popScale() {
/*  144 */     if (isGrabbed() || this.scale == null) return null; 
/*  145 */     GizmoScale scale = this.scale;
/*  146 */     this.scale = null;
/*  147 */     this.clickedTarget = null;
/*  148 */     return scale;
/*      */   }
/*      */   
/*      */   public boolean isGrabbed() {
/*  152 */     return (this.clickedTarget != null);
/*      */   }
/*      */   
/*      */   public boolean isScaleGrabbed() {
/*  156 */     return this.clickedTarget instanceof GizmoTarget.Scale1D;
/*      */   }
/*      */   
/*      */   public boolean isHovered() {
/*  160 */     return (this.hoveredTarget != null);
/*      */   }
/*      */   
/*      */   public boolean isCenterGrabbed() {
/*  164 */     return this.clickedTarget instanceof GizmoTarget.Move3D;
/*      */   }
/*      */   
/*      */   public boolean isCenterHovered() {
/*  168 */     return this.hoveredTarget instanceof GizmoTarget.Move3D; } public class_243 snapPosition(class_243 position, boolean increaseSnap, boolean snapX, boolean snapY, boolean snapZ) {
/*      */     double x;
/*      */     double y;
/*      */     double z;
/*  172 */     if (Tool.isShiftDown()) {
/*  173 */       return position;
/*      */     }
/*      */ 
/*      */     
/*  177 */     if (snapX) {
/*  178 */       if (increaseSnap) {
/*  179 */         x = Math.floor(position.field_1352);
/*      */       } else {
/*  181 */         x = Math.round((position.field_1352 - 0.5D) * this.translationSnapping) / this.translationSnapping;
/*      */       } 
/*      */     } else {
/*  184 */       x = position.field_1352 - 0.5D;
/*      */     } 
/*      */ 
/*      */     
/*  188 */     if (snapY) {
/*  189 */       if (increaseSnap) {
/*  190 */         y = Math.floor(position.field_1351);
/*      */       } else {
/*  192 */         y = Math.round((position.field_1351 - 0.5D) * this.translationSnapping) / this.translationSnapping;
/*      */       } 
/*      */     } else {
/*  195 */       y = position.field_1351 - 0.5D;
/*      */     } 
/*      */ 
/*      */ 
/*      */     
/*  200 */     if (snapZ) {
/*  201 */       if (increaseSnap) {
/*  202 */         z = Math.floor(position.field_1350);
/*      */       } else {
/*  204 */         z = Math.round((position.field_1350 - 0.5D) * this.translationSnapping) / this.translationSnapping;
/*      */       } 
/*      */     } else {
/*  207 */       z = position.field_1350 - 0.5D;
/*      */     } 
/*      */     
/*  210 */     return new class_243(x + 0.5D, y + 0.5D, z + 0.5D);
/*      */   }
/*      */   
/*      */   public class_243 getLowerCornerOfTargetPosition() {
/*  214 */     return new class_243(this.targetPositionVec.field_1352 - 0.5D, this.targetPositionVec.field_1351 - 0.5D, this.targetPositionVec.field_1350 - 0.5D);
/*      */   }
/*      */   
/*      */   public class_243 getInterpPosition() {
/*  218 */     return this.interpFromPosition.method_35590(getLowerCornerOfTargetPosition(), this.interpAmount).method_1031(0.5D, 0.5D, 0.5D).method_1019(this.offsetFromBlockPos);
/*      */   }
/*      */   
/*      */   public void handleScroll(int xScroll, int yScroll, boolean isCtrlDown, class_243 look) {
/*  222 */     this.axisMarkerTime = 40.0F;
/*      */     
/*  224 */     if (this.clickedTarget == null)
/*      */     
/*  226 */     { class_2350[] directions = PositionUtils.orderedByNearest(look);
/*  227 */       class_2350 mainDirection = directions[0];
/*  228 */       class_2350 secondaryDirection = findSecondaryAxis(directions);
/*      */       
/*  230 */       int translationSnapping = isCtrlDown ? 1 : this.translationSnapping;
/*      */       
/*  232 */       class_243 newPosition = this.targetPositionVec.method_43206(mainDirection, (yScroll / translationSnapping)).method_43206(secondaryDirection, (xScroll / translationSnapping));
/*  233 */       moveToWithoutChangingAxisTarget(newPosition); }
/*  234 */     else { GizmoTarget gizmoTarget = this.clickedTarget; if (gizmoTarget instanceof GizmoTarget.Move3D) { GizmoTarget.Move3D move3D = (GizmoTarget.Move3D)gizmoTarget;
/*      */         
/*  236 */         int translationSnapping = isCtrlDown ? 1 : this.translationSnapping;
/*  237 */         move3D.distance += (yScroll / translationSnapping);
/*  238 */         if (move3D.distance < 1.0F)
/*  239 */           move3D.distance = 1.0F;  }
/*      */        }
/*      */   
/*      */   }
/*      */   
/*      */   private void moveToWithoutChangingAxisTarget(class_243 newPos) {
/*  245 */     if (!newPos.equals(this.targetPositionVec)) {
/*  246 */       this.interpFromPosition = this.interpFromPosition.method_35590(getLowerCornerOfTargetPosition(), this.interpAmount);
/*  247 */       this.targetPositionVec = newPos;
/*  248 */       this.interpAmount = 0.0F;
/*      */     } 
/*      */   }
/*      */   
/*      */   public void moveToVec(class_243 newPosVec) {
/*  253 */     moveToWithoutChangingAxisTarget(newPosVec);
/*  254 */     GizmoTarget gizmoTarget = this.clickedTarget; if (gizmoTarget instanceof GizmoTarget.Move1D) { GizmoTarget.Move1D move1D = (GizmoTarget.Move1D)gizmoTarget;
/*  255 */       move1D.vector = move1D.vector.method_1019(newPosVec.method_1020(this.targetPositionVec)); }
/*  256 */     else { gizmoTarget = this.clickedTarget; if (gizmoTarget instanceof GizmoTarget.Move2D) { GizmoTarget.Move2D move2D = (GizmoTarget.Move2D)gizmoTarget;
/*  257 */         move2D.origin = move2D.origin.method_1019(newPosVec.method_1020(this.targetPositionVec)); }
/*      */        }
/*      */   
/*      */   }
/*      */   public void moveToVecInstantly(class_243 newPosVec) {
/*  262 */     moveToVec(newPosVec);
/*  263 */     this.interpAmount = 1.0F;
/*      */   }
/*      */   
/*      */   public void moveTo(class_2338 newPos) {
/*  267 */     moveToVec(class_243.method_24953((class_2382)newPos));
/*      */   }
/*      */   
/*      */   public void moveToInstantly(class_2338 newPos) {
/*  271 */     moveTo(newPos);
/*  272 */     this.interpAmount = 1.0F;
/*      */   }
/*      */   
/*      */   public void setAxisDirections(boolean plusX, boolean plusY, boolean plusZ) {
/*  276 */     this.targetPlusX = plusX;
/*  277 */     this.targetPlusY = plusY;
/*  278 */     this.targetPlusZ = plusZ;
/*      */   }
/*      */   
/*      */   public void setOffset(class_243 offsetFromBlockPos) {
/*  282 */     this.interpFromPosition = this.interpFromPosition.method_35590(getLowerCornerOfTargetPosition(), this.interpAmount);
/*  283 */     this.interpAmount = 0.0F;
/*      */     
/*  285 */     class_243 delta = offsetFromBlockPos.method_1020(this.offsetFromBlockPos);
/*  286 */     this.interpFromPosition = this.interpFromPosition.method_1020(delta);
/*      */     
/*  288 */     this.offsetFromBlockPos = offsetFromBlockPos;
/*      */   }
/*      */   
/*      */   public void setOffsetInstantly(class_243 offsetFromBlockPos) {
/*  292 */     this.offsetFromBlockPos = offsetFromBlockPos;
/*  293 */     this.interpAmount = 1.0F;
/*      */   }
/*      */   
/*      */   public class_243 getOffset() {
/*  297 */     return this.offsetFromBlockPos;
/*      */   }
/*      */   
/*      */   private static class_2350 findSecondaryAxis(class_2350[] directions) {
/*  301 */     for (class_2350 direction : directions) {
/*  302 */       switch (direction) {
/*      */         case field_11043:
/*  304 */           return class_2350.field_11039;
/*      */         
/*      */         case field_11035:
/*  307 */           return class_2350.field_11034;
/*      */         
/*      */         case field_11039:
/*  310 */           return class_2350.field_11035;
/*      */         
/*      */         case field_11034:
/*  313 */           return class_2350.field_11043;
/*      */       } 
/*      */     
/*      */     } 
/*  317 */     return class_2350.field_11043;
/*      */   }
/*      */   
/*      */   public boolean leftClick() {
/*  321 */     if (this.hoveredTarget == null) return false;
/*      */     
/*  323 */     if (!this.enableAxes) {
/*  324 */       this.enableAxes = true;
/*      */     } else {
/*  326 */       this.clickedTarget = this.hoveredTarget;
/*      */     } 
/*      */     
/*  329 */     return true;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void update(long time, class_243 lookDirection, boolean holdingLmb, boolean pressingCtrl, boolean showHover) {
/*      */     // Byte code:
/*      */     //   0: invokestatic method_1551 : ()Lnet/minecraft/class_310;
/*      */     //   3: getfield field_1724 : Lnet/minecraft/class_746;
/*      */     //   6: invokestatic requireNonNull : (Ljava/lang/Object;)Ljava/lang/Object;
/*      */     //   9: checkcast net/minecraft/class_746
/*      */     //   12: astore #7
/*      */     //   14: aload_0
/*      */     //   15: getfield enableAxes : Z
/*      */     //   18: ifeq -> 253
/*      */     //   21: invokestatic isActive : ()Z
/*      */     //   24: ifeq -> 253
/*      */     //   27: getstatic com/moulberry/axiom/editor/EditorUI.canProcessKeybinds : Z
/*      */     //   30: ifeq -> 253
/*      */     //   33: aload #7
/*      */     //   35: invokestatic method_10159 : (Lnet/minecraft/class_1297;)[Lnet/minecraft/class_2350;
/*      */     //   38: astore #8
/*      */     //   40: aconst_null
/*      */     //   41: astore #9
/*      */     //   43: aload #8
/*      */     //   45: astore #10
/*      */     //   47: aload #10
/*      */     //   49: arraylength
/*      */     //   50: istore #11
/*      */     //   52: iconst_0
/*      */     //   53: istore #12
/*      */     //   55: iload #12
/*      */     //   57: iload #11
/*      */     //   59: if_icmpge -> 93
/*      */     //   62: aload #10
/*      */     //   64: iload #12
/*      */     //   66: aaload
/*      */     //   67: astore #13
/*      */     //   69: aload #13
/*      */     //   71: invokevirtual method_10166 : ()Lnet/minecraft/class_2350$class_2351;
/*      */     //   74: getstatic net/minecraft/class_2350$class_2351.field_11052 : Lnet/minecraft/class_2350$class_2351;
/*      */     //   77: if_acmpeq -> 87
/*      */     //   80: aload #13
/*      */     //   82: astore #9
/*      */     //   84: goto -> 93
/*      */     //   87: iinc #12, 1
/*      */     //   90: goto -> 55
/*      */     //   93: aload #9
/*      */     //   95: ifnull -> 203
/*      */     //   98: getstatic com/moulberry/axiom/editor/keybinds/Keybinds.NUDGE_FORWARDS : Lcom/moulberry/axiom/editor/keybinds/Keybind;
/*      */     //   101: iconst_1
/*      */     //   102: invokevirtual isPressed : (Z)Z
/*      */     //   105: ifeq -> 122
/*      */     //   108: aload_0
/*      */     //   109: aload_0
/*      */     //   110: invokevirtual getTargetVec : ()Lnet/minecraft/class_243;
/*      */     //   113: aload #9
/*      */     //   115: dconst_1
/*      */     //   116: invokevirtual method_43206 : (Lnet/minecraft/class_2350;D)Lnet/minecraft/class_243;
/*      */     //   119: invokevirtual moveToVecInstantly : (Lnet/minecraft/class_243;)V
/*      */     //   122: getstatic com/moulberry/axiom/editor/keybinds/Keybinds.NUDGE_BACKWARDS : Lcom/moulberry/axiom/editor/keybinds/Keybind;
/*      */     //   125: iconst_1
/*      */     //   126: invokevirtual isPressed : (Z)Z
/*      */     //   129: ifeq -> 149
/*      */     //   132: aload_0
/*      */     //   133: aload_0
/*      */     //   134: invokevirtual getTargetVec : ()Lnet/minecraft/class_243;
/*      */     //   137: aload #9
/*      */     //   139: invokevirtual method_10153 : ()Lnet/minecraft/class_2350;
/*      */     //   142: dconst_1
/*      */     //   143: invokevirtual method_43206 : (Lnet/minecraft/class_2350;D)Lnet/minecraft/class_243;
/*      */     //   146: invokevirtual moveToVecInstantly : (Lnet/minecraft/class_243;)V
/*      */     //   149: getstatic com/moulberry/axiom/editor/keybinds/Keybinds.NUDGE_RIGHT : Lcom/moulberry/axiom/editor/keybinds/Keybind;
/*      */     //   152: iconst_1
/*      */     //   153: invokevirtual isPressed : (Z)Z
/*      */     //   156: ifeq -> 176
/*      */     //   159: aload_0
/*      */     //   160: aload_0
/*      */     //   161: invokevirtual getTargetVec : ()Lnet/minecraft/class_243;
/*      */     //   164: aload #9
/*      */     //   166: invokevirtual method_10170 : ()Lnet/minecraft/class_2350;
/*      */     //   169: dconst_1
/*      */     //   170: invokevirtual method_43206 : (Lnet/minecraft/class_2350;D)Lnet/minecraft/class_243;
/*      */     //   173: invokevirtual moveToVecInstantly : (Lnet/minecraft/class_243;)V
/*      */     //   176: getstatic com/moulberry/axiom/editor/keybinds/Keybinds.NUDGE_LEFT : Lcom/moulberry/axiom/editor/keybinds/Keybind;
/*      */     //   179: iconst_1
/*      */     //   180: invokevirtual isPressed : (Z)Z
/*      */     //   183: ifeq -> 203
/*      */     //   186: aload_0
/*      */     //   187: aload_0
/*      */     //   188: invokevirtual getTargetVec : ()Lnet/minecraft/class_243;
/*      */     //   191: aload #9
/*      */     //   193: invokevirtual method_10160 : ()Lnet/minecraft/class_2350;
/*      */     //   196: dconst_1
/*      */     //   197: invokevirtual method_43206 : (Lnet/minecraft/class_2350;D)Lnet/minecraft/class_243;
/*      */     //   200: invokevirtual moveToVecInstantly : (Lnet/minecraft/class_243;)V
/*      */     //   203: getstatic com/moulberry/axiom/editor/keybinds/Keybinds.NUDGE_PLUS_Y : Lcom/moulberry/axiom/editor/keybinds/Keybind;
/*      */     //   206: iconst_1
/*      */     //   207: invokevirtual isPressed : (Z)Z
/*      */     //   210: ifeq -> 228
/*      */     //   213: aload_0
/*      */     //   214: aload_0
/*      */     //   215: invokevirtual getTargetVec : ()Lnet/minecraft/class_243;
/*      */     //   218: getstatic net/minecraft/class_2350.field_11036 : Lnet/minecraft/class_2350;
/*      */     //   221: dconst_1
/*      */     //   222: invokevirtual method_43206 : (Lnet/minecraft/class_2350;D)Lnet/minecraft/class_243;
/*      */     //   225: invokevirtual moveToVecInstantly : (Lnet/minecraft/class_243;)V
/*      */     //   228: getstatic com/moulberry/axiom/editor/keybinds/Keybinds.NUDGE_MINUS_Y : Lcom/moulberry/axiom/editor/keybinds/Keybind;
/*      */     //   231: iconst_1
/*      */     //   232: invokevirtual isPressed : (Z)Z
/*      */     //   235: ifeq -> 253
/*      */     //   238: aload_0
/*      */     //   239: aload_0
/*      */     //   240: invokevirtual getTargetVec : ()Lnet/minecraft/class_243;
/*      */     //   243: getstatic net/minecraft/class_2350.field_11033 : Lnet/minecraft/class_2350;
/*      */     //   246: dconst_1
/*      */     //   247: invokevirtual method_43206 : (Lnet/minecraft/class_2350;D)Lnet/minecraft/class_243;
/*      */     //   250: invokevirtual moveToVecInstantly : (Lnet/minecraft/class_243;)V
/*      */     //   253: iload #4
/*      */     //   255: ifne -> 263
/*      */     //   258: aload_0
/*      */     //   259: aconst_null
/*      */     //   260: putfield clickedTarget : Lcom/moulberry/axiom/gizmo/GizmoTarget;
/*      */     //   263: aload_0
/*      */     //   264: getfield clickedTarget : Lcom/moulberry/axiom/gizmo/GizmoTarget;
/*      */     //   267: ifnonnull -> 279
/*      */     //   270: aload_0
/*      */     //   271: ldc -1.0
/*      */     //   273: putfield lockedDistanceMultiplier : F
/*      */     //   276: goto -> 301
/*      */     //   279: aload_0
/*      */     //   280: getfield lockedDistanceMultiplier : F
/*      */     //   283: fconst_0
/*      */     //   284: fcmpg
/*      */     //   285: ifge -> 301
/*      */     //   288: aload_0
/*      */     //   289: aload_0
/*      */     //   290: aload #7
/*      */     //   292: invokevirtual method_33571 : ()Lnet/minecraft/class_243;
/*      */     //   295: invokevirtual getDistanceMultiplier : (Lnet/minecraft/class_243;)F
/*      */     //   298: putfield lockedDistanceMultiplier : F
/*      */     //   301: aload_0
/*      */     //   302: getfield clickedTarget : Lcom/moulberry/axiom/gizmo/GizmoTarget;
/*      */     //   305: ifnull -> 3075
/*      */     //   308: aload_3
/*      */     //   309: ifnull -> 3075
/*      */     //   312: aload_0
/*      */     //   313: getfield clickedTarget : Lcom/moulberry/axiom/gizmo/GizmoTarget;
/*      */     //   316: astore #13
/*      */     //   318: aload #13
/*      */     //   320: instanceof com/moulberry/axiom/gizmo/GizmoTarget$Move3D
/*      */     //   323: ifeq -> 400
/*      */     //   326: aload #13
/*      */     //   328: checkcast com/moulberry/axiom/gizmo/GizmoTarget$Move3D
/*      */     //   331: astore #8
/*      */     //   333: aload_0
/*      */     //   334: getfield axisMarkerTime : F
/*      */     //   337: ldc_w 20.0
/*      */     //   340: fcmpg
/*      */     //   341: ifge -> 351
/*      */     //   344: aload_0
/*      */     //   345: ldc_w 20.0
/*      */     //   348: putfield axisMarkerTime : F
/*      */     //   351: aload_3
/*      */     //   352: aload #8
/*      */     //   354: getfield distance : F
/*      */     //   357: f2d
/*      */     //   358: invokevirtual method_1021 : (D)Lnet/minecraft/class_243;
/*      */     //   361: astore #13
/*      */     //   363: aload #7
/*      */     //   365: invokevirtual method_33571 : ()Lnet/minecraft/class_243;
/*      */     //   368: aload_0
/*      */     //   369: getfield offsetFromBlockPos : Lnet/minecraft/class_243;
/*      */     //   372: invokevirtual method_1020 : (Lnet/minecraft/class_243;)Lnet/minecraft/class_243;
/*      */     //   375: aload #13
/*      */     //   377: invokevirtual method_1019 : (Lnet/minecraft/class_243;)Lnet/minecraft/class_243;
/*      */     //   380: astore #13
/*      */     //   382: aload_0
/*      */     //   383: aload_0
/*      */     //   384: aload #13
/*      */     //   386: iload #5
/*      */     //   388: iconst_1
/*      */     //   389: iconst_1
/*      */     //   390: iconst_1
/*      */     //   391: invokevirtual snapPosition : (Lnet/minecraft/class_243;ZZZZ)Lnet/minecraft/class_243;
/*      */     //   394: invokevirtual moveToWithoutChangingAxisTarget : (Lnet/minecraft/class_243;)V
/*      */     //   397: goto -> 3153
/*      */     //   400: aload_0
/*      */     //   401: getfield clickedTarget : Lcom/moulberry/axiom/gizmo/GizmoTarget;
/*      */     //   404: astore #13
/*      */     //   406: aload #13
/*      */     //   408: instanceof com/moulberry/axiom/gizmo/GizmoTarget$Move1D
/*      */     //   411: ifeq -> 774
/*      */     //   414: aload #13
/*      */     //   416: checkcast com/moulberry/axiom/gizmo/GizmoTarget$Move1D
/*      */     //   419: astore #9
/*      */     //   421: aload_0
/*      */     //   422: getfield enableAxes : Z
/*      */     //   425: ifeq -> 774
/*      */     //   428: aload_0
/*      */     //   429: getfield axisMarkerTime : F
/*      */     //   432: ldc_w 20.0
/*      */     //   435: fcmpg
/*      */     //   436: ifge -> 446
/*      */     //   439: aload_0
/*      */     //   440: ldc_w 20.0
/*      */     //   443: putfield axisMarkerTime : F
/*      */     //   446: aload #7
/*      */     //   448: invokevirtual method_33571 : ()Lnet/minecraft/class_243;
/*      */     //   451: aload_0
/*      */     //   452: getfield offsetFromBlockPos : Lnet/minecraft/class_243;
/*      */     //   455: invokevirtual method_1020 : (Lnet/minecraft/class_243;)Lnet/minecraft/class_243;
/*      */     //   458: astore #13
/*      */     //   460: aload #13
/*      */     //   462: aload_3
/*      */     //   463: ldc2_w 2000.0
/*      */     //   466: invokevirtual method_1021 : (D)Lnet/minecraft/class_243;
/*      */     //   469: invokevirtual method_1019 : (Lnet/minecraft/class_243;)Lnet/minecraft/class_243;
/*      */     //   472: astore #14
/*      */     //   474: new org/joml/Vector3d
/*      */     //   477: dup
/*      */     //   478: invokespecial <init> : ()V
/*      */     //   481: astore #15
/*      */     //   483: aload #9
/*      */     //   485: getfield origin : Lnet/minecraft/class_243;
/*      */     //   488: getfield field_1352 : D
/*      */     //   491: aload #9
/*      */     //   493: getfield vector : Lnet/minecraft/class_243;
/*      */     //   496: getfield field_1352 : D
/*      */     //   499: ldc2_w 500.0
/*      */     //   502: dmul
/*      */     //   503: dsub
/*      */     //   504: aload #9
/*      */     //   506: getfield origin : Lnet/minecraft/class_243;
/*      */     //   509: getfield field_1351 : D
/*      */     //   512: aload #9
/*      */     //   514: getfield vector : Lnet/minecraft/class_243;
/*      */     //   517: getfield field_1351 : D
/*      */     //   520: ldc2_w 500.0
/*      */     //   523: dmul
/*      */     //   524: dsub
/*      */     //   525: aload #9
/*      */     //   527: getfield origin : Lnet/minecraft/class_243;
/*      */     //   530: getfield field_1350 : D
/*      */     //   533: aload #9
/*      */     //   535: getfield vector : Lnet/minecraft/class_243;
/*      */     //   538: getfield field_1350 : D
/*      */     //   541: ldc2_w 500.0
/*      */     //   544: dmul
/*      */     //   545: dsub
/*      */     //   546: aload #9
/*      */     //   548: getfield origin : Lnet/minecraft/class_243;
/*      */     //   551: getfield field_1352 : D
/*      */     //   554: aload #9
/*      */     //   556: getfield vector : Lnet/minecraft/class_243;
/*      */     //   559: getfield field_1352 : D
/*      */     //   562: ldc2_w 500.0
/*      */     //   565: dmul
/*      */     //   566: dadd
/*      */     //   567: aload #9
/*      */     //   569: getfield origin : Lnet/minecraft/class_243;
/*      */     //   572: getfield field_1351 : D
/*      */     //   575: aload #9
/*      */     //   577: getfield vector : Lnet/minecraft/class_243;
/*      */     //   580: getfield field_1351 : D
/*      */     //   583: ldc2_w 500.0
/*      */     //   586: dmul
/*      */     //   587: dadd
/*      */     //   588: aload #9
/*      */     //   590: getfield origin : Lnet/minecraft/class_243;
/*      */     //   593: getfield field_1350 : D
/*      */     //   596: aload #9
/*      */     //   598: getfield vector : Lnet/minecraft/class_243;
/*      */     //   601: getfield field_1350 : D
/*      */     //   604: ldc2_w 500.0
/*      */     //   607: dmul
/*      */     //   608: dadd
/*      */     //   609: aload #13
/*      */     //   611: getfield field_1352 : D
/*      */     //   614: aload #13
/*      */     //   616: getfield field_1351 : D
/*      */     //   619: aload #13
/*      */     //   621: getfield field_1350 : D
/*      */     //   624: aload #14
/*      */     //   626: getfield field_1352 : D
/*      */     //   629: aload #14
/*      */     //   631: getfield field_1351 : D
/*      */     //   634: aload #14
/*      */     //   636: getfield field_1350 : D
/*      */     //   639: aload #15
/*      */     //   641: new org/joml/Vector3d
/*      */     //   644: dup
/*      */     //   645: invokespecial <init> : ()V
/*      */     //   648: invokestatic findClosestPointsLineSegments : (DDDDDDDDDDDDLorg/joml/Vector3d;Lorg/joml/Vector3d;)D
/*      */     //   651: pop2
/*      */     //   652: aload #9
/*      */     //   654: getfield clickedAxis : Lnet/minecraft/class_2350$class_2351;
/*      */     //   657: getstatic net/minecraft/class_2350$class_2351.field_11048 : Lnet/minecraft/class_2350$class_2351;
/*      */     //   660: if_acmpne -> 667
/*      */     //   663: iconst_1
/*      */     //   664: goto -> 668
/*      */     //   667: iconst_0
/*      */     //   668: istore #16
/*      */     //   670: aload #9
/*      */     //   672: getfield clickedAxis : Lnet/minecraft/class_2350$class_2351;
/*      */     //   675: getstatic net/minecraft/class_2350$class_2351.field_11052 : Lnet/minecraft/class_2350$class_2351;
/*      */     //   678: if_acmpne -> 685
/*      */     //   681: iconst_1
/*      */     //   682: goto -> 686
/*      */     //   685: iconst_0
/*      */     //   686: istore #17
/*      */     //   688: aload #9
/*      */     //   690: getfield clickedAxis : Lnet/minecraft/class_2350$class_2351;
/*      */     //   693: getstatic net/minecraft/class_2350$class_2351.field_11051 : Lnet/minecraft/class_2350$class_2351;
/*      */     //   696: if_acmpne -> 703
/*      */     //   699: iconst_1
/*      */     //   700: goto -> 704
/*      */     //   703: iconst_0
/*      */     //   704: istore #18
/*      */     //   706: aload_0
/*      */     //   707: aload_0
/*      */     //   708: new net/minecraft/class_243
/*      */     //   711: dup
/*      */     //   712: aload #15
/*      */     //   714: getfield x : D
/*      */     //   717: aload #9
/*      */     //   719: getfield vector : Lnet/minecraft/class_243;
/*      */     //   722: getfield field_1352 : D
/*      */     //   725: dsub
/*      */     //   726: aload #15
/*      */     //   728: getfield y : D
/*      */     //   731: aload #9
/*      */     //   733: getfield vector : Lnet/minecraft/class_243;
/*      */     //   736: getfield field_1351 : D
/*      */     //   739: dsub
/*      */     //   740: aload #15
/*      */     //   742: getfield z : D
/*      */     //   745: aload #9
/*      */     //   747: getfield vector : Lnet/minecraft/class_243;
/*      */     //   750: getfield field_1350 : D
/*      */     //   753: dsub
/*      */     //   754: invokespecial <init> : (DDD)V
/*      */     //   757: iload #5
/*      */     //   759: iload #16
/*      */     //   761: iload #17
/*      */     //   763: iload #18
/*      */     //   765: invokevirtual snapPosition : (Lnet/minecraft/class_243;ZZZZ)Lnet/minecraft/class_243;
/*      */     //   768: invokevirtual moveToWithoutChangingAxisTarget : (Lnet/minecraft/class_243;)V
/*      */     //   771: goto -> 3153
/*      */     //   774: aload_0
/*      */     //   775: getfield clickedTarget : Lcom/moulberry/axiom/gizmo/GizmoTarget;
/*      */     //   778: astore #13
/*      */     //   780: aload #13
/*      */     //   782: instanceof com/moulberry/axiom/gizmo/GizmoTarget$Move2D
/*      */     //   785: ifeq -> 1429
/*      */     //   788: aload #13
/*      */     //   790: checkcast com/moulberry/axiom/gizmo/GizmoTarget$Move2D
/*      */     //   793: astore #10
/*      */     //   795: aload_0
/*      */     //   796: getfield enableAxes : Z
/*      */     //   799: ifeq -> 1429
/*      */     //   802: aload_0
/*      */     //   803: getfield axisMarkerTime : F
/*      */     //   806: ldc_w 20.0
/*      */     //   809: fcmpg
/*      */     //   810: ifge -> 820
/*      */     //   813: aload_0
/*      */     //   814: ldc_w 20.0
/*      */     //   817: putfield axisMarkerTime : F
/*      */     //   820: aload #7
/*      */     //   822: invokevirtual method_33571 : ()Lnet/minecraft/class_243;
/*      */     //   825: astore #13
/*      */     //   827: aload #13
/*      */     //   829: aload_3
/*      */     //   830: ldc2_w 2000.0
/*      */     //   833: invokevirtual method_1021 : (D)Lnet/minecraft/class_243;
/*      */     //   836: invokevirtual method_1019 : (Lnet/minecraft/class_243;)Lnet/minecraft/class_243;
/*      */     //   839: astore #14
/*      */     //   841: aload_0
/*      */     //   842: getfield targetPositionVec : Lnet/minecraft/class_243;
/*      */     //   845: aload_0
/*      */     //   846: getfield offsetFromBlockPos : Lnet/minecraft/class_243;
/*      */     //   849: invokevirtual method_1019 : (Lnet/minecraft/class_243;)Lnet/minecraft/class_243;
/*      */     //   852: astore #15
/*      */     //   854: new org/joml/Vector3d
/*      */     //   857: dup
/*      */     //   858: invokespecial <init> : ()V
/*      */     //   861: astore #16
/*      */     //   863: getstatic com/moulberry/axiom/gizmo/Gizmo$1.$SwitchMap$net$minecraft$core$Direction$Axis : [I
/*      */     //   866: aload #10
/*      */     //   868: getfield axis : Lnet/minecraft/class_2350$class_2351;
/*      */     //   871: invokevirtual ordinal : ()I
/*      */     //   874: iaload
/*      */     //   875: tableswitch default -> 900, 1 -> 908, 2 -> 1033, 3 -> 1158
/*      */     //   900: new java/lang/IncompatibleClassChangeError
/*      */     //   903: dup
/*      */     //   904: invokespecial <init> : ()V
/*      */     //   907: athrow
/*      */     //   908: new org/joml/Vector3d
/*      */     //   911: dup
/*      */     //   912: dconst_1
/*      */     //   913: dconst_0
/*      */     //   914: dconst_0
/*      */     //   915: invokespecial <init> : (DDD)V
/*      */     //   918: astore #17
/*      */     //   920: aload_0
/*      */     //   921: getfield localRotation : Lorg/joml/Quaternionf;
/*      */     //   924: ifnull -> 937
/*      */     //   927: aload_0
/*      */     //   928: getfield localRotation : Lorg/joml/Quaternionf;
/*      */     //   931: aload #17
/*      */     //   933: invokevirtual transform : (Lorg/joml/Vector3d;)Lorg/joml/Vector3d;
/*      */     //   936: pop
/*      */     //   937: aload #17
/*      */     //   939: getfield x : D
/*      */     //   942: aload #15
/*      */     //   944: getfield field_1352 : D
/*      */     //   947: dmul
/*      */     //   948: aload #17
/*      */     //   950: getfield y : D
/*      */     //   953: aload #15
/*      */     //   955: getfield field_1351 : D
/*      */     //   958: dmul
/*      */     //   959: dadd
/*      */     //   960: aload #17
/*      */     //   962: getfield z : D
/*      */     //   965: aload #15
/*      */     //   967: getfield field_1350 : D
/*      */     //   970: dmul
/*      */     //   971: dadd
/*      */     //   972: dstore #18
/*      */     //   974: aload #13
/*      */     //   976: getfield field_1352 : D
/*      */     //   979: aload #13
/*      */     //   981: getfield field_1351 : D
/*      */     //   984: aload #13
/*      */     //   986: getfield field_1350 : D
/*      */     //   989: aload #14
/*      */     //   991: getfield field_1352 : D
/*      */     //   994: aload #14
/*      */     //   996: getfield field_1351 : D
/*      */     //   999: aload #14
/*      */     //   1001: getfield field_1350 : D
/*      */     //   1004: aload #17
/*      */     //   1006: getfield x : D
/*      */     //   1009: aload #17
/*      */     //   1011: getfield y : D
/*      */     //   1014: aload #17
/*      */     //   1016: getfield z : D
/*      */     //   1019: dload #18
/*      */     //   1021: dneg
/*      */     //   1022: aload #16
/*      */     //   1024: invokestatic intersectLineSegmentPlane : (DDDDDDDDDDLorg/joml/Vector3d;)Z
/*      */     //   1027: ifeq -> 1426
/*      */     //   1030: goto -> 1283
/*      */     //   1033: new org/joml/Vector3d
/*      */     //   1036: dup
/*      */     //   1037: dconst_0
/*      */     //   1038: dconst_1
/*      */     //   1039: dconst_0
/*      */     //   1040: invokespecial <init> : (DDD)V
/*      */     //   1043: astore #17
/*      */     //   1045: aload_0
/*      */     //   1046: getfield localRotation : Lorg/joml/Quaternionf;
/*      */     //   1049: ifnull -> 1062
/*      */     //   1052: aload_0
/*      */     //   1053: getfield localRotation : Lorg/joml/Quaternionf;
/*      */     //   1056: aload #17
/*      */     //   1058: invokevirtual transform : (Lorg/joml/Vector3d;)Lorg/joml/Vector3d;
/*      */     //   1061: pop
/*      */     //   1062: aload #17
/*      */     //   1064: getfield x : D
/*      */     //   1067: aload #15
/*      */     //   1069: getfield field_1352 : D
/*      */     //   1072: dmul
/*      */     //   1073: aload #17
/*      */     //   1075: getfield y : D
/*      */     //   1078: aload #15
/*      */     //   1080: getfield field_1351 : D
/*      */     //   1083: dmul
/*      */     //   1084: dadd
/*      */     //   1085: aload #17
/*      */     //   1087: getfield z : D
/*      */     //   1090: aload #15
/*      */     //   1092: getfield field_1350 : D
/*      */     //   1095: dmul
/*      */     //   1096: dadd
/*      */     //   1097: dstore #18
/*      */     //   1099: aload #13
/*      */     //   1101: getfield field_1352 : D
/*      */     //   1104: aload #13
/*      */     //   1106: getfield field_1351 : D
/*      */     //   1109: aload #13
/*      */     //   1111: getfield field_1350 : D
/*      */     //   1114: aload #14
/*      */     //   1116: getfield field_1352 : D
/*      */     //   1119: aload #14
/*      */     //   1121: getfield field_1351 : D
/*      */     //   1124: aload #14
/*      */     //   1126: getfield field_1350 : D
/*      */     //   1129: aload #17
/*      */     //   1131: getfield x : D
/*      */     //   1134: aload #17
/*      */     //   1136: getfield y : D
/*      */     //   1139: aload #17
/*      */     //   1141: getfield z : D
/*      */     //   1144: dload #18
/*      */     //   1146: dneg
/*      */     //   1147: aload #16
/*      */     //   1149: invokestatic intersectLineSegmentPlane : (DDDDDDDDDDLorg/joml/Vector3d;)Z
/*      */     //   1152: ifeq -> 1426
/*      */     //   1155: goto -> 1283
/*      */     //   1158: new org/joml/Vector3d
/*      */     //   1161: dup
/*      */     //   1162: dconst_0
/*      */     //   1163: dconst_0
/*      */     //   1164: dconst_1
/*      */     //   1165: invokespecial <init> : (DDD)V
/*      */     //   1168: astore #17
/*      */     //   1170: aload_0
/*      */     //   1171: getfield localRotation : Lorg/joml/Quaternionf;
/*      */     //   1174: ifnull -> 1187
/*      */     //   1177: aload_0
/*      */     //   1178: getfield localRotation : Lorg/joml/Quaternionf;
/*      */     //   1181: aload #17
/*      */     //   1183: invokevirtual transform : (Lorg/joml/Vector3d;)Lorg/joml/Vector3d;
/*      */     //   1186: pop
/*      */     //   1187: aload #17
/*      */     //   1189: getfield x : D
/*      */     //   1192: aload #15
/*      */     //   1194: getfield field_1352 : D
/*      */     //   1197: dmul
/*      */     //   1198: aload #17
/*      */     //   1200: getfield y : D
/*      */     //   1203: aload #15
/*      */     //   1205: getfield field_1351 : D
/*      */     //   1208: dmul
/*      */     //   1209: dadd
/*      */     //   1210: aload #17
/*      */     //   1212: getfield z : D
/*      */     //   1215: aload #15
/*      */     //   1217: getfield field_1350 : D
/*      */     //   1220: dmul
/*      */     //   1221: dadd
/*      */     //   1222: dstore #18
/*      */     //   1224: aload #13
/*      */     //   1226: getfield field_1352 : D
/*      */     //   1229: aload #13
/*      */     //   1231: getfield field_1351 : D
/*      */     //   1234: aload #13
/*      */     //   1236: getfield field_1350 : D
/*      */     //   1239: aload #14
/*      */     //   1241: getfield field_1352 : D
/*      */     //   1244: aload #14
/*      */     //   1246: getfield field_1351 : D
/*      */     //   1249: aload #14
/*      */     //   1251: getfield field_1350 : D
/*      */     //   1254: aload #17
/*      */     //   1256: getfield x : D
/*      */     //   1259: aload #17
/*      */     //   1261: getfield y : D
/*      */     //   1264: aload #17
/*      */     //   1266: getfield z : D
/*      */     //   1269: dload #18
/*      */     //   1271: dneg
/*      */     //   1272: aload #16
/*      */     //   1274: invokestatic intersectLineSegmentPlane : (DDDDDDDDDDLorg/joml/Vector3d;)Z
/*      */     //   1277: ifeq -> 1426
/*      */     //   1280: goto -> 1283
/*      */     //   1283: aload #10
/*      */     //   1285: getfield axis : Lnet/minecraft/class_2350$class_2351;
/*      */     //   1288: getstatic net/minecraft/class_2350$class_2351.field_11048 : Lnet/minecraft/class_2350$class_2351;
/*      */     //   1291: if_acmpeq -> 1298
/*      */     //   1294: iconst_1
/*      */     //   1295: goto -> 1299
/*      */     //   1298: iconst_0
/*      */     //   1299: istore #17
/*      */     //   1301: aload #10
/*      */     //   1303: getfield axis : Lnet/minecraft/class_2350$class_2351;
/*      */     //   1306: getstatic net/minecraft/class_2350$class_2351.field_11052 : Lnet/minecraft/class_2350$class_2351;
/*      */     //   1309: if_acmpeq -> 1316
/*      */     //   1312: iconst_1
/*      */     //   1313: goto -> 1317
/*      */     //   1316: iconst_0
/*      */     //   1317: istore #18
/*      */     //   1319: aload #10
/*      */     //   1321: getfield axis : Lnet/minecraft/class_2350$class_2351;
/*      */     //   1324: getstatic net/minecraft/class_2350$class_2351.field_11051 : Lnet/minecraft/class_2350$class_2351;
/*      */     //   1327: if_acmpeq -> 1334
/*      */     //   1330: iconst_1
/*      */     //   1331: goto -> 1335
/*      */     //   1334: iconst_0
/*      */     //   1335: istore #19
/*      */     //   1337: aload_0
/*      */     //   1338: aload_0
/*      */     //   1339: new net/minecraft/class_243
/*      */     //   1342: dup
/*      */     //   1343: aload #16
/*      */     //   1345: getfield x : D
/*      */     //   1348: aload #10
/*      */     //   1350: getfield origin : Lnet/minecraft/class_243;
/*      */     //   1353: getfield field_1352 : D
/*      */     //   1356: dsub
/*      */     //   1357: aload_0
/*      */     //   1358: getfield offsetFromBlockPos : Lnet/minecraft/class_243;
/*      */     //   1361: getfield field_1352 : D
/*      */     //   1364: dsub
/*      */     //   1365: aload #16
/*      */     //   1367: getfield y : D
/*      */     //   1370: aload #10
/*      */     //   1372: getfield origin : Lnet/minecraft/class_243;
/*      */     //   1375: getfield field_1351 : D
/*      */     //   1378: dsub
/*      */     //   1379: aload_0
/*      */     //   1380: getfield offsetFromBlockPos : Lnet/minecraft/class_243;
/*      */     //   1383: getfield field_1351 : D
/*      */     //   1386: dsub
/*      */     //   1387: aload #16
/*      */     //   1389: getfield z : D
/*      */     //   1392: aload #10
/*      */     //   1394: getfield origin : Lnet/minecraft/class_243;
/*      */     //   1397: getfield field_1350 : D
/*      */     //   1400: dsub
/*      */     //   1401: aload_0
/*      */     //   1402: getfield offsetFromBlockPos : Lnet/minecraft/class_243;
/*      */     //   1405: getfield field_1350 : D
/*      */     //   1408: dsub
/*      */     //   1409: invokespecial <init> : (DDD)V
/*      */     //   1412: iload #5
/*      */     //   1414: iload #17
/*      */     //   1416: iload #18
/*      */     //   1418: iload #19
/*      */     //   1420: invokevirtual snapPosition : (Lnet/minecraft/class_243;ZZZZ)Lnet/minecraft/class_243;
/*      */     //   1423: invokevirtual moveToWithoutChangingAxisTarget : (Lnet/minecraft/class_243;)V
/*      */     //   1426: goto -> 3153
/*      */     //   1429: aload_0
/*      */     //   1430: getfield clickedTarget : Lcom/moulberry/axiom/gizmo/GizmoTarget;
/*      */     //   1433: astore #13
/*      */     //   1435: aload #13
/*      */     //   1437: instanceof com/moulberry/axiom/gizmo/GizmoTarget$Rotate
/*      */     //   1440: ifeq -> 2780
/*      */     //   1443: aload #13
/*      */     //   1445: checkcast com/moulberry/axiom/gizmo/GizmoTarget$Rotate
/*      */     //   1448: astore #11
/*      */     //   1450: aload_0
/*      */     //   1451: getfield enableAxes : Z
/*      */     //   1454: ifeq -> 2780
/*      */     //   1457: aload_0
/*      */     //   1458: getfield enableRotation : Z
/*      */     //   1461: ifeq -> 2780
/*      */     //   1464: aload #7
/*      */     //   1466: invokevirtual method_33571 : ()Lnet/minecraft/class_243;
/*      */     //   1469: aload_0
/*      */     //   1470: getfield offsetFromBlockPos : Lnet/minecraft/class_243;
/*      */     //   1473: invokevirtual method_1020 : (Lnet/minecraft/class_243;)Lnet/minecraft/class_243;
/*      */     //   1476: astore #13
/*      */     //   1478: aload #13
/*      */     //   1480: aload_3
/*      */     //   1481: ldc2_w 2000.0
/*      */     //   1484: invokevirtual method_1021 : (D)Lnet/minecraft/class_243;
/*      */     //   1487: invokevirtual method_1019 : (Lnet/minecraft/class_243;)Lnet/minecraft/class_243;
/*      */     //   1490: astore #14
/*      */     //   1492: aload_0
/*      */     //   1493: getfield targetPositionVec : Lnet/minecraft/class_243;
/*      */     //   1496: aload_0
/*      */     //   1497: getfield offsetFromBlockPos : Lnet/minecraft/class_243;
/*      */     //   1500: invokevirtual method_1019 : (Lnet/minecraft/class_243;)Lnet/minecraft/class_243;
/*      */     //   1503: astore #15
/*      */     //   1505: new org/joml/Vector3d
/*      */     //   1508: dup
/*      */     //   1509: invokespecial <init> : ()V
/*      */     //   1512: astore #16
/*      */     //   1514: ldc_w 6.2831855
/*      */     //   1517: fstore #17
/*      */     //   1519: iload #5
/*      */     //   1521: ifeq -> 1537
/*      */     //   1524: aload_0
/*      */     //   1525: getfield rotationSnapRadians : F
/*      */     //   1528: ldc_w 0.2617994
/*      */     //   1531: invokestatic max : (FF)F
/*      */     //   1534: goto -> 1541
/*      */     //   1537: aload_0
/*      */     //   1538: getfield rotationSnapRadians : F
/*      */     //   1541: fstore #18
/*      */     //   1543: getstatic com/moulberry/axiom/gizmo/Gizmo$1.$SwitchMap$net$minecraft$core$Direction$Axis : [I
/*      */     //   1546: aload #11
/*      */     //   1548: getfield axis : Lnet/minecraft/class_2350$class_2351;
/*      */     //   1551: invokevirtual ordinal : ()I
/*      */     //   1554: iaload
/*      */     //   1555: tableswitch default -> 2777, 1 -> 1580, 2 -> 1980, 3 -> 2380
/*      */     //   1580: new org/joml/Vector3d
/*      */     //   1583: dup
/*      */     //   1584: dconst_1
/*      */     //   1585: dconst_0
/*      */     //   1586: dconst_0
/*      */     //   1587: invokespecial <init> : (DDD)V
/*      */     //   1590: astore #19
/*      */     //   1592: aload_0
/*      */     //   1593: getfield localRotation : Lorg/joml/Quaternionf;
/*      */     //   1596: ifnull -> 1609
/*      */     //   1599: aload_0
/*      */     //   1600: getfield localRotation : Lorg/joml/Quaternionf;
/*      */     //   1603: aload #19
/*      */     //   1605: invokevirtual transform : (Lorg/joml/Vector3d;)Lorg/joml/Vector3d;
/*      */     //   1608: pop
/*      */     //   1609: aload #19
/*      */     //   1611: getfield x : D
/*      */     //   1614: aload #15
/*      */     //   1616: getfield field_1352 : D
/*      */     //   1619: dmul
/*      */     //   1620: aload #19
/*      */     //   1622: getfield y : D
/*      */     //   1625: aload #15
/*      */     //   1627: getfield field_1351 : D
/*      */     //   1630: dmul
/*      */     //   1631: dadd
/*      */     //   1632: aload #19
/*      */     //   1634: getfield z : D
/*      */     //   1637: aload #15
/*      */     //   1639: getfield field_1350 : D
/*      */     //   1642: dmul
/*      */     //   1643: dadd
/*      */     //   1644: dstore #20
/*      */     //   1646: aload #13
/*      */     //   1648: getfield field_1352 : D
/*      */     //   1651: aload #13
/*      */     //   1653: getfield field_1351 : D
/*      */     //   1656: aload #13
/*      */     //   1658: getfield field_1350 : D
/*      */     //   1661: aload #14
/*      */     //   1663: getfield field_1352 : D
/*      */     //   1666: aload #14
/*      */     //   1668: getfield field_1351 : D
/*      */     //   1671: aload #14
/*      */     //   1673: getfield field_1350 : D
/*      */     //   1676: aload #19
/*      */     //   1678: getfield x : D
/*      */     //   1681: aload #19
/*      */     //   1683: getfield y : D
/*      */     //   1686: aload #19
/*      */     //   1688: getfield z : D
/*      */     //   1691: dload #20
/*      */     //   1693: dneg
/*      */     //   1694: aload #16
/*      */     //   1696: invokestatic intersectLineSegmentPlane : (DDDDDDDDDDLorg/joml/Vector3d;)Z
/*      */     //   1699: ifeq -> 1977
/*      */     //   1702: new org/joml/Vector3d
/*      */     //   1705: dup
/*      */     //   1706: aload #16
/*      */     //   1708: getfield x : D
/*      */     //   1711: aload #15
/*      */     //   1713: getfield field_1352 : D
/*      */     //   1716: dsub
/*      */     //   1717: aload #16
/*      */     //   1719: getfield y : D
/*      */     //   1722: aload #15
/*      */     //   1724: getfield field_1351 : D
/*      */     //   1727: dsub
/*      */     //   1728: aload #16
/*      */     //   1730: getfield z : D
/*      */     //   1733: aload #15
/*      */     //   1735: getfield field_1350 : D
/*      */     //   1738: dsub
/*      */     //   1739: invokespecial <init> : (DDD)V
/*      */     //   1742: astore #22
/*      */     //   1744: aload_0
/*      */     //   1745: getfield localRotation : Lorg/joml/Quaternionf;
/*      */     //   1748: ifnull -> 1761
/*      */     //   1751: aload_0
/*      */     //   1752: getfield localRotation : Lorg/joml/Quaternionf;
/*      */     //   1755: aload #22
/*      */     //   1757: invokevirtual transformInverse : (Lorg/joml/Vector3d;)Lorg/joml/Vector3d;
/*      */     //   1760: pop
/*      */     //   1761: aload #22
/*      */     //   1763: getfield z : D
/*      */     //   1766: aload #22
/*      */     //   1768: getfield y : D
/*      */     //   1771: invokestatic atan2 : (DD)D
/*      */     //   1774: d2f
/*      */     //   1775: fstore #23
/*      */     //   1777: aload #11
/*      */     //   1779: getfield firstTime : Z
/*      */     //   1782: ifeq -> 1801
/*      */     //   1785: aload #11
/*      */     //   1787: fload #23
/*      */     //   1789: putfield startAngle : F
/*      */     //   1792: aload #11
/*      */     //   1794: iconst_0
/*      */     //   1795: putfield firstTime : Z
/*      */     //   1798: goto -> 2777
/*      */     //   1801: fload #23
/*      */     //   1803: aload #11
/*      */     //   1805: getfield startAngle : F
/*      */     //   1808: fsub
/*      */     //   1809: fstore #24
/*      */     //   1811: invokestatic isShiftDown : ()Z
/*      */     //   1814: ifne -> 1831
/*      */     //   1817: fload #24
/*      */     //   1819: fload #18
/*      */     //   1821: fdiv
/*      */     //   1822: invokestatic round : (F)I
/*      */     //   1825: i2f
/*      */     //   1826: fload #18
/*      */     //   1828: fmul
/*      */     //   1829: fstore #24
/*      */     //   1831: fload #24
/*      */     //   1833: fload #17
/*      */     //   1835: frem
/*      */     //   1836: fstore #24
/*      */     //   1838: aload_0
/*      */     //   1839: getfield rotation : Lcom/moulberry/axiom/gizmo/Gizmo$GizmoRotation;
/*      */     //   1842: ifnull -> 1961
/*      */     //   1845: aload_0
/*      */     //   1846: getfield rotation : Lcom/moulberry/axiom/gizmo/Gizmo$GizmoRotation;
/*      */     //   1849: getfield axis : Lnet/minecraft/class_2350$class_2351;
/*      */     //   1852: getstatic net/minecraft/class_2350$class_2351.field_11048 : Lnet/minecraft/class_2350$class_2351;
/*      */     //   1855: if_acmpne -> 1961
/*      */     //   1858: aload_0
/*      */     //   1859: getfield rotation : Lcom/moulberry/axiom/gizmo/Gizmo$GizmoRotation;
/*      */     //   1862: getfield radians : F
/*      */     //   1865: fload #17
/*      */     //   1867: fneg
/*      */     //   1868: ldc_w 4.0
/*      */     //   1871: fdiv
/*      */     //   1872: fcmpg
/*      */     //   1873: ifgt -> 1893
/*      */     //   1876: fload #24
/*      */     //   1878: fconst_0
/*      */     //   1879: fcmpl
/*      */     //   1880: ifle -> 1961
/*      */     //   1883: fload #24
/*      */     //   1885: fload #17
/*      */     //   1887: fsub
/*      */     //   1888: fstore #24
/*      */     //   1890: goto -> 1961
/*      */     //   1893: aload_0
/*      */     //   1894: getfield rotation : Lcom/moulberry/axiom/gizmo/Gizmo$GizmoRotation;
/*      */     //   1897: getfield radians : F
/*      */     //   1900: fload #17
/*      */     //   1902: ldc_w 4.0
/*      */     //   1905: fdiv
/*      */     //   1906: fcmpl
/*      */     //   1907: iflt -> 1927
/*      */     //   1910: fload #24
/*      */     //   1912: fconst_0
/*      */     //   1913: fcmpg
/*      */     //   1914: ifge -> 1961
/*      */     //   1917: fload #24
/*      */     //   1919: fload #17
/*      */     //   1921: fadd
/*      */     //   1922: fstore #24
/*      */     //   1924: goto -> 1961
/*      */     //   1927: fload #24
/*      */     //   1929: f2d
/*      */     //   1930: ldc2_w -3.141592653589793
/*      */     //   1933: dcmpg
/*      */     //   1934: ifge -> 1944
/*      */     //   1937: fload #24
/*      */     //   1939: fload #17
/*      */     //   1941: fadd
/*      */     //   1942: fstore #24
/*      */     //   1944: fload #24
/*      */     //   1946: f2d
/*      */     //   1947: ldc2_w 3.141592653589793
/*      */     //   1950: dcmpl
/*      */     //   1951: ifle -> 1961
/*      */     //   1954: fload #24
/*      */     //   1956: fload #17
/*      */     //   1958: fsub
/*      */     //   1959: fstore #24
/*      */     //   1961: aload_0
/*      */     //   1962: new com/moulberry/axiom/gizmo/Gizmo$GizmoRotation
/*      */     //   1965: dup
/*      */     //   1966: getstatic net/minecraft/class_2350$class_2351.field_11048 : Lnet/minecraft/class_2350$class_2351;
/*      */     //   1969: fload #24
/*      */     //   1971: invokespecial <init> : (Lnet/minecraft/class_2350$class_2351;F)V
/*      */     //   1974: putfield rotation : Lcom/moulberry/axiom/gizmo/Gizmo$GizmoRotation;
/*      */     //   1977: goto -> 2777
/*      */     //   1980: new org/joml/Vector3d
/*      */     //   1983: dup
/*      */     //   1984: dconst_0
/*      */     //   1985: dconst_1
/*      */     //   1986: dconst_0
/*      */     //   1987: invokespecial <init> : (DDD)V
/*      */     //   1990: astore #19
/*      */     //   1992: aload_0
/*      */     //   1993: getfield localRotation : Lorg/joml/Quaternionf;
/*      */     //   1996: ifnull -> 2009
/*      */     //   1999: aload_0
/*      */     //   2000: getfield localRotation : Lorg/joml/Quaternionf;
/*      */     //   2003: aload #19
/*      */     //   2005: invokevirtual transform : (Lorg/joml/Vector3d;)Lorg/joml/Vector3d;
/*      */     //   2008: pop
/*      */     //   2009: aload #19
/*      */     //   2011: getfield x : D
/*      */     //   2014: aload #15
/*      */     //   2016: getfield field_1352 : D
/*      */     //   2019: dmul
/*      */     //   2020: aload #19
/*      */     //   2022: getfield y : D
/*      */     //   2025: aload #15
/*      */     //   2027: getfield field_1351 : D
/*      */     //   2030: dmul
/*      */     //   2031: dadd
/*      */     //   2032: aload #19
/*      */     //   2034: getfield z : D
/*      */     //   2037: aload #15
/*      */     //   2039: getfield field_1350 : D
/*      */     //   2042: dmul
/*      */     //   2043: dadd
/*      */     //   2044: dstore #20
/*      */     //   2046: aload #13
/*      */     //   2048: getfield field_1352 : D
/*      */     //   2051: aload #13
/*      */     //   2053: getfield field_1351 : D
/*      */     //   2056: aload #13
/*      */     //   2058: getfield field_1350 : D
/*      */     //   2061: aload #14
/*      */     //   2063: getfield field_1352 : D
/*      */     //   2066: aload #14
/*      */     //   2068: getfield field_1351 : D
/*      */     //   2071: aload #14
/*      */     //   2073: getfield field_1350 : D
/*      */     //   2076: aload #19
/*      */     //   2078: getfield x : D
/*      */     //   2081: aload #19
/*      */     //   2083: getfield y : D
/*      */     //   2086: aload #19
/*      */     //   2088: getfield z : D
/*      */     //   2091: dload #20
/*      */     //   2093: dneg
/*      */     //   2094: aload #16
/*      */     //   2096: invokestatic intersectLineSegmentPlane : (DDDDDDDDDDLorg/joml/Vector3d;)Z
/*      */     //   2099: ifeq -> 2377
/*      */     //   2102: new org/joml/Vector3d
/*      */     //   2105: dup
/*      */     //   2106: aload #16
/*      */     //   2108: getfield x : D
/*      */     //   2111: aload #15
/*      */     //   2113: getfield field_1352 : D
/*      */     //   2116: dsub
/*      */     //   2117: aload #16
/*      */     //   2119: getfield y : D
/*      */     //   2122: aload #15
/*      */     //   2124: getfield field_1351 : D
/*      */     //   2127: dsub
/*      */     //   2128: aload #16
/*      */     //   2130: getfield z : D
/*      */     //   2133: aload #15
/*      */     //   2135: getfield field_1350 : D
/*      */     //   2138: dsub
/*      */     //   2139: invokespecial <init> : (DDD)V
/*      */     //   2142: astore #22
/*      */     //   2144: aload_0
/*      */     //   2145: getfield localRotation : Lorg/joml/Quaternionf;
/*      */     //   2148: ifnull -> 2161
/*      */     //   2151: aload_0
/*      */     //   2152: getfield localRotation : Lorg/joml/Quaternionf;
/*      */     //   2155: aload #22
/*      */     //   2157: invokevirtual transformInverse : (Lorg/joml/Vector3d;)Lorg/joml/Vector3d;
/*      */     //   2160: pop
/*      */     //   2161: aload #22
/*      */     //   2163: getfield x : D
/*      */     //   2166: aload #22
/*      */     //   2168: getfield z : D
/*      */     //   2171: invokestatic atan2 : (DD)D
/*      */     //   2174: d2f
/*      */     //   2175: fstore #23
/*      */     //   2177: aload #11
/*      */     //   2179: getfield firstTime : Z
/*      */     //   2182: ifeq -> 2201
/*      */     //   2185: aload #11
/*      */     //   2187: fload #23
/*      */     //   2189: putfield startAngle : F
/*      */     //   2192: aload #11
/*      */     //   2194: iconst_0
/*      */     //   2195: putfield firstTime : Z
/*      */     //   2198: goto -> 2777
/*      */     //   2201: fload #23
/*      */     //   2203: aload #11
/*      */     //   2205: getfield startAngle : F
/*      */     //   2208: fsub
/*      */     //   2209: fstore #24
/*      */     //   2211: invokestatic isShiftDown : ()Z
/*      */     //   2214: ifne -> 2231
/*      */     //   2217: fload #24
/*      */     //   2219: fload #18
/*      */     //   2221: fdiv
/*      */     //   2222: invokestatic round : (F)I
/*      */     //   2225: i2f
/*      */     //   2226: fload #18
/*      */     //   2228: fmul
/*      */     //   2229: fstore #24
/*      */     //   2231: fload #24
/*      */     //   2233: fload #17
/*      */     //   2235: frem
/*      */     //   2236: fstore #24
/*      */     //   2238: aload_0
/*      */     //   2239: getfield rotation : Lcom/moulberry/axiom/gizmo/Gizmo$GizmoRotation;
/*      */     //   2242: ifnull -> 2361
/*      */     //   2245: aload_0
/*      */     //   2246: getfield rotation : Lcom/moulberry/axiom/gizmo/Gizmo$GizmoRotation;
/*      */     //   2249: getfield axis : Lnet/minecraft/class_2350$class_2351;
/*      */     //   2252: getstatic net/minecraft/class_2350$class_2351.field_11052 : Lnet/minecraft/class_2350$class_2351;
/*      */     //   2255: if_acmpne -> 2361
/*      */     //   2258: aload_0
/*      */     //   2259: getfield rotation : Lcom/moulberry/axiom/gizmo/Gizmo$GizmoRotation;
/*      */     //   2262: getfield radians : F
/*      */     //   2265: fload #17
/*      */     //   2267: fneg
/*      */     //   2268: ldc_w 4.0
/*      */     //   2271: fdiv
/*      */     //   2272: fcmpg
/*      */     //   2273: ifgt -> 2293
/*      */     //   2276: fload #24
/*      */     //   2278: fconst_0
/*      */     //   2279: fcmpl
/*      */     //   2280: ifle -> 2361
/*      */     //   2283: fload #24
/*      */     //   2285: fload #17
/*      */     //   2287: fsub
/*      */     //   2288: fstore #24
/*      */     //   2290: goto -> 2361
/*      */     //   2293: aload_0
/*      */     //   2294: getfield rotation : Lcom/moulberry/axiom/gizmo/Gizmo$GizmoRotation;
/*      */     //   2297: getfield radians : F
/*      */     //   2300: fload #17
/*      */     //   2302: ldc_w 4.0
/*      */     //   2305: fdiv
/*      */     //   2306: fcmpl
/*      */     //   2307: iflt -> 2327
/*      */     //   2310: fload #24
/*      */     //   2312: fconst_0
/*      */     //   2313: fcmpg
/*      */     //   2314: ifge -> 2361
/*      */     //   2317: fload #24
/*      */     //   2319: fload #17
/*      */     //   2321: fadd
/*      */     //   2322: fstore #24
/*      */     //   2324: goto -> 2361
/*      */     //   2327: fload #24
/*      */     //   2329: f2d
/*      */     //   2330: ldc2_w -3.141592653589793
/*      */     //   2333: dcmpg
/*      */     //   2334: ifge -> 2344
/*      */     //   2337: fload #24
/*      */     //   2339: fload #17
/*      */     //   2341: fadd
/*      */     //   2342: fstore #24
/*      */     //   2344: fload #24
/*      */     //   2346: f2d
/*      */     //   2347: ldc2_w 3.141592653589793
/*      */     //   2350: dcmpl
/*      */     //   2351: ifle -> 2361
/*      */     //   2354: fload #24
/*      */     //   2356: fload #17
/*      */     //   2358: fsub
/*      */     //   2359: fstore #24
/*      */     //   2361: aload_0
/*      */     //   2362: new com/moulberry/axiom/gizmo/Gizmo$GizmoRotation
/*      */     //   2365: dup
/*      */     //   2366: getstatic net/minecraft/class_2350$class_2351.field_11052 : Lnet/minecraft/class_2350$class_2351;
/*      */     //   2369: fload #24
/*      */     //   2371: invokespecial <init> : (Lnet/minecraft/class_2350$class_2351;F)V
/*      */     //   2374: putfield rotation : Lcom/moulberry/axiom/gizmo/Gizmo$GizmoRotation;
/*      */     //   2377: goto -> 2777
/*      */     //   2380: new org/joml/Vector3d
/*      */     //   2383: dup
/*      */     //   2384: dconst_0
/*      */     //   2385: dconst_0
/*      */     //   2386: dconst_1
/*      */     //   2387: invokespecial <init> : (DDD)V
/*      */     //   2390: astore #19
/*      */     //   2392: aload_0
/*      */     //   2393: getfield localRotation : Lorg/joml/Quaternionf;
/*      */     //   2396: ifnull -> 2409
/*      */     //   2399: aload_0
/*      */     //   2400: getfield localRotation : Lorg/joml/Quaternionf;
/*      */     //   2403: aload #19
/*      */     //   2405: invokevirtual transform : (Lorg/joml/Vector3d;)Lorg/joml/Vector3d;
/*      */     //   2408: pop
/*      */     //   2409: aload #19
/*      */     //   2411: getfield x : D
/*      */     //   2414: aload #15
/*      */     //   2416: getfield field_1352 : D
/*      */     //   2419: dmul
/*      */     //   2420: aload #19
/*      */     //   2422: getfield y : D
/*      */     //   2425: aload #15
/*      */     //   2427: getfield field_1351 : D
/*      */     //   2430: dmul
/*      */     //   2431: dadd
/*      */     //   2432: aload #19
/*      */     //   2434: getfield z : D
/*      */     //   2437: aload #15
/*      */     //   2439: getfield field_1350 : D
/*      */     //   2442: dmul
/*      */     //   2443: dadd
/*      */     //   2444: dstore #20
/*      */     //   2446: aload #13
/*      */     //   2448: getfield field_1352 : D
/*      */     //   2451: aload #13
/*      */     //   2453: getfield field_1351 : D
/*      */     //   2456: aload #13
/*      */     //   2458: getfield field_1350 : D
/*      */     //   2461: aload #14
/*      */     //   2463: getfield field_1352 : D
/*      */     //   2466: aload #14
/*      */     //   2468: getfield field_1351 : D
/*      */     //   2471: aload #14
/*      */     //   2473: getfield field_1350 : D
/*      */     //   2476: aload #19
/*      */     //   2478: getfield x : D
/*      */     //   2481: aload #19
/*      */     //   2483: getfield y : D
/*      */     //   2486: aload #19
/*      */     //   2488: getfield z : D
/*      */     //   2491: dload #20
/*      */     //   2493: dneg
/*      */     //   2494: aload #16
/*      */     //   2496: invokestatic intersectLineSegmentPlane : (DDDDDDDDDDLorg/joml/Vector3d;)Z
/*      */     //   2499: ifeq -> 2777
/*      */     //   2502: new org/joml/Vector3d
/*      */     //   2505: dup
/*      */     //   2506: aload #16
/*      */     //   2508: getfield x : D
/*      */     //   2511: aload #15
/*      */     //   2513: getfield field_1352 : D
/*      */     //   2516: dsub
/*      */     //   2517: aload #16
/*      */     //   2519: getfield y : D
/*      */     //   2522: aload #15
/*      */     //   2524: getfield field_1351 : D
/*      */     //   2527: dsub
/*      */     //   2528: aload #16
/*      */     //   2530: getfield z : D
/*      */     //   2533: aload #15
/*      */     //   2535: getfield field_1350 : D
/*      */     //   2538: dsub
/*      */     //   2539: invokespecial <init> : (DDD)V
/*      */     //   2542: astore #22
/*      */     //   2544: aload_0
/*      */     //   2545: getfield localRotation : Lorg/joml/Quaternionf;
/*      */     //   2548: ifnull -> 2561
/*      */     //   2551: aload_0
/*      */     //   2552: getfield localRotation : Lorg/joml/Quaternionf;
/*      */     //   2555: aload #22
/*      */     //   2557: invokevirtual transformInverse : (Lorg/joml/Vector3d;)Lorg/joml/Vector3d;
/*      */     //   2560: pop
/*      */     //   2561: aload #22
/*      */     //   2563: getfield y : D
/*      */     //   2566: aload #22
/*      */     //   2568: getfield x : D
/*      */     //   2571: invokestatic atan2 : (DD)D
/*      */     //   2574: d2f
/*      */     //   2575: fstore #23
/*      */     //   2577: aload #11
/*      */     //   2579: getfield firstTime : Z
/*      */     //   2582: ifeq -> 2601
/*      */     //   2585: aload #11
/*      */     //   2587: fload #23
/*      */     //   2589: putfield startAngle : F
/*      */     //   2592: aload #11
/*      */     //   2594: iconst_0
/*      */     //   2595: putfield firstTime : Z
/*      */     //   2598: goto -> 2777
/*      */     //   2601: fload #23
/*      */     //   2603: aload #11
/*      */     //   2605: getfield startAngle : F
/*      */     //   2608: fsub
/*      */     //   2609: fstore #24
/*      */     //   2611: invokestatic isShiftDown : ()Z
/*      */     //   2614: ifne -> 2631
/*      */     //   2617: fload #24
/*      */     //   2619: fload #18
/*      */     //   2621: fdiv
/*      */     //   2622: invokestatic round : (F)I
/*      */     //   2625: i2f
/*      */     //   2626: fload #18
/*      */     //   2628: fmul
/*      */     //   2629: fstore #24
/*      */     //   2631: fload #24
/*      */     //   2633: fload #17
/*      */     //   2635: frem
/*      */     //   2636: fstore #24
/*      */     //   2638: aload_0
/*      */     //   2639: getfield rotation : Lcom/moulberry/axiom/gizmo/Gizmo$GizmoRotation;
/*      */     //   2642: ifnull -> 2761
/*      */     //   2645: aload_0
/*      */     //   2646: getfield rotation : Lcom/moulberry/axiom/gizmo/Gizmo$GizmoRotation;
/*      */     //   2649: getfield axis : Lnet/minecraft/class_2350$class_2351;
/*      */     //   2652: getstatic net/minecraft/class_2350$class_2351.field_11051 : Lnet/minecraft/class_2350$class_2351;
/*      */     //   2655: if_acmpne -> 2761
/*      */     //   2658: aload_0
/*      */     //   2659: getfield rotation : Lcom/moulberry/axiom/gizmo/Gizmo$GizmoRotation;
/*      */     //   2662: getfield radians : F
/*      */     //   2665: fload #17
/*      */     //   2667: fneg
/*      */     //   2668: ldc_w 4.0
/*      */     //   2671: fdiv
/*      */     //   2672: fcmpg
/*      */     //   2673: ifge -> 2693
/*      */     //   2676: fload #24
/*      */     //   2678: fconst_0
/*      */     //   2679: fcmpl
/*      */     //   2680: ifle -> 2761
/*      */     //   2683: fload #24
/*      */     //   2685: fload #17
/*      */     //   2687: fsub
/*      */     //   2688: fstore #24
/*      */     //   2690: goto -> 2761
/*      */     //   2693: aload_0
/*      */     //   2694: getfield rotation : Lcom/moulberry/axiom/gizmo/Gizmo$GizmoRotation;
/*      */     //   2697: getfield radians : F
/*      */     //   2700: fload #17
/*      */     //   2702: ldc_w 4.0
/*      */     //   2705: fdiv
/*      */     //   2706: fcmpl
/*      */     //   2707: ifle -> 2727
/*      */     //   2710: fload #24
/*      */     //   2712: fconst_0
/*      */     //   2713: fcmpg
/*      */     //   2714: ifge -> 2761
/*      */     //   2717: fload #24
/*      */     //   2719: fload #17
/*      */     //   2721: fadd
/*      */     //   2722: fstore #24
/*      */     //   2724: goto -> 2761
/*      */     //   2727: fload #24
/*      */     //   2729: f2d
/*      */     //   2730: ldc2_w -3.141592653589793
/*      */     //   2733: dcmpg
/*      */     //   2734: ifge -> 2744
/*      */     //   2737: fload #24
/*      */     //   2739: fload #17
/*      */     //   2741: fadd
/*      */     //   2742: fstore #24
/*      */     //   2744: fload #24
/*      */     //   2746: f2d
/*      */     //   2747: ldc2_w 3.141592653589793
/*      */     //   2750: dcmpl
/*      */     //   2751: ifle -> 2761
/*      */     //   2754: fload #24
/*      */     //   2756: fload #17
/*      */     //   2758: fsub
/*      */     //   2759: fstore #24
/*      */     //   2761: aload_0
/*      */     //   2762: new com/moulberry/axiom/gizmo/Gizmo$GizmoRotation
/*      */     //   2765: dup
/*      */     //   2766: getstatic net/minecraft/class_2350$class_2351.field_11051 : Lnet/minecraft/class_2350$class_2351;
/*      */     //   2769: fload #24
/*      */     //   2771: invokespecial <init> : (Lnet/minecraft/class_2350$class_2351;F)V
/*      */     //   2774: putfield rotation : Lcom/moulberry/axiom/gizmo/Gizmo$GizmoRotation;
/*      */     //   2777: goto -> 3153
/*      */     //   2780: aload_0
/*      */     //   2781: getfield clickedTarget : Lcom/moulberry/axiom/gizmo/GizmoTarget;
/*      */     //   2784: astore #13
/*      */     //   2786: aload #13
/*      */     //   2788: instanceof com/moulberry/axiom/gizmo/GizmoTarget$Scale1D
/*      */     //   2791: ifeq -> 3062
/*      */     //   2794: aload #13
/*      */     //   2796: checkcast com/moulberry/axiom/gizmo/GizmoTarget$Scale1D
/*      */     //   2799: astore #12
/*      */     //   2801: aload_0
/*      */     //   2802: getfield enableAxes : Z
/*      */     //   2805: ifeq -> 3062
/*      */     //   2808: aload_0
/*      */     //   2809: getfield enableScale : Z
/*      */     //   2812: ifeq -> 3062
/*      */     //   2815: aload_0
/*      */     //   2816: getfield targetPositionVec : Lnet/minecraft/class_243;
/*      */     //   2819: astore #13
/*      */     //   2821: aload #7
/*      */     //   2823: invokevirtual method_33571 : ()Lnet/minecraft/class_243;
/*      */     //   2826: aload_0
/*      */     //   2827: getfield offsetFromBlockPos : Lnet/minecraft/class_243;
/*      */     //   2830: invokevirtual method_1020 : (Lnet/minecraft/class_243;)Lnet/minecraft/class_243;
/*      */     //   2833: astore #14
/*      */     //   2835: aload #14
/*      */     //   2837: aload_3
/*      */     //   2838: ldc2_w 2000.0
/*      */     //   2841: invokevirtual method_1021 : (D)Lnet/minecraft/class_243;
/*      */     //   2844: invokevirtual method_1019 : (Lnet/minecraft/class_243;)Lnet/minecraft/class_243;
/*      */     //   2847: astore #15
/*      */     //   2849: new org/joml/Vector3d
/*      */     //   2852: dup
/*      */     //   2853: invokespecial <init> : ()V
/*      */     //   2856: astore #16
/*      */     //   2858: aload #13
/*      */     //   2860: getfield field_1352 : D
/*      */     //   2863: aload #12
/*      */     //   2865: getfield vector : Lnet/minecraft/class_243;
/*      */     //   2868: getfield field_1352 : D
/*      */     //   2871: ldc2_w 500.0
/*      */     //   2874: dmul
/*      */     //   2875: dsub
/*      */     //   2876: aload #13
/*      */     //   2878: getfield field_1351 : D
/*      */     //   2881: aload #12
/*      */     //   2883: getfield vector : Lnet/minecraft/class_243;
/*      */     //   2886: getfield field_1351 : D
/*      */     //   2889: ldc2_w 500.0
/*      */     //   2892: dmul
/*      */     //   2893: dsub
/*      */     //   2894: aload #13
/*      */     //   2896: getfield field_1350 : D
/*      */     //   2899: aload #12
/*      */     //   2901: getfield vector : Lnet/minecraft/class_243;
/*      */     //   2904: getfield field_1350 : D
/*      */     //   2907: ldc2_w 500.0
/*      */     //   2910: dmul
/*      */     //   2911: dsub
/*      */     //   2912: aload #13
/*      */     //   2914: getfield field_1352 : D
/*      */     //   2917: aload #12
/*      */     //   2919: getfield vector : Lnet/minecraft/class_243;
/*      */     //   2922: getfield field_1352 : D
/*      */     //   2925: ldc2_w 500.0
/*      */     //   2928: dmul
/*      */     //   2929: dadd
/*      */     //   2930: aload #13
/*      */     //   2932: getfield field_1351 : D
/*      */     //   2935: aload #12
/*      */     //   2937: getfield vector : Lnet/minecraft/class_243;
/*      */     //   2940: getfield field_1351 : D
/*      */     //   2943: ldc2_w 500.0
/*      */     //   2946: dmul
/*      */     //   2947: dadd
/*      */     //   2948: aload #13
/*      */     //   2950: getfield field_1350 : D
/*      */     //   2953: aload #12
/*      */     //   2955: getfield vector : Lnet/minecraft/class_243;
/*      */     //   2958: getfield field_1350 : D
/*      */     //   2961: ldc2_w 500.0
/*      */     //   2964: dmul
/*      */     //   2965: dadd
/*      */     //   2966: aload #14
/*      */     //   2968: getfield field_1352 : D
/*      */     //   2971: aload #14
/*      */     //   2973: getfield field_1351 : D
/*      */     //   2976: aload #14
/*      */     //   2978: getfield field_1350 : D
/*      */     //   2981: aload #15
/*      */     //   2983: getfield field_1352 : D
/*      */     //   2986: aload #15
/*      */     //   2988: getfield field_1351 : D
/*      */     //   2991: aload #15
/*      */     //   2993: getfield field_1350 : D
/*      */     //   2996: aload #16
/*      */     //   2998: new org/joml/Vector3d
/*      */     //   3001: dup
/*      */     //   3002: invokespecial <init> : ()V
/*      */     //   3005: invokestatic findClosestPointsLineSegments : (DDDDDDDDDDDDLorg/joml/Vector3d;Lorg/joml/Vector3d;)D
/*      */     //   3008: pop2
/*      */     //   3009: aload #16
/*      */     //   3011: aload #13
/*      */     //   3013: getfield field_1352 : D
/*      */     //   3016: aload #13
/*      */     //   3018: getfield field_1351 : D
/*      */     //   3021: aload #13
/*      */     //   3023: getfield field_1350 : D
/*      */     //   3026: invokevirtual distance : (DDD)D
/*      */     //   3029: dstore #17
/*      */     //   3031: aload_0
/*      */     //   3032: new com/moulberry/axiom/gizmo/Gizmo$GizmoScale
/*      */     //   3035: dup
/*      */     //   3036: aload #12
/*      */     //   3038: getfield clickedAxis : Lnet/minecraft/class_2350$class_2351;
/*      */     //   3041: iload #5
/*      */     //   3043: dload #17
/*      */     //   3045: aload #12
/*      */     //   3047: getfield clickedLength : F
/*      */     //   3050: f2d
/*      */     //   3051: ddiv
/*      */     //   3052: d2f
/*      */     //   3053: invokespecial <init> : (Lnet/minecraft/class_2350$class_2351;ZF)V
/*      */     //   3056: putfield scale : Lcom/moulberry/axiom/gizmo/Gizmo$GizmoScale;
/*      */     //   3059: goto -> 3153
/*      */     //   3062: aload_0
/*      */     //   3063: aload_0
/*      */     //   3064: aconst_null
/*      */     //   3065: dup_x1
/*      */     //   3066: putfield clickedTarget : Lcom/moulberry/axiom/gizmo/GizmoTarget;
/*      */     //   3069: putfield hoveredTarget : Lcom/moulberry/axiom/gizmo/GizmoTarget;
/*      */     //   3072: goto -> 3153
/*      */     //   3075: iload #6
/*      */     //   3077: ifeq -> 3120
/*      */     //   3080: aload_3
/*      */     //   3081: ifnull -> 3120
/*      */     //   3084: aload_0
/*      */     //   3085: aload_0
/*      */     //   3086: aload_3
/*      */     //   3087: invokevirtual calculateAxisTarget : (Lnet/minecraft/class_243;)Lcom/moulberry/axiom/gizmo/GizmoTarget;
/*      */     //   3090: putfield hoveredTarget : Lcom/moulberry/axiom/gizmo/GizmoTarget;
/*      */     //   3093: aload_0
/*      */     //   3094: aload_0
/*      */     //   3095: getfield targetPlusX : Z
/*      */     //   3098: putfield plusX : Z
/*      */     //   3101: aload_0
/*      */     //   3102: aload_0
/*      */     //   3103: getfield targetPlusY : Z
/*      */     //   3106: putfield plusY : Z
/*      */     //   3109: aload_0
/*      */     //   3110: aload_0
/*      */     //   3111: getfield targetPlusZ : Z
/*      */     //   3114: putfield plusZ : Z
/*      */     //   3117: goto -> 3153
/*      */     //   3120: aload_3
/*      */     //   3121: ifnull -> 3153
/*      */     //   3124: aload_0
/*      */     //   3125: aconst_null
/*      */     //   3126: putfield hoveredTarget : Lcom/moulberry/axiom/gizmo/GizmoTarget;
/*      */     //   3129: aload_0
/*      */     //   3130: aload_0
/*      */     //   3131: getfield targetPlusX : Z
/*      */     //   3134: putfield plusX : Z
/*      */     //   3137: aload_0
/*      */     //   3138: aload_0
/*      */     //   3139: getfield targetPlusY : Z
/*      */     //   3142: putfield plusY : Z
/*      */     //   3145: aload_0
/*      */     //   3146: aload_0
/*      */     //   3147: getfield targetPlusZ : Z
/*      */     //   3150: putfield plusZ : Z
/*      */     //   3153: aload_0
/*      */     //   3154: getfield lastTime : J
/*      */     //   3157: lload_1
/*      */     //   3158: lcmp
/*      */     //   3159: ifge -> 3229
/*      */     //   3162: lload_1
/*      */     //   3163: aload_0
/*      */     //   3164: getfield lastTime : J
/*      */     //   3167: lsub
/*      */     //   3168: l2f
/*      */     //   3169: ldc_w 1000000.0
/*      */     //   3172: fdiv
/*      */     //   3173: ldc_w 50.0
/*      */     //   3176: fdiv
/*      */     //   3177: fstore #8
/*      */     //   3179: aload_0
/*      */     //   3180: dup
/*      */     //   3181: getfield axisMarkerTime : F
/*      */     //   3184: fload #8
/*      */     //   3186: fsub
/*      */     //   3187: putfield axisMarkerTime : F
/*      */     //   3190: aload_0
/*      */     //   3191: getfield axisMarkerTime : F
/*      */     //   3194: fconst_0
/*      */     //   3195: fcmpg
/*      */     //   3196: ifge -> 3204
/*      */     //   3199: aload_0
/*      */     //   3200: fconst_0
/*      */     //   3201: putfield axisMarkerTime : F
/*      */     //   3204: aload_0
/*      */     //   3205: dup
/*      */     //   3206: getfield interpAmount : F
/*      */     //   3209: fload #8
/*      */     //   3211: fadd
/*      */     //   3212: putfield interpAmount : F
/*      */     //   3215: aload_0
/*      */     //   3216: getfield interpAmount : F
/*      */     //   3219: fconst_1
/*      */     //   3220: fcmpl
/*      */     //   3221: ifle -> 3229
/*      */     //   3224: aload_0
/*      */     //   3225: fconst_1
/*      */     //   3226: putfield interpAmount : F
/*      */     //   3229: aload_0
/*      */     //   3230: lload_1
/*      */     //   3231: putfield lastTime : J
/*      */     //   3234: return
/*      */     // Line number table:
/*      */     //   Java source line number -> byte code offset
/*      */     //   #333	-> 0
/*      */     //   #335	-> 14
/*      */     //   #336	-> 33
/*      */     //   #338	-> 40
/*      */     //   #339	-> 43
/*      */     //   #340	-> 69
/*      */     //   #341	-> 80
/*      */     //   #342	-> 84
/*      */     //   #339	-> 87
/*      */     //   #346	-> 93
/*      */     //   #347	-> 98
/*      */     //   #348	-> 108
/*      */     //   #350	-> 122
/*      */     //   #351	-> 132
/*      */     //   #353	-> 149
/*      */     //   #354	-> 159
/*      */     //   #356	-> 176
/*      */     //   #357	-> 186
/*      */     //   #360	-> 203
/*      */     //   #361	-> 213
/*      */     //   #363	-> 228
/*      */     //   #364	-> 238
/*      */     //   #368	-> 253
/*      */     //   #369	-> 258
/*      */     //   #372	-> 263
/*      */     //   #373	-> 270
/*      */     //   #374	-> 279
/*      */     //   #375	-> 288
/*      */     //   #378	-> 301
/*      */     //   #379	-> 312
/*      */     //   #380	-> 333
/*      */     //   #381	-> 344
/*      */     //   #384	-> 351
/*      */     //   #385	-> 363
/*      */     //   #386	-> 382
/*      */     //   #387	-> 397
/*      */     //   #388	-> 428
/*      */     //   #389	-> 439
/*      */     //   #392	-> 446
/*      */     //   #393	-> 460
/*      */     //   #395	-> 474
/*      */     //   #396	-> 483
/*      */     //   #402	-> 652
/*      */     //   #403	-> 670
/*      */     //   #404	-> 688
/*      */     //   #405	-> 706
/*      */     //   #407	-> 771
/*      */     //   #408	-> 802
/*      */     //   #409	-> 813
/*      */     //   #412	-> 820
/*      */     //   #413	-> 827
/*      */     //   #414	-> 841
/*      */     //   #416	-> 854
/*      */     //   #417	-> 863
/*      */     //   #419	-> 908
/*      */     //   #420	-> 920
/*      */     //   #421	-> 937
/*      */     //   #423	-> 974
/*      */     //   #427	-> 1033
/*      */     //   #428	-> 1045
/*      */     //   #429	-> 1062
/*      */     //   #431	-> 1099
/*      */     //   #435	-> 1158
/*      */     //   #436	-> 1170
/*      */     //   #437	-> 1187
/*      */     //   #439	-> 1224
/*      */     //   #443	-> 1283
/*      */     //   #444	-> 1301
/*      */     //   #445	-> 1319
/*      */     //   #446	-> 1337
/*      */     //   #450	-> 1426
/*      */     //   #451	-> 1464
/*      */     //   #452	-> 1478
/*      */     //   #453	-> 1492
/*      */     //   #455	-> 1505
/*      */     //   #456	-> 1514
/*      */     //   #457	-> 1519
/*      */     //   #459	-> 1543
/*      */     //   #461	-> 1580
/*      */     //   #462	-> 1592
/*      */     //   #463	-> 1609
/*      */     //   #465	-> 1646
/*      */     //   #467	-> 1702
/*      */     //   #468	-> 1744
/*      */     //   #469	-> 1761
/*      */     //   #471	-> 1777
/*      */     //   #472	-> 1785
/*      */     //   #473	-> 1792
/*      */     //   #474	-> 1798
/*      */     //   #477	-> 1801
/*      */     //   #478	-> 1811
/*      */     //   #479	-> 1817
/*      */     //   #481	-> 1831
/*      */     //   #482	-> 1838
/*      */     //   #483	-> 1858
/*      */     //   #484	-> 1876
/*      */     //   #485	-> 1893
/*      */     //   #486	-> 1910
/*      */     //   #488	-> 1927
/*      */     //   #489	-> 1944
/*      */     //   #492	-> 1961
/*      */     //   #494	-> 1977
/*      */     //   #496	-> 1980
/*      */     //   #497	-> 1992
/*      */     //   #498	-> 2009
/*      */     //   #500	-> 2046
/*      */     //   #502	-> 2102
/*      */     //   #503	-> 2144
/*      */     //   #504	-> 2161
/*      */     //   #506	-> 2177
/*      */     //   #507	-> 2185
/*      */     //   #508	-> 2192
/*      */     //   #509	-> 2198
/*      */     //   #512	-> 2201
/*      */     //   #514	-> 2211
/*      */     //   #515	-> 2217
/*      */     //   #517	-> 2231
/*      */     //   #518	-> 2238
/*      */     //   #519	-> 2258
/*      */     //   #520	-> 2276
/*      */     //   #521	-> 2293
/*      */     //   #522	-> 2310
/*      */     //   #524	-> 2327
/*      */     //   #525	-> 2344
/*      */     //   #528	-> 2361
/*      */     //   #530	-> 2377
/*      */     //   #532	-> 2380
/*      */     //   #533	-> 2392
/*      */     //   #534	-> 2409
/*      */     //   #536	-> 2446
/*      */     //   #538	-> 2502
/*      */     //   #539	-> 2544
/*      */     //   #540	-> 2561
/*      */     //   #542	-> 2577
/*      */     //   #543	-> 2585
/*      */     //   #544	-> 2592
/*      */     //   #545	-> 2598
/*      */     //   #548	-> 2601
/*      */     //   #549	-> 2611
/*      */     //   #550	-> 2617
/*      */     //   #552	-> 2631
/*      */     //   #553	-> 2638
/*      */     //   #554	-> 2658
/*      */     //   #555	-> 2676
/*      */     //   #556	-> 2693
/*      */     //   #557	-> 2710
/*      */     //   #559	-> 2727
/*      */     //   #560	-> 2744
/*      */     //   #563	-> 2761
/*      */     //   #567	-> 2777
/*      */     //   #568	-> 2815
/*      */     //   #570	-> 2821
/*      */     //   #571	-> 2835
/*      */     //   #573	-> 2849
/*      */     //   #574	-> 2858
/*      */     //   #580	-> 3009
/*      */     //   #582	-> 3031
/*      */     //   #583	-> 3059
/*      */     //   #584	-> 3062
/*      */     //   #586	-> 3075
/*      */     //   #587	-> 3084
/*      */     //   #588	-> 3093
/*      */     //   #589	-> 3101
/*      */     //   #590	-> 3109
/*      */     //   #591	-> 3120
/*      */     //   #592	-> 3124
/*      */     //   #593	-> 3129
/*      */     //   #594	-> 3137
/*      */     //   #595	-> 3145
/*      */     //   #599	-> 3153
/*      */     //   #600	-> 3162
/*      */     //   #601	-> 3179
/*      */     //   #602	-> 3190
/*      */     //   #603	-> 3199
/*      */     //   #606	-> 3204
/*      */     //   #607	-> 3215
/*      */     //   #608	-> 3224
/*      */     //   #611	-> 3229
/*      */     //   #612	-> 3234
/*      */     // Local variable table:
/*      */     //   start	length	slot	name	descriptor
/*      */     //   69	18	13	direction	Lnet/minecraft/class_2350;
/*      */     //   40	213	8	directions	[Lnet/minecraft/class_2350;
/*      */     //   43	210	9	forwards	Lnet/minecraft/class_2350;
/*      */     //   363	34	13	offset	Lnet/minecraft/class_243;
/*      */     //   333	67	8	move3D	Lcom/moulberry/axiom/gizmo/GizmoTarget$Move3D;
/*      */     //   460	311	13	l1	Lnet/minecraft/class_243;
/*      */     //   474	297	14	l2	Lnet/minecraft/class_243;
/*      */     //   483	288	15	intersection	Lorg/joml/Vector3d;
/*      */     //   670	101	16	snapX	Z
/*      */     //   688	83	17	snapY	Z
/*      */     //   706	65	18	snapZ	Z
/*      */     //   421	353	9	move1D	Lcom/moulberry/axiom/gizmo/GizmoTarget$Move1D;
/*      */     //   920	113	17	vector3d	Lorg/joml/Vector3d;
/*      */     //   974	59	18	planeConstant	D
/*      */     //   1045	113	17	vector3d	Lorg/joml/Vector3d;
/*      */     //   1099	59	18	planeConstant	D
/*      */     //   1170	113	17	vector3d	Lorg/joml/Vector3d;
/*      */     //   1224	59	18	planeConstant	D
/*      */     //   1301	125	17	snapX	Z
/*      */     //   1319	107	18	snapY	Z
/*      */     //   1337	89	19	snapZ	Z
/*      */     //   827	599	13	l1	Lnet/minecraft/class_243;
/*      */     //   841	585	14	l2	Lnet/minecraft/class_243;
/*      */     //   854	572	15	targetPositionD	Lnet/minecraft/class_243;
/*      */     //   863	563	16	intersection	Lorg/joml/Vector3d;
/*      */     //   795	634	10	move2D	Lcom/moulberry/axiom/gizmo/GizmoTarget$Move2D;
/*      */     //   1744	233	22	diff	Lorg/joml/Vector3d;
/*      */     //   1777	200	23	angle	F
/*      */     //   1811	166	24	angleFromStart	F
/*      */     //   1592	385	19	vector3d	Lorg/joml/Vector3d;
/*      */     //   1646	331	20	planeConstant	D
/*      */     //   2144	233	22	diff	Lorg/joml/Vector3d;
/*      */     //   2177	200	23	angle	F
/*      */     //   2211	166	24	angleFromStart	F
/*      */     //   1992	385	19	vector3d	Lorg/joml/Vector3d;
/*      */     //   2046	331	20	planeConstant	D
/*      */     //   2544	233	22	diff	Lorg/joml/Vector3d;
/*      */     //   2577	200	23	angle	F
/*      */     //   2611	166	24	angleFromStart	F
/*      */     //   2392	385	19	vector3d	Lorg/joml/Vector3d;
/*      */     //   2446	331	20	planeConstant	D
/*      */     //   1478	1299	13	l1	Lnet/minecraft/class_243;
/*      */     //   1492	1285	14	l2	Lnet/minecraft/class_243;
/*      */     //   1505	1272	15	targetPositionD	Lnet/minecraft/class_243;
/*      */     //   1514	1263	16	intersection	Lorg/joml/Vector3d;
/*      */     //   1519	1258	17	tau	F
/*      */     //   1543	1234	18	snap	F
/*      */     //   1450	1330	11	rotate	Lcom/moulberry/axiom/gizmo/GizmoTarget$Rotate;
/*      */     //   2821	238	13	target	Lnet/minecraft/class_243;
/*      */     //   2835	224	14	l1	Lnet/minecraft/class_243;
/*      */     //   2849	210	15	l2	Lnet/minecraft/class_243;
/*      */     //   2858	201	16	intersection	Lorg/joml/Vector3d;
/*      */     //   3031	28	17	distanceToCenter	D
/*      */     //   2801	261	12	scale1D	Lcom/moulberry/axiom/gizmo/GizmoTarget$Scale1D;
/*      */     //   3179	50	8	delta	F
/*      */     //   0	3235	0	this	Lcom/moulberry/axiom/gizmo/Gizmo;
/*      */     //   0	3235	1	time	J
/*      */     //   0	3235	3	lookDirection	Lnet/minecraft/class_243;
/*      */     //   0	3235	4	holdingLmb	Z
/*      */     //   0	3235	5	pressingCtrl	Z
/*      */     //   0	3235	6	showHover	Z
/*      */     //   14	3221	7	player	Lnet/minecraft/class_746;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void render(class_4587 matrices, class_4184 camera, boolean pressedCtrl) {
/*  616 */     class_243 renderPos = this.interpFromPosition.method_35590(getLowerCornerOfTargetPosition(), this.interpAmount);
/*  617 */     renderPos = renderPos.method_1019(this.offsetFromBlockPos);
/*      */     
/*  619 */     matrices.method_22903();
/*  620 */     matrices.method_22904(renderPos.method_10216() + 0.5D - (camera.method_19326()).field_1352, renderPos
/*  621 */         .method_10214() + 0.5D - (camera.method_19326()).field_1351, renderPos.method_10215() + 0.5D - (camera.method_19326()).field_1350);
/*  622 */     if (this.localRotation != null) matrices.method_22907(this.localRotation);
/*      */     
/*  624 */     if (this.axisMarkerTime > 0.0F) {
/*  625 */       renderAxisMarkers(matrices);
/*      */     }
/*      */     
/*  628 */     renderPlacementHandles(matrices, camera, pressedCtrl);
/*      */     
/*  630 */     matrices.method_22909();
/*      */   }
/*      */   
/*      */   private void renderAxisMarkers(class_4587 matrices) {
/*  634 */     VertexConsumerProvider provider = VertexConsumerProvider.shared();
/*  635 */     class_287 bufferBuilder = provider.begin(class_293.class_5596.field_27377, class_290.field_29337);
/*      */     
/*  637 */     renderAxisMarker(matrices, bufferBuilder, 1, 0, 0);
/*  638 */     renderAxisMarker(matrices, bufferBuilder, 0, 1, 0);
/*  639 */     renderAxisMarker(matrices, bufferBuilder, 0, 0, 1);
/*      */     
/*  641 */     AxiomRenderPipelines.LINES_WITHOUT_WRITE_DEPTH.render(provider.build());
/*      */   }
/*      */   
/*      */   private void renderAxisMarker(class_4587 matrices, class_287 builder, int r, int g, int b) {
/*  645 */     float opacity = 1.0F;
/*  646 */     if (this.axisMarkerTime < 10.0F) {
/*  647 */       opacity = this.axisMarkerTime / 10.0F;
/*      */     }
/*      */     
/*  650 */     class_4587.class_4665 pose = matrices.method_23760();
/*      */     
/*  652 */     for (int i = -5; i <= 4; i++) {
/*  653 */       builder.method_56824(pose, (i * 20 * r), (i * 20 * g), (i * 20 * b)).method_22915(r, g, b, 0.5F * opacity)
/*  654 */         .method_60831(pose, r, g, b);
/*  655 */       builder.method_56824(pose, ((i + 1) * 20 * r), ((i + 1) * 20 * g), ((i + 1) * 20 * b)).method_22915(r, g, b, 0.5F * opacity)
/*  656 */         .method_60831(pose, r, g, b);
/*      */     } 
/*      */   }
/*      */   
/*      */   private float getDistanceMultiplier(class_243 cameraPosition) {
/*  661 */     if (this.lockedDistanceMultiplier > 0.5F) {
/*  662 */       return this.lockedDistanceMultiplier;
/*      */     }
/*      */     
/*  665 */     float distanceMultiplier = (float)cameraPosition.method_1022(this.targetPositionVec);
/*  666 */     if (distanceMultiplier < this.minVisualScale) distanceMultiplier = this.minVisualScale; 
/*  667 */     return distanceMultiplier / 20.0F;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private void renderPlacementHandles(class_4587 matrices, class_4184 camera, boolean pressedCtrl) {
/*      */     // Byte code:
/*      */     //   0: invokestatic shared : ()Lcom/moulberry/axiom/render/VertexConsumerProvider;
/*      */     //   3: astore #4
/*      */     //   5: aload_0
/*      */     //   6: aload_2
/*      */     //   7: invokevirtual method_19326 : ()Lnet/minecraft/class_243;
/*      */     //   10: invokevirtual getDistanceMultiplier : (Lnet/minecraft/class_243;)F
/*      */     //   13: fstore #5
/*      */     //   15: ldc_w 4.0
/*      */     //   18: fload #5
/*      */     //   20: fmul
/*      */     //   21: fstore #6
/*      */     //   23: ldc_w 0.3
/*      */     //   26: fload #5
/*      */     //   28: fmul
/*      */     //   29: fstore #7
/*      */     //   31: aload_0
/*      */     //   32: getfield enableAxes : Z
/*      */     //   35: ifeq -> 5996
/*      */     //   38: aload_0
/*      */     //   39: getfield plusX : Z
/*      */     //   42: ifeq -> 49
/*      */     //   45: iconst_1
/*      */     //   46: goto -> 50
/*      */     //   49: iconst_m1
/*      */     //   50: istore #8
/*      */     //   52: aload_0
/*      */     //   53: getfield plusY : Z
/*      */     //   56: ifeq -> 63
/*      */     //   59: iconst_1
/*      */     //   60: goto -> 64
/*      */     //   63: iconst_m1
/*      */     //   64: istore #9
/*      */     //   66: aload_0
/*      */     //   67: getfield plusZ : Z
/*      */     //   70: ifeq -> 77
/*      */     //   73: iconst_1
/*      */     //   74: goto -> 78
/*      */     //   77: iconst_m1
/*      */     //   78: istore #10
/*      */     //   80: aload_0
/*      */     //   81: getfield clickedTarget : Lcom/moulberry/axiom/gizmo/GizmoTarget;
/*      */     //   84: ifnull -> 91
/*      */     //   87: iconst_1
/*      */     //   88: goto -> 92
/*      */     //   91: iconst_0
/*      */     //   92: istore #11
/*      */     //   94: aload_0
/*      */     //   95: getfield clickedTarget : Lcom/moulberry/axiom/gizmo/GizmoTarget;
/*      */     //   98: astore #14
/*      */     //   100: aload #14
/*      */     //   102: instanceof com/moulberry/axiom/gizmo/GizmoTarget$Move2D
/*      */     //   105: ifeq -> 130
/*      */     //   108: aload #14
/*      */     //   110: checkcast com/moulberry/axiom/gizmo/GizmoTarget$Move2D
/*      */     //   113: astore #13
/*      */     //   115: aload #13
/*      */     //   117: getfield axis : Lnet/minecraft/class_2350$class_2351;
/*      */     //   120: getstatic net/minecraft/class_2350$class_2351.field_11048 : Lnet/minecraft/class_2350$class_2351;
/*      */     //   123: if_acmpne -> 130
/*      */     //   126: iconst_1
/*      */     //   127: goto -> 131
/*      */     //   130: iconst_0
/*      */     //   131: istore #12
/*      */     //   133: aload_0
/*      */     //   134: getfield clickedTarget : Lcom/moulberry/axiom/gizmo/GizmoTarget;
/*      */     //   137: astore #15
/*      */     //   139: aload #15
/*      */     //   141: instanceof com/moulberry/axiom/gizmo/GizmoTarget$Move2D
/*      */     //   144: ifeq -> 169
/*      */     //   147: aload #15
/*      */     //   149: checkcast com/moulberry/axiom/gizmo/GizmoTarget$Move2D
/*      */     //   152: astore #14
/*      */     //   154: aload #14
/*      */     //   156: getfield axis : Lnet/minecraft/class_2350$class_2351;
/*      */     //   159: getstatic net/minecraft/class_2350$class_2351.field_11052 : Lnet/minecraft/class_2350$class_2351;
/*      */     //   162: if_acmpne -> 169
/*      */     //   165: iconst_1
/*      */     //   166: goto -> 170
/*      */     //   169: iconst_0
/*      */     //   170: istore #13
/*      */     //   172: aload_0
/*      */     //   173: getfield clickedTarget : Lcom/moulberry/axiom/gizmo/GizmoTarget;
/*      */     //   176: astore #16
/*      */     //   178: aload #16
/*      */     //   180: instanceof com/moulberry/axiom/gizmo/GizmoTarget$Move2D
/*      */     //   183: ifeq -> 208
/*      */     //   186: aload #16
/*      */     //   188: checkcast com/moulberry/axiom/gizmo/GizmoTarget$Move2D
/*      */     //   191: astore #15
/*      */     //   193: aload #15
/*      */     //   195: getfield axis : Lnet/minecraft/class_2350$class_2351;
/*      */     //   198: getstatic net/minecraft/class_2350$class_2351.field_11051 : Lnet/minecraft/class_2350$class_2351;
/*      */     //   201: if_acmpne -> 208
/*      */     //   204: iconst_1
/*      */     //   205: goto -> 209
/*      */     //   208: iconst_0
/*      */     //   209: istore #14
/*      */     //   211: aload_0
/*      */     //   212: getfield hoveredTarget : Lcom/moulberry/axiom/gizmo/GizmoTarget;
/*      */     //   215: astore #17
/*      */     //   217: aload #17
/*      */     //   219: instanceof com/moulberry/axiom/gizmo/GizmoTarget$Move1D
/*      */     //   222: ifeq -> 243
/*      */     //   225: aload #17
/*      */     //   227: checkcast com/moulberry/axiom/gizmo/GizmoTarget$Move1D
/*      */     //   230: astore #16
/*      */     //   232: aload #16
/*      */     //   234: getfield clickedAxis : Lnet/minecraft/class_2350$class_2351;
/*      */     //   237: getstatic net/minecraft/class_2350$class_2351.field_11048 : Lnet/minecraft/class_2350$class_2351;
/*      */     //   240: if_acmpeq -> 253
/*      */     //   243: iload #13
/*      */     //   245: ifne -> 253
/*      */     //   248: iload #14
/*      */     //   250: ifeq -> 257
/*      */     //   253: iconst_1
/*      */     //   254: goto -> 258
/*      */     //   257: iconst_0
/*      */     //   258: istore #15
/*      */     //   260: aload_0
/*      */     //   261: getfield hoveredTarget : Lcom/moulberry/axiom/gizmo/GizmoTarget;
/*      */     //   264: astore #18
/*      */     //   266: aload #18
/*      */     //   268: instanceof com/moulberry/axiom/gizmo/GizmoTarget$Move1D
/*      */     //   271: ifeq -> 292
/*      */     //   274: aload #18
/*      */     //   276: checkcast com/moulberry/axiom/gizmo/GizmoTarget$Move1D
/*      */     //   279: astore #17
/*      */     //   281: aload #17
/*      */     //   283: getfield clickedAxis : Lnet/minecraft/class_2350$class_2351;
/*      */     //   286: getstatic net/minecraft/class_2350$class_2351.field_11052 : Lnet/minecraft/class_2350$class_2351;
/*      */     //   289: if_acmpeq -> 302
/*      */     //   292: iload #12
/*      */     //   294: ifne -> 302
/*      */     //   297: iload #14
/*      */     //   299: ifeq -> 306
/*      */     //   302: iconst_1
/*      */     //   303: goto -> 307
/*      */     //   306: iconst_0
/*      */     //   307: istore #16
/*      */     //   309: aload_0
/*      */     //   310: getfield hoveredTarget : Lcom/moulberry/axiom/gizmo/GizmoTarget;
/*      */     //   313: astore #19
/*      */     //   315: aload #19
/*      */     //   317: instanceof com/moulberry/axiom/gizmo/GizmoTarget$Move1D
/*      */     //   320: ifeq -> 341
/*      */     //   323: aload #19
/*      */     //   325: checkcast com/moulberry/axiom/gizmo/GizmoTarget$Move1D
/*      */     //   328: astore #18
/*      */     //   330: aload #18
/*      */     //   332: getfield clickedAxis : Lnet/minecraft/class_2350$class_2351;
/*      */     //   335: getstatic net/minecraft/class_2350$class_2351.field_11051 : Lnet/minecraft/class_2350$class_2351;
/*      */     //   338: if_acmpeq -> 351
/*      */     //   341: iload #12
/*      */     //   343: ifne -> 351
/*      */     //   346: iload #13
/*      */     //   348: ifeq -> 355
/*      */     //   351: iconst_1
/*      */     //   352: goto -> 356
/*      */     //   355: iconst_0
/*      */     //   356: istore #17
/*      */     //   358: aload_0
/*      */     //   359: getfield clickedTarget : Lcom/moulberry/axiom/gizmo/GizmoTarget;
/*      */     //   362: instanceof com/moulberry/axiom/gizmo/GizmoTarget$Move1D
/*      */     //   365: ifne -> 378
/*      */     //   368: aload_0
/*      */     //   369: getfield clickedTarget : Lcom/moulberry/axiom/gizmo/GizmoTarget;
/*      */     //   372: instanceof com/moulberry/axiom/gizmo/GizmoTarget$Move2D
/*      */     //   375: ifeq -> 382
/*      */     //   378: iconst_1
/*      */     //   379: goto -> 383
/*      */     //   382: iconst_0
/*      */     //   383: istore #18
/*      */     //   385: aload_0
/*      */     //   386: getfield hoveredTarget : Lcom/moulberry/axiom/gizmo/GizmoTarget;
/*      */     //   389: astore #21
/*      */     //   391: aload #21
/*      */     //   393: instanceof com/moulberry/axiom/gizmo/GizmoTarget$Move2D
/*      */     //   396: ifeq -> 421
/*      */     //   399: aload #21
/*      */     //   401: checkcast com/moulberry/axiom/gizmo/GizmoTarget$Move2D
/*      */     //   404: astore #20
/*      */     //   406: aload #20
/*      */     //   408: getfield axis : Lnet/minecraft/class_2350$class_2351;
/*      */     //   411: getstatic net/minecraft/class_2350$class_2351.field_11048 : Lnet/minecraft/class_2350$class_2351;
/*      */     //   414: if_acmpne -> 421
/*      */     //   417: iconst_1
/*      */     //   418: goto -> 422
/*      */     //   421: iconst_0
/*      */     //   422: istore #19
/*      */     //   424: aload_0
/*      */     //   425: getfield hoveredTarget : Lcom/moulberry/axiom/gizmo/GizmoTarget;
/*      */     //   428: astore #22
/*      */     //   430: aload #22
/*      */     //   432: instanceof com/moulberry/axiom/gizmo/GizmoTarget$Move2D
/*      */     //   435: ifeq -> 460
/*      */     //   438: aload #22
/*      */     //   440: checkcast com/moulberry/axiom/gizmo/GizmoTarget$Move2D
/*      */     //   443: astore #21
/*      */     //   445: aload #21
/*      */     //   447: getfield axis : Lnet/minecraft/class_2350$class_2351;
/*      */     //   450: getstatic net/minecraft/class_2350$class_2351.field_11052 : Lnet/minecraft/class_2350$class_2351;
/*      */     //   453: if_acmpne -> 460
/*      */     //   456: iconst_1
/*      */     //   457: goto -> 461
/*      */     //   460: iconst_0
/*      */     //   461: istore #20
/*      */     //   463: aload_0
/*      */     //   464: getfield hoveredTarget : Lcom/moulberry/axiom/gizmo/GizmoTarget;
/*      */     //   467: astore #23
/*      */     //   469: aload #23
/*      */     //   471: instanceof com/moulberry/axiom/gizmo/GizmoTarget$Move2D
/*      */     //   474: ifeq -> 499
/*      */     //   477: aload #23
/*      */     //   479: checkcast com/moulberry/axiom/gizmo/GizmoTarget$Move2D
/*      */     //   482: astore #22
/*      */     //   484: aload #22
/*      */     //   486: getfield axis : Lnet/minecraft/class_2350$class_2351;
/*      */     //   489: getstatic net/minecraft/class_2350$class_2351.field_11051 : Lnet/minecraft/class_2350$class_2351;
/*      */     //   492: if_acmpne -> 499
/*      */     //   495: iconst_1
/*      */     //   496: goto -> 500
/*      */     //   499: iconst_0
/*      */     //   500: istore #21
/*      */     //   502: aload_0
/*      */     //   503: getfield clickedTarget : Lcom/moulberry/axiom/gizmo/GizmoTarget;
/*      */     //   506: instanceof com/moulberry/axiom/gizmo/GizmoTarget$Move2D
/*      */     //   509: istore #22
/*      */     //   511: aload_0
/*      */     //   512: getfield hoveredTarget : Lcom/moulberry/axiom/gizmo/GizmoTarget;
/*      */     //   515: astore #25
/*      */     //   517: aload #25
/*      */     //   519: instanceof com/moulberry/axiom/gizmo/GizmoTarget$Rotate
/*      */     //   522: ifeq -> 547
/*      */     //   525: aload #25
/*      */     //   527: checkcast com/moulberry/axiom/gizmo/GizmoTarget$Rotate
/*      */     //   530: astore #24
/*      */     //   532: aload #24
/*      */     //   534: getfield axis : Lnet/minecraft/class_2350$class_2351;
/*      */     //   537: getstatic net/minecraft/class_2350$class_2351.field_11048 : Lnet/minecraft/class_2350$class_2351;
/*      */     //   540: if_acmpne -> 547
/*      */     //   543: iconst_1
/*      */     //   544: goto -> 548
/*      */     //   547: iconst_0
/*      */     //   548: istore #23
/*      */     //   550: aload_0
/*      */     //   551: getfield hoveredTarget : Lcom/moulberry/axiom/gizmo/GizmoTarget;
/*      */     //   554: astore #26
/*      */     //   556: aload #26
/*      */     //   558: instanceof com/moulberry/axiom/gizmo/GizmoTarget$Rotate
/*      */     //   561: ifeq -> 586
/*      */     //   564: aload #26
/*      */     //   566: checkcast com/moulberry/axiom/gizmo/GizmoTarget$Rotate
/*      */     //   569: astore #25
/*      */     //   571: aload #25
/*      */     //   573: getfield axis : Lnet/minecraft/class_2350$class_2351;
/*      */     //   576: getstatic net/minecraft/class_2350$class_2351.field_11052 : Lnet/minecraft/class_2350$class_2351;
/*      */     //   579: if_acmpne -> 586
/*      */     //   582: iconst_1
/*      */     //   583: goto -> 587
/*      */     //   586: iconst_0
/*      */     //   587: istore #24
/*      */     //   589: aload_0
/*      */     //   590: getfield hoveredTarget : Lcom/moulberry/axiom/gizmo/GizmoTarget;
/*      */     //   593: astore #27
/*      */     //   595: aload #27
/*      */     //   597: instanceof com/moulberry/axiom/gizmo/GizmoTarget$Rotate
/*      */     //   600: ifeq -> 625
/*      */     //   603: aload #27
/*      */     //   605: checkcast com/moulberry/axiom/gizmo/GizmoTarget$Rotate
/*      */     //   608: astore #26
/*      */     //   610: aload #26
/*      */     //   612: getfield axis : Lnet/minecraft/class_2350$class_2351;
/*      */     //   615: getstatic net/minecraft/class_2350$class_2351.field_11051 : Lnet/minecraft/class_2350$class_2351;
/*      */     //   618: if_acmpne -> 625
/*      */     //   621: iconst_1
/*      */     //   622: goto -> 626
/*      */     //   625: iconst_0
/*      */     //   626: istore #25
/*      */     //   628: aload_0
/*      */     //   629: getfield clickedTarget : Lcom/moulberry/axiom/gizmo/GizmoTarget;
/*      */     //   632: instanceof com/moulberry/axiom/gizmo/GizmoTarget$Rotate
/*      */     //   635: istore #26
/*      */     //   637: ldc_w -1430323200
/*      */     //   640: istore #27
/*      */     //   642: ldc_w -1442791680
/*      */     //   645: istore #28
/*      */     //   647: ldc_w -1442840385
/*      */     //   650: istore #29
/*      */     //   652: sipush #-26215
/*      */     //   655: istore #30
/*      */     //   657: ldc_w -4194369
/*      */     //   660: istore #31
/*      */     //   662: ldc_w -8355585
/*      */     //   665: istore #32
/*      */     //   667: iload #15
/*      */     //   669: ifeq -> 678
/*      */     //   672: sipush #-26215
/*      */     //   675: goto -> 681
/*      */     //   678: ldc_w -1430323200
/*      */     //   681: istore #33
/*      */     //   683: iload #16
/*      */     //   685: ifeq -> 694
/*      */     //   688: ldc_w -4194369
/*      */     //   691: goto -> 697
/*      */     //   694: ldc_w -1442791680
/*      */     //   697: istore #34
/*      */     //   699: iload #17
/*      */     //   701: ifeq -> 710
/*      */     //   704: ldc_w -8355585
/*      */     //   707: goto -> 713
/*      */     //   710: ldc_w -1442840385
/*      */     //   713: istore #35
/*      */     //   715: iload #19
/*      */     //   717: ifeq -> 726
/*      */     //   720: sipush #-26215
/*      */     //   723: goto -> 729
/*      */     //   726: ldc_w -1430323200
/*      */     //   729: istore #36
/*      */     //   731: iload #20
/*      */     //   733: ifeq -> 742
/*      */     //   736: ldc_w -4194369
/*      */     //   739: goto -> 745
/*      */     //   742: ldc_w -1442791680
/*      */     //   745: istore #37
/*      */     //   747: iload #21
/*      */     //   749: ifeq -> 758
/*      */     //   752: ldc_w -8355585
/*      */     //   755: goto -> 761
/*      */     //   758: ldc_w -1442840385
/*      */     //   761: istore #38
/*      */     //   763: iload #23
/*      */     //   765: ifeq -> 774
/*      */     //   768: sipush #-26215
/*      */     //   771: goto -> 777
/*      */     //   774: ldc_w -1430323200
/*      */     //   777: istore #39
/*      */     //   779: iload #24
/*      */     //   781: ifeq -> 790
/*      */     //   784: ldc_w -4194369
/*      */     //   787: goto -> 793
/*      */     //   790: ldc_w -1442791680
/*      */     //   793: istore #40
/*      */     //   795: iload #25
/*      */     //   797: ifeq -> 806
/*      */     //   800: ldc_w -8355585
/*      */     //   803: goto -> 809
/*      */     //   806: ldc_w -1442840385
/*      */     //   809: istore #41
/*      */     //   811: aload_1
/*      */     //   812: invokevirtual method_23760 : ()Lnet/minecraft/class_4587$class_4665;
/*      */     //   815: astore #42
/*      */     //   817: iload #18
/*      */     //   819: ifne -> 827
/*      */     //   822: iload #11
/*      */     //   824: ifne -> 1059
/*      */     //   827: aload #4
/*      */     //   829: getstatic net/minecraft/class_293$class_5596.field_27377 : Lnet/minecraft/class_293$class_5596;
/*      */     //   832: getstatic net/minecraft/class_290.field_29337 : Lnet/minecraft/class_293;
/*      */     //   835: invokeinterface begin : (Lnet/minecraft/class_293$class_5596;Lnet/minecraft/class_293;)Lnet/minecraft/class_287;
/*      */     //   840: astore #43
/*      */     //   842: ldc_w 3.0
/*      */     //   845: invokestatic lineWidth : (F)V
/*      */     //   848: aload #43
/*      */     //   850: aload #42
/*      */     //   852: iload #8
/*      */     //   854: i2f
/*      */     //   855: fload #7
/*      */     //   857: fmul
/*      */     //   858: fconst_0
/*      */     //   859: fconst_0
/*      */     //   860: invokevirtual method_56824 : (Lnet/minecraft/class_4587$class_4665;FFF)Lnet/minecraft/class_4588;
/*      */     //   863: iload #33
/*      */     //   865: invokeinterface method_39415 : (I)Lnet/minecraft/class_4588;
/*      */     //   870: aload #42
/*      */     //   872: fconst_1
/*      */     //   873: fconst_0
/*      */     //   874: fconst_0
/*      */     //   875: invokeinterface method_60831 : (Lnet/minecraft/class_4587$class_4665;FFF)Lnet/minecraft/class_4588;
/*      */     //   880: pop
/*      */     //   881: aload #43
/*      */     //   883: aload #42
/*      */     //   885: iload #8
/*      */     //   887: i2f
/*      */     //   888: fload #6
/*      */     //   890: fmul
/*      */     //   891: fconst_0
/*      */     //   892: fconst_0
/*      */     //   893: invokevirtual method_56824 : (Lnet/minecraft/class_4587$class_4665;FFF)Lnet/minecraft/class_4588;
/*      */     //   896: iload #33
/*      */     //   898: invokeinterface method_39415 : (I)Lnet/minecraft/class_4588;
/*      */     //   903: aload #42
/*      */     //   905: fconst_1
/*      */     //   906: fconst_0
/*      */     //   907: fconst_0
/*      */     //   908: invokeinterface method_60831 : (Lnet/minecraft/class_4587$class_4665;FFF)Lnet/minecraft/class_4588;
/*      */     //   913: pop
/*      */     //   914: aload #43
/*      */     //   916: aload #42
/*      */     //   918: fconst_0
/*      */     //   919: iload #9
/*      */     //   921: i2f
/*      */     //   922: fload #7
/*      */     //   924: fmul
/*      */     //   925: fconst_0
/*      */     //   926: invokevirtual method_56824 : (Lnet/minecraft/class_4587$class_4665;FFF)Lnet/minecraft/class_4588;
/*      */     //   929: iload #34
/*      */     //   931: invokeinterface method_39415 : (I)Lnet/minecraft/class_4588;
/*      */     //   936: aload #42
/*      */     //   938: fconst_0
/*      */     //   939: fconst_1
/*      */     //   940: fconst_0
/*      */     //   941: invokeinterface method_60831 : (Lnet/minecraft/class_4587$class_4665;FFF)Lnet/minecraft/class_4588;
/*      */     //   946: pop
/*      */     //   947: aload #43
/*      */     //   949: aload #42
/*      */     //   951: fconst_0
/*      */     //   952: iload #9
/*      */     //   954: i2f
/*      */     //   955: fload #6
/*      */     //   957: fmul
/*      */     //   958: fconst_0
/*      */     //   959: invokevirtual method_56824 : (Lnet/minecraft/class_4587$class_4665;FFF)Lnet/minecraft/class_4588;
/*      */     //   962: iload #34
/*      */     //   964: invokeinterface method_39415 : (I)Lnet/minecraft/class_4588;
/*      */     //   969: aload #42
/*      */     //   971: fconst_0
/*      */     //   972: fconst_1
/*      */     //   973: fconst_0
/*      */     //   974: invokeinterface method_60831 : (Lnet/minecraft/class_4587$class_4665;FFF)Lnet/minecraft/class_4588;
/*      */     //   979: pop
/*      */     //   980: aload #43
/*      */     //   982: aload #42
/*      */     //   984: fconst_0
/*      */     //   985: fconst_0
/*      */     //   986: iload #10
/*      */     //   988: i2f
/*      */     //   989: fload #7
/*      */     //   991: fmul
/*      */     //   992: invokevirtual method_56824 : (Lnet/minecraft/class_4587$class_4665;FFF)Lnet/minecraft/class_4588;
/*      */     //   995: iload #35
/*      */     //   997: invokeinterface method_39415 : (I)Lnet/minecraft/class_4588;
/*      */     //   1002: aload #42
/*      */     //   1004: fconst_0
/*      */     //   1005: fconst_0
/*      */     //   1006: fconst_1
/*      */     //   1007: invokeinterface method_60831 : (Lnet/minecraft/class_4587$class_4665;FFF)Lnet/minecraft/class_4588;
/*      */     //   1012: pop
/*      */     //   1013: aload #43
/*      */     //   1015: aload #42
/*      */     //   1017: fconst_0
/*      */     //   1018: fconst_0
/*      */     //   1019: iload #10
/*      */     //   1021: i2f
/*      */     //   1022: fload #6
/*      */     //   1024: fmul
/*      */     //   1025: invokevirtual method_56824 : (Lnet/minecraft/class_4587$class_4665;FFF)Lnet/minecraft/class_4588;
/*      */     //   1028: iload #35
/*      */     //   1030: invokeinterface method_39415 : (I)Lnet/minecraft/class_4588;
/*      */     //   1035: aload #42
/*      */     //   1037: fconst_0
/*      */     //   1038: fconst_0
/*      */     //   1039: fconst_1
/*      */     //   1040: invokeinterface method_60831 : (Lnet/minecraft/class_4587$class_4665;FFF)Lnet/minecraft/class_4588;
/*      */     //   1045: pop
/*      */     //   1046: getstatic com/moulberry/axiom/core_rendering/AxiomRenderPipelines.GIZMO_LINES : Lcom/moulberry/axiom/core_rendering/AxiomRenderPipeline;
/*      */     //   1049: aload #4
/*      */     //   1051: invokeinterface build : ()Lnet/minecraft/class_9801;
/*      */     //   1056: invokevirtual render : (Lnet/minecraft/class_9801;)V
/*      */     //   1059: fload #6
/*      */     //   1061: ldc_w 5.0
/*      */     //   1064: fdiv
/*      */     //   1065: fstore #43
/*      */     //   1067: fload #43
/*      */     //   1069: ldc_w 3.0
/*      */     //   1072: fdiv
/*      */     //   1073: fstore #44
/*      */     //   1075: iload #18
/*      */     //   1077: ifne -> 1085
/*      */     //   1080: iload #11
/*      */     //   1082: ifne -> 1244
/*      */     //   1085: aload #4
/*      */     //   1087: aload #42
/*      */     //   1089: invokevirtual method_23761 : ()Lorg/joml/Matrix4f;
/*      */     //   1092: new net/minecraft/class_243
/*      */     //   1095: dup
/*      */     //   1096: iload #8
/*      */     //   1098: i2f
/*      */     //   1099: fload #6
/*      */     //   1101: fmul
/*      */     //   1102: f2d
/*      */     //   1103: dconst_0
/*      */     //   1104: dconst_0
/*      */     //   1105: invokespecial <init> : (DDD)V
/*      */     //   1108: new net/minecraft/class_243
/*      */     //   1111: dup
/*      */     //   1112: iload #8
/*      */     //   1114: i2f
/*      */     //   1115: fload #6
/*      */     //   1117: fload #43
/*      */     //   1119: fadd
/*      */     //   1120: fmul
/*      */     //   1121: f2d
/*      */     //   1122: dconst_0
/*      */     //   1123: dconst_0
/*      */     //   1124: invokespecial <init> : (DDD)V
/*      */     //   1127: iconst_0
/*      */     //   1128: fload #44
/*      */     //   1130: iload #33
/*      */     //   1132: getstatic com/moulberry/axiom/core_rendering/AxiomRenderPipelines.GIZMO_POSITION_COLOR : Lcom/moulberry/axiom/core_rendering/AxiomRenderPipeline;
/*      */     //   1135: invokestatic drawCone : (Lcom/moulberry/axiom/render/VertexConsumerProvider;Lorg/joml/Matrix4f;Lnet/minecraft/class_243;Lnet/minecraft/class_243;IFILcom/moulberry/axiom/core_rendering/AxiomRenderPipeline;)V
/*      */     //   1138: aload #4
/*      */     //   1140: aload #42
/*      */     //   1142: invokevirtual method_23761 : ()Lorg/joml/Matrix4f;
/*      */     //   1145: new net/minecraft/class_243
/*      */     //   1148: dup
/*      */     //   1149: dconst_0
/*      */     //   1150: iload #9
/*      */     //   1152: i2f
/*      */     //   1153: fload #6
/*      */     //   1155: fmul
/*      */     //   1156: f2d
/*      */     //   1157: dconst_0
/*      */     //   1158: invokespecial <init> : (DDD)V
/*      */     //   1161: new net/minecraft/class_243
/*      */     //   1164: dup
/*      */     //   1165: dconst_0
/*      */     //   1166: iload #9
/*      */     //   1168: i2f
/*      */     //   1169: fload #6
/*      */     //   1171: fload #43
/*      */     //   1173: fadd
/*      */     //   1174: fmul
/*      */     //   1175: f2d
/*      */     //   1176: dconst_0
/*      */     //   1177: invokespecial <init> : (DDD)V
/*      */     //   1180: iconst_1
/*      */     //   1181: fload #44
/*      */     //   1183: iload #34
/*      */     //   1185: getstatic com/moulberry/axiom/core_rendering/AxiomRenderPipelines.GIZMO_POSITION_COLOR : Lcom/moulberry/axiom/core_rendering/AxiomRenderPipeline;
/*      */     //   1188: invokestatic drawCone : (Lcom/moulberry/axiom/render/VertexConsumerProvider;Lorg/joml/Matrix4f;Lnet/minecraft/class_243;Lnet/minecraft/class_243;IFILcom/moulberry/axiom/core_rendering/AxiomRenderPipeline;)V
/*      */     //   1191: aload #4
/*      */     //   1193: aload #42
/*      */     //   1195: invokevirtual method_23761 : ()Lorg/joml/Matrix4f;
/*      */     //   1198: new net/minecraft/class_243
/*      */     //   1201: dup
/*      */     //   1202: dconst_0
/*      */     //   1203: dconst_0
/*      */     //   1204: iload #10
/*      */     //   1206: i2f
/*      */     //   1207: fload #6
/*      */     //   1209: fmul
/*      */     //   1210: f2d
/*      */     //   1211: invokespecial <init> : (DDD)V
/*      */     //   1214: new net/minecraft/class_243
/*      */     //   1217: dup
/*      */     //   1218: dconst_0
/*      */     //   1219: dconst_0
/*      */     //   1220: iload #10
/*      */     //   1222: i2f
/*      */     //   1223: fload #6
/*      */     //   1225: fload #43
/*      */     //   1227: fadd
/*      */     //   1228: fmul
/*      */     //   1229: f2d
/*      */     //   1230: invokespecial <init> : (DDD)V
/*      */     //   1233: iconst_2
/*      */     //   1234: fload #44
/*      */     //   1236: iload #35
/*      */     //   1238: getstatic com/moulberry/axiom/core_rendering/AxiomRenderPipelines.GIZMO_POSITION_COLOR : Lcom/moulberry/axiom/core_rendering/AxiomRenderPipeline;
/*      */     //   1241: invokestatic drawCone : (Lcom/moulberry/axiom/render/VertexConsumerProvider;Lorg/joml/Matrix4f;Lnet/minecraft/class_243;Lnet/minecraft/class_243;IFILcom/moulberry/axiom/core_rendering/AxiomRenderPipeline;)V
/*      */     //   1244: aload_0
/*      */     //   1245: getfield enableRotation : Z
/*      */     //   1248: ifeq -> 3953
/*      */     //   1251: iload #26
/*      */     //   1253: ifne -> 1261
/*      */     //   1256: iload #11
/*      */     //   1258: ifne -> 3953
/*      */     //   1261: aload #4
/*      */     //   1263: getstatic net/minecraft/class_293$class_5596.field_27377 : Lnet/minecraft/class_293$class_5596;
/*      */     //   1266: getstatic net/minecraft/class_290.field_29337 : Lnet/minecraft/class_293;
/*      */     //   1269: invokeinterface begin : (Lnet/minecraft/class_293$class_5596;Lnet/minecraft/class_293;)Lnet/minecraft/class_287;
/*      */     //   1274: astore #45
/*      */     //   1276: ldc_w 3.0
/*      */     //   1279: invokestatic lineWidth : (F)V
/*      */     //   1282: invokestatic method_1551 : ()Lnet/minecraft/class_310;
/*      */     //   1285: getfield field_1719 : Lnet/minecraft/class_1297;
/*      */     //   1288: invokevirtual method_33571 : ()Lnet/minecraft/class_243;
/*      */     //   1291: astore #46
/*      */     //   1293: aload_0
/*      */     //   1294: getfield targetPositionVec : Lnet/minecraft/class_243;
/*      */     //   1297: astore #47
/*      */     //   1299: aload #47
/*      */     //   1301: aload #46
/*      */     //   1303: invokevirtual method_1020 : (Lnet/minecraft/class_243;)Lnet/minecraft/class_243;
/*      */     //   1306: astore #48
/*      */     //   1308: aload #47
/*      */     //   1310: aload #48
/*      */     //   1312: ldc2_w 0.05
/*      */     //   1315: invokevirtual method_1021 : (D)Lnet/minecraft/class_243;
/*      */     //   1318: invokevirtual method_1019 : (Lnet/minecraft/class_243;)Lnet/minecraft/class_243;
/*      */     //   1321: astore #49
/*      */     //   1323: new org/joml/Vector3d
/*      */     //   1326: dup
/*      */     //   1327: invokespecial <init> : ()V
/*      */     //   1330: astore #50
/*      */     //   1332: new org/joml/Vector3d
/*      */     //   1335: dup
/*      */     //   1336: invokespecial <init> : ()V
/*      */     //   1339: astore #51
/*      */     //   1341: new org/joml/Vector3d
/*      */     //   1344: dup
/*      */     //   1345: invokespecial <init> : ()V
/*      */     //   1348: astore #52
/*      */     //   1350: aload #48
/*      */     //   1352: invokevirtual method_1029 : ()Lnet/minecraft/class_243;
/*      */     //   1355: astore #48
/*      */     //   1357: aload #49
/*      */     //   1359: getfield field_1352 : D
/*      */     //   1362: aload #48
/*      */     //   1364: getfield field_1352 : D
/*      */     //   1367: dmul
/*      */     //   1368: aload #49
/*      */     //   1370: getfield field_1351 : D
/*      */     //   1373: aload #48
/*      */     //   1375: getfield field_1351 : D
/*      */     //   1378: dmul
/*      */     //   1379: dadd
/*      */     //   1380: aload #49
/*      */     //   1382: getfield field_1350 : D
/*      */     //   1385: aload #48
/*      */     //   1387: getfield field_1350 : D
/*      */     //   1390: dmul
/*      */     //   1391: dadd
/*      */     //   1392: dstore #53
/*      */     //   1394: iconst_0
/*      */     //   1395: istore #55
/*      */     //   1397: iload #55
/*      */     //   1399: bipush #32
/*      */     //   1401: if_icmpge -> 3940
/*      */     //   1404: ldc_w 5.0
/*      */     //   1407: fload #5
/*      */     //   1409: fmul
/*      */     //   1410: iload #55
/*      */     //   1412: i2d
/*      */     //   1413: ldc2_w 3.141592653589793
/*      */     //   1416: dmul
/*      */     //   1417: ldc2_w 2.0
/*      */     //   1420: dmul
/*      */     //   1421: ldc2_w 32.0
/*      */     //   1424: ddiv
/*      */     //   1425: d2f
/*      */     //   1426: invokestatic method_15374 : (F)F
/*      */     //   1429: fmul
/*      */     //   1430: fstore #56
/*      */     //   1432: ldc_w 5.0
/*      */     //   1435: fload #5
/*      */     //   1437: fmul
/*      */     //   1438: iload #55
/*      */     //   1440: iconst_1
/*      */     //   1441: iadd
/*      */     //   1442: i2d
/*      */     //   1443: ldc2_w 3.141592653589793
/*      */     //   1446: dmul
/*      */     //   1447: ldc2_w 2.0
/*      */     //   1450: dmul
/*      */     //   1451: ldc2_w 32.0
/*      */     //   1454: ddiv
/*      */     //   1455: d2f
/*      */     //   1456: invokestatic method_15374 : (F)F
/*      */     //   1459: fmul
/*      */     //   1460: fstore #57
/*      */     //   1462: ldc_w 5.0
/*      */     //   1465: fload #5
/*      */     //   1467: fmul
/*      */     //   1468: iload #55
/*      */     //   1470: i2d
/*      */     //   1471: ldc2_w 3.141592653589793
/*      */     //   1474: dmul
/*      */     //   1475: ldc2_w 2.0
/*      */     //   1478: dmul
/*      */     //   1479: ldc2_w 32.0
/*      */     //   1482: ddiv
/*      */     //   1483: d2f
/*      */     //   1484: invokestatic method_15362 : (F)F
/*      */     //   1487: fmul
/*      */     //   1488: fstore #58
/*      */     //   1490: ldc_w 5.0
/*      */     //   1493: fload #5
/*      */     //   1495: fmul
/*      */     //   1496: iload #55
/*      */     //   1498: iconst_1
/*      */     //   1499: iadd
/*      */     //   1500: i2d
/*      */     //   1501: ldc2_w 3.141592653589793
/*      */     //   1504: dmul
/*      */     //   1505: ldc2_w 2.0
/*      */     //   1508: dmul
/*      */     //   1509: ldc2_w 32.0
/*      */     //   1512: ddiv
/*      */     //   1513: d2f
/*      */     //   1514: invokestatic method_15362 : (F)F
/*      */     //   1517: fmul
/*      */     //   1518: fstore #59
/*      */     //   1520: fload #57
/*      */     //   1522: fload #56
/*      */     //   1524: fsub
/*      */     //   1525: fload #57
/*      */     //   1527: fload #56
/*      */     //   1529: fsub
/*      */     //   1530: fmul
/*      */     //   1531: fload #59
/*      */     //   1533: fload #58
/*      */     //   1535: fsub
/*      */     //   1536: fload #59
/*      */     //   1538: fload #58
/*      */     //   1540: fsub
/*      */     //   1541: fmul
/*      */     //   1542: fadd
/*      */     //   1543: f2d
/*      */     //   1544: invokestatic sqrt : (D)D
/*      */     //   1547: d2f
/*      */     //   1548: fstore #60
/*      */     //   1550: iload #26
/*      */     //   1552: ifeq -> 1560
/*      */     //   1555: iload #23
/*      */     //   1557: ifeq -> 2347
/*      */     //   1560: aload_0
/*      */     //   1561: getfield yAxisRotationOnly : Z
/*      */     //   1564: ifne -> 2347
/*      */     //   1567: aload #51
/*      */     //   1569: dconst_0
/*      */     //   1570: fload #56
/*      */     //   1572: f2d
/*      */     //   1573: fload #58
/*      */     //   1575: f2d
/*      */     //   1576: invokevirtual set : (DDD)Lorg/joml/Vector3d;
/*      */     //   1579: pop
/*      */     //   1580: aload #52
/*      */     //   1582: dconst_0
/*      */     //   1583: fload #57
/*      */     //   1585: f2d
/*      */     //   1586: fload #59
/*      */     //   1588: f2d
/*      */     //   1589: invokevirtual set : (DDD)Lorg/joml/Vector3d;
/*      */     //   1592: pop
/*      */     //   1593: aload_0
/*      */     //   1594: getfield localRotation : Lorg/joml/Quaternionf;
/*      */     //   1597: ifnull -> 1620
/*      */     //   1600: aload_0
/*      */     //   1601: getfield localRotation : Lorg/joml/Quaternionf;
/*      */     //   1604: aload #51
/*      */     //   1606: invokevirtual transform : (Lorg/joml/Vector3d;)Lorg/joml/Vector3d;
/*      */     //   1609: pop
/*      */     //   1610: aload_0
/*      */     //   1611: getfield localRotation : Lorg/joml/Quaternionf;
/*      */     //   1614: aload #52
/*      */     //   1616: invokevirtual transform : (Lorg/joml/Vector3d;)Lorg/joml/Vector3d;
/*      */     //   1619: pop
/*      */     //   1620: iload #26
/*      */     //   1622: ifne -> 1684
/*      */     //   1625: aload #47
/*      */     //   1627: getfield field_1352 : D
/*      */     //   1630: aload #51
/*      */     //   1632: getfield x : D
/*      */     //   1635: dadd
/*      */     //   1636: aload #48
/*      */     //   1638: getfield field_1352 : D
/*      */     //   1641: dmul
/*      */     //   1642: aload #47
/*      */     //   1644: getfield field_1351 : D
/*      */     //   1647: aload #51
/*      */     //   1649: getfield y : D
/*      */     //   1652: dadd
/*      */     //   1653: aload #48
/*      */     //   1655: getfield field_1351 : D
/*      */     //   1658: dmul
/*      */     //   1659: dadd
/*      */     //   1660: aload #47
/*      */     //   1662: getfield field_1350 : D
/*      */     //   1665: aload #51
/*      */     //   1667: getfield z : D
/*      */     //   1670: dadd
/*      */     //   1671: aload #48
/*      */     //   1673: getfield field_1350 : D
/*      */     //   1676: dmul
/*      */     //   1677: dadd
/*      */     //   1678: dload #53
/*      */     //   1680: dcmpg
/*      */     //   1681: ifge -> 1688
/*      */     //   1684: iconst_1
/*      */     //   1685: goto -> 1689
/*      */     //   1688: iconst_0
/*      */     //   1689: istore #61
/*      */     //   1691: iload #26
/*      */     //   1693: ifne -> 1755
/*      */     //   1696: aload #47
/*      */     //   1698: getfield field_1352 : D
/*      */     //   1701: aload #52
/*      */     //   1703: getfield x : D
/*      */     //   1706: dadd
/*      */     //   1707: aload #48
/*      */     //   1709: getfield field_1352 : D
/*      */     //   1712: dmul
/*      */     //   1713: aload #47
/*      */     //   1715: getfield field_1351 : D
/*      */     //   1718: aload #52
/*      */     //   1720: getfield y : D
/*      */     //   1723: dadd
/*      */     //   1724: aload #48
/*      */     //   1726: getfield field_1351 : D
/*      */     //   1729: dmul
/*      */     //   1730: dadd
/*      */     //   1731: aload #47
/*      */     //   1733: getfield field_1350 : D
/*      */     //   1736: aload #51
/*      */     //   1738: getfield z : D
/*      */     //   1741: dadd
/*      */     //   1742: aload #48
/*      */     //   1744: getfield field_1350 : D
/*      */     //   1747: dmul
/*      */     //   1748: dadd
/*      */     //   1749: dload #53
/*      */     //   1751: dcmpg
/*      */     //   1752: ifge -> 1759
/*      */     //   1755: iconst_1
/*      */     //   1756: goto -> 1760
/*      */     //   1759: iconst_0
/*      */     //   1760: istore #62
/*      */     //   1762: iload #61
/*      */     //   1764: ifeq -> 2104
/*      */     //   1767: iload #62
/*      */     //   1769: ifeq -> 1863
/*      */     //   1772: aload #45
/*      */     //   1774: aload #42
/*      */     //   1776: fconst_0
/*      */     //   1777: fload #56
/*      */     //   1779: fload #58
/*      */     //   1781: invokevirtual method_56824 : (Lnet/minecraft/class_4587$class_4665;FFF)Lnet/minecraft/class_4588;
/*      */     //   1784: iload #39
/*      */     //   1786: invokeinterface method_39415 : (I)Lnet/minecraft/class_4588;
/*      */     //   1791: aload #42
/*      */     //   1793: fconst_0
/*      */     //   1794: fload #57
/*      */     //   1796: fload #56
/*      */     //   1798: fsub
/*      */     //   1799: fload #60
/*      */     //   1801: fdiv
/*      */     //   1802: fload #59
/*      */     //   1804: fload #58
/*      */     //   1806: fsub
/*      */     //   1807: fload #60
/*      */     //   1809: fdiv
/*      */     //   1810: invokeinterface method_60831 : (Lnet/minecraft/class_4587$class_4665;FFF)Lnet/minecraft/class_4588;
/*      */     //   1815: pop
/*      */     //   1816: aload #45
/*      */     //   1818: aload #42
/*      */     //   1820: fconst_0
/*      */     //   1821: fload #57
/*      */     //   1823: fload #59
/*      */     //   1825: invokevirtual method_56824 : (Lnet/minecraft/class_4587$class_4665;FFF)Lnet/minecraft/class_4588;
/*      */     //   1828: iload #39
/*      */     //   1830: invokeinterface method_39415 : (I)Lnet/minecraft/class_4588;
/*      */     //   1835: aload #42
/*      */     //   1837: fconst_0
/*      */     //   1838: fload #57
/*      */     //   1840: fload #56
/*      */     //   1842: fsub
/*      */     //   1843: fload #60
/*      */     //   1845: fdiv
/*      */     //   1846: fload #59
/*      */     //   1848: fload #58
/*      */     //   1850: fsub
/*      */     //   1851: fload #60
/*      */     //   1853: fdiv
/*      */     //   1854: invokeinterface method_60831 : (Lnet/minecraft/class_4587$class_4665;FFF)Lnet/minecraft/class_4588;
/*      */     //   1859: pop
/*      */     //   1860: goto -> 2347
/*      */     //   1863: aload #47
/*      */     //   1865: getfield field_1352 : D
/*      */     //   1868: aload #51
/*      */     //   1870: getfield x : D
/*      */     //   1873: dadd
/*      */     //   1874: aload #47
/*      */     //   1876: getfield field_1351 : D
/*      */     //   1879: aload #51
/*      */     //   1881: getfield y : D
/*      */     //   1884: dadd
/*      */     //   1885: aload #47
/*      */     //   1887: getfield field_1350 : D
/*      */     //   1890: aload #51
/*      */     //   1892: getfield z : D
/*      */     //   1895: dadd
/*      */     //   1896: aload #47
/*      */     //   1898: getfield field_1352 : D
/*      */     //   1901: aload #52
/*      */     //   1903: getfield x : D
/*      */     //   1906: dadd
/*      */     //   1907: aload #47
/*      */     //   1909: getfield field_1351 : D
/*      */     //   1912: aload #52
/*      */     //   1914: getfield y : D
/*      */     //   1917: dadd
/*      */     //   1918: aload #47
/*      */     //   1920: getfield field_1350 : D
/*      */     //   1923: aload #52
/*      */     //   1925: getfield z : D
/*      */     //   1928: dadd
/*      */     //   1929: aload #48
/*      */     //   1931: getfield field_1352 : D
/*      */     //   1934: aload #48
/*      */     //   1936: getfield field_1351 : D
/*      */     //   1939: aload #48
/*      */     //   1941: getfield field_1350 : D
/*      */     //   1944: dload #53
/*      */     //   1946: dneg
/*      */     //   1947: aload #50
/*      */     //   1949: invokestatic intersectLineSegmentPlane : (DDDDDDDDDDLorg/joml/Vector3d;)Z
/*      */     //   1952: istore #63
/*      */     //   1954: iload #63
/*      */     //   1956: ifeq -> 2101
/*      */     //   1959: aload #50
/*      */     //   1961: aload #47
/*      */     //   1963: getfield field_1352 : D
/*      */     //   1966: aload #47
/*      */     //   1968: getfield field_1351 : D
/*      */     //   1971: aload #47
/*      */     //   1973: getfield field_1350 : D
/*      */     //   1976: invokevirtual sub : (DDD)Lorg/joml/Vector3d;
/*      */     //   1979: pop
/*      */     //   1980: aload_0
/*      */     //   1981: getfield localRotation : Lorg/joml/Quaternionf;
/*      */     //   1984: ifnull -> 1997
/*      */     //   1987: aload_0
/*      */     //   1988: getfield localRotation : Lorg/joml/Quaternionf;
/*      */     //   1991: aload #50
/*      */     //   1993: invokevirtual transformInverse : (Lorg/joml/Vector3d;)Lorg/joml/Vector3d;
/*      */     //   1996: pop
/*      */     //   1997: aload #50
/*      */     //   1999: getfield y : D
/*      */     //   2002: d2f
/*      */     //   2003: fstore #64
/*      */     //   2005: aload #50
/*      */     //   2007: getfield z : D
/*      */     //   2010: d2f
/*      */     //   2011: fstore #65
/*      */     //   2013: aload #45
/*      */     //   2015: aload #42
/*      */     //   2017: fconst_0
/*      */     //   2018: fload #56
/*      */     //   2020: fload #58
/*      */     //   2022: invokevirtual method_56824 : (Lnet/minecraft/class_4587$class_4665;FFF)Lnet/minecraft/class_4588;
/*      */     //   2025: iload #39
/*      */     //   2027: invokeinterface method_39415 : (I)Lnet/minecraft/class_4588;
/*      */     //   2032: aload #42
/*      */     //   2034: fconst_0
/*      */     //   2035: fload #57
/*      */     //   2037: fload #56
/*      */     //   2039: fsub
/*      */     //   2040: fload #60
/*      */     //   2042: fdiv
/*      */     //   2043: fload #59
/*      */     //   2045: fload #58
/*      */     //   2047: fsub
/*      */     //   2048: fload #60
/*      */     //   2050: fdiv
/*      */     //   2051: invokeinterface method_60831 : (Lnet/minecraft/class_4587$class_4665;FFF)Lnet/minecraft/class_4588;
/*      */     //   2056: pop
/*      */     //   2057: aload #45
/*      */     //   2059: aload #42
/*      */     //   2061: fconst_0
/*      */     //   2062: fload #64
/*      */     //   2064: fload #65
/*      */     //   2066: invokevirtual method_56824 : (Lnet/minecraft/class_4587$class_4665;FFF)Lnet/minecraft/class_4588;
/*      */     //   2069: iload #39
/*      */     //   2071: invokeinterface method_39415 : (I)Lnet/minecraft/class_4588;
/*      */     //   2076: aload #42
/*      */     //   2078: fconst_0
/*      */     //   2079: fload #57
/*      */     //   2081: fload #56
/*      */     //   2083: fsub
/*      */     //   2084: fload #60
/*      */     //   2086: fdiv
/*      */     //   2087: fload #59
/*      */     //   2089: fload #58
/*      */     //   2091: fsub
/*      */     //   2092: fload #60
/*      */     //   2094: fdiv
/*      */     //   2095: invokeinterface method_60831 : (Lnet/minecraft/class_4587$class_4665;FFF)Lnet/minecraft/class_4588;
/*      */     //   2100: pop
/*      */     //   2101: goto -> 2347
/*      */     //   2104: iload #62
/*      */     //   2106: ifeq -> 2347
/*      */     //   2109: aload #47
/*      */     //   2111: getfield field_1352 : D
/*      */     //   2114: aload #51
/*      */     //   2116: getfield x : D
/*      */     //   2119: dadd
/*      */     //   2120: aload #47
/*      */     //   2122: getfield field_1351 : D
/*      */     //   2125: aload #51
/*      */     //   2127: getfield y : D
/*      */     //   2130: dadd
/*      */     //   2131: aload #47
/*      */     //   2133: getfield field_1350 : D
/*      */     //   2136: aload #51
/*      */     //   2138: getfield z : D
/*      */     //   2141: dadd
/*      */     //   2142: aload #47
/*      */     //   2144: getfield field_1352 : D
/*      */     //   2147: aload #52
/*      */     //   2149: getfield x : D
/*      */     //   2152: dadd
/*      */     //   2153: aload #47
/*      */     //   2155: getfield field_1351 : D
/*      */     //   2158: aload #52
/*      */     //   2160: getfield y : D
/*      */     //   2163: dadd
/*      */     //   2164: aload #47
/*      */     //   2166: getfield field_1350 : D
/*      */     //   2169: aload #52
/*      */     //   2171: getfield z : D
/*      */     //   2174: dadd
/*      */     //   2175: aload #48
/*      */     //   2177: getfield field_1352 : D
/*      */     //   2180: aload #48
/*      */     //   2182: getfield field_1351 : D
/*      */     //   2185: aload #48
/*      */     //   2187: getfield field_1350 : D
/*      */     //   2190: dload #53
/*      */     //   2192: dneg
/*      */     //   2193: aload #50
/*      */     //   2195: invokestatic intersectLineSegmentPlane : (DDDDDDDDDDLorg/joml/Vector3d;)Z
/*      */     //   2198: istore #63
/*      */     //   2200: iload #63
/*      */     //   2202: ifeq -> 2347
/*      */     //   2205: aload #50
/*      */     //   2207: aload #47
/*      */     //   2209: getfield field_1352 : D
/*      */     //   2212: aload #47
/*      */     //   2214: getfield field_1351 : D
/*      */     //   2217: aload #47
/*      */     //   2219: getfield field_1350 : D
/*      */     //   2222: invokevirtual sub : (DDD)Lorg/joml/Vector3d;
/*      */     //   2225: pop
/*      */     //   2226: aload_0
/*      */     //   2227: getfield localRotation : Lorg/joml/Quaternionf;
/*      */     //   2230: ifnull -> 2243
/*      */     //   2233: aload_0
/*      */     //   2234: getfield localRotation : Lorg/joml/Quaternionf;
/*      */     //   2237: aload #50
/*      */     //   2239: invokevirtual transformInverse : (Lorg/joml/Vector3d;)Lorg/joml/Vector3d;
/*      */     //   2242: pop
/*      */     //   2243: aload #50
/*      */     //   2245: getfield y : D
/*      */     //   2248: d2f
/*      */     //   2249: fstore #64
/*      */     //   2251: aload #50
/*      */     //   2253: getfield z : D
/*      */     //   2256: d2f
/*      */     //   2257: fstore #65
/*      */     //   2259: aload #45
/*      */     //   2261: aload #42
/*      */     //   2263: fconst_0
/*      */     //   2264: fload #64
/*      */     //   2266: fload #65
/*      */     //   2268: invokevirtual method_56824 : (Lnet/minecraft/class_4587$class_4665;FFF)Lnet/minecraft/class_4588;
/*      */     //   2271: iload #39
/*      */     //   2273: invokeinterface method_39415 : (I)Lnet/minecraft/class_4588;
/*      */     //   2278: aload #42
/*      */     //   2280: fconst_0
/*      */     //   2281: fload #57
/*      */     //   2283: fload #56
/*      */     //   2285: fsub
/*      */     //   2286: fload #60
/*      */     //   2288: fdiv
/*      */     //   2289: fload #59
/*      */     //   2291: fload #58
/*      */     //   2293: fsub
/*      */     //   2294: fload #60
/*      */     //   2296: fdiv
/*      */     //   2297: invokeinterface method_60831 : (Lnet/minecraft/class_4587$class_4665;FFF)Lnet/minecraft/class_4588;
/*      */     //   2302: pop
/*      */     //   2303: aload #45
/*      */     //   2305: aload #42
/*      */     //   2307: fconst_0
/*      */     //   2308: fload #57
/*      */     //   2310: fload #59
/*      */     //   2312: invokevirtual method_56824 : (Lnet/minecraft/class_4587$class_4665;FFF)Lnet/minecraft/class_4588;
/*      */     //   2315: iload #39
/*      */     //   2317: invokeinterface method_39415 : (I)Lnet/minecraft/class_4588;
/*      */     //   2322: aload #42
/*      */     //   2324: fconst_0
/*      */     //   2325: fload #57
/*      */     //   2327: fload #56
/*      */     //   2329: fsub
/*      */     //   2330: fload #60
/*      */     //   2332: fdiv
/*      */     //   2333: fload #59
/*      */     //   2335: fload #58
/*      */     //   2337: fsub
/*      */     //   2338: fload #60
/*      */     //   2340: fdiv
/*      */     //   2341: invokeinterface method_60831 : (Lnet/minecraft/class_4587$class_4665;FFF)Lnet/minecraft/class_4588;
/*      */     //   2346: pop
/*      */     //   2347: iload #26
/*      */     //   2349: ifeq -> 2357
/*      */     //   2352: iload #24
/*      */     //   2354: ifeq -> 3137
/*      */     //   2357: aload #51
/*      */     //   2359: fload #56
/*      */     //   2361: f2d
/*      */     //   2362: dconst_0
/*      */     //   2363: fload #58
/*      */     //   2365: f2d
/*      */     //   2366: invokevirtual set : (DDD)Lorg/joml/Vector3d;
/*      */     //   2369: pop
/*      */     //   2370: aload #52
/*      */     //   2372: fload #57
/*      */     //   2374: f2d
/*      */     //   2375: dconst_0
/*      */     //   2376: fload #59
/*      */     //   2378: f2d
/*      */     //   2379: invokevirtual set : (DDD)Lorg/joml/Vector3d;
/*      */     //   2382: pop
/*      */     //   2383: aload_0
/*      */     //   2384: getfield localRotation : Lorg/joml/Quaternionf;
/*      */     //   2387: ifnull -> 2410
/*      */     //   2390: aload_0
/*      */     //   2391: getfield localRotation : Lorg/joml/Quaternionf;
/*      */     //   2394: aload #51
/*      */     //   2396: invokevirtual transform : (Lorg/joml/Vector3d;)Lorg/joml/Vector3d;
/*      */     //   2399: pop
/*      */     //   2400: aload_0
/*      */     //   2401: getfield localRotation : Lorg/joml/Quaternionf;
/*      */     //   2404: aload #52
/*      */     //   2406: invokevirtual transform : (Lorg/joml/Vector3d;)Lorg/joml/Vector3d;
/*      */     //   2409: pop
/*      */     //   2410: iload #26
/*      */     //   2412: ifne -> 2474
/*      */     //   2415: aload #47
/*      */     //   2417: getfield field_1352 : D
/*      */     //   2420: aload #51
/*      */     //   2422: getfield x : D
/*      */     //   2425: dadd
/*      */     //   2426: aload #48
/*      */     //   2428: getfield field_1352 : D
/*      */     //   2431: dmul
/*      */     //   2432: aload #47
/*      */     //   2434: getfield field_1351 : D
/*      */     //   2437: aload #51
/*      */     //   2439: getfield y : D
/*      */     //   2442: dadd
/*      */     //   2443: aload #48
/*      */     //   2445: getfield field_1351 : D
/*      */     //   2448: dmul
/*      */     //   2449: dadd
/*      */     //   2450: aload #47
/*      */     //   2452: getfield field_1350 : D
/*      */     //   2455: aload #51
/*      */     //   2457: getfield z : D
/*      */     //   2460: dadd
/*      */     //   2461: aload #48
/*      */     //   2463: getfield field_1350 : D
/*      */     //   2466: dmul
/*      */     //   2467: dadd
/*      */     //   2468: dload #53
/*      */     //   2470: dcmpg
/*      */     //   2471: ifge -> 2478
/*      */     //   2474: iconst_1
/*      */     //   2475: goto -> 2479
/*      */     //   2478: iconst_0
/*      */     //   2479: istore #61
/*      */     //   2481: iload #26
/*      */     //   2483: ifne -> 2545
/*      */     //   2486: aload #47
/*      */     //   2488: getfield field_1352 : D
/*      */     //   2491: aload #52
/*      */     //   2493: getfield x : D
/*      */     //   2496: dadd
/*      */     //   2497: aload #48
/*      */     //   2499: getfield field_1352 : D
/*      */     //   2502: dmul
/*      */     //   2503: aload #47
/*      */     //   2505: getfield field_1351 : D
/*      */     //   2508: aload #52
/*      */     //   2510: getfield y : D
/*      */     //   2513: dadd
/*      */     //   2514: aload #48
/*      */     //   2516: getfield field_1351 : D
/*      */     //   2519: dmul
/*      */     //   2520: dadd
/*      */     //   2521: aload #47
/*      */     //   2523: getfield field_1350 : D
/*      */     //   2526: aload #51
/*      */     //   2528: getfield z : D
/*      */     //   2531: dadd
/*      */     //   2532: aload #48
/*      */     //   2534: getfield field_1350 : D
/*      */     //   2537: dmul
/*      */     //   2538: dadd
/*      */     //   2539: dload #53
/*      */     //   2541: dcmpg
/*      */     //   2542: ifge -> 2549
/*      */     //   2545: iconst_1
/*      */     //   2546: goto -> 2550
/*      */     //   2549: iconst_0
/*      */     //   2550: istore #62
/*      */     //   2552: iload #61
/*      */     //   2554: ifeq -> 2894
/*      */     //   2557: iload #62
/*      */     //   2559: ifeq -> 2653
/*      */     //   2562: aload #45
/*      */     //   2564: aload #42
/*      */     //   2566: fload #56
/*      */     //   2568: fconst_0
/*      */     //   2569: fload #58
/*      */     //   2571: invokevirtual method_56824 : (Lnet/minecraft/class_4587$class_4665;FFF)Lnet/minecraft/class_4588;
/*      */     //   2574: iload #40
/*      */     //   2576: invokeinterface method_39415 : (I)Lnet/minecraft/class_4588;
/*      */     //   2581: aload #42
/*      */     //   2583: fload #57
/*      */     //   2585: fload #56
/*      */     //   2587: fsub
/*      */     //   2588: fload #60
/*      */     //   2590: fdiv
/*      */     //   2591: fconst_0
/*      */     //   2592: fload #59
/*      */     //   2594: fload #58
/*      */     //   2596: fsub
/*      */     //   2597: fload #60
/*      */     //   2599: fdiv
/*      */     //   2600: invokeinterface method_60831 : (Lnet/minecraft/class_4587$class_4665;FFF)Lnet/minecraft/class_4588;
/*      */     //   2605: pop
/*      */     //   2606: aload #45
/*      */     //   2608: aload #42
/*      */     //   2610: fload #57
/*      */     //   2612: fconst_0
/*      */     //   2613: fload #59
/*      */     //   2615: invokevirtual method_56824 : (Lnet/minecraft/class_4587$class_4665;FFF)Lnet/minecraft/class_4588;
/*      */     //   2618: iload #40
/*      */     //   2620: invokeinterface method_39415 : (I)Lnet/minecraft/class_4588;
/*      */     //   2625: aload #42
/*      */     //   2627: fload #57
/*      */     //   2629: fload #56
/*      */     //   2631: fsub
/*      */     //   2632: fload #60
/*      */     //   2634: fdiv
/*      */     //   2635: fconst_0
/*      */     //   2636: fload #59
/*      */     //   2638: fload #58
/*      */     //   2640: fsub
/*      */     //   2641: fload #60
/*      */     //   2643: fdiv
/*      */     //   2644: invokeinterface method_60831 : (Lnet/minecraft/class_4587$class_4665;FFF)Lnet/minecraft/class_4588;
/*      */     //   2649: pop
/*      */     //   2650: goto -> 3137
/*      */     //   2653: aload #47
/*      */     //   2655: getfield field_1352 : D
/*      */     //   2658: aload #51
/*      */     //   2660: getfield x : D
/*      */     //   2663: dadd
/*      */     //   2664: aload #47
/*      */     //   2666: getfield field_1351 : D
/*      */     //   2669: aload #51
/*      */     //   2671: getfield y : D
/*      */     //   2674: dadd
/*      */     //   2675: aload #47
/*      */     //   2677: getfield field_1350 : D
/*      */     //   2680: aload #51
/*      */     //   2682: getfield z : D
/*      */     //   2685: dadd
/*      */     //   2686: aload #47
/*      */     //   2688: getfield field_1352 : D
/*      */     //   2691: aload #52
/*      */     //   2693: getfield x : D
/*      */     //   2696: dadd
/*      */     //   2697: aload #47
/*      */     //   2699: getfield field_1351 : D
/*      */     //   2702: aload #52
/*      */     //   2704: getfield y : D
/*      */     //   2707: dadd
/*      */     //   2708: aload #47
/*      */     //   2710: getfield field_1350 : D
/*      */     //   2713: aload #52
/*      */     //   2715: getfield z : D
/*      */     //   2718: dadd
/*      */     //   2719: aload #48
/*      */     //   2721: getfield field_1352 : D
/*      */     //   2724: aload #48
/*      */     //   2726: getfield field_1351 : D
/*      */     //   2729: aload #48
/*      */     //   2731: getfield field_1350 : D
/*      */     //   2734: dload #53
/*      */     //   2736: dneg
/*      */     //   2737: aload #50
/*      */     //   2739: invokestatic intersectLineSegmentPlane : (DDDDDDDDDDLorg/joml/Vector3d;)Z
/*      */     //   2742: istore #63
/*      */     //   2744: iload #63
/*      */     //   2746: ifeq -> 2891
/*      */     //   2749: aload #50
/*      */     //   2751: aload #47
/*      */     //   2753: getfield field_1352 : D
/*      */     //   2756: aload #47
/*      */     //   2758: getfield field_1351 : D
/*      */     //   2761: aload #47
/*      */     //   2763: getfield field_1350 : D
/*      */     //   2766: invokevirtual sub : (DDD)Lorg/joml/Vector3d;
/*      */     //   2769: pop
/*      */     //   2770: aload_0
/*      */     //   2771: getfield localRotation : Lorg/joml/Quaternionf;
/*      */     //   2774: ifnull -> 2787
/*      */     //   2777: aload_0
/*      */     //   2778: getfield localRotation : Lorg/joml/Quaternionf;
/*      */     //   2781: aload #50
/*      */     //   2783: invokevirtual transformInverse : (Lorg/joml/Vector3d;)Lorg/joml/Vector3d;
/*      */     //   2786: pop
/*      */     //   2787: aload #50
/*      */     //   2789: getfield x : D
/*      */     //   2792: d2f
/*      */     //   2793: fstore #64
/*      */     //   2795: aload #50
/*      */     //   2797: getfield z : D
/*      */     //   2800: d2f
/*      */     //   2801: fstore #65
/*      */     //   2803: aload #45
/*      */     //   2805: aload #42
/*      */     //   2807: fload #56
/*      */     //   2809: fconst_0
/*      */     //   2810: fload #58
/*      */     //   2812: invokevirtual method_56824 : (Lnet/minecraft/class_4587$class_4665;FFF)Lnet/minecraft/class_4588;
/*      */     //   2815: iload #40
/*      */     //   2817: invokeinterface method_39415 : (I)Lnet/minecraft/class_4588;
/*      */     //   2822: aload #42
/*      */     //   2824: fload #57
/*      */     //   2826: fload #56
/*      */     //   2828: fsub
/*      */     //   2829: fload #60
/*      */     //   2831: fdiv
/*      */     //   2832: fconst_0
/*      */     //   2833: fload #59
/*      */     //   2835: fload #58
/*      */     //   2837: fsub
/*      */     //   2838: fload #60
/*      */     //   2840: fdiv
/*      */     //   2841: invokeinterface method_60831 : (Lnet/minecraft/class_4587$class_4665;FFF)Lnet/minecraft/class_4588;
/*      */     //   2846: pop
/*      */     //   2847: aload #45
/*      */     //   2849: aload #42
/*      */     //   2851: fload #64
/*      */     //   2853: fconst_0
/*      */     //   2854: fload #65
/*      */     //   2856: invokevirtual method_56824 : (Lnet/minecraft/class_4587$class_4665;FFF)Lnet/minecraft/class_4588;
/*      */     //   2859: iload #40
/*      */     //   2861: invokeinterface method_39415 : (I)Lnet/minecraft/class_4588;
/*      */     //   2866: aload #42
/*      */     //   2868: fload #57
/*      */     //   2870: fload #56
/*      */     //   2872: fsub
/*      */     //   2873: fload #60
/*      */     //   2875: fdiv
/*      */     //   2876: fconst_0
/*      */     //   2877: fload #59
/*      */     //   2879: fload #58
/*      */     //   2881: fsub
/*      */     //   2882: fload #60
/*      */     //   2884: fdiv
/*      */     //   2885: invokeinterface method_60831 : (Lnet/minecraft/class_4587$class_4665;FFF)Lnet/minecraft/class_4588;
/*      */     //   2890: pop
/*      */     //   2891: goto -> 3137
/*      */     //   2894: iload #62
/*      */     //   2896: ifeq -> 3137
/*      */     //   2899: aload #47
/*      */     //   2901: getfield field_1352 : D
/*      */     //   2904: aload #51
/*      */     //   2906: getfield x : D
/*      */     //   2909: dadd
/*      */     //   2910: aload #47
/*      */     //   2912: getfield field_1351 : D
/*      */     //   2915: aload #51
/*      */     //   2917: getfield y : D
/*      */     //   2920: dadd
/*      */     //   2921: aload #47
/*      */     //   2923: getfield field_1350 : D
/*      */     //   2926: aload #51
/*      */     //   2928: getfield z : D
/*      */     //   2931: dadd
/*      */     //   2932: aload #47
/*      */     //   2934: getfield field_1352 : D
/*      */     //   2937: aload #52
/*      */     //   2939: getfield x : D
/*      */     //   2942: dadd
/*      */     //   2943: aload #47
/*      */     //   2945: getfield field_1351 : D
/*      */     //   2948: aload #52
/*      */     //   2950: getfield y : D
/*      */     //   2953: dadd
/*      */     //   2954: aload #47
/*      */     //   2956: getfield field_1350 : D
/*      */     //   2959: aload #52
/*      */     //   2961: getfield z : D
/*      */     //   2964: dadd
/*      */     //   2965: aload #48
/*      */     //   2967: getfield field_1352 : D
/*      */     //   2970: aload #48
/*      */     //   2972: getfield field_1351 : D
/*      */     //   2975: aload #48
/*      */     //   2977: getfield field_1350 : D
/*      */     //   2980: dload #53
/*      */     //   2982: dneg
/*      */     //   2983: aload #50
/*      */     //   2985: invokestatic intersectLineSegmentPlane : (DDDDDDDDDDLorg/joml/Vector3d;)Z
/*      */     //   2988: istore #63
/*      */     //   2990: iload #63
/*      */     //   2992: ifeq -> 3137
/*      */     //   2995: aload #50
/*      */     //   2997: aload #47
/*      */     //   2999: getfield field_1352 : D
/*      */     //   3002: aload #47
/*      */     //   3004: getfield field_1351 : D
/*      */     //   3007: aload #47
/*      */     //   3009: getfield field_1350 : D
/*      */     //   3012: invokevirtual sub : (DDD)Lorg/joml/Vector3d;
/*      */     //   3015: pop
/*      */     //   3016: aload_0
/*      */     //   3017: getfield localRotation : Lorg/joml/Quaternionf;
/*      */     //   3020: ifnull -> 3033
/*      */     //   3023: aload_0
/*      */     //   3024: getfield localRotation : Lorg/joml/Quaternionf;
/*      */     //   3027: aload #50
/*      */     //   3029: invokevirtual transformInverse : (Lorg/joml/Vector3d;)Lorg/joml/Vector3d;
/*      */     //   3032: pop
/*      */     //   3033: aload #50
/*      */     //   3035: getfield x : D
/*      */     //   3038: d2f
/*      */     //   3039: fstore #64
/*      */     //   3041: aload #50
/*      */     //   3043: getfield z : D
/*      */     //   3046: d2f
/*      */     //   3047: fstore #65
/*      */     //   3049: aload #45
/*      */     //   3051: aload #42
/*      */     //   3053: fload #64
/*      */     //   3055: fconst_0
/*      */     //   3056: fload #65
/*      */     //   3058: invokevirtual method_56824 : (Lnet/minecraft/class_4587$class_4665;FFF)Lnet/minecraft/class_4588;
/*      */     //   3061: iload #40
/*      */     //   3063: invokeinterface method_39415 : (I)Lnet/minecraft/class_4588;
/*      */     //   3068: aload #42
/*      */     //   3070: fload #57
/*      */     //   3072: fload #56
/*      */     //   3074: fsub
/*      */     //   3075: fload #60
/*      */     //   3077: fdiv
/*      */     //   3078: fconst_0
/*      */     //   3079: fload #59
/*      */     //   3081: fload #58
/*      */     //   3083: fsub
/*      */     //   3084: fload #60
/*      */     //   3086: fdiv
/*      */     //   3087: invokeinterface method_60831 : (Lnet/minecraft/class_4587$class_4665;FFF)Lnet/minecraft/class_4588;
/*      */     //   3092: pop
/*      */     //   3093: aload #45
/*      */     //   3095: aload #42
/*      */     //   3097: fload #57
/*      */     //   3099: fconst_0
/*      */     //   3100: fload #59
/*      */     //   3102: invokevirtual method_56824 : (Lnet/minecraft/class_4587$class_4665;FFF)Lnet/minecraft/class_4588;
/*      */     //   3105: iload #40
/*      */     //   3107: invokeinterface method_39415 : (I)Lnet/minecraft/class_4588;
/*      */     //   3112: aload #42
/*      */     //   3114: fload #57
/*      */     //   3116: fload #56
/*      */     //   3118: fsub
/*      */     //   3119: fload #60
/*      */     //   3121: fdiv
/*      */     //   3122: fconst_0
/*      */     //   3123: fload #59
/*      */     //   3125: fload #58
/*      */     //   3127: fsub
/*      */     //   3128: fload #60
/*      */     //   3130: fdiv
/*      */     //   3131: invokeinterface method_60831 : (Lnet/minecraft/class_4587$class_4665;FFF)Lnet/minecraft/class_4588;
/*      */     //   3136: pop
/*      */     //   3137: iload #26
/*      */     //   3139: ifeq -> 3147
/*      */     //   3142: iload #25
/*      */     //   3144: ifeq -> 3934
/*      */     //   3147: aload_0
/*      */     //   3148: getfield yAxisRotationOnly : Z
/*      */     //   3151: ifne -> 3934
/*      */     //   3154: aload #51
/*      */     //   3156: fload #56
/*      */     //   3158: f2d
/*      */     //   3159: fload #58
/*      */     //   3161: f2d
/*      */     //   3162: dconst_0
/*      */     //   3163: invokevirtual set : (DDD)Lorg/joml/Vector3d;
/*      */     //   3166: pop
/*      */     //   3167: aload #52
/*      */     //   3169: fload #57
/*      */     //   3171: f2d
/*      */     //   3172: fload #59
/*      */     //   3174: f2d
/*      */     //   3175: dconst_0
/*      */     //   3176: invokevirtual set : (DDD)Lorg/joml/Vector3d;
/*      */     //   3179: pop
/*      */     //   3180: aload_0
/*      */     //   3181: getfield localRotation : Lorg/joml/Quaternionf;
/*      */     //   3184: ifnull -> 3207
/*      */     //   3187: aload_0
/*      */     //   3188: getfield localRotation : Lorg/joml/Quaternionf;
/*      */     //   3191: aload #51
/*      */     //   3193: invokevirtual transform : (Lorg/joml/Vector3d;)Lorg/joml/Vector3d;
/*      */     //   3196: pop
/*      */     //   3197: aload_0
/*      */     //   3198: getfield localRotation : Lorg/joml/Quaternionf;
/*      */     //   3201: aload #52
/*      */     //   3203: invokevirtual transform : (Lorg/joml/Vector3d;)Lorg/joml/Vector3d;
/*      */     //   3206: pop
/*      */     //   3207: iload #26
/*      */     //   3209: ifne -> 3271
/*      */     //   3212: aload #47
/*      */     //   3214: getfield field_1352 : D
/*      */     //   3217: aload #51
/*      */     //   3219: getfield x : D
/*      */     //   3222: dadd
/*      */     //   3223: aload #48
/*      */     //   3225: getfield field_1352 : D
/*      */     //   3228: dmul
/*      */     //   3229: aload #47
/*      */     //   3231: getfield field_1351 : D
/*      */     //   3234: aload #51
/*      */     //   3236: getfield y : D
/*      */     //   3239: dadd
/*      */     //   3240: aload #48
/*      */     //   3242: getfield field_1351 : D
/*      */     //   3245: dmul
/*      */     //   3246: dadd
/*      */     //   3247: aload #47
/*      */     //   3249: getfield field_1350 : D
/*      */     //   3252: aload #51
/*      */     //   3254: getfield z : D
/*      */     //   3257: dadd
/*      */     //   3258: aload #48
/*      */     //   3260: getfield field_1350 : D
/*      */     //   3263: dmul
/*      */     //   3264: dadd
/*      */     //   3265: dload #53
/*      */     //   3267: dcmpg
/*      */     //   3268: ifge -> 3275
/*      */     //   3271: iconst_1
/*      */     //   3272: goto -> 3276
/*      */     //   3275: iconst_0
/*      */     //   3276: istore #61
/*      */     //   3278: iload #26
/*      */     //   3280: ifne -> 3342
/*      */     //   3283: aload #47
/*      */     //   3285: getfield field_1352 : D
/*      */     //   3288: aload #52
/*      */     //   3290: getfield x : D
/*      */     //   3293: dadd
/*      */     //   3294: aload #48
/*      */     //   3296: getfield field_1352 : D
/*      */     //   3299: dmul
/*      */     //   3300: aload #47
/*      */     //   3302: getfield field_1351 : D
/*      */     //   3305: aload #52
/*      */     //   3307: getfield y : D
/*      */     //   3310: dadd
/*      */     //   3311: aload #48
/*      */     //   3313: getfield field_1351 : D
/*      */     //   3316: dmul
/*      */     //   3317: dadd
/*      */     //   3318: aload #47
/*      */     //   3320: getfield field_1350 : D
/*      */     //   3323: aload #51
/*      */     //   3325: getfield z : D
/*      */     //   3328: dadd
/*      */     //   3329: aload #48
/*      */     //   3331: getfield field_1350 : D
/*      */     //   3334: dmul
/*      */     //   3335: dadd
/*      */     //   3336: dload #53
/*      */     //   3338: dcmpg
/*      */     //   3339: ifge -> 3346
/*      */     //   3342: iconst_1
/*      */     //   3343: goto -> 3347
/*      */     //   3346: iconst_0
/*      */     //   3347: istore #62
/*      */     //   3349: iload #61
/*      */     //   3351: ifeq -> 3691
/*      */     //   3354: iload #62
/*      */     //   3356: ifeq -> 3450
/*      */     //   3359: aload #45
/*      */     //   3361: aload #42
/*      */     //   3363: fload #56
/*      */     //   3365: fload #58
/*      */     //   3367: fconst_0
/*      */     //   3368: invokevirtual method_56824 : (Lnet/minecraft/class_4587$class_4665;FFF)Lnet/minecraft/class_4588;
/*      */     //   3371: iload #41
/*      */     //   3373: invokeinterface method_39415 : (I)Lnet/minecraft/class_4588;
/*      */     //   3378: aload #42
/*      */     //   3380: fload #57
/*      */     //   3382: fload #56
/*      */     //   3384: fsub
/*      */     //   3385: fload #60
/*      */     //   3387: fdiv
/*      */     //   3388: fload #59
/*      */     //   3390: fload #58
/*      */     //   3392: fsub
/*      */     //   3393: fload #60
/*      */     //   3395: fdiv
/*      */     //   3396: fconst_0
/*      */     //   3397: invokeinterface method_60831 : (Lnet/minecraft/class_4587$class_4665;FFF)Lnet/minecraft/class_4588;
/*      */     //   3402: pop
/*      */     //   3403: aload #45
/*      */     //   3405: aload #42
/*      */     //   3407: fload #57
/*      */     //   3409: fload #59
/*      */     //   3411: fconst_0
/*      */     //   3412: invokevirtual method_56824 : (Lnet/minecraft/class_4587$class_4665;FFF)Lnet/minecraft/class_4588;
/*      */     //   3415: iload #41
/*      */     //   3417: invokeinterface method_39415 : (I)Lnet/minecraft/class_4588;
/*      */     //   3422: aload #42
/*      */     //   3424: fload #57
/*      */     //   3426: fload #56
/*      */     //   3428: fsub
/*      */     //   3429: fload #60
/*      */     //   3431: fdiv
/*      */     //   3432: fload #59
/*      */     //   3434: fload #58
/*      */     //   3436: fsub
/*      */     //   3437: fload #60
/*      */     //   3439: fdiv
/*      */     //   3440: fconst_0
/*      */     //   3441: invokeinterface method_60831 : (Lnet/minecraft/class_4587$class_4665;FFF)Lnet/minecraft/class_4588;
/*      */     //   3446: pop
/*      */     //   3447: goto -> 3934
/*      */     //   3450: aload #47
/*      */     //   3452: getfield field_1352 : D
/*      */     //   3455: aload #51
/*      */     //   3457: getfield x : D
/*      */     //   3460: dadd
/*      */     //   3461: aload #47
/*      */     //   3463: getfield field_1351 : D
/*      */     //   3466: aload #51
/*      */     //   3468: getfield y : D
/*      */     //   3471: dadd
/*      */     //   3472: aload #47
/*      */     //   3474: getfield field_1350 : D
/*      */     //   3477: aload #51
/*      */     //   3479: getfield z : D
/*      */     //   3482: dadd
/*      */     //   3483: aload #47
/*      */     //   3485: getfield field_1352 : D
/*      */     //   3488: aload #52
/*      */     //   3490: getfield x : D
/*      */     //   3493: dadd
/*      */     //   3494: aload #47
/*      */     //   3496: getfield field_1351 : D
/*      */     //   3499: aload #52
/*      */     //   3501: getfield y : D
/*      */     //   3504: dadd
/*      */     //   3505: aload #47
/*      */     //   3507: getfield field_1350 : D
/*      */     //   3510: aload #52
/*      */     //   3512: getfield z : D
/*      */     //   3515: dadd
/*      */     //   3516: aload #48
/*      */     //   3518: getfield field_1352 : D
/*      */     //   3521: aload #48
/*      */     //   3523: getfield field_1351 : D
/*      */     //   3526: aload #48
/*      */     //   3528: getfield field_1350 : D
/*      */     //   3531: dload #53
/*      */     //   3533: dneg
/*      */     //   3534: aload #50
/*      */     //   3536: invokestatic intersectLineSegmentPlane : (DDDDDDDDDDLorg/joml/Vector3d;)Z
/*      */     //   3539: istore #63
/*      */     //   3541: iload #63
/*      */     //   3543: ifeq -> 3688
/*      */     //   3546: aload #50
/*      */     //   3548: aload #47
/*      */     //   3550: getfield field_1352 : D
/*      */     //   3553: aload #47
/*      */     //   3555: getfield field_1351 : D
/*      */     //   3558: aload #47
/*      */     //   3560: getfield field_1350 : D
/*      */     //   3563: invokevirtual sub : (DDD)Lorg/joml/Vector3d;
/*      */     //   3566: pop
/*      */     //   3567: aload_0
/*      */     //   3568: getfield localRotation : Lorg/joml/Quaternionf;
/*      */     //   3571: ifnull -> 3584
/*      */     //   3574: aload_0
/*      */     //   3575: getfield localRotation : Lorg/joml/Quaternionf;
/*      */     //   3578: aload #50
/*      */     //   3580: invokevirtual transformInverse : (Lorg/joml/Vector3d;)Lorg/joml/Vector3d;
/*      */     //   3583: pop
/*      */     //   3584: aload #50
/*      */     //   3586: getfield x : D
/*      */     //   3589: d2f
/*      */     //   3590: fstore #64
/*      */     //   3592: aload #50
/*      */     //   3594: getfield y : D
/*      */     //   3597: d2f
/*      */     //   3598: fstore #65
/*      */     //   3600: aload #45
/*      */     //   3602: aload #42
/*      */     //   3604: fload #56
/*      */     //   3606: fload #58
/*      */     //   3608: fconst_0
/*      */     //   3609: invokevirtual method_56824 : (Lnet/minecraft/class_4587$class_4665;FFF)Lnet/minecraft/class_4588;
/*      */     //   3612: iload #41
/*      */     //   3614: invokeinterface method_39415 : (I)Lnet/minecraft/class_4588;
/*      */     //   3619: aload #42
/*      */     //   3621: fload #57
/*      */     //   3623: fload #56
/*      */     //   3625: fsub
/*      */     //   3626: fload #60
/*      */     //   3628: fdiv
/*      */     //   3629: fload #59
/*      */     //   3631: fload #58
/*      */     //   3633: fsub
/*      */     //   3634: fload #60
/*      */     //   3636: fdiv
/*      */     //   3637: fconst_0
/*      */     //   3638: invokeinterface method_60831 : (Lnet/minecraft/class_4587$class_4665;FFF)Lnet/minecraft/class_4588;
/*      */     //   3643: pop
/*      */     //   3644: aload #45
/*      */     //   3646: aload #42
/*      */     //   3648: fload #64
/*      */     //   3650: fload #65
/*      */     //   3652: fconst_0
/*      */     //   3653: invokevirtual method_56824 : (Lnet/minecraft/class_4587$class_4665;FFF)Lnet/minecraft/class_4588;
/*      */     //   3656: iload #41
/*      */     //   3658: invokeinterface method_39415 : (I)Lnet/minecraft/class_4588;
/*      */     //   3663: aload #42
/*      */     //   3665: fload #57
/*      */     //   3667: fload #56
/*      */     //   3669: fsub
/*      */     //   3670: fload #60
/*      */     //   3672: fdiv
/*      */     //   3673: fload #59
/*      */     //   3675: fload #58
/*      */     //   3677: fsub
/*      */     //   3678: fload #60
/*      */     //   3680: fdiv
/*      */     //   3681: fconst_0
/*      */     //   3682: invokeinterface method_60831 : (Lnet/minecraft/class_4587$class_4665;FFF)Lnet/minecraft/class_4588;
/*      */     //   3687: pop
/*      */     //   3688: goto -> 3934
/*      */     //   3691: iload #62
/*      */     //   3693: ifeq -> 3934
/*      */     //   3696: aload #47
/*      */     //   3698: getfield field_1352 : D
/*      */     //   3701: aload #51
/*      */     //   3703: getfield x : D
/*      */     //   3706: dadd
/*      */     //   3707: aload #47
/*      */     //   3709: getfield field_1351 : D
/*      */     //   3712: aload #51
/*      */     //   3714: getfield y : D
/*      */     //   3717: dadd
/*      */     //   3718: aload #47
/*      */     //   3720: getfield field_1350 : D
/*      */     //   3723: aload #51
/*      */     //   3725: getfield z : D
/*      */     //   3728: dadd
/*      */     //   3729: aload #47
/*      */     //   3731: getfield field_1352 : D
/*      */     //   3734: aload #52
/*      */     //   3736: getfield x : D
/*      */     //   3739: dadd
/*      */     //   3740: aload #47
/*      */     //   3742: getfield field_1351 : D
/*      */     //   3745: aload #52
/*      */     //   3747: getfield y : D
/*      */     //   3750: dadd
/*      */     //   3751: aload #47
/*      */     //   3753: getfield field_1350 : D
/*      */     //   3756: aload #52
/*      */     //   3758: getfield z : D
/*      */     //   3761: dadd
/*      */     //   3762: aload #48
/*      */     //   3764: getfield field_1352 : D
/*      */     //   3767: aload #48
/*      */     //   3769: getfield field_1351 : D
/*      */     //   3772: aload #48
/*      */     //   3774: getfield field_1350 : D
/*      */     //   3777: dload #53
/*      */     //   3779: dneg
/*      */     //   3780: aload #50
/*      */     //   3782: invokestatic intersectLineSegmentPlane : (DDDDDDDDDDLorg/joml/Vector3d;)Z
/*      */     //   3785: istore #63
/*      */     //   3787: iload #63
/*      */     //   3789: ifeq -> 3934
/*      */     //   3792: aload #50
/*      */     //   3794: aload #47
/*      */     //   3796: getfield field_1352 : D
/*      */     //   3799: aload #47
/*      */     //   3801: getfield field_1351 : D
/*      */     //   3804: aload #47
/*      */     //   3806: getfield field_1350 : D
/*      */     //   3809: invokevirtual sub : (DDD)Lorg/joml/Vector3d;
/*      */     //   3812: pop
/*      */     //   3813: aload_0
/*      */     //   3814: getfield localRotation : Lorg/joml/Quaternionf;
/*      */     //   3817: ifnull -> 3830
/*      */     //   3820: aload_0
/*      */     //   3821: getfield localRotation : Lorg/joml/Quaternionf;
/*      */     //   3824: aload #50
/*      */     //   3826: invokevirtual transformInverse : (Lorg/joml/Vector3d;)Lorg/joml/Vector3d;
/*      */     //   3829: pop
/*      */     //   3830: aload #50
/*      */     //   3832: getfield x : D
/*      */     //   3835: d2f
/*      */     //   3836: fstore #64
/*      */     //   3838: aload #50
/*      */     //   3840: getfield y : D
/*      */     //   3843: d2f
/*      */     //   3844: fstore #65
/*      */     //   3846: aload #45
/*      */     //   3848: aload #42
/*      */     //   3850: fload #64
/*      */     //   3852: fload #65
/*      */     //   3854: fconst_0
/*      */     //   3855: invokevirtual method_56824 : (Lnet/minecraft/class_4587$class_4665;FFF)Lnet/minecraft/class_4588;
/*      */     //   3858: iload #41
/*      */     //   3860: invokeinterface method_39415 : (I)Lnet/minecraft/class_4588;
/*      */     //   3865: aload #42
/*      */     //   3867: fload #57
/*      */     //   3869: fload #56
/*      */     //   3871: fsub
/*      */     //   3872: fload #60
/*      */     //   3874: fdiv
/*      */     //   3875: fload #59
/*      */     //   3877: fload #58
/*      */     //   3879: fsub
/*      */     //   3880: fload #60
/*      */     //   3882: fdiv
/*      */     //   3883: fconst_0
/*      */     //   3884: invokeinterface method_60831 : (Lnet/minecraft/class_4587$class_4665;FFF)Lnet/minecraft/class_4588;
/*      */     //   3889: pop
/*      */     //   3890: aload #45
/*      */     //   3892: aload #42
/*      */     //   3894: fload #57
/*      */     //   3896: fload #59
/*      */     //   3898: fconst_0
/*      */     //   3899: invokevirtual method_56824 : (Lnet/minecraft/class_4587$class_4665;FFF)Lnet/minecraft/class_4588;
/*      */     //   3902: iload #41
/*      */     //   3904: invokeinterface method_39415 : (I)Lnet/minecraft/class_4588;
/*      */     //   3909: aload #42
/*      */     //   3911: fload #57
/*      */     //   3913: fload #56
/*      */     //   3915: fsub
/*      */     //   3916: fload #60
/*      */     //   3918: fdiv
/*      */     //   3919: fload #59
/*      */     //   3921: fload #58
/*      */     //   3923: fsub
/*      */     //   3924: fload #60
/*      */     //   3926: fdiv
/*      */     //   3927: fconst_0
/*      */     //   3928: invokeinterface method_60831 : (Lnet/minecraft/class_4587$class_4665;FFF)Lnet/minecraft/class_4588;
/*      */     //   3933: pop
/*      */     //   3934: iinc #55, 1
/*      */     //   3937: goto -> 1397
/*      */     //   3940: getstatic com/moulberry/axiom/core_rendering/AxiomRenderPipelines.GIZMO_LINES : Lcom/moulberry/axiom/core_rendering/AxiomRenderPipeline;
/*      */     //   3943: aload #4
/*      */     //   3945: invokeinterface build : ()Lnet/minecraft/class_9801;
/*      */     //   3950: invokevirtual render : (Lnet/minecraft/class_9801;)V
/*      */     //   3953: aload_0
/*      */     //   3954: getfield enableRotation : Z
/*      */     //   3957: ifeq -> 4386
/*      */     //   3960: iload #26
/*      */     //   3962: ifeq -> 4386
/*      */     //   3965: aload_0
/*      */     //   3966: getfield rotation : Lcom/moulberry/axiom/gizmo/Gizmo$GizmoRotation;
/*      */     //   3969: ifnull -> 4386
/*      */     //   3972: aload_0
/*      */     //   3973: getfield clickedTarget : Lcom/moulberry/axiom/gizmo/GizmoTarget;
/*      */     //   3976: checkcast com/moulberry/axiom/gizmo/GizmoTarget$Rotate
/*      */     //   3979: astore #45
/*      */     //   3981: aload #4
/*      */     //   3983: getstatic net/minecraft/class_293$class_5596.field_27381 : Lnet/minecraft/class_293$class_5596;
/*      */     //   3986: getstatic net/minecraft/class_290.field_1576 : Lnet/minecraft/class_293;
/*      */     //   3989: invokeinterface begin : (Lnet/minecraft/class_293$class_5596;Lnet/minecraft/class_293;)Lnet/minecraft/class_287;
/*      */     //   3994: astore #46
/*      */     //   3996: aload #46
/*      */     //   3998: aload #42
/*      */     //   4000: fconst_0
/*      */     //   4001: fconst_0
/*      */     //   4002: fconst_0
/*      */     //   4003: invokevirtual method_56824 : (Lnet/minecraft/class_4587$class_4665;FFF)Lnet/minecraft/class_4588;
/*      */     //   4006: iconst_0
/*      */     //   4007: invokeinterface method_39415 : (I)Lnet/minecraft/class_4588;
/*      */     //   4012: pop
/*      */     //   4013: ldc_w 6.2831855
/*      */     //   4016: fstore #47
/*      */     //   4018: aload #45
/*      */     //   4020: getfield startAngle : F
/*      */     //   4023: fstore #48
/*      */     //   4025: aload #45
/*      */     //   4027: getfield startAngle : F
/*      */     //   4030: aload_0
/*      */     //   4031: getfield rotation : Lcom/moulberry/axiom/gizmo/Gizmo$GizmoRotation;
/*      */     //   4034: getfield radians : F
/*      */     //   4037: fadd
/*      */     //   4038: fstore #49
/*      */     //   4040: fload #49
/*      */     //   4042: fload #48
/*      */     //   4044: fcmpg
/*      */     //   4045: ifge -> 4060
/*      */     //   4048: fload #48
/*      */     //   4050: fstore #50
/*      */     //   4052: fload #49
/*      */     //   4054: fstore #48
/*      */     //   4056: fload #50
/*      */     //   4058: fstore #49
/*      */     //   4060: bipush #32
/*      */     //   4062: fload #47
/*      */     //   4064: aload_0
/*      */     //   4065: getfield rotationSnapRadians : F
/*      */     //   4068: fdiv
/*      */     //   4069: f2i
/*      */     //   4070: invokestatic max : (II)I
/*      */     //   4073: istore #50
/*      */     //   4075: fload #49
/*      */     //   4077: fload #47
/*      */     //   4079: fdiv
/*      */     //   4080: iload #50
/*      */     //   4082: i2f
/*      */     //   4083: fmul
/*      */     //   4084: invokestatic round : (F)I
/*      */     //   4087: istore #51
/*      */     //   4089: fload #48
/*      */     //   4091: fload #47
/*      */     //   4093: fdiv
/*      */     //   4094: iload #50
/*      */     //   4096: i2f
/*      */     //   4097: fmul
/*      */     //   4098: invokestatic round : (F)I
/*      */     //   4101: istore #52
/*      */     //   4103: iload #52
/*      */     //   4105: iload #51
/*      */     //   4107: if_icmpge -> 4373
/*      */     //   4110: ldc_w 5.0
/*      */     //   4113: fload #5
/*      */     //   4115: fmul
/*      */     //   4116: iload #52
/*      */     //   4118: i2d
/*      */     //   4119: ldc2_w 3.141592653589793
/*      */     //   4122: dmul
/*      */     //   4123: ldc2_w 2.0
/*      */     //   4126: dmul
/*      */     //   4127: iload #50
/*      */     //   4129: i2d
/*      */     //   4130: ddiv
/*      */     //   4131: d2f
/*      */     //   4132: invokestatic method_15374 : (F)F
/*      */     //   4135: fmul
/*      */     //   4136: fstore #53
/*      */     //   4138: ldc_w 5.0
/*      */     //   4141: fload #5
/*      */     //   4143: fmul
/*      */     //   4144: iload #52
/*      */     //   4146: iconst_1
/*      */     //   4147: iadd
/*      */     //   4148: i2d
/*      */     //   4149: ldc2_w 3.141592653589793
/*      */     //   4152: dmul
/*      */     //   4153: ldc2_w 2.0
/*      */     //   4156: dmul
/*      */     //   4157: iload #50
/*      */     //   4159: i2d
/*      */     //   4160: ddiv
/*      */     //   4161: d2f
/*      */     //   4162: invokestatic method_15374 : (F)F
/*      */     //   4165: fmul
/*      */     //   4166: fstore #54
/*      */     //   4168: ldc_w 5.0
/*      */     //   4171: fload #5
/*      */     //   4173: fmul
/*      */     //   4174: iload #52
/*      */     //   4176: i2d
/*      */     //   4177: ldc2_w 3.141592653589793
/*      */     //   4180: dmul
/*      */     //   4181: ldc2_w 2.0
/*      */     //   4184: dmul
/*      */     //   4185: iload #50
/*      */     //   4187: i2d
/*      */     //   4188: ddiv
/*      */     //   4189: d2f
/*      */     //   4190: invokestatic method_15362 : (F)F
/*      */     //   4193: fmul
/*      */     //   4194: fstore #55
/*      */     //   4196: ldc_w 5.0
/*      */     //   4199: fload #5
/*      */     //   4201: fmul
/*      */     //   4202: iload #52
/*      */     //   4204: iconst_1
/*      */     //   4205: iadd
/*      */     //   4206: i2d
/*      */     //   4207: ldc2_w 3.141592653589793
/*      */     //   4210: dmul
/*      */     //   4211: ldc2_w 2.0
/*      */     //   4214: dmul
/*      */     //   4215: iload #50
/*      */     //   4217: i2d
/*      */     //   4218: ddiv
/*      */     //   4219: d2f
/*      */     //   4220: invokestatic method_15362 : (F)F
/*      */     //   4223: fmul
/*      */     //   4224: fstore #56
/*      */     //   4226: iload #23
/*      */     //   4228: ifeq -> 4274
/*      */     //   4231: aload #46
/*      */     //   4233: aload #42
/*      */     //   4235: fconst_0
/*      */     //   4236: fload #55
/*      */     //   4238: fload #53
/*      */     //   4240: invokevirtual method_56824 : (Lnet/minecraft/class_4587$class_4665;FFF)Lnet/minecraft/class_4588;
/*      */     //   4243: iload #39
/*      */     //   4245: invokeinterface method_39415 : (I)Lnet/minecraft/class_4588;
/*      */     //   4250: pop
/*      */     //   4251: aload #46
/*      */     //   4253: aload #42
/*      */     //   4255: fconst_0
/*      */     //   4256: fload #56
/*      */     //   4258: fload #54
/*      */     //   4260: invokevirtual method_56824 : (Lnet/minecraft/class_4587$class_4665;FFF)Lnet/minecraft/class_4588;
/*      */     //   4263: iload #39
/*      */     //   4265: invokeinterface method_39415 : (I)Lnet/minecraft/class_4588;
/*      */     //   4270: pop
/*      */     //   4271: goto -> 4367
/*      */     //   4274: iload #24
/*      */     //   4276: ifeq -> 4322
/*      */     //   4279: aload #46
/*      */     //   4281: aload #42
/*      */     //   4283: fload #53
/*      */     //   4285: fconst_0
/*      */     //   4286: fload #55
/*      */     //   4288: invokevirtual method_56824 : (Lnet/minecraft/class_4587$class_4665;FFF)Lnet/minecraft/class_4588;
/*      */     //   4291: iload #40
/*      */     //   4293: invokeinterface method_39415 : (I)Lnet/minecraft/class_4588;
/*      */     //   4298: pop
/*      */     //   4299: aload #46
/*      */     //   4301: aload #42
/*      */     //   4303: fload #54
/*      */     //   4305: fconst_0
/*      */     //   4306: fload #56
/*      */     //   4308: invokevirtual method_56824 : (Lnet/minecraft/class_4587$class_4665;FFF)Lnet/minecraft/class_4588;
/*      */     //   4311: iload #40
/*      */     //   4313: invokeinterface method_39415 : (I)Lnet/minecraft/class_4588;
/*      */     //   4318: pop
/*      */     //   4319: goto -> 4367
/*      */     //   4322: iload #25
/*      */     //   4324: ifeq -> 4367
/*      */     //   4327: aload #46
/*      */     //   4329: aload #42
/*      */     //   4331: fload #55
/*      */     //   4333: fload #53
/*      */     //   4335: fconst_0
/*      */     //   4336: invokevirtual method_56824 : (Lnet/minecraft/class_4587$class_4665;FFF)Lnet/minecraft/class_4588;
/*      */     //   4339: iload #41
/*      */     //   4341: invokeinterface method_39415 : (I)Lnet/minecraft/class_4588;
/*      */     //   4346: pop
/*      */     //   4347: aload #46
/*      */     //   4349: aload #42
/*      */     //   4351: fload #56
/*      */     //   4353: fload #54
/*      */     //   4355: fconst_0
/*      */     //   4356: invokevirtual method_56824 : (Lnet/minecraft/class_4587$class_4665;FFF)Lnet/minecraft/class_4588;
/*      */     //   4359: iload #41
/*      */     //   4361: invokeinterface method_39415 : (I)Lnet/minecraft/class_4588;
/*      */     //   4366: pop
/*      */     //   4367: iinc #52, 1
/*      */     //   4370: goto -> 4103
/*      */     //   4373: getstatic com/moulberry/axiom/core_rendering/AxiomRenderPipelines.GIZMO_POSITION_COLOR : Lcom/moulberry/axiom/core_rendering/AxiomRenderPipeline;
/*      */     //   4376: aload #4
/*      */     //   4378: invokeinterface build : ()Lnet/minecraft/class_9801;
/*      */     //   4383: invokevirtual render : (Lnet/minecraft/class_9801;)V
/*      */     //   4386: iload #22
/*      */     //   4388: ifne -> 4396
/*      */     //   4391: iload #11
/*      */     //   4393: ifne -> 4856
/*      */     //   4396: aload #4
/*      */     //   4398: getstatic net/minecraft/class_293$class_5596.field_27382 : Lnet/minecraft/class_293$class_5596;
/*      */     //   4401: getstatic net/minecraft/class_290.field_1576 : Lnet/minecraft/class_293;
/*      */     //   4404: invokeinterface begin : (Lnet/minecraft/class_293$class_5596;Lnet/minecraft/class_293;)Lnet/minecraft/class_287;
/*      */     //   4409: astore #45
/*      */     //   4411: aload #45
/*      */     //   4413: aload #42
/*      */     //   4415: fconst_0
/*      */     //   4416: iload #9
/*      */     //   4418: i2f
/*      */     //   4419: fload #7
/*      */     //   4421: fmul
/*      */     //   4422: ldc_w 5.5
/*      */     //   4425: fmul
/*      */     //   4426: iload #10
/*      */     //   4428: i2f
/*      */     //   4429: fload #7
/*      */     //   4431: fmul
/*      */     //   4432: ldc_w 5.5
/*      */     //   4435: fmul
/*      */     //   4436: invokevirtual method_56824 : (Lnet/minecraft/class_4587$class_4665;FFF)Lnet/minecraft/class_4588;
/*      */     //   4439: iload #36
/*      */     //   4441: invokeinterface method_39415 : (I)Lnet/minecraft/class_4588;
/*      */     //   4446: pop
/*      */     //   4447: aload #45
/*      */     //   4449: aload #42
/*      */     //   4451: fconst_0
/*      */     //   4452: iload #9
/*      */     //   4454: i2f
/*      */     //   4455: fload #7
/*      */     //   4457: fmul
/*      */     //   4458: ldc_w 5.5
/*      */     //   4461: fmul
/*      */     //   4462: iload #10
/*      */     //   4464: i2f
/*      */     //   4465: fload #7
/*      */     //   4467: fmul
/*      */     //   4468: ldc_w 8.5
/*      */     //   4471: fmul
/*      */     //   4472: invokevirtual method_56824 : (Lnet/minecraft/class_4587$class_4665;FFF)Lnet/minecraft/class_4588;
/*      */     //   4475: iload #36
/*      */     //   4477: invokeinterface method_39415 : (I)Lnet/minecraft/class_4588;
/*      */     //   4482: pop
/*      */     //   4483: aload #45
/*      */     //   4485: aload #42
/*      */     //   4487: fconst_0
/*      */     //   4488: iload #9
/*      */     //   4490: i2f
/*      */     //   4491: fload #7
/*      */     //   4493: fmul
/*      */     //   4494: ldc_w 8.5
/*      */     //   4497: fmul
/*      */     //   4498: iload #10
/*      */     //   4500: i2f
/*      */     //   4501: fload #7
/*      */     //   4503: fmul
/*      */     //   4504: ldc_w 8.5
/*      */     //   4507: fmul
/*      */     //   4508: invokevirtual method_56824 : (Lnet/minecraft/class_4587$class_4665;FFF)Lnet/minecraft/class_4588;
/*      */     //   4511: iload #36
/*      */     //   4513: invokeinterface method_39415 : (I)Lnet/minecraft/class_4588;
/*      */     //   4518: pop
/*      */     //   4519: aload #45
/*      */     //   4521: aload #42
/*      */     //   4523: fconst_0
/*      */     //   4524: iload #9
/*      */     //   4526: i2f
/*      */     //   4527: fload #7
/*      */     //   4529: fmul
/*      */     //   4530: ldc_w 8.5
/*      */     //   4533: fmul
/*      */     //   4534: iload #10
/*      */     //   4536: i2f
/*      */     //   4537: fload #7
/*      */     //   4539: fmul
/*      */     //   4540: ldc_w 5.5
/*      */     //   4543: fmul
/*      */     //   4544: invokevirtual method_56824 : (Lnet/minecraft/class_4587$class_4665;FFF)Lnet/minecraft/class_4588;
/*      */     //   4547: iload #36
/*      */     //   4549: invokeinterface method_39415 : (I)Lnet/minecraft/class_4588;
/*      */     //   4554: pop
/*      */     //   4555: aload #45
/*      */     //   4557: aload #42
/*      */     //   4559: iload #8
/*      */     //   4561: i2f
/*      */     //   4562: fload #7
/*      */     //   4564: fmul
/*      */     //   4565: ldc_w 5.5
/*      */     //   4568: fmul
/*      */     //   4569: fconst_0
/*      */     //   4570: iload #10
/*      */     //   4572: i2f
/*      */     //   4573: fload #7
/*      */     //   4575: fmul
/*      */     //   4576: ldc_w 5.5
/*      */     //   4579: fmul
/*      */     //   4580: invokevirtual method_56824 : (Lnet/minecraft/class_4587$class_4665;FFF)Lnet/minecraft/class_4588;
/*      */     //   4583: iload #37
/*      */     //   4585: invokeinterface method_39415 : (I)Lnet/minecraft/class_4588;
/*      */     //   4590: pop
/*      */     //   4591: aload #45
/*      */     //   4593: aload #42
/*      */     //   4595: iload #8
/*      */     //   4597: i2f
/*      */     //   4598: fload #7
/*      */     //   4600: fmul
/*      */     //   4601: ldc_w 5.5
/*      */     //   4604: fmul
/*      */     //   4605: fconst_0
/*      */     //   4606: iload #10
/*      */     //   4608: i2f
/*      */     //   4609: fload #7
/*      */     //   4611: fmul
/*      */     //   4612: ldc_w 8.5
/*      */     //   4615: fmul
/*      */     //   4616: invokevirtual method_56824 : (Lnet/minecraft/class_4587$class_4665;FFF)Lnet/minecraft/class_4588;
/*      */     //   4619: iload #37
/*      */     //   4621: invokeinterface method_39415 : (I)Lnet/minecraft/class_4588;
/*      */     //   4626: pop
/*      */     //   4627: aload #45
/*      */     //   4629: aload #42
/*      */     //   4631: iload #8
/*      */     //   4633: i2f
/*      */     //   4634: fload #7
/*      */     //   4636: fmul
/*      */     //   4637: ldc_w 8.5
/*      */     //   4640: fmul
/*      */     //   4641: fconst_0
/*      */     //   4642: iload #10
/*      */     //   4644: i2f
/*      */     //   4645: fload #7
/*      */     //   4647: fmul
/*      */     //   4648: ldc_w 8.5
/*      */     //   4651: fmul
/*      */     //   4652: invokevirtual method_56824 : (Lnet/minecraft/class_4587$class_4665;FFF)Lnet/minecraft/class_4588;
/*      */     //   4655: iload #37
/*      */     //   4657: invokeinterface method_39415 : (I)Lnet/minecraft/class_4588;
/*      */     //   4662: pop
/*      */     //   4663: aload #45
/*      */     //   4665: aload #42
/*      */     //   4667: iload #8
/*      */     //   4669: i2f
/*      */     //   4670: fload #7
/*      */     //   4672: fmul
/*      */     //   4673: ldc_w 8.5
/*      */     //   4676: fmul
/*      */     //   4677: fconst_0
/*      */     //   4678: iload #10
/*      */     //   4680: i2f
/*      */     //   4681: fload #7
/*      */     //   4683: fmul
/*      */     //   4684: ldc_w 5.5
/*      */     //   4687: fmul
/*      */     //   4688: invokevirtual method_56824 : (Lnet/minecraft/class_4587$class_4665;FFF)Lnet/minecraft/class_4588;
/*      */     //   4691: iload #37
/*      */     //   4693: invokeinterface method_39415 : (I)Lnet/minecraft/class_4588;
/*      */     //   4698: pop
/*      */     //   4699: aload #45
/*      */     //   4701: aload #42
/*      */     //   4703: iload #8
/*      */     //   4705: i2f
/*      */     //   4706: fload #7
/*      */     //   4708: fmul
/*      */     //   4709: ldc_w 5.5
/*      */     //   4712: fmul
/*      */     //   4713: iload #9
/*      */     //   4715: i2f
/*      */     //   4716: fload #7
/*      */     //   4718: fmul
/*      */     //   4719: ldc_w 5.5
/*      */     //   4722: fmul
/*      */     //   4723: fconst_0
/*      */     //   4724: invokevirtual method_56824 : (Lnet/minecraft/class_4587$class_4665;FFF)Lnet/minecraft/class_4588;
/*      */     //   4727: iload #38
/*      */     //   4729: invokeinterface method_39415 : (I)Lnet/minecraft/class_4588;
/*      */     //   4734: pop
/*      */     //   4735: aload #45
/*      */     //   4737: aload #42
/*      */     //   4739: iload #8
/*      */     //   4741: i2f
/*      */     //   4742: fload #7
/*      */     //   4744: fmul
/*      */     //   4745: ldc_w 5.5
/*      */     //   4748: fmul
/*      */     //   4749: iload #9
/*      */     //   4751: i2f
/*      */     //   4752: fload #7
/*      */     //   4754: fmul
/*      */     //   4755: ldc_w 8.5
/*      */     //   4758: fmul
/*      */     //   4759: fconst_0
/*      */     //   4760: invokevirtual method_56824 : (Lnet/minecraft/class_4587$class_4665;FFF)Lnet/minecraft/class_4588;
/*      */     //   4763: iload #38
/*      */     //   4765: invokeinterface method_39415 : (I)Lnet/minecraft/class_4588;
/*      */     //   4770: pop
/*      */     //   4771: aload #45
/*      */     //   4773: aload #42
/*      */     //   4775: iload #8
/*      */     //   4777: i2f
/*      */     //   4778: fload #7
/*      */     //   4780: fmul
/*      */     //   4781: ldc_w 8.5
/*      */     //   4784: fmul
/*      */     //   4785: iload #9
/*      */     //   4787: i2f
/*      */     //   4788: fload #7
/*      */     //   4790: fmul
/*      */     //   4791: ldc_w 8.5
/*      */     //   4794: fmul
/*      */     //   4795: fconst_0
/*      */     //   4796: invokevirtual method_56824 : (Lnet/minecraft/class_4587$class_4665;FFF)Lnet/minecraft/class_4588;
/*      */     //   4799: iload #38
/*      */     //   4801: invokeinterface method_39415 : (I)Lnet/minecraft/class_4588;
/*      */     //   4806: pop
/*      */     //   4807: aload #45
/*      */     //   4809: aload #42
/*      */     //   4811: iload #8
/*      */     //   4813: i2f
/*      */     //   4814: fload #7
/*      */     //   4816: fmul
/*      */     //   4817: ldc_w 8.5
/*      */     //   4820: fmul
/*      */     //   4821: iload #9
/*      */     //   4823: i2f
/*      */     //   4824: fload #7
/*      */     //   4826: fmul
/*      */     //   4827: ldc_w 5.5
/*      */     //   4830: fmul
/*      */     //   4831: fconst_0
/*      */     //   4832: invokevirtual method_56824 : (Lnet/minecraft/class_4587$class_4665;FFF)Lnet/minecraft/class_4588;
/*      */     //   4835: iload #38
/*      */     //   4837: invokeinterface method_39415 : (I)Lnet/minecraft/class_4588;
/*      */     //   4842: pop
/*      */     //   4843: getstatic com/moulberry/axiom/core_rendering/AxiomRenderPipelines.GIZMO_POSITION_COLOR : Lcom/moulberry/axiom/core_rendering/AxiomRenderPipeline;
/*      */     //   4846: aload #4
/*      */     //   4848: invokeinterface build : ()Lnet/minecraft/class_9801;
/*      */     //   4853: invokevirtual render : (Lnet/minecraft/class_9801;)V
/*      */     //   4856: aload_0
/*      */     //   4857: getfield clickedTarget : Lcom/moulberry/axiom/gizmo/GizmoTarget;
/*      */     //   4860: instanceof com/moulberry/axiom/gizmo/GizmoTarget$Scale1D
/*      */     //   4863: istore #45
/*      */     //   4865: aload_0
/*      */     //   4866: getfield enableScale : Z
/*      */     //   4869: ifeq -> 5996
/*      */     //   4872: iload #45
/*      */     //   4874: ifne -> 4882
/*      */     //   4877: iload #11
/*      */     //   4879: ifne -> 5996
/*      */     //   4882: aload_0
/*      */     //   4883: getfield clickedTarget : Lcom/moulberry/axiom/gizmo/GizmoTarget;
/*      */     //   4886: astore #47
/*      */     //   4888: aload #47
/*      */     //   4890: instanceof com/moulberry/axiom/gizmo/GizmoTarget$Scale1D
/*      */     //   4893: ifeq -> 5417
/*      */     //   4896: aload #47
/*      */     //   4898: checkcast com/moulberry/axiom/gizmo/GizmoTarget$Scale1D
/*      */     //   4901: astore #46
/*      */     //   4903: aload_0
/*      */     //   4904: getfield scale : Lcom/moulberry/axiom/gizmo/Gizmo$GizmoScale;
/*      */     //   4907: ifnull -> 5417
/*      */     //   4910: aload #4
/*      */     //   4912: getstatic net/minecraft/class_293$class_5596.field_27377 : Lnet/minecraft/class_293$class_5596;
/*      */     //   4915: getstatic net/minecraft/class_290.field_29337 : Lnet/minecraft/class_293;
/*      */     //   4918: invokeinterface begin : (Lnet/minecraft/class_293$class_5596;Lnet/minecraft/class_293;)Lnet/minecraft/class_287;
/*      */     //   4923: astore #47
/*      */     //   4925: ldc_w 3.0
/*      */     //   4928: invokestatic lineWidth : (F)V
/*      */     //   4931: fload #6
/*      */     //   4933: fload #43
/*      */     //   4935: fadd
/*      */     //   4936: fload #6
/*      */     //   4938: ldc_w 5.0
/*      */     //   4941: fdiv
/*      */     //   4942: fadd
/*      */     //   4943: aload_0
/*      */     //   4944: getfield scale : Lcom/moulberry/axiom/gizmo/Gizmo$GizmoScale;
/*      */     //   4947: getfield scale : F
/*      */     //   4950: fmul
/*      */     //   4951: fload #7
/*      */     //   4953: fsub
/*      */     //   4954: fstore #48
/*      */     //   4956: iload_3
/*      */     //   4957: ifeq -> 5161
/*      */     //   4960: aload #47
/*      */     //   4962: aload #42
/*      */     //   4964: iload #8
/*      */     //   4966: i2f
/*      */     //   4967: fload #7
/*      */     //   4969: fmul
/*      */     //   4970: fconst_0
/*      */     //   4971: fconst_0
/*      */     //   4972: invokevirtual method_56824 : (Lnet/minecraft/class_4587$class_4665;FFF)Lnet/minecraft/class_4588;
/*      */     //   4975: iload #33
/*      */     //   4977: invokeinterface method_39415 : (I)Lnet/minecraft/class_4588;
/*      */     //   4982: aload #42
/*      */     //   4984: fconst_1
/*      */     //   4985: fconst_0
/*      */     //   4986: fconst_0
/*      */     //   4987: invokeinterface method_60831 : (Lnet/minecraft/class_4587$class_4665;FFF)Lnet/minecraft/class_4588;
/*      */     //   4992: pop
/*      */     //   4993: aload #47
/*      */     //   4995: aload #42
/*      */     //   4997: iload #8
/*      */     //   4999: i2f
/*      */     //   5000: fload #48
/*      */     //   5002: fmul
/*      */     //   5003: fconst_0
/*      */     //   5004: fconst_0
/*      */     //   5005: invokevirtual method_56824 : (Lnet/minecraft/class_4587$class_4665;FFF)Lnet/minecraft/class_4588;
/*      */     //   5008: iload #33
/*      */     //   5010: invokeinterface method_39415 : (I)Lnet/minecraft/class_4588;
/*      */     //   5015: aload #42
/*      */     //   5017: fconst_1
/*      */     //   5018: fconst_0
/*      */     //   5019: fconst_0
/*      */     //   5020: invokeinterface method_60831 : (Lnet/minecraft/class_4587$class_4665;FFF)Lnet/minecraft/class_4588;
/*      */     //   5025: pop
/*      */     //   5026: aload #47
/*      */     //   5028: aload #42
/*      */     //   5030: fconst_0
/*      */     //   5031: iload #9
/*      */     //   5033: i2f
/*      */     //   5034: fload #7
/*      */     //   5036: fmul
/*      */     //   5037: fconst_0
/*      */     //   5038: invokevirtual method_56824 : (Lnet/minecraft/class_4587$class_4665;FFF)Lnet/minecraft/class_4588;
/*      */     //   5041: iload #34
/*      */     //   5043: invokeinterface method_39415 : (I)Lnet/minecraft/class_4588;
/*      */     //   5048: aload #42
/*      */     //   5050: fconst_0
/*      */     //   5051: fconst_1
/*      */     //   5052: fconst_0
/*      */     //   5053: invokeinterface method_60831 : (Lnet/minecraft/class_4587$class_4665;FFF)Lnet/minecraft/class_4588;
/*      */     //   5058: pop
/*      */     //   5059: aload #47
/*      */     //   5061: aload #42
/*      */     //   5063: fconst_0
/*      */     //   5064: iload #9
/*      */     //   5066: i2f
/*      */     //   5067: fload #48
/*      */     //   5069: fmul
/*      */     //   5070: fconst_0
/*      */     //   5071: invokevirtual method_56824 : (Lnet/minecraft/class_4587$class_4665;FFF)Lnet/minecraft/class_4588;
/*      */     //   5074: iload #34
/*      */     //   5076: invokeinterface method_39415 : (I)Lnet/minecraft/class_4588;
/*      */     //   5081: aload #42
/*      */     //   5083: fconst_0
/*      */     //   5084: fconst_1
/*      */     //   5085: fconst_0
/*      */     //   5086: invokeinterface method_60831 : (Lnet/minecraft/class_4587$class_4665;FFF)Lnet/minecraft/class_4588;
/*      */     //   5091: pop
/*      */     //   5092: aload #47
/*      */     //   5094: aload #42
/*      */     //   5096: fconst_0
/*      */     //   5097: fconst_0
/*      */     //   5098: iload #10
/*      */     //   5100: i2f
/*      */     //   5101: fload #7
/*      */     //   5103: fmul
/*      */     //   5104: invokevirtual method_56824 : (Lnet/minecraft/class_4587$class_4665;FFF)Lnet/minecraft/class_4588;
/*      */     //   5107: iload #35
/*      */     //   5109: invokeinterface method_39415 : (I)Lnet/minecraft/class_4588;
/*      */     //   5114: aload #42
/*      */     //   5116: fconst_0
/*      */     //   5117: fconst_0
/*      */     //   5118: fconst_1
/*      */     //   5119: invokeinterface method_60831 : (Lnet/minecraft/class_4587$class_4665;FFF)Lnet/minecraft/class_4588;
/*      */     //   5124: pop
/*      */     //   5125: aload #47
/*      */     //   5127: aload #42
/*      */     //   5129: fconst_0
/*      */     //   5130: fconst_0
/*      */     //   5131: iload #10
/*      */     //   5133: i2f
/*      */     //   5134: fload #48
/*      */     //   5136: fmul
/*      */     //   5137: invokevirtual method_56824 : (Lnet/minecraft/class_4587$class_4665;FFF)Lnet/minecraft/class_4588;
/*      */     //   5140: iload #35
/*      */     //   5142: invokeinterface method_39415 : (I)Lnet/minecraft/class_4588;
/*      */     //   5147: aload #42
/*      */     //   5149: fconst_0
/*      */     //   5150: fconst_0
/*      */     //   5151: fconst_1
/*      */     //   5152: invokeinterface method_60831 : (Lnet/minecraft/class_4587$class_4665;FFF)Lnet/minecraft/class_4588;
/*      */     //   5157: pop
/*      */     //   5158: goto -> 5404
/*      */     //   5161: getstatic com/moulberry/axiom/gizmo/Gizmo$1.$SwitchMap$net$minecraft$core$Direction$Axis : [I
/*      */     //   5164: aload #46
/*      */     //   5166: getfield clickedAxis : Lnet/minecraft/class_2350$class_2351;
/*      */     //   5169: invokevirtual ordinal : ()I
/*      */     //   5172: iaload
/*      */     //   5173: tableswitch default -> 5404, 1 -> 5200, 2 -> 5269, 3 -> 5338
/*      */     //   5200: aload #47
/*      */     //   5202: aload #42
/*      */     //   5204: iload #8
/*      */     //   5206: i2f
/*      */     //   5207: fload #7
/*      */     //   5209: fmul
/*      */     //   5210: fconst_0
/*      */     //   5211: fconst_0
/*      */     //   5212: invokevirtual method_56824 : (Lnet/minecraft/class_4587$class_4665;FFF)Lnet/minecraft/class_4588;
/*      */     //   5215: iload #33
/*      */     //   5217: invokeinterface method_39415 : (I)Lnet/minecraft/class_4588;
/*      */     //   5222: aload #42
/*      */     //   5224: fconst_1
/*      */     //   5225: fconst_0
/*      */     //   5226: fconst_0
/*      */     //   5227: invokeinterface method_60831 : (Lnet/minecraft/class_4587$class_4665;FFF)Lnet/minecraft/class_4588;
/*      */     //   5232: pop
/*      */     //   5233: aload #47
/*      */     //   5235: aload #42
/*      */     //   5237: iload #8
/*      */     //   5239: i2f
/*      */     //   5240: fload #48
/*      */     //   5242: fmul
/*      */     //   5243: fconst_0
/*      */     //   5244: fconst_0
/*      */     //   5245: invokevirtual method_56824 : (Lnet/minecraft/class_4587$class_4665;FFF)Lnet/minecraft/class_4588;
/*      */     //   5248: iload #33
/*      */     //   5250: invokeinterface method_39415 : (I)Lnet/minecraft/class_4588;
/*      */     //   5255: aload #42
/*      */     //   5257: fconst_1
/*      */     //   5258: fconst_0
/*      */     //   5259: fconst_0
/*      */     //   5260: invokeinterface method_60831 : (Lnet/minecraft/class_4587$class_4665;FFF)Lnet/minecraft/class_4588;
/*      */     //   5265: pop
/*      */     //   5266: goto -> 5404
/*      */     //   5269: aload #47
/*      */     //   5271: aload #42
/*      */     //   5273: fconst_0
/*      */     //   5274: iload #9
/*      */     //   5276: i2f
/*      */     //   5277: fload #7
/*      */     //   5279: fmul
/*      */     //   5280: fconst_0
/*      */     //   5281: invokevirtual method_56824 : (Lnet/minecraft/class_4587$class_4665;FFF)Lnet/minecraft/class_4588;
/*      */     //   5284: iload #34
/*      */     //   5286: invokeinterface method_39415 : (I)Lnet/minecraft/class_4588;
/*      */     //   5291: aload #42
/*      */     //   5293: fconst_0
/*      */     //   5294: fconst_1
/*      */     //   5295: fconst_0
/*      */     //   5296: invokeinterface method_60831 : (Lnet/minecraft/class_4587$class_4665;FFF)Lnet/minecraft/class_4588;
/*      */     //   5301: pop
/*      */     //   5302: aload #47
/*      */     //   5304: aload #42
/*      */     //   5306: fconst_0
/*      */     //   5307: iload #9
/*      */     //   5309: i2f
/*      */     //   5310: fload #48
/*      */     //   5312: fmul
/*      */     //   5313: fconst_0
/*      */     //   5314: invokevirtual method_56824 : (Lnet/minecraft/class_4587$class_4665;FFF)Lnet/minecraft/class_4588;
/*      */     //   5317: iload #34
/*      */     //   5319: invokeinterface method_39415 : (I)Lnet/minecraft/class_4588;
/*      */     //   5324: aload #42
/*      */     //   5326: fconst_0
/*      */     //   5327: fconst_1
/*      */     //   5328: fconst_0
/*      */     //   5329: invokeinterface method_60831 : (Lnet/minecraft/class_4587$class_4665;FFF)Lnet/minecraft/class_4588;
/*      */     //   5334: pop
/*      */     //   5335: goto -> 5404
/*      */     //   5338: aload #47
/*      */     //   5340: aload #42
/*      */     //   5342: fconst_0
/*      */     //   5343: fconst_0
/*      */     //   5344: iload #10
/*      */     //   5346: i2f
/*      */     //   5347: fload #7
/*      */     //   5349: fmul
/*      */     //   5350: invokevirtual method_56824 : (Lnet/minecraft/class_4587$class_4665;FFF)Lnet/minecraft/class_4588;
/*      */     //   5353: iload #35
/*      */     //   5355: invokeinterface method_39415 : (I)Lnet/minecraft/class_4588;
/*      */     //   5360: aload #42
/*      */     //   5362: fconst_0
/*      */     //   5363: fconst_0
/*      */     //   5364: fconst_1
/*      */     //   5365: invokeinterface method_60831 : (Lnet/minecraft/class_4587$class_4665;FFF)Lnet/minecraft/class_4588;
/*      */     //   5370: pop
/*      */     //   5371: aload #47
/*      */     //   5373: aload #42
/*      */     //   5375: fconst_0
/*      */     //   5376: fconst_0
/*      */     //   5377: iload #10
/*      */     //   5379: i2f
/*      */     //   5380: fload #48
/*      */     //   5382: fmul
/*      */     //   5383: invokevirtual method_56824 : (Lnet/minecraft/class_4587$class_4665;FFF)Lnet/minecraft/class_4588;
/*      */     //   5386: iload #35
/*      */     //   5388: invokeinterface method_39415 : (I)Lnet/minecraft/class_4588;
/*      */     //   5393: aload #42
/*      */     //   5395: fconst_0
/*      */     //   5396: fconst_0
/*      */     //   5397: fconst_1
/*      */     //   5398: invokeinterface method_60831 : (Lnet/minecraft/class_4587$class_4665;FFF)Lnet/minecraft/class_4588;
/*      */     //   5403: pop
/*      */     //   5404: getstatic com/moulberry/axiom/core_rendering/AxiomRenderPipelines.GIZMO_LINES : Lcom/moulberry/axiom/core_rendering/AxiomRenderPipeline;
/*      */     //   5407: aload #4
/*      */     //   5409: invokeinterface build : ()Lnet/minecraft/class_9801;
/*      */     //   5414: invokevirtual render : (Lnet/minecraft/class_9801;)V
/*      */     //   5417: aload #4
/*      */     //   5419: getstatic net/minecraft/class_293$class_5596.field_27379 : Lnet/minecraft/class_293$class_5596;
/*      */     //   5422: getstatic net/minecraft/class_290.field_1576 : Lnet/minecraft/class_293;
/*      */     //   5425: invokeinterface begin : (Lnet/minecraft/class_293$class_5596;Lnet/minecraft/class_293;)Lnet/minecraft/class_287;
/*      */     //   5430: astore #46
/*      */     //   5432: aload_0
/*      */     //   5433: getfield clickedTarget : Lcom/moulberry/axiom/gizmo/GizmoTarget;
/*      */     //   5436: astore #48
/*      */     //   5438: aload #48
/*      */     //   5440: instanceof com/moulberry/axiom/gizmo/GizmoTarget$Scale1D
/*      */     //   5443: ifeq -> 5709
/*      */     //   5446: aload #48
/*      */     //   5448: checkcast com/moulberry/axiom/gizmo/GizmoTarget$Scale1D
/*      */     //   5451: astore #47
/*      */     //   5453: aload_0
/*      */     //   5454: getfield scale : Lcom/moulberry/axiom/gizmo/Gizmo$GizmoScale;
/*      */     //   5457: ifnull -> 5709
/*      */     //   5460: iload_3
/*      */     //   5461: ifne -> 5475
/*      */     //   5464: aload #47
/*      */     //   5466: getfield clickedAxis : Lnet/minecraft/class_2350$class_2351;
/*      */     //   5469: getstatic net/minecraft/class_2350$class_2351.field_11048 : Lnet/minecraft/class_2350$class_2351;
/*      */     //   5472: if_acmpne -> 5479
/*      */     //   5475: iconst_1
/*      */     //   5476: goto -> 5480
/*      */     //   5479: iconst_0
/*      */     //   5480: istore #48
/*      */     //   5482: iload_3
/*      */     //   5483: ifne -> 5497
/*      */     //   5486: aload #47
/*      */     //   5488: getfield clickedAxis : Lnet/minecraft/class_2350$class_2351;
/*      */     //   5491: getstatic net/minecraft/class_2350$class_2351.field_11052 : Lnet/minecraft/class_2350$class_2351;
/*      */     //   5494: if_acmpne -> 5501
/*      */     //   5497: iconst_1
/*      */     //   5498: goto -> 5502
/*      */     //   5501: iconst_0
/*      */     //   5502: istore #49
/*      */     //   5504: iload_3
/*      */     //   5505: ifne -> 5519
/*      */     //   5508: aload #47
/*      */     //   5510: getfield clickedAxis : Lnet/minecraft/class_2350$class_2351;
/*      */     //   5513: getstatic net/minecraft/class_2350$class_2351.field_11051 : Lnet/minecraft/class_2350$class_2351;
/*      */     //   5516: if_acmpne -> 5523
/*      */     //   5519: iconst_1
/*      */     //   5520: goto -> 5524
/*      */     //   5523: iconst_0
/*      */     //   5524: istore #50
/*      */     //   5526: iload #48
/*      */     //   5528: ifeq -> 5586
/*      */     //   5531: aload_1
/*      */     //   5532: invokevirtual method_22903 : ()V
/*      */     //   5535: aload_1
/*      */     //   5536: iload #8
/*      */     //   5538: i2f
/*      */     //   5539: fload #6
/*      */     //   5541: fload #43
/*      */     //   5543: fadd
/*      */     //   5544: fload #6
/*      */     //   5546: ldc_w 5.0
/*      */     //   5549: fdiv
/*      */     //   5550: fadd
/*      */     //   5551: fmul
/*      */     //   5552: aload_0
/*      */     //   5553: getfield scale : Lcom/moulberry/axiom/gizmo/Gizmo$GizmoScale;
/*      */     //   5556: getfield scale : F
/*      */     //   5559: fmul
/*      */     //   5560: fconst_0
/*      */     //   5561: fconst_0
/*      */     //   5562: invokevirtual method_46416 : (FFF)V
/*      */     //   5565: aload #46
/*      */     //   5567: aload_1
/*      */     //   5568: invokevirtual method_23760 : ()Lnet/minecraft/class_4587$class_4665;
/*      */     //   5571: invokevirtual method_23761 : ()Lorg/joml/Matrix4f;
/*      */     //   5574: fload #7
/*      */     //   5576: ldc_w -65536
/*      */     //   5579: invokestatic drawBox : (Lnet/minecraft/class_287;Lorg/joml/Matrix4f;FI)V
/*      */     //   5582: aload_1
/*      */     //   5583: invokevirtual method_22909 : ()V
/*      */     //   5586: iload #49
/*      */     //   5588: ifeq -> 5646
/*      */     //   5591: aload_1
/*      */     //   5592: invokevirtual method_22903 : ()V
/*      */     //   5595: aload_1
/*      */     //   5596: fconst_0
/*      */     //   5597: iload #9
/*      */     //   5599: i2f
/*      */     //   5600: fload #6
/*      */     //   5602: fload #43
/*      */     //   5604: fadd
/*      */     //   5605: fload #6
/*      */     //   5607: ldc_w 5.0
/*      */     //   5610: fdiv
/*      */     //   5611: fadd
/*      */     //   5612: fmul
/*      */     //   5613: aload_0
/*      */     //   5614: getfield scale : Lcom/moulberry/axiom/gizmo/Gizmo$GizmoScale;
/*      */     //   5617: getfield scale : F
/*      */     //   5620: fmul
/*      */     //   5621: fconst_0
/*      */     //   5622: invokevirtual method_46416 : (FFF)V
/*      */     //   5625: aload #46
/*      */     //   5627: aload_1
/*      */     //   5628: invokevirtual method_23760 : ()Lnet/minecraft/class_4587$class_4665;
/*      */     //   5631: invokevirtual method_23761 : ()Lorg/joml/Matrix4f;
/*      */     //   5634: fload #7
/*      */     //   5636: ldc_w -16711936
/*      */     //   5639: invokestatic drawBox : (Lnet/minecraft/class_287;Lorg/joml/Matrix4f;FI)V
/*      */     //   5642: aload_1
/*      */     //   5643: invokevirtual method_22909 : ()V
/*      */     //   5646: iload #50
/*      */     //   5648: ifeq -> 5706
/*      */     //   5651: aload_1
/*      */     //   5652: invokevirtual method_22903 : ()V
/*      */     //   5655: aload_1
/*      */     //   5656: fconst_0
/*      */     //   5657: fconst_0
/*      */     //   5658: iload #10
/*      */     //   5660: i2f
/*      */     //   5661: fload #6
/*      */     //   5663: fload #43
/*      */     //   5665: fadd
/*      */     //   5666: fload #6
/*      */     //   5668: ldc_w 5.0
/*      */     //   5671: fdiv
/*      */     //   5672: fadd
/*      */     //   5673: fmul
/*      */     //   5674: aload_0
/*      */     //   5675: getfield scale : Lcom/moulberry/axiom/gizmo/Gizmo$GizmoScale;
/*      */     //   5678: getfield scale : F
/*      */     //   5681: fmul
/*      */     //   5682: invokevirtual method_46416 : (FFF)V
/*      */     //   5685: aload #46
/*      */     //   5687: aload_1
/*      */     //   5688: invokevirtual method_23760 : ()Lnet/minecraft/class_4587$class_4665;
/*      */     //   5691: invokevirtual method_23761 : ()Lorg/joml/Matrix4f;
/*      */     //   5694: fload #7
/*      */     //   5696: ldc_w -16776961
/*      */     //   5699: invokestatic drawBox : (Lnet/minecraft/class_287;Lorg/joml/Matrix4f;FI)V
/*      */     //   5702: aload_1
/*      */     //   5703: invokevirtual method_22909 : ()V
/*      */     //   5706: goto -> 5976
/*      */     //   5709: aload_0
/*      */     //   5710: getfield hoveredTarget : Lcom/moulberry/axiom/gizmo/GizmoTarget;
/*      */     //   5713: astore #50
/*      */     //   5715: aload #50
/*      */     //   5717: instanceof com/moulberry/axiom/gizmo/GizmoTarget$Scale1D
/*      */     //   5720: ifeq -> 5747
/*      */     //   5723: aload #50
/*      */     //   5725: checkcast com/moulberry/axiom/gizmo/GizmoTarget$Scale1D
/*      */     //   5728: astore #49
/*      */     //   5730: aload #49
/*      */     //   5732: getfield clickedAxis : Lnet/minecraft/class_2350$class_2351;
/*      */     //   5735: getstatic net/minecraft/class_2350$class_2351.field_11048 : Lnet/minecraft/class_2350$class_2351;
/*      */     //   5738: if_acmpne -> 5747
/*      */     //   5741: ldc_w -65536
/*      */     //   5744: goto -> 5750
/*      */     //   5747: ldc_w -2130771968
/*      */     //   5750: istore #48
/*      */     //   5752: aload_0
/*      */     //   5753: getfield hoveredTarget : Lcom/moulberry/axiom/gizmo/GizmoTarget;
/*      */     //   5756: astore #51
/*      */     //   5758: aload #51
/*      */     //   5760: instanceof com/moulberry/axiom/gizmo/GizmoTarget$Scale1D
/*      */     //   5763: ifeq -> 5790
/*      */     //   5766: aload #51
/*      */     //   5768: checkcast com/moulberry/axiom/gizmo/GizmoTarget$Scale1D
/*      */     //   5771: astore #50
/*      */     //   5773: aload #50
/*      */     //   5775: getfield clickedAxis : Lnet/minecraft/class_2350$class_2351;
/*      */     //   5778: getstatic net/minecraft/class_2350$class_2351.field_11052 : Lnet/minecraft/class_2350$class_2351;
/*      */     //   5781: if_acmpne -> 5790
/*      */     //   5784: ldc_w -16711936
/*      */     //   5787: goto -> 5793
/*      */     //   5790: ldc_w -2147418368
/*      */     //   5793: istore #49
/*      */     //   5795: aload_0
/*      */     //   5796: getfield hoveredTarget : Lcom/moulberry/axiom/gizmo/GizmoTarget;
/*      */     //   5799: astore #52
/*      */     //   5801: aload #52
/*      */     //   5803: instanceof com/moulberry/axiom/gizmo/GizmoTarget$Scale1D
/*      */     //   5806: ifeq -> 5833
/*      */     //   5809: aload #52
/*      */     //   5811: checkcast com/moulberry/axiom/gizmo/GizmoTarget$Scale1D
/*      */     //   5814: astore #51
/*      */     //   5816: aload #51
/*      */     //   5818: getfield clickedAxis : Lnet/minecraft/class_2350$class_2351;
/*      */     //   5821: getstatic net/minecraft/class_2350$class_2351.field_11051 : Lnet/minecraft/class_2350$class_2351;
/*      */     //   5824: if_acmpne -> 5833
/*      */     //   5827: ldc_w -16776961
/*      */     //   5830: goto -> 5836
/*      */     //   5833: ldc_w -2147483393
/*      */     //   5836: istore #50
/*      */     //   5838: aload_1
/*      */     //   5839: invokevirtual method_22903 : ()V
/*      */     //   5842: aload_1
/*      */     //   5843: iload #8
/*      */     //   5845: i2f
/*      */     //   5846: fload #6
/*      */     //   5848: fload #43
/*      */     //   5850: fadd
/*      */     //   5851: fload #6
/*      */     //   5853: ldc_w 5.0
/*      */     //   5856: fdiv
/*      */     //   5857: fadd
/*      */     //   5858: fmul
/*      */     //   5859: fconst_0
/*      */     //   5860: fconst_0
/*      */     //   5861: invokevirtual method_46416 : (FFF)V
/*      */     //   5864: aload #46
/*      */     //   5866: aload_1
/*      */     //   5867: invokevirtual method_23760 : ()Lnet/minecraft/class_4587$class_4665;
/*      */     //   5870: invokevirtual method_23761 : ()Lorg/joml/Matrix4f;
/*      */     //   5873: fload #7
/*      */     //   5875: iload #48
/*      */     //   5877: invokestatic drawBox : (Lnet/minecraft/class_287;Lorg/joml/Matrix4f;FI)V
/*      */     //   5880: aload_1
/*      */     //   5881: invokevirtual method_22909 : ()V
/*      */     //   5884: aload_1
/*      */     //   5885: invokevirtual method_22903 : ()V
/*      */     //   5888: aload_1
/*      */     //   5889: fconst_0
/*      */     //   5890: iload #9
/*      */     //   5892: i2f
/*      */     //   5893: fload #6
/*      */     //   5895: fload #43
/*      */     //   5897: fadd
/*      */     //   5898: fload #6
/*      */     //   5900: ldc_w 5.0
/*      */     //   5903: fdiv
/*      */     //   5904: fadd
/*      */     //   5905: fmul
/*      */     //   5906: fconst_0
/*      */     //   5907: invokevirtual method_46416 : (FFF)V
/*      */     //   5910: aload #46
/*      */     //   5912: aload_1
/*      */     //   5913: invokevirtual method_23760 : ()Lnet/minecraft/class_4587$class_4665;
/*      */     //   5916: invokevirtual method_23761 : ()Lorg/joml/Matrix4f;
/*      */     //   5919: fload #7
/*      */     //   5921: iload #49
/*      */     //   5923: invokestatic drawBox : (Lnet/minecraft/class_287;Lorg/joml/Matrix4f;FI)V
/*      */     //   5926: aload_1
/*      */     //   5927: invokevirtual method_22909 : ()V
/*      */     //   5930: aload_1
/*      */     //   5931: invokevirtual method_22903 : ()V
/*      */     //   5934: aload_1
/*      */     //   5935: fconst_0
/*      */     //   5936: fconst_0
/*      */     //   5937: iload #10
/*      */     //   5939: i2f
/*      */     //   5940: fload #6
/*      */     //   5942: fload #43
/*      */     //   5944: fadd
/*      */     //   5945: fload #6
/*      */     //   5947: ldc_w 5.0
/*      */     //   5950: fdiv
/*      */     //   5951: fadd
/*      */     //   5952: fmul
/*      */     //   5953: invokevirtual method_46416 : (FFF)V
/*      */     //   5956: aload #46
/*      */     //   5958: aload_1
/*      */     //   5959: invokevirtual method_23760 : ()Lnet/minecraft/class_4587$class_4665;
/*      */     //   5962: invokevirtual method_23761 : ()Lorg/joml/Matrix4f;
/*      */     //   5965: fload #7
/*      */     //   5967: iload #50
/*      */     //   5969: invokestatic drawBox : (Lnet/minecraft/class_287;Lorg/joml/Matrix4f;FI)V
/*      */     //   5972: aload_1
/*      */     //   5973: invokevirtual method_22909 : ()V
/*      */     //   5976: aload #46
/*      */     //   5978: invokevirtual method_60794 : ()Lnet/minecraft/class_9801;
/*      */     //   5981: astore #47
/*      */     //   5983: aload #47
/*      */     //   5985: ifnull -> 5996
/*      */     //   5988: getstatic com/moulberry/axiom/core_rendering/AxiomRenderPipelines.GIZMO_POSITION_COLOR_WITH_BLENDING : Lcom/moulberry/axiom/core_rendering/AxiomRenderPipeline;
/*      */     //   5991: aload #47
/*      */     //   5993: invokevirtual render : (Lnet/minecraft/class_9801;)V
/*      */     //   5996: aload #4
/*      */     //   5998: getstatic net/minecraft/class_293$class_5596.field_27379 : Lnet/minecraft/class_293$class_5596;
/*      */     //   6001: getstatic net/minecraft/class_290.field_1576 : Lnet/minecraft/class_293;
/*      */     //   6004: invokeinterface begin : (Lnet/minecraft/class_293$class_5596;Lnet/minecraft/class_293;)Lnet/minecraft/class_287;
/*      */     //   6009: astore #8
/*      */     //   6011: aload #8
/*      */     //   6013: aload_1
/*      */     //   6014: invokevirtual method_23760 : ()Lnet/minecraft/class_4587$class_4665;
/*      */     //   6017: invokevirtual method_23761 : ()Lorg/joml/Matrix4f;
/*      */     //   6020: fload #7
/*      */     //   6022: aload_0
/*      */     //   6023: getfield hoveredTarget : Lcom/moulberry/axiom/gizmo/GizmoTarget;
/*      */     //   6026: instanceof com/moulberry/axiom/gizmo/GizmoTarget$Move3D
/*      */     //   6029: ifeq -> 6043
/*      */     //   6032: ldc_w -16777216
/*      */     //   6035: aload_0
/*      */     //   6036: getfield centerColour : I
/*      */     //   6039: ior
/*      */     //   6040: goto -> 6051
/*      */     //   6043: ldc_w -2147483648
/*      */     //   6046: aload_0
/*      */     //   6047: getfield centerColour : I
/*      */     //   6050: ior
/*      */     //   6051: invokestatic drawBox : (Lnet/minecraft/class_287;Lorg/joml/Matrix4f;FI)V
/*      */     //   6054: aload #8
/*      */     //   6056: invokevirtual method_60794 : ()Lnet/minecraft/class_9801;
/*      */     //   6059: astore #9
/*      */     //   6061: aload #9
/*      */     //   6063: ifnull -> 6074
/*      */     //   6066: getstatic com/moulberry/axiom/core_rendering/AxiomRenderPipelines.GIZMO_POSITION_COLOR_WITH_BLENDING : Lcom/moulberry/axiom/core_rendering/AxiomRenderPipeline;
/*      */     //   6069: aload #9
/*      */     //   6071: invokevirtual render : (Lnet/minecraft/class_9801;)V
/*      */     //   6074: return
/*      */     // Line number table:
/*      */     //   Java source line number -> byte code offset
/*      */     //   #671	-> 0
/*      */     //   #673	-> 5
/*      */     //   #674	-> 15
/*      */     //   #675	-> 23
/*      */     //   #677	-> 31
/*      */     //   #678	-> 38
/*      */     //   #679	-> 52
/*      */     //   #680	-> 66
/*      */     //   #682	-> 80
/*      */     //   #684	-> 94
/*      */     //   #685	-> 133
/*      */     //   #686	-> 172
/*      */     //   #687	-> 211
/*      */     //   #688	-> 260
/*      */     //   #689	-> 309
/*      */     //   #690	-> 358
/*      */     //   #692	-> 385
/*      */     //   #693	-> 424
/*      */     //   #694	-> 463
/*      */     //   #695	-> 502
/*      */     //   #697	-> 511
/*      */     //   #698	-> 550
/*      */     //   #699	-> 589
/*      */     //   #700	-> 628
/*      */     //   #702	-> 637
/*      */     //   #703	-> 642
/*      */     //   #704	-> 647
/*      */     //   #705	-> 652
/*      */     //   #706	-> 657
/*      */     //   #707	-> 662
/*      */     //   #709	-> 667
/*      */     //   #710	-> 683
/*      */     //   #711	-> 699
/*      */     //   #712	-> 715
/*      */     //   #713	-> 731
/*      */     //   #714	-> 747
/*      */     //   #715	-> 763
/*      */     //   #716	-> 779
/*      */     //   #717	-> 795
/*      */     //   #719	-> 811
/*      */     //   #722	-> 817
/*      */     //   #723	-> 827
/*      */     //   #724	-> 842
/*      */     //   #726	-> 848
/*      */     //   #727	-> 881
/*      */     //   #728	-> 914
/*      */     //   #729	-> 947
/*      */     //   #730	-> 980
/*      */     //   #731	-> 1013
/*      */     //   #733	-> 1046
/*      */     //   #737	-> 1059
/*      */     //   #738	-> 1067
/*      */     //   #741	-> 1075
/*      */     //   #742	-> 1085
/*      */     //   #744	-> 1138
/*      */     //   #746	-> 1191
/*      */     //   #751	-> 1244
/*      */     //   #752	-> 1261
/*      */     //   #753	-> 1276
/*      */     //   #755	-> 1282
/*      */     //   #756	-> 1293
/*      */     //   #757	-> 1299
/*      */     //   #759	-> 1308
/*      */     //   #761	-> 1323
/*      */     //   #762	-> 1332
/*      */     //   #763	-> 1341
/*      */     //   #765	-> 1350
/*      */     //   #766	-> 1357
/*      */     //   #768	-> 1394
/*      */     //   #769	-> 1404
/*      */     //   #770	-> 1432
/*      */     //   #771	-> 1462
/*      */     //   #772	-> 1490
/*      */     //   #774	-> 1520
/*      */     //   #775	-> 1550
/*      */     //   #776	-> 1567
/*      */     //   #777	-> 1580
/*      */     //   #778	-> 1593
/*      */     //   #779	-> 1600
/*      */     //   #780	-> 1610
/*      */     //   #783	-> 1620
/*      */     //   #784	-> 1691
/*      */     //   #786	-> 1762
/*      */     //   #787	-> 1767
/*      */     //   #788	-> 1772
/*      */     //   #789	-> 1816
/*      */     //   #791	-> 1863
/*      */     //   #795	-> 1954
/*      */     //   #796	-> 1959
/*      */     //   #797	-> 1980
/*      */     //   #798	-> 1987
/*      */     //   #801	-> 1997
/*      */     //   #802	-> 2005
/*      */     //   #803	-> 2013
/*      */     //   #804	-> 2057
/*      */     //   #806	-> 2101
/*      */     //   #807	-> 2104
/*      */     //   #808	-> 2109
/*      */     //   #812	-> 2200
/*      */     //   #813	-> 2205
/*      */     //   #814	-> 2226
/*      */     //   #815	-> 2233
/*      */     //   #818	-> 2243
/*      */     //   #819	-> 2251
/*      */     //   #820	-> 2259
/*      */     //   #821	-> 2303
/*      */     //   #825	-> 2347
/*      */     //   #826	-> 2357
/*      */     //   #827	-> 2370
/*      */     //   #828	-> 2383
/*      */     //   #829	-> 2390
/*      */     //   #830	-> 2400
/*      */     //   #833	-> 2410
/*      */     //   #834	-> 2481
/*      */     //   #836	-> 2552
/*      */     //   #837	-> 2557
/*      */     //   #838	-> 2562
/*      */     //   #839	-> 2606
/*      */     //   #841	-> 2653
/*      */     //   #845	-> 2744
/*      */     //   #846	-> 2749
/*      */     //   #847	-> 2770
/*      */     //   #848	-> 2777
/*      */     //   #851	-> 2787
/*      */     //   #852	-> 2795
/*      */     //   #853	-> 2803
/*      */     //   #854	-> 2847
/*      */     //   #856	-> 2891
/*      */     //   #857	-> 2894
/*      */     //   #858	-> 2899
/*      */     //   #862	-> 2990
/*      */     //   #863	-> 2995
/*      */     //   #864	-> 3016
/*      */     //   #865	-> 3023
/*      */     //   #868	-> 3033
/*      */     //   #869	-> 3041
/*      */     //   #870	-> 3049
/*      */     //   #871	-> 3093
/*      */     //   #876	-> 3137
/*      */     //   #877	-> 3154
/*      */     //   #878	-> 3167
/*      */     //   #879	-> 3180
/*      */     //   #880	-> 3187
/*      */     //   #881	-> 3197
/*      */     //   #884	-> 3207
/*      */     //   #885	-> 3278
/*      */     //   #887	-> 3349
/*      */     //   #888	-> 3354
/*      */     //   #889	-> 3359
/*      */     //   #890	-> 3403
/*      */     //   #892	-> 3450
/*      */     //   #896	-> 3541
/*      */     //   #897	-> 3546
/*      */     //   #898	-> 3567
/*      */     //   #899	-> 3574
/*      */     //   #902	-> 3584
/*      */     //   #903	-> 3592
/*      */     //   #904	-> 3600
/*      */     //   #905	-> 3644
/*      */     //   #907	-> 3688
/*      */     //   #908	-> 3691
/*      */     //   #909	-> 3696
/*      */     //   #913	-> 3787
/*      */     //   #914	-> 3792
/*      */     //   #915	-> 3813
/*      */     //   #916	-> 3820
/*      */     //   #919	-> 3830
/*      */     //   #920	-> 3838
/*      */     //   #921	-> 3846
/*      */     //   #922	-> 3890
/*      */     //   #768	-> 3934
/*      */     //   #928	-> 3940
/*      */     //   #931	-> 3953
/*      */     //   #932	-> 3972
/*      */     //   #933	-> 3981
/*      */     //   #934	-> 3996
/*      */     //   #936	-> 4013
/*      */     //   #937	-> 4018
/*      */     //   #938	-> 4025
/*      */     //   #940	-> 4040
/*      */     //   #941	-> 4048
/*      */     //   #942	-> 4052
/*      */     //   #943	-> 4056
/*      */     //   #946	-> 4060
/*      */     //   #947	-> 4075
/*      */     //   #949	-> 4089
/*      */     //   #950	-> 4110
/*      */     //   #951	-> 4138
/*      */     //   #952	-> 4168
/*      */     //   #953	-> 4196
/*      */     //   #955	-> 4226
/*      */     //   #956	-> 4231
/*      */     //   #957	-> 4251
/*      */     //   #958	-> 4274
/*      */     //   #959	-> 4279
/*      */     //   #960	-> 4299
/*      */     //   #961	-> 4322
/*      */     //   #962	-> 4327
/*      */     //   #963	-> 4347
/*      */     //   #949	-> 4367
/*      */     //   #966	-> 4373
/*      */     //   #970	-> 4386
/*      */     //   #972	-> 4396
/*      */     //   #973	-> 4411
/*      */     //   #974	-> 4447
/*      */     //   #975	-> 4483
/*      */     //   #976	-> 4519
/*      */     //   #979	-> 4555
/*      */     //   #980	-> 4591
/*      */     //   #981	-> 4627
/*      */     //   #982	-> 4663
/*      */     //   #985	-> 4699
/*      */     //   #986	-> 4735
/*      */     //   #987	-> 4771
/*      */     //   #988	-> 4807
/*      */     //   #989	-> 4843
/*      */     //   #992	-> 4856
/*      */     //   #993	-> 4865
/*      */     //   #994	-> 4882
/*      */     //   #995	-> 4910
/*      */     //   #996	-> 4925
/*      */     //   #998	-> 4931
/*      */     //   #1000	-> 4956
/*      */     //   #1001	-> 4960
/*      */     //   #1002	-> 4993
/*      */     //   #1003	-> 5026
/*      */     //   #1004	-> 5059
/*      */     //   #1005	-> 5092
/*      */     //   #1006	-> 5125
/*      */     //   #1008	-> 5161
/*      */     //   #1010	-> 5200
/*      */     //   #1011	-> 5233
/*      */     //   #1012	-> 5266
/*      */     //   #1014	-> 5269
/*      */     //   #1015	-> 5302
/*      */     //   #1016	-> 5335
/*      */     //   #1018	-> 5338
/*      */     //   #1019	-> 5371
/*      */     //   #1024	-> 5404
/*      */     //   #1027	-> 5417
/*      */     //   #1029	-> 5432
/*      */     //   #1030	-> 5460
/*      */     //   #1031	-> 5482
/*      */     //   #1032	-> 5504
/*      */     //   #1034	-> 5526
/*      */     //   #1035	-> 5531
/*      */     //   #1036	-> 5535
/*      */     //   #1037	-> 5565
/*      */     //   #1038	-> 5582
/*      */     //   #1040	-> 5586
/*      */     //   #1041	-> 5591
/*      */     //   #1042	-> 5595
/*      */     //   #1043	-> 5625
/*      */     //   #1044	-> 5642
/*      */     //   #1046	-> 5646
/*      */     //   #1047	-> 5651
/*      */     //   #1048	-> 5655
/*      */     //   #1049	-> 5685
/*      */     //   #1050	-> 5702
/*      */     //   #1052	-> 5706
/*      */     //   #1053	-> 5709
/*      */     //   #1054	-> 5752
/*      */     //   #1055	-> 5795
/*      */     //   #1058	-> 5838
/*      */     //   #1059	-> 5842
/*      */     //   #1060	-> 5864
/*      */     //   #1061	-> 5880
/*      */     //   #1064	-> 5884
/*      */     //   #1065	-> 5888
/*      */     //   #1066	-> 5910
/*      */     //   #1067	-> 5926
/*      */     //   #1070	-> 5930
/*      */     //   #1071	-> 5934
/*      */     //   #1072	-> 5956
/*      */     //   #1073	-> 5972
/*      */     //   #1076	-> 5976
/*      */     //   #1077	-> 5983
/*      */     //   #1078	-> 5988
/*      */     //   #1083	-> 5996
/*      */     //   #1084	-> 6011
/*      */     //   #1085	-> 6054
/*      */     //   #1086	-> 6061
/*      */     //   #1087	-> 6066
/*      */     //   #1089	-> 6074
/*      */     // Local variable table:
/*      */     //   start	length	slot	name	descriptor
/*      */     //   115	15	13	move2D	Lcom/moulberry/axiom/gizmo/GizmoTarget$Move2D;
/*      */     //   154	15	14	move2D	Lcom/moulberry/axiom/gizmo/GizmoTarget$Move2D;
/*      */     //   193	15	15	move2D	Lcom/moulberry/axiom/gizmo/GizmoTarget$Move2D;
/*      */     //   232	11	16	move1D	Lcom/moulberry/axiom/gizmo/GizmoTarget$Move1D;
/*      */     //   281	11	17	move1D	Lcom/moulberry/axiom/gizmo/GizmoTarget$Move1D;
/*      */     //   330	11	18	move1D	Lcom/moulberry/axiom/gizmo/GizmoTarget$Move1D;
/*      */     //   406	15	20	move2D	Lcom/moulberry/axiom/gizmo/GizmoTarget$Move2D;
/*      */     //   445	15	21	move2D	Lcom/moulberry/axiom/gizmo/GizmoTarget$Move2D;
/*      */     //   484	15	22	move2D	Lcom/moulberry/axiom/gizmo/GizmoTarget$Move2D;
/*      */     //   532	15	24	rotate	Lcom/moulberry/axiom/gizmo/GizmoTarget$Rotate;
/*      */     //   571	15	25	rotate	Lcom/moulberry/axiom/gizmo/GizmoTarget$Rotate;
/*      */     //   610	15	26	rotate	Lcom/moulberry/axiom/gizmo/GizmoTarget$Rotate;
/*      */     //   842	217	43	bufferBuilder	Lnet/minecraft/class_287;
/*      */     //   2005	96	64	intersectY	F
/*      */     //   2013	88	65	intersectZ	F
/*      */     //   1954	147	63	intersected	Z
/*      */     //   2251	96	64	intersectY	F
/*      */     //   2259	88	65	intersectZ	F
/*      */     //   2200	147	63	intersected	Z
/*      */     //   1691	656	61	firstPointInside	Z
/*      */     //   1762	585	62	secondPointInside	Z
/*      */     //   2795	96	64	intersectX	F
/*      */     //   2803	88	65	intersectZ	F
/*      */     //   2744	147	63	intersected	Z
/*      */     //   3041	96	64	intersectX	F
/*      */     //   3049	88	65	intersectZ	F
/*      */     //   2990	147	63	intersected	Z
/*      */     //   2481	656	61	firstPointInside	Z
/*      */     //   2552	585	62	secondPointInside	Z
/*      */     //   3592	96	64	intersectX	F
/*      */     //   3600	88	65	intersectY	F
/*      */     //   3541	147	63	intersected	Z
/*      */     //   3838	96	64	intersectX	F
/*      */     //   3846	88	65	intersectY	F
/*      */     //   3787	147	63	intersected	Z
/*      */     //   3278	656	61	firstPointInside	Z
/*      */     //   3349	585	62	secondPointInside	Z
/*      */     //   1432	2502	56	x1	F
/*      */     //   1462	2472	57	x2	F
/*      */     //   1490	2444	58	z1	F
/*      */     //   1520	2414	59	z2	F
/*      */     //   1550	2384	60	length	F
/*      */     //   1397	2543	55	t	I
/*      */     //   1276	2677	45	bufferBuilder	Lnet/minecraft/class_287;
/*      */     //   1293	2660	46	cameraPosition	Lnet/minecraft/class_243;
/*      */     //   1299	2654	47	target	Lnet/minecraft/class_243;
/*      */     //   1308	2645	48	deltaToCamera	Lnet/minecraft/class_243;
/*      */     //   1323	2630	49	offsetTarget	Lnet/minecraft/class_243;
/*      */     //   1332	2621	50	intersection	Lorg/joml/Vector3d;
/*      */     //   1341	2612	51	vector1	Lorg/joml/Vector3d;
/*      */     //   1350	2603	52	vector2	Lorg/joml/Vector3d;
/*      */     //   1394	2559	53	planarK	D
/*      */     //   4052	8	50	temp	F
/*      */     //   4138	229	53	x1	F
/*      */     //   4168	199	54	x2	F
/*      */     //   4196	171	55	z1	F
/*      */     //   4226	141	56	z2	F
/*      */     //   4103	270	52	t	I
/*      */     //   3981	405	45	rotate	Lcom/moulberry/axiom/gizmo/GizmoTarget$Rotate;
/*      */     //   3996	390	46	bufferBuilder	Lnet/minecraft/class_287;
/*      */     //   4018	368	47	tau	F
/*      */     //   4025	361	48	start	F
/*      */     //   4040	346	49	end	F
/*      */     //   4075	311	50	divisions	I
/*      */     //   4089	297	51	endT	I
/*      */     //   4411	445	45	bufferBuilder	Lnet/minecraft/class_287;
/*      */     //   4925	492	47	bufferBuilder	Lnet/minecraft/class_287;
/*      */     //   4956	461	48	end	F
/*      */     //   4903	514	46	scale1D	Lcom/moulberry/axiom/gizmo/GizmoTarget$Scale1D;
/*      */     //   5482	224	48	x	Z
/*      */     //   5504	202	49	y	Z
/*      */     //   5526	180	50	z	Z
/*      */     //   5453	256	47	scale1D	Lcom/moulberry/axiom/gizmo/GizmoTarget$Scale1D;
/*      */     //   5730	17	49	scale1D	Lcom/moulberry/axiom/gizmo/GizmoTarget$Scale1D;
/*      */     //   5773	17	50	scale1D	Lcom/moulberry/axiom/gizmo/GizmoTarget$Scale1D;
/*      */     //   5816	17	51	scale1D	Lcom/moulberry/axiom/gizmo/GizmoTarget$Scale1D;
/*      */     //   5752	224	48	colourX	I
/*      */     //   5795	181	49	colourY	I
/*      */     //   5838	138	50	colourZ	I
/*      */     //   5432	564	46	bufferBuilder	Lnet/minecraft/class_287;
/*      */     //   5983	13	47	meshData	Lnet/minecraft/class_9801;
/*      */     //   52	5944	8	mX	I
/*      */     //   66	5930	9	mY	I
/*      */     //   80	5916	10	mZ	I
/*      */     //   94	5902	11	clickedAny	Z
/*      */     //   133	5863	12	click2DX	Z
/*      */     //   172	5824	13	click2DY	Z
/*      */     //   211	5785	14	click2DZ	Z
/*      */     //   260	5736	15	hoverAxisX	Z
/*      */     //   309	5687	16	hoverAxisY	Z
/*      */     //   358	5638	17	hoverAxisZ	Z
/*      */     //   385	5611	18	clickAnyAxis	Z
/*      */     //   424	5572	19	hover2DX	Z
/*      */     //   463	5533	20	hover2DY	Z
/*      */     //   502	5494	21	hover2DZ	Z
/*      */     //   511	5485	22	clickAny2D	Z
/*      */     //   550	5446	23	hoverRotX	Z
/*      */     //   589	5407	24	hoverRotY	Z
/*      */     //   628	5368	25	hoverRotZ	Z
/*      */     //   637	5359	26	clickAnyRot	Z
/*      */     //   642	5354	27	UNSELECTED_RED	I
/*      */     //   647	5349	28	UNSELECTED_GREEN	I
/*      */     //   652	5344	29	UNSELECTED_BLUE	I
/*      */     //   657	5339	30	SELECTED_RED	I
/*      */     //   662	5334	31	SELECTED_GREEN	I
/*      */     //   667	5329	32	SELECTED_BLUE	I
/*      */     //   683	5313	33	colourAxisX	I
/*      */     //   699	5297	34	colourAxisY	I
/*      */     //   715	5281	35	colourAxisZ	I
/*      */     //   731	5265	36	colour2DX	I
/*      */     //   747	5249	37	colour2DY	I
/*      */     //   763	5233	38	colour2DZ	I
/*      */     //   779	5217	39	colourRotX	I
/*      */     //   795	5201	40	colourRotY	I
/*      */     //   811	5185	41	colourRotZ	I
/*      */     //   817	5179	42	pose	Lnet/minecraft/class_4587$class_4665;
/*      */     //   1067	4929	43	coneLen	F
/*      */     //   1075	4921	44	coneRadius	F
/*      */     //   4865	1131	45	clickAnyScale	Z
/*      */     //   0	6075	0	this	Lcom/moulberry/axiom/gizmo/Gizmo;
/*      */     //   0	6075	1	matrices	Lnet/minecraft/class_4587;
/*      */     //   0	6075	2	camera	Lnet/minecraft/class_4184;
/*      */     //   0	6075	3	pressedCtrl	Z
/*      */     //   5	6070	4	provider	Lcom/moulberry/axiom/render/VertexConsumerProvider;
/*      */     //   15	6060	5	distanceMultiplier	F
/*      */     //   23	6052	6	axisLen	F
/*      */     //   31	6044	7	boxSize	F
/*      */     //   6011	64	8	bufferBuilder	Lnet/minecraft/class_287;
/*      */     //   6061	14	9	meshData	Lnet/minecraft/class_9801;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private GizmoTarget calculateAxisTarget(class_243 lookDirection) {
/* 1092 */     class_746 player = (class_310.method_1551()).field_1724;
/* 1093 */     if (player == null) return null;
/*      */     
/* 1095 */     class_243 targetPositionD = this.targetPositionVec.method_1019(this.offsetFromBlockPos);
/*      */     
/* 1097 */     float distanceMultiplier = getDistanceMultiplier(player.method_33571());
/* 1098 */     float axisLen = 4.0F * distanceMultiplier;
/* 1099 */     float boxSize = 0.32F * distanceMultiplier;
/*      */     
/* 1101 */     class_243 b1 = targetPositionD.method_1031(-boxSize, -boxSize, -boxSize);
/* 1102 */     class_243 b2 = targetPositionD.method_1031(boxSize, boxSize, boxSize);
/* 1103 */     class_243 l1 = player.method_33571();
/* 1104 */     class_243 l2 = l1.method_1019(lookDirection.method_1021(2000.0D));
/*      */ 
/*      */     
/* 1107 */     Vector3d r1 = new Vector3d(l1.field_1352 - targetPositionD.field_1352, l1.field_1351 - targetPositionD.field_1351, l1.field_1350 - targetPositionD.field_1350);
/* 1108 */     if (this.localRotation != null) this.localRotation.transformInverse(r1); 
/* 1109 */     r1.add(targetPositionD.field_1352, targetPositionD.field_1351, targetPositionD.field_1350);
/* 1110 */     Vector3d r2 = new Vector3d(l2.field_1352 - targetPositionD.field_1352, l2.field_1351 - targetPositionD.field_1351, l2.field_1350 - targetPositionD.field_1350);
/* 1111 */     if (this.localRotation != null) this.localRotation.transformInverse(r2); 
/* 1112 */     r2.add(targetPositionD.field_1352, targetPositionD.field_1351, targetPositionD.field_1350);
/*      */     
/* 1114 */     int mX = this.plusX ? 1 : -1;
/* 1115 */     int mY = this.plusY ? 1 : -1;
/* 1116 */     int mZ = this.plusZ ? 1 : -1;
/*      */     
/* 1118 */     if (Intersectiond.intersectLineSegmentAab(r1.x, r1.y, r1.z, r2.x, r2.y, r2.z, b1.field_1352, b1.field_1351, b1.field_1350, b2.field_1352, b2.field_1351, b2.field_1350, new Vector2d()) != -1) {
/*      */       
/* 1120 */       float distance = (float)Math.sqrt(player.method_5707(targetPositionD.method_1031(0.0D, -player.method_5751(), 0.0D)));
/* 1121 */       return new GizmoTarget.Move3D(distance);
/* 1122 */     }  if (this.enableAxes) {
/* 1123 */       if (this.enableScale) {
/* 1124 */         class_2350.class_2351 axis = null;
/*      */         
/* 1126 */         float offset = axisLen + 2.0F * axisLen / 5.0F;
/*      */ 
/*      */         
/* 1129 */         if (Intersectiond.intersectLineSegmentAab(r1.x, r1.y, r1.z, r2.x, r2.y, r2.z, b1.field_1352 + (mX * offset), b1.field_1351, b1.field_1350, b2.field_1352 + (mX * offset), b2.field_1351, b2.field_1350, new Vector2d()) != -1) {
/*      */           
/* 1131 */           axis = class_2350.class_2351.field_11048;
/* 1132 */         } else if (Intersectiond.intersectLineSegmentAab(r1.x, r1.y, r1.z, r2.x, r2.y, r2.z, b1.field_1352, b1.field_1351 + (mY * offset), b1.field_1350, b2.field_1352, b2.field_1351 + (mY * offset), b2.field_1350, new Vector2d()) != -1) {
/*      */           
/* 1134 */           axis = class_2350.class_2351.field_11052;
/* 1135 */         } else if (Intersectiond.intersectLineSegmentAab(r1.x, r1.y, r1.z, r2.x, r2.y, r2.z, b1.field_1352, b1.field_1351, b1.field_1350 + (mZ * offset), b2.field_1352, b2.field_1351, b2.field_1350 + (mZ * offset), new Vector2d()) != -1) {
/*      */           
/* 1137 */           axis = class_2350.class_2351.field_11051;
/*      */         } 
/*      */         
/* 1140 */         if (axis != null) {
/* 1141 */           Vector3f vector3f = new Vector3f(axis.method_10173(1, 0, 0), axis.method_10173(0, 1, 0), axis.method_10173(0, 0, 1));
/* 1142 */           if (this.localRotation != null) {
/* 1143 */             this.localRotation.transform(vector3f);
/*      */           }
/*      */           
/* 1146 */           Vector3d vector3d = new Vector3d();
/* 1147 */           Intersectiond.findClosestPointsLineSegments(targetPositionD.field_1352 - (vector3f.x * 500.0F), targetPositionD.field_1351 - (vector3f.y * 500.0F), targetPositionD.field_1350 - (vector3f.z * 500.0F), targetPositionD.field_1352 + (vector3f.x * 500.0F), targetPositionD.field_1351 + (vector3f.y * 500.0F), targetPositionD.field_1350 + (vector3f.z * 500.0F), l1.field_1352, l1.field_1351, l1.field_1350, l2.field_1352, l2.field_1351, l2.field_1350, vector3d, new Vector3d());
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */           
/* 1153 */           double distanceToCenter = vector3d.distance(targetPositionD.field_1352, targetPositionD.field_1351, targetPositionD.field_1350);
/*      */           
/* 1155 */           return new GizmoTarget.Scale1D(new class_243(vector3f), (float)distanceToCenter, axis);
/*      */         } 
/*      */       } 
/*      */ 
/*      */       
/* 1160 */       float mX1 = this.plusX ? 5.5F : -8.5F;
/* 1161 */       float mY1 = this.plusY ? 5.5F : -8.5F;
/* 1162 */       float mZ1 = this.plusZ ? 5.5F : -8.5F;
/* 1163 */       float mX2 = this.plusX ? 8.5F : -5.5F;
/* 1164 */       float mY2 = this.plusY ? 8.5F : -5.5F;
/* 1165 */       float mZ2 = this.plusZ ? 8.5F : -5.5F;
/*      */ 
/*      */       
/* 1168 */       b1 = targetPositionD.method_1031(0.0D, (mY1 * boxSize), (mZ1 * boxSize));
/* 1169 */       b2 = targetPositionD.method_1031(0.0D, (mY2 * boxSize), (mZ2 * boxSize));
/* 1170 */       Vector2d result = new Vector2d();
/* 1171 */       if (Intersectiond.intersectLineSegmentAab(r1.x, r1.y, r1.z, r2.x, r2.y, r2.z, b1.field_1352, b1.field_1351, b1.field_1350, b2.field_1352, b2.field_1351, b2.field_1350, result) != -1) {
/*      */ 
/*      */         
/* 1174 */         class_243 origin = l1.method_1019(l2.method_1020(l1).method_18805(result.x, result.x, result.x)).method_1020(targetPositionD);
/* 1175 */         return new GizmoTarget.Move2D(origin, class_2350.class_2351.field_11048);
/*      */       } 
/*      */ 
/*      */       
/* 1179 */       b1 = targetPositionD.method_1031((mX1 * boxSize), 0.0D, (mZ1 * boxSize));
/* 1180 */       b2 = targetPositionD.method_1031((mX2 * boxSize), 0.0D, (mZ2 * boxSize));
/* 1181 */       if (Intersectiond.intersectLineSegmentAab(r1.x, r1.y, r1.z, r2.x, r2.y, r2.z, b1.field_1352, b1.field_1351, b1.field_1350, b2.field_1352, b2.field_1351, b2.field_1350, result) != -1) {
/*      */ 
/*      */         
/* 1184 */         class_243 origin = l1.method_1019(l2.method_1020(l1).method_18805(result.x, result.x, result.x)).method_1020(targetPositionD);
/* 1185 */         return new GizmoTarget.Move2D(origin, class_2350.class_2351.field_11052);
/*      */       } 
/*      */ 
/*      */       
/* 1189 */       b1 = targetPositionD.method_1031((mX1 * boxSize), (mY1 * boxSize), 0.0D);
/* 1190 */       b2 = targetPositionD.method_1031((mX2 * boxSize), (mY2 * boxSize), 0.0D);
/* 1191 */       if (Intersectiond.intersectLineSegmentAab(r1.x, r1.y, r1.z, r2.x, r2.y, r2.z, b1.field_1352, b1.field_1351, b1.field_1350, b2.field_1352, b2.field_1351, b2.field_1350, result) != -1) {
/*      */ 
/*      */         
/* 1194 */         class_243 origin = l1.method_1019(l2.method_1020(l1).method_18805(result.x, result.x, result.x)).method_1020(targetPositionD);
/* 1195 */         return new GizmoTarget.Move2D(origin, class_2350.class_2351.field_11051);
/*      */       } 
/*      */       
/* 1198 */       float closestDot = 0.0F;
/* 1199 */       Vector3d closestIntersectionDir = null;
/*      */ 
/*      */       
/* 1202 */       Vector3d xIntersection = new Vector3d();
/* 1203 */       Vector3d yIntersection = new Vector3d();
/* 1204 */       Vector3d zIntersection = new Vector3d();
/*      */       
/* 1206 */       int intersectionId = -1;
/* 1207 */       Vector3d intersection = null;
/* 1208 */       class_2350.class_2351 clickedAxis = null;
/*      */       
/* 1210 */       Vector3d vector = new Vector3d(((this.plusX ? 1.3F : -1.3F) * axisLen), 0.0D, 0.0D);
/* 1211 */       if (this.localRotation != null) this.localRotation.transform(vector);
/*      */       
/* 1213 */       Intersectiond.findClosestPointsLineSegments(targetPositionD.field_1352, targetPositionD.field_1351, targetPositionD.field_1350, targetPositionD.field_1352 + vector.x, targetPositionD.field_1351 + vector.y, targetPositionD.field_1350 + vector.z, l1.field_1352, l1.field_1351, l1.field_1350, l2.field_1352, l2.field_1351, l2.field_1350, xIntersection, new Vector3d());
/*      */ 
/*      */ 
/*      */       
/* 1217 */       Vector3d xIntersectionDir = xIntersection.sub(l1.field_1352, l1.field_1351, l1.field_1350, new Vector3d()).normalize();
/* 1218 */       float dotX = (float)xIntersectionDir.dot(lookDirection.field_1352, lookDirection.field_1351, lookDirection.field_1350);
/* 1219 */       if (dotX >= SELECT_THRESHOLD) {
/* 1220 */         intersection = new Vector3d((Vector3dc)xIntersection);
/* 1221 */         closestIntersectionDir = xIntersectionDir;
/* 1222 */         closestDot = dotX;
/* 1223 */         intersectionId = 0;
/* 1224 */         clickedAxis = class_2350.class_2351.field_11048;
/*      */       } 
/*      */       
/* 1227 */       vector.set(0.0D, ((this.plusY ? 1.3F : -1.3F) * axisLen), 0.0D);
/* 1228 */       if (this.localRotation != null) this.localRotation.transform(vector);
/*      */       
/* 1230 */       Intersectiond.findClosestPointsLineSegments(targetPositionD.field_1352, targetPositionD.field_1351, targetPositionD.field_1350, targetPositionD.field_1352 + vector.x, targetPositionD.field_1351 + vector.y, targetPositionD.field_1350 + vector.z, l1.field_1352, l1.field_1351, l1.field_1350, l2.field_1352, l2.field_1351, l2.field_1350, yIntersection, new Vector3d());
/*      */ 
/*      */ 
/*      */       
/* 1234 */       Vector3d yIntersectionDir = yIntersection.sub(l1.field_1352, l1.field_1351, l1.field_1350, new Vector3d()).normalize();
/* 1235 */       float dotY = (float)yIntersectionDir.dot(lookDirection.field_1352, lookDirection.field_1351, lookDirection.field_1350);
/*      */       
/* 1237 */       if (shouldSelectHandle(closestIntersectionDir, intersection, closestDot, yIntersectionDir, yIntersection, dotY, l1)) {
/* 1238 */         intersection = new Vector3d((Vector3dc)yIntersection);
/* 1239 */         closestIntersectionDir = yIntersectionDir;
/* 1240 */         closestDot = dotY;
/* 1241 */         intersectionId = 0;
/* 1242 */         clickedAxis = class_2350.class_2351.field_11052;
/*      */       } 
/*      */       
/* 1245 */       vector.set(0.0D, 0.0D, ((this.plusZ ? 1.3F : -1.3F) * axisLen));
/* 1246 */       if (this.localRotation != null) this.localRotation.transform(vector);
/*      */       
/* 1248 */       Intersectiond.findClosestPointsLineSegments(targetPositionD.field_1352, targetPositionD.field_1351, targetPositionD.field_1350, targetPositionD.field_1352 + vector.x, targetPositionD.field_1351 + vector.y, targetPositionD.field_1350 + vector.z, l1.field_1352, l1.field_1351, l1.field_1350, l2.field_1352, l2.field_1351, l2.field_1350, zIntersection, new Vector3d());
/*      */ 
/*      */ 
/*      */       
/* 1252 */       Vector3d zIntersectionDir = zIntersection.sub(l1.field_1352, l1.field_1351, l1.field_1350, new Vector3d()).normalize();
/* 1253 */       float dotZ = (float)zIntersectionDir.dot(lookDirection.field_1352, lookDirection.field_1351, lookDirection.field_1350);
/*      */       
/* 1255 */       if (shouldSelectHandle(closestIntersectionDir, intersection, closestDot, zIntersectionDir, zIntersection, dotZ, l1)) {
/* 1256 */         intersection = new Vector3d((Vector3dc)zIntersection);
/* 1257 */         closestIntersectionDir = zIntersectionDir;
/* 1258 */         closestDot = dotZ;
/* 1259 */         intersectionId = 0;
/* 1260 */         clickedAxis = class_2350.class_2351.field_11051;
/*      */       } 
/*      */ 
/*      */       
/* 1264 */       if (this.enableRotation) {
/* 1265 */         double xIntersectionMin = Double.MAX_VALUE;
/* 1266 */         double yIntersectionMin = Double.MAX_VALUE;
/* 1267 */         double zIntersectionMin = Double.MAX_VALUE;
/*      */         
/* 1269 */         Vector3d xIntersectionNew = new Vector3d();
/* 1270 */         Vector3d yIntersectionNew = new Vector3d();
/* 1271 */         Vector3d zIntersectionNew = new Vector3d();
/*      */         
/* 1273 */         Vector3d vector1 = new Vector3d();
/* 1274 */         Vector3d vector2 = new Vector3d();
/*      */         
/* 1276 */         class_243 cameraPosition = (class_310.method_1551()).field_1719.method_33571();
/* 1277 */         class_243 target = this.targetPositionVec;
/* 1278 */         class_243 deltaToCamera = target.method_1020(cameraPosition);
/*      */         
/* 1280 */         class_243 offsetTarget = target.method_1019(deltaToCamera.method_1021(0.05D));
/*      */         
/* 1282 */         deltaToCamera = deltaToCamera.method_1029();
/* 1283 */         double planarK = offsetTarget.field_1352 * deltaToCamera.field_1352 + offsetTarget.field_1351 * deltaToCamera.field_1351 + offsetTarget.field_1350 * deltaToCamera.field_1350;
/*      */         
/* 1285 */         for (int t = 0; t < 32; t++) {
/* 1286 */           float x1 = 5.0F * distanceMultiplier * class_3532.method_15374((float)(t * Math.PI * 2.0D / 32.0D));
/* 1287 */           float x2 = 5.0F * distanceMultiplier * class_3532.method_15374((float)((t + 1) * Math.PI * 2.0D / 32.0D));
/* 1288 */           float z1 = 5.0F * distanceMultiplier * class_3532.method_15362((float)(t * Math.PI * 2.0D / 32.0D));
/* 1289 */           float z2 = 5.0F * distanceMultiplier * class_3532.method_15362((float)((t + 1) * Math.PI * 2.0D / 32.0D));
/*      */           
/* 1291 */           if (!this.yAxisRotationOnly) {
/* 1292 */             vector1.set(0.0D, x1, z1);
/* 1293 */             vector2.set(0.0D, x2, z2);
/* 1294 */             if (this.localRotation != null) {
/* 1295 */               this.localRotation.transform(vector1);
/* 1296 */               this.localRotation.transform(vector2);
/*      */             } 
/*      */             
/* 1299 */             double xIntersectionDist = Intersectiond.findClosestPointsLineSegments(targetPositionD.field_1352 + vector1.x, targetPositionD.field_1351 + vector1.y, targetPositionD.field_1350 + vector1.z, targetPositionD.field_1352 + vector2.x, targetPositionD.field_1351 + vector2.y, targetPositionD.field_1350 + vector2.z, l1.field_1352, l1.field_1351, l1.field_1350, l2.field_1352, l2.field_1351, l2.field_1350, xIntersectionNew, new Vector3d());
/*      */ 
/*      */ 
/*      */             
/* 1303 */             if (xIntersectionNew.x * deltaToCamera.field_1352 + xIntersectionNew.y * deltaToCamera.field_1351 + xIntersectionNew.z * deltaToCamera.field_1350 < planarK && 
/* 1304 */               xIntersectionDist < xIntersectionMin) {
/* 1305 */               xIntersectionMin = xIntersectionDist;
/* 1306 */               xIntersection = new Vector3d((Vector3dc)xIntersectionNew);
/*      */             } 
/*      */           } 
/*      */ 
/*      */           
/* 1311 */           vector1.set(x1, 0.0D, z1);
/* 1312 */           vector2.set(x2, 0.0D, z2);
/* 1313 */           if (this.localRotation != null) {
/* 1314 */             this.localRotation.transform(vector1);
/* 1315 */             this.localRotation.transform(vector2);
/*      */           } 
/*      */           
/* 1318 */           double yIntersectionDist = Intersectiond.findClosestPointsLineSegments(targetPositionD.field_1352 + vector1.x, targetPositionD.field_1351 + vector1.y, targetPositionD.field_1350 + vector1.z, targetPositionD.field_1352 + vector2.x, targetPositionD.field_1351 + vector2.y, targetPositionD.field_1350 + vector2.z, l1.field_1352, l1.field_1351, l1.field_1350, l2.field_1352, l2.field_1351, l2.field_1350, yIntersectionNew, new Vector3d());
/*      */ 
/*      */ 
/*      */           
/* 1322 */           if (yIntersectionNew.x * deltaToCamera.field_1352 + yIntersectionNew.y * deltaToCamera.field_1351 + yIntersectionNew.z * deltaToCamera.field_1350 < planarK && 
/* 1323 */             yIntersectionDist < yIntersectionMin) {
/* 1324 */             yIntersectionMin = yIntersectionDist;
/* 1325 */             yIntersection = new Vector3d((Vector3dc)yIntersectionNew);
/*      */           } 
/*      */ 
/*      */           
/* 1329 */           if (!this.yAxisRotationOnly) {
/* 1330 */             vector1.set(x1, z1, 0.0D);
/* 1331 */             vector2.set(x2, z2, 0.0D);
/* 1332 */             if (this.localRotation != null) {
/* 1333 */               this.localRotation.transform(vector1);
/* 1334 */               this.localRotation.transform(vector2);
/*      */             } 
/*      */             
/* 1337 */             double zIntersectionDist = Intersectiond.findClosestPointsLineSegments(targetPositionD.field_1352 + vector1.x, targetPositionD.field_1351 + vector1.y, targetPositionD.field_1350 + vector1.z, targetPositionD.field_1352 + vector2.x, targetPositionD.field_1351 + vector2.y, targetPositionD.field_1350 + vector2.z, l1.field_1352, l1.field_1351, l1.field_1350, l2.field_1352, l2.field_1351, l2.field_1350, zIntersectionNew, new Vector3d());
/*      */ 
/*      */ 
/*      */             
/* 1341 */             if (zIntersectionNew.x * deltaToCamera.field_1352 + zIntersectionNew.y * deltaToCamera.field_1351 + zIntersectionNew.z * deltaToCamera.field_1350 < planarK && 
/* 1342 */               zIntersectionDist < zIntersectionMin) {
/* 1343 */               zIntersectionMin = zIntersectionDist;
/* 1344 */               zIntersection = new Vector3d((Vector3dc)zIntersectionNew);
/*      */             } 
/*      */           } 
/*      */         } 
/*      */ 
/*      */         
/* 1350 */         Vector3d toIntersection = xIntersection.sub(l1.field_1352, l1.field_1351, l1.field_1350, new Vector3d()).normalize();
/* 1351 */         float dot = (float)toIntersection.dot(lookDirection.field_1352, lookDirection.field_1351, lookDirection.field_1350);
/* 1352 */         if (shouldSelectHandle(closestIntersectionDir, intersection, closestDot, toIntersection, xIntersection, dot, l1)) {
/* 1353 */           intersection = xIntersection;
/* 1354 */           closestIntersectionDir = toIntersection;
/* 1355 */           closestDot = dot;
/* 1356 */           intersectionId = 1;
/*      */         } 
/*      */         
/* 1359 */         toIntersection = yIntersection.sub(l1.field_1352, l1.field_1351, l1.field_1350, new Vector3d()).normalize();
/* 1360 */         dot = (float)toIntersection.dot(lookDirection.field_1352, lookDirection.field_1351, lookDirection.field_1350);
/* 1361 */         if (shouldSelectHandle(closestIntersectionDir, intersection, closestDot, toIntersection, yIntersection, dot, l1)) {
/* 1362 */           intersection = yIntersection;
/* 1363 */           closestIntersectionDir = toIntersection;
/* 1364 */           closestDot = dot;
/* 1365 */           intersectionId = 2;
/*      */         } 
/*      */         
/* 1368 */         toIntersection = zIntersection.sub(l1.field_1352, l1.field_1351, l1.field_1350, new Vector3d()).normalize();
/* 1369 */         dot = (float)toIntersection.dot(lookDirection.field_1352, lookDirection.field_1351, lookDirection.field_1350);
/*      */         
/* 1371 */         if (shouldSelectHandle(closestIntersectionDir, intersection, closestDot, toIntersection, zIntersection, dot, l1)) {
/* 1372 */           intersection = zIntersection;
/* 1373 */           closestIntersectionDir = toIntersection;
/* 1374 */           closestDot = dot;
/* 1375 */           intersectionId = 3;
/*      */         } 
/*      */       } 
/*      */       
/* 1379 */       if (intersection != null) {
/* 1380 */         if (intersectionId == 0) {
/* 1381 */           return new GizmoTarget.Move1D((new class_243(intersection.x, intersection.y, intersection.z)).method_1020(targetPositionD), this.targetPositionVec, clickedAxis);
/*      */         }
/*      */         
/* 1384 */         Vector3d diff = new Vector3d(intersection.x - targetPositionD.field_1352, intersection.y - targetPositionD.field_1351, intersection.z - targetPositionD.field_1350);
/* 1385 */         if (this.localRotation != null) this.localRotation.transformInverse(diff); 
/* 1386 */         if (intersectionId == 1 && !this.yAxisRotationOnly)
/* 1387 */           return new GizmoTarget.Rotate((float)Math.atan2(diff.z, diff.y), class_2350.class_2351.field_11048); 
/* 1388 */         if (intersectionId == 2)
/* 1389 */           return new GizmoTarget.Rotate((float)Math.atan2(diff.x, diff.z), class_2350.class_2351.field_11052); 
/* 1390 */         if (intersectionId == 3 && !this.yAxisRotationOnly) {
/* 1391 */           return new GizmoTarget.Rotate((float)Math.atan2(diff.y, diff.x), class_2350.class_2351.field_11051);
/*      */         }
/*      */       } 
/*      */     } 
/*      */ 
/*      */     
/* 1397 */     return null;
/*      */   }
/*      */   
/* 1400 */   private static final float SELECT_THRESHOLD = (float)Math.cos(Math.toRadians(1.5D));
/* 1401 */   private static final float TOO_CLOSE_THRESHOLD = (float)Math.cos(Math.toRadians(1.0D));
/* 1402 */   private static final float SUPER_TOO_CLOSE_THRESHOLD = (float)Math.cos(Math.toRadians(0.3499999940395355D));
/*      */   
/*      */   private boolean shouldSelectHandle(Vector3d closestIntersectionDir, Vector3d closestIntersection, float closestDot, Vector3d newIntersectionDir, Vector3d newIntersection, float newDot, class_243 origin) {
/* 1405 */     if (newDot < SELECT_THRESHOLD) return false;
/*      */     
/* 1407 */     if (closestIntersectionDir != null) {
/* 1408 */       double tooCloseDot = closestIntersectionDir.dot((Vector3dc)newIntersectionDir);
/* 1409 */       if (tooCloseDot > SUPER_TOO_CLOSE_THRESHOLD)
/* 1410 */         return (newIntersection.distanceSquared(origin.field_1352, origin.field_1351, origin.field_1350) < closestIntersection.distanceSquared(origin.field_1352, origin.field_1351, origin.field_1350)); 
/* 1411 */       if (tooCloseDot > TOO_CLOSE_THRESHOLD) {
/* 1412 */         double tooCloseFactor = (tooCloseDot - TOO_CLOSE_THRESHOLD) / (SUPER_TOO_CLOSE_THRESHOLD - TOO_CLOSE_THRESHOLD);
/*      */         
/* 1414 */         if (newIntersection.distanceSquared(origin.field_1352, origin.field_1351, origin.field_1350) < closestIntersection.distanceSquared(origin.field_1352, origin.field_1351, origin.field_1350)) {
/* 1415 */           newDot = 1.0F - (1.0F - newDot) * (1.0F - (float)tooCloseFactor);
/*      */         } else {
/* 1417 */           closestDot = 1.0F - (1.0F - closestDot) * (1.0F - (float)tooCloseFactor);
/*      */         } 
/*      */       } 
/*      */     } 
/*      */     
/* 1422 */     return (newDot > closestDot);
/*      */   }
/*      */   
/*      */   private static void drawBox(class_287 bufferBuilder, Matrix4f matrix4f, float boxSize, int boxColour) {
/* 1426 */     float alpha = (boxColour >> 24 & 0xFF) / 255.0F;
/* 1427 */     float red = (boxColour >> 16 & 0xFF) / 255.0F;
/* 1428 */     float green = (boxColour >> 8 & 0xFF) / 255.0F;
/* 1429 */     float blue = (boxColour & 0xFF) / 255.0F;
/*      */     
/* 1431 */     float XF = 0.7F;
/* 1432 */     float YPF = 1.0F;
/* 1433 */     float YNF = 0.6F;
/* 1434 */     float ZF = 0.87F;
/*      */ 
/*      */     
/* 1437 */     bufferBuilder.method_22918(matrix4f, -boxSize, -boxSize, -boxSize).method_22915(red * 0.7F, green * 0.7F, blue * 0.7F, alpha);
/* 1438 */     bufferBuilder.method_22918(matrix4f, -boxSize, -boxSize, boxSize).method_22915(red * 0.7F, green * 0.7F, blue * 0.7F, alpha);
/* 1439 */     bufferBuilder.method_22918(matrix4f, -boxSize, boxSize, -boxSize).method_22915(red * 0.7F, green * 0.7F, blue * 0.7F, alpha);
/*      */     
/* 1441 */     bufferBuilder.method_22918(matrix4f, -boxSize, boxSize, boxSize).method_22915(red * 0.7F, green * 0.7F, blue * 0.7F, alpha);
/* 1442 */     bufferBuilder.method_22918(matrix4f, -boxSize, boxSize, -boxSize).method_22915(red * 0.7F, green * 0.7F, blue * 0.7F, alpha);
/* 1443 */     bufferBuilder.method_22918(matrix4f, -boxSize, -boxSize, boxSize).method_22915(red * 0.7F, green * 0.7F, blue * 0.7F, alpha);
/*      */ 
/*      */     
/* 1446 */     bufferBuilder.method_22918(matrix4f, -boxSize, boxSize, boxSize).method_22915(red * 0.87F, green * 0.87F, blue * 0.87F, alpha);
/* 1447 */     bufferBuilder.method_22918(matrix4f, -boxSize, -boxSize, boxSize).method_22915(red * 0.87F, green * 0.87F, blue * 0.87F, alpha);
/* 1448 */     bufferBuilder.method_22918(matrix4f, boxSize, boxSize, boxSize).method_22915(red * 0.87F, green * 0.87F, blue * 0.87F, alpha);
/*      */     
/* 1450 */     bufferBuilder.method_22918(matrix4f, boxSize, -boxSize, boxSize).method_22915(red * 0.87F, green * 0.87F, blue * 0.87F, alpha);
/* 1451 */     bufferBuilder.method_22918(matrix4f, boxSize, boxSize, boxSize).method_22915(red * 0.87F, green * 0.87F, blue * 0.87F, alpha);
/* 1452 */     bufferBuilder.method_22918(matrix4f, -boxSize, -boxSize, boxSize).method_22915(red * 0.87F, green * 0.87F, blue * 0.87F, alpha);
/*      */ 
/*      */     
/* 1455 */     bufferBuilder.method_22918(matrix4f, boxSize, -boxSize, boxSize).method_22915(red * 0.7F, green * 0.7F, blue * 0.7F, alpha);
/* 1456 */     bufferBuilder.method_22918(matrix4f, boxSize, -boxSize, -boxSize).method_22915(red * 0.7F, green * 0.7F, blue * 0.7F, alpha);
/* 1457 */     bufferBuilder.method_22918(matrix4f, boxSize, boxSize, boxSize).method_22915(red * 0.7F, green * 0.7F, blue * 0.7F, alpha);
/*      */     
/* 1459 */     bufferBuilder.method_22918(matrix4f, boxSize, boxSize, -boxSize).method_22915(red * 0.7F, green * 0.7F, blue * 0.7F, alpha);
/* 1460 */     bufferBuilder.method_22918(matrix4f, boxSize, boxSize, boxSize).method_22915(red * 0.7F, green * 0.7F, blue * 0.7F, alpha);
/* 1461 */     bufferBuilder.method_22918(matrix4f, boxSize, -boxSize, -boxSize).method_22915(red * 0.7F, green * 0.7F, blue * 0.7F, alpha);
/*      */ 
/*      */     
/* 1464 */     bufferBuilder.method_22918(matrix4f, boxSize, boxSize, -boxSize).method_22915(red * 0.87F, green * 0.87F, blue * 0.87F, alpha);
/* 1465 */     bufferBuilder.method_22918(matrix4f, boxSize, -boxSize, -boxSize).method_22915(red * 0.87F, green * 0.87F, blue * 0.87F, alpha);
/* 1466 */     bufferBuilder.method_22918(matrix4f, -boxSize, boxSize, -boxSize).method_22915(red * 0.87F, green * 0.87F, blue * 0.87F, alpha);
/*      */     
/* 1468 */     bufferBuilder.method_22918(matrix4f, -boxSize, -boxSize, -boxSize).method_22915(red * 0.87F, green * 0.87F, blue * 0.87F, alpha);
/* 1469 */     bufferBuilder.method_22918(matrix4f, -boxSize, boxSize, -boxSize).method_22915(red * 0.87F, green * 0.87F, blue * 0.87F, alpha);
/* 1470 */     bufferBuilder.method_22918(matrix4f, boxSize, -boxSize, -boxSize).method_22915(red * 0.87F, green * 0.87F, blue * 0.87F, alpha);
/*      */ 
/*      */     
/* 1473 */     bufferBuilder.method_22918(matrix4f, -boxSize, -boxSize, -boxSize).method_22915(red * 0.6F, green * 0.6F, blue * 0.6F, alpha);
/* 1474 */     bufferBuilder.method_22918(matrix4f, boxSize, -boxSize, -boxSize).method_22915(red * 0.6F, green * 0.6F, blue * 0.6F, alpha);
/* 1475 */     bufferBuilder.method_22918(matrix4f, -boxSize, -boxSize, boxSize).method_22915(red * 0.6F, green * 0.6F, blue * 0.6F, alpha);
/*      */     
/* 1477 */     bufferBuilder.method_22918(matrix4f, boxSize, -boxSize, boxSize).method_22915(red * 0.6F, green * 0.6F, blue * 0.6F, alpha);
/* 1478 */     bufferBuilder.method_22918(matrix4f, -boxSize, -boxSize, boxSize).method_22915(red * 0.6F, green * 0.6F, blue * 0.6F, alpha);
/* 1479 */     bufferBuilder.method_22918(matrix4f, boxSize, -boxSize, -boxSize).method_22915(red * 0.6F, green * 0.6F, blue * 0.6F, alpha);
/*      */ 
/*      */     
/* 1482 */     bufferBuilder.method_22918(matrix4f, -boxSize, boxSize, -boxSize).method_22915(red * 1.0F, green * 1.0F, blue * 1.0F, alpha);
/* 1483 */     bufferBuilder.method_22918(matrix4f, -boxSize, boxSize, boxSize).method_22915(red * 1.0F, green * 1.0F, blue * 1.0F, alpha);
/* 1484 */     bufferBuilder.method_22918(matrix4f, boxSize, boxSize, -boxSize).method_22915(red * 1.0F, green * 1.0F, blue * 1.0F, alpha);
/*      */     
/* 1486 */     bufferBuilder.method_22918(matrix4f, boxSize, boxSize, boxSize).method_22915(red * 1.0F, green * 1.0F, blue * 1.0F, alpha);
/* 1487 */     bufferBuilder.method_22918(matrix4f, boxSize, boxSize, -boxSize).method_22915(red * 1.0F, green * 1.0F, blue * 1.0F, alpha);
/* 1488 */     bufferBuilder.method_22918(matrix4f, -boxSize, boxSize, boxSize).method_22915(red * 1.0F, green * 1.0F, blue * 1.0F, alpha);
/*      */   }
/*      */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\gizmo\Gizmo.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */