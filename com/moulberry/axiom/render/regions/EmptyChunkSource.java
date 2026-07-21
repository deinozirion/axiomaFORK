/*    */ package com.moulberry.axiom.render.regions;
/*    */ 
/*    */ import java.util.function.BooleanSupplier;
/*    */ import net.minecraft.class_1922;
/*    */ import net.minecraft.class_2791;
/*    */ import net.minecraft.class_2802;
/*    */ import net.minecraft.class_2806;
/*    */ import net.minecraft.class_2823;
/*    */ import net.minecraft.class_3568;
/*    */ import org.jetbrains.annotations.Nullable;
/*    */ 
/*    */ public class EmptyChunkSource
/*    */   extends class_2802 {
/*    */   private final class_1922 level;
/*    */   private final class_3568 lightEngine;
/*    */   
/*    */   public EmptyChunkSource(class_1922 level) {
/* 18 */     this.level = level;
/* 19 */     this.lightEngine = new class_3568((class_2823)this, false, false);
/*    */   }
/*    */   
/*    */   @Nullable
/*    */   public class_2791 method_12121(int i, int j, class_2806 chunkStatus, boolean bl) {
/* 24 */     return null;
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public void method_12127(BooleanSupplier booleanSupplier, boolean bl) {}
/*    */ 
/*    */   
/*    */   public String method_12122() {
/* 33 */     return "0, 0";
/*    */   }
/*    */ 
/*    */   
/*    */   public int method_14151() {
/* 38 */     return 0;
/*    */   }
/*    */ 
/*    */   
/*    */   public class_3568 method_12130() {
/* 43 */     return this.lightEngine;
/*    */   }
/*    */ 
/*    */   
/*    */   public class_1922 method_16399() {
/* 48 */     return this.level;
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\render\regions\EmptyChunkSource.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */