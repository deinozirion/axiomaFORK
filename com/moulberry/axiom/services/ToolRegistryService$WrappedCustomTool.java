/*    */ package com.moulberry.axiom.services;
/*    */ 
/*    */ import com.moulberry.axiom.UserAction;
/*    */ import com.moulberry.axiom.restrictions.AxiomPermission;
/*    */ import com.moulberry.axiom.tools.Tool;
/*    */ import com.moulberry.axiomclientapi.CustomTool;
/*    */ import java.util.EnumSet;
/*    */ import net.minecraft.class_2487;
/*    */ import net.minecraft.class_4184;
/*    */ import net.minecraft.class_4587;
/*    */ import org.joml.Matrix4f;
/*    */ 
/*    */ 
/*    */ 
/*    */ final class WrappedCustomTool
/*    */   extends Record
/*    */   implements Tool
/*    */ {
/*    */   private final CustomTool customTool;
/*    */   
/*    */   private WrappedCustomTool(CustomTool customTool) {
/* 22 */     this.customTool = customTool; } public final String toString() { // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> toString : (Lcom/moulberry/axiom/services/ToolRegistryService$WrappedCustomTool;)Ljava/lang/String;
/*    */     //   6: areturn
/*    */     // Line number table:
/*    */     //   Java source line number -> byte code offset
/*    */     //   #22	-> 0
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/* 22 */     //   0	7	0	this	Lcom/moulberry/axiom/services/ToolRegistryService$WrappedCustomTool; } public CustomTool customTool() { return this.customTool; }
/*    */   public final int hashCode() { // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lcom/moulberry/axiom/services/ToolRegistryService$WrappedCustomTool;)I
/*    */     //   6: ireturn
/*    */     // Line number table:
/*    */     //   Java source line number -> byte code offset
/*    */     //   #22	-> 0
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lcom/moulberry/axiom/services/ToolRegistryService$WrappedCustomTool; }
/*    */   public final boolean equals(Object o) { // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lcom/moulberry/axiom/services/ToolRegistryService$WrappedCustomTool;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Line number table:
/*    */     //   Java source line number -> byte code offset
/*    */     //   #22	-> 0
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lcom/moulberry/axiom/services/ToolRegistryService$WrappedCustomTool;
/*    */     //   0	8	1	o	Ljava/lang/Object; } public UserAction.ActionResult callAction(UserAction action, Object object) {
/* 25 */     switch (ToolRegistryService.null.$SwitchMap$com$moulberry$axiom$UserAction[action.ordinal()]) {
/*    */       case 1:
/* 27 */         if (this.customTool.callUseTool()) return UserAction.ActionResult.USED_STOP; 
/*    */         break;
/*    */       case 2:
/* 30 */         if (this.customTool.callConfirm()) return UserAction.ActionResult.USED_STOP; 
/*    */         break;
/*    */       case 3:
/* 33 */         if (this.customTool.callDelete()) return UserAction.ActionResult.USED_STOP; 
/*    */         break;
/*    */     } 
/* 36 */     return UserAction.ActionResult.NOT_HANDLED;
/*    */   }
/*    */ 
/*    */   
/*    */   public void displayImguiOptions() {
/* 41 */     this.customTool.displayImguiOptions();
/*    */   }
/*    */ 
/*    */   
/*    */   public void reset() {
/* 46 */     this.customTool.reset();
/*    */   }
/*    */ 
/*    */   
/*    */   public void render(class_4184 camera, float tickDelta, long time, class_4587 matrix, Matrix4f projection) {
/* 51 */     this.customTool.render(camera, tickDelta, time, matrix, projection);
/*    */   }
/*    */ 
/*    */   
/*    */   public String name() {
/* 56 */     return this.customTool.name();
/*    */   }
/*    */ 
/*    */   
/*    */   public void writeSettings(class_2487 tag) {
/* 61 */     throw new UnsupportedOperationException();
/*    */   }
/*    */ 
/*    */   
/*    */   public void loadSettings(class_2487 tag) {}
/*    */ 
/*    */   
/*    */   public char iconChar() {
/* 69 */     return '';
/*    */   }
/*    */ 
/*    */   
/*    */   public String keybindId() {
/* 74 */     return null;
/*    */   }
/*    */ 
/*    */   
/*    */   public EnumSet<AxiomPermission> requiredPermissions() {
/* 79 */     return EnumSet.of(AxiomPermission.TOOL);
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\services\ToolRegistryService$WrappedCustomTool.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */