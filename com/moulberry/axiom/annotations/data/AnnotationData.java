/*    */ package com.moulberry.axiom.annotations.data;
/*    */ 
/*    */ import net.minecraft.class_2540;
/*    */ import org.joml.Quaternionf;
/*    */ import org.joml.Vector3f;
/*    */ 
/*    */ 
/*    */ 
/*    */ public interface AnnotationData
/*    */ {
/*    */   void setPosition(Vector3f paramVector3f);
/*    */   
/*    */   static AnnotationData read(class_2540 friendlyByteBuf) {
/* 14 */     byte type = friendlyByteBuf.readByte();
/* 15 */     if (type == 0)
/* 16 */       return LineAnnotationData.read(friendlyByteBuf); 
/* 17 */     if (type == 1)
/* 18 */       return TextAnnotationData.read(friendlyByteBuf); 
/* 19 */     if (type == 2)
/* 20 */       return ImageAnnotationData.read(friendlyByteBuf); 
/* 21 */     if (type == 3)
/* 22 */       return FreehandOutlineAnnotationData.read(friendlyByteBuf); 
/* 23 */     if (type == 4)
/* 24 */       return LinesOutlineAnnotationData.read(friendlyByteBuf); 
/* 25 */     if (type == 5) {
/* 26 */       return BoxOutlineAnnotationData.read(friendlyByteBuf);
/*    */     }
/* 28 */     return null;
/*    */   }
/*    */   
/*    */   void setRotation(Quaternionf paramQuaternionf);
/*    */   
/*    */   void write(class_2540 paramclass_2540);
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\annotations\data\AnnotationData.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */