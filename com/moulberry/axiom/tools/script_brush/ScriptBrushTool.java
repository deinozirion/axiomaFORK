/*     */ package com.moulberry.axiom.tools.script_brush;
/*     */ 
/*     */ import com.moulberry.axiom.AxiomClient;
/*     */ import com.moulberry.axiom.RayCaster;
/*     */ import com.moulberry.axiom.UserAction;
/*     */ import com.moulberry.axiom.VersionUtilsNbt;
/*     */ import com.moulberry.axiom.brush_shapes.BrushShape;
/*     */ import com.moulberry.axiom.clipboard.Selection;
/*     */ import com.moulberry.axiom.editor.EditorUI;
/*     */ import com.moulberry.axiom.editor.ImGuiHelper;
/*     */ import com.moulberry.axiom.editor.widgets.BrushWidget;
/*     */ import com.moulberry.axiom.editor.widgets.PresetWidget;
/*     */ import com.moulberry.axiom.editor.widgets.SelectBlockWidget;
/*     */ import com.moulberry.axiom.i18n.AxiomI18n;
/*     */ import com.moulberry.axiom.mask.LuaHelper;
/*     */ import com.moulberry.axiom.mask.MaskContext;
/*     */ import com.moulberry.axiom.mask.MaskElement;
/*     */ import com.moulberry.axiom.mask.MaskManager;
/*     */ import com.moulberry.axiom.mask.elements.ConstantMaskElement;
/*     */ import com.moulberry.axiom.pather.async.AsyncToolPathProvider;
/*     */ import com.moulberry.axiom.pather.async.AsyncToolPather;
/*     */ import com.moulberry.axiom.pather.async.AsyncToolPatherUnique;
/*     */ import com.moulberry.axiom.render.ChunkRenderOverrider;
/*     */ import com.moulberry.axiom.render.regions.ChunkedBlockRegion;
/*     */ import com.moulberry.axiom.render.regions.ChunkedBooleanRegion;
/*     */ import com.moulberry.axiom.restrictions.AxiomPermission;
/*     */ import com.moulberry.axiom.tools.Tool;
/*     */ import com.moulberry.axiom.utils.RegionHelper;
/*     */ import imgui.ImGui;
/*     */ import imgui.extension.texteditor.TextEditor;
/*     */ import imgui.extension.texteditor.TextEditorLanguageDefinition;
/*     */ import java.text.NumberFormat;
/*     */ import java.util.ArrayList;
/*     */ import java.util.EnumSet;
/*     */ import java.util.List;
/*     */ import java.util.Map;
/*     */ import java.util.Objects;
/*     */ import java.util.concurrent.atomic.AtomicInteger;
/*     */ import java.util.regex.MatchResult;
/*     */ import java.util.regex.Matcher;
/*     */ import java.util.regex.Pattern;
/*     */ import net.minecraft.class_1937;
/*     */ import net.minecraft.class_2246;
/*     */ import net.minecraft.class_2338;
/*     */ import net.minecraft.class_2382;
/*     */ import net.minecraft.class_241;
/*     */ import net.minecraft.class_243;
/*     */ import net.minecraft.class_2487;
/*     */ import net.minecraft.class_2561;
/*     */ import net.minecraft.class_2680;
/*     */ import net.minecraft.class_310;
/*     */ import net.minecraft.class_4184;
/*     */ import net.minecraft.class_4587;
/*     */ import net.minecraft.class_638;
/*     */ import org.joml.Matrix4f;
/*     */ import org.luaj.vm2.Globals;
/*     */ import org.luaj.vm2.LuaError;
/*     */ import org.luaj.vm2.LuaFunction;
/*     */ import org.luaj.vm2.LuaValue;
/*     */ 
/*     */ public class ScriptBrushTool
/*     */   implements Tool {
/*  63 */   private final ChunkedBlockRegion chunkedBlockRegion = new ChunkedBlockRegion();
/*  64 */   private final ChunkedBooleanRegion removeRegion = new ChunkedBooleanRegion();
/*     */   
/*     */   private boolean painting = false;
/*  67 */   private AsyncToolPathProvider pathProvider = null;
/*     */ 
/*     */   
/*  70 */   private final BrushWidget brushWidget = new BrushWidget();
/*  71 */   private final SelectBlockWidget selectBlockWidget = new SelectBlockWidget(false);
/*  72 */   private final PresetWidget presetWidget = new PresetWidget(this::loadSettings, this::writeSettings, "script_brush", ScriptBrushPresets.getDefaultPresets());
/*     */   
/*  74 */   private final TextEditor luaEditor = new TextEditor();
/*  75 */   private String checkedScript = null;
/*  76 */   private Globals luaGlobals = null;
/*  77 */   private LuaFunction compiledScript = null;
/*     */   
/*  79 */   private final List<ScriptArgument> customArguments = new ArrayList<>();
/*     */   
/*     */   private boolean executingOnce = false;
/*     */   private boolean ignoreMask = false;
/*  83 */   private long lastLuaCompile = 0L;
/*     */   private boolean luaDirty = false;
/*  85 */   public String luaExecutionError = null;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private boolean scriptChanged = false;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/* 333 */   private static final String LUA_DESCRIPTION = "Create a brush using a Lua script\nFunction must return block\n\n" + LuaHelper.getAvailableLuaFunctions(true) + "\nCustom directives (put at start of script):\n$once$ -> apply the script to a specific point instead of a brush\n$ignoreMask$ -> affect all blocks regardless of mask (also ignores selection)\n";
/*     */   public ScriptBrushTool() { TextEditorLanguageDefinition lang = LuaHelper.createTextEditorLanguageDefinition(true); this.luaEditor.setLanguageDefinition(lang); this.luaEditor.setShowWhitespaces(false); this.luaEditor.setTabSize(4); }
/*     */   public void reset() { if (this.painting) { this.painting = false; ChunkRenderOverrider.INSTANCE.release("script_brush"); }  this.chunkedBlockRegion.clear(); this.removeRegion.clear(); this.luaGlobals = null; this.compiledScript = null; if (this.pathProvider != null) { this.pathProvider.close(); this.pathProvider = null; }  }
/*     */   public UserAction.ActionResult callAction(UserAction action, Object object) { switch (action) { case RIGHT_MOUSE: reset(); if (this.checkedScript == null || this.checkedScript.isBlank()) return UserAction.ActionResult.USED_STOP;  if (!AxiomClient.hasPermission(AxiomPermission.CAN_IMPORT_BLOCKS) && this.checkedScript.replaceAll("local|function|return|if|for|then|end|and|or|nil|\\s", "").length() > 1000) { (class_310.method_1551()).field_1724.method_7353((class_2561)class_2561.method_43470("The server has limited the maximum script brush size to 1000"), false); return UserAction.ActionResult.USED_STOP; }  compileScript(); if (this.compiledScript == null) return UserAction.ActionResult.USED_STOP;  if (this.executingOnce) { RayCaster.RaycastResult result = Tool.raycastBlock(); if (result != null) { class_638 level = Objects.<class_638>requireNonNull((class_310.method_1551()).field_1687); class_2680 blockState = level.method_8320(result.blockPos()); if (blockState.method_26204() == class_2246.field_10243) return UserAction.ActionResult.USED_STOP;  executeScriptAt(result.blockPos().method_10263(), result.blockPos().method_10264(), result.blockPos().method_10260(), null); applyBlockRegionChange(); reset(); }  } else { AsyncToolPather pather = createToolPather(this.brushWidget.getBrushShape()); if (pather != null) { if (!this.painting) { this.painting = true; ChunkRenderOverrider.INSTANCE.acquire("script_brush"); }  this.pathProvider = new AsyncToolPathProvider(pather); }  }  return UserAction.ActionResult.USED_STOP;case ESCAPE: if (this.painting) { reset(); return UserAction.ActionResult.USED_STOP; }  break; }  return UserAction.ActionResult.NOT_HANDLED; }
/*     */   public void render(class_4184 camera, float tickDelta, long time, class_4587 matrices, Matrix4f projection) { if (this.luaGlobals != null) LuaHelper.updateExtraVariables(this.luaGlobals);  if (!this.painting) { RayCaster.RaycastResult result = Tool.raycastBlock(); if (result == null) { if (!this.ignoreMask)
/*     */           Selection.render(camera, time, matrices, projection, 7);  return; }  if (!this.ignoreMask)
/*     */         Selection.render(camera, time, matrices, projection, 4);  if (this.executingOnce) { Tool.renderRaycastOverlay(result, matrices, camera); } else { this.brushWidget.renderPreview(camera, class_243.method_24954((class_2382)result.getBlockPos()), matrices, projection, time, 3); }  } else if (Tool.cancelUsing()) { reset(); } else if (!Tool.isMouseDown(1)) { this.pathProvider.finish(); applyBlockRegionChange(); reset(); } else { class_638 level = (class_310.method_1551()).field_1687; if (level == null)
/*     */         return;  if (!this.ignoreMask)
/* 341 */         Selection.render(camera, time, matrices, projection, 4);  this.pathProvider.update(); float opacity = (float)Math.sin(((float)time / 1000000.0F / 50.0F / 8.0F)); this.chunkedBlockRegion.render(camera, class_243.field_1353, matrices, projection, 0.75F + opacity * 0.25F, 0.3F - opacity * 0.2F); this.removeRegion.render(camera, class_243.field_1353, matrices, projection, time, 8); }  } private void renderLuaEditor() { if (this.luaExecutionError != null) {
/* 342 */       ImGui.textColored(-16776961, "An error occurred while executing the script");
/* 343 */       ImGui.textWrapped(this.luaExecutionError);
/* 344 */       if (ImGui.button(AxiomI18n.get("axiom.generic.close"))) {
/* 345 */         this.luaExecutionError = null;
/*     */       }
/* 347 */       ImGui.separator();
/*     */     } 
/*     */     
/* 350 */     ImGuiHelper.separatorWithText("Lua Script Brush (Hover for help)");
/* 351 */     ImGuiHelper.tooltip(LUA_DESCRIPTION);
/*     */     
/* 353 */     EditorUI.imguiGlfw.enableTabInput();
/* 354 */     this.luaEditor.render("TextEditor");
/* 355 */     EditorUI.imguiGlfw.disableTabInput();
/*     */     
/* 357 */     if (this.luaEditor.isTextChanged()) {
/* 358 */       this.luaDirty = true;
/* 359 */       this.scriptChanged = true;
/*     */     } 
/*     */     
/* 362 */     if (this.luaDirty)
/* 363 */     { long time = System.currentTimeMillis();
/* 364 */       if (time > this.lastLuaCompile + 250L)
/* 365 */       { this.lastLuaCompile = time;
/* 366 */         this.luaDirty = false;
/*     */         
/* 368 */         Globals globals = LuaHelper.createSandboxed();
/*     */ 
/*     */         
/* 371 */         try { String script = this.luaEditor.getText();
/*     */           
/* 373 */           updateCustomArguments(script);
/* 374 */           String resolvedScript = applyCustomArguments(script);
/*     */           
/* 376 */           LuaValue luaValue = globals.load(resolvedScript, "main.lua");
/* 377 */           if (!luaValue.isfunction()) {
/* 378 */             this.luaEditor.setErrorMarkers(Map.of(Integer.valueOf(1), "not a function"));
/* 379 */             this.checkedScript = null;
/*     */           } else {
/* 381 */             this.luaEditor.setErrorMarkers(Map.of());
/* 382 */             this.checkedScript = script;
/*     */           }  }
/* 384 */         catch (LuaError luaError)
/* 385 */         { String message = luaError.getMessage();
/*     */           
/* 387 */           Pattern pattern = Pattern.compile(":(\\d+):");
/* 388 */           Matcher matcher = pattern.matcher(message);
/*     */           
/* 390 */           int line = 1;
/* 391 */           if (matcher.find()) {
/* 392 */             line = Integer.parseInt(matcher.group(1));
/*     */           }
/*     */           
/* 395 */           int totalLines = this.luaEditor.getTotalLines();
/* 396 */           if (line > totalLines) {
/* 397 */             line = totalLines;
/*     */           }
/*     */           
/* 400 */           String[] splitMessage = message.split(":");
/* 401 */           message = splitMessage[splitMessage.length - 1];
/*     */           
/* 403 */           this.luaEditor.setErrorMarkers(Map.of(Integer.valueOf(line), message));
/* 404 */           this.checkedScript = null; }  }  }  }
/*     */   private void compileScript() { this.compiledScript = null; this.luaGlobals = LuaHelper.createSandboxed(); class_2338.class_2339 mutableBlockPos = new class_2338.class_2339(); LuaHelper.initializeGeneric(this.luaGlobals, (x, y, z, blockState) -> { if (blockState.method_26215() && (class_310.method_1551()).field_1687 != null && !(class_310.method_1551()).field_1687.method_8320((class_2338)mutableBlockPos.method_10103(x, y, z)).method_26215()) { ChunkRenderOverrider.INSTANCE.setBlock(x, y, z, blockState); this.removeRegion.add(x, y, z); }  this.chunkedBlockRegion.addBlock(x, y, z, blockState); }); try { String resolvedScript = applyCustomArguments(this.checkedScript); this.compiledScript = LuaHelper.compile(resolvedScript, this.luaGlobals); this.luaExecutionError = null; } catch (LuaError luaError) { String message = luaError.getMessage(); String[] splitMessage = message.split(":"); this.luaExecutionError = splitMessage[splitMessage.length - 1]; }  }
/*     */   private void applyBlockRegionChange() { if (this.chunkedBlockRegion.isEmpty()) return;  String countString = NumberFormat.getInstance().format(this.chunkedBlockRegion.count()); String historyDescription = AxiomI18n.get("axiom.history_description.modified", new Object[] { countString }); RegionHelper.pushBlockRegionChange(this.chunkedBlockRegion, historyDescription); }
/*     */   private AsyncToolPather createToolPather(BrushShape brushShape) { class_638 level = (class_310.method_1551()).field_1687; if (level == null) return null;  MaskElement destMask = this.ignoreMask ? (MaskElement)new ConstantMaskElement(true) : MaskManager.getDestMask(); MaskContext maskContext = new MaskContext((class_1937)level); class_2338.class_2339 mutableBlockPos = new class_2338.class_2339(); if (this.compiledScript != null) return (AsyncToolPather)new AsyncToolPatherUnique(brushShape, (x, y, z) -> { if (!destMask.test(maskContext.reset(), x, y, z) || this.compiledScript == null)
/*     */               return;  class_2680 blockState = level.method_8320((class_2338)mutableBlockPos.method_10103(x, y, z)); if (blockState.method_26204() == class_2246.field_10243)
/*     */               return;  executeScriptAt(x, y, z, blockState); });  return null; }
/*     */   private void executeScriptAt(int x, int y, int z, class_2680 old) { LuaHelper.setPosition(this.luaGlobals, x, y, z); try { LuaValue value = this.compiledScript.call(); if (value.isint()) { class_2680 outState = LuaHelper.internalIdToState(value.toint()); if (outState != null) { if (old != null && !old.method_26215() && outState.method_26215()) { ChunkRenderOverrider.INSTANCE.setBlock(x, y, z, outState); this.removeRegion.add(x, y, z); }  this.chunkedBlockRegion.addBlock(x, y, z, outState); }  } else if (!value.isnil()) { this.luaExecutionError = "expected block or nil output, got " + value.typename() + " instead"; reset(); }  } catch (LuaError luaError) { String message = luaError.getMessage(); String[] splitMessage = message.split(":"); this.luaExecutionError = splitMessage[splitMessage.length - 1]; reset(); }  }
/* 411 */   public void displayImguiOptions() { if (!this.executingOnce) { ImGuiHelper.separatorWithText(AxiomI18n.get("axiom.tool.generic.brush")); this.brushWidget.displayImgui(); }  ImGuiHelper.separatorWithText(AxiomI18n.get("axiom.widget.presets")); this.presetWidget.displayImgui(this.scriptChanged); this.scriptChanged = false; if (!this.customArguments.isEmpty()) { ImGuiHelper.separatorWithText("Arguments"); for (int i = 0; i < this.customArguments.size(); i++) { ScriptArgument customArgument = this.customArguments.get(i); customArgument.displayImgui(this.selectBlockWidget, i); }  }  renderLuaEditor(); } private void updateCustomArguments(String script) { this.executingOnce = script.contains("$once$");
/* 412 */     this.ignoreMask = script.contains("$ignoreMask$");
/*     */     
/* 414 */     Pattern pattern = Pattern.compile("\\$([^$()\n]+)(?:\\(([^$\n]*)\\))?\\$");
/* 415 */     Matcher matcher = pattern.matcher(script);
/*     */     
/* 417 */     int index = 0;
/* 418 */     while (matcher.find()) {
/* 419 */       ScriptArgument scriptArgument = ScriptArgument.parse(matcher.group(1), matcher.group(2));
/* 420 */       if (scriptArgument != null) {
/* 421 */         if (index >= this.customArguments.size()) {
/* 422 */           this.customArguments.add(scriptArgument);
/*     */         } else {
/* 424 */           ScriptArgument old = this.customArguments.get(index);
/* 425 */           if (old.type != scriptArgument.type || !old.name.equals(scriptArgument.name)) {
/* 426 */             this.customArguments.set(index, scriptArgument);
/*     */           }
/*     */         } 
/*     */         
/* 430 */         index++;
/*     */       } 
/*     */     } 
/*     */     
/* 434 */     while (this.customArguments.size() > index) {
/* 435 */       this.customArguments.remove(this.customArguments.size() - 1);
/*     */     } }
/*     */ 
/*     */   
/*     */   private String applyCustomArguments(String script) {
/* 440 */     if (this.executingOnce) {
/* 441 */       script = script.replace("$once$", "-- $once$");
/*     */     }
/* 443 */     if (this.ignoreMask) {
/* 444 */       script = script.replace("$ignoreMask$", "-- $ignoreMask$");
/*     */     }
/*     */     
/* 447 */     Pattern pattern = Pattern.compile("\\$([^$()\n]+)(?:\\(([^$\n]*)\\))?\\$");
/* 448 */     Matcher matcher = pattern.matcher(script);
/*     */     
/* 450 */     AtomicInteger index = new AtomicInteger(0);
/* 451 */     return matcher.replaceAll(match -> {
/*     */           ScriptArgument defaultArgument = ScriptArgument.parse(matcher.group(1), matcher.group(2));
/*     */           if (defaultArgument != null) {
/*     */             int indexI = index.getAndIncrement();
/*     */             if (indexI >= this.customArguments.size()) {
/*     */               return defaultArgument.toLuaString();
/*     */             }
/*     */             ScriptArgument customArgument = this.customArguments.get(indexI);
/*     */             return (customArgument.type == defaultArgument.type) ? customArgument.toLuaString() : defaultArgument.toLuaString();
/*     */           } 
/*     */           return matcher.group().replace("$", "\\$");
/*     */         });
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String listenForEsc() {
/* 473 */     if (!this.painting) return null; 
/* 474 */     return AxiomI18n.get("axiom.widget.cancel");
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean initiateAdjustment() {
/* 479 */     if (this.executingOnce) return false; 
/* 480 */     return this.brushWidget.initiateAdjustment();
/*     */   }
/*     */ 
/*     */   
/*     */   public class_241 renderAdjustment(float mouseX, float mouseY, class_241 mouseDelta) {
/* 485 */     if (this.executingOnce) return mouseDelta; 
/* 486 */     return this.brushWidget.renderAdjustment(mouseX, mouseY, mouseDelta);
/*     */   }
/*     */ 
/*     */   
/*     */   public String name() {
/* 491 */     return AxiomI18n.get("axiom.tool.script_brush");
/*     */   }
/*     */ 
/*     */   
/*     */   public void writeSettings(class_2487 tag) {
/* 496 */     tag.method_10582("Script", this.luaEditor.getText());
/*     */   }
/*     */ 
/*     */   
/*     */   public void loadSettings(class_2487 tag) {
/* 501 */     String script = VersionUtilsNbt.helperCompoundTagGetStringOr(tag, "Script", "");
/* 502 */     this.luaEditor.setText(script);
/*     */     
/* 504 */     this.customArguments.clear();
/* 505 */     this.executingOnce = false;
/* 506 */     this.luaDirty = true;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean showToolSmoothing() {
/* 511 */     return !this.executingOnce;
/*     */   }
/*     */ 
/*     */   
/*     */   public char iconChar() {
/* 516 */     return '';
/*     */   }
/*     */ 
/*     */   
/*     */   public String keybindId() {
/* 521 */     return "script_brush";
/*     */   }
/*     */ 
/*     */   
/*     */   public EnumSet<AxiomPermission> requiredPermissions() {
/* 526 */     return EnumSet.of(AxiomPermission.TOOL_SCRIPTBRUSH, AxiomPermission.BUILD_SECTION);
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\tools\script_brush\ScriptBrushTool.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */