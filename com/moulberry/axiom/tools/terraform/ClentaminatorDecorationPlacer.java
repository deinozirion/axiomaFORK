/*    */ package com.moulberry.axiom.tools.terraform;
/*    */ 
/*    */ import com.moulberry.axiom.custom_blocks.CustomBlockState;
/*    */ import com.moulberry.axiom.mask.MaskContext;
/*    */ import com.moulberry.axiom.mask.MaskElement;
/*    */ import com.moulberry.axiom.render.regions.ChunkedBlockRegion;
/*    */ import java.util.function.Predicate;
/*    */ import net.minecraft.class_1922;
/*    */ 
/*    */ public interface ClentaminatorDecorationPlacer {
/*    */   public static final Predicate<CustomBlockState> DECORATION_FILTER;
/*    */   
/*    */   static {
/* 14 */     DECORATION_FILTER = (customBlockState -> ClentaminatorTool.isDecorationBlock(customBlockState.getVanillaState()));
/*    */   }
/*    */   
/*    */   void place(class_1922 paramclass_1922, ChunkedBlockRegion paramChunkedBlockRegion, MaskElement paramMaskElement, MaskContext paramMaskContext, int paramInt1, int paramInt2, int paramInt3);
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\tools\terraform\ClentaminatorDecorationPlacer.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */