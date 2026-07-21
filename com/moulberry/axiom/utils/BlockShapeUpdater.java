/*    */ package com.moulberry.axiom.utils;
/*    */ 
/*    */ import net.minecraft.class_2248;
/*    */ import net.minecraft.class_247;
/*    */ import net.minecraft.class_259;
/*    */ import net.minecraft.class_265;
/*    */ import net.minecraft.class_2680;
/*    */ import net.minecraft.class_2741;
/*    */ import net.minecraft.class_2769;
/*    */ import net.minecraft.class_3481;
/*    */ import net.minecraft.class_4778;
/*    */ 
/*    */ public class BlockShapeUpdater
/*    */ {
/* 15 */   private static final class_265 TEST_SHAPE_POST = class_2248.method_9541(7.0D, 0.0D, 7.0D, 9.0D, 16.0D, 9.0D);
/* 16 */   private static final class_265 TEST_SHAPE_NORTH = class_2248.method_9541(7.0D, 0.0D, 0.0D, 9.0D, 16.0D, 9.0D);
/* 17 */   private static final class_265 TEST_SHAPE_SOUTH = class_2248.method_9541(7.0D, 0.0D, 7.0D, 9.0D, 16.0D, 16.0D);
/* 18 */   private static final class_265 TEST_SHAPE_WEST = class_2248.method_9541(0.0D, 0.0D, 7.0D, 9.0D, 16.0D, 9.0D);
/* 19 */   private static final class_265 TEST_SHAPE_EAST = class_2248.method_9541(7.0D, 0.0D, 7.0D, 16.0D, 16.0D, 9.0D);
/*    */ 
/*    */   
/*    */   public static class_2680 updateWallSides(class_2680 current, class_265 aboveVoxelShape, boolean north, boolean east, boolean south, boolean west) {
/* 23 */     current = (class_2680)current.method_11657((class_2769)class_2741.field_22175, (Comparable)getWallSide(north, aboveVoxelShape, TEST_SHAPE_NORTH));
/* 24 */     current = (class_2680)current.method_11657((class_2769)class_2741.field_22174, (Comparable)getWallSide(east, aboveVoxelShape, TEST_SHAPE_EAST));
/* 25 */     current = (class_2680)current.method_11657((class_2769)class_2741.field_22176, (Comparable)getWallSide(south, aboveVoxelShape, TEST_SHAPE_SOUTH));
/* 26 */     return (class_2680)current.method_11657((class_2769)class_2741.field_22177, (Comparable)getWallSide(west, aboveVoxelShape, TEST_SHAPE_WEST));
/*    */   }
/*    */   
/*    */   private static class_4778 getWallSide(boolean isSide, class_265 aboveVoxelShape, class_265 testShape) {
/* 30 */     if (isSide) {
/* 31 */       return isCovered(aboveVoxelShape, testShape) ? class_4778.field_22180 : class_4778.field_22179;
/*    */     }
/* 33 */     return class_4778.field_22178;
/*    */   }
/*    */ 
/*    */   
/*    */   public static class_2680 updateWallUp(class_2680 current, class_2680 above, class_265 aboveVoxelShape) {
/* 38 */     if (above.method_26204() instanceof net.minecraft.class_2544 && ((Boolean)above.method_11654((class_2769)class_2741.field_12519)).booleanValue()) {
/* 39 */       return (class_2680)current.method_11657((class_2769)class_2741.field_12519, Boolean.valueOf(true));
/*    */     }
/* 41 */     class_4778 northWall = (class_4778)current.method_11654((class_2769)class_2741.field_22175);
/* 42 */     class_4778 southWall = (class_4778)current.method_11654((class_2769)class_2741.field_22176);
/* 43 */     class_4778 eastWall = (class_4778)current.method_11654((class_2769)class_2741.field_22174);
/* 44 */     class_4778 westWall = (class_4778)current.method_11654((class_2769)class_2741.field_22177);
/* 45 */     boolean noSouth = (southWall == class_4778.field_22178);
/* 46 */     boolean noWest = (westWall == class_4778.field_22178);
/* 47 */     boolean noEast = (eastWall == class_4778.field_22178);
/* 48 */     boolean noNorth = (northWall == class_4778.field_22178);
/* 49 */     if ((noNorth && noSouth && noWest && noEast) || noNorth != noSouth || noWest != noEast) {
/* 50 */       return (class_2680)current.method_11657((class_2769)class_2741.field_12519, Boolean.valueOf(true));
/*    */     }
/* 52 */     boolean centerWall = ((northWall == class_4778.field_22180 && southWall == class_4778.field_22180) || (eastWall == class_4778.field_22180 && westWall == class_4778.field_22180));
/* 53 */     if (centerWall) {
/* 54 */       return (class_2680)current.method_11657((class_2769)class_2741.field_12519, Boolean.valueOf(false));
/*    */     }
/*    */     
/* 57 */     boolean raised = (above.method_26164(class_3481.field_22276) || isCovered(aboveVoxelShape, TEST_SHAPE_POST));
/* 58 */     return (class_2680)current.method_11657((class_2769)class_2741.field_12519, Boolean.valueOf(raised));
/*    */   }
/*    */   
/*    */   private static boolean isCovered(class_265 voxelShape, class_265 testShape) {
/* 62 */     return !class_259.method_1074(testShape, voxelShape, class_247.field_16886);
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axio\\utils\BlockShapeUpdater.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */