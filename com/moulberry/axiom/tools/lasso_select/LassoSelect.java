/*     */ package com.moulberry.axiom.tools.lasso_select;
/*     */ 
/*     */ import com.moulberry.axiom.UserAction;
/*     */ import com.moulberry.axiom.clipboard.Selection;
/*     */ import com.moulberry.axiom.core_rendering.AxiomGpuTexture;
/*     */ import com.moulberry.axiom.editor.EditorUI;
/*     */ import com.moulberry.axiom.editor.ImGuiHelper;
/*     */ import com.moulberry.axiom.editor.keybinds.Keybinds;
/*     */ import com.moulberry.axiom.i18n.AxiomI18n;
/*     */ import com.moulberry.axiom.rasterization.Rasterization2D;
/*     */ import com.moulberry.axiom.restrictions.AxiomPermission;
/*     */ import com.moulberry.axiom.tools.Tool;
/*     */ import com.moulberry.axiom.utils.AutoCleaningDynamicTexture;
/*     */ import com.moulberry.axiom.utils.FramebufferUtils;
/*     */ import imgui.ImGui;
/*     */ import java.util.ArrayList;
/*     */ import java.util.Arrays;
/*     */ import java.util.EnumSet;
/*     */ import java.util.List;
/*     */ import java.util.Objects;
/*     */ import net.minecraft.class_1011;
/*     */ import net.minecraft.class_241;
/*     */ import net.minecraft.class_2487;
/*     */ import net.minecraft.class_276;
/*     */ import net.minecraft.class_310;
/*     */ import net.minecraft.class_4184;
/*     */ import net.minecraft.class_4587;
/*     */ import org.joml.Matrix4f;
/*     */ import org.joml.Vector2i;
/*     */ import org.joml.Vector2ic;
/*     */ 
/*     */ public class LassoSelect
/*     */   implements Tool {
/*  34 */   private byte[] points = null;
/*  35 */   private AutoCleaningDynamicTexture lassoTexture = null;
/*  36 */   private Vector2i nextScreenPos = null;
/*  37 */   private Vector2i lastScreenPos = null;
/*  38 */   private Vector2i startScreenPos = null;
/*     */   
/*  40 */   public static List<PendingLassoSelect> pendingDepthBuffer = new ArrayList<>();
/*     */   
/*  42 */   private final int[] mode = new int[] { 1 };
/*  43 */   private final int[] depth = new int[] { 1 };
/*     */   
/*     */   private boolean includeNonSolid = false;
/*     */   
/*     */   public void reset() {
/*  48 */     if (this.lassoTexture != null) {
/*  49 */       this.lassoTexture.close();
/*  50 */       this.lassoTexture = null;
/*     */     } 
/*  52 */     this.lastScreenPos = null;
/*  53 */     this.startScreenPos = null;
/*  54 */     this.points = null;
/*     */   } public UserAction.ActionResult callAction(UserAction action, Object object) {
/*     */     class_276 target;
/*     */     int width;
/*     */     int height;
/*  59 */     switch (action) {
/*     */       case RIGHT_MOUSE:
/*  61 */         if (this.points != null) {
/*  62 */           return UserAction.ActionResult.USED_STOP;
/*     */         }
/*     */         
/*  65 */         reset();
/*     */         
/*  67 */         target = class_310.method_1551().method_1522();
/*  68 */         width = target.field_1482;
/*  69 */         height = target.field_1481;
/*     */         
/*  71 */         if (width <= 0 || height <= 0) {
/*  72 */           return UserAction.ActionResult.USED_STOP;
/*     */         }
/*     */         
/*  75 */         this.points = new byte[width * height];
/*     */         
/*  77 */         return UserAction.ActionResult.USED_STOP;
/*     */       
/*     */       case ENTER:
/*  80 */         if (this.points == null) {
/*  81 */           return UserAction.ActionResult.NOT_HANDLED;
/*     */         }
/*     */         
/*  84 */         confirm();
/*     */         
/*  86 */         return UserAction.ActionResult.USED_STOP;
/*     */       
/*     */       case ESCAPE:
/*  89 */         if (this.points != null) {
/*  90 */           reset();
/*  91 */           return UserAction.ActionResult.USED_STOP;
/*     */         } 
/*     */         break;
/*     */     } 
/*  95 */     return UserAction.ActionResult.NOT_HANDLED;
/*     */   }
/*     */   
/*     */   private void confirm() {
/*  99 */     class_276 target = class_310.method_1551().method_1522();
/* 100 */     int width = target.field_1482;
/* 101 */     int height = target.field_1481;
/*     */     
/* 103 */     if (this.points.length == width * height && this.depth[0] != 0) {
/* 104 */       if (this.lastScreenPos != null && this.startScreenPos != null) {
/* 105 */         if (this.nextScreenPos == null || this.nextScreenPos.equals(this.lastScreenPos) || this.nextScreenPos.equals(this.startScreenPos)) {
/* 106 */           drawLine(this.points, width, new Vector2i((Vector2ic)this.lastScreenPos), new Vector2i((Vector2ic)this.startScreenPos));
/*     */         } else {
/* 108 */           drawLine(this.points, width, new Vector2i((Vector2ic)this.lastScreenPos), new Vector2i((Vector2ic)this.nextScreenPos));
/* 109 */           drawLine(this.points, width, new Vector2i((Vector2ic)this.nextScreenPos), new Vector2i((Vector2ic)this.startScreenPos));
/*     */         } 
/*     */       }
/* 112 */       PendingLassoSelect pendingLassoSelect = new PendingLassoSelect(this.points, width, height, this.depth[0], (this.includeNonSolid || this.depth[0] < 0), this.mode[0]);
/*     */       
/* 114 */       pendingDepthBuffer.add(pendingLassoSelect);
/*     */     } 
/* 116 */     reset();
/*     */   }
/*     */ 
/*     */   
/*     */   public void render(class_4184 camera, float tickDelta, long time, class_4587 matrices, Matrix4f projection) {
/* 121 */     if (this.points == null) {
/* 122 */       Selection.render(camera, time, matrices, projection, 7);
/*     */       return;
/*     */     } 
/* 125 */     Selection.render(camera, time, matrices, projection, 4);
/*     */ 
/*     */     
/* 128 */     if (Tool.cancelUsing()) {
/* 129 */       reset();
/*     */       
/*     */       return;
/*     */     } 
/* 133 */     class_276 target = class_310.method_1551().method_1522();
/* 134 */     int width = target.field_1482;
/* 135 */     int height = target.field_1481;
/*     */     
/* 137 */     if (this.points.length != width * height) {
/* 138 */       reset();
/*     */       
/*     */       return;
/*     */     } 
/* 142 */     boolean changed = false;
/*     */     
/* 144 */     class_241 currentMousePosition = new class_241(EditorUI.getIO().getMousePosX(), EditorUI.getIO().getMousePosY());
/*     */     
/* 146 */     if (Tool.isMouseDown(1)) {
/* 147 */       List<class_241> mousePositions = new ArrayList<>(EditorUI.imguiGlfw.getCapturedInterframeMousePositions());
/* 148 */       mousePositions.add(currentMousePosition);
/*     */       
/* 150 */       for (class_241 mousePosition : mousePositions) {
/* 151 */         class_241 screenPos = EditorUI.getMouseViewportFraction(mousePosition.field_1343, mousePosition.field_1342);
/*     */         
/* 153 */         int x = (int)(screenPos.field_1343 * width);
/* 154 */         int y = (int)(screenPos.field_1342 * height);
/*     */         
/* 156 */         if (x < 0) x = 0; 
/* 157 */         if (y < 0) y = 0; 
/* 158 */         if (x >= width) x = width - 1; 
/* 159 */         if (y >= height) y = height - 1;
/*     */         
/* 161 */         Vector2i screenPosInt = new Vector2i(x, y);
/*     */         
/* 163 */         if (this.startScreenPos == null) {
/* 164 */           this.startScreenPos = new Vector2i((Vector2ic)screenPosInt);
/*     */         }
/*     */         
/* 167 */         if (this.lastScreenPos != null) {
/* 168 */           if (this.lastScreenPos.x != screenPosInt.x || this.lastScreenPos.y != screenPosInt.y) {
/* 169 */             drawLine(this.points, width, new Vector2i((Vector2ic)this.lastScreenPos), new Vector2i((Vector2ic)screenPosInt));
/* 170 */             this.lastScreenPos = new Vector2i((Vector2ic)screenPosInt);
/* 171 */             changed = true;
/*     */           }  continue;
/*     */         } 
/* 174 */         this.points[x + y * width] = -1;
/* 175 */         this.lastScreenPos = new Vector2i((Vector2ic)screenPosInt);
/* 176 */         changed = true;
/*     */       } 
/*     */       
/* 179 */       this.nextScreenPos = null;
/*     */     } else {
/* 181 */       class_241 screenPos = EditorUI.getMouseViewportFraction(currentMousePosition.field_1343, currentMousePosition.field_1342);
/*     */       
/* 183 */       int x = (int)(screenPos.field_1343 * width);
/* 184 */       int y = (int)(screenPos.field_1342 * height);
/*     */       
/* 186 */       if (x > 0 && y > 0 && x < width - 1 && y < height - 1) {
/* 187 */         Vector2i nextScreenPos = new Vector2i(x, y);
/* 188 */         if (this.nextScreenPos == null || this.nextScreenPos.x != nextScreenPos.x || this.nextScreenPos.y != nextScreenPos.y) {
/* 189 */           this.nextScreenPos = nextScreenPos;
/* 190 */           changed = true;
/*     */         } 
/* 192 */       } else if (this.nextScreenPos != null) {
/* 193 */         this.nextScreenPos = null;
/* 194 */         changed = true;
/*     */       } 
/*     */     } 
/*     */     
/* 198 */     if (this.lassoTexture == null) {
/* 199 */       this.lassoTexture = new AutoCleaningDynamicTexture(width, height, true);
/* 200 */       changed = true;
/*     */     } 
/*     */     
/* 203 */     class_1011 pixels = this.lassoTexture.method_4525();
/* 204 */     if (pixels == null || pixels.method_4307() != width || pixels.method_4323() != height) {
/* 205 */       this.lassoTexture.close();
/* 206 */       this.lassoTexture = new AutoCleaningDynamicTexture(width, height, true);
/* 207 */       pixels = Objects.<class_1011>requireNonNull(this.lassoTexture.method_4525());
/* 208 */       changed = true;
/*     */     } 
/*     */     
/* 211 */     if (changed) {
/*     */       byte[] data;
/* 213 */       if (this.lastScreenPos != null && this.startScreenPos != null) {
/* 214 */         data = Arrays.copyOf(this.points, this.points.length);
/* 215 */         if (this.nextScreenPos == null || this.nextScreenPos.equals(this.lastScreenPos) || this.nextScreenPos.equals(this.startScreenPos)) {
/* 216 */           drawLine(data, width, new Vector2i((Vector2ic)this.lastScreenPos), new Vector2i((Vector2ic)this.startScreenPos));
/*     */         } else {
/* 218 */           drawLine(data, width, new Vector2i((Vector2ic)this.lastScreenPos), new Vector2i((Vector2ic)this.nextScreenPos));
/* 219 */           drawLine(data, width, new Vector2i((Vector2ic)this.nextScreenPos), new Vector2i((Vector2ic)this.startScreenPos));
/*     */         } 
/*     */       } else {
/* 222 */         data = this.points;
/*     */       } 
/*     */       
/* 225 */       for (int y = 0; y < height; y++) {
/* 226 */         boolean inside = false;
/* 227 */         int countUp = 0;
/* 228 */         int countDown = 0;
/* 229 */         for (int x = 0; x < width; x++) {
/* 230 */           byte value = data[x + y * width];
/* 231 */           if (value != 0) {
/* 232 */             if (this.points[x + y * width] != 0) {
/* 233 */               pixels.method_61941(x, height - y - 1, -6882);
/*     */             } else {
/* 235 */               pixels.method_61941(x, height - y - 1, -2130713314);
/*     */             } 
/*     */             
/* 238 */             if (value != -1) {
/* 239 */               countDown += value & 0xF;
/* 240 */               countUp += value >> 4 & 0xF;
/*     */               
/* 242 */               if (countUp > 0 && countDown > 0) {
/* 243 */                 int min = Math.min(countUp, countDown);
/* 244 */                 if ((min & 0x1) != 0) {
/* 245 */                   inside = !inside;
/*     */                 }
/* 247 */                 countUp -= min;
/* 248 */                 countDown -= min;
/*     */               } 
/*     */             } 
/* 251 */           } else if (inside) {
/* 252 */             pixels.method_61941(x, height - y - 1, -2130713314);
/*     */           } else {
/* 254 */             pixels.method_61941(x, height - y - 1, 0);
/*     */           } 
/*     */         } 
/*     */       } 
/*     */       
/* 259 */       this.lassoTexture.method_4524();
/*     */     } 
/*     */     
/* 262 */     FramebufferUtils.blitToMainBlend(new AxiomGpuTexture(this.lassoTexture.method_4624()), width, height);
/*     */   }
/*     */   
/*     */   private static void drawLine(byte[] data, int stride, Vector2i from, Vector2i to) {
/* 266 */     Rasterization2D.dda(from, to, (x1, y1) -> {
/*     */           if (x1 == from.x && y1 == from.y) {
/*     */             return;
/*     */           }
/*     */           int lastIndex = from.x + from.y * stride;
/*     */           int index = x1 + y1 * stride;
/*     */           byte lastValue = data[lastIndex];
/*     */           byte value = data[index];
/*     */           if (from.y < y1) {
/*     */             if (value == 0 || value == -1) {
/*     */               data[index] = 1;
/*     */             } else {
/*     */               int down = (value & 0xF) + 1;
/*     */               int up = value >> 4 & 0xF;
/*     */               data[index] = (byte)((up & 0xF) << 4 | down & 0xF);
/*     */             } 
/*     */             if (lastValue == 0 || lastValue == -1) {
/*     */               data[lastIndex] = 16;
/*     */             } else {
/*     */               int down = lastValue & 0xF;
/*     */               int up = (lastValue >> 4 & 0xF) + 1;
/*     */               data[lastIndex] = (byte)((up & 0xF) << 4 | down & 0xF);
/*     */             } 
/*     */           } else if (from.y > y1) {
/*     */             if (value == 0 || value == -1) {
/*     */               data[index] = 16;
/*     */             } else {
/*     */               int down = value & 0xF;
/*     */               int up = (value >> 4 & 0xF) + 1;
/*     */               data[index] = (byte)((up & 0xF) << 4 | down & 0xF);
/*     */             } 
/*     */             if (lastValue == 0 || lastValue == -1) {
/*     */               data[lastIndex] = 1;
/*     */             } else {
/*     */               int down = (lastValue & 0xF) + 1;
/*     */               int up = lastValue >> 4 & 0xF;
/*     */               data[lastIndex] = (byte)((up & 0xF) << 4 | down & 0xF);
/*     */             } 
/*     */           } else if (value == 0) {
/*     */             data[index] = -1;
/*     */           } 
/*     */           from.x = x1;
/*     */           from.y = y1;
/*     */         });
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void displayImguiOptions() {
/* 316 */     ImGuiHelper.separatorWithText(AxiomI18n.get("axiom.tool.lasso_select"));
/*     */     
/* 318 */     ImGui.sliderInt(AxiomI18n.get("axiom.tool.lasso_select.depth"), this.depth, -64, 64);
/* 319 */     ImGuiHelper.tooltip(AxiomI18n.get("axiom.widget.ctrl_click_hint"));
/*     */     
/* 321 */     if (this.depth[0] > 0 && ImGui.checkbox(AxiomI18n.get("axiom.tool.lasso_select.include_non_solid"), this.includeNonSolid)) {
/* 322 */       this.includeNonSolid = !this.includeNonSolid;
/*     */     }
/* 324 */     ImGuiHelper.separatorWithText(AxiomI18n.get("axiom.tool.selection"));
/* 325 */     ImGuiHelper.combo(AxiomI18n.get("axiom.tool.selection.mode"), this.mode, new String[] {
/* 326 */           AxiomI18n.get("axiom.tool.selection.replace"), 
/* 327 */           AxiomI18n.get("axiom.tool.selection.add"), 
/* 328 */           AxiomI18n.get("axiom.tool.selection.subtract"), 
/* 329 */           AxiomI18n.get("axiom.tool.selection.intersect")
/*     */         });
/*     */     
/* 332 */     if (this.points != null) {
/* 333 */       ImGui.separator();
/* 334 */       if (ImGui.button("Confirm (" + Keybinds.CONFIRM.longKeyIdentifier() + ")")) {
/* 335 */         confirm();
/*     */       }
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public String listenForEsc() {
/* 342 */     if (this.points != null) {
/* 343 */       return null;
/*     */     }
/* 345 */     return AxiomI18n.get("axiom.widget.cancel");
/*     */   }
/*     */   
/*     */   public String name() {
/* 349 */     return AxiomI18n.get("axiom.tool.lasso_select");
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void writeSettings(class_2487 tag) {}
/*     */ 
/*     */ 
/*     */   
/*     */   public void loadSettings(class_2487 tag) {}
/*     */ 
/*     */   
/*     */   public char iconChar() {
/* 362 */     return '';
/*     */   }
/*     */ 
/*     */   
/*     */   public String keybindId() {
/* 367 */     return "lasso_select";
/*     */   }
/*     */ 
/*     */   
/*     */   public int defaultKeybind() {
/* 372 */     return 76;
/*     */   }
/*     */ 
/*     */   
/*     */   public EnumSet<AxiomPermission> requiredPermissions() {
/* 377 */     return EnumSet.of(AxiomPermission.TOOL_LASSOSELECT);
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\tools\lasso_select\LassoSelect.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */