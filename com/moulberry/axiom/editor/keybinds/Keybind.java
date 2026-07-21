/*     */ package com.moulberry.axiom.editor.keybinds;
/*     */ 
/*     */ import com.moulberry.axiom.Axiom;
/*     */ import com.moulberry.axiom.editor.EditorUI;
/*     */ import com.moulberry.axiom.i18n.AxiomI18n;
/*     */ import com.moulberry.lattice.keybind.KeybindInterface;
/*     */ import com.moulberry.lattice.keybind.LatticeInputType;
/*     */ import imgui.ImGui;
/*     */ import imgui.ImGuiIO;
/*     */ import java.util.Collection;
/*     */ import java.util.List;
/*     */ import java.util.Locale;
/*     */ import net.minecraft.class_156;
/*     */ import net.minecraft.class_2561;
/*     */ import net.minecraft.class_310;
/*     */ import net.minecraft.class_3675;
/*     */ import net.minecraft.class_437;
/*     */ import org.lwjgl.glfw.GLFW;
/*     */ 
/*     */ 
/*     */ 
/*     */ public class Keybind
/*     */   implements KeybindInterface
/*     */ {
/*     */   private final String description;
/*     */   private int key;
/*     */   private boolean shiftMod;
/*     */   private boolean ctrlMod;
/*     */   private boolean altMod;
/*     */   private boolean superMod;
/*     */   private boolean ingameDownLastTime = false;
/*     */   
/*     */   public Keybind(String description, int key, boolean shiftMod, boolean ctrlMod, boolean altMod, boolean superMod) {
/*  34 */     this.description = description;
/*  35 */     this.key = key;
/*  36 */     this.shiftMod = shiftMod;
/*  37 */     this.ctrlMod = ctrlMod;
/*  38 */     this.altMod = altMod;
/*  39 */     this.superMod = superMod;
/*     */     
/*  41 */     Keybinds.updateMapping(this, 0);
/*     */   }
/*     */   
/*     */   public int getKey() {
/*  45 */     return this.key;
/*     */   }
/*     */   
/*     */   public boolean isShiftMod() {
/*  49 */     return this.shiftMod;
/*     */   }
/*     */   
/*     */   public boolean isCtrlMod() {
/*  53 */     return this.ctrlMod;
/*     */   }
/*     */   
/*     */   public boolean isAltMod() {
/*  57 */     return this.altMod;
/*     */   }
/*     */   
/*     */   public boolean isSuperMod() {
/*  61 */     return this.superMod;
/*     */   }
/*     */   
/*     */   public void clear() {
/*  65 */     int oldKey = this.key;
/*  66 */     this.key = 0;
/*  67 */     this.shiftMod = false;
/*  68 */     this.ctrlMod = false;
/*  69 */     this.altMod = false;
/*  70 */     this.superMod = false;
/*     */     
/*  72 */     Keybinds.updateMapping(this, oldKey);
/*     */   }
/*     */   
/*     */   public void set(Keybind other) {
/*  76 */     if (other.description.equals(this.description)) {
/*  77 */       int oldKey = this.key;
/*  78 */       this.key = other.key;
/*  79 */       this.shiftMod = other.shiftMod;
/*  80 */       this.ctrlMod = other.ctrlMod;
/*  81 */       this.altMod = other.altMod;
/*  82 */       this.superMod = other.superMod;
/*     */       
/*  84 */       Keybinds.updateMapping(this, oldKey);
/*     */     } 
/*     */   }
/*     */   
/*     */   public String toConfigValue() {
/*  89 */     if (this.key == 0) {
/*  90 */       return "none";
/*     */     }
/*     */     
/*  93 */     String key = KeybindHelper.glfwToConfig(this.key);
/*  94 */     if (key.equals("none")) {
/*  95 */       return "none";
/*     */     }
/*     */     
/*  98 */     StringBuilder builder = new StringBuilder();
/*  99 */     if (this.shiftMod) builder.append("shift+"); 
/* 100 */     if (this.ctrlMod) builder.append("ctrl+"); 
/* 101 */     if (this.altMod) builder.append("alt+"); 
/* 102 */     if (this.superMod) builder.append("super+"); 
/* 103 */     builder.append(key);
/* 104 */     return builder.toString();
/*     */   }
/*     */   
/*     */   public void loadFromConfigValue(String configValue) {
/* 108 */     String originalConfigValue = configValue;
/* 109 */     configValue = configValue.toLowerCase(Locale.ROOT);
/* 110 */     configValue = configValue.replaceAll("[^a-z0-9+_]", "");
/*     */     
/* 112 */     if (configValue.equals("none")) {
/* 113 */       int oldKey = this.key;
/* 114 */       this.key = 0;
/* 115 */       this.shiftMod = this.ctrlMod = this.altMod = this.superMod = false;
/* 116 */       Keybinds.updateMapping(this, oldKey);
/*     */       
/*     */       return;
/*     */     } 
/* 120 */     boolean shiftMod = false;
/* 121 */     boolean ctrlMod = false;
/* 122 */     boolean altMod = false;
/* 123 */     boolean superMod = false;
/*     */     while (true) {
/* 125 */       while (configValue.startsWith("shift+")) {
/* 126 */         shiftMod = true;
/* 127 */         configValue = configValue.substring(6);
/* 128 */       }  if (configValue.startsWith("ctrl+")) {
/* 129 */         ctrlMod = true;
/* 130 */         configValue = configValue.substring(5); continue;
/* 131 */       }  if (configValue.startsWith("alt+")) {
/* 132 */         altMod = true;
/* 133 */         configValue = configValue.substring(4); continue;
/* 134 */       }  if (configValue.startsWith("super+")) {
/* 135 */         superMod = true;
/* 136 */         configValue = configValue.substring(6); continue;
/*     */       }  break;
/* 138 */     }  configValue = configValue.substring(configValue.lastIndexOf("+") + 1);
/* 139 */     int key = KeybindHelper.configToGlfw(configValue);
/* 140 */     if (key != 0) {
/* 141 */       int oldKey = this.key;
/* 142 */       this.key = key;
/* 143 */       this.shiftMod = shiftMod;
/* 144 */       this.ctrlMod = ctrlMod;
/* 145 */       this.altMod = altMod;
/* 146 */       this.superMod = superMod;
/* 147 */       Keybinds.updateMapping(this, oldKey);
/*     */     } else {
/* 149 */       Axiom.dbg("Invalid keybind in config for " + this.description + ": " + originalConfigValue);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Keybind copy() {
/* 157 */     return new Keybind(this.description, this.key, this.shiftMod, this.ctrlMod, this.altMod, this.superMod);
/*     */   }
/*     */   
/*     */   public void set(int key, boolean shiftMod, boolean ctrlMod, boolean altMod, boolean superMod) {
/* 161 */     int oldKey = this.key;
/* 162 */     this.key = key;
/* 163 */     this.shiftMod = shiftMod;
/* 164 */     this.ctrlMod = ctrlMod;
/* 165 */     this.altMod = altMod;
/* 166 */     this.superMod = superMod;
/* 167 */     Keybinds.updateMapping(this, oldKey);
/*     */   }
/*     */   
/*     */   public boolean hasSameMods(Keybind other) {
/* 171 */     return (this.shiftMod == other.shiftMod && this.ctrlMod == other.ctrlMod && this.altMod == other.altMod && this.superMod == other.superMod);
/*     */   }
/*     */   public String shortKeyIdentifier() {
/*     */     String keyName;
/* 175 */     if (this.key == 0) {
/* 176 */       return "";
/*     */     }
/*     */ 
/*     */     
/* 180 */     if (this.key < 0) {
/* 181 */       keyName = "M" + -this.key;
/*     */     } else {
/* 183 */       keyName = class_3675.method_15985(this.key, -1).method_27445().getString();
/*     */     } 
/* 185 */     if (!this.shiftMod && !this.ctrlMod && !this.altMod && !this.superMod) return keyName;
/*     */     
/* 187 */     char macCmd = '⌘';
/*     */     
/* 189 */     char alt = '⎇';
/* 190 */     char shift = '⇧';
/* 191 */     char superKey = '❖';
/*     */     
/* 193 */     StringBuilder builder = new StringBuilder();
/* 194 */     if (this.shiftMod) builder.append('⇧'); 
/* 195 */     if (this.ctrlMod) {
/* 196 */       if (class_310.field_1703) {
/* 197 */         builder.append('⌘');
/*     */       } else {
/* 199 */         builder.append("Ctrl+");
/*     */       } 
/*     */     }
/*     */     
/* 203 */     if (this.altMod) builder.append('⎇'); 
/* 204 */     if (this.superMod) {
/* 205 */       if (class_310.field_1703) {
/* 206 */         builder.append("Ctrl+");
/*     */       } else {
/*     */         
/* 209 */         builder.append('❖');
/*     */       } 
/*     */     }
/* 212 */     builder.append(keyName);
/*     */     
/* 214 */     return builder.toString();
/*     */   }
/*     */   public String longKeyIdentifier() {
/*     */     String keyName;
/* 218 */     if (this.key == 0) {
/* 219 */       return AxiomI18n.get("key.keyboard.unknown");
/*     */     }
/*     */ 
/*     */     
/* 223 */     if (this.key < 0) {
/* 224 */       keyName = class_3675.class_307.field_1672.method_1447(-this.key - 1).method_27445().getString();
/*     */     } else {
/* 226 */       keyName = class_3675.method_15985(this.key, -1).method_27445().getString();
/*     */     } 
/* 228 */     if (!this.shiftMod && !this.ctrlMod && !this.altMod && !this.superMod) return keyName;
/*     */     
/* 230 */     StringBuilder builder = new StringBuilder();
/* 231 */     if (this.shiftMod) builder.append(AxiomI18n.get("axiom.keymod.shift")).append("+"); 
/* 232 */     if (this.ctrlMod) {
/* 233 */       if (class_310.field_1703) {
/* 234 */         builder.append(AxiomI18n.get("axiom.keymod.mac_cmd")).append("+");
/*     */       } else {
/* 236 */         builder.append(AxiomI18n.get("axiom.keymod.ctrl")).append("+");
/*     */       } 
/*     */     }
/* 239 */     if (this.altMod) builder.append(AxiomI18n.get("axiom.keymod.alt")).append("+"); 
/* 240 */     if (this.superMod) {
/* 241 */       if (class_310.field_1703) {
/* 242 */         builder.append(AxiomI18n.get("axiom.keymod.ctrl")).append("+");
/* 243 */       } else if (class_156.method_668() == class_156.class_158.field_1133) {
/* 244 */         builder.append(AxiomI18n.get("axiom.keymod.win_super")).append("+");
/*     */       } else {
/* 246 */         builder.append(AxiomI18n.get("axiom.keymod.super")).append("+");
/*     */       } 
/*     */     }
/* 249 */     builder.append(keyName);
/*     */     
/* 251 */     return builder.toString();
/*     */   }
/*     */   
/*     */   public boolean wouldBePressed(int key, boolean shiftMod, boolean ctrlMod, boolean altMod, boolean superMod) {
/* 255 */     if (this.key == 0) return false; 
/* 256 */     if (this.key != key) return false;
/*     */     
/* 258 */     if (this.shiftMod != shiftMod) return false; 
/* 259 */     if (this.ctrlMod != (class_310.field_1703 ? superMod : ctrlMod)) return false; 
/* 260 */     if (this.altMod != altMod) return false; 
/* 261 */     if (this.superMod != (class_310.field_1703 ? ctrlMod : superMod)) return false;
/*     */     
/* 263 */     return true;
/*     */   }
/*     */   
/*     */   public boolean isDownUsingGLFW() {
/* 267 */     if (this.key == 0) {
/* 268 */       return false;
/*     */     }
/*     */     
/* 271 */     long window = class_310.method_1551().method_22683().method_4490();
/* 272 */     if (this.key < 0)
/* 273 */     { if (GLFW.glfwGetMouseButton(window, -this.key - 1) == 0) return false;
/*     */        }
/* 275 */     else if (GLFW.glfwGetKey(window, this.key) == 0) { return false; }
/*     */ 
/*     */     
/* 278 */     if (this.shiftMod != class_437.method_25442()) return false; 
/* 279 */     if (this.ctrlMod != class_437.method_25441()) return false; 
/* 280 */     if (this.altMod != class_437.method_25443()) return false;
/*     */     
/* 282 */     return true;
/*     */   }
/*     */   
/*     */   public boolean isDown() {
/* 286 */     return (areAllModifiersDown() && isDownIgnoreMods());
/*     */   }
/*     */   
/*     */   public boolean isDownIgnoreMods() {
/* 290 */     if (this.key == 0) {
/* 291 */       return false;
/*     */     }
/*     */     
/* 294 */     if (EditorUI.isActive() && EditorUI.isImGuiContextActive()) {
/* 295 */       if (this.key < 0)
/* 296 */       { if (!EditorUI.getIO().getMouseDown(-this.key - 1)) return false;
/*     */          }
/* 298 */       else if (!EditorUI.getIO().getKeysDown(this.key)) { return false; }
/*     */     
/*     */     } else {
/* 301 */       long window = class_310.method_1551().method_22683().method_4490();
/* 302 */       if (this.key < 0)
/* 303 */       { if (GLFW.glfwGetMouseButton(window, -this.key - 1) == 0) return false;
/*     */          }
/* 305 */       else if (GLFW.glfwGetKey(window, this.key) == 0) { return false; }
/*     */     
/*     */     } 
/*     */     
/* 309 */     return true;
/*     */   }
/*     */   
/*     */   public boolean isPressed(boolean repeat) {
/* 313 */     return (areAllModifiersDown() && isPressedIgnoreMods(repeat));
/*     */   }
/*     */   
/*     */   public boolean isPressedIgnoreMods(boolean repeat) {
/* 317 */     if (this.key == 0) {
/* 318 */       return false;
/*     */     }
/*     */     
/* 321 */     if (EditorUI.isActive() && EditorUI.isImGuiContextActive()) {
/* 322 */       if (this.key < 0)
/* 323 */       { if (!ImGui.isMouseClicked(-this.key - 1, repeat)) return false;
/*     */          }
/* 325 */       else if (!ImGui.isKeyPressed(this.key, repeat)) { return false; }
/*     */     
/*     */     } else {
/* 328 */       boolean down = isDownIgnoreMods();
/* 329 */       boolean wasDown = this.ingameDownLastTime;
/* 330 */       this.ingameDownLastTime = down;
/*     */       
/* 332 */       return (down && !wasDown);
/*     */     } 
/*     */     
/* 335 */     return true;
/*     */   }
/*     */   
/*     */   public boolean areAllModifiersDown() {
/* 339 */     if (this.key == 0) {
/* 340 */       return false;
/*     */     }
/*     */     
/* 343 */     if (EditorUI.isActive() && EditorUI.isImGuiContextActive()) {
/* 344 */       ImGuiIO io = EditorUI.getIO();
/* 345 */       if (this.shiftMod != io.getKeyShift()) return false; 
/* 346 */       if (this.ctrlMod != (class_310.field_1703 ? io.getKeySuper() : io.getKeyCtrl())) return false; 
/* 347 */       if (this.altMod != io.getKeyAlt()) return false; 
/* 348 */       if (this.superMod != (class_310.field_1703 ? io.getKeyCtrl() : io.getKeySuper())) return false; 
/*     */     } else {
/* 350 */       if (this.shiftMod != class_437.method_25442()) return false; 
/* 351 */       if (this.ctrlMod != class_437.method_25441()) return false; 
/* 352 */       if (this.altMod != class_437.method_25443()) return false;
/*     */     
/*     */     } 
/* 355 */     return true;
/*     */   }
/*     */   
/*     */   public String getDescriptionRaw() {
/* 359 */     return this.description;
/*     */   }
/*     */   
/*     */   public String getDescription() {
/* 363 */     return AxiomI18n.get("axiom.keybinds." + this.description);
/*     */   }
/*     */ 
/*     */   
/*     */   public class_2561 getKeyMessage() {
/* 368 */     return (class_2561)class_2561.method_43470(longKeyIdentifier());
/*     */   }
/*     */ 
/*     */   
/*     */   public void setKey(LatticeInputType type, int value, boolean shiftMod, boolean ctrlMod, boolean altMod, boolean superMod) {
/* 373 */     int oldKey = this.key;
/* 374 */     switch (type) {
/*     */       case KEYSYM:
/* 376 */         this.key = value;
/*     */         break;
/*     */       
/*     */       case SCANCODE:
/*     */         return;
/*     */       case MOUSE:
/* 382 */         this.key = -value - 1;
/*     */         break;
/*     */     } 
/* 385 */     this.shiftMod = shiftMod;
/* 386 */     this.ctrlMod = ctrlMod;
/* 387 */     this.altMod = altMod;
/* 388 */     this.superMod = superMod;
/* 389 */     Keybinds.updateMapping(this, oldKey);
/*     */   }
/*     */ 
/*     */   
/*     */   public void setUnbound() {
/* 394 */     int oldKey = this.key;
/* 395 */     this.key = 0;
/* 396 */     this.shiftMod = this.ctrlMod = this.altMod = this.superMod = false;
/* 397 */     Keybinds.updateMapping(this, oldKey);
/*     */   }
/*     */ 
/*     */   
/*     */   public Collection<class_2561> getConflicts() {
/* 402 */     return List.of();
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\editor\keybinds\Keybind.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */