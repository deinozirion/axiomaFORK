/*    */ package com.moulberry.axiom.services;
/*    */ 
/*    */ import com.moulberry.axiom.UserAction;
/*    */ import com.moulberry.axiom.restrictions.AxiomPermission;
/*    */ import com.moulberry.axiom.tools.Tool;
/*    */ import com.moulberry.axiom.tools.ToolManager;
/*    */ import com.moulberry.axiomclientapi.CustomTool;
/*    */ import com.moulberry.axiomclientapi.service.ToolRegistryService;
/*    */ import java.util.EnumSet;
/*    */ import net.minecraft.class_2487;
/*    */ import net.minecraft.class_4184;
/*    */ import net.minecraft.class_4587;
/*    */ import org.joml.Matrix4f;
/*    */ 
/*    */ public class ToolRegistryService
/*    */   implements ToolRegistryService
/*    */ {
/*    */   public void register(CustomTool customTool) {
/* 19 */     ToolManager.addTool(new WrappedCustomTool(customTool));
/*    */   }
/*    */   private static final class WrappedCustomTool extends Record implements Tool {
/* 22 */     private WrappedCustomTool(CustomTool customTool) { this.customTool = customTool; } private final CustomTool customTool; public CustomTool customTool() { return this.customTool; }
/*    */     
/*    */     public final String toString() {
/*    */       // Byte code:
/*    */       //   0: aload_0
/*    */       //   1: <illegal opcode> toString : (Lcom/moulberry/axiom/services/ToolRegistryService$WrappedCustomTool;)Ljava/lang/String;
/*    */       //   6: areturn
/*    */       // Line number table:
/*    */       //   Java source line number -> byte code offset
/*    */       //   #22	-> 0
/*    */       // Local variable table:
/*    */       //   start	length	slot	name	descriptor
/*    */       //   0	7	0	this	Lcom/moulberry/axiom/services/ToolRegistryService$WrappedCustomTool;
/*    */     }
/*    */     
/*    */     public final int hashCode() {
/*    */       // Byte code:
/*    */       //   0: aload_0
/*    */       //   1: <illegal opcode> hashCode : (Lcom/moulberry/axiom/services/ToolRegistryService$WrappedCustomTool;)I
/*    */       //   6: ireturn
/*    */       // Line number table:
/*    */       //   Java source line number -> byte code offset
/*    */       //   #22	-> 0
/*    */       // Local variable table:
/*    */       //   start	length	slot	name	descriptor
/*    */       //   0	7	0	this	Lcom/moulberry/axiom/services/ToolRegistryService$WrappedCustomTool;
/*    */     }
/*    */     
/*    */     public final boolean equals(Object o) {
/*    */       // Byte code:
/*    */       //   0: aload_0
/*    */       //   1: aload_1
/*    */       //   2: <illegal opcode> equals : (Lcom/moulberry/axiom/services/ToolRegistryService$WrappedCustomTool;Ljava/lang/Object;)Z
/*    */       //   7: ireturn
/*    */       // Line number table:
/*    */       //   Java source line number -> byte code offset
/*    */       //   #22	-> 0
/*    */       // Local variable table:
/*    */       //   start	length	slot	name	descriptor
/*    */       //   0	8	0	this	Lcom/moulberry/axiom/services/ToolRegistryService$WrappedCustomTool;
/*    */       //   0	8	1	o	Ljava/lang/Object;
/*    */     }
/*    */     
/*    */     public UserAction.ActionResult callAction(UserAction action, Object object) {
/*    */       // Byte code:
/*    */       //   0: getstatic com/moulberry/axiom/services/ToolRegistryService$1.$SwitchMap$com$moulberry$axiom$UserAction : [I
/*    */       //   3: aload_1
/*    */       //   4: invokevirtual ordinal : ()I
/*    */       //   7: iaload
/*    */       //   8: tableswitch default -> 84, 1 -> 36, 2 -> 52, 3 -> 68
/*    */       //   36: aload_0
/*    */       //   37: getfield customTool : Lcom/moulberry/axiomclientapi/CustomTool;
/*    */       //   40: invokeinterface callUseTool : ()Z
/*    */       //   45: ifeq -> 84
/*    */       //   48: getstatic com/moulberry/axiom/UserAction$ActionResult.USED_STOP : Lcom/moulberry/axiom/UserAction$ActionResult;
/*    */       //   51: areturn
/*    */       //   52: aload_0
/*    */       //   53: getfield customTool : Lcom/moulberry/axiomclientapi/CustomTool;
/*    */       //   56: invokeinterface callConfirm : ()Z
/*    */       //   61: ifeq -> 84
/*    */       //   64: getstatic com/moulberry/axiom/UserAction$ActionResult.USED_STOP : Lcom/moulberry/axiom/UserAction$ActionResult;
/*    */       //   67: areturn
/*    */       //   68: aload_0
/*    */       //   69: getfield customTool : Lcom/moulberry/axiomclientapi/CustomTool;
/*    */       //   72: invokeinterface callDelete : ()Z
/*    */       //   77: ifeq -> 84
/*    */       //   80: getstatic com/moulberry/axiom/UserAction$ActionResult.USED_STOP : Lcom/moulberry/axiom/UserAction$ActionResult;
/*    */       //   83: areturn
/*    */       //   84: getstatic com/moulberry/axiom/UserAction$ActionResult.NOT_HANDLED : Lcom/moulberry/axiom/UserAction$ActionResult;
/*    */       //   87: areturn
/*    */       // Line number table:
/*    */       //   Java source line number -> byte code offset
/*    */       //   #25	-> 0
/*    */       //   #27	-> 36
/*    */       //   #30	-> 52
/*    */       //   #33	-> 68
/*    */       //   #36	-> 84
/*    */       // Local variable table:
/*    */       //   start	length	slot	name	descriptor
/*    */       //   0	88	0	this	Lcom/moulberry/axiom/services/ToolRegistryService$WrappedCustomTool;
/*    */       //   0	88	1	action	Lcom/moulberry/axiom/UserAction;
/*    */       //   0	88	2	object	Ljava/lang/Object;
/*    */     }
/*    */     
/*    */     public void displayImguiOptions() {
/* 41 */       this.customTool.displayImguiOptions();
/*    */     }
/*    */ 
/*    */     
/*    */     public void reset() {
/* 46 */       this.customTool.reset();
/*    */     }
/*    */ 
/*    */     
/*    */     public void render(class_4184 camera, float tickDelta, long time, class_4587 matrix, Matrix4f projection) {
/* 51 */       this.customTool.render(camera, tickDelta, time, matrix, projection);
/*    */     }
/*    */ 
/*    */     
/*    */     public String name() {
/* 56 */       return this.customTool.name();
/*    */     }
/*    */ 
/*    */     
/*    */     public void writeSettings(class_2487 tag) {
/* 61 */       throw new UnsupportedOperationException();
/*    */     }
/*    */ 
/*    */     
/*    */     public void loadSettings(class_2487 tag) {}
/*    */ 
/*    */     
/*    */     public char iconChar() {
/* 69 */       return '';
/*    */     }
/*    */ 
/*    */     
/*    */     public String keybindId() {
/* 74 */       return null;
/*    */     }
/*    */ 
/*    */     
/*    */     public EnumSet<AxiomPermission> requiredPermissions() {
/* 79 */       return EnumSet.of(AxiomPermission.TOOL);
/*    */     }
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\services\ToolRegistryService.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */