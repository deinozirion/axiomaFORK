/*    */ package com.moulberry.axiom.render.annotations;
/*    */ 
/*    */ import com.moulberry.axiom.annotations.data.AnnotationData;
/*    */ import com.moulberry.axiom.annotations.data.ImageAnnotationData;
/*    */ import com.moulberry.axiom.annotations.data.LineAnnotationData;
/*    */ import com.moulberry.axiom.annotations.data.OutlineAnnotationData;
/*    */ import com.moulberry.axiom.annotations.data.TextAnnotationData;
/*    */ import com.moulberry.axiom.gizmo.Gizmo;
/*    */ import java.util.UUID;
/*    */ import net.minecraft.class_276;
/*    */ import net.minecraft.class_4076;
/*    */ import net.minecraft.class_4184;
/*    */ import net.minecraft.class_4587;
/*    */ import org.jetbrains.annotations.Nullable;
/*    */ import org.joml.Matrix4f;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public interface Annotation
/*    */ {
/*    */   AnnotationData getData();
/*    */   
/*    */   class_4076 getMinSectionY();
/*    */   
/*    */   class_4076 getMaxSection();
/*    */   
/*    */   default boolean renderPost() {
/* 32 */     return false;
/*    */   } @Nullable
/*    */   Gizmo getGizmo(); void render(UUID paramUUID, class_4184 paramclass_4184, float paramFloat, long paramLong, class_4587 paramclass_4587, Matrix4f paramMatrix4f, class_276 paramclass_276); void sectionChanged(); void close();
/*    */   @Nullable
/*    */   static Annotation fromData(AnnotationData annotationData) {
/* 37 */     if (annotationData instanceof LineAnnotationData) { LineAnnotationData lineAnnotationData = (LineAnnotationData)annotationData;
/* 38 */       return new LineAnnotation(lineAnnotationData); }
/* 39 */      if (annotationData instanceof TextAnnotationData) { TextAnnotationData textAnnotationData = (TextAnnotationData)annotationData;
/* 40 */       return new TextAnnotation(textAnnotationData); }
/* 41 */      if (annotationData instanceof ImageAnnotationData) { ImageAnnotationData imageAnnotationData = (ImageAnnotationData)annotationData;
/* 42 */       return new ImageAnnotation(imageAnnotationData); }
/* 43 */      if (annotationData instanceof OutlineAnnotationData) { OutlineAnnotationData outlineAnnotationData = (OutlineAnnotationData)annotationData;
/* 44 */       return new OutlineAnnotation(outlineAnnotationData); }
/*    */     
/* 46 */     return null;
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\render\annotations\Annotation.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */