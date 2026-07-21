/*    */ package com.moulberry.axiom.tools.terraform.terrain;
/*    */ 
/*    */ import com.moulberry.axiom.collections.Position2ByteMap;
/*    */ import com.moulberry.axiom.tools.terraform.ClentaminatorPaintjob;
/*    */ import java.util.concurrent.ThreadLocalRandom;
/*    */ import net.minecraft.class_1922;
/*    */ import net.minecraft.class_2246;
/*    */ import net.minecraft.class_2338;
/*    */ import net.minecraft.class_2680;
/*    */ 
/*    */ public class GravelGroundTerrainPaintjob
/*    */   implements ClentaminatorPaintjob
/*    */ {
/* 14 */   private static final class_2680 STONE = class_2246.field_10340.method_9564();
/* 15 */   private static final class_2680 GRAVEL = class_2246.field_10255.method_9564();
/* 16 */   private static final class_2680 COBBLESTONE = class_2246.field_10445.method_9564();
/*    */ 
/*    */   
/* 19 */   private static final class_2680 ANDESITE = class_2246.field_10115.method_9564();
/*    */   
/* 21 */   private final class_2338.class_2339 mutableBlockPos = new class_2338.class_2339();
/* 22 */   private final Position2ByteMap wave = new Position2ByteMap((byte)3);
/*    */ 
/*    */   
/*    */   public class_2680 paint(class_1922 blockGetter, class_2680 current, int x, int y, int z) {
/* 26 */     byte waveValue = this.wave.get(x, y, z);
/* 27 */     if (waveValue == 0) {
/* 28 */       if (blockGetter.method_8320((class_2338)this.mutableBlockPos.method_10103(x, y - 1, z)).method_26215()) {
/* 29 */         return ANDESITE;
/*    */       }
/* 31 */       return GRAVEL;
/* 32 */     }  if (waveValue == 1) {
/* 33 */       if (ThreadLocalRandom.current().nextBoolean()) {
/* 34 */         propagate(x, y, z, (byte)1);
/* 35 */         return COBBLESTONE;
/*    */       } 
/* 37 */       if (blockGetter.method_8320((class_2338)this.mutableBlockPos.method_10103(x, y - 1, z)).method_26215()) {
/* 38 */         return ANDESITE;
/*    */       }
/* 40 */       return GRAVEL;
/*    */     } 
/* 42 */     if (waveValue == 2) {
/* 43 */       if (ThreadLocalRandom.current().nextBoolean()) {
/* 44 */         propagate(x, y, z, (byte)2);
/* 45 */         return STONE;
/*    */       } 
/* 47 */       if (blockGetter.method_8320((class_2338)this.mutableBlockPos.method_10103(x, y - 1, z)).method_26215()) {
/* 48 */         return ANDESITE;
/*    */       }
/* 50 */       return GRAVEL;
/*    */     } 
/*    */     
/* 53 */     int random = ThreadLocalRandom.current().nextInt(4);
/* 54 */     if (random == 0) {
/* 55 */       propagate(x, y, z, (byte)1);
/* 56 */       return COBBLESTONE;
/* 57 */     }  if (random == 1) {
/* 58 */       propagate(x, y, z, (byte)2);
/* 59 */       return STONE;
/*    */     } 
/* 61 */     if (blockGetter.method_8320((class_2338)this.mutableBlockPos.method_10103(x, y - 1, z)).method_26215()) {
/* 62 */       return ANDESITE;
/*    */     }
/* 64 */     return GRAVEL;
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   private void propagate(int x, int y, int z, byte v) {
/* 70 */     for (int xo = -1; xo <= 1; xo++) {
/* 71 */       for (int yo = -1; yo <= 1; yo++) {
/* 72 */         for (int zo = -1; zo <= 1; zo++) {
/* 73 */           if (xo == 0 || zo == 0)
/* 74 */             this.wave.binaryAnd(x + xo, y + yo, z + zo, v); 
/*    */         } 
/*    */       } 
/*    */     } 
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\tools\terraform\terrain\GravelGroundTerrainPaintjob.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */