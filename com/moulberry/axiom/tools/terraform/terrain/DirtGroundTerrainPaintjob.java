/*    */ package com.moulberry.axiom.tools.terraform.terrain;
/*    */ 
/*    */ import com.moulberry.axiom.collections.Position2ByteMap;
/*    */ import com.moulberry.axiom.tools.terraform.ClentaminatorPaintjob;
/*    */ import java.util.concurrent.ThreadLocalRandom;
/*    */ import net.minecraft.class_1922;
/*    */ import net.minecraft.class_2246;
/*    */ import net.minecraft.class_2680;
/*    */ 
/*    */ public class DirtGroundTerrainPaintjob
/*    */   implements ClentaminatorPaintjob
/*    */ {
/* 13 */   private static final class_2680 COARSE_DIRT = class_2246.field_10253.method_9564();
/* 14 */   private static final class_2680 DIRT = class_2246.field_10566.method_9564();
/* 15 */   private static final class_2680 PACKED_MUD = class_2246.field_37556.method_9564();
/*    */   
/* 17 */   private final Position2ByteMap wave = new Position2ByteMap((byte)3);
/*    */ 
/*    */   
/*    */   public class_2680 paint(class_1922 blockGetter, class_2680 current, int x, int y, int z) {
/* 21 */     byte waveValue = this.wave.get(x, y, z);
/* 22 */     if (waveValue == 0)
/* 23 */       return DIRT; 
/* 24 */     if (waveValue == 1) {
/* 25 */       if (ThreadLocalRandom.current().nextBoolean()) {
/* 26 */         propagate(x, y, z, (byte)1);
/* 27 */         return PACKED_MUD;
/*    */       } 
/* 29 */       return DIRT;
/*    */     } 
/* 31 */     if (waveValue == 2) {
/* 32 */       if (ThreadLocalRandom.current().nextBoolean()) {
/* 33 */         propagate(x, y, z, (byte)2);
/* 34 */         return COARSE_DIRT;
/*    */       } 
/* 36 */       return DIRT;
/*    */     } 
/*    */     
/* 39 */     int random = ThreadLocalRandom.current().nextInt(4);
/* 40 */     if (random == 0) {
/* 41 */       propagate(x, y, z, (byte)1);
/* 42 */       return PACKED_MUD;
/* 43 */     }  if (random == 1) {
/* 44 */       propagate(x, y, z, (byte)2);
/* 45 */       return COARSE_DIRT;
/*    */     } 
/* 47 */     return DIRT;
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   private void propagate(int x, int y, int z, byte v) {
/* 53 */     for (int xo = -1; xo <= 1; xo++) {
/* 54 */       for (int yo = -1; yo <= 1; yo++) {
/* 55 */         for (int zo = -1; zo <= 1; zo++) {
/* 56 */           if (xo == 0 || zo == 0)
/* 57 */             this.wave.binaryAnd(x + xo, y + yo, z + zo, v); 
/*    */         } 
/*    */       } 
/*    */     } 
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\tools\terraform\terrain\DirtGroundTerrainPaintjob.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */