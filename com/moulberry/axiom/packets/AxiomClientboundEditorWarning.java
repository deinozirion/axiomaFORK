/*    */ package com.moulberry.axiom.packets;
/*    */ 
/*    */ import com.moulberry.axiom.editor.EditorUI;
/*    */ import com.moulberry.axiom.editor.EditorWarningType;
/*    */ import java.util.function.Function;
/*    */ import net.minecraft.class_2540;
/*    */ import net.minecraft.class_2960;
/*    */ import net.minecraft.class_310;
/*    */ import net.minecraft.class_5455;
/*    */ 
/*    */ public class AxiomClientboundEditorWarning
/*    */   implements AxiomClientboundPacket
/*    */ {
/* 14 */   private static final class_2960 IDENTIFIER = class_2960.method_60654("axiom:editor_warning");
/*    */   private final EditorWarningType warningType;
/*    */   private final boolean enabled;
/*    */   
/*    */   public AxiomClientboundEditorWarning(EditorWarningType warningType, boolean enabled) {
/* 19 */     this.warningType = warningType;
/* 20 */     this.enabled = enabled;
/*    */   }
/*    */   
/*    */   public AxiomClientboundEditorWarning(class_2540 friendlyByteBuf) {
/* 24 */     this.warningType = (EditorWarningType)friendlyByteBuf.method_10818(EditorWarningType.class);
/* 25 */     this.enabled = friendlyByteBuf.readBoolean();
/*    */   }
/*    */ 
/*    */   
/*    */   public class_2960 packetIdentifier() {
/* 30 */     return IDENTIFIER;
/*    */   }
/*    */ 
/*    */   
/*    */   public void write(class_2540 friendlyByteBuf) {
/* 35 */     friendlyByteBuf.method_10817((Enum)this.warningType);
/* 36 */     friendlyByteBuf.method_52964(this.enabled);
/*    */   }
/*    */ 
/*    */   
/*    */   public void handle(class_310 client, class_5455 registryAccess) {
/* 41 */     if (this.enabled) {
/* 42 */       EditorUI.warnings.add(this.warningType);
/*    */     } else {
/* 44 */       EditorUI.warnings.remove(this.warningType);
/*    */     } 
/*    */   }
/*    */   
/*    */   public static void register() {
/* 49 */     AxiomClientboundPacket.register(IDENTIFIER, AxiomClientboundEditorWarning::new);
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\packets\AxiomClientboundEditorWarning.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */