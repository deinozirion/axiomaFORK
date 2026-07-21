/*     */ package com.moulberry.axiom.utils;
/*     */ 
/*     */ import com.moulberry.axiom.collections.Position2FloatMap;
/*     */ import com.moulberry.axiom.collections.Position2ObjectMap;
/*     */ import com.moulberry.axiom.collections.PositionSet;
/*     */ import com.moulberry.axiom.collections.SimpleBlockWeightTracker;
/*     */ import com.moulberry.axiom.exceptions.FaultyImplementationError;
/*     */ import com.moulberry.axiomclientapi.funcinterfaces.TriIntConsumer;
/*     */ import java.util.Arrays;
/*     */ import java.util.Objects;
/*     */ import net.minecraft.class_2338;
/*     */ import net.minecraft.class_2680;
/*     */ 
/*     */ public class GaussianBlurTable
/*     */ {
/*     */   private final float[] table;
/*     */   
/*     */   public GaussianBlurTable(float stddev, float threshold) {
/*  19 */     if (stddev <= 0.0F) {
/*  20 */       this.table = new float[] { 1.0F };
/*     */     } else {
/*  22 */       stddev = Math.min(10.0F, stddev);
/*  23 */       threshold = Math.max(0.0F, Math.min(1.0F, threshold));
/*     */       
/*  25 */       float onePercentX = (float)Math.sqrt(-(2.0F * stddev * stddev) * Math.log(threshold * stddev * Math.sqrt(6.283185307179586D)));
/*  26 */       int radius = (int)Math.floor(onePercentX);
/*  27 */       radius = Math.min(16, radius);
/*     */       
/*  29 */       if (radius <= 0) {
/*  30 */         this.table = new float[] { 1.0F };
/*     */       } else {
/*  32 */         this.table = new float[radius * 2 + 1];
/*  33 */         for (int i = -radius; i <= radius; i++) {
/*  34 */           this.table[i + radius] = (float)(Math.exp(((-i * i) / 2.0F * stddev * stddev)) / stddev * Math.sqrt(6.283185307179586D));
/*     */         }
/*     */         
/*  37 */         float sum = 0.0F;
/*  38 */         for (float f : this.table) sum += f; 
/*  39 */         for (int j = 0; j < this.table.length; ) { this.table[j] = this.table[j] / sum; j++; }
/*     */       
/*     */       } 
/*     */     } 
/*     */   }
/*     */   public float[] getTable() {
/*  45 */     return this.table;
/*     */   }
/*     */   
/*     */   public boolean isSingleValued() {
/*  49 */     return (this.table.length == 1);
/*     */   }
/*     */   
/*     */   public void applyBlur(PositionSet input, Position2FloatMap output) {
/*  53 */     if (isSingleValued()) {
/*  54 */       input.forEach((x, y, z) -> output.add(x, y, z, 1.0F));
/*     */       
/*     */       return;
/*     */     } 
/*  58 */     int radius = this.table.length / 2;
/*  59 */     if (radius == 0) throw new FaultyImplementationError();
/*     */     
/*  61 */     Position2FloatMap smoothedX = new Position2FloatMap();
/*  62 */     input.forEach((x, y, z) -> {
/*     */           for (int i = -radius; i <= radius; i++)
/*     */             smoothedX.add(x + i, y, z, this.table[i + radius]); 
/*     */         });
/*  66 */     Position2FloatMap smoothedZ = new Position2FloatMap();
/*  67 */     smoothedX.forEachEntry((x, y, z, v) -> {
/*     */           for (int i = -radius; i <= radius; i++)
/*     */             smoothedZ.add(x, y, z + i, v * this.table[i + radius]); 
/*     */         });
/*  71 */     smoothedZ.forEachEntry((x, y, z, v) -> {
/*     */           for (int i = -radius; i <= radius; i++)
/*     */             output.add(x, y + i, z, v * this.table[i + radius]); 
/*     */         });
/*     */   }
/*     */   public void applyBlur(Position2FloatMap input, Position2FloatMap output) {
/*  77 */     if (isSingleValued()) {
/*  78 */       Objects.requireNonNull(output); input.forEachEntry(output::add);
/*     */       
/*     */       return;
/*     */     } 
/*  82 */     int radius = this.table.length / 2;
/*  83 */     if (radius == 0) throw new FaultyImplementationError();
/*     */     
/*  85 */     Position2FloatMap smoothedX = new Position2FloatMap();
/*  86 */     input.forEachEntry((x, y, z, v) -> {
/*     */           for (int i = -radius; i <= radius; i++)
/*     */             smoothedX.add(x + i, y, z, v * this.table[i + radius]); 
/*     */         });
/*  90 */     Position2FloatMap smoothedZ = new Position2FloatMap();
/*  91 */     smoothedX.forEachEntry((x, y, z, v) -> {
/*     */           for (int i = -radius; i <= radius; i++)
/*     */             smoothedZ.add(x, y, z + i, v * this.table[i + radius]); 
/*     */         });
/*  95 */     smoothedZ.forEachEntry((x, y, z, v) -> {
/*     */           for (int i = -radius; i <= radius; i++)
/*     */             output.add(x, y + i, z, v * this.table[i + radius]); 
/*     */         });
/*     */   }
/*     */   
/*     */   public void applyBlurCheckThreshold(Position2FloatMap input, Position2FloatMap output, float threshold, TriIntConsumer consumer) {
/* 102 */     if (isSingleValued()) {
/* 103 */       input.forEachEntry((x, y, z, v) -> {
/*     */             float currentValue = output.get(x, y, z);
/*     */             if (currentValue >= threshold) {
/*     */               return;
/*     */             }
/*     */             float newValue = output.add(x, y, z, v);
/*     */             if (newValue >= threshold) {
/*     */               consumer.accept(x, y, z);
/*     */             }
/*     */           });
/*     */       return;
/*     */     } 
/* 115 */     int radius = this.table.length / 2;
/* 116 */     if (radius == 0) throw new FaultyImplementationError();
/*     */     
/* 118 */     Position2FloatMap smoothedX = new Position2FloatMap();
/* 119 */     input.forEachEntry((x, y, z, v) -> {
/*     */           for (int i = -radius; i <= radius; i++)
/*     */             smoothedX.add(x + i, y, z, v * this.table[i + radius]); 
/*     */         });
/* 123 */     Position2FloatMap smoothedZ = new Position2FloatMap();
/* 124 */     smoothedX.forEachEntry((x, y, z, v) -> {
/*     */           for (int i = -radius; i <= radius; i++)
/*     */             smoothedZ.add(x, y, z + i, v * this.table[i + radius]); 
/*     */         });
/* 128 */     smoothedZ.forEachEntry((x, y, z, v) -> {
/*     */           for (int i = -radius; i <= radius; i++) {
/*     */             float s = v * this.table[i + radius];
/*     */             float newValue = output.add(x, y + i, z, s);
/*     */             if (newValue >= threshold && newValue - s < threshold) {
/*     */               consumer.accept(x, y + i, z);
/*     */             }
/*     */           } 
/*     */         });
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void applyBlurCheckThreshold(Position2ObjectMap<SimpleBlockWeightTracker> input, Position2ObjectMap<SimpleBlockWeightTracker> output, float threshold, BlockBlurConsumer consumer) {
/* 146 */     class_2338.class_2339 mutable = new class_2338.class_2339();
/*     */     
/* 148 */     if (isSingleValued()) {
/* 149 */       input.forEachEntry((x, y, z, v) -> {
/*     */             if (v.block() == null) {
/*     */               return;
/*     */             }
/*     */             
/*     */             SimpleBlockWeightTracker currentValue = (SimpleBlockWeightTracker)output.getOrCreate(x, y, z);
/*     */             
/*     */             float oldWeight = currentValue.totalWeight();
/*     */             
/*     */             class_2680 oldBlock = currentValue.block();
/*     */             
/*     */             currentValue.add(v);
/*     */             
/*     */             if (currentValue.totalWeight() >= threshold && (oldWeight < threshold || oldBlock != currentValue.block())) {
/*     */               consumer.accept((class_2338)mutable.method_10103(x, y, z), currentValue.block());
/*     */             }
/*     */           });
/*     */       return;
/*     */     } 
/* 168 */     int radius = this.table.length / 2;
/* 169 */     if (radius == 0) throw new FaultyImplementationError();
/*     */     
/* 171 */     Position2ObjectMap<SimpleBlockWeightTracker> smoothedX = SimpleBlockWeightTracker.createMap();
/* 172 */     input.forEachEntry((x, y, z, v) -> {
/*     */           if (v.block() == null)
/*     */             return;  for (int i = -radius; i <= radius; i++)
/*     */             ((SimpleBlockWeightTracker)smoothedX.getOrCreate(x + i, y, z)).add(v, this.table[i + radius]); 
/*     */         });
/* 177 */     Position2ObjectMap<SimpleBlockWeightTracker> smoothedZ = SimpleBlockWeightTracker.createMap();
/* 178 */     smoothedX.forEachEntry((x, y, z, v) -> {
/*     */           if (v.block() == null)
/*     */             return;  for (int i = -radius; i <= radius; i++)
/*     */             ((SimpleBlockWeightTracker)smoothedZ.getOrCreate(x, y, z + i)).add(v, this.table[i + radius]); 
/*     */         });
/* 183 */     smoothedZ.forEachEntry((x, y, z, v) -> {
/*     */           if (v.block() == null) {
/*     */             return;
/*     */           }
/*     */           for (int i = -radius; i <= radius; i++) {
/*     */             SimpleBlockWeightTracker currentValue = (SimpleBlockWeightTracker)output.getOrCreate(x, y + i, z);
/*     */             float oldWeight = currentValue.totalWeight();
/*     */             class_2680 oldBlock = currentValue.block();
/*     */             currentValue.add(v, this.table[i + radius]);
/*     */             if (currentValue.totalWeight() >= threshold && (oldWeight < threshold || oldBlock != currentValue.block())) {
/*     */               consumer.accept((class_2338)mutable.method_10103(x, y + i, z), currentValue.block());
/*     */             }
/*     */           } 
/*     */         });
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String toString() {
/* 204 */     return "GaussianBlurTable" + Arrays.toString(this.table);
/*     */   }
/*     */   
/*     */   public static interface BlockBlurConsumer {
/*     */     void accept(class_2338 param1class_2338, class_2680 param1class_2680);
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axio\\utils\GaussianBlurTable.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */