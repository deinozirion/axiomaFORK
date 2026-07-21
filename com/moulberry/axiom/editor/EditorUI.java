/*      */ package com.moulberry.axiom.editor;
/*      */ import com.mojang.blaze3d.platform.GlStateManager;
/*      */ import com.moulberry.axiom.Axiom;
/*      */ import com.moulberry.axiom.AxiomClient;
/*      */ import com.moulberry.axiom.ClientEvents;
/*      */ import com.moulberry.axiom.RayCaster;
/*      */ import com.moulberry.axiom.ServerConfig;
/*      */ import com.moulberry.axiom.UserAction;
/*      */ import com.moulberry.axiom.clipboard.Placement;
/*      */ import com.moulberry.axiom.clipboard.Selection;
/*      */ import com.moulberry.axiom.custom_blocks.CustomBlockState;
/*      */ import com.moulberry.axiom.custom_blocks.ServerCustomBlocks;
/*      */ import com.moulberry.axiom.editor.keybinds.Keybind;
/*      */ import com.moulberry.axiom.editor.keybinds.Keybinds;
/*      */ import com.moulberry.axiom.editor.palette.ActiveBlockHistory;
/*      */ import com.moulberry.axiom.editor.palette.CustomBlockStateOrTombstone;
/*      */ import com.moulberry.axiom.editor.palette.EditorPalette;
/*      */ import com.moulberry.axiom.editor.tutorial.TutorialManager;
/*      */ import com.moulberry.axiom.editor.tutorial.TutorialStage;
/*      */ import com.moulberry.axiom.editor.views.View;
/*      */ import com.moulberry.axiom.editor.views.ViewManager;
/*      */ import com.moulberry.axiom.editor.windows.InventoryWindow;
/*      */ import com.moulberry.axiom.editor.windows.operations.AutoshadeWindow;
/*      */ import com.moulberry.axiom.hooks.WindowExt;
/*      */ import com.moulberry.axiom.hooks.WorldRenderHook;
/*      */ import com.moulberry.axiom.i18n.AxiomI18n;
/*      */ import com.moulberry.axiom.integration.ServerIntegration;
/*      */ import com.moulberry.axiom.render.regions.ChunkedBlockRegion;
/*      */ import com.moulberry.axiom.render.regions.ChunkedBooleanRegion;
/*      */ import com.moulberry.axiom.restrictions.AxiomPermission;
/*      */ import com.moulberry.axiom.tools.Tool;
/*      */ import com.moulberry.axiom.tools.ToolManager;
/*      */ import com.moulberry.axiom.tools.magic_select.MagicSelectionFast;
/*      */ import com.moulberry.axiom.tools.shape.ShapeTool;
/*      */ import com.moulberry.axiom.utils.ChatUtils;
/*      */ import com.moulberry.axiom.utils.RegionHelper;
/*      */ import imgui.ImDrawData;
/*      */ import imgui.ImDrawList;
/*      */ import imgui.ImFont;
/*      */ import imgui.ImFontAtlas;
/*      */ import imgui.ImFontConfig;
/*      */ import imgui.ImFontGlyphRangesBuilder;
/*      */ import imgui.ImGui;
/*      */ import imgui.ImGuiIO;
/*      */ import imgui.ImGuiViewport;
/*      */ import imgui.ImVec2;
/*      */ import imgui.internal.ImGuiContext;
/*      */ import imgui.type.ImBoolean;
/*      */ import imgui.type.ImString;
/*      */ import it.unimi.dsi.fastutil.ints.Int2ObjectMap;
/*      */ import it.unimi.dsi.fastutil.ints.Int2ObjectOpenHashMap;
/*      */ import it.unimi.dsi.fastutil.ints.IntList;
/*      */ import it.unimi.dsi.fastutil.ints.IntListIterator;
/*      */ import it.unimi.dsi.fastutil.ints.IntOpenHashSet;
/*      */ import it.unimi.dsi.fastutil.objects.ObjectIterator;
/*      */ import java.io.IOException;
/*      */ import java.io.InputStream;
/*      */ import java.nio.file.Files;
/*      */ import java.nio.file.Path;
/*      */ import java.text.NumberFormat;
/*      */ import java.time.temporal.ChronoUnit;
/*      */ import java.util.ArrayList;
/*      */ import java.util.EnumSet;
/*      */ import java.util.List;
/*      */ import java.util.Locale;
/*      */ import java.util.Map;
/*      */ import java.util.Objects;
/*      */ import java.util.Optional;
/*      */ import java.util.Random;
/*      */ import java.util.Set;
/*      */ import java.util.concurrent.ThreadLocalRandom;
/*      */ import net.minecraft.class_1041;
/*      */ import net.minecraft.class_1078;
/*      */ import net.minecraft.class_124;
/*      */ import net.minecraft.class_1656;
/*      */ import net.minecraft.class_1657;
/*      */ import net.minecraft.class_1799;
/*      */ import net.minecraft.class_1934;
/*      */ import net.minecraft.class_241;
/*      */ import net.minecraft.class_243;
/*      */ import net.minecraft.class_2477;
/*      */ import net.minecraft.class_2561;
/*      */ import net.minecraft.class_2596;
/*      */ import net.minecraft.class_2680;
/*      */ import net.minecraft.class_2873;
/*      */ import net.minecraft.class_310;
/*      */ import net.minecraft.class_3298;
/*      */ import net.minecraft.class_638;
/*      */ import net.minecraft.class_640;
/*      */ import net.minecraft.class_746;
/*      */ import org.joml.Matrix4f;
/*      */ import org.joml.Matrix4fc;
/*      */ import org.joml.Quaternionfc;
/*      */ import org.joml.Vector3f;
/*      */ import org.joml.Vector4f;
/*      */ import org.lwjgl.glfw.GLFW;
/*      */ 
/*      */ public class EditorUI {
/*   99 */   public static final CustomImGuiImplGlfw imguiGlfw = new CustomImGuiImplGlfw();
/*  100 */   private static final CustomImGuiImplGl3 imguiGl3 = new CustomImGuiImplGl3();
/*      */   
/*      */   private static boolean initialized = false;
/*      */   private static boolean enabled = false;
/*      */   private static boolean isFirstFrame = false;
/*      */   private static boolean isFrameHovered = false;
/*  106 */   public static int frameX = 0;
/*  107 */   public static int frameY = 0;
/*  108 */   public static int frameWidth = 1;
/*  109 */   public static int frameHeight = 1;
/*  110 */   public static int viewportSizeX = 1;
/*  111 */   public static int viewportSizeY = 1;
/*      */   
/*      */   private static boolean activeLastFrame = false;
/*      */   
/*      */   public static boolean canProcessKeybinds = false;
/*  116 */   public static EditorMovementControls movementControls = EditorMovementControls.none();
/*      */   private static boolean adjustingTool = false;
/*  118 */   private static float adjustingToolOffsetX = 0.0F;
/*  119 */   private static float adjustingToolOffsetY = 0.0F;
/*      */   
/*  121 */   private static float savedEditorFlightSpeed = -1.0F;
/*  122 */   private static float savedGameFlightSpeed = -1.0F;
/*      */   
/*  124 */   public static Matrix4f lastProjectionMatrix = null;
/*  125 */   public static Quaternionf lastViewQuaternion = null;
/*      */   
/*  127 */   private static ImFont font = null;
/*  128 */   public static ImFont icons = null;
/*      */   
/*  130 */   private static String languageCode = null;
/*      */   
/*      */   private static boolean wasNavClose = false;
/*      */   private static boolean navClose = false;
/*  134 */   private static final Lock deferredCloseLock = new ReentrantLock();
/*  135 */   private static final IntList deferredCloseTextureIds = (IntList)new IntArrayList();
/*  136 */   private static final List<AutoCloseable> deferredClose = new ArrayList<>();
/*      */   
/*  138 */   private static final ActiveBlockHistory activeBlockHistory = new ActiveBlockHistory();
/*  139 */   private static final BlockList blockList = new BlockList();
/*      */   
/*  141 */   public static final EnumSet<EditorWarningType> warnings = EnumSet.noneOf(EditorWarningType.class);
/*  142 */   public static final List<PendingDepthAction> pendingDepthActions = new ArrayList<>();
/*      */   
/*  144 */   public static final Int2ObjectOpenHashMap<class_1799> inventoryOverrides = new Int2ObjectOpenHashMap();
/*      */   
/*  146 */   private static CustomBlockState draggingBlockFromWorld = null;
/*      */   
/*  148 */   private static float globalScale = 1.0F;
/*  149 */   private static float contentScale = 1.0F;
/*      */   
/*  151 */   private static int focusViewNextFrame = -1;
/*      */   
/*  153 */   private static float viewportX = 0.0F;
/*  154 */   private static float viewportY = 0.0F;
/*      */   
/*  156 */   private static ImGuiContext imGuiContext = null;
/*  157 */   public static ImGuiIO imGuiIO = null;
/*      */   
/*      */   public static void init() {
/*  160 */     if (initialized) {
/*      */       return;
/*      */     }
/*  163 */     initialized = true;
/*      */ 
/*      */ 
/*      */     
/*  167 */     Path path = Axiom.getInstance().getConfigDirectory().resolve("imgui.ini");
/*  168 */     if (!Files.exists(path, new java.nio.file.LinkOption[0])) {
/*      */       try {
/*  170 */         Files.write(path, "[Window][###Tools]\nPos=0,0\nSize=300,250\nCollapsed=0\nDockId=0x00000003,0\n\n[Window][###Tool Options]\nPos=0,250\nSize=300,750\nCollapsed=0\nDockId=0x00000004,0\n\n[Window][###Clipboard]\nPos=1700,0\nSize=300,200\nCollapsed=0\nDockId=0x0000000D,0\n\n[Window][###TargetInfo]\nPos=1700,0\nSize=300,200\nCollapsed=0\nDockId=0x0000000D,1\n\n[Window][###Palette]\nPos=1700,200\nSize=300,200\nCollapsed=0\nDockId=0x0000000E,0\n\n[Window][###ActiveBlock]\nPos=1700,400\nSize=300,100\nCollapsed=0\nDockId=0x0000000C,0\n\n[Window][###History]\nPos=1700,500\nSize=300,300\nCollapsed=0\nDockId=0x0000000A,0\n\n[Window][###WorldProperties]\nPos=1700,800\nSize=300,200\nCollapsed=0\nDockId=0x00000008,0\n\n[Docking][Data]\nDockSpace           ID=0x8B93E3BD Window=0xA787BDB4 Pos=0,0 Size=2000,1000 Split=X\nDockNode          ID=0x00000005 Parent=0x8B93E3BD SizeRef=1700,1000 Split=X\n DockNode        ID=0x00000001 Parent=0x00000005 SizeRef=300,1000 Split=Y\n   DockNode      ID=0x00000003 Parent=0x00000001 SizeRef=300,250 Selected=0x80AFE82B\n   DockNode      ID=0x00000004 Parent=0x00000001 SizeRef=300,750 Selected=0xECA27DCB\n DockNode        ID=0x00000002 Parent=0x00000005 SizeRef=1400,1000 CentralNode=1 Selected=0x1F1A625A\nDockNode          ID=0x00000006 Parent=0x8B93E3BD SizeRef=300,1000 Split=Y Selected=0x34064FA7\n DockNode        ID=0x00000007 Parent=0x00000006 SizeRef=300,800 Split=Y Selected=0x34064FA7\n   DockNode      ID=0x00000009 Parent=0x00000007 SizeRef=300,500 Split=Y Selected=0x34064FA7\n     DockNode    ID=0x0000000B Parent=0x00000009 SizeRef=300,400 Split=Y Selected=0x34064FA7\n       DockNode  ID=0x0000000D Parent=0x0000000B SizeRef=300,200 Selected=0x34064FA7\n       DockNode  ID=0x0000000E Parent=0x0000000B SizeRef=300,200 Selected=0x1E514AEA\n     DockNode    ID=0x0000000C Parent=0x00000009 SizeRef=300,100 Selected=0x1D216E21\n   DockNode      ID=0x0000000A Parent=0x00000007 SizeRef=300,300 Selected=0xFE0E9DDF\n DockNode        ID=0x00000008 Parent=0x00000006 SizeRef=300,200 Selected=0x602D8B84".getBytes(), new java.nio.file.OpenOption[0]);
/*  171 */       } catch (IOException iOException) {}
/*      */     }
/*      */     
/*  174 */     long oldImGuiContext = (ImGui.getCurrentContext()).ptr;
/*  175 */     imGuiContext = new ImGuiContext((ImGui.createContext()).ptr);
/*  176 */     ImGui.setCurrentContext(imGuiContext);
/*      */     
/*  178 */     imGuiIO = new ImGuiIO((ImGui.getIO()).ptr);
/*      */     
/*  180 */     Path relativePath = FabricLoader.getInstance().getGameDir().relativize(path);
/*  181 */     Axiom.dbg("Using DearImGui config: " + String.valueOf(relativePath));
/*  182 */     getIO().setIniFilename(relativePath.toString());
/*      */     
/*  184 */     getIO().addConfigFlags(1);
/*  185 */     getIO().addConfigFlags(64);
/*      */     
/*  187 */     getIO().setConfigMacOSXBehaviors(class_310.field_1703);
/*      */     
/*  189 */     imguiGlfw.init(class_310.method_1551().method_22683().method_4490(), true);
/*  190 */     imguiGl3.init("#version 150");
/*      */     
/*  192 */     contentScale = imguiGlfw.contentScale;
/*  193 */     initFonts(languageCode);
/*      */     
/*  195 */     StyleManager.initialize();
/*      */     
/*  197 */     ImGuiContext currentContext = ImGui.getCurrentContext();
/*  198 */     currentContext.ptr = oldImGuiContext;
/*  199 */     ImGui.setCurrentContext(currentContext);
/*      */   }
/*      */   
/*      */   private static void addRanges(ImFontGlyphRangesBuilder builder, short[] ranges) {
/*  203 */     for (int i = 0; i < ranges.length && ranges[i] != 0; i += 2) {
/*  204 */       int from = ranges[i] & 0xFFFF;
/*  205 */       int to = ranges[i + 1] & 0xFFFF;
/*  206 */       for (int k = from; k <= to; k++) {
/*  207 */         builder.addChar((char)k);
/*      */       }
/*      */     } 
/*      */   }
/*      */   
/*      */   public static void initFonts(String languageCode) {
/*  213 */     if (languageCode != null) {
/*  214 */       EditorUI.languageCode = languageCode;
/*      */     } else {
/*  216 */       languageCode = "en_us";
/*      */     } 
/*      */     
/*  219 */     if (!initialized) {
/*      */       return;
/*      */     }
/*      */     
/*  223 */     ImGuiIO io = getIO();
/*  224 */     ImFontAtlas fonts = io.getFonts();
/*  225 */     fonts.clear();
/*      */     
/*  227 */     int size = (int)(16.0F * getUiScale());
/*      */     
/*  229 */     ImFontGlyphRangesBuilder rangesBuilder = new ImFontGlyphRangesBuilder();
/*  230 */     rangesBuilder.addRanges(fonts.getGlyphRangesDefault());
/*      */     
/*  232 */     if (languageCode.startsWith("uk") || languageCode.startsWith("ru") || languageCode.startsWith("bg")) {
/*  233 */       addRanges(rangesBuilder, fonts.getGlyphRangesCyrillic());
/*  234 */     } else if (languageCode.startsWith("tr")) {
/*  235 */       rangesBuilder.addText("ÇçĞğİıÖöŞşÜü");
/*  236 */     } else if (languageCode.startsWith("pl")) {
/*  237 */       addRanges(rangesBuilder, new short[] { 256, 383, 0 });
/*  238 */     } else if (languageCode.startsWith("cs")) {
/*  239 */       rangesBuilder.addText("ÁáČčĎďÉéĚěÍíŇňÓóŘřŠšŤťÚúŮůÝýŽž");
/*  240 */     } else if (languageCode.startsWith("he")) {
/*  241 */       addRanges(rangesBuilder, new short[] { 1424, 1535, -1251, -1201, 0 });
/*  242 */     } else if (languageCode.startsWith("ja")) {
/*  243 */       addRanges(rangesBuilder, fonts.getGlyphRangesJapanese());
/*  244 */     } else if (languageCode.startsWith("zh")) {
/*  245 */       addRanges(rangesBuilder, fonts.getGlyphRangesChineseFull());
/*  246 */     } else if (languageCode.startsWith("ko")) {
/*  247 */       addRanges(rangesBuilder, fonts.getGlyphRangesKorean());
/*      */     } 
/*      */     
/*  250 */     class_2477 class_2477 = class_2477.method_10517(); if (class_2477 instanceof class_1078) { class_1078 clientLanguage = (class_1078)class_2477;
/*  251 */       for (String value : clientLanguage.field_5330.values()) {
/*  252 */         rangesBuilder.addText(value);
/*      */       } }
/*      */ 
/*      */     
/*  256 */     rangesBuilder.addChar('⌘');
/*  257 */     rangesBuilder.addChar('⌃');
/*  258 */     rangesBuilder.addChar('⎇');
/*  259 */     rangesBuilder.addChar('⇧');
/*  260 */     rangesBuilder.addChar('❖');
/*  261 */     rangesBuilder.addChar('⚠');
/*  262 */     rangesBuilder.addChar('←');
/*  263 */     rangesBuilder.addChar('↑');
/*  264 */     rangesBuilder.addChar('→');
/*  265 */     rangesBuilder.addChar('↓');
/*      */ 
/*      */     
/*  268 */     for (int i = 32; i <= 348; i++) {
/*  269 */       int scancode = GLFW.glfwGetKeyScancode(i);
/*  270 */       if (scancode != -1) {
/*  271 */         String key = GLFW.glfwGetKeyName(i, -1);
/*  272 */         if (key != null) {
/*  273 */           rangesBuilder.addText(key);
/*  274 */           rangesBuilder.addText(key.toLowerCase());
/*  275 */           rangesBuilder.addText(key.toUpperCase());
/*  276 */           rangesBuilder.addText(key.toLowerCase(Locale.ROOT));
/*  277 */           rangesBuilder.addText(key.toUpperCase(Locale.ROOT));
/*      */         } 
/*      */       } 
/*      */     } 
/*      */ 
/*      */     
/*  283 */     ImFontConfig fontConfig = new ImFontConfig();
/*  284 */     fontConfig.setOversampleH(2);
/*  285 */     fontConfig.setOversampleV(2);
/*      */     
/*  287 */     short[] glyphRanges = rangesBuilder.buildRanges();
/*      */     
/*  289 */     fontConfig.setName("Inter (Medium), 16px");
/*  290 */     font = fonts.addFontFromMemoryTTF(loadFont("inter-medium.ttf"), size, fontConfig, glyphRanges);
/*      */     
/*  292 */     fontConfig.setMergeMode(true);
/*      */     
/*  294 */     if (languageCode.startsWith("he")) {
/*  295 */       io.getFonts().addFontFromMemoryTTF(loadFont("heebo-medium.ttf"), size, fontConfig, glyphRanges);
/*      */     }
/*  297 */     else if (languageCode.startsWith("ja")) {
/*  298 */       io.getFonts().addFontFromMemoryTTF(loadFont("notosansjp-medium.ttf"), (size * 5 / 4), fontConfig, glyphRanges);
/*      */     }
/*  300 */     else if (languageCode.startsWith("zh")) {
/*  301 */       io.getFonts().addFontFromMemoryTTF(loadFont("notosanstc-medium.ttf"), (size * 5 / 4), fontConfig, glyphRanges);
/*      */       
/*  303 */       io.getFonts().addFontFromMemoryTTF(loadFont("notosanssc-medium.ttf"), (size * 5 / 4), fontConfig, glyphRanges);
/*      */     }
/*  305 */     else if (languageCode.startsWith("ko")) {
/*  306 */       io.getFonts().addFontFromMemoryTTF(loadFont("notosanskr-medium.ttf"), (size * 5 / 4), fontConfig, glyphRanges);
/*      */     } 
/*      */ 
/*      */ 
/*      */     
/*  311 */     ImFontGlyphRangesBuilder emojiRangesBuilder = new ImFontGlyphRangesBuilder();
/*  312 */     emojiRangesBuilder.addChar('✔');
/*  313 */     emojiRangesBuilder.addChar('✖');
/*  314 */     emojiRangesBuilder.addChar('⬆');
/*  315 */     emojiRangesBuilder.addChar('⬇');
/*  316 */     emojiRangesBuilder.addChar('➡');
/*  317 */     emojiRangesBuilder.addChar('⬅');
/*  318 */     emojiRangesBuilder.addChar('☠');
/*  319 */     emojiRangesBuilder.addChar('☢');
/*  320 */     emojiRangesBuilder.addChar('❤');
/*  321 */     emojiRangesBuilder.addChar('✏');
/*  322 */     io.getFonts().addFontFromMemoryTTF(loadFont("noto-emoji-stripped-bold.ttf"), size, fontConfig, emojiRangesBuilder.buildRanges());
/*      */     
/*  324 */     fontConfig.setMergeMode(false);
/*      */     
/*  326 */     glyphRanges = new short[] { -5888, -5848, 0 };
/*      */     
/*  328 */     fontConfig.setName("Icons (don't select)");
/*  329 */     icons = fonts.addFontFromMemoryTTF(loadFont("axiomicons.ttf"), (size * 2), fontConfig, glyphRanges);
/*      */     
/*  331 */     fonts.build();
/*  332 */     imguiGl3.updateFontsTexture();
/*      */     
/*  334 */     fontConfig.destroy();
/*  335 */     fonts.clearTexData();
/*      */   }
/*      */   
/*      */   private static byte[] loadFont(String name) {
/*      */     
/*  340 */     try { Optional<class_3298> resource = class_310.method_1551().method_1478().method_14486(class_2960.method_60655("axiom", name));
/*  341 */       if (resource.isEmpty()) throw new MissingResourceException("Missing font: " + name, "Font", ""); 
/*  342 */       InputStream is = ((class_3298)resource.get()).method_14482(); 
/*  343 */       try { byte[] arrayOfByte = is.readAllBytes();
/*  344 */         if (is != null) is.close();  return arrayOfByte; } catch (Throwable throwable) { if (is != null)
/*  345 */           try { is.close(); } catch (Throwable throwable1) { throwable.addSuppressed(throwable1); }   throw throwable; }  } catch (IOException e)
/*  346 */     { throw new RuntimeException(e); }
/*      */   
/*      */   }
/*      */   
/*      */   public static ImGuiIO getIO() {
/*  351 */     return imGuiIO;
/*      */   }
/*      */   
/*      */   public static class_243 getMouseForwardsVector() {
/*  355 */     return getMouseForwardsVector(imGuiIO.getMousePosX(), imGuiIO.getMousePosY());
/*      */   }
/*      */   
/*      */   public static class_243 getMouseForwardsVector(float mouseX, float mouseY) {
/*  359 */     if (!isActive() || (!isFrameHovered && !isMovingCamera()) || lastProjectionMatrix == null || lastViewQuaternion == null) return null; 
/*  360 */     return getForwardsVector(mouseX, mouseY);
/*      */   }
/*      */   
/*      */   public static class_241 getMouseViewportFraction() {
/*  364 */     float x = (imGuiIO.getMousePosX() - viewportX - frameX) / frameWidth;
/*  365 */     float y = (imGuiIO.getMousePosY() - viewportY - frameY) / frameHeight;
/*  366 */     return new class_241(x, y);
/*      */   }
/*      */   
/*      */   public static class_241 getMouseViewportFraction(float mouseX, float mouseY) {
/*  370 */     float x = (mouseX - viewportX - frameX) / frameWidth;
/*  371 */     float y = (mouseY - viewportY - frameY) / frameHeight;
/*  372 */     return new class_241(x, y);
/*      */   }
/*      */   
/*      */   public static class_243 getForwardsVector(float mouseX, float mouseY) {
/*  376 */     float x = (mouseX - viewportX - frameX) / frameWidth * 2.0F - 1.0F;
/*  377 */     float y = (mouseY - viewportY - frameY) / frameHeight * 2.0F - 1.0F;
/*      */     
/*  379 */     return getForwardsVectorRaw(x, y);
/*      */   }
/*      */   
/*      */   public static class_243 getForwardsVectorRaw(float x, float y) {
/*  383 */     if (!isMovingCamera() && (x < -1.0F || x > 1.0F || y < -1.0F || y > 1.0F)) return null;
/*      */     
/*  385 */     Matrix4f matrix = new Matrix4f((Matrix4fc)lastProjectionMatrix);
/*  386 */     matrix.invert();
/*      */ 
/*      */     
/*  389 */     Vector4f forwards = new Vector4f(x, y, 0.0F, 1.0F);
/*  390 */     forwards.mul((Matrix4fc)matrix);
/*      */ 
/*      */ 
/*      */     
/*  394 */     return (new class_243(forwards.x(), -forwards.y(), forwards.z())).method_1029();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static class_243 getMouseLookVectorFromForwards(class_243 forwards) {
/*  401 */     if (forwards == null) return null;
/*      */ 
/*      */     
/*  404 */     Vector3f view = forwards.method_46409();
/*  405 */     view.rotate((Quaternionfc)lastViewQuaternion);
/*      */     
/*  407 */     return (new class_243(view.x(), view.y(), view.z())).method_1029();
/*      */   }
/*      */   
/*      */   public static class_243 getMouseLookVector(float mouseX, float mouseY) {
/*  411 */     return getMouseLookVectorFromForwards(getMouseForwardsVector(mouseX, mouseY));
/*      */   }
/*      */   
/*      */   public static class_243 getMouseLookVector() {
/*  415 */     return getMouseLookVectorFromForwards(getMouseForwardsVector());
/*      */   }
/*      */   
/*      */   public static void clearActiveBlockHistory() {
/*  419 */     activeBlockHistory.clear();
/*      */   }
/*      */   
/*      */   public static class_2680 getActiveBlock() {
/*  423 */     return activeBlockHistory.getActive().getVanillaState();
/*      */   }
/*      */   
/*      */   public static boolean isMovingCamera() {
/*  427 */     return (movementControls != EditorMovementControls.none() || (imguiGlfw.isGrabbed() && imguiGlfw.getMouseHandledBy() == CustomImGuiImplGlfw.MouseHandledBy.GAME));
/*      */   }
/*      */   
/*      */   public static boolean allowGameInputWhileCaptureKeyboard() {
/*  431 */     return movementControls.allowGameInputWhileCaptureKeyboard();
/*      */   }
/*      */   
/*      */   public static void setupMainViewport() {
/*  435 */     class_1041 window = class_310.method_1551().method_22683();
/*      */     
/*  437 */     int frameBottom = window.field_5197 - frameY + frameHeight;
/*  438 */     GlStateManager._viewport(frameX * window.method_4489() / window.method_4480(), frameBottom * window
/*  439 */         .method_4506() / window.method_4507(), 
/*  440 */         Math.max(1, frameWidth * window.method_4489() / window.method_4480()), 
/*  441 */         Math.max(1, frameHeight * window.method_4506() / window.method_4507()));
/*      */   }
/*      */   
/*      */   public static float getUiScale() {
/*  445 */     return globalScale * contentScale;
/*      */   }
/*      */   
/*      */   public static double getNewMouseX(double x) {
/*  449 */     return x - frameX;
/*      */   }
/*      */   
/*      */   public static double getNewMouseY(double y) {
/*  453 */     return y - frameY;
/*      */   }
/*      */   
/*      */   public static int getNewGameWidth(float scale) {
/*  457 */     return Math.max(1, Math.round(frameWidth * scale));
/*      */   }
/*      */   
/*      */   public static int getNewGameHeight(float scale) {
/*  461 */     return Math.max(1, Math.round(frameHeight * scale));
/*      */   }
/*      */   
/*      */   public static boolean isFirstFrame() {
/*  465 */     return isFirstFrame;
/*      */   }
/*      */   
/*      */   private static boolean isActiveInternal() {
/*  469 */     class_746 player = (class_310.method_1551()).field_1724;
/*  470 */     return (AxiomClient.isAxiomActive(class_1934.field_9219) && enabled && (class_310.method_1551()).field_1687 != null && player != null && player == 
/*  471 */       class_310.method_1551().method_1560() && AxiomClient.hasPermission(AxiomPermission.EDITOR_USE));
/*      */   }
/*      */   
/*      */   public static void enable() {
/*  475 */     if (enabled)
/*      */       return; 
/*  477 */     class_746 player = (class_310.method_1551()).field_1724;
/*  478 */     if (!AxiomClient.hasPermission(AxiomPermission.EDITOR_USE)) {
/*  479 */       ChatUtils.error("The server has disallowed the use of the editor"); return;
/*      */     } 
/*  481 */     if (!AxiomClient.hasPermission(AxiomPermission.PLAYER_GAMEMODE_SPECTATOR)) {
/*  482 */       ChatUtils.error("The server has disallowed switching to spectator, which is required for the Editor");
/*      */       
/*      */       return;
/*      */     } 
/*  486 */     ServerIntegration.changeGameMode(class_1934.field_9219);
/*      */     
/*  488 */     if (ServerIntegration.getGameType() == class_1934.field_9219) {
/*  489 */       enabled = true;
/*  490 */       Axiom.configuration.internal.hadEditorUIOpen = true;
/*      */       
/*  492 */       inventoryOverrides.clear();
/*      */       
/*  494 */       if (Axiom.configuration.movement.separateFlightSpeeds && 
/*  495 */         player != null) {
/*  496 */         savedGameFlightSpeed = player.method_31549().method_7252();
/*  497 */         if (savedEditorFlightSpeed > 0.0F) {
/*  498 */           ServerIntegration.changeFlySpeed(savedEditorFlightSpeed);
/*      */         }
/*      */       } 
/*      */     } 
/*      */   }
/*      */ 
/*      */   
/*      */   public static void disable() {
/*  506 */     if (!enabled)
/*  507 */       return;  ServerIntegration.changeGameMode(class_1934.field_9220);
/*      */     
/*  509 */     enabled = false;
/*  510 */     Axiom.configuration.internal.hadEditorUIOpen = false;
/*      */     
/*  512 */     class_746 player = (class_310.method_1551()).field_1724;
/*  513 */     if (player == null) {
/*  514 */       inventoryOverrides.clear();
/*      */       
/*      */       return;
/*      */     } 
/*  518 */     if (ServerIntegration.getGameType() == class_1934.field_9220) {
/*  519 */       for (ObjectIterator<Int2ObjectMap.Entry<class_1799>> objectIterator = inventoryOverrides.int2ObjectEntrySet().iterator(); objectIterator.hasNext(); ) { Int2ObjectMap.Entry<class_1799> entry = objectIterator.next();
/*  520 */         player.method_31548().method_5447(entry.getIntKey(), (class_1799)entry.getValue());
/*      */         
/*  522 */         int index = entry.getIntKey();
/*  523 */         if (index < 9) {
/*  524 */           index += 36;
/*      */         }
/*  526 */         ServerIntegration.sendPacketAfterUpdates((class_2596)new class_2873(index, (class_1799)entry.getValue())); }
/*      */       
/*  528 */       inventoryOverrides.clear();
/*      */     } 
/*      */     
/*  531 */     if (Axiom.configuration.movement.separateFlightSpeeds) {
/*  532 */       savedEditorFlightSpeed = player.method_31549().method_7252();
/*  533 */       if (savedGameFlightSpeed > 0.0F) {
/*  534 */         ServerIntegration.changeFlySpeed(savedGameFlightSpeed);
/*      */       }
/*      */     } 
/*      */   }
/*      */   
/*      */   public static void toggleEnabled() {
/*  540 */     if (enabled) {
/*  541 */       disable();
/*      */     } else {
/*  543 */       enable();
/*      */     } 
/*      */   }
/*      */   
/*      */   public static void deferredCloseTextureId(int textureId) {
/*  548 */     deferredCloseLock.lock();
/*      */     try {
/*  550 */       deferredCloseTextureIds.add(textureId);
/*      */     } finally {
/*  552 */       deferredCloseLock.unlock();
/*      */     } 
/*      */   }
/*      */   
/*      */   public static void deferredClose(AutoCloseable autoCloseable) {
/*  557 */     deferredCloseLock.lock();
/*      */     try {
/*  559 */       deferredClose.add(autoCloseable);
/*      */     } finally {
/*  561 */       deferredCloseLock.unlock();
/*      */     } 
/*      */   }
/*      */   
/*      */   public static boolean isEnabled() {
/*  566 */     return enabled;
/*      */   }
/*      */   
/*      */   public static boolean isActive() {
/*  570 */     return activeLastFrame;
/*      */   }
/*      */   
/*      */   private static void transitionActiveState(boolean active) {
/*  574 */     if (activeLastFrame == active)
/*  575 */       return;  activeLastFrame = active;
/*      */ 
/*      */     
/*  578 */     class_310 minecraft = class_310.method_1551();
/*  579 */     class_1041 window = minecraft.method_22683();
/*  580 */     if (window.method_4489() > 0 && window.method_4489() <= 32768 && window.method_4506() > 0 && window.method_4506() <= 32768) {
/*  581 */       minecraft.method_15993();
/*      */     }
/*  583 */     imguiGlfw.ungrab();
/*      */     
/*  585 */     if (!activeLastFrame) {
/*      */       
/*  587 */       if (minecraft.field_1761 != null) {
/*  588 */         if (minecraft.field_1755 == null) {
/*  589 */           minecraft.field_1729.method_1610();
/*  590 */           minecraft.field_1729.method_1612();
/*      */         } else {
/*  592 */           minecraft.field_1729.method_1612();
/*  593 */           minecraft.field_1729.method_1610();
/*      */         } 
/*  595 */         minecraft.field_1729.method_1599();
/*      */       } 
/*      */     } else {
/*      */       
/*  599 */       long handle = ImGui.getMainViewport().getPlatformHandle();
/*  600 */       if (GLFW.glfwGetInputMode(handle, 208897) != 212993) {
/*  601 */         GLFW.glfwSetInputMode(handle, 208897, 212993);
/*  602 */         GLFW.glfwSetCursorPos(handle, (ImGui.getMainViewport().getSizeX() / 2.0F), (ImGui.getMainViewport().getSizeY() / 2.0F));
/*      */       } 
/*      */     } 
/*      */     
/*  606 */     imguiGlfw.setViewportWindowsHidden(!activeLastFrame);
/*      */     
/*  608 */     ServerIntegration.syncFlySpeed();
/*      */     
/*  610 */     BuilderToolManager.setToolSlotActive(false);
/*  611 */     Placement.INSTANCE.updateCutout();
/*      */   }
/*      */ 
/*      */   
/*      */   private static boolean isContextActive = false;
/*      */   
/*      */   public static boolean hasImGuiContext() {
/*  618 */     return (imGuiContext != null);
/*      */   }
/*      */   
/*      */   public static boolean isImGuiContextActive() {
/*  622 */     return (imGuiContext != null && isContextActive);
/*      */   }
/*      */   
/*      */   public static long pushImGuiContext() {
/*  626 */     isContextActive = true;
/*      */     
/*  628 */     long oldImGuiContext = (ImGui.getCurrentContext()).ptr;
/*  629 */     ImGui.setCurrentContext(imGuiContext);
/*  630 */     return oldImGuiContext;
/*      */   }
/*      */   
/*      */   public static void popImGuiContext(long oldContext) {
/*  634 */     isContextActive = (imGuiContext != null && oldContext == imGuiContext.ptr);
/*      */     
/*  636 */     ImGuiContext currentContext = ImGui.getCurrentContext();
/*  637 */     currentContext.ptr = oldContext;
/*  638 */     ImGui.setCurrentContext(currentContext);
/*      */   }
/*      */   
/*      */   public static void drawOverlay() {
/*  642 */     if (!initialized && class_310.method_1551().method_18506() instanceof net.minecraft.class_425) {
/*      */       return;
/*      */     }
/*      */     
/*  646 */     init();
/*      */     
/*  648 */     if (!StaticValues.gameHasTicked) {
/*      */       return;
/*      */     }
/*      */     
/*  652 */     GlStateManager._disableColorLogicOp();
/*      */     
/*  654 */     long oldImGuiContext = pushImGuiContext();
/*      */     try {
/*  656 */       drawOverlayInternal();
/*      */     } finally {
/*  658 */       popImGuiContext(oldImGuiContext);
/*      */     } 
/*      */   }
/*      */   
/*      */   private static void drawOverlayInternal() {
/*  663 */     int oldFrameX = frameX;
/*  664 */     int oldFrameY = frameY;
/*  665 */     int oldFrameWidth = frameWidth;
/*  666 */     int oldFrameHeight = frameHeight;
/*      */     
/*  668 */     viewportX = ImGui.getMainViewport().getPosX();
/*  669 */     viewportY = ImGui.getMainViewport().getPosY();
/*      */     
/*  671 */     if (!initialized) {
/*  672 */       throw new IllegalStateException("Tried to use EditorUI while it was not initialized");
/*      */     }
/*      */     
/*  675 */     deferredCloseLock.lock();
/*      */     try {
/*  677 */       for (IntListIterator<Integer> intListIterator = deferredCloseTextureIds.iterator(); intListIterator.hasNext(); ) { int id = ((Integer)intListIterator.next()).intValue();
/*  678 */         GlStateManager._deleteTexture(id); }
/*      */       
/*  680 */       deferredCloseTextureIds.clear();
/*      */       
/*  682 */       for (AutoCloseable closeable : deferredClose) {
/*      */         try {
/*  684 */           closeable.close();
/*  685 */         } catch (Exception exception) {}
/*      */       } 
/*  687 */       deferredClose.clear();
/*      */     } finally {
/*  689 */       deferredCloseLock.unlock();
/*      */     } 
/*      */     
/*  692 */     if ((class_310.method_1551()).field_1755 instanceof net.minecraft.class_435 || (class_310.method_1551()).field_1755 instanceof net.minecraft.class_434) {
/*      */       return;
/*      */     }
/*      */     
/*  696 */     if (!isActiveInternal()) {
/*  697 */       isFirstFrame = true;
/*  698 */       pendingDepthActions.clear();
/*  699 */       transitionActiveState(false);
/*  700 */       if (!AxiomClient.isAxiomActive(class_1934.field_9219)) enabled = false; 
/*  701 */       imguiGlfw.updateReleaseAllKeys(true);
/*      */       
/*  703 */       if (ImageReferenceWindows.hasReferenceInGameUI()) {
/*  704 */         long oldImGuiContext = pushImGuiContext();
/*      */         
/*  706 */         imguiGlfw.newFrame();
/*  707 */         ImGui.newFrame();
/*      */         
/*  709 */         ImageReferenceWindows.render();
/*      */         
/*  711 */         ImGui.render();
/*  712 */         ImGuiHelper.endFrame();
/*      */         
/*  714 */         long l1 = GLFW.glfwGetCurrentContext();
/*  715 */         ImGui.updatePlatformWindows();
/*  716 */         ImGui.renderPlatformWindowsDefault();
/*  717 */         GLFW.glfwMakeContextCurrent(l1);
/*      */         
/*  719 */         ImDrawData imDrawData = ImGui.getDrawData();
/*  720 */         if (imDrawData != null) {
/*  721 */           imguiGl3.renderDrawData(imDrawData);
/*      */         }
/*      */         
/*  724 */         popImGuiContext(oldImGuiContext);
/*      */       } 
/*      */       
/*      */       return;
/*      */     } 
/*  729 */     imguiGlfw.updateReleaseAllKeys(false);
/*      */ 
/*      */     
/*  732 */     isFirstFrame = !activeLastFrame;
/*      */     
/*  734 */     if (WorldRenderHook.hasDistance) {
/*  735 */       for (PendingDepthAction pendingDepthAction : pendingDepthActions) {
/*  736 */         if (pendingDepthAction == PendingDepthAction.ARCBALL) {
/*  737 */           movementControls = EditorMovementControls.arcballFromDepth();
/*  738 */           if (movementControls != EditorMovementControls.none()) {
/*  739 */             int key = Keybinds.ARCBALL_CAMERA.getKey();
/*  740 */             if (key != 0)
/*  741 */               imguiGlfw.setGrabbed(false, key, (frameX + frameWidth / 2.0F), (frameY + frameHeight / 2.0F)); 
/*      */           }  continue;
/*      */         } 
/*  744 */         if (pendingDepthAction == PendingDepthAction.PAN) {
/*  745 */           movementControls = EditorMovementControls.pan(); continue;
/*      */         } 
/*  747 */         int wheelY = (pendingDepthAction == PendingDepthAction.SCROLL_POSITIVE) ? 1 : -1;
/*      */         
/*  749 */         class_746 class_746 = (class_310.method_1551()).field_1724;
/*  750 */         class_243 forwards = getMouseForwardsVector();
/*      */         
/*  752 */         if (class_746 != null && forwards != null) {
/*  753 */           Vector3f view = forwards.method_46409().rotate((Quaternionfc)lastViewQuaternion).normalize();
/*      */           
/*  755 */           class_243 pos = class_746.method_19538();
/*      */           
/*  757 */           double length = (WorldRenderHook.distance * 0.05F);
/*  758 */           if (length > 4.0D) length = (4.0F + (float)Math.sqrt(length - 4.0D)); 
/*  759 */           if (length < 0.4000000059604645D) length = 0.4000000059604645D; 
/*  760 */           length *= wheelY;
/*  761 */           if (isMoveQuickDown()) length *= 2.0D;
/*      */           
/*  763 */           class_746.method_33574(pos.method_1019((new class_243(view)).method_18805(length, length, length)));
/*      */         } 
/*      */       } 
/*      */     }
/*      */     
/*  768 */     pendingDepthActions.clear();
/*      */     
/*  770 */     double grabbedMouseDeltaX = imguiGlfw.getGrabbedMouseDeltaX();
/*  771 */     double grabbedMouseDeltaY = imguiGlfw.getGrabbedMouseDeltaY();
/*      */     
/*  773 */     if (movementControls.shouldStop(imguiGlfw.isGrabbed())) {
/*  774 */       movementControls = EditorMovementControls.none();
/*      */     } else {
/*  776 */       movementControls.update(grabbedMouseDeltaX, grabbedMouseDeltaY);
/*      */     } 
/*      */     
/*  779 */     if (!ImGui.isAnyMouseDown()) {
/*  780 */       float newGlobalScale = Axiom.configuration.internal.globalScale;
/*  781 */       newGlobalScale = (int)(newGlobalScale * 16.0F) / 16.0F;
/*  782 */       if (newGlobalScale < 0.25D) newGlobalScale = 0.25F; 
/*  783 */       if (newGlobalScale > 4.0F) newGlobalScale = 4.0F;
/*      */       
/*  785 */       float newContentScale = (int)(imguiGlfw.contentScale * 16.0F) / 16.0F;
/*  786 */       if (newContentScale < 0.125D) newContentScale = 0.125F; 
/*  787 */       if (newContentScale > 8.0F) newContentScale = 8.0F;
/*      */       
/*  789 */       if (globalScale != newGlobalScale || contentScale != newContentScale) {
/*  790 */         int oldFontSize = (int)(16.0F * getUiScale());
/*  791 */         globalScale = newGlobalScale;
/*  792 */         contentScale = newContentScale;
/*  793 */         if (oldFontSize != (int)(16.0F * getUiScale())) {
/*  794 */           Axiom.dbg("Resizing EditorUI fonts from: " + oldFontSize + " to: " + (int)(16.0F * getUiScale()));
/*  795 */           initFonts(languageCode);
/*      */         } 
/*      */       } 
/*      */     } 
/*      */     
/*  800 */     imguiGlfw.newFrame();
/*  801 */     ImGui.newFrame();
/*      */ 
/*      */     
/*  804 */     canProcessKeybinds = (!ImGui.isPopupOpen("", 384) && !getIO().getWantTextInput() && !ImGuiHelper.getWantsSpecialInput() && !EditorWindowType.KEYBINDS.isOpen());
/*      */     
/*  806 */     navClose = (getIO().getNavInputs(1) != 0.0F);
/*  807 */     if (wasNavClose != navClose) {
/*  808 */       wasNavClose = navClose;
/*  809 */     } else if (wasNavClose) {
/*  810 */       navClose = false;
/*      */     } 
/*      */     
/*  813 */     if (ImGui.isPopupOpen("", 384)) {
/*  814 */       getIO().addConfigFlags(1);
/*      */     } else {
/*  816 */       getIO().removeConfigFlags(1);
/*      */     } 
/*      */     
/*  819 */     char controlIcon = class_310.field_1703 ? '⌘' : '⌃';
/*      */     
/*  821 */     MainMenuBar.render();
/*      */ 
/*      */     
/*  824 */     ImGuiViewport viewport = ImGui.getMainViewport();
/*      */     
/*  826 */     ImVec2 workPos = viewport.getWorkPos();
/*  827 */     ImVec2 workSize = viewport.getWorkSize();
/*      */     
/*  829 */     float sizeX = workSize.x;
/*  830 */     float sizeY = Math.min(workSize.y, ImGui.getFrameHeight());
/*  831 */     float posX = workPos.x;
/*  832 */     float posY = workPos.y + workSize.y - sizeY;
/*      */     
/*  834 */     viewport.setWorkSize(workSize.x, workSize.y - sizeY);
/*      */     
/*  836 */     ImGui.setNextWindowViewport(viewport.getID());
/*  837 */     ImGui.setNextWindowPos(posX, posY);
/*  838 */     ImGui.setNextWindowSize(sizeX, sizeY);
/*      */ 
/*      */     
/*  841 */     if (ImGui.begin("##MainStatusBar", 1295))
/*      */     {
/*  843 */       if (ImGui.beginMenuBar()) {
/*  844 */         List<String> hintsToShow = new ArrayList<>();
/*  845 */         boolean holdCtrlForMoreOptions = false;
/*      */         
/*  847 */         if (ToolManager.isToolActive()) {
/*  848 */           String esc = ToolManager.getCurrentTool().listenForEsc();
/*  849 */           String enter = ToolManager.getCurrentTool().listenForEnter();
/*      */           
/*  851 */           if (esc != null) {
/*  852 */             hintsToShow.add(AxiomI18n.get("axiom.editorui.escape_key") + " - " + AxiomI18n.get("axiom.editorui.escape_key"));
/*      */           }
/*  854 */           if (enter != null) {
/*  855 */             hintsToShow.add(AxiomI18n.get("axiom.editorui.enter_key") + " - " + AxiomI18n.get("axiom.editorui.enter_key"));
/*      */           }
/*      */         } 
/*      */         
/*  859 */         if (hintsToShow.isEmpty()) {
/*  860 */           String lmb, mmb, rmb; Set<Keybind> left = (Set<Keybind>)Keybinds.keybindsForKey.get(Integer.valueOf(-1));
/*  861 */           Set<Keybind> middle = (Set<Keybind>)Keybinds.keybindsForKey.get(Integer.valueOf(-3));
/*  862 */           Set<Keybind> right = (Set<Keybind>)Keybinds.keybindsForKey.get(Integer.valueOf(-2));
/*      */ 
/*      */ 
/*      */ 
/*      */           
/*  867 */           if (isCtrlOrCmdDown()) {
/*  868 */             lmb = getPrioritizedKeybind(left, true);
/*  869 */             mmb = getPrioritizedKeybind(middle, true);
/*  870 */             rmb = getPrioritizedKeybind(right, true);
/*      */           } else {
/*  872 */             lmb = getPrioritizedKeybind(left, false);
/*  873 */             mmb = getPrioritizedKeybind(middle, false);
/*  874 */             rmb = getPrioritizedKeybind(right, false);
/*      */           } 
/*      */           
/*  877 */           hintsToShow.add(AxiomI18n.get("axiom.editorui.left_mouse_short") + " - " + AxiomI18n.get("axiom.editorui.left_mouse_short"));
/*  878 */           hintsToShow.add(AxiomI18n.get("axiom.editorui.middle_mouse_short") + " - " + AxiomI18n.get("axiom.editorui.middle_mouse_short"));
/*  879 */           hintsToShow.add(AxiomI18n.get("axiom.editorui.right_mouse_short") + " - " + AxiomI18n.get("axiom.editorui.right_mouse_short"));
/*  880 */           holdCtrlForMoreOptions = true;
/*      */         } 
/*      */         
/*  883 */         float offset = 150.0F;
/*  884 */         for (String hint : hintsToShow) {
/*  885 */           offset = Math.max(offset, ImGuiHelper.calcTextWidth(hint));
/*      */         }
/*  887 */         offset += 50.0F;
/*      */         
/*  889 */         for (int i = 0; i < hintsToShow.size(); i++) {
/*  890 */           ImGui.text(hintsToShow.get(i));
/*  891 */           ImGui.sameLine(offset * (1 + i));
/*  892 */           ImGui.separator();
/*      */         } 
/*      */         
/*  895 */         int selectedBlocks = Selection.selectedBlockCount();
/*  896 */         if (selectedBlocks > 0) {
/*  897 */           ImGui.text(AxiomI18n.get("axiom.history_description.selected", new Object[] {
/*  898 */                   NumberFormat.getInstance().format(selectedBlocks) }));
/*  899 */         } else if (!isCtrlOrCmdDown() && holdCtrlForMoreOptions) {
/*  900 */           ImGui.textDisabled(AxiomI18n.get("axiom.editorui.hold_for_more_options", new Object[] { Character.valueOf(controlIcon) }));
/*      */         } 
/*      */         
/*  903 */         boolean showToolSmoothing = (ToolManager.isToolActive() && ToolManager.getCurrentTool().showToolSmoothing());
/*  904 */         boolean showTeleport = !ClientEvents.teleportablePlayers.isEmpty();
/*      */         
/*  906 */         float sliderWidth = 150.0F * getUiScale();
/*  907 */         String toolSmoothingText = AxiomI18n.get("axiom.editorui.tool_stabilization");
/*  908 */         String speedText = AxiomI18n.get("axiom.editorui.speed");
/*  909 */         String teleport = AxiomI18n.get("axiom.editorui.teleport");
/*      */         
/*  911 */         float speedWidth = ImGuiHelper.calcTextWidth(speedText);
/*      */         
/*  913 */         float start = ImGui.getWindowWidth() - sliderWidth - ImGui.getStyle().getItemSpacingX() - speedWidth - 1.0F;
/*      */         
/*  915 */         if (showToolSmoothing) {
/*  916 */           float toolSmoothingWidth = ImGuiHelper.calcTextWidth(toolSmoothingText);
/*  917 */           start -= toolSmoothingWidth + sliderWidth + ImGui.getStyle().getItemSpacingX() * 3.0F;
/*      */         } 
/*  919 */         if (showTeleport) {
/*  920 */           float teleportWidth = ImGuiHelper.calcTextWidth(teleport);
/*  921 */           start -= teleportWidth + ImGui.getStyle().getItemSpacingX() * 3.0F;
/*      */         } 
/*      */         
/*  924 */         ImGui.setCursorPosX(start);
/*      */         
/*  926 */         if (showToolSmoothing) {
/*  927 */           ImGui.text(toolSmoothingText);
/*      */           
/*  929 */           ImGui.setNextItemWidth(sliderWidth);
/*      */           
/*  931 */           float[] toolSmoothing = { Axiom.configuration.editor.toolStabilization };
/*  932 */           ImGui.sliderFloat("##ToolSmoothingSlider", toolSmoothing, 0.0F, 16.0F, "%.1f");
/*  933 */           Axiom.configuration.editor.toolStabilization = toolSmoothing[0];
/*      */           
/*  935 */           ImGui.separator();
/*      */         } 
/*      */         
/*  938 */         if (showTeleport) {
/*  939 */           if (ImGui.menuItem(teleport)) {
/*  940 */             ImGui.openPopup("##TeleportToPlayers");
/*      */           }
/*  942 */           ImGui.separator();
/*      */         } 
/*      */         
/*  945 */         if (ImGui.beginPopup("##TeleportToPlayers")) {
/*  946 */           for (class_640 class_640 : ClientEvents.teleportablePlayers) {
/*  947 */             String name = class_640.method_2966().getName();
/*  948 */             if (ImGui.menuItem(name)) {
/*  949 */               ChatUtils.sendCommand("tp " + String.valueOf(class_640.method_2966().getId()));
/*  950 */               ImGui.closeCurrentPopup();
/*      */             } 
/*      */           } 
/*  953 */           ImGui.endPopup();
/*      */         } 
/*      */         
/*  956 */         ImGui.text(speedText);
/*  957 */         ImGui.setNextItemWidth(sliderWidth);
/*  958 */         class_746 player = (class_310.method_1551()).field_1724;
/*  959 */         if (player != null) {
/*  960 */           class_1656 abilities = player.method_31549();
/*  961 */           float flyingSpeed = abilities.method_7252() / 0.05F;
/*  962 */           float[] speed = { flyingSpeed };
/*  963 */           if (ImGui.sliderFloat("##FlightSpeedSlider", speed, 1.0F, 10.0F, "%.2f") && 
/*  964 */             speed[0] != flyingSpeed) {
/*  965 */             ServerIntegration.changeFlySpeed(speed[0] * 0.05F);
/*      */           }
/*      */         } else {
/*      */           
/*  969 */           ImGui.sliderFloat("##FlightSpeedSlider", new float[] { 1.0F }, 1.0F, 10.0F);
/*      */         } 
/*      */         
/*  972 */         ImGui.endMenuBar();
/*      */       } 
/*      */     }
/*  975 */     ImGui.end();
/*      */ 
/*      */     
/*  978 */     ImGui.setNextWindowBgAlpha(0.0F);
/*  979 */     int mainDock = ImGui.dockSpaceOverViewport(ImGui.getMainViewport(), 4);
/*  980 */     ImGui.dockBuilderGetCentralNode(mainDock).addLocalFlags(4096);
/*      */ 
/*      */ 
/*      */     
/*  984 */     isFrameHovered = false;
/*  985 */     ImGui.setNextWindowDockID(mainDock);
/*  986 */     ImGuiHelper.pushStyleVar(2, 0.0F, 0.0F);
/*      */     
/*  988 */     float titleBarHeight = ImGui.getFontSize() + ImGui.getStyle().getFramePaddingY() * 2.0F;
/*      */     
/*  990 */     boolean fireCancelNavInput = false;
/*      */     
/*  992 */     if (ImGui.begin("Main", 131502)) {
/*  993 */       ImGuiHelper.popStyleVar();
/*  994 */       float startY = ImGui.getCursorScreenPosY();
/*      */       
/*  996 */       ServerConfig config = (Axiom.getInstance()).serverConfig;
/*  997 */       if (config != null) {
/*  998 */         ImGui.pushID("Views");
/*  999 */         List<View> views = ViewManager.getViews();
/*      */         
/* 1001 */         ImDrawList backgroundDrawList = ImGui.getBackgroundDrawList();
/* 1002 */         float cursorScreenPosX = ImGui.getCursorScreenPosX();
/* 1003 */         float cursorScreenPosY = ImGui.getCursorScreenPosY();
/* 1004 */         float tabBarHeight = ImGui.getFontSize() + ImGui.getStyle().getFramePaddingY() * 2.0F;
/* 1005 */         backgroundDrawList.addRectFilled(cursorScreenPosX, cursorScreenPosY, cursorScreenPosX + 
/* 1006 */             ImGui.getWindowWidth(), cursorScreenPosY + tabBarHeight, 
/* 1007 */             ImGui.getColorU32(10));
/*      */         
/* 1009 */         ImGui.beginTabBar("##Bar", 3);
/*      */         
/* 1011 */         boolean disabled = (!AxiomClient.hasPermission(AxiomPermission.EDITOR_VIEWS) || !AxiomClient.hasPermission(AxiomPermission.PLAYER_TELEPORT));
/* 1012 */         if (disabled) ImGui.beginDisabled();
/*      */         
/* 1014 */         if (views.size() < 16) {
/* 1015 */           ImGuiHelper.pushStyleVar(12, ImGui.getStyle().getTabRounding());
/* 1016 */           if (ImGui.tabItemButton("+", 128)) {
/* 1017 */             ViewManager.addNewView();
/*      */           }
/* 1019 */           ImGuiHelper.popStyleVar();
/*      */           
/* 1021 */           if (disabled) {
/* 1022 */             ImGui.endDisabled();
/* 1023 */             ImGuiHelper.tooltip("Server has disallowed the use of Editor views", 512);
/* 1024 */             ImGui.beginDisabled();
/*      */           } 
/*      */         } 
/*      */         
/* 1028 */         int removeView = -1;
/* 1029 */         for (int i = 0; i < views.size(); i++) {
/* 1030 */           boolean tabActive; View view = views.get(i);
/*      */           
/* 1032 */           int flags = (focusViewNextFrame == i) ? 2 : 0;
/*      */           
/* 1034 */           ImBoolean open = new ImBoolean(true);
/*      */           
/* 1036 */           if (views.size() == 1) {
/* 1037 */             tabActive = ImGui.beginTabItem(view.name + "###" + view.name, flags);
/*      */           } else {
/* 1039 */             tabActive = ImGui.beginTabItem(view.name + "###" + view.name, open, flags);
/*      */           } 
/*      */           
/* 1042 */           if (ImGui.isItemClicked(0)) {
/* 1043 */             view.teleportPinned((class_1657)(class_310.method_1551()).field_1724);
/*      */           }
/*      */           
/* 1046 */           boolean openRename = false;
/* 1047 */           if (ImGui.isItemClicked(1)) {
/* 1048 */             ImGui.openPopup("##" + String.valueOf(view.uuid) + "Edit");
/*      */           }
/*      */           
/* 1051 */           if (ImGuiHelper.beginPopup("##" + String.valueOf(view.uuid) + "Edit")) {
/* 1052 */             ImGui.text(view.name);
/* 1053 */             ImGui.separator();
/* 1054 */             if (ImGui.menuItem(AxiomI18n.get("axiom.widget.rename"))) {
/* 1055 */               openRename = true;
/* 1056 */               ImGui.closeCurrentPopup();
/*      */             } 
/* 1058 */             if (views.size() > 1 && ImGui.menuItem(AxiomI18n.get("axiom.widget.delete"))) {
/* 1059 */               open.set(false);
/* 1060 */               ImGui.closeCurrentPopup();
/*      */             } 
/* 1062 */             ImGui.separator();
/* 1063 */             if (ImGui.checkbox(AxiomI18n.get("axiom.editorui.pin_world"), view.pinLevel)) {
/* 1064 */               view.pinLevel = !view.pinLevel;
/* 1065 */               ViewManager.dirty();
/*      */             } 
/* 1067 */             if (!view.pinLevel) ImGui.beginDisabled(); 
/* 1068 */             if (ImGui.checkbox(AxiomI18n.get("axiom.editorui.pin_location"), (view.pinLevel && view.pinLocation))) {
/* 1069 */               view.pinLocation = !view.pinLocation;
/* 1070 */               ViewManager.dirty();
/*      */             } 
/* 1072 */             if (!view.pinLevel) ImGui.endDisabled();
/*      */             
/* 1074 */             ImGui.endPopup();
/*      */           } 
/*      */           
/* 1077 */           if (openRename) ImGui.openPopup("##" + String.valueOf(view.uuid) + "Rename"); 
/* 1078 */           if (ImGuiHelper.beginPopup("##" + String.valueOf(view.uuid) + "Rename")) {
/* 1079 */             ImString string = new ImString(view.name, 64);
/* 1080 */             ImGui.setKeyboardFocusHere();
/* 1081 */             if (ImGui.inputText("##Input", string)) {
/* 1082 */               view.name = ImGuiHelper.getString(string);
/*      */             }
/* 1084 */             if (ImGui.isItemDeactivatedAfterEdit()) {
/* 1085 */               ImGui.closeCurrentPopup();
/* 1086 */               ViewManager.dirty();
/*      */             } 
/* 1088 */             ImGui.endPopup();
/*      */           } 
/*      */           
/* 1091 */           if (tabActive) {
/* 1092 */             view.markActive((class_1657)(class_310.method_1551()).field_1724);
/* 1093 */             ImGui.endTabItem();
/*      */           } else {
/* 1095 */             view.markInactive();
/*      */           } 
/* 1097 */           if (!open.get()) removeView = i; 
/*      */         } 
/* 1099 */         if (removeView != -1 && views.size() > 1) {
/* 1100 */           views.remove(removeView);
/*      */         }
/* 1102 */         if (disabled) {
/* 1103 */           ImGui.endDisabled();
/*      */         }
/* 1105 */         ImGui.endTabBar();
/*      */         
/* 1107 */         ImGui.popID();
/*      */       } 
/*      */       
/* 1110 */       float minX = ImGui.getWindowContentRegionMinX();
/* 1111 */       float maxX = ImGui.getWindowContentRegionMaxX();
/* 1112 */       float minY = ImGui.getWindowContentRegionMinY() + titleBarHeight;
/* 1113 */       float maxY = ImGui.getWindowContentRegionMaxY();
/*      */       
/* 1115 */       if (getIO().hasConfigFlags(1024)) {
/* 1116 */         frameX = (int)(ImGui.getWindowPosX() - ImGui.getWindowViewport().getPosX() + minX);
/* 1117 */         frameY = (int)(ImGui.getWindowPosY() - ImGui.getWindowViewport().getPosY() + minY);
/*      */       } else {
/* 1119 */         frameX = (int)(ImGui.getWindowPosX() + minX);
/* 1120 */         frameY = (int)(ImGui.getWindowPosY() + minY);
/*      */       } 
/* 1122 */       frameWidth = (int)Math.max(1.0F, maxX - minX);
/* 1123 */       frameHeight = (int)Math.max(1.0F, maxY - minY);
/* 1124 */       viewportSizeX = (int)ImGui.getMainViewport().getSizeX();
/* 1125 */       viewportSizeY = (int)ImGui.getMainViewport().getSizeY();
/*      */       
/* 1127 */       if (frameX != oldFrameX || frameY != oldFrameY || frameWidth != oldFrameWidth || frameHeight != oldFrameHeight) {
/* 1128 */         class_1041 window = class_310.method_1551().method_22683();
/* 1129 */         ((WindowExt)window).axiom$refreshFramebufferSize();
/* 1130 */         int[] width = new int[1];
/* 1131 */         int[] height = new int[1];
/* 1132 */         GLFW.glfwGetWindowSize(window.method_4490(), width, height);
/* 1133 */         if (width[0] > 0 && height[0] > 0) {
/* 1134 */           ((WindowExt)window).axiom$resize(window.method_4490(), width[0], height[0]);
/*      */         }
/*      */         
/* 1137 */         class_310.method_1551().method_15993();
/*      */       } 
/*      */       
/* 1140 */       if (!Selection.getSelectionBuffer().isEmpty()) {
/* 1141 */         Tutorial.SELECTION.initiateIfNotCompleted();
/*      */       }
/*      */       
/* 1144 */       TutorialStage currentStage = TutorialManager.getCurrentStage();
/* 1145 */       if (currentStage != null && currentStage.getLinkedWindow() == null) {
/* 1146 */         ImGui.setNextWindowPos(frameX + frameWidth * 0.5F, frameY + frameHeight * 0.25F, 1, 0.5F, 0.5F);
/* 1147 */         currentStage.render();
/* 1148 */       } else if (ClientEvents.updateMessage != null) {
/* 1149 */         ImGui.setNextWindowPos(frameX + frameWidth * 0.5F, frameY + frameHeight * 0.75F, 1, 0.5F, 0.5F);
/* 1150 */         ImGui.setNextWindowSizeConstraints(550.0F, 0.0F, 550.0F, frameHeight * 0.45F);
/*      */         
/* 1152 */         ImGuiHelper.pushStyleVar(4, 2.0F);
/* 1153 */         ImGuiHelper.pushStyleColor(5, -16711681);
/*      */         
/* 1155 */         if (ImGui.begin("##UpdatePopup", 2101603)) {
/*      */ 
/*      */ 
/*      */           
/* 1159 */           ImGui.pushTextWrapPos();
/* 1160 */           ImGui.text(ClientEvents.updateMessage);
/* 1161 */           ImGui.popTextWrapPos();
/*      */           
/* 1163 */           if (ImGui.button(AxiomI18n.get("axiom.editorui.update"))) {
/*      */             try {
/* 1165 */               class_156.method_668().method_673(new URI("https://axiom.moulberry.com/download"));
/* 1166 */             } catch (Exception exception) {}
/* 1167 */             ClientEvents.updateMessage = null;
/* 1168 */             Axiom.configuration.internal.nextUpdateNag = System.currentTimeMillis() + ChronoUnit.DAYS.getDuration().getSeconds() * 3000L;
/*      */           } 
/* 1170 */           ImGui.sameLine();
/* 1171 */           if (ImGui.button(AxiomI18n.get("axiom.editorui.skip_update"))) {
/* 1172 */             ClientEvents.updateMessage = null;
/* 1173 */             Axiom.configuration.internal.nextUpdateNag = System.currentTimeMillis() + ChronoUnit.DAYS.getDuration().getSeconds() * 3000L;
/*      */           } 
/*      */         } 
/* 1176 */         ImGui.end();
/*      */         
/* 1178 */         ImGuiHelper.popStyleColor();
/* 1179 */         ImGuiHelper.popStyleVar();
/*      */       } 
/*      */       
/* 1182 */       if (!warnings.isEmpty()) {
/* 1183 */         EditorWarningType type = warnings.iterator().next();
/* 1184 */         switch (type) {
/*      */           case SPECTATORS_GENERATE_CHUNKS:
/* 1186 */             ImGui.setNextWindowPos(frameX + frameWidth * 0.5F, frameY + frameHeight * 0.75F, 1, 0.5F, 0.5F);
/* 1187 */             ImGui.setNextWindowSize(350.0F, 0.0F);
/* 1188 */             if (ImGui.begin("##WarningPopup", 2101611)) {
/*      */ 
/*      */               
/* 1191 */               ImGui.pushTextWrapPos();
/* 1192 */               ImGui.textColored(-7829249, AxiomI18n.get("axiom.editorui.spectators_generate_chunks_warning"));
/* 1193 */               ImGui.popTextWrapPos();
/*      */             } 
/* 1195 */             ImGui.end();
/*      */             break;
/*      */         } 
/*      */       
/*      */       } 
/* 1200 */       if (!Axiom.configuration.internal.pickBlockDrag) {
/* 1201 */         draggingBlockFromWorld = null;
/*      */       } else {
/* 1203 */         ImGui.setCursorScreenPos(ImGui.getCursorScreenPosX() + 8.0F, startY + titleBarHeight + 8.0F);
/* 1204 */         int leftClickId = -1;
/* 1205 */         int middleClickId = -3;
/* 1206 */         int rightClickId = -2;
/* 1207 */         int pickBlockId = Keybinds.PICK_BLOCK.getKey();
/* 1208 */         if ((pickBlockId == leftClickId || pickBlockId == middleClickId || pickBlockId == rightClickId) && (draggingBlockFromWorld != null || Keybinds.PICK_BLOCK
/* 1209 */           .areAllModifiersDown())) {
/* 1210 */           int buttonFlags = 4;
/* 1211 */           if (pickBlockId == leftClickId) {
/* 1212 */             buttonFlags = 0;
/* 1213 */           } else if (pickBlockId == rightClickId) {
/* 1214 */             buttonFlags = 2;
/*      */           } 
/*      */           
/* 1217 */           if (ImGui.invisibleButton("##WorldDragDrop", (frameWidth - 16), (frameHeight - 16), buttonFlags)) {
/* 1218 */             isFrameHovered = true;
/* 1219 */             RayCaster.RaycastResult result = Tool.raycastBlock();
/* 1220 */             if (result != null) {
/* 1221 */               class_2680 blockState = (class_310.method_1551()).field_1687.method_8320(result.blockPos());
/* 1222 */               CustomBlockState customBlockState = ServerCustomBlocks.getCustomStateFor(blockState);
/* 1223 */               activeBlockHistory.setActive((CustomBlockState)Objects.requireNonNullElse(customBlockState, blockState));
/*      */             } 
/*      */           } 
/*      */           
/* 1227 */           boolean stopDragging = !Keybinds.PICK_BLOCK.isDown();
/*      */           
/* 1229 */           if (ImGui.beginDragDropSource()) {
/* 1230 */             if (draggingBlockFromWorld == null) {
/* 1231 */               isFrameHovered = true;
/* 1232 */               RayCaster.RaycastResult result = Tool.raycastBlock();
/* 1233 */               if (result != null) {
/* 1234 */                 class_2680 blockState = (class_310.method_1551()).field_1687.method_8320(result.blockPos());
/* 1235 */                 CustomBlockState customBlockState = ServerCustomBlocks.getCustomStateFor(blockState);
/* 1236 */                 draggingBlockFromWorld = (CustomBlockState)Objects.requireNonNullElse(customBlockState, blockState);
/*      */               } 
/*      */             } 
/*      */             
/* 1240 */             if (draggingBlockFromWorld != null) {
/* 1241 */               ImGui.setDragDropPayload("BlockState", draggingBlockFromWorld);
/*      */               
/* 1243 */               ImGuiHelper.drawBlockState(ImGui.getForegroundDrawList(), draggingBlockFromWorld, 
/* 1244 */                   ImGui.getCursorScreenPosX(), ImGui.getCursorScreenPosY(), 32.0F);
/* 1245 */               ImGui.dummy(32.0F, 32.0F);
/*      */               
/* 1247 */               stopDragging = false;
/*      */             } 
/*      */             
/* 1250 */             ImGui.endDragDropSource();
/*      */           } 
/*      */           
/* 1253 */           if (stopDragging) {
/* 1254 */             draggingBlockFromWorld = null;
/*      */           }
/*      */         } 
/* 1257 */         ImGui.setCursorScreenPos(ImGui.getCursorScreenPosX() + 8.0F, startY + titleBarHeight + 8.0F);
/* 1258 */         ImGui.dummy((frameWidth - 16), (frameHeight - 16));
/* 1259 */         if (ImGui.beginDragDropTarget()) {
/*      */           List<CustomBlockState> blockStates;
/*      */           
/* 1262 */           EditorPalette droppedPalette = (EditorPalette)ImGui.acceptDragDropPayload(EditorPalette.class);
/* 1263 */           if (droppedPalette != null) {
/* 1264 */             blockStates = new ArrayList<>();
/* 1265 */             for (CustomBlockStateOrTombstone block : droppedPalette.getBlocks()) {
/* 1266 */               if (block instanceof CustomBlockState) { CustomBlockState customBlockState = (CustomBlockState)block;
/* 1267 */                 blockStates.add(customBlockState); }
/*      */             
/*      */             } 
/*      */           } else {
/* 1271 */             CustomBlockState droppedBlockState = (CustomBlockState)ImGui.acceptDragDropPayload("BlockState");
/* 1272 */             if (droppedBlockState != null) {
/* 1273 */               blockStates = List.of(droppedBlockState);
/*      */             } else {
/* 1275 */               DragDropPayloads.PaletteBlock droppedPaletteBlock = (DragDropPayloads.PaletteBlock)ImGui.acceptDragDropPayload(DragDropPayloads.PaletteBlock.class);
/* 1276 */               if (droppedPaletteBlock != null) {
/* 1277 */                 blockStates = List.of(droppedPaletteBlock.state());
/*      */               } else {
/* 1279 */                 blockStates = List.of();
/*      */               } 
/*      */             } 
/*      */           } 
/*      */           
/* 1284 */           if (!blockStates.isEmpty()) {
/* 1285 */             isFrameHovered = true;
/* 1286 */             RayCaster.RaycastResult result = Tool.raycastBlock(true, true, true);
/* 1287 */             if (result != null) {
/* 1288 */               class_638 class_638 = (class_310.method_1551()).field_1687;
/* 1289 */               if (class_638 != null) {
/* 1290 */                 if (result.isSelection()) {
/* 1291 */                   if (blockStates.size() == 1) {
/* 1292 */                     FillOperation.fill(((CustomBlockState)blockStates.get(0)).getVanillaState());
/*      */                   } else {
/* 1294 */                     ChunkedBlockRegion chunkedBlockRegion = new ChunkedBlockRegion();
/*      */                     
/* 1296 */                     Random random = ThreadLocalRandom.current();
/* 1297 */                     Selection.getSelectionBuffer().forEach((x, y, z) -> chunkedBlockRegion.addBlockWithoutDirty(x, y, z, ((CustomBlockState)blockStates.get(random.nextInt(0, blockStates.size()))).getVanillaState()));
/*      */ 
/*      */ 
/*      */                     
/* 1301 */                     chunkedBlockRegion.dirtyAll();
/*      */                     
/* 1303 */                     String countString = NumberFormat.getInstance().format(Selection.getSelectionBuffer().size());
/* 1304 */                     String historyDescription = AxiomI18n.get("axiom.history_description.painted", new Object[] { countString });
/* 1305 */                     RegionHelper.pushBlockRegionChange(chunkedBlockRegion, historyDescription);
/*      */                   } 
/*      */                 } else {
/* 1308 */                   class_2680 block = class_638.method_8320(result.blockPos());
/* 1309 */                   if (!block.method_26215() && (blockStates.size() != 1 || block != ((CustomBlockState)blockStates.get(0)).getVanillaState())) {
/* 1310 */                     ChunkedBooleanRegion region = new ChunkedBooleanRegion();
/* 1311 */                     MagicSelectionFast.MagicSelectionTask task = new MagicSelectionFast.MagicSelectionTask(region, (class_1937)class_638, result.blockPos());
/* 1312 */                     task.fill(10000000);
/*      */                     
/* 1314 */                     if (blockStates.size() == 1) {
/* 1315 */                       String countString = NumberFormat.getInstance().format(region.count());
/* 1316 */                       String blockName = AxiomI18n.get(((CustomBlockState)blockStates.get(0)).getCustomBlock().axiom$translationKey());
/*      */                       
/* 1318 */                       String historyDescription = AxiomI18n.get("axiom.history_description.set_n_blocks_to", new Object[] { countString, blockName });
/* 1319 */                       RegionHelper.pushBooleanRegionChange(region, ((CustomBlockState)blockStates.get(0)).getVanillaState(), historyDescription);
/*      */                     } else {
/* 1321 */                       ChunkedBlockRegion chunkedBlockRegion = new ChunkedBlockRegion();
/*      */                       
/* 1323 */                       Random random = ThreadLocalRandom.current();
/* 1324 */                       region.forEach((x, y, z) -> chunkedBlockRegion.addBlockWithoutDirty(x, y, z, ((CustomBlockState)blockStates.get(random.nextInt(blockStates.size()))).getVanillaState()));
/*      */ 
/*      */ 
/*      */                       
/* 1328 */                       chunkedBlockRegion.dirtyAll();
/*      */                       
/* 1330 */                       String countString = NumberFormat.getInstance().format(region.count());
/* 1331 */                       String historyDescription = AxiomI18n.get("axiom.history_description.painted", new Object[] { countString });
/* 1332 */                       RegionHelper.pushBlockRegionChange(chunkedBlockRegion, historyDescription);
/*      */                     } 
/* 1334 */                     region.close();
/*      */                   } 
/*      */                 } 
/*      */               }
/*      */             } 
/*      */           } 
/* 1340 */           ImGui.endDragDropTarget();
/*      */         } 
/*      */       } 
/*      */       
/* 1344 */       if (ImGui.isWindowHovered() && imGuiIO.getMousePosY() > ImGui.getWindowPosY() + titleBarHeight) {
/* 1345 */         isFrameHovered = true;
/*      */         
/* 1347 */         if ((class_310.method_1551()).field_1755 != null) {
/* 1348 */           ImGui.captureMouseFromApp(false);
/*      */         } else {
/* 1350 */           boolean adjustSpeed = Keybinds.ADJUST_SPEED.isDownUsingGLFW();
/*      */           
/* 1352 */           if (adjustSpeed) {
/* 1353 */             int wheelY = (int)Math.signum(getIO().getMouseWheel());
/* 1354 */             if (wheelY != 0) {
/* 1355 */               class_1656 abilities = (class_310.method_1551()).field_1724.method_31549();
/* 1356 */               ServerIntegration.changeFlySpeed(class_3532.method_15363(abilities.method_7252() + wheelY * 0.01F, 0.05F, 0.5F));
/* 1357 */               ScreenRenderHook.setOverlayText((class_2561)class_2561.method_43470("Set fly speed to: ").method_27692(class_124.field_1054)
/* 1358 */                   .method_10852((class_2561)class_2561.method_43470(String.format("%.2fx", new Object[] { Float.valueOf(abilities.method_7252() * 20.0F) })).method_27692(class_124.field_1060)));
/*      */             } 
/*      */           } 
/*      */           
/* 1362 */           if (getIO().getWantCaptureMouse() && !isMovingCamera()) {
/* 1363 */             if (!adjustSpeed) {
/* 1364 */               handleScroll();
/*      */             }
/* 1366 */             fireCancelNavInput |= handleBasicInputs();
/*      */           } 
/*      */         } 
/*      */       } 
/*      */     } else {
/* 1371 */       ImGuiHelper.popStyleVar();
/*      */     } 
/* 1373 */     ImGui.end();
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 1410 */     if (adjustingTool) {
/* 1411 */       if (!imguiGlfw.isGrabbed()) {
/* 1412 */         adjustingTool = false;
/* 1413 */         adjustingToolOffsetX = 0.0F;
/* 1414 */         adjustingToolOffsetY = 0.0F;
/* 1415 */       } else if (!ToolManager.isToolActive()) {
/* 1416 */         imguiGlfw.ungrab();
/* 1417 */         adjustingTool = false;
/* 1418 */         adjustingToolOffsetX = 0.0F;
/* 1419 */         adjustingToolOffsetY = 0.0F;
/*      */       } else {
/* 1421 */         float mouseX = imGuiIO.getMousePosX();
/* 1422 */         float mouseY = imGuiIO.getMousePosY();
/*      */         
/* 1424 */         adjustingToolOffsetX = (float)(adjustingToolOffsetX + grabbedMouseDeltaX);
/* 1425 */         adjustingToolOffsetY = (float)(adjustingToolOffsetY + grabbedMouseDeltaY);
/*      */         
/* 1427 */         Tool tool = ToolManager.getCurrentTool();
/* 1428 */         class_241 offset = new class_241(adjustingToolOffsetX, adjustingToolOffsetY);
/* 1429 */         class_241 result = tool.renderAdjustment(mouseX, mouseY, offset);
/* 1430 */         if (result != offset) {
/* 1431 */           adjustingToolOffsetX = result.field_1343;
/* 1432 */           adjustingToolOffsetY = result.field_1342;
/*      */         } 
/*      */       } 
/*      */     }
/*      */     
/* 1437 */     ToolsWindow.render(icons);
/* 1438 */     ToolOptionsWindow.render();
/* 1439 */     ClipboardInstallationWindow.render();
/*      */     
/* 1441 */     TargetInfoWindow.render();
/* 1442 */     WorldPropertiesWindow.render();
/* 1443 */     HistoryWindow.render();
/* 1444 */     ClipboardWindow.render();
/* 1445 */     PlacementOptionsOverlay.render(frameX + frameWidth, frameY);
/* 1446 */     PaletteWindow.render(activeBlockHistory, blockList);
/* 1447 */     InventoryWindow.render(activeBlockHistory, blockList);
/* 1448 */     CurrentBlockWindow.render(activeBlockHistory, blockList);
/* 1449 */     TextAnnotationListWindow.render();
/*      */     
/* 1451 */     BlueprintCreateWindow.render();
/* 1452 */     BlueprintBrowserWindow.render();
/* 1453 */     MaskSelectionWindow.render(blockList);
/* 1454 */     ExpandSelectionWindow.render();
/* 1455 */     ShrinkSelectionWindow.render();
/* 1456 */     DistortSelectionWindow.render();
/* 1457 */     SmoothSelectionWindow.render();
/* 1458 */     FillBlocksWindow.render(blockList);
/* 1459 */     ReplaceBlocksWindow.render(blockList);
/* 1460 */     TypeReplaceBlocksWindow.render(blockList);
/* 1461 */     SetBiomeWindow.render();
/* 1462 */     AutoshadeWindow.render();
/* 1463 */     QuickFillWindow.render(blockList);
/* 1464 */     QuickReplaceWindow.render(blockList);
/* 1465 */     AnalyzeBlocksWindow.render();
/* 1466 */     AnimatedRebuildWindow.render();
/* 1467 */     KeybindsWindow.render();
/* 1468 */     ToolMaskWindow.render();
/* 1469 */     DebugInfoWindow.render();
/* 1470 */     StyleEditorWindow.render();
/* 1471 */     RotatePlacementWindow.render();
/* 1472 */     ExportSchematicWindow.render();
/* 1473 */     ImageReferenceWindows.render();
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 1572 */     focusViewNextFrame = -1;
/*      */ 
/*      */     
/* 1575 */     canProcessKeybinds = (!ImGui.isPopupOpen("", 384) && !getIO().getWantTextInput() && !ImGuiHelper.getWantsSpecialInput() && !EditorWindowType.KEYBINDS.isOpen());
/* 1576 */     if (canProcessKeybinds) {
/* 1577 */       IntOpenHashSet intOpenHashSet = new IntOpenHashSet();
/*      */       
/* 1579 */       if (Keybinds.COPY.isPressed(false) && 
/* 1580 */         UserAction.COPY.call(null) == UserAction.ActionResult.USED_STOP) {
/* 1581 */         intOpenHashSet.add(Keybinds.COPY.getKey());
/*      */       }
/*      */       
/* 1584 */       if (!intOpenHashSet.contains(Keybinds.COPY_WITH_AIR.getKey()) && Keybinds.COPY_WITH_AIR.isPressed(false)) {
/* 1585 */         Selection.makeNextCopyIncludeAir = true;
/* 1586 */         if (UserAction.COPY.call(null) == UserAction.ActionResult.USED_STOP) {
/* 1587 */           intOpenHashSet.add(Keybinds.COPY_WITH_AIR.getKey());
/*      */         }
/* 1589 */         Selection.makeNextCopyIncludeAir = false;
/*      */       } 
/* 1591 */       if (!intOpenHashSet.contains(Keybinds.PASTE.getKey()) && Keybinds.PASTE.isPressed(false) && 
/* 1592 */         UserAction.PASTE.call(null) == UserAction.ActionResult.USED_STOP) {
/* 1593 */         intOpenHashSet.add(Keybinds.PASTE.getKey());
/*      */       }
/*      */       
/* 1596 */       if (!intOpenHashSet.contains(Keybinds.CUT.getKey()) && Keybinds.CUT.isPressed(false) && 
/* 1597 */         UserAction.CUT.call(null) == UserAction.ActionResult.USED_STOP) {
/* 1598 */         intOpenHashSet.add(Keybinds.CUT.getKey());
/*      */       }
/*      */       
/* 1601 */       if (!intOpenHashSet.contains(Keybinds.DUPLICATE.getKey()) && Keybinds.DUPLICATE.isPressed(false) && 
/* 1602 */         UserAction.DUPLICATE.call(null) == UserAction.ActionResult.USED_STOP) {
/* 1603 */         intOpenHashSet.add(Keybinds.DUPLICATE.getKey());
/*      */       }
/*      */       
/* 1606 */       if (!intOpenHashSet.contains(Keybinds.UNDO.getKey()) && Keybinds.UNDO.isPressed(false) && 
/* 1607 */         UserAction.UNDO.call(null) == UserAction.ActionResult.USED_STOP) {
/* 1608 */         intOpenHashSet.add(Keybinds.UNDO.getKey());
/*      */       }
/*      */       
/* 1611 */       if (!intOpenHashSet.contains(Keybinds.REDO.getKey()) && Keybinds.REDO.isPressed(false) && 
/* 1612 */         UserAction.REDO.call(null) == UserAction.ActionResult.USED_STOP) {
/* 1613 */         intOpenHashSet.add(Keybinds.REDO.getKey());
/*      */       }
/*      */       
/* 1616 */       if (!intOpenHashSet.contains(Keybinds.SAVE_BLUEPRINT.getKey()) && Keybinds.SAVE_BLUEPRINT.isPressed(false) && 
/* 1617 */         UserAction.SAVE.call(null) == UserAction.ActionResult.USED_STOP) {
/* 1618 */         intOpenHashSet.add(Keybinds.SAVE_BLUEPRINT.getKey());
/*      */       }
/*      */       
/* 1621 */       if (!intOpenHashSet.contains(Keybinds.SWAP_TO_LAST_TOOL.getKey()) && Keybinds.SWAP_TO_LAST_TOOL.isPressed(false)) {
/* 1622 */         ToolManager.swapToLastTool();
/* 1623 */         intOpenHashSet.add(Keybinds.SWAP_TO_LAST_TOOL.getKey());
/*      */       } 
/*      */       
/* 1626 */       if (!intOpenHashSet.contains(Keybinds.SHOW_SELECTION.getKey()) && Keybinds.SHOW_SELECTION.isPressed(false)) {
/* 1627 */         Selection.setShouldRenderSelection(!Selection.shouldRenderSelection());
/* 1628 */         intOpenHashSet.add(Keybinds.SHOW_SELECTION.getKey());
/*      */       } 
/* 1630 */       if (!intOpenHashSet.contains(Keybinds.SHOW_BIOMES.getKey()) && Keybinds.SHOW_BIOMES.isPressed(false)) {
/* 1631 */         Axiom.configuration.visuals.showBiomes = !Axiom.configuration.visuals.showBiomes;
/* 1632 */         intOpenHashSet.add(Keybinds.SHOW_BIOMES.getKey());
/*      */       } 
/* 1634 */       if (!intOpenHashSet.contains(Keybinds.SHOW_ANNOTATIONS.getKey()) && Keybinds.SHOW_ANNOTATIONS.isPressed(false)) {
/* 1635 */         Axiom.configuration.visuals.showAnnotations = !Axiom.configuration.visuals.showAnnotations;
/* 1636 */         intOpenHashSet.add(Keybinds.SHOW_ANNOTATIONS.getKey());
/*      */       } 
/* 1638 */       if (!intOpenHashSet.contains(Keybinds.SHOW_DISPLAY_ENTITY_GIZMOS.getKey()) && Keybinds.SHOW_DISPLAY_ENTITY_GIZMOS.isPressed(false)) {
/* 1639 */         Axiom.configuration.entityManipulation.showDisplayEntities = !Axiom.configuration.entityManipulation.showDisplayEntities;
/* 1640 */         intOpenHashSet.add(Keybinds.SHOW_DISPLAY_ENTITY_GIZMOS.getKey());
/*      */       } 
/* 1642 */       if (!intOpenHashSet.contains(Keybinds.SHOW_MARKER_ENTITY_GIZMOS.getKey()) && Keybinds.SHOW_MARKER_ENTITY_GIZMOS.isPressed(false)) {
/* 1643 */         Axiom.configuration.entityManipulation.showMarkerEntities = !Axiom.configuration.entityManipulation.showMarkerEntities;
/* 1644 */         intOpenHashSet.add(Keybinds.SHOW_MARKER_ENTITY_GIZMOS.getKey());
/*      */       } 
/* 1646 */       if (!intOpenHashSet.contains(Keybinds.SHOW_COLLISION_MESH.getKey()) && Keybinds.SHOW_COLLISION_MESH.isPressed(false)) {
/* 1647 */         Axiom.configuration.blockAttributes.showCollisionMesh = !Axiom.configuration.blockAttributes.showCollisionMesh;
/* 1648 */         intOpenHashSet.add(Keybinds.SHOW_COLLISION_MESH.getKey());
/*      */       } 
/* 1650 */       if (!intOpenHashSet.contains(Keybinds.SHOW_LIGHT_BLOCKS.getKey()) && Keybinds.SHOW_LIGHT_BLOCKS.isPressed(false)) {
/* 1651 */         Axiom.configuration.blockAttributes.showLightBlocks = !Axiom.configuration.blockAttributes.showLightBlocks;
/* 1652 */         intOpenHashSet.add(Keybinds.SHOW_LIGHT_BLOCKS.getKey());
/* 1653 */         (class_310.method_1551()).field_1769.method_3279();
/*      */       } 
/* 1655 */       if (!intOpenHashSet.contains(Keybinds.SHOW_STRUCTURE_VOID_BLOCKS.getKey()) && Keybinds.SHOW_STRUCTURE_VOID_BLOCKS.isPressed(false)) {
/* 1656 */         Axiom.configuration.blockAttributes.showStructureVoidBlocks = !Axiom.configuration.blockAttributes.showStructureVoidBlocks;
/* 1657 */         intOpenHashSet.add(Keybinds.SHOW_STRUCTURE_VOID_BLOCKS.getKey());
/* 1658 */         (class_310.method_1551()).field_1769.method_3279();
/*      */       } 
/*      */       
/* 1661 */       if (!intOpenHashSet.contains(Keybinds.ROTATE_PLACEMENT.getKey()) && Keybinds.ROTATE_PLACEMENT.isPressed(false) && 
/* 1662 */         UserAction.ROTATE_PLACEMENT.call(null) == UserAction.ActionResult.USED_STOP) {
/* 1663 */         intOpenHashSet.add(Keybinds.ROTATE_PLACEMENT.getKey());
/*      */       }
/*      */       
/* 1666 */       if (!intOpenHashSet.contains(Keybinds.FLIP_PLACEMENT.getKey()) && Keybinds.FLIP_PLACEMENT.isPressed(false) && 
/* 1667 */         UserAction.FLIP_PLACEMENT.call(null) == UserAction.ActionResult.USED_STOP) {
/* 1668 */         intOpenHashSet.add(Keybinds.FLIP_PLACEMENT.getKey());
/*      */       }
/*      */       
/* 1671 */       if (!intOpenHashSet.contains(Keybinds.PASTE_AND_SELECT.getKey()) && Keybinds.PASTE_AND_SELECT.isPressed(false)) {
/* 1672 */         if (Placement.INSTANCE.isPlacing()) {
/* 1673 */           Placement.INSTANCE.pastePlacement(true);
/* 1674 */           intOpenHashSet.add(Keybinds.PASTE_AND_SELECT.getKey());
/* 1675 */         } else if (ToolManager.isToolActive()) {
/* 1676 */           Tool tool = ToolManager.getCurrentTool(); if (tool instanceof ShapeTool) { ShapeTool shapeTool = (ShapeTool)tool;
/* 1677 */             shapeTool.pasteShape(true);
/* 1678 */             shapeTool.reset(); }
/*      */         
/*      */         } 
/*      */       }
/* 1682 */       if (!intOpenHashSet.contains(Keybinds.CONFIRM.getKey()) && Keybinds.CONFIRM.isPressed(false) && 
/* 1683 */         UserAction.ENTER.call(null) == UserAction.ActionResult.USED_STOP) {
/* 1684 */         intOpenHashSet.add(Keybinds.CONFIRM.getKey());
/*      */       }
/*      */       
/* 1687 */       if (!intOpenHashSet.contains(Keybinds.EXTRUDE_POINT.getKey()) && Keybinds.EXTRUDE_POINT.isPressed(false) && 
/* 1688 */         UserAction.EXTRUDE.call(null) == UserAction.ActionResult.USED_STOP) {
/* 1689 */         intOpenHashSet.add(Keybinds.EXTRUDE_POINT.getKey());
/*      */       }
/*      */ 
/*      */       
/* 1693 */       if (!intOpenHashSet.contains(Keybinds.DELETE.getKey()) && Keybinds.DELETE.isPressed(false)) {
/* 1694 */         if (UserAction.DELETE.call(null) == UserAction.ActionResult.USED_STOP) {
/* 1695 */           intOpenHashSet.add(Keybinds.DELETE.getKey());
/*      */         }
/* 1697 */       } else if (Keybinds.DELETE.getKey() == 261 && 
/* 1698 */         !intOpenHashSet.contains(259) && ImGui.isKeyPressed(259, false) && 
/* 1699 */         UserAction.DELETE.call(null) == UserAction.ActionResult.USED_STOP) {
/* 1700 */         intOpenHashSet.add(259);
/*      */       } 
/*      */ 
/*      */ 
/*      */       
/* 1705 */       for (Map.Entry<Tool, Keybind> entry : (Iterable<Map.Entry<Tool, Keybind>>)ToolManager.keybindMap.entrySet()) {
/* 1706 */         if (!intOpenHashSet.contains(((Keybind)entry.getValue()).getKey()) && ((Keybind)entry.getValue()).isPressed(false)) {
/* 1707 */           if (ToolManager.isToolActive() && ToolManager.getCurrentTool().getClass() == ((Tool)entry.getKey()).getClass()) {
/* 1708 */             ToolManager.setToolSelected(false);
/*      */           } else {
/* 1710 */             ToolManager.setTool(((Tool)entry.getKey()).getClass());
/* 1711 */             ToolManager.setToolSelected(true);
/*      */           } 
/* 1713 */           intOpenHashSet.add(((Keybind)entry.getValue()).getKey());
/*      */         } 
/*      */       } 
/*      */       
/* 1717 */       List<View> views = ViewManager.getViews();
/* 1718 */       for (int i = 0; i < 9 && 
/* 1719 */         i < views.size(); i++) {
/*      */ 
/*      */ 
/*      */         
/* 1723 */         Keybind keybind = Keybinds.SELECT_VIEW_KEYBINDS.get(i);
/* 1724 */         if (keybind.isPressed(false) && intOpenHashSet.add(keybind.getKey())) {
/* 1725 */           focusViewNextFrame = i;
/*      */           
/*      */           break;
/*      */         } 
/*      */       } 
/*      */     } 
/* 1731 */     ImGui.render();
/* 1732 */     ImGuiHelper.endFrame();
/*      */     
/* 1734 */     if (fireCancelNavInput) {
/* 1735 */       getIO().setNavInputs(2, 1.0F);
/* 1736 */       getIO().setNavInputs(1, 1.0F);
/*      */     } 
/*      */     
/* 1739 */     long ctx = GLFW.glfwGetCurrentContext();
/* 1740 */     ImGui.updatePlatformWindows();
/* 1741 */     ImGui.renderPlatformWindowsDefault();
/* 1742 */     GLFW.glfwMakeContextCurrent(ctx);
/*      */     
/* 1744 */     ImDrawData drawData = ImGui.getDrawData();
/* 1745 */     if (drawData != null) {
/* 1746 */       imguiGl3.renderDrawData(drawData);
/*      */     }
/*      */     
/* 1749 */     transitionActiveState(true);
/*      */   }
/*      */   
/*      */   public static boolean isMainFrameHovered() {
/* 1753 */     return isFrameHovered;
/*      */   }
/*      */   
/*      */   private static void handleScroll() {
/* 1757 */     int wheelY = (int)Math.signum(getIO().getMouseWheel());
/*      */     
/* 1759 */     boolean sprintMod = isMoveQuickDown();
/*      */     
/* 1761 */     if (!sprintMod) {
/* 1762 */       int wheelX = (int)Math.signum(getIO().getMouseWheelH());
/* 1763 */       if (wheelX == 0 && wheelY == 0)
/*      */         return; 
/* 1765 */       UserAction.ScrollAmount scrollAmount = new UserAction.ScrollAmount(wheelX, wheelY);
/* 1766 */       if (UserAction.SCROLL.call(scrollAmount) == UserAction.ActionResult.USED_STOP) {
/*      */         return;
/*      */       }
/*      */     } 
/*      */     
/* 1771 */     if (wheelY >= 1) {
/* 1772 */       pendingDepthActions.add(PendingDepthAction.SCROLL_POSITIVE);
/* 1773 */     } else if (wheelY <= -1) {
/* 1774 */       pendingDepthActions.add(PendingDepthAction.SCROLL_NEGATIVE);
/*      */     } 
/*      */   }
/*      */   
/*      */   private static String getPrioritizedKeybind(Set<Keybind> keybinds, boolean ctrlMod) {
/* 1779 */     if (keybinds == null) return AxiomI18n.get("axiom.editorui.no_keybind");
/*      */     
/* 1781 */     Set<Keybind> applicable = new HashSet<>(keybinds);
/* 1782 */     applicable.removeIf(keybind -> (keybind.isCtrlMod() != ctrlMod));
/*      */     
/* 1784 */     if (applicable.isEmpty()) return AxiomI18n.get("axiom.editorui.no_keybind");
/*      */     
/* 1786 */     if (applicable.contains(Keybinds.ROTATE_CAMERA))
/* 1787 */       return Keybinds.ROTATE_CAMERA.getDescription(); 
/* 1788 */     if (applicable.contains(Keybinds.PICK_BLOCK))
/* 1789 */       return Keybinds.PICK_BLOCK.getDescription(); 
/* 1790 */     if (applicable.contains(Keybinds.USE_TOOL) && ToolManager.isToolActive())
/* 1791 */       return Keybinds.USE_TOOL.getDescription(); 
/* 1792 */     if (applicable.contains(Keybinds.CROSSHAIR_CAMERA))
/* 1793 */       return Keybinds.CROSSHAIR_CAMERA.getDescription(); 
/* 1794 */     if (applicable.contains(Keybinds.ARCBALL_CAMERA))
/* 1795 */       return Keybinds.ARCBALL_CAMERA.getDescription(); 
/* 1796 */     if (applicable.contains(Keybinds.PAN_CAMERA))
/* 1797 */       return Keybinds.PAN_CAMERA.getDescription(); 
/* 1798 */     if (applicable.size() == 1) {
/* 1799 */       return ((Keybind)applicable.iterator().next()).getDescription();
/*      */     }
/* 1801 */     return AxiomI18n.get("axiom.editorui.multiple_keybinds");
/*      */   }
/*      */ 
/*      */   
/*      */   private static boolean handleBasicInputs() {
/* 1806 */     if (ImGui.isMouseClicked(0) && UserAction.LEFT_MOUSE.call(null) == UserAction.ActionResult.USED_STOP) {
/* 1807 */       return true;
/*      */     }
/*      */     
/* 1810 */     if (Keybinds.ADJUST_RADIUS.isPressed(false))
/* 1811 */     { if (ToolManager.isToolActive() && ToolManager.getCurrentTool().initiateAdjustment()) {
/* 1812 */         int key = Keybinds.ADJUST_RADIUS.getKey();
/* 1813 */         if (key != 0) {
/* 1814 */           imguiGlfw.setGrabbed(false, key, -1.0D, -1.0D);
/*      */         }
/*      */         
/* 1817 */         adjustingTool = true;
/* 1818 */         adjustingToolOffsetX = 0.0F;
/* 1819 */         adjustingToolOffsetY = 0.0F;
/*      */         
/* 1821 */         return true;
/*      */       }  }
/* 1823 */     else { if (Keybinds.ROTATE_CAMERA.isPressed(false)) {
/* 1824 */         movementControls = EditorMovementControls.rotate();
/* 1825 */         return true;
/* 1826 */       }  if (Keybinds.PICK_BLOCK.isPressed(false)) {
/* 1827 */         RayCaster.RaycastResult result = Tool.raycastBlock();
/* 1828 */         if (result != null) {
/* 1829 */           class_2680 blockState = (class_310.method_1551()).field_1687.method_8320(result.blockPos());
/* 1830 */           CustomBlockState customBlockState = ServerCustomBlocks.getCustomStateFor(blockState);
/* 1831 */           activeBlockHistory.setActive((CustomBlockState)Objects.requireNonNullElse(customBlockState, blockState));
/* 1832 */           return true;
/*      */         } 
/* 1834 */       } else if (Keybinds.USE_TOOL.isPressed(false)) {
/* 1835 */         if (UserAction.RIGHT_MOUSE.call(null) != UserAction.ActionResult.NOT_HANDLED || ToolManager.isToolActive()) {
/* 1836 */           return true;
/*      */         }
/* 1838 */       } else if (Keybinds.ARCBALL_CAMERA.isPressed(false)) {
/* 1839 */         Tool currentTool = ToolManager.isToolActive() ? ToolManager.getCurrentTool() : null;
/* 1840 */         if (currentTool instanceof com.moulberry.axiom.tools.ruler.RulerTool || currentTool instanceof com.moulberry.axiom.tools.modify.ModifyTool || Axiom.configuration.internal.useCenterOfScreenForArcball) {
/* 1841 */           movementControls = EditorMovementControls.arcballFromRaycast();
/* 1842 */           if (movementControls != EditorMovementControls.none()) {
/* 1843 */             int key = Keybinds.ARCBALL_CAMERA.getKey();
/* 1844 */             if (key != 0) {
/* 1845 */               imguiGlfw.setGrabbed(false, key, (frameX + frameWidth / 2.0F), (frameY + frameHeight / 2.0F));
/*      */             }
/* 1847 */             return true;
/*      */           } 
/*      */         } else {
/* 1850 */           pendingDepthActions.add(PendingDepthAction.ARCBALL);
/* 1851 */           return true;
/*      */         } 
/* 1853 */       } else if (Keybinds.PAN_CAMERA.isPressed(false)) {
/* 1854 */         pendingDepthActions.add(PendingDepthAction.PAN);
/* 1855 */         return true;
/*      */       }  }
/*      */     
/* 1858 */     if (Keybinds.CROSSHAIR_CAMERA.isPressed(false)) {
/* 1859 */       int key = Keybinds.CROSSHAIR_CAMERA.getKey();
/* 1860 */       if (key != 0) {
/* 1861 */         imguiGlfw.setGrabbed(true, key, (frameX + frameWidth / 2.0F), (frameY + frameHeight / 2.0F));
/*      */       }
/* 1863 */       return true;
/*      */     } 
/* 1865 */     return false;
/*      */   }
/*      */   
/*      */   public static BlockList getBlockList() {
/* 1869 */     return blockList;
/*      */   }
/*      */   
/*      */   public static boolean consumeNavClose() {
/* 1873 */     boolean navClose = EditorUI.navClose;
/* 1874 */     EditorUI.navClose = false;
/* 1875 */     return navClose;
/*      */   }
/*      */   
/*      */   public static boolean isMoveQuickDown() {
/* 1879 */     if (Keybinds.useVanillaMovement) {
/* 1880 */       if (isActive()) {
/* 1881 */         return imGuiIO.getKeysDown((class_310.method_1551()).field_1690.field_1867.field_1655.method_1444());
/*      */       }
/* 1883 */       return (class_310.method_1551()).field_1690.field_1867.method_1434();
/*      */     } 
/*      */     
/* 1886 */     return Keybinds.MOVE_QUICK.isDownIgnoreMods();
/*      */   }
/*      */ 
/*      */   
/*      */   public static boolean isCtrlOrCmdDown() {
/* 1891 */     return class_310.field_1703 ? getIO().getKeySuper() : getIO().getKeyCtrl();
/*      */   }
/*      */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\editor\EditorUI.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */