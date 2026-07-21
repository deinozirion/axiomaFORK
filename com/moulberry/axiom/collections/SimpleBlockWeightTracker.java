/*    */ package com.moulberry.axiom.collections;
/*    */ 
/*    */ import net.minecraft.class_2680;
/*    */ import org.jetbrains.annotations.Nullable;
/*    */ 
/*    */ public final class SimpleBlockWeightTracker {
/*    */   private class_2680 currentBlock;
/*    */   private float currentWeight;
/*    */   private float totalWeight;
/*    */   
/*    */   public static Position2ObjectMap<SimpleBlockWeightTracker> createMap() {
/* 12 */     return new Position2ObjectMap<>(k -> {
/*    */           SimpleBlockWeightTracker[] array = new SimpleBlockWeightTracker[4096];
/*    */           for (int i = 0; i < 4096; i++) {
/*    */             array[i] = new SimpleBlockWeightTracker();
/*    */           }
/*    */           return array;
/*    */         });
/*    */   }
/*    */   
/*    */   public SimpleBlockWeightTracker() {
/* 22 */     this.currentBlock = null;
/* 23 */     this.currentWeight = 0.0F;
/* 24 */     this.totalWeight = 0.0F;
/*    */   }
/*    */   
/*    */   public void add(SimpleBlockWeightTracker other) {
/* 28 */     this.totalWeight += other.totalWeight;
/* 29 */     if (this.currentBlock == other.currentBlock) {
/* 30 */       this.currentWeight += other.currentWeight;
/*    */     } else {
/* 32 */       this.currentWeight -= other.currentWeight;
/* 33 */       if (this.currentWeight <= 0.0F) {
/* 34 */         this.currentBlock = other.currentBlock;
/* 35 */         this.currentWeight = -this.currentWeight;
/*    */       } 
/*    */     } 
/*    */   }
/*    */   
/*    */   public void add(SimpleBlockWeightTracker other, float multiplier) {
/* 41 */     this.totalWeight += other.totalWeight * multiplier;
/* 42 */     if (this.currentBlock == other.currentBlock) {
/* 43 */       this.currentWeight += other.currentWeight * multiplier;
/*    */     } else {
/* 45 */       this.currentWeight -= other.currentWeight * multiplier;
/* 46 */       if (this.currentWeight <= 0.0F) {
/* 47 */         this.currentBlock = other.currentBlock;
/* 48 */         this.currentWeight = -this.currentWeight;
/*    */       } 
/*    */     } 
/*    */   }
/*    */   
/*    */   public void addWeight(class_2680 block, float weight) {
/* 54 */     this.totalWeight += weight;
/* 55 */     if (this.currentBlock == block) {
/* 56 */       this.currentWeight += weight;
/*    */     } else {
/* 58 */       this.currentWeight -= weight;
/* 59 */       if (this.currentWeight <= 0.0F) {
/* 60 */         this.currentBlock = block;
/* 61 */         this.currentWeight = -this.currentWeight;
/*    */       } 
/*    */     } 
/*    */   }
/*    */   
/*    */   public void addWeight(class_2680 block, float weight, float blockWeight) {
/* 67 */     this.totalWeight += weight;
/* 68 */     if (this.currentBlock == block) {
/* 69 */       this.currentWeight += blockWeight;
/*    */     } else {
/* 71 */       this.currentWeight -= blockWeight;
/* 72 */       if (this.currentWeight <= 0.0F) {
/* 73 */         this.currentBlock = block;
/* 74 */         this.currentWeight = -this.currentWeight;
/*    */       } 
/*    */     } 
/*    */   }
/*    */   
/*    */   public void weight(float weight) {
/* 80 */     this.totalWeight = weight;
/*    */   }
/*    */   @Nullable
/*    */   public class_2680 block() {
/* 84 */     return this.currentBlock;
/*    */   }
/*    */   
/*    */   public float totalWeight() {
/* 88 */     return this.totalWeight;
/*    */   }
/*    */   
/*    */   public float currentWeight() {
/* 92 */     return this.currentWeight;
/*    */   }
/*    */ 
/*    */   
/*    */   public String toString() {
/* 97 */     return "SimpleBlockWeightTracker[currentBlock=" + String.valueOf(this.currentBlock) + ", currentWeight=" + this.currentWeight + ", totalWeight=" + this.totalWeight + "]";
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\collections\SimpleBlockWeightTracker.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */