/*    */ package com.moulberry.axiom.editor.windows;
/*    */ 
/*    */ import com.moulberry.axiom.RayCaster;
/*    */ import com.moulberry.axiom.editor.EditorWindowType;
/*    */ import com.moulberry.axiom.i18n.AxiomI18n;
/*    */ import com.moulberry.axiom.tools.Tool;
/*    */ import imgui.ImGui;
/*    */ import net.minecraft.class_1297;
/*    */ import net.minecraft.class_1937;
/*    */ import net.minecraft.class_1959;
/*    */ import net.minecraft.class_2338;
/*    */ import net.minecraft.class_243;
/*    */ import net.minecraft.class_2680;
/*    */ import net.minecraft.class_310;
/*    */ import net.minecraft.class_3486;
/*    */ import net.minecraft.class_5321;
/*    */ import net.minecraft.class_638;
/*    */ import net.minecraft.class_6880;
/*    */ 
/*    */ public class TargetInfoWindow {
/*    */   public static void render() {
/* 22 */     if (!EditorWindowType.TARGET_INFO.isOpen())
/*    */       return; 
/* 24 */     class_638 class_638 = (class_310.method_1551()).field_1687;
/* 25 */     if (class_638 == null)
/*    */       return; 
/* 27 */     class_1297 entity = class_310.method_1551().method_1560();
/* 28 */     if (entity == null)
/*    */       return; 
/* 30 */     if (EditorWindowType.TARGET_INFO.begin("###TargetInfo", true)) {
/* 31 */       class_243 view = Tool.getLookDirection();
/* 32 */       if (view == null) {
/* 33 */         ImGui.textDisabled(AxiomI18n.get("axiom.editorui.window.target_info.no_target"));
/* 34 */         EditorWindowType.TARGET_INFO.end();
/*    */         
/*    */         return;
/*    */       } 
/* 38 */       class_243 start = entity.method_5836(1.0F);
/*    */       
/* 40 */       boolean includeFluids = (!entity.method_5777(class_3486.field_15517) && !entity.method_5777(class_3486.field_15518));
/* 41 */       RayCaster.RaycastResult raycastResult = RayCaster.raycast((class_1937)class_638, start, view, false, includeFluids, true);
/*    */ 
/*    */       
/* 44 */       if (raycastResult == null) {
/* 45 */         ImGui.textDisabled(AxiomI18n.get("axiom.editorui.window.target_info.no_target"));
/* 46 */         EditorWindowType.TARGET_INFO.end();
/*    */         
/*    */         return;
/*    */       } 
/* 50 */       class_2338 pos = raycastResult.blockPos();
/* 51 */       class_2680 targeted = class_638.method_8320(pos);
/* 52 */       double distance = start.method_1022(raycastResult.getLocation());
/*    */       
/* 54 */       String blockName = AxiomI18n.get(targeted.method_26204().method_63499());
/*    */       
/* 56 */       ImGui.text(AxiomI18n.get("axiom.editorui.window.target_info.targeted_block", new Object[] { blockName }));
/* 57 */       class_6880<class_1959> biomeHolder = class_638.method_16359(pos.method_10263() >> 2, pos.method_10264() >> 2, pos.method_10260() >> 2);
/* 58 */       if (biomeHolder instanceof class_6880.class_6883) { class_6880.class_6883<class_1959> reference = (class_6880.class_6883<class_1959>)biomeHolder;
/* 59 */         class_5321<class_1959> oldBiomeKey = reference.method_40237();
/* 60 */         ImGui.text(AxiomI18n.get("axiom.editorui.window.target_info.targeted_biome", new Object[] { oldBiomeKey.method_29177().toString() })); }
/*    */       
/* 62 */       ImGui.text(AxiomI18n.get("axiom.editorui.window.target_info.position", new Object[] { Integer.valueOf(pos.method_10263()), Integer.valueOf(pos.method_10264()), Integer.valueOf(pos.method_10260()) }));
/* 63 */       ImGui.text(AxiomI18n.get("axiom.editorui.window.target_info.distance", new Object[] { String.format("%.2f", new Object[] { Double.valueOf(distance) }) }));
/*    */     } 
/* 65 */     EditorWindowType.TARGET_INFO.end();
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\editor\windows\TargetInfoWindow.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */