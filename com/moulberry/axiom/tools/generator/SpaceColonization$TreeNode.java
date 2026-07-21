/*     */ package com.moulberry.axiom.tools.generator;
/*     */ 
/*     */ import com.moulberry.axiom.render.regions.ChunkedBlockRegion;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ import net.minecraft.class_243;
/*     */ import net.minecraft.class_2680;
/*     */ import org.joml.Vector3f;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class TreeNode
/*     */ {
/*     */   private TreeNode parent;
/*     */   public class_243 position;
/*     */   private float area;
/*     */   private float growth;
/*     */   private Vector3f direction;
/*     */   public List<TreeNode> children;
/*     */   
/*     */   public TreeNode(class_243 position) {
/*  23 */     this.position = position;
/*  24 */     this.area = 0.1F;
/*  25 */     this.growth = 0.0F;
/*  26 */     this.direction = null;
/*  27 */     this.children = new ArrayList<>();
/*     */   }
/*     */   
/*     */   public boolean grow(float feed, List<TreeNode> all) {
/*  31 */     boolean branch = false;
/*  32 */     boolean childBranched = false;
/*     */     
/*  34 */     boolean validDirection = (this.direction != null && this.direction.lengthSquared() > 1.0E-5D);
/*     */     
/*  36 */     if (this.children.isEmpty()) {
/*  37 */       if (!validDirection) return false;
/*     */       
/*  39 */       this.growth += feed;
/*  40 */       if (this.growth >= 1.0F) {
/*  41 */         branch = true;
/*  42 */         this.growth--;
/*     */ 
/*     */ 
/*     */ 
/*     */       
/*     */       }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     }
/*     */     else {
/*     */ 
/*     */ 
/*     */ 
/*     */       
/*  59 */       int children = this.children.size();
/*  60 */       if (validDirection) {
/*  61 */         children++;
/*     */       }
/*     */       
/*  64 */       float perChild = feed / children;
/*     */       
/*  66 */       if (validDirection) {
/*  67 */         this.growth += perChild;
/*  68 */         if (this.growth >= 1.0F) {
/*  69 */           branch = true;
/*  70 */           this.growth--;
/*     */         } 
/*     */       } 
/*     */       
/*  74 */       for (TreeNode child : this.children) {
/*  75 */         childBranched |= child.grow(perChild, all);
/*     */       }
/*     */     } 
/*     */     
/*  79 */     if (branch) {
/*  80 */       this.direction.normalize();
/*     */ 
/*     */       
/*  83 */       if (this.parent != null) {
/*  84 */         class_243 subtract = this.position.method_1020(this.parent.position).method_1029();
/*     */ 
/*     */         
/*  87 */         this.direction.mul(0.1F).add((float)subtract.field_1352 * 0.9F, 0.25F, (float)subtract.field_1350 * 0.9F);
/*  88 */         this.direction.normalize();
/*     */       } 
/*     */       
/*  91 */       class_243 offset = this.position.method_1031(this.direction.x, this.direction.y, this.direction.z);
/*  92 */       TreeNode child = new TreeNode(offset);
/*  93 */       this.children.add(child);
/*  94 */       child.parent = this;
/*  95 */       all.add(child);
/*  96 */       return true;
/*     */     } 
/*  98 */     return childBranched;
/*     */   }
/*     */ 
/*     */   
/*     */   public void addSelfAndChildrenToList(List<TreeNode> list) {
/* 103 */     list.add(this);
/* 104 */     for (TreeNode child : this.children) {
/* 105 */       child.addSelfAndChildrenToList(list);
/*     */     }
/*     */   }
/*     */   
/*     */   public void generate(ChunkedBlockRegion region, class_2680 blockState) {
/* 110 */     region.addBlockWithoutDirty((int)Math.floor(this.position.field_1352), 
/* 111 */         (int)Math.floor(this.position.field_1351), (int)Math.floor(this.position.field_1350), blockState);
/*     */     
/* 113 */     for (TreeNode child : this.children)
/* 114 */       child.generate(region, blockState); 
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\tools\generator\SpaceColonization$TreeNode.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */