/*    */ package com.moulberry.axiom.editor.palette;
/*    */ 
/*    */ import com.moulberry.axiom.custom_blocks.CustomBlockState;
/*    */ import java.util.ArrayList;
/*    */ import java.util.Collections;
/*    */ import java.util.List;
/*    */ import net.minecraft.class_2246;
/*    */ 
/*    */ 
/*    */ public class ActiveBlockHistory
/*    */ {
/* 12 */   private final List<CustomBlockState> blocks = new ArrayList<>();
/*    */   
/*    */   public ActiveBlockHistory() {
/* 15 */     this.blocks.add((CustomBlockState)class_2246.field_10340.method_9564());
/*    */   }
/*    */   
/*    */   public void clear() {
/* 19 */     this.blocks.clear();
/* 20 */     this.blocks.add((CustomBlockState)class_2246.field_10340.method_9564());
/*    */   }
/*    */   
/*    */   public List<CustomBlockState> getRecentlyUsed() {
/* 24 */     return Collections.unmodifiableList(this.blocks);
/*    */   }
/*    */   
/*    */   public CustomBlockState getActive() {
/* 28 */     return this.blocks.get(0);
/*    */   }
/*    */   
/*    */   public void setActive(CustomBlockState newBlock) {
/* 32 */     this.blocks.removeIf(block -> (block == newBlock));
/* 33 */     if (this.blocks.size() > 0 && ((CustomBlockState)this.blocks.get(0)).getCustomBlock() == newBlock.getCustomBlock()) {
/* 34 */       this.blocks.remove(0);
/*    */     }
/* 36 */     for (; this.blocks.size() > 32; this.blocks.remove(this.blocks.size() - 1));
/* 37 */     this.blocks.add(0, newBlock);
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\editor\palette\ActiveBlockHistory.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */