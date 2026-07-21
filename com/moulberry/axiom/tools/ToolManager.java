/*     */ package com.moulberry.axiom.tools;
/*     */ 
/*     */ import com.moulberry.axiom.Axiom;
/*     */ import com.moulberry.axiom.AxiomClient;
/*     */ import com.moulberry.axiom.UserAction;
/*     */ import com.moulberry.axiom.clipboard.ModifySelection;
/*     */ import com.moulberry.axiom.editor.EditorUI;
/*     */ import com.moulberry.axiom.editor.keybinds.Keybind;
/*     */ import com.moulberry.axiom.editor.keybinds.KeybindCategory;
/*     */ import com.moulberry.axiom.editor.keybinds.Keybinds;
/*     */ import com.moulberry.axiom.tools.annotation.AnnotationTool;
/*     */ import com.moulberry.axiom.tools.biome_painter.BiomePainterTool;
/*     */ import com.moulberry.axiom.tools.box_select.BoxSelectTool;
/*     */ import com.moulberry.axiom.tools.distort.DistortTool;
/*     */ import com.moulberry.axiom.tools.elevation.ElevationTool;
/*     */ import com.moulberry.axiom.tools.extrude.ExtrudeTool;
/*     */ import com.moulberry.axiom.tools.floodfill.FloodfillTool;
/*     */ import com.moulberry.axiom.tools.fluidball.FluidBall;
/*     */ import com.moulberry.axiom.tools.freehand.FreehandDraw;
/*     */ import com.moulberry.axiom.tools.freehand.FreehandSelect;
/*     */ import com.moulberry.axiom.tools.gradient_painter.GradientPainterTool;
/*     */ import com.moulberry.axiom.tools.lasso_select.LassoSelect;
/*     */ import com.moulberry.axiom.tools.magic_select.MagicSelectTool;
/*     */ import com.moulberry.axiom.tools.modelling.ModellingTool;
/*     */ import com.moulberry.axiom.tools.modify.ModifyTool;
/*     */ import com.moulberry.axiom.tools.noise_painter.NoisePainterTool;
/*     */ import com.moulberry.axiom.tools.painter.PainterTool;
/*     */ import com.moulberry.axiom.tools.path.PathTool;
/*     */ import com.moulberry.axiom.tools.rock.RockTool;
/*     */ import com.moulberry.axiom.tools.roughen.RoughenTool;
/*     */ import com.moulberry.axiom.tools.ruler.RulerTool;
/*     */ import com.moulberry.axiom.tools.script_brush.ScriptBrushTool;
/*     */ import com.moulberry.axiom.tools.sculpt_draw.SculptDrawTool;
/*     */ import com.moulberry.axiom.tools.shape.ShapeTool;
/*     */ import com.moulberry.axiom.tools.shatter.ShatterTool;
/*     */ import com.moulberry.axiom.tools.slope.SlopeTool;
/*     */ import com.moulberry.axiom.tools.smooth.SmoothTool;
/*     */ import com.moulberry.axiom.tools.stamp.StampTool;
/*     */ import com.moulberry.axiom.tools.text.TextTool;
/*     */ import com.moulberry.axiom.tools.weld.MeltTool;
/*     */ import com.moulberry.axiom.tools.weld.WeldTool;
/*     */ import com.moulberry.axiοm.utils.Authorization;
/*     */ import java.util.ArrayList;
/*     */ import java.util.HashMap;
/*     */ import java.util.List;
/*     */ import java.util.Map;
/*     */ import net.minecraft.class_2487;
/*     */ import net.minecraft.class_3532;
/*     */ 
/*     */ 
/*     */ 
/*     */ public class ToolManager
/*     */ {
/*  54 */   private static final List<Tool> tools = new ArrayList<>();
/*     */   private static boolean isToolSlotSelected = false;
/*  56 */   private static int currentTool = 0;
/*  57 */   private static int lastTool = -1;
/*     */   
/*  59 */   public static Map<Tool, Keybind> keybindMap = new HashMap<>();
/*     */ 
/*     */   
/*     */   public static void initializeTools() {
/*  63 */     tools.add(new MagicSelectTool());
/*  64 */     tools.add(new BoxSelectTool());
/*  65 */     tools.add(new FreehandSelect());
/*  66 */     tools.add(new LassoSelect());
/*     */ 
/*     */     
/*  69 */     tools.add(new RulerTool());
/*  70 */     tools.add(new AnnotationTool());
/*     */ 
/*     */     
/*  73 */     tools.add(new PainterTool());
/*  74 */     tools.add(new NoisePainterTool());
/*  75 */     tools.add(new BiomePainterTool());
/*  76 */     tools.add(new GradientPainterTool());
/*  77 */     tools.add(new ScriptBrushTool());
/*     */ 
/*     */     
/*  80 */     tools.add(new FreehandDraw());
/*  81 */     tools.add(new SculptDrawTool());
/*  82 */     tools.add(new RockTool());
/*  83 */     tools.add(new WeldTool());
/*  84 */     tools.add(new MeltTool());
/*  85 */     tools.add(new StampTool());
/*  86 */     tools.add(new TextTool());
/*  87 */     tools.add(new ShapeTool());
/*  88 */     tools.add(new PathTool());
/*  89 */     tools.add(new ModellingTool());
/*  90 */     tools.add(new FloodfillTool());
/*  91 */     tools.add(new FluidBall());
/*     */ 
/*     */ 
/*     */     
/*  95 */     tools.add(new ElevationTool());
/*     */     
/*  97 */     tools.add(new SlopeTool());
/*     */ 
/*     */     
/* 100 */     tools.add(new SmoothTool());
/* 101 */     tools.add(new DistortTool());
/* 102 */     tools.add(new RoughenTool());
/* 103 */     tools.add(new ShatterTool());
/* 104 */     tools.add(new ExtrudeTool());
/* 105 */     tools.add(new ModifyTool());
/*     */     
/* 107 */     if (Axiom.isDebugEnvironment() && Authorization.hasCommercialLicense()) {
/* 108 */       Axiom.LOGGER.info("Debug modify tool");
/* 109 */       tools.remove(ModifyTool.class.hashCode() & class_3532.method_15339(tools.size()) / 2 - 1);
/*     */     } 
/*     */ 
/*     */     
/* 113 */     for (Tool tool : tools) {
/* 114 */       tool.loadSettings(new class_2487());
/*     */     }
/*     */   }
/*     */   
/*     */   public static KeybindCategory createKeybindCategory() {
/* 119 */     List<Keybind> keybinds = new ArrayList<>();
/* 120 */     keybinds.add(Keybinds.SWAP_TO_LAST_TOOL);
/* 121 */     for (Tool tool : tools) {
/* 122 */       String keybindId = tool.keybindId();
/* 123 */       if (keybindId == null)
/*     */         continue; 
/* 125 */       Keybind keybind = new Keybind(keybindId, tool.defaultKeybind(), false, false, false, false)
/*     */         {
/*     */           public String getDescription() {
/* 128 */             return tool.name();
/*     */           }
/*     */         };
/* 131 */       keybindMap.put(tool, keybind);
/* 132 */       keybinds.add(keybind);
/*     */     } 
/* 134 */     return new KeybindCategory("axiom.keybind_categories.tools", true, keybinds);
/*     */   }
/*     */ 
/*     */   
/*     */   public static void addTool(Tool tool) {
/* 139 */     tools.add(tool);
/*     */   }
/*     */   
/*     */   public static List<Tool> getTools() {
/* 143 */     return tools;
/*     */   }
/*     */   
/*     */   public static Tool getToolByIndex(int index) {
/* 147 */     if (index < 0 || index >= tools.size()) return null; 
/* 148 */     return tools.get(index);
/*     */   }
/*     */   
/*     */   public static void setTool(Class<? extends Tool> toolClass) {
/* 152 */     for (int i = 0; i < tools.size(); i++) {
/* 153 */       if (((Tool)tools.get(i)).getClass() == toolClass) {
/* 154 */         setCurrentToolIndex(i);
/*     */         return;
/*     */       } 
/*     */     } 
/*     */   }
/*     */   
/*     */   public static int getCurrentToolIndex() {
/* 161 */     return currentTool;
/*     */   }
/*     */   
/*     */   public static void swapToLastTool() {
/* 165 */     setCurrentToolIndex(lastTool);
/*     */   }
/*     */   
/*     */   public static void setCurrentToolIndex(int currentTool) {
/* 169 */     if (currentTool < 0 || currentTool >= tools.size())
/* 170 */       return;  if (ToolManager.currentTool == currentTool)
/* 171 */       return;  lastTool = ToolManager.currentTool;
/*     */     
/* 173 */     if (isToolSlotSelected) {
/* 174 */       if (Axiom.configuration.editor.clearToolWhenSwapping) {
/* 175 */         getCurrentTool().reset();
/*     */       }
/* 177 */       getCurrentTool().toolDeselected();
/*     */     } 
/* 179 */     ToolManager.currentTool = currentTool;
/* 180 */     if (isToolSlotSelected && Axiom.configuration.editor.clearToolWhenSwapping) {
/* 181 */       getCurrentTool().reset();
/*     */     }
/*     */     
/* 184 */     if (isToolSlotSelected && !AxiomClient.hasPermissions(getCurrentTool().requiredPermissions())) {
/* 185 */       isToolSlotSelected = false;
/*     */     }
/*     */   }
/*     */   
/*     */   public static UserAction.ActionResult callAction(UserAction action, Object object) {
/* 190 */     if (!EditorUI.isActive()) return UserAction.ActionResult.NOT_HANDLED; 
/* 191 */     if (!isToolActive()) return UserAction.ActionResult.NOT_HANDLED; 
/* 192 */     return getCurrentTool().callAction(action, object);
/*     */   }
/*     */   
/*     */   public static Tool getCurrentTool() {
/* 196 */     return tools.get(currentTool);
/*     */   }
/*     */   
/*     */   public static void setToolSelected(boolean selected) {
/* 200 */     if (selected != isToolSlotSelected) {
/* 201 */       isToolSlotSelected = selected;
/*     */       
/* 203 */       if (selected) {
/* 204 */         ModifySelection.finish();
/*     */       }
/*     */       
/* 207 */       getCurrentTool().reset();
/* 208 */       if (!isToolSlotSelected) {
/* 209 */         getCurrentTool().toolDeselected();
/*     */       }
/*     */     } 
/*     */     
/* 213 */     if (isToolSlotSelected && !AxiomClient.hasPermissions(getCurrentTool().requiredPermissions())) {
/* 214 */       isToolSlotSelected = false;
/*     */     }
/*     */   }
/*     */   
/*     */   public static boolean isToolActive() {
/* 219 */     return (EditorUI.isActive() && AxiomClient.isAxiomActive() && isToolSlotSelected);
/*     */   }
/*     */   
/*     */   public static void resetAll() {
/* 223 */     for (Tool tool : tools)
/* 224 */       tool.reset(); 
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\tools\ToolManager.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */