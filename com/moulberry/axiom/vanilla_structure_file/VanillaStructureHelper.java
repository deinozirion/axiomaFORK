/*    */ package com.moulberry.axiom.vanilla_structure_file;
/*    */ 
/*    */ import com.moulberry.axiom.clipboard.ClipboardObject;
/*    */ import com.moulberry.axiom.hooks.StructureTemplateExt;
/*    */ import net.minecraft.class_2487;
/*    */ import net.minecraft.class_310;
/*    */ import net.minecraft.class_3499;
/*    */ 
/*    */ public class VanillaStructureHelper
/*    */ {
/*    */   public static class_2487 toStructureNbt(ClipboardObject clipboardObject) {
/* 12 */     class_3499 structureTemplate = new class_3499();
/* 13 */     structureTemplate.method_15161((class_310.method_1551()).field_1724.method_5477().getString());
/* 14 */     ((StructureTemplateExt)structureTemplate).axiom$fillFromClipboard(clipboardObject);
/* 15 */     return structureTemplate.method_15175(new class_2487());
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\vanilla_structure_file\VanillaStructureHelper.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */