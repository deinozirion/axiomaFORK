/*    */ package com.moulberry.axiom.downgrade;
/*    */ 
/*    */ import com.moulberry.axiom.utils.DFUHelper;
/*    */ import java.util.HashSet;
/*    */ import java.util.Set;
/*    */ import net.minecraft.class_2248;
/*    */ import net.minecraft.class_2259;
/*    */ import net.minecraft.class_7923;
/*    */ import org.jetbrains.annotations.Nullable;
/*    */ 
/*    */ 
/*    */ public class BlockVersionCompatibility
/*    */ {
/*    */   private static DowngradeVersion latestVersion;
/*    */   
/*    */   static {
/* 17 */     DowngradeVersion lastVersion = DowngradeVersion.values()[(DowngradeVersion.values()).length - 1];
/* 18 */     if (lastVersion.getMaxDataVersion() < DFUHelper.DATA_VERSION) {
/* 19 */       latestVersion = null;
/*    */     } else {
/* 21 */       latestVersion = lastVersion;
/*    */     } 
/* 23 */   } private static DowngradeVersion compatibilityLevel = latestVersion;
/*    */ 
/*    */   
/* 26 */   private static Set<class_2248> currentInvalidBlocks = Set.of();
/*    */   
/*    */   public static boolean isCompatible(class_2248 block) {
/* 29 */     if (compatibilityLevel == latestVersion) {
/* 30 */       return true;
/*    */     }
/* 32 */     return !currentInvalidBlocks.contains(block);
/*    */   }
/*    */   
/*    */   @Nullable
/*    */   public static DowngradeVersion getCompatibilityLevel() {
/* 37 */     return compatibilityLevel;
/*    */   }
/*    */   
/*    */   public static void setCompatibilityLevel(DowngradeVersion downgradeVersion) {
/* 41 */     compatibilityLevel = downgradeVersion;
/*    */     
/* 43 */     Downgrader downgrader = new Downgrader(downgradeVersion);
/*    */     
/* 45 */     currentInvalidBlocks = new HashSet<>();
/*    */     
/* 47 */     for (class_2248 block : class_7923.field_41175) {
/* 48 */       String serialized = class_2259.method_9685(block.method_9564());
/* 49 */       String downgraded = downgrader.downgrade(serialized);
/* 50 */       if (downgraded == null || downgraded.startsWith("?"))
/* 51 */         currentInvalidBlocks.add(block); 
/*    */     } 
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\downgrade\BlockVersionCompatibility.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */