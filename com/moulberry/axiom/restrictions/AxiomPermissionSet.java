/*    */ package com.moulberry.axiom.restrictions;
/*    */ 
/*    */ import java.util.EnumSet;
/*    */ 
/*    */ public class AxiomPermissionSet
/*    */ {
/*    */   public final EnumSet<AxiomPermission> explicitlyAllowed;
/*    */   public final EnumSet<AxiomPermission> explicitlyDenied;
/*  9 */   private EnumSet<AxiomPermission> calculated = null;
/*    */   
/* 11 */   public static AxiomPermissionSet ALL = new AxiomPermissionSet(EnumSet.of(AxiomPermission.ALL), EnumSet.noneOf(AxiomPermission.class));
/* 12 */   public static AxiomPermissionSet DEFAULT = new AxiomPermissionSet(EnumSet.of(AxiomPermission.DEFAULT), EnumSet.noneOf(AxiomPermission.class));
/* 13 */   public static AxiomPermissionSet NONE = new AxiomPermissionSet(EnumSet.noneOf(AxiomPermission.class), EnumSet.allOf(AxiomPermission.class));
/*    */   
/*    */   public AxiomPermissionSet(EnumSet<AxiomPermission> explicitlyAllowed, EnumSet<AxiomPermission> explicitlyDenied) {
/* 16 */     this.explicitlyAllowed = explicitlyAllowed;
/* 17 */     this.explicitlyDenied = explicitlyDenied;
/*    */   }
/*    */   
/*    */   public boolean contains(AxiomPermission axiomPermission) {
/* 21 */     if (this.calculated == null) {
/* 22 */       calculate();
/*    */     }
/* 24 */     return this.calculated.contains(axiomPermission);
/*    */   }
/*    */   
/*    */   public boolean containsAll(EnumSet<AxiomPermission> permissions) {
/* 28 */     if (this.calculated == null) {
/* 29 */       calculate();
/*    */     }
/* 31 */     return this.calculated.containsAll(permissions);
/*    */   }
/*    */   
/*    */   public boolean containsAll(AxiomPermissionSet permissionSet) {
/* 35 */     if (this.calculated == null) {
/* 36 */       calculate();
/*    */     }
/* 38 */     if (permissionSet.calculated == null) {
/* 39 */       permissionSet.calculate();
/*    */     }
/* 41 */     return this.calculated.containsAll(permissionSet.calculated);
/*    */   }
/*    */   
/*    */   public boolean containsAllButIgnore(AxiomPermissionSet permissionSet, EnumSet<AxiomPermission> ignored) {
/* 45 */     if (this.calculated == null) {
/* 46 */       calculate();
/*    */     }
/* 48 */     if (permissionSet.calculated == null) {
/* 49 */       permissionSet.calculate();
/*    */     }
/* 51 */     EnumSet<AxiomPermission> thisCopy = EnumSet.copyOf(this.calculated);
/* 52 */     EnumSet<AxiomPermission> otherCopy = EnumSet.copyOf(permissionSet.calculated);
/* 53 */     thisCopy.removeAll(ignored);
/* 54 */     otherCopy.removeAll(ignored);
/* 55 */     return thisCopy.containsAll(otherCopy);
/*    */   }
/*    */   
/* 58 */   private static final AxiomPermission[] PERMISSIONS = AxiomPermission.values();
/*    */   
/*    */   private void calculate() {
/* 61 */     if (this.explicitlyAllowed.contains(AxiomPermission.ALL)) {
/* 62 */       this.calculated = EnumSet.allOf(AxiomPermission.class);
/*    */       
/*    */       return;
/*    */     } 
/* 66 */     this.calculated = EnumSet.noneOf(AxiomPermission.class);
/* 67 */     for (AxiomPermission value : PERMISSIONS) {
/* 68 */       if (this.explicitlyAllowed.contains(value)) {
/* 69 */         this.calculated.add(value);
/* 70 */       } else if (!this.explicitlyDenied.contains(value) && value.parent != null && 
/* 71 */         this.calculated.contains(value.parent)) {
/* 72 */         this.calculated.add(value);
/*    */       } 
/*    */     } 
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\restrictions\AxiomPermissionSet.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */