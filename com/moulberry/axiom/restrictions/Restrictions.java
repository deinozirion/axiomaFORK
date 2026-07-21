/*     */ package com.moulberry.axiom.restrictions;
/*     */ 
/*     */ import com.moulberry.axiom.utils.Box;
/*     */ import java.util.ArrayList;
/*     */ import java.util.EnumSet;
/*     */ import java.util.LinkedHashMap;
/*     */ import java.util.List;
/*     */ import java.util.Map;
/*     */ import java.util.Objects;
/*     */ import net.minecraft.class_2338;
/*     */ import net.minecraft.class_2540;
/*     */ 
/*     */ 
/*     */ public class Restrictions
/*     */ {
/*  16 */   private static final Map<String, AxiomPermission> PERMISSION_BY_NAME = new LinkedHashMap<>();
/*     */   static {
/*  18 */     for (AxiomPermission value : AxiomPermission.values()) {
/*  19 */       PERMISSION_BY_NAME.put(value.name, value);
/*     */     }
/*     */   }
/*     */   
/*  23 */   public EnumSet<AxiomPermission> allowedPermissions = EnumSet.of(AxiomPermission.DEFAULT);
/*  24 */   public EnumSet<AxiomPermission> deniedPermissions = EnumSet.noneOf(AxiomPermission.class);
/*  25 */   public int infiniteReachLimit = -1;
/*  26 */   public List<Box> bounds = new ArrayList<>();
/*  27 */   public Box globalBounds = null;
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Restrictions(class_2540 friendlyByteBuf) {
/*  33 */     this.allowedPermissions = EnumSet.noneOf(AxiomPermission.class);
/*  34 */     int allowedPermissionCount = friendlyByteBuf.method_10816();
/*  35 */     for (int i = 0; i < allowedPermissionCount; i++) {
/*  36 */       String name = friendlyByteBuf.method_19772();
/*     */       
/*  38 */       AxiomPermission permission = PERMISSION_BY_NAME.get(name);
/*  39 */       if (permission != null) {
/*  40 */         this.allowedPermissions.add(permission);
/*     */       }
/*     */     } 
/*     */     
/*  44 */     this.deniedPermissions = EnumSet.noneOf(AxiomPermission.class);
/*  45 */     int disallowedPermissionCount = friendlyByteBuf.method_10816();
/*  46 */     for (int j = 0; j < disallowedPermissionCount; j++) {
/*  47 */       String name = friendlyByteBuf.method_19772();
/*     */       
/*  49 */       AxiomPermission permission = PERMISSION_BY_NAME.get(name);
/*  50 */       if (permission != null) {
/*  51 */         this.deniedPermissions.add(permission);
/*     */       }
/*     */     } 
/*     */     
/*  55 */     this.infiniteReachLimit = friendlyByteBuf.readInt();
/*     */     
/*  57 */     int count = friendlyByteBuf.method_10816();
/*  58 */     if (count <= 0) {
/*  59 */       this.bounds = List.of();
/*  60 */       this.globalBounds = null;
/*     */     } else {
/*  62 */       this.bounds = new ArrayList<>();
/*     */       
/*  64 */       class_2338 globalMin = null;
/*  65 */       class_2338 globalMax = null;
/*     */       
/*  67 */       for (int k = 0; k < count; k++) {
/*  68 */         class_2338 one = friendlyByteBuf.method_10811();
/*  69 */         class_2338 two = friendlyByteBuf.method_10811();
/*     */         
/*  71 */         int minX = Math.min(one.method_10263(), two.method_10263());
/*  72 */         int minY = Math.min(one.method_10264(), two.method_10264());
/*  73 */         int minZ = Math.min(one.method_10260(), two.method_10260());
/*  74 */         int maxX = Math.max(one.method_10263(), two.method_10263());
/*  75 */         int maxY = Math.max(one.method_10264(), two.method_10264());
/*  76 */         int maxZ = Math.max(one.method_10260(), two.method_10260());
/*     */         
/*  78 */         if (globalMin == null) {
/*  79 */           globalMin = new class_2338(minX, minY, minZ);
/*  80 */           globalMax = new class_2338(maxX, maxY, maxZ);
/*     */         
/*     */         }
/*     */         else {
/*     */           
/*  85 */           globalMin = new class_2338(Math.min(minX, globalMin.method_10263()), Math.min(minY, globalMin.method_10264()), Math.min(minZ, globalMin.method_10260()));
/*     */ 
/*     */ 
/*     */ 
/*     */           
/*  90 */           globalMax = new class_2338(Math.max(maxX, globalMax.method_10263()), Math.max(maxY, globalMax.method_10264()), Math.max(maxZ, globalMax.method_10260()));
/*     */         } 
/*     */ 
/*     */         
/*  94 */         this.bounds.add(new Box(new class_2338(minX, minY, minZ), new class_2338(maxX, maxY, maxZ)));
/*     */       } 
/*     */ 
/*     */ 
/*     */       
/*  99 */       this.globalBounds = new Box(globalMin, globalMax);
/*     */     } 
/*     */   }
/*     */   
/*     */   public void write(class_2540 friendlyByteBuf) {
/* 104 */     friendlyByteBuf.method_10804(this.allowedPermissions.size());
/* 105 */     for (AxiomPermission allowedPermission : this.allowedPermissions) {
/* 106 */       friendlyByteBuf.method_10814(allowedPermission.name);
/*     */     }
/*     */     
/* 109 */     friendlyByteBuf.method_10804(this.deniedPermissions.size());
/* 110 */     for (AxiomPermission disallowedPermission : this.deniedPermissions) {
/* 111 */       friendlyByteBuf.method_10814(disallowedPermission.name);
/*     */     }
/*     */     
/* 114 */     friendlyByteBuf.method_53002(this.infiniteReachLimit);
/*     */     
/* 116 */     friendlyByteBuf.method_10804(this.bounds.size());
/* 117 */     for (Box bound : this.bounds) {
/* 118 */       friendlyByteBuf.method_10807(bound.pos1());
/* 119 */       friendlyByteBuf.method_10807(bound.pos2());
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean equals(Object o) {
/* 125 */     if (o == null || getClass() != o.getClass()) return false;
/*     */     
/* 127 */     Restrictions that = (Restrictions)o;
/* 128 */     return (this.infiniteReachLimit == that.infiniteReachLimit && this.allowedPermissions
/* 129 */       .equals(that.allowedPermissions) && this.deniedPermissions
/* 130 */       .equals(that.deniedPermissions) && this.bounds
/* 131 */       .equals(that.bounds) && 
/* 132 */       Objects.equals(this.globalBounds, that.globalBounds));
/*     */   }
/*     */ 
/*     */   
/*     */   public int hashCode() {
/* 137 */     int result = this.allowedPermissions.hashCode();
/* 138 */     result = 31 * result + this.deniedPermissions.hashCode();
/* 139 */     result = 31 * result + this.infiniteReachLimit;
/* 140 */     result = 31 * result + this.bounds.hashCode();
/* 141 */     result = 31 * result + Objects.hashCode(this.globalBounds);
/* 142 */     return result;
/*     */   }
/*     */   
/*     */   public Restrictions() {}
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\restrictions\Restrictions.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */