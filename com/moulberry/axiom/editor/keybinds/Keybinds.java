/*     */ package com.moulberry.axiom.editor.keybinds;
/*     */ 
/*     */ import com.moulberry.axiom.configuration.AxiomConfig;
/*     */ import com.moulberry.axiom.configuration.legacy.KeybindConfigurationLegacy;
/*     */ import com.moulberry.axiom.tools.ToolManager;
/*     */ import com.moulberry.axiom.utils.StringUtils;
/*     */ import java.lang.reflect.Field;
/*     */ import java.util.HashMap;
/*     */ import java.util.HashSet;
/*     */ import java.util.List;
/*     */ import java.util.Map;
/*     */ import java.util.Set;
/*     */ 
/*     */ public class Keybinds {
/*  15 */   public static Map<Integer, Set<Keybind>> keybindsForKey = new HashMap<>();
/*     */   
/*  17 */   public static final Keybind ROTATE_CAMERA = new Keybind("rotate_camera", -1, false, false, false, false);
/*  18 */   public static final Keybind PICK_BLOCK = new Keybind("pick_block", -3, false, false, false, false);
/*  19 */   public static final Keybind USE_TOOL = new Keybind("use_tool", -2, false, false, false, false);
/*  20 */   public static final Keybind ARCBALL_CAMERA = new Keybind("arcball_camera", -1, false, true, false, false);
/*  21 */   public static final Keybind ARCBALL_CARDINAL_SNAP = new Keybind("arcball_cardinal_snap", 0, false, false, false, false);
/*  22 */   public static final Keybind PAN_CAMERA = new Keybind("pan_camera", -2, false, true, false, false);
/*  23 */   public static final Keybind CROSSHAIR_CAMERA = new Keybind("crosshair_camera", -2, false, false, false, false);
/*  24 */   public static final Keybind ADJUST_RADIUS = new Keybind("adjust_radius", -3, false, true, false, false);
/*  25 */   public static final Keybind ADJUST_SPEED = new Keybind("adjust_speed", 0, false, false, false, false);
/*     */   
/*  27 */   public static final Keybind CONFIRM = new Keybind("confirm", 257, false, false, false, false);
/*  28 */   public static final Keybind UNDO = new Keybind("undo", 90, false, true, false, false);
/*  29 */   public static final Keybind REDO = new Keybind("redo", 89, false, true, false, false);
/*  30 */   public static final Keybind COPY = new Keybind("copy", 67, false, true, false, false);
/*  31 */   public static final Keybind COPY_WITH_AIR = new Keybind("copy_with_air", 0, false, false, false, false);
/*  32 */   public static final Keybind PASTE = new Keybind("paste", 86, false, true, false, false);
/*  33 */   public static final Keybind DELETE = new Keybind("delete", 261, false, false, false, false);
/*  34 */   public static final Keybind CUT = new Keybind("cut", 88, false, true, false, false);
/*  35 */   public static final Keybind DUPLICATE = new Keybind("duplicate", 74, false, true, false, false);
/*  36 */   public static final Keybind EXTRUDE_POINT = new Keybind("extrude_point", 69, false, false, false, false);
/*  37 */   public static final Keybind SAVE_BLUEPRINT = new Keybind("save_blueprint", 80, false, true, false, false);
/*     */   
/*  39 */   public static final Keybind SHOW_SELECTION = new Keybind("show_selection", 0, false, false, false, false);
/*  40 */   public static final Keybind SHOW_BIOMES = new Keybind("show_biomes", 66, false, true, false, false);
/*  41 */   public static final Keybind SHOW_ANNOTATIONS = new Keybind("show_annotations", 0, false, true, false, false);
/*  42 */   public static final Keybind SHOW_DISPLAY_ENTITY_GIZMOS = new Keybind("show_display_entity_gizmos", 0, false, false, false, false);
/*  43 */   public static final Keybind SHOW_MARKER_ENTITY_GIZMOS = new Keybind("show_marker_entity_gizmos", 0, false, false, false, false);
/*  44 */   public static final Keybind SHOW_COLLISION_MESH = new Keybind("show_collision_mesh", 0, false, false, false, false);
/*  45 */   public static final Keybind SHOW_LIGHT_BLOCKS = new Keybind("show_light_blocks", 0, false, false, false, false);
/*  46 */   public static final Keybind SHOW_STRUCTURE_VOID_BLOCKS = new Keybind("show_structure_void_blocks", 0, false, false, false, false);
/*     */   
/*  48 */   public static final Keybind QUICK_FILL = new Keybind("quick_fill", 70, false, true, false, false);
/*  49 */   public static final Keybind QUICK_REPLACE = new Keybind("quick_replace", 82, false, true, false, false);
/*     */   
/*  51 */   public static final Keybind ROTATE_PLACEMENT = new Keybind("rotate_placement", 82, false, true, false, false);
/*  52 */   public static final Keybind FLIP_PLACEMENT = new Keybind("flip_placement", 70, false, true, false, false);
/*  53 */   public static final Keybind PASTE_AND_SELECT = new Keybind("paste_and_select", 0, false, false, false, false);
/*     */   
/*     */   public static boolean useVanillaMovement = true;
/*  56 */   public static final Keybind MOVE_QUICK = new Keybind("move_quick", 341, false, false, false, false);
/*  57 */   public static final Keybind MOVE_FORWARD = new Keybind("move_forward", 87, false, false, false, false);
/*  58 */   public static final Keybind MOVE_LEFT = new Keybind("move_left", 65, false, false, false, false);
/*  59 */   public static final Keybind MOVE_BACKWARD = new Keybind("move_backward", 83, false, false, false, false);
/*  60 */   public static final Keybind MOVE_RIGHT = new Keybind("move_right", 68, false, false, false, false);
/*  61 */   public static final Keybind MOVE_UP = new Keybind("move_up", 32, false, false, false, false);
/*  62 */   public static final Keybind MOVE_DOWN = new Keybind("move_down", 340, false, false, false, false);
/*     */   
/*  64 */   public static final Keybind SWAP_TO_LAST_TOOL = new Keybind("swap_to_last_tool", 0, false, false, false, false);
/*     */   
/*  66 */   public static final Keybind COPY_INGAME = new Keybind("copy_ingame", 67, false, true, false, false);
/*  67 */   public static final Keybind BUILDER_TOOL_DELETE = new Keybind("builder_tool_delete", 261, false, false, false, false);
/*     */   
/*  69 */   public static final Keybind NUDGE_FORWARDS = new Keybind("nudge_forwards", 265, false, false, false, false);
/*  70 */   public static final Keybind NUDGE_BACKWARDS = new Keybind("nudge_backwards", 264, false, false, false, false);
/*  71 */   public static final Keybind NUDGE_RIGHT = new Keybind("nudge_right", 262, false, false, false, false);
/*  72 */   public static final Keybind NUDGE_LEFT = new Keybind("nudge_left", 263, false, false, false, false);
/*  73 */   public static final Keybind NUDGE_PLUS_Y = new Keybind("nudge_plus_y", 266, false, false, false, false);
/*  74 */   public static final Keybind NUDGE_MINUS_Y = new Keybind("nudge_minus_y", 267, false, false, false, false);
/*     */   
/*  76 */   public static final Keybind SELECT_VIEW_1 = new Keybind("select_view_1", 49, false, true, false, false);
/*  77 */   public static final Keybind SELECT_VIEW_2 = new Keybind("select_view_2", 50, false, true, false, false);
/*  78 */   public static final Keybind SELECT_VIEW_3 = new Keybind("select_view_3", 51, false, true, false, false);
/*  79 */   public static final Keybind SELECT_VIEW_4 = new Keybind("select_view_4", 52, false, true, false, false);
/*  80 */   public static final Keybind SELECT_VIEW_5 = new Keybind("select_view_5", 53, false, true, false, false);
/*  81 */   public static final Keybind SELECT_VIEW_6 = new Keybind("select_view_6", 54, false, true, false, false);
/*  82 */   public static final Keybind SELECT_VIEW_7 = new Keybind("select_view_7", 55, false, true, false, false);
/*  83 */   public static final Keybind SELECT_VIEW_8 = new Keybind("select_view_8", 56, false, true, false, false);
/*  84 */   public static final Keybind SELECT_VIEW_9 = new Keybind("select_view_9", 57, false, true, false, false);
/*     */   
/*  86 */   public static final List<Keybind> SELECT_VIEW_KEYBINDS = List.of(SELECT_VIEW_1, SELECT_VIEW_2, SELECT_VIEW_3, SELECT_VIEW_4, SELECT_VIEW_5, SELECT_VIEW_6, SELECT_VIEW_7, SELECT_VIEW_8, SELECT_VIEW_9);
/*     */ 
/*     */   
/*  89 */   private static final KeybindCategory TOOL_KEYBINDS = ToolManager.createKeybindCategory();
/*  90 */   public static final List<Keybind> INGAME_KEYBINDS = List.of(COPY_INGAME, BUILDER_TOOL_DELETE);
/*     */   
/*  92 */   public static final List<KeybindCategory> categories = List.of(new KeybindCategory("axiom.keybind_categories.basic", true, 
/*  93 */         List.of(ROTATE_CAMERA, PICK_BLOCK, USE_TOOL, ARCBALL_CAMERA, ARCBALL_CARDINAL_SNAP, PAN_CAMERA, CROSSHAIR_CAMERA, ADJUST_RADIUS, ADJUST_SPEED)), new KeybindCategory("axiom.keybind_categories.edit", true, 
/*  94 */         List.of((Object[])new Keybind[] { CONFIRM, UNDO, REDO, COPY, COPY_WITH_AIR, PASTE, DELETE, CUT, DUPLICATE, EXTRUDE_POINT, SAVE_BLUEPRINT })), new KeybindCategory("axiom.keybind_categories.view", true, 
/*  95 */         List.of(SHOW_SELECTION, SHOW_BIOMES, SHOW_ANNOTATIONS, SHOW_DISPLAY_ENTITY_GIZMOS, SHOW_MARKER_ENTITY_GIZMOS, SHOW_COLLISION_MESH, SHOW_LIGHT_BLOCKS, SHOW_STRUCTURE_VOID_BLOCKS)), new KeybindCategory("axiom.keybind_categories.operations", true, 
/*  96 */         List.of(QUICK_FILL, QUICK_REPLACE)), new KeybindCategory("axiom.keybind_categories.placement", true, 
/*  97 */         List.of(ROTATE_PLACEMENT, FLIP_PLACEMENT, PASTE_AND_SELECT)), new KeybindCategory("axiom.keybind_categories.movement", false, 
/*  98 */         List.of(MOVE_QUICK, MOVE_FORWARD, MOVE_LEFT, MOVE_BACKWARD, MOVE_RIGHT, MOVE_UP, MOVE_DOWN)), TOOL_KEYBINDS, new KeybindCategory("axiom.keybind_categories.ingame", false, INGAME_KEYBINDS), new KeybindCategory("axiom.keybind_categories.gizmo", false, 
/*     */ 
/*     */         
/* 101 */         List.of(NUDGE_FORWARDS, NUDGE_BACKWARDS, NUDGE_RIGHT, NUDGE_LEFT, NUDGE_PLUS_Y, NUDGE_MINUS_Y)));
/*     */   
/*     */   public static boolean hasShiftCtrl = false;
/*     */   
/*     */   public static boolean hasShiftAlt = false;
/*     */   
/*     */   public static void updateMapping(Keybind keybind, int old) {
/* 108 */     if (keybind.isShiftMod() && keybind.isCtrlMod()) {
/* 109 */       hasShiftCtrl = true;
/* 110 */     } else if (categories != null && hasShiftCtrl) {
/* 111 */       hasShiftCtrl = false;
/*     */       
/* 113 */       for (KeybindCategory category : categories) {
/* 114 */         for (Keybind other : category.keybinds()) {
/* 115 */           if (other != null && other.isShiftMod() && other.isCtrlMod()) {
/* 116 */             hasShiftCtrl = true;
/*     */             
/*     */             // Byte code: goto -> 132
/*     */           } 
/*     */         } 
/*     */       } 
/*     */     } 
/* 123 */     if (keybind.isShiftMod() && keybind.isAltMod()) {
/* 124 */       hasShiftAlt = true;
/* 125 */     } else if (categories != null && hasShiftAlt) {
/* 126 */       hasShiftAlt = false;
/*     */       
/* 128 */       for (KeybindCategory category : categories) {
/* 129 */         for (Keybind other : category.keybinds()) {
/* 130 */           if (other != null && other.isShiftMod() && other.isAltMod()) {
/* 131 */             hasShiftAlt = true;
/*     */             
/*     */             // Byte code: goto -> 264
/*     */           } 
/*     */         } 
/*     */       } 
/*     */     } 
/* 138 */     if (keybind.getKey() == old)
/*     */       return; 
/* 140 */     if (old != 0 && keybindsForKey.containsKey(Integer.valueOf(old))) {
/* 141 */       Set<Keybind> set = keybindsForKey.get(Integer.valueOf(old));
/* 142 */       set.remove(keybind);
/*     */     } 
/*     */     
/* 145 */     if (keybind.getKey() != 0) {
/* 146 */       ((Set<Keybind>)keybindsForKey.computeIfAbsent(Integer.valueOf(keybind.getKey()), k -> new HashSet()))
/* 147 */         .add(keybind);
/*     */     }
/*     */   }
/*     */   
/*     */   public static void loadLegacy(KeybindConfigurationLegacy keybindConfiguration) {
/* 152 */     for (Field field : Keybinds.class.getDeclaredFields()) {
/* 153 */       if ((field.getModifiers() & 0x8) != 0)
/*     */       {
/*     */         
/* 156 */         if (field.getType() == Keybind.class)
/*     */           
/*     */           try {
/*     */ 
/*     */             
/* 161 */             Keybind keybind = (Keybind)field.get(null);
/*     */             
/* 163 */             if (keybind != SWAP_TO_LAST_TOOL)
/*     */             
/*     */             { 
/*     */               
/* 167 */               String description = keybind.getDescriptionRaw();
/* 168 */               description = StringUtils.convertSnakeToCamel(description);
/*     */               
/* 170 */               String defaultValue = keybind.toConfigValue();
/* 171 */               String keybindValue = (String)keybindConfiguration.load(String.class, description, defaultValue);
/*     */               
/* 173 */               keybindConfiguration.regularKeybinds.put(description, keybindValue); } 
/* 174 */           } catch (Exception e) {
/* 175 */             throw new RuntimeException(e);
/*     */           }   } 
/*     */     } 
/*     */   }
/*     */   
/*     */   public static void load(AxiomConfig axiomConfig) {
/* 181 */     for (Field field : Keybinds.class.getDeclaredFields()) {
/* 182 */       if ((field.getModifiers() & 0x8) != 0)
/*     */       {
/*     */         
/* 185 */         if (field.getType() == Keybind.class)
/*     */           
/*     */           try {
/*     */ 
/*     */             
/* 190 */             Keybind keybind = (Keybind)field.get(null);
/*     */             
/* 192 */             if (keybind != SWAP_TO_LAST_TOOL) {
/*     */ 
/*     */ 
/*     */               
/* 196 */               String description = keybind.getDescriptionRaw();
/* 197 */               description = StringUtils.convertSnakeToCamel(description);
/*     */               
/* 199 */               String keybindValue = (String)axiomConfig.keybinds.regularKeybinds.get(description);
/*     */               
/* 201 */               if (keybindValue != null)
/* 202 */                 keybind.loadFromConfigValue(keybindValue); 
/*     */             } 
/* 204 */           } catch (Exception e) {
/* 205 */             throw new RuntimeException(e);
/*     */           }  
/*     */       }
/*     */     } 
/* 209 */     for (Map.Entry<String, String> entry : (Iterable<Map.Entry<String, String>>)axiomConfig.keybinds.toolKeybinds.entrySet()) {
/* 210 */       for (Keybind keybind : TOOL_KEYBINDS.keybinds()) {
/* 211 */         if (keybind.getDescriptionRaw().equals(entry.getKey())) {
/* 212 */           keybind.loadFromConfigValue(entry.getValue());
/*     */         }
/*     */       } 
/*     */     } 
/*     */   }
/*     */   
/*     */   public static void save(AxiomConfig axiomConfig) {
/* 219 */     for (Field field : Keybinds.class.getDeclaredFields()) {
/* 220 */       if ((field.getModifiers() & 0x8) != 0)
/*     */       {
/*     */         
/* 223 */         if (field.getType() == Keybind.class)
/*     */           
/*     */           try {
/*     */ 
/*     */             
/* 228 */             Keybind keybind = (Keybind)field.get(null);
/*     */             
/* 230 */             if (keybind != SWAP_TO_LAST_TOOL)
/*     */             
/*     */             { 
/*     */               
/* 234 */               String description = keybind.getDescriptionRaw();
/* 235 */               description = StringUtils.convertSnakeToCamel(description);
/*     */               
/* 237 */               String keybindValue = keybind.toConfigValue();
/* 238 */               axiomConfig.keybinds.regularKeybinds.put(description, keybindValue); } 
/* 239 */           } catch (Exception exception) {} 
/*     */       }
/*     */     } 
/* 242 */     for (Keybind keybind : TOOL_KEYBINDS.keybinds())
/* 243 */       axiomConfig.keybinds.toolKeybinds.put(keybind.getDescriptionRaw(), keybind.toConfigValue()); 
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\editor\keybinds\Keybinds.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */