/*     */ package com.moulberry.axiom.render.annotations;
/*     */ import com.moulberry.axiom.annotations.AnnotationHistoryElement;
/*     */ import com.moulberry.axiom.annotations.AnnotationUpdateAction;
/*     */ import com.moulberry.axiom.annotations.data.AnnotationData;
/*     */ import com.moulberry.axiom.annotations.data.TextAnnotationData;
/*     */ import com.moulberry.axiom.core_rendering.AxiomRenderer;
/*     */ import com.moulberry.axiom.gizmo.Gizmo;
/*     */ import java.util.Objects;
/*     */ import java.util.UUID;
/*     */ import net.minecraft.class_2350;
/*     */ import net.minecraft.class_2374;
/*     */ import net.minecraft.class_243;
/*     */ import net.minecraft.class_276;
/*     */ import net.minecraft.class_310;
/*     */ import net.minecraft.class_327;
/*     */ import net.minecraft.class_4076;
/*     */ import net.minecraft.class_4184;
/*     */ import net.minecraft.class_4587;
/*     */ import net.minecraft.class_4597;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ import org.joml.Matrix4f;
/*     */ import org.joml.Quaternionf;
/*     */ import org.joml.Quaternionfc;
/*     */ import org.joml.Vector3f;
/*     */ 
/*     */ public class TextAnnotation implements Annotation {
/*     */   private final TextAnnotationData data;
/*     */   private final String[] splitText;
/*     */   private final Gizmo gizmo;
/*  30 */   private final Quaternionf additionalRotation = new Quaternionf();
/*     */   
/*     */   public TextAnnotation(TextAnnotationData data) {
/*  33 */     this.data = data;
/*  34 */     this.splitText = data.text().split("\n");
/*     */     
/*  36 */     this.gizmo = new Gizmo(new class_243(data.position()));
/*  37 */     this.gizmo.translationSnapping = 16;
/*  38 */     this.gizmo.enableRotation = true;
/*  39 */     this.gizmo.rotationSnapRadians = 0.017453292F;
/*     */   }
/*     */ 
/*     */   
/*     */   public AnnotationData getData() {
/*  44 */     return (AnnotationData)this.data;
/*     */   }
/*     */ 
/*     */   
/*     */   public class_4076 getMinSectionY() {
/*  49 */     return class_4076.method_18680((class_2374)new class_243(this.data.position()));
/*     */   }
/*     */ 
/*     */   
/*     */   public class_4076 getMaxSection() {
/*  54 */     return class_4076.method_18680((class_2374)new class_243(this.data.position()));
/*     */   }
/*     */   
/*     */   @Nullable
/*     */   public Gizmo getGizmo() {
/*  59 */     return this.gizmo;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void render(UUID uuid, class_4184 camera, float tickDelta, long time, class_4587 matrices, Matrix4f projection, class_276 renderTarget) {
/*     */     float directionXRot, directionYRot;
/*  67 */     switch (this.data.direction()) {
/*     */       case field_11036:
/*  69 */         directionXRot = -90.0F;
/*  70 */         directionYRot = this.data.fallbackYaw() - 180.0F;
/*     */         break;
/*     */       case field_11033:
/*  73 */         directionXRot = 90.0F;
/*  74 */         directionYRot = this.data.fallbackYaw() - 180.0F;
/*     */         break;
/*     */       default:
/*  77 */         directionXRot = 0.0F;
/*  78 */         directionYRot = this.data.direction().method_10144();
/*     */         break;
/*     */     } 
/*     */     
/*  82 */     Quaternionf quaternionf = new Quaternionf();
/*  83 */     switch (this.data.billboardMode()) { case 0:
/*  84 */         quaternionf.rotateYXZ(-0.017453292F * directionYRot, 0.017453292F * directionXRot, 0.0F); break;
/*  85 */       case 1: quaternionf.rotateYXZ(-0.017453292F * directionYRot, 0.017453292F * -camera.method_19329(), 0.0F); break;
/*  86 */       case 2: quaternionf.rotateYXZ(-0.017453292F * (camera.method_19330() - 180.0F), 0.017453292F * directionXRot, 0.0F); break;
/*  87 */       default: quaternionf.rotateYXZ(-0.017453292F * (camera.method_19330() - 180.0F), 0.017453292F * -camera.method_19329(), 0.0F);
/*     */         break; }
/*     */     
/*  90 */     Gizmo.GizmoRotation gizmoRotation = this.gizmo.popRotation();
/*  91 */     if (gizmoRotation != null && gizmoRotation.radians() != 0.0F) {
/*  92 */       Quaternionf inverse = (new Quaternionf((Quaternionfc)quaternionf)).invert();
/*  93 */       quaternionf.premul((Quaternionfc)this.additionalRotation);
/*  94 */       quaternionf.premul((Quaternionfc)gizmoRotation.toQuaternion());
/*     */       
/*  96 */       Quaternionf previousRotation = new Quaternionf((Quaternionfc)this.additionalRotation);
/*  97 */       quaternionf.mul((Quaternionfc)inverse, this.additionalRotation);
/*     */       
/*  99 */       if (!Objects.equals(previousRotation, this.additionalRotation)) {
/* 100 */         Annotations.push(new AnnotationHistoryElement((AnnotationUpdateAction)new AnnotationUpdateAction.RotateAnnotation(uuid, previousRotation), (AnnotationUpdateAction)new AnnotationUpdateAction.RotateAnnotation(uuid, new Quaternionf((Quaternionfc)this.additionalRotation))));
/*     */       
/*     */       }
/*     */     }
/*     */     else {
/*     */       
/* 106 */       quaternionf.premul((Quaternionfc)this.additionalRotation);
/*     */       
/* 108 */       Gizmo.GizmoRotation peeked = this.gizmo.peekGizmoRotation();
/* 109 */       if (peeked != null) {
/* 110 */         quaternionf.premul((Quaternionfc)peeked.toQuaternion());
/*     */       }
/*     */     } 
/*     */     
/* 114 */     if (!this.gizmo.isGrabbed()) {
/* 115 */       this.gizmo.moveToVecInstantly(new class_243(this.data.position()));
/* 116 */       this.additionalRotation.set((Quaternionfc)this.data.rotation());
/*     */     } 
/*     */ 
/*     */     
/* 120 */     matrices.method_22903();
/* 121 */     Vector3f position = this.gizmo.getInterpPosition().method_46409();
/* 122 */     matrices.method_22904(position.x - (camera.method_19326()).field_1352, position.y - (camera.method_19326()).field_1351, position.z - (camera.method_19326()).field_1350);
/* 123 */     matrices.method_22907(quaternionf);
/* 124 */     matrices.method_22905(this.data.scale() / 16.0F, -this.data.scale() / 16.0F, this.data.scale() / 16.0F);
/*     */     
/* 126 */     class_327 font = (class_310.method_1551()).field_1772;
/*     */     
/* 128 */     AxiomRenderer.setShaderColour(1.0F, 1.0F, 1.0F, 1.0F);
/*     */     
/* 130 */     for (int i = 0; i < this.splitText.length; i++) {
/* 131 */       String line = this.splitText[i];
/* 132 */       int width = font.method_1727(line);
/* 133 */       Objects.requireNonNull(font); Objects.requireNonNull(font); float y = (i * 9) - (this.splitText.length * 9) / 2.0F;
/* 134 */       font.method_27521(line, -width / 2.0F, y, this.data.colour(), this.data.shadow(), matrices
/* 135 */           .method_23760().method_23761(), (class_4597)class_310.method_1551().method_22940().method_23000(), class_327.class_6415.field_33995, 0, 15728880);
/*     */     } 
/*     */ 
/*     */ 
/*     */     
/* 140 */     matrices.method_22909();
/*     */   }
/*     */   
/*     */   public void sectionChanged() {}
/*     */   
/*     */   public void close() {}
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\render\annotations\TextAnnotation.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */