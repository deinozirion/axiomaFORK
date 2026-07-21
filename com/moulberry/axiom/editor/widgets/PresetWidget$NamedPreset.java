/*    */ package com.moulberry.axiom.editor.widgets;
/*    */ 
/*    */ import java.nio.file.Path;
/*    */ import net.minecraft.class_2487;
/*    */ 
/*    */ final class NamedPreset extends Record {
/*    */   private final String name;
/*    */   private final Path path;
/*    */   private final class_2487 settings;
/*    */   
/*    */   public final String toString() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> toString : (Lcom/moulberry/axiom/editor/widgets/PresetWidget$NamedPreset;)Ljava/lang/String;
/*    */     //   6: areturn
/*    */     // Line number table:
/*    */     //   Java source line number -> byte code offset
/*    */     //   #25	-> 0
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lcom/moulberry/axiom/editor/widgets/PresetWidget$NamedPreset;
/*    */   }
/*    */   
/*    */   public final int hashCode() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lcom/moulberry/axiom/editor/widgets/PresetWidget$NamedPreset;)I
/*    */     //   6: ireturn
/*    */     // Line number table:
/*    */     //   Java source line number -> byte code offset
/*    */     //   #25	-> 0
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lcom/moulberry/axiom/editor/widgets/PresetWidget$NamedPreset;
/*    */   }
/*    */   
/*    */   public final boolean equals(Object o) {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lcom/moulberry/axiom/editor/widgets/PresetWidget$NamedPreset;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Line number table:
/*    */     //   Java source line number -> byte code offset
/*    */     //   #25	-> 0
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lcom/moulberry/axiom/editor/widgets/PresetWidget$NamedPreset;
/*    */     //   0	8	1	o	Ljava/lang/Object;
/*    */   }
/*    */   
/*    */   private NamedPreset(String name, Path path, class_2487 settings)
/*    */   {
/* 25 */     this.name = name; this.path = path; this.settings = settings; } public String name() { return this.name; } public Path path() { return this.path; } public class_2487 settings() { return this.settings; }
/*    */ 
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\editor\widgets\PresetWidget$NamedPreset.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */