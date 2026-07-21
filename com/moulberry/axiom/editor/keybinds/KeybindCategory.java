/*   */ package com.moulberry.axiom.editor.keybinds;public final class KeybindCategory extends Record { private final String name;
/*   */   private final boolean preventPassToGame;
/*   */   private final List<Keybind> keybinds;
/*   */   
/* 5 */   public KeybindCategory(String name, boolean preventPassToGame, List<Keybind> keybinds) { this.name = name; this.preventPassToGame = preventPassToGame; this.keybinds = keybinds; } public final String toString() { // Byte code:
/*   */     //   0: aload_0
/*   */     //   1: <illegal opcode> toString : (Lcom/moulberry/axiom/editor/keybinds/KeybindCategory;)Ljava/lang/String;
/*   */     //   6: areturn
/*   */     // Line number table:
/*   */     //   Java source line number -> byte code offset
/*   */     //   #5	-> 0
/*   */     // Local variable table:
/*   */     //   start	length	slot	name	descriptor
/* 5 */     //   0	7	0	this	Lcom/moulberry/axiom/editor/keybinds/KeybindCategory; } public String name() { return this.name; } public final int hashCode() { // Byte code:
/*   */     //   0: aload_0
/*   */     //   1: <illegal opcode> hashCode : (Lcom/moulberry/axiom/editor/keybinds/KeybindCategory;)I
/*   */     //   6: ireturn
/*   */     // Line number table:
/*   */     //   Java source line number -> byte code offset
/*   */     //   #5	-> 0
/*   */     // Local variable table:
/*   */     //   start	length	slot	name	descriptor
/*   */     //   0	7	0	this	Lcom/moulberry/axiom/editor/keybinds/KeybindCategory; } public final boolean equals(Object o) { // Byte code:
/*   */     //   0: aload_0
/*   */     //   1: aload_1
/*   */     //   2: <illegal opcode> equals : (Lcom/moulberry/axiom/editor/keybinds/KeybindCategory;Ljava/lang/Object;)Z
/*   */     //   7: ireturn
/*   */     // Line number table:
/*   */     //   Java source line number -> byte code offset
/*   */     //   #5	-> 0
/*   */     // Local variable table:
/*   */     //   start	length	slot	name	descriptor
/*   */     //   0	8	0	this	Lcom/moulberry/axiom/editor/keybinds/KeybindCategory;
/* 5 */     //   0	8	1	o	Ljava/lang/Object; } public boolean preventPassToGame() { return this.preventPassToGame; } public List<Keybind> keybinds() { return this.keybinds; }
/*   */    }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\editor\keybinds\KeybindCategory.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */