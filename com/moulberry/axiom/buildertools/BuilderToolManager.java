/*     */ package com.moulberry.axiom.buildertools;
/*     */ 
/*     */ import com.moulberry.axiom.Axiom;
/*     */ import com.moulberry.axiom.AxiomClient;
/*     */ import com.moulberry.axiom.UserAction;
/*     */ import com.moulberry.axiom.editor.EditorUI;
/*     */ import com.moulberry.axiom.utils.Box;
/*     */ import java.util.List;
/*     */ import net.minecraft.class_2338;
/*     */ import net.minecraft.class_239;
/*     */ import net.minecraft.class_310;
/*     */ import net.minecraft.class_332;
/*     */ import net.minecraft.class_4184;
/*     */ import net.minecraft.class_4587;
/*     */ import org.joml.Matrix4f;
/*     */ 
/*     */ 
/*     */ 
/*     */ public class BuilderToolManager
/*     */ {
/*  21 */   private static final List<BuilderTool> tools = List.of(new MoveBuilderTool(), new CloneBuilderTool(), new StackBuilderTool(), new SmearBuilderTool(), new ExtrudeBuilderTool(), new EraseBuilderTool(), new MirrorBuilderTool());
/*     */   
/*     */   private static boolean toolSlotActive = false;
/*  24 */   private static int toolSlotSelected = 0;
/*     */   
/*     */   public static boolean copyAir = false;
/*     */   public static boolean copyEntities = true;
/*     */   public static boolean keepExisting = false;
/*     */   
/*     */   public static int scroll(int from, int to, int dir) {
/*  31 */     if (!canUseBuilderTools()) return -1; 
/*  32 */     if (!toolSlotActive && !Axiom.configuration.builderTools.showBuilderToolSlot) {
/*  33 */       return -1;
/*     */     }
/*  35 */     if (toolSlotActive) {
/*  36 */       if (((BuilderTool)tools.get(toolSlotSelected)).scroll(dir)) {
/*  37 */         return from;
/*     */       }
/*     */       
/*  40 */       setToolSlotActive(false);
/*  41 */       return (dir > 0) ? 8 : 0;
/*  42 */     }  if (from == 8 && to == 0) {
/*  43 */       setToolSlotActive(true);
/*  44 */       return from;
/*  45 */     }  if (from == 0 && to == 8) {
/*  46 */       setToolSlotActive(true);
/*  47 */       return from;
/*     */     } 
/*  49 */     return -1;
/*     */   }
/*     */ 
/*     */   
/*     */   public static boolean canUseBuilderTools() {
/*  54 */     if (!AxiomClient.isAxiomActive()) {
/*  55 */       return false;
/*     */     }
/*     */     
/*  58 */     for (BuilderTool tool : tools) {
/*  59 */       if (AxiomClient.hasPermissions(tool.requiredPermissions())) {
/*  60 */         return true;
/*     */       }
/*     */     } 
/*     */     
/*  64 */     return false;
/*     */   }
/*     */   
/*     */   public static void ensureSelectedToolIsUsable() {
/*  68 */     int start = toolSlotSelected;
/*     */     while (true) {
/*  70 */       BuilderTool selected = tools.get(toolSlotSelected);
/*  71 */       if (AxiomClient.hasPermissions(selected.requiredPermissions())) {
/*     */         return;
/*     */       }
/*     */       
/*  75 */       toolSlotSelected++;
/*  76 */       if (toolSlotSelected >= tools.size()) toolSlotSelected = 0; 
/*  77 */       if (toolSlotSelected == start) {
/*  78 */         toolSlotActive = false;
/*     */         return;
/*     */       } 
/*     */     } 
/*     */   }
/*     */   
/*     */   public static void setToolSlotActive(boolean active) {
/*  85 */     if (active && !canUseBuilderTools()) {
/*     */       return;
/*     */     }
/*  88 */     if (toolSlotActive != active) {
/*  89 */       ((BuilderTool)tools.get(toolSlotSelected)).reset(true);
/*  90 */       toolSlotActive = active;
/*     */     } 
/*  92 */     ensureSelectedToolIsUsable();
/*     */   }
/*     */   
/*     */   public static boolean isToolSlotActive() {
/*  96 */     if (!canUseBuilderTools()) {
/*  97 */       toolSlotActive = false;
/*  98 */       return false;
/*     */     } 
/* 100 */     return (!EditorUI.isActive() && toolSlotActive);
/*     */   }
/*     */   
/*     */   public static boolean selectedToolIs(Class<? extends BuilderTool> clazz) {
/* 104 */     return clazz.isAssignableFrom(((BuilderTool)tools.get(toolSlotSelected)).getClass());
/*     */   }
/*     */   
/*     */   public static int getToolSlotSelected() {
/* 108 */     return toolSlotSelected;
/*     */   }
/*     */   
/*     */   public static int getToolCount() {
/* 112 */     return tools.size();
/*     */   }
/*     */   
/*     */   public static String getToolName(int index) {
/* 116 */     return ((BuilderTool)tools.get(index)).getName();
/*     */   }
/*     */   
/*     */   public static BuilderTool getToolForIndex(int slot) {
/* 120 */     slot %= tools.size();
/* 121 */     return tools.get(slot);
/*     */   }
/*     */   
/*     */   public static void setToolSlotSelected(int slot) {
/* 125 */     slot %= tools.size();
/*     */     
/* 127 */     int oldSlot = toolSlotSelected;
/* 128 */     toolSlotSelected = slot;
/*     */     
/* 130 */     ensureSelectedToolIsUsable();
/*     */     
/* 132 */     if (oldSlot == toolSlotSelected) {
/*     */       return;
/*     */     }
/*     */     
/* 136 */     Box box = ((BuilderTool)tools.get(oldSlot)).getBox();
/*     */     
/* 138 */     ((BuilderTool)tools.get(oldSlot)).reset(true);
/* 139 */     ((BuilderTool)tools.get(toolSlotSelected)).reset(true);
/*     */     
/* 141 */     if (box != null) {
/* 142 */       ((BuilderTool)tools.get(toolSlotSelected)).setBox(box);
/*     */     }
/*     */   }
/*     */   
/*     */   public static boolean shouldRenderBlockOutline(class_2338 blockPos) {
/* 147 */     return ((BuilderTool)tools.get(toolSlotSelected)).shouldRenderBlockOutline(blockPos);
/*     */   }
/*     */   
/*     */   public static void renderScreen(class_332 guiGraphics, int screenWidth, int screenHeight, float partialTick) {
/* 151 */     ((BuilderTool)tools.get(toolSlotSelected)).renderScreen(guiGraphics, screenWidth, screenHeight, partialTick);
/*     */   }
/*     */   
/*     */   public static void renderWorld(class_4184 camera, long time, class_4587 matrices, Matrix4f projection) {
/* 155 */     ((BuilderTool)tools.get(toolSlotSelected)).renderWorld(camera, time, matrices, projection);
/*     */   }
/*     */   
/*     */   public static List<String> getKeyHints() {
/* 159 */     return ((BuilderTool)tools.get(toolSlotSelected)).getKeyHints();
/*     */   }
/*     */   
/*     */   public static boolean setPos1(class_2338 position) {
/* 163 */     return ((BuilderTool)tools.get(toolSlotSelected)).setPos1(position);
/*     */   }
/*     */   
/*     */   public static boolean setPos2(class_2338 position) {
/* 167 */     return ((BuilderTool)tools.get(toolSlotSelected)).setPos2(position);
/*     */   }
/*     */   
/*     */   public static UserAction.ActionResult callAction(UserAction userAction, Object object) {
/* 171 */     if (!isToolSlotActive()) return UserAction.ActionResult.NOT_HANDLED; 
/* 172 */     switch (userAction) {
/*     */       case UNDO:
/* 174 */         if (((BuilderTool)tools.get(toolSlotSelected)).canBeReset()) {
/* 175 */           ((BuilderTool)tools.get(toolSlotSelected)).reset(false);
/* 176 */           return UserAction.ActionResult.USED_STOP;
/*     */         } 
/* 178 */         return UserAction.ActionResult.NOT_HANDLED;
/*     */ 
/*     */       
/*     */       case REDO:
/* 182 */         if (((BuilderTool)tools.get(toolSlotSelected)).canBeReset()) {
/* 183 */           return UserAction.ActionResult.USED_STOP;
/*     */         }
/* 185 */         return UserAction.ActionResult.NOT_HANDLED;
/*     */ 
/*     */       
/*     */       case LEFT_MOUSE:
/* 189 */         ((BuilderTool)tools.get(toolSlotSelected)).leftClick((class_310.method_1551()).field_1765);
/* 190 */         return UserAction.ActionResult.USED_STOP;
/*     */       
/*     */       case RIGHT_MOUSE:
/* 193 */         ((BuilderTool)tools.get(toolSlotSelected)).rightClick((class_310.method_1551()).field_1765);
/* 194 */         return UserAction.ActionResult.USED_STOP;
/*     */     } 
/*     */     
/* 197 */     return UserAction.ActionResult.NOT_HANDLED;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static void middleClick(class_239 hitResult) {
/* 203 */     ((BuilderTool)tools.get(toolSlotSelected)).middleClick(hitResult);
/*     */   }
/*     */   
/*     */   public static void handleInput(boolean nudgeForwards, boolean nudgeBackwards) {
/* 207 */     ((BuilderTool)tools.get(toolSlotSelected)).handleInput(nudgeForwards, nudgeBackwards);
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\buildertools\BuilderToolManager.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */