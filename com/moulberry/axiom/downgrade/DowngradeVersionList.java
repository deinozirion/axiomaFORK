/*    */ package com.moulberry.axiom.downgrade;
/*    */ import com.moulberry.axiom.utils.DFUHelper;
/*    */ import java.util.ArrayList;
/*    */ import java.util.Comparator;
/*    */ import java.util.HashSet;
/*    */ import java.util.List;
/*    */ import java.util.Set;
/*    */ import org.jetbrains.annotations.Nullable;
/*    */ 
/*    */ public class DowngradeVersionList {
/* 11 */   private static List<DowngradeVersion> versions = new ArrayList<>();
/* 12 */   private static String[] versionStrings = null;
/*    */   static {
/* 14 */     int currentDataVersion = DFUHelper.DATA_VERSION;
/*    */     
/* 16 */     DowngradeVersion currentVersion = null;
/* 17 */     for (DowngradeVersion value : DowngradeVersion.values()) {
/* 18 */       if (value.getMinDataVersion() <= currentDataVersion && currentDataVersion <= value.getMaxDataVersion()) {
/* 19 */         currentVersion = value;
/*    */         
/*    */         break;
/*    */       } 
/*    */     } 
/* 24 */     if (currentVersion != null) {
/* 25 */       Set<DowngradeVersion> allVersions = new HashSet<>();
/* 26 */       Set<DowngradeVersion> newVersions = new HashSet<>();
/* 27 */       Set<DowngradeVersion> iterVersions = new HashSet<>();
/* 28 */       allVersions.add(currentVersion);
/* 29 */       newVersions.add(currentVersion);
/*    */       
/* 31 */       while (!newVersions.isEmpty()) {
/* 32 */         iterVersions.clear();
/* 33 */         iterVersions.addAll(newVersions);
/* 34 */         newVersions.clear();
/*    */         
/* 36 */         for (DowngradeVersion iterVersion : iterVersions) {
/* 37 */           for (DowngradeVersion v : iterVersion.getDowngradeMap().keySet()) {
/* 38 */             if (allVersions.add(v)) newVersions.add(v);
/*    */           
/*    */           } 
/*    */         } 
/*    */       } 
/* 43 */       versions.addAll(allVersions);
/* 44 */       versions.sort(Comparator.comparingInt(v -> -v.getMinDataVersion()));
/*    */       
/* 46 */       versionStrings = new String[versions.size()];
/* 47 */       for (int i = 0; i < versions.size(); i++) {
/* 48 */         versionStrings[i] = ((DowngradeVersion)versions.get(i)).getVersionString();
/*    */       }
/*    */     } 
/*    */   }
/*    */ 
/*    */   
/*    */   public static List<DowngradeVersion> getVersions() {
/* 55 */     return versions;
/*    */   }
/*    */   @Nullable
/*    */   public static String[] getVersionStrings() {
/* 59 */     return versionStrings;
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\downgrade\DowngradeVersionList.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */