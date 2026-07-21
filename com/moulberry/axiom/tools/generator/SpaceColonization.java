/*     */ package com.moulberry.axiom.tools.generator;
/*     */ 
/*     */ import com.moulberry.axiom.render.regions.ChunkedBlockRegion;
/*     */ import java.util.ArrayList;
/*     */ import java.util.Iterator;
/*     */ import java.util.List;
/*     */ import net.minecraft.class_243;
/*     */ import net.minecraft.class_2680;
/*     */ import org.joml.Vector3f;
/*     */ 
/*     */ public class SpaceColonization
/*     */ {
/*     */   public static class TreeNode
/*     */   {
/*     */     private TreeNode parent;
/*     */     public class_243 position;
/*     */     private float area;
/*     */     private float growth;
/*     */     private Vector3f direction;
/*     */     public List<TreeNode> children;
/*     */     
/*     */     public TreeNode(class_243 position) {
/*  23 */       this.position = position;
/*  24 */       this.area = 0.1F;
/*  25 */       this.growth = 0.0F;
/*  26 */       this.direction = null;
/*  27 */       this.children = new ArrayList<>();
/*     */     }
/*     */     
/*     */     public boolean grow(float feed, List<TreeNode> all) {
/*  31 */       boolean branch = false;
/*  32 */       boolean childBranched = false;
/*     */       
/*  34 */       boolean validDirection = (this.direction != null && this.direction.lengthSquared() > 1.0E-5D);
/*     */       
/*  36 */       if (this.children.isEmpty()) {
/*  37 */         if (!validDirection) return false;
/*     */         
/*  39 */         this.growth += feed;
/*  40 */         if (this.growth >= 1.0F) {
/*  41 */           branch = true;
/*  42 */           this.growth--;
/*     */ 
/*     */ 
/*     */ 
/*     */         
/*     */         }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/*     */       }
/*     */       else {
/*     */ 
/*     */ 
/*     */ 
/*     */         
/*  59 */         int children = this.children.size();
/*  60 */         if (validDirection) {
/*  61 */           children++;
/*     */         }
/*     */         
/*  64 */         float perChild = feed / children;
/*     */         
/*  66 */         if (validDirection) {
/*  67 */           this.growth += perChild;
/*  68 */           if (this.growth >= 1.0F) {
/*  69 */             branch = true;
/*  70 */             this.growth--;
/*     */           } 
/*     */         } 
/*     */         
/*  74 */         for (TreeNode child : this.children) {
/*  75 */           childBranched |= child.grow(perChild, all);
/*     */         }
/*     */       } 
/*     */       
/*  79 */       if (branch) {
/*  80 */         this.direction.normalize();
/*     */ 
/*     */         
/*  83 */         if (this.parent != null) {
/*  84 */           class_243 subtract = this.position.method_1020(this.parent.position).method_1029();
/*     */ 
/*     */           
/*  87 */           this.direction.mul(0.1F).add((float)subtract.field_1352 * 0.9F, 0.25F, (float)subtract.field_1350 * 0.9F);
/*  88 */           this.direction.normalize();
/*     */         } 
/*     */         
/*  91 */         class_243 offset = this.position.method_1031(this.direction.x, this.direction.y, this.direction.z);
/*  92 */         TreeNode child = new TreeNode(offset);
/*  93 */         this.children.add(child);
/*  94 */         child.parent = this;
/*  95 */         all.add(child);
/*  96 */         return true;
/*     */       } 
/*  98 */       return childBranched;
/*     */     }
/*     */ 
/*     */     
/*     */     public void addSelfAndChildrenToList(List<TreeNode> list) {
/* 103 */       list.add(this);
/* 104 */       for (TreeNode child : this.children) {
/* 105 */         child.addSelfAndChildrenToList(list);
/*     */       }
/*     */     }
/*     */     
/*     */     public void generate(ChunkedBlockRegion region, class_2680 blockState) {
/* 110 */       region.addBlockWithoutDirty((int)Math.floor(this.position.field_1352), 
/* 111 */           (int)Math.floor(this.position.field_1351), (int)Math.floor(this.position.field_1350), blockState);
/*     */       
/* 113 */       for (TreeNode child : this.children) {
/* 114 */         child.generate(region, blockState);
/*     */       }
/*     */     }
/*     */   }
/*     */   
/*     */   public static void colonize(TreeNode startingNode, List<class_243> attractionPoints, float kill, float influence) {
/* 120 */     attractionPoints = new ArrayList<>(attractionPoints);
/* 121 */     List<TreeNode> all = new ArrayList<>();
/* 122 */     startingNode.addSelfAndChildrenToList(all);
/*     */     
/* 124 */     for (int iter = 0; iter < 1000; iter++) {
/* 125 */       boolean hasDirection = false;
/*     */       
/* 127 */       for (TreeNode node : all) {
/* 128 */         node.direction = null;
/*     */       }
/*     */       
/* 131 */       Iterator<class_243> iterator = attractionPoints.iterator();
/* 132 */       while (iterator.hasNext()) {
/* 133 */         class_243 attractionPoint = iterator.next();
/*     */         
/* 135 */         TreeNode closestNode = null;
/* 136 */         double closestDistanceSq = 3.4028234663852886E38D;
/*     */         
/* 138 */         for (int i = 0; i < all.size(); i++) {
/* 139 */           TreeNode node = all.get(i);
/* 140 */           double d1 = node.position.field_1352 - attractionPoint.field_1352;
/* 141 */           double d2 = node.position.field_1351 - attractionPoint.field_1351;
/* 142 */           double d3 = node.position.field_1350 - attractionPoint.field_1350;
/*     */           
/* 144 */           double distanceSq = d1 * d1 + d2 * d2 + d3 * d3;
/*     */           
/* 146 */           if (distanceSq < (kill * kill)) {
/* 147 */             iterator.remove();
/* 148 */             closestNode = null;
/*     */             break;
/*     */           } 
/* 151 */           if (distanceSq < (influence * influence) && distanceSq < closestDistanceSq) {
/* 152 */             closestNode = node;
/* 153 */             closestDistanceSq = distanceSq;
/*     */           } 
/*     */         } 
/*     */         
/* 157 */         if (closestNode == null || (
/* 158 */           closestNode.parent != null && !closestNode.children.isEmpty()))
/*     */           continue; 
/* 160 */         float dx = (float)(attractionPoint.field_1352 - closestNode.position.field_1352);
/* 161 */         float dy = (float)(attractionPoint.field_1351 - closestNode.position.field_1351);
/* 162 */         float dz = (float)(attractionPoint.field_1350 - closestNode.position.field_1350);
/* 163 */         float invLength = 1.0F / (float)Math.sqrt((dx * dx + dy * dy + dz * dz));
/* 164 */         dx *= invLength;
/* 165 */         dy *= invLength;
/* 166 */         dz *= invLength;
/*     */ 
/*     */         
/* 169 */         if (closestNode.parent != null) {
/* 170 */           class_243 subtract = closestNode.position.method_1020(closestNode.parent.position).method_1029();
/*     */           
/* 172 */           double dot = subtract.method_1026(new class_243(dx, dy, dz));
/*     */           
/* 174 */           if (dot < 0.3D)
/*     */             continue; 
/*     */         } 
/* 177 */         hasDirection = true;
/*     */         
/* 179 */         if (closestNode.direction == null) {
/* 180 */           closestNode.direction = new Vector3f(dx, dy, dz); continue;
/*     */         } 
/* 182 */         closestNode.direction.x += dx;
/* 183 */         closestNode.direction.y += dy;
/* 184 */         closestNode.direction.z += dz;
/*     */       } 
/*     */ 
/*     */ 
/*     */       
/* 189 */       if (!hasDirection)
/*     */         break; 
/* 191 */       boolean hasValidDirection = false;
/* 192 */       for (TreeNode node : all) {
/* 193 */         if (node.direction != null && node.direction.lengthSquared() > 1.0E-5D) {
/* 194 */           hasValidDirection = true;
/*     */           
/*     */           break;
/*     */         } 
/*     */       } 
/* 199 */       if (!hasValidDirection)
/*     */         break; 
/* 201 */       for (int j = 0; j < 1000 && 
/* 202 */         !startingNode.grow(1.0F, all); j++);
/*     */     } 
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\tools\generator\SpaceColonization.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */