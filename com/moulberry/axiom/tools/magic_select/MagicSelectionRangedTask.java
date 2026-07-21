/*    */ package com.moulberry.axiom.tools.magic_select;
/*    */ 
/*    */ import com.moulberry.axiom.collections.Position2ByteMap;
/*    */ import com.moulberry.axiom.collections.PositionSet;
/*    */ import com.moulberry.axiom.mask.MaskElement;
/*    */ import com.moulberry.axiom.utils.IntWrapper;
/*    */ import it.unimi.dsi.fastutil.longs.LongArrayFIFOQueue;
/*    */ import net.minecraft.class_1937;
/*    */ import net.minecraft.class_2338;
/*    */ import net.minecraft.class_2680;
/*    */ 
/*    */ public class MagicSelectionRangedTask
/*    */   extends MagicSelectionTask {
/* 14 */   private final Position2ByteMap distanceMap = new Position2ByteMap();
/*    */   
/*    */   private final byte baseDistance;
/*    */   
/*    */   public MagicSelectionRangedTask(PositionSet positionSet, class_1937 world, class_2338 position, int compareMode, MaskElement maskElement, int distance, int propagationFlags) {
/* 19 */     super(positionSet, world, position, compareMode, maskElement, propagationFlags);
/*    */     
/* 21 */     if (distance > 5) distance = 5; 
/* 22 */     this.baseDistance = (byte)(distance + 1);
/*    */     
/* 24 */     this.distanceMap.put(position.method_10263(), position.method_10264(), position.method_10260(), this.baseDistance);
/*    */   }
/*    */ 
/*    */   
/*    */   public void fill(int until) {
/* 29 */     if (until < 0) throw new IllegalArgumentException(); 
/* 30 */     this.until = until;
/*    */     
/* 32 */     IntWrapper count = this.fillCount;
/* 33 */     LongArrayFIFOQueue toCheck = this.toCheck;
/*    */     
/* 35 */     boolean checkUp = ((this.propagationFlags & PROPAGATION_FLAG_UP) != 0);
/* 36 */     boolean checkDown = ((this.propagationFlags & PROPAGATION_FLAG_DOWN) != 0);
/* 37 */     boolean checkHorz = ((this.propagationFlags & PROPAGATION_FLAG_HORIZONTAL) != 0);
/*    */     
/* 39 */     if (!checkHorz) {
/* 40 */       while (!toCheck.isEmpty() && count.value < until) {
/* 41 */         long pos = toCheck.dequeueLong();
/* 42 */         int x = class_2338.method_10061(pos);
/* 43 */         int y = class_2338.method_10071(pos);
/* 44 */         int z = class_2338.method_10083(pos);
/* 45 */         byte distance = this.distanceMap.get(x, y, z);
/*    */         
/* 47 */         byte neighborDistance = (byte)(distance - 1);
/* 48 */         if (checkDown) {
/* 49 */           tryQueue(x, y - 1, z, neighborDistance);
/*    */         }
/* 51 */         if (checkUp) {
/* 52 */           tryQueue(x, y + 1, z, neighborDistance);
/*    */         }
/*    */       } 
/*    */       
/*    */       return;
/*    */     } 
/* 58 */     while (!toCheck.isEmpty() && count.value < until) {
/* 59 */       long pos = toCheck.dequeueLong();
/* 60 */       int x = class_2338.method_10061(pos);
/* 61 */       int y = class_2338.method_10071(pos);
/* 62 */       int z = class_2338.method_10083(pos);
/*    */       
/* 64 */       byte distance = this.distanceMap.get(x, y, z);
/*    */       
/* 66 */       byte neighborDistance = (byte)(distance - 1);
/* 67 */       tryQueue(x - 1, y, z, neighborDistance);
/* 68 */       tryQueue(x + 1, y, z, neighborDistance);
/* 69 */       tryQueue(x, y, z - 1, neighborDistance);
/* 70 */       tryQueue(x, y, z + 1, neighborDistance);
/* 71 */       if (checkDown) {
/* 72 */         tryQueue(x, y - 1, z, neighborDistance);
/*    */       }
/* 74 */       if (checkUp) {
/* 75 */         tryQueue(x, y + 1, z, neighborDistance);
/*    */       }
/*    */     } 
/*    */   }
/*    */   
/*    */   private void tryQueue(int x1, int y1, int z1, byte distance) {
/* 81 */     byte previousDistance = this.distanceMap.get(x1, y1, z1);
/* 82 */     if (distance > previousDistance) {
/* 83 */       if (previousDistance == 0) {
/* 84 */         class_2680 blockState = this.chunkProvider.get(x1, y1, z1);
/* 85 */         if (matches(blockState) && this.maskElement.test(this.maskContext.reset(), x1, y1, z1)) {
/* 86 */           if (this.fillCount.value >= this.until)
/*    */             return; 
/* 88 */           this.distanceMap.put(x1, y1, z1, this.baseDistance);
/* 89 */           this.toCheck.enqueue(class_2338.method_10064(x1, y1, z1));
/* 90 */           this.positionSet.add(x1, y1, z1);
/* 91 */           this.fillCount.value++;
/*    */           return;
/*    */         } 
/*    */       } 
/* 95 */       if (distance > 1) {
/* 96 */         this.distanceMap.put(x1, y1, z1, distance);
/* 97 */         this.toCheck.enqueue(class_2338.method_10064(x1, y1, z1));
/*    */       } 
/*    */     } 
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\tools\magic_select\MagicSelectionRangedTask.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */