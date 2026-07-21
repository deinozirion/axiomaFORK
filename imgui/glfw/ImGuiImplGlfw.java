/*     */ package imgui.glfw;
/*     */ 
/*     */ import imgui.ImGui;
/*     */ import imgui.ImGuiIO;
/*     */ import imgui.ImGuiPlatformIO;
/*     */ import imgui.ImGuiViewport;
/*     */ import imgui.ImVec2;
/*     */ import imgui.callback.ImPlatformFuncViewport;
/*     */ import imgui.callback.ImPlatformFuncViewportFloat;
/*     */ import imgui.callback.ImPlatformFuncViewportImVec2;
/*     */ import imgui.callback.ImPlatformFuncViewportString;
/*     */ import imgui.callback.ImPlatformFuncViewportSuppBoolean;
/*     */ import imgui.callback.ImPlatformFuncViewportSuppImVec2;
/*     */ import imgui.callback.ImStrConsumer;
/*     */ import imgui.callback.ImStrSupplier;
/*     */ import imgui.lwjgl3.glfw.ImGuiImplGlfwNative;
/*     */ import java.nio.ByteBuffer;
/*     */ import java.nio.FloatBuffer;
/*     */ import org.lwjgl.PointerBuffer;
/*     */ import org.lwjgl.glfw.Callbacks;
/*     */ import org.lwjgl.glfw.GLFW;
/*     */ import org.lwjgl.glfw.GLFWCharCallback;
/*     */ import org.lwjgl.glfw.GLFWCharCallbackI;
/*     */ import org.lwjgl.glfw.GLFWCursorEnterCallback;
/*     */ import org.lwjgl.glfw.GLFWCursorEnterCallbackI;
/*     */ import org.lwjgl.glfw.GLFWErrorCallback;
/*     */ import org.lwjgl.glfw.GLFWErrorCallbackI;
/*     */ import org.lwjgl.glfw.GLFWKeyCallback;
/*     */ import org.lwjgl.glfw.GLFWKeyCallbackI;
/*     */ import org.lwjgl.glfw.GLFWMonitorCallback;
/*     */ import org.lwjgl.glfw.GLFWMonitorCallbackI;
/*     */ import org.lwjgl.glfw.GLFWMouseButtonCallback;
/*     */ import org.lwjgl.glfw.GLFWMouseButtonCallbackI;
/*     */ import org.lwjgl.glfw.GLFWNativeWin32;
/*     */ import org.lwjgl.glfw.GLFWScrollCallback;
/*     */ import org.lwjgl.glfw.GLFWScrollCallbackI;
/*     */ import org.lwjgl.glfw.GLFWVidMode;
/*     */ import org.lwjgl.glfw.GLFWWindowFocusCallback;
/*     */ import org.lwjgl.glfw.GLFWWindowFocusCallbackI;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class ImGuiImplGlfw
/*     */ {
/*  51 */   private static final String OS = System.getProperty("os.name", "generic").toLowerCase();
/*  52 */   protected static final boolean IS_WINDOWS = OS.contains("win");
/*  53 */   protected static final boolean IS_APPLE = (OS.contains("mac") || OS.contains("darwin"));
/*     */   
/*     */   private long windowPtr;
/*     */   
/*     */   private boolean glfwHawWindowTopmost;
/*     */   
/*     */   private boolean glfwHasWindowAlpha;
/*     */   
/*     */   private boolean glfwHasPerMonitorDpi;
/*     */   
/*     */   private boolean glfwHasFocusWindow;
/*     */   
/*     */   private boolean glfwHasFocusOnShow;
/*     */   private boolean glfwHasMonitorWorkArea;
/*     */   private boolean glfwHasOsxWindowPosFix;
/*  68 */   private final int[] winWidth = new int[1];
/*  69 */   private final int[] winHeight = new int[1];
/*  70 */   private final int[] fbWidth = new int[1];
/*  71 */   private final int[] fbHeight = new int[1];
/*     */ 
/*     */   
/*  74 */   private final long[] mouseCursors = new long[9];
/*  75 */   private final long[] keyOwnerWindows = new long[512];
/*     */ 
/*     */   
/*  78 */   private final float[] emptyNavInputs = new float[21];
/*     */ 
/*     */   
/*  81 */   private final boolean[] mouseJustPressed = new boolean[5];
/*  82 */   private final ImVec2 mousePosBackup = new ImVec2();
/*  83 */   private final double[] mouseX = new double[1];
/*  84 */   private final double[] mouseY = new double[1];
/*     */   
/*  86 */   private final int[] windowX = new int[1];
/*  87 */   private final int[] windowY = new int[1];
/*     */ 
/*     */   
/*  90 */   private final int[] monitorX = new int[1];
/*  91 */   private final int[] monitorY = new int[1];
/*  92 */   private final int[] monitorWorkAreaX = new int[1];
/*  93 */   private final int[] monitorWorkAreaY = new int[1];
/*  94 */   private final int[] monitorWorkAreaWidth = new int[1];
/*  95 */   private final int[] monitorWorkAreaHeight = new int[1];
/*  96 */   private final float[] monitorContentScaleX = new float[1];
/*  97 */   private final float[] monitorContentScaleY = new float[1];
/*     */ 
/*     */   
/* 100 */   private GLFWWindowFocusCallback prevUserCallbackWindowFocus = null;
/* 101 */   private GLFWMouseButtonCallback prevUserCallbackMouseButton = null;
/* 102 */   private GLFWScrollCallback prevUserCallbackScroll = null;
/* 103 */   private GLFWKeyCallback prevUserCallbackKey = null;
/* 104 */   private GLFWCharCallback prevUserCallbackChar = null;
/* 105 */   private GLFWMonitorCallback prevUserCallbackMonitor = null;
/* 106 */   private GLFWCursorEnterCallback prevUserCallbackCursorEnter = null;
/*     */   
/*     */   private boolean callbacksInstalled = false;
/*     */   
/*     */   private boolean wantUpdateMonitors = true;
/* 111 */   private double time = 0.0D;
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private long mouseWindowPtr;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void mouseButtonCallback(long windowId, int button, int action, int mods) {
/* 123 */     if (this.prevUserCallbackMouseButton != null && windowId == this.windowPtr) {
/* 124 */       this.prevUserCallbackMouseButton.invoke(windowId, button, action, mods);
/*     */     }
/*     */     
/* 127 */     if (action == 1 && button >= 0 && button < this.mouseJustPressed.length) {
/* 128 */       this.mouseJustPressed[button] = true;
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void scrollCallback(long windowId, double xOffset, double yOffset) {
/* 140 */     if (this.prevUserCallbackScroll != null && windowId == this.windowPtr) {
/* 141 */       this.prevUserCallbackScroll.invoke(windowId, xOffset, yOffset);
/*     */     }
/*     */     
/* 144 */     ImGuiIO io = ImGui.getIO();
/* 145 */     io.setMouseWheelH(io.getMouseWheelH() + (float)xOffset);
/* 146 */     io.setMouseWheel(io.getMouseWheel() + (float)yOffset);
/*     */   }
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
/*     */   public void keyCallback(long windowId, int key, int scancode, int action, int mods) {
/* 159 */     if (this.prevUserCallbackKey != null && windowId == this.windowPtr) {
/* 160 */       this.prevUserCallbackKey.invoke(windowId, key, scancode, action, mods);
/*     */     }
/*     */     
/* 163 */     ImGuiIO io = ImGui.getIO();
/*     */     
/* 165 */     if (key >= 0 && key < this.keyOwnerWindows.length) {
/* 166 */       if (action == 1) {
/* 167 */         io.setKeysDown(key, true);
/* 168 */         this.keyOwnerWindows[key] = windowId;
/* 169 */       } else if (action == 0) {
/* 170 */         io.setKeysDown(key, false);
/* 171 */         this.keyOwnerWindows[key] = 0L;
/*     */       } 
/*     */     }
/*     */     
/* 175 */     io.setKeyCtrl((io.getKeysDown(341) || io.getKeysDown(345)));
/* 176 */     io.setKeyShift((io.getKeysDown(340) || io.getKeysDown(344)));
/* 177 */     io.setKeyAlt((io.getKeysDown(342) || io.getKeysDown(346)));
/* 178 */     io.setKeySuper((io.getKeysDown(343) || io.getKeysDown(347)));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void windowFocusCallback(long windowId, boolean focused) {
/* 188 */     if (this.prevUserCallbackWindowFocus != null && windowId == this.windowPtr) {
/* 189 */       this.prevUserCallbackWindowFocus.invoke(windowId, focused);
/*     */     }
/*     */     
/* 192 */     ImGui.getIO().addFocusEvent(focused);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void cursorEnterCallback(long windowId, boolean entered) {
/* 202 */     if (this.prevUserCallbackCursorEnter != null && windowId == this.windowPtr) {
/* 203 */       this.prevUserCallbackCursorEnter.invoke(windowId, entered);
/*     */     }
/*     */     
/* 206 */     if (entered) {
/* 207 */       this.mouseWindowPtr = windowId;
/*     */     }
/* 209 */     if (!entered && this.mouseWindowPtr == windowId) {
/* 210 */       this.mouseWindowPtr = 0L;
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void charCallback(long windowId, int c) {
/* 221 */     if (this.prevUserCallbackChar != null && windowId == this.windowPtr) {
/* 222 */       this.prevUserCallbackChar.invoke(windowId, c);
/*     */     }
/*     */     
/* 225 */     ImGuiIO io = ImGui.getIO();
/* 226 */     io.addInputCharacter(c);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void monitorCallback(long windowId, int event) {
/* 236 */     this.wantUpdateMonitors = true;
/*     */   }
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
/*     */   public boolean init(final long windowId, boolean installCallbacks) {
/* 249 */     this.windowPtr = windowId;
/*     */     
/* 251 */     detectGlfwVersionAndEnabledFeatures();
/*     */     
/* 253 */     ImGuiIO io = ImGui.getIO();
/*     */     
/* 255 */     io.addBackendFlags(1030);
/* 256 */     io.setBackendPlatformName("imgui_java_impl_glfw");
/*     */ 
/*     */     
/* 259 */     int[] keyMap = new int[22];
/* 260 */     keyMap[0] = 258;
/* 261 */     keyMap[1] = 263;
/* 262 */     keyMap[2] = 262;
/* 263 */     keyMap[3] = 265;
/* 264 */     keyMap[4] = 264;
/* 265 */     keyMap[5] = 266;
/* 266 */     keyMap[6] = 267;
/* 267 */     keyMap[7] = 268;
/* 268 */     keyMap[8] = 269;
/* 269 */     keyMap[9] = 260;
/* 270 */     keyMap[10] = 261;
/* 271 */     keyMap[11] = 259;
/* 272 */     keyMap[12] = 32;
/* 273 */     keyMap[13] = 257;
/* 274 */     keyMap[14] = 256;
/* 275 */     keyMap[15] = 335;
/* 276 */     keyMap[16] = 65;
/* 277 */     keyMap[17] = 67;
/* 278 */     keyMap[18] = 86;
/* 279 */     keyMap[19] = 88;
/* 280 */     keyMap[20] = 89;
/* 281 */     keyMap[21] = 90;
/*     */     
/* 283 */     io.setKeyMap(keyMap);
/*     */     
/* 285 */     io.setGetClipboardTextFn(new ImStrSupplier()
/*     */         {
/*     */           public String get() {
/* 288 */             String clipboardString = GLFW.glfwGetClipboardString(windowId);
/* 289 */             return (clipboardString != null) ? clipboardString : "";
/*     */           }
/*     */         });
/*     */     
/* 293 */     io.setSetClipboardTextFn(new ImStrConsumer()
/*     */         {
/*     */           public void accept(String str) {
/* 296 */             GLFW.glfwSetClipboardString(windowId, str);
/*     */           }
/*     */         });
/*     */ 
/*     */     
/* 301 */     GLFWErrorCallback prevErrorCallback = GLFW.glfwSetErrorCallback(null);
/* 302 */     this.mouseCursors[0] = GLFW.glfwCreateStandardCursor(221185);
/* 303 */     this.mouseCursors[1] = GLFW.glfwCreateStandardCursor(221186);
/* 304 */     this.mouseCursors[2] = GLFW.glfwCreateStandardCursor(221185);
/* 305 */     this.mouseCursors[3] = GLFW.glfwCreateStandardCursor(221190);
/* 306 */     this.mouseCursors[4] = GLFW.glfwCreateStandardCursor(221189);
/* 307 */     this.mouseCursors[5] = GLFW.glfwCreateStandardCursor(221185);
/* 308 */     this.mouseCursors[6] = GLFW.glfwCreateStandardCursor(221185);
/* 309 */     this.mouseCursors[7] = GLFW.glfwCreateStandardCursor(221188);
/* 310 */     this.mouseCursors[8] = GLFW.glfwCreateStandardCursor(221185);
/* 311 */     GLFW.glfwSetErrorCallback((GLFWErrorCallbackI)prevErrorCallback);
/*     */     
/* 313 */     if (installCallbacks) {
/* 314 */       this.callbacksInstalled = true;
/* 315 */       this.prevUserCallbackWindowFocus = GLFW.glfwSetWindowFocusCallback(windowId, this::windowFocusCallback);
/* 316 */       this.prevUserCallbackCursorEnter = GLFW.glfwSetCursorEnterCallback(windowId, this::cursorEnterCallback);
/* 317 */       this.prevUserCallbackMouseButton = GLFW.glfwSetMouseButtonCallback(windowId, this::mouseButtonCallback);
/* 318 */       this.prevUserCallbackScroll = GLFW.glfwSetScrollCallback(windowId, this::scrollCallback);
/* 319 */       this.prevUserCallbackKey = GLFW.glfwSetKeyCallback(windowId, this::keyCallback);
/* 320 */       this.prevUserCallbackChar = GLFW.glfwSetCharCallback(windowId, this::charCallback);
/*     */     } 
/*     */     
/* 323 */     updateMonitors();
/* 324 */     this.prevUserCallbackMonitor = GLFW.glfwSetMonitorCallback(this::monitorCallback);
/*     */ 
/*     */ 
/*     */     
/* 328 */     ImGuiViewport mainViewport = ImGui.getMainViewport();
/* 329 */     mainViewport.setPlatformHandle(this.windowPtr);
/*     */     
/* 331 */     if (IS_WINDOWS) {
/* 332 */       mainViewport.setPlatformHandleRaw(GLFWNativeWin32.glfwGetWin32Window(windowId));
/*     */     }
/*     */     
/* 335 */     if (io.hasConfigFlags(1024)) {
/* 336 */       initPlatformInterface();
/*     */     }
/*     */     
/* 339 */     return true;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void newFrame() {
/* 346 */     ImGuiIO io = ImGui.getIO();
/*     */     
/* 348 */     GLFW.glfwGetWindowSize(this.windowPtr, this.winWidth, this.winHeight);
/* 349 */     GLFW.glfwGetFramebufferSize(this.windowPtr, this.fbWidth, this.fbHeight);
/*     */     
/* 351 */     io.setDisplaySize(this.winWidth[0], this.winHeight[0]);
/* 352 */     if (this.winWidth[0] > 0 && this.winHeight[0] > 0) {
/* 353 */       float scaleX = this.fbWidth[0] / this.winWidth[0];
/* 354 */       float scaleY = this.fbHeight[0] / this.winHeight[0];
/* 355 */       io.setDisplayFramebufferScale(scaleX, scaleY);
/*     */     } 
/* 357 */     if (this.wantUpdateMonitors) {
/* 358 */       updateMonitors();
/*     */     }
/*     */     
/* 361 */     double currentTime = GLFW.glfwGetTime();
/* 362 */     io.setDeltaTime((this.time > 0.0D) ? (float)(currentTime - this.time) : 0.016666668F);
/* 363 */     this.time = currentTime;
/*     */     
/* 365 */     updateMousePosAndButtons();
/* 366 */     updateMouseCursor();
/* 367 */     updateGamepads();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void dispose() {
/* 374 */     shutdownPlatformInterface();
/*     */     
/*     */     try {
/* 377 */       if (this.callbacksInstalled) {
/* 378 */         GLFW.glfwSetWindowFocusCallback(this.windowPtr, (GLFWWindowFocusCallbackI)this.prevUserCallbackWindowFocus).free();
/* 379 */         GLFW.glfwSetCursorEnterCallback(this.windowPtr, (GLFWCursorEnterCallbackI)this.prevUserCallbackCursorEnter).free();
/* 380 */         GLFW.glfwSetMouseButtonCallback(this.windowPtr, (GLFWMouseButtonCallbackI)this.prevUserCallbackMouseButton).free();
/* 381 */         GLFW.glfwSetScrollCallback(this.windowPtr, (GLFWScrollCallbackI)this.prevUserCallbackScroll).free();
/* 382 */         GLFW.glfwSetKeyCallback(this.windowPtr, (GLFWKeyCallbackI)this.prevUserCallbackKey).free();
/* 383 */         GLFW.glfwSetCharCallback(this.windowPtr, (GLFWCharCallbackI)this.prevUserCallbackChar).free();
/* 384 */         this.callbacksInstalled = false;
/*     */       } 
/* 386 */       GLFW.glfwSetMonitorCallback((GLFWMonitorCallbackI)this.prevUserCallbackMonitor).free();
/* 387 */     } catch (NullPointerException nullPointerException) {}
/*     */ 
/*     */ 
/*     */     
/* 391 */     for (int i = 0; i < 9; i++) {
/* 392 */       GLFW.glfwDestroyCursor(this.mouseCursors[i]);
/*     */     }
/*     */   }
/*     */   
/*     */   private void detectGlfwVersionAndEnabledFeatures() {
/* 397 */     int[] major = new int[1];
/* 398 */     int[] minor = new int[1];
/* 399 */     int[] rev = new int[1];
/* 400 */     GLFW.glfwGetVersion(major, minor, rev);
/*     */     
/* 402 */     int version = major[0] * 1000 + minor[0] * 100 + rev[0] * 10;
/*     */     
/* 404 */     this.glfwHawWindowTopmost = (version >= 3200);
/* 405 */     this.glfwHasWindowAlpha = (version >= 3300);
/* 406 */     this.glfwHasPerMonitorDpi = (version >= 3300);
/* 407 */     this.glfwHasFocusWindow = (version >= 3200);
/* 408 */     this.glfwHasFocusOnShow = (version >= 3300);
/* 409 */     this.glfwHasMonitorWorkArea = (version >= 3300);
/*     */   }
/*     */   
/*     */   private void updateMousePosAndButtons() {
/* 413 */     ImGuiIO io = ImGui.getIO();
/*     */     
/* 415 */     for (int i = 0; i < 5; i++) {
/*     */       
/* 417 */       io.setMouseDown(i, (this.mouseJustPressed[i] || GLFW.glfwGetMouseButton(this.windowPtr, i) != 0));
/* 418 */       this.mouseJustPressed[i] = false;
/*     */     } 
/*     */     
/* 421 */     io.getMousePos(this.mousePosBackup);
/* 422 */     io.setMousePos(-3.4028235E38F, -3.4028235E38F);
/* 423 */     io.setMouseHoveredViewport(0);
/*     */     
/* 425 */     ImGuiPlatformIO platformIO = ImGui.getPlatformIO();
/*     */     
/* 427 */     for (int n = 0; n < platformIO.getViewportsSize(); n++) {
/* 428 */       ImGuiViewport viewport = platformIO.getViewports(n);
/* 429 */       long windowPtr = viewport.getPlatformHandle();
/*     */       
/* 431 */       boolean focused = (GLFW.glfwGetWindowAttrib(windowPtr, 131073) != 0);
/*     */       
/* 433 */       long mouseWindowPtr = (this.mouseWindowPtr == windowPtr || focused) ? windowPtr : 0L;
/*     */ 
/*     */       
/* 436 */       if (focused) {
/* 437 */         for (int j = 0; j < 5; j++) {
/* 438 */           io.setMouseDown(j, (GLFW.glfwGetMouseButton(windowPtr, j) != 0));
/*     */         }
/*     */       }
/*     */ 
/*     */ 
/*     */       
/* 444 */       if (io.getWantSetMousePos() && focused) {
/* 445 */         GLFW.glfwSetCursorPos(windowPtr, (this.mousePosBackup.x - viewport.getPosX()), (this.mousePosBackup.y - viewport.getPosY()));
/*     */       }
/*     */ 
/*     */       
/* 449 */       if (mouseWindowPtr != 0L) {
/* 450 */         GLFW.glfwGetCursorPos(mouseWindowPtr, this.mouseX, this.mouseY);
/*     */         
/* 452 */         if (io.hasConfigFlags(1024)) {
/*     */           
/* 454 */           GLFW.glfwGetWindowPos(windowPtr, this.windowX, this.windowY);
/* 455 */           io.setMousePos((float)this.mouseX[0] + this.windowX[0], (float)this.mouseY[0] + this.windowY[0]);
/*     */         } else {
/*     */           
/* 458 */           io.setMousePos((float)this.mouseX[0], (float)this.mouseY[0]);
/*     */         } 
/*     */       } 
/*     */     } 
/*     */   }
/*     */   
/*     */   private void updateMouseCursor() {
/* 465 */     ImGuiIO io = ImGui.getIO();
/*     */     
/* 467 */     boolean noCursorChange = io.hasConfigFlags(32);
/* 468 */     boolean cursorDisabled = (GLFW.glfwGetInputMode(this.windowPtr, 208897) == 212995);
/*     */     
/* 470 */     if (noCursorChange || cursorDisabled) {
/*     */       return;
/*     */     }
/*     */     
/* 474 */     int imguiCursor = ImGui.getMouseCursor();
/* 475 */     ImGuiPlatformIO platformIO = ImGui.getPlatformIO();
/*     */     
/* 477 */     for (int n = 0; n < platformIO.getViewportsSize(); n++) {
/* 478 */       long windowPtr = platformIO.getViewports(n).getPlatformHandle();
/*     */       
/* 480 */       if (imguiCursor == -1 || io.getMouseDrawCursor()) {
/*     */         
/* 482 */         GLFW.glfwSetInputMode(windowPtr, 208897, 212994);
/*     */       }
/*     */       else {
/*     */         
/* 486 */         GLFW.glfwSetCursor(windowPtr, (this.mouseCursors[imguiCursor] != 0L) ? this.mouseCursors[imguiCursor] : this.mouseCursors[0]);
/* 487 */         GLFW.glfwSetInputMode(windowPtr, 208897, 212993);
/*     */       } 
/*     */     } 
/*     */   }
/*     */   
/*     */   private void updateGamepads() {
/* 493 */     ImGuiIO io = ImGui.getIO();
/*     */     
/* 495 */     if (!io.hasConfigFlags(2)) {
/*     */       return;
/*     */     }
/*     */     
/* 499 */     io.setNavInputs(this.emptyNavInputs);
/*     */     
/* 501 */     ByteBuffer buttons = GLFW.glfwGetJoystickButtons(0);
/* 502 */     int buttonsCount = buttons.limit();
/*     */     
/* 504 */     FloatBuffer axis = GLFW.glfwGetJoystickAxes(0);
/* 505 */     int axisCount = axis.limit();
/*     */     
/* 507 */     mapButton(0, 0, buttons, buttonsCount, io);
/* 508 */     mapButton(1, 1, buttons, buttonsCount, io);
/* 509 */     mapButton(3, 2, buttons, buttonsCount, io);
/* 510 */     mapButton(2, 3, buttons, buttonsCount, io);
/* 511 */     mapButton(4, 13, buttons, buttonsCount, io);
/* 512 */     mapButton(5, 11, buttons, buttonsCount, io);
/* 513 */     mapButton(6, 10, buttons, buttonsCount, io);
/* 514 */     mapButton(7, 12, buttons, buttonsCount, io);
/* 515 */     mapButton(12, 4, buttons, buttonsCount, io);
/* 516 */     mapButton(13, 5, buttons, buttonsCount, io);
/* 517 */     mapButton(14, 4, buttons, buttonsCount, io);
/* 518 */     mapButton(15, 5, buttons, buttonsCount, io);
/* 519 */     mapAnalog(8, 0, -0.3F, -0.9F, axis, axisCount, io);
/* 520 */     mapAnalog(9, 0, 0.3F, 0.9F, axis, axisCount, io);
/* 521 */     mapAnalog(10, 1, 0.3F, 0.9F, axis, axisCount, io);
/* 522 */     mapAnalog(11, 1, -0.3F, -0.9F, axis, axisCount, io);
/*     */     
/* 524 */     if (axisCount > 0 && buttonsCount > 0) {
/* 525 */       io.addBackendFlags(1);
/*     */     } else {
/* 527 */       io.removeBackendFlags(1);
/*     */     } 
/*     */   }
/*     */   
/*     */   private void mapButton(int navNo, int buttonNo, ByteBuffer buttons, int buttonsCount, ImGuiIO io) {
/* 532 */     if (buttonsCount > buttonNo && buttons.get(buttonNo) == 1) {
/* 533 */       io.setNavInputs(navNo, 1.0F);
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private void mapAnalog(int navNo, int axisNo, float v0, float v1, FloatBuffer axis, int axisCount, ImGuiIO io) {
/* 546 */     float v = (axisCount > axisNo) ? axis.get(axisNo) : v0;
/* 547 */     v = (v - v0) / (v1 - v0);
/* 548 */     if (v > 1.0F) {
/* 549 */       v = 1.0F;
/*     */     }
/* 551 */     if (io.getNavInputs(navNo) < v) {
/* 552 */       io.setNavInputs(navNo, v);
/*     */     }
/*     */   }
/*     */   
/*     */   private void updateMonitors() {
/* 557 */     ImGuiPlatformIO platformIO = ImGui.getPlatformIO();
/* 558 */     PointerBuffer monitors = GLFW.glfwGetMonitors();
/*     */     
/* 560 */     platformIO.resizeMonitors(0);
/*     */     
/* 562 */     for (int n = 0; n < monitors.limit(); n++) {
/* 563 */       long monitor = monitors.get(n);
/*     */       
/* 565 */       GLFW.glfwGetMonitorPos(monitor, this.monitorX, this.monitorY);
/* 566 */       GLFWVidMode vidMode = GLFW.glfwGetVideoMode(monitor);
/* 567 */       float mainPosX = this.monitorX[0];
/* 568 */       float mainPosY = this.monitorY[0];
/* 569 */       float mainSizeX = vidMode.width();
/* 570 */       float mainSizeY = vidMode.height();
/*     */       
/* 572 */       if (this.glfwHasMonitorWorkArea) {
/* 573 */         GLFW.glfwGetMonitorWorkarea(monitor, this.monitorWorkAreaX, this.monitorWorkAreaY, this.monitorWorkAreaWidth, this.monitorWorkAreaHeight);
/*     */       }
/*     */       
/* 576 */       float workPosX = 0.0F;
/* 577 */       float workPosY = 0.0F;
/* 578 */       float workSizeX = 0.0F;
/* 579 */       float workSizeY = 0.0F;
/*     */ 
/*     */       
/* 582 */       if (this.glfwHasMonitorWorkArea && this.monitorWorkAreaWidth[0] > 0 && this.monitorWorkAreaHeight[0] > 0) {
/* 583 */         workPosX = this.monitorWorkAreaX[0];
/* 584 */         workPosY = this.monitorWorkAreaY[0];
/* 585 */         workSizeX = this.monitorWorkAreaWidth[0];
/* 586 */         workSizeY = this.monitorWorkAreaHeight[0];
/*     */       } 
/*     */ 
/*     */ 
/*     */       
/* 591 */       if (this.glfwHasPerMonitorDpi) {
/* 592 */         GLFW.glfwGetMonitorContentScale(monitor, this.monitorContentScaleX, this.monitorContentScaleY);
/*     */       }
/* 594 */       float dpiScale = this.monitorContentScaleX[0];
/*     */       
/* 596 */       platformIO.pushMonitors(mainPosX, mainPosY, mainSizeX, mainSizeY, workPosX, workPosY, workSizeX, workSizeY, dpiScale);
/*     */     } 
/*     */     
/* 599 */     this.wantUpdateMonitors = false;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private void windowCloseCallback(long windowId) {
/* 609 */     ImGuiViewport vp = ImGui.findViewportByPlatformHandle(windowId);
/* 610 */     vp.setPlatformRequestClose(true);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private void windowPosCallback(long windowId, int xPos, int yPos) {
/* 620 */     ImGuiViewport vp = ImGui.findViewportByPlatformHandle(windowId);
/* 621 */     ImGuiViewportDataGlfw data = (ImGuiViewportDataGlfw)vp.getPlatformUserData();
/* 622 */     boolean ignoreEvent = (ImGui.getFrameCount() <= data.ignoreWindowPosEventFrame + 1);
/*     */     
/* 624 */     if (ignoreEvent) {
/*     */       return;
/*     */     }
/*     */     
/* 628 */     vp.setPlatformRequestMove(true);
/*     */   }
/*     */   
/*     */   private void windowSizeCallback(long windowId, int width, int height) {
/* 632 */     ImGuiViewport vp = ImGui.findViewportByPlatformHandle(windowId);
/* 633 */     ImGuiViewportDataGlfw data = (ImGuiViewportDataGlfw)vp.getPlatformUserData();
/* 634 */     boolean ignoreEvent = (ImGui.getFrameCount() <= data.ignoreWindowSizeEventFrame + 1);
/*     */     
/* 636 */     if (ignoreEvent) {
/*     */       return;
/*     */     }
/*     */     
/* 640 */     vp.setPlatformRequestResize(true);
/*     */   }
/*     */   
/*     */   private final class CreateWindowFunction extends ImPlatformFuncViewport { private CreateWindowFunction() {}
/*     */     
/*     */     public void accept(ImGuiViewport vp) {
/* 646 */       ImGuiImplGlfw.ImGuiViewportDataGlfw data = new ImGuiImplGlfw.ImGuiViewportDataGlfw();
/*     */       
/* 648 */       vp.setPlatformUserData(data);
/*     */ 
/*     */ 
/*     */       
/* 652 */       GLFW.glfwWindowHint(131076, 0);
/* 653 */       GLFW.glfwWindowHint(131073, 0);
/* 654 */       if (ImGuiImplGlfw.this.glfwHasFocusOnShow) {
/* 655 */         GLFW.glfwWindowHint(131084, 0);
/*     */       }
/* 657 */       GLFW.glfwWindowHint(131077, vp.hasFlags(8) ? 0 : 1);
/* 658 */       if (ImGuiImplGlfw.this.glfwHawWindowTopmost) {
/* 659 */         GLFW.glfwWindowHint(131079, vp.hasFlags(512) ? 1 : 0);
/*     */       }
/*     */       
/* 662 */       data.window = GLFW.glfwCreateWindow((int)vp.getSizeX(), (int)vp.getSizeY(), "No Title Yet", 0L, ImGuiImplGlfw.this.windowPtr);
/* 663 */       data.windowOwned = true;
/*     */       
/* 665 */       vp.setPlatformHandle(data.window);
/*     */       
/* 667 */       if (ImGuiImplGlfw.IS_WINDOWS) {
/* 668 */         vp.setPlatformHandleRaw(GLFWNativeWin32.glfwGetWin32Window(data.window));
/*     */       }
/*     */       
/* 671 */       GLFW.glfwSetWindowPos(data.window, (int)vp.getPosX(), (int)vp.getPosY());
/*     */ 
/*     */       
/* 674 */       GLFW.glfwSetMouseButtonCallback(data.window, ImGuiImplGlfw.this::mouseButtonCallback);
/* 675 */       GLFW.glfwSetScrollCallback(data.window, ImGuiImplGlfw.this::scrollCallback);
/* 676 */       GLFW.glfwSetKeyCallback(data.window, ImGuiImplGlfw.this::keyCallback);
/* 677 */       GLFW.glfwSetCharCallback(data.window, ImGuiImplGlfw.this::charCallback);
/* 678 */       GLFW.glfwSetWindowCloseCallback(data.window, x$0 -> rec$.windowCloseCallback(x$0));
/* 679 */       GLFW.glfwSetWindowPosCallback(data.window, (x$0, x$1, x$2) -> rec$.windowPosCallback(x$0, x$1, x$2));
/* 680 */       GLFW.glfwSetWindowSizeCallback(data.window, (x$0, x$1, x$2) -> rec$.windowSizeCallback(x$0, x$1, x$2));
/*     */       
/* 682 */       GLFW.glfwMakeContextCurrent(data.window);
/* 683 */       GLFW.glfwSwapInterval(0);
/*     */     } }
/*     */ 
/*     */   
/*     */   private final class DestroyWindowFunction extends ImPlatformFuncViewport { private DestroyWindowFunction() {}
/*     */     
/*     */     public void accept(ImGuiViewport vp) {
/* 690 */       ImGuiImplGlfw.ImGuiViewportDataGlfw data = (ImGuiImplGlfw.ImGuiViewportDataGlfw)vp.getPlatformUserData();
/*     */       
/* 692 */       if (data != null && data.windowOwned) {
/*     */ 
/*     */         
/* 695 */         for (int i = 0; i < ImGuiImplGlfw.this.keyOwnerWindows.length; i++) {
/* 696 */           if (ImGuiImplGlfw.this.keyOwnerWindows[i] == data.window) {
/* 697 */             ImGuiImplGlfw.this.keyCallback(data.window, i, 0, 0, 0);
/*     */           }
/*     */         } 
/*     */         
/* 701 */         Callbacks.glfwFreeCallbacks(data.window);
/* 702 */         GLFW.glfwDestroyWindow(data.window);
/*     */       } 
/*     */       
/* 705 */       vp.setPlatformUserData(null);
/* 706 */       vp.setPlatformHandle(0L);
/*     */     } }
/*     */   
/*     */   private static final class ShowWindowFunction extends ImPlatformFuncViewport {
/*     */     private ShowWindowFunction() {}
/*     */     
/*     */     public void accept(ImGuiViewport vp) {
/* 713 */       ImGuiImplGlfw.ImGuiViewportDataGlfw data = (ImGuiImplGlfw.ImGuiViewportDataGlfw)vp.getPlatformUserData();
/*     */       
/* 715 */       if (ImGuiImplGlfw.IS_WINDOWS && vp.hasFlags(16)) {
/* 716 */         ImGuiImplGlfwNative.win32hideFromTaskBar(vp.getPlatformHandleRaw());
/*     */       }
/*     */       
/* 719 */       GLFW.glfwShowWindow(data.window);
/*     */     }
/*     */   }
/*     */   
/*     */   private static final class GetWindowPosFunction extends ImPlatformFuncViewportSuppImVec2 {
/* 724 */     private final int[] posX = new int[1];
/* 725 */     private final int[] posY = new int[1];
/*     */     private GetWindowPosFunction() {}
/*     */     
/*     */     public void get(ImGuiViewport vp, ImVec2 dstImVec2) {
/* 729 */       ImGuiImplGlfw.ImGuiViewportDataGlfw data = (ImGuiImplGlfw.ImGuiViewportDataGlfw)vp.getPlatformUserData();
/* 730 */       GLFW.glfwGetWindowPos(data.window, this.posX, this.posY);
/* 731 */       dstImVec2.x = this.posX[0];
/* 732 */       dstImVec2.y = this.posY[0];
/*     */     } }
/*     */   
/*     */   private static final class SetWindowPosFunction extends ImPlatformFuncViewportImVec2 {
/*     */     private SetWindowPosFunction() {}
/*     */     
/*     */     public void accept(ImGuiViewport vp, ImVec2 imVec2) {
/* 739 */       ImGuiImplGlfw.ImGuiViewportDataGlfw data = (ImGuiImplGlfw.ImGuiViewportDataGlfw)vp.getPlatformUserData();
/* 740 */       data.ignoreWindowPosEventFrame = ImGui.getFrameCount();
/* 741 */       GLFW.glfwSetWindowPos(data.window, (int)imVec2.x, (int)imVec2.y);
/*     */     }
/*     */   }
/*     */   
/*     */   private static final class GetWindowSizeFunction extends ImPlatformFuncViewportSuppImVec2 {
/* 746 */     private final int[] width = new int[1];
/* 747 */     private final int[] height = new int[1];
/*     */     private GetWindowSizeFunction() {}
/*     */     
/*     */     public void get(ImGuiViewport vp, ImVec2 dstImVec2) {
/* 751 */       ImGuiImplGlfw.ImGuiViewportDataGlfw data = (ImGuiImplGlfw.ImGuiViewportDataGlfw)vp.getPlatformUserData();
/* 752 */       GLFW.glfwGetWindowSize(data.window, this.width, this.height);
/* 753 */       dstImVec2.x = this.width[0];
/* 754 */       dstImVec2.y = this.height[0];
/*     */     }
/*     */   }
/*     */   
/*     */   private final class SetWindowSizeFunction extends ImPlatformFuncViewportImVec2 {
/* 759 */     private final int[] x = new int[1];
/* 760 */     private final int[] y = new int[1];
/* 761 */     private final int[] width = new int[1];
/* 762 */     private final int[] height = new int[1];
/*     */     private SetWindowSizeFunction() {}
/*     */     
/*     */     public void accept(ImGuiViewport vp, ImVec2 imVec2) {
/* 766 */       ImGuiImplGlfw.ImGuiViewportDataGlfw data = (ImGuiImplGlfw.ImGuiViewportDataGlfw)vp.getPlatformUserData();
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 771 */       if (ImGuiImplGlfw.IS_APPLE && !ImGuiImplGlfw.this.glfwHasOsxWindowPosFix) {
/* 772 */         GLFW.glfwGetWindowPos(data.window, this.x, this.y);
/* 773 */         GLFW.glfwGetWindowSize(data.window, this.width, this.height);
/* 774 */         GLFW.glfwSetWindowPos(data.window, this.x[0], this.y[0] - this.height[0] + (int)imVec2.y);
/*     */       } 
/* 776 */       data.ignoreWindowSizeEventFrame = ImGui.getFrameCount();
/* 777 */       GLFW.glfwSetWindowSize(data.window, (int)imVec2.x, (int)imVec2.y);
/*     */     } }
/*     */   
/*     */   private static final class SetWindowTitleFunction extends ImPlatformFuncViewportString {
/*     */     private SetWindowTitleFunction() {}
/*     */     
/*     */     public void accept(ImGuiViewport vp, String str) {
/* 784 */       ImGuiImplGlfw.ImGuiViewportDataGlfw data = (ImGuiImplGlfw.ImGuiViewportDataGlfw)vp.getPlatformUserData();
/* 785 */       GLFW.glfwSetWindowTitle(data.window, str);
/*     */     }
/*     */   }
/*     */   
/*     */   private final class SetWindowFocusFunction extends ImPlatformFuncViewport { private SetWindowFocusFunction() {}
/*     */     
/*     */     public void accept(ImGuiViewport vp) {
/* 792 */       if (ImGuiImplGlfw.this.glfwHasFocusWindow) {
/* 793 */         ImGuiImplGlfw.ImGuiViewportDataGlfw data = (ImGuiImplGlfw.ImGuiViewportDataGlfw)vp.getPlatformUserData();
/* 794 */         GLFW.glfwFocusWindow(data.window);
/*     */       } 
/*     */     } }
/*     */   
/*     */   private static final class GetWindowFocusFunction extends ImPlatformFuncViewportSuppBoolean {
/*     */     private GetWindowFocusFunction() {}
/*     */     
/*     */     public boolean get(ImGuiViewport vp) {
/* 802 */       ImGuiImplGlfw.ImGuiViewportDataGlfw data = (ImGuiImplGlfw.ImGuiViewportDataGlfw)vp.getPlatformUserData();
/* 803 */       return (GLFW.glfwGetWindowAttrib(data.window, 131073) != 0);
/*     */     }
/*     */   }
/*     */   
/*     */   private static final class GetWindowMinimizedFunction extends ImPlatformFuncViewportSuppBoolean { private GetWindowMinimizedFunction() {}
/*     */     
/*     */     public boolean get(ImGuiViewport vp) {
/* 810 */       ImGuiImplGlfw.ImGuiViewportDataGlfw data = (ImGuiImplGlfw.ImGuiViewportDataGlfw)vp.getPlatformUserData();
/* 811 */       return (GLFW.glfwGetWindowAttrib(data.window, 131074) != 0);
/*     */     } }
/*     */   
/*     */   private final class SetWindowAlphaFunction extends ImPlatformFuncViewportFloat {
/*     */     private SetWindowAlphaFunction() {}
/*     */     
/*     */     public void accept(ImGuiViewport vp, float f) {
/* 818 */       if (ImGuiImplGlfw.this.glfwHasWindowAlpha) {
/* 819 */         ImGuiImplGlfw.ImGuiViewportDataGlfw data = (ImGuiImplGlfw.ImGuiViewportDataGlfw)vp.getPlatformUserData();
/* 820 */         GLFW.glfwSetWindowOpacity(data.window, f);
/*     */       } 
/*     */     }
/*     */   }
/*     */   
/*     */   private static final class RenderWindowFunction extends ImPlatformFuncViewport { private RenderWindowFunction() {}
/*     */     
/*     */     public void accept(ImGuiViewport vp) {
/* 828 */       ImGuiImplGlfw.ImGuiViewportDataGlfw data = (ImGuiImplGlfw.ImGuiViewportDataGlfw)vp.getPlatformUserData();
/* 829 */       GLFW.glfwMakeContextCurrent(data.window);
/*     */     } }
/*     */   
/*     */   private static final class SwapBuffersFunction extends ImPlatformFuncViewport {
/*     */     private SwapBuffersFunction() {}
/*     */     
/*     */     public void accept(ImGuiViewport vp) {
/* 836 */       ImGuiImplGlfw.ImGuiViewportDataGlfw data = (ImGuiImplGlfw.ImGuiViewportDataGlfw)vp.getPlatformUserData();
/* 837 */       GLFW.glfwMakeContextCurrent(data.window);
/* 838 */       GLFW.glfwSwapBuffers(data.window);
/*     */     }
/*     */   }
/*     */   
/*     */   private void initPlatformInterface() {
/* 843 */     ImGuiPlatformIO platformIO = ImGui.getPlatformIO();
/*     */ 
/*     */     
/* 846 */     platformIO.setPlatformCreateWindow(new CreateWindowFunction());
/* 847 */     platformIO.setPlatformDestroyWindow(new DestroyWindowFunction());
/* 848 */     platformIO.setPlatformShowWindow(new ShowWindowFunction());
/* 849 */     platformIO.setPlatformGetWindowPos(new GetWindowPosFunction());
/* 850 */     platformIO.setPlatformSetWindowPos(new SetWindowPosFunction());
/* 851 */     platformIO.setPlatformGetWindowSize(new GetWindowSizeFunction());
/* 852 */     platformIO.setPlatformSetWindowSize(new SetWindowSizeFunction());
/* 853 */     platformIO.setPlatformSetWindowTitle(new SetWindowTitleFunction());
/* 854 */     platformIO.setPlatformSetWindowFocus(new SetWindowFocusFunction());
/* 855 */     platformIO.setPlatformGetWindowFocus(new GetWindowFocusFunction());
/* 856 */     platformIO.setPlatformGetWindowMinimized(new GetWindowMinimizedFunction());
/* 857 */     platformIO.setPlatformSetWindowAlpha(new SetWindowAlphaFunction());
/* 858 */     platformIO.setPlatformRenderWindow(new RenderWindowFunction());
/* 859 */     platformIO.setPlatformSwapBuffers(new SwapBuffersFunction());
/*     */ 
/*     */ 
/*     */     
/* 863 */     ImGuiViewport mainViewport = ImGui.getMainViewport();
/* 864 */     ImGuiViewportDataGlfw data = new ImGuiViewportDataGlfw();
/* 865 */     data.window = this.windowPtr;
/* 866 */     data.windowOwned = false;
/* 867 */     mainViewport.setPlatformUserData(data);
/*     */   }
/*     */ 
/*     */   
/*     */   private void shutdownPlatformInterface() {}
/*     */   
/*     */   private static final class ImGuiViewportDataGlfw
/*     */   {
/*     */     long window;
/* 876 */     int ignoreWindowPosEventFrame = -1; private ImGuiViewportDataGlfw() {}
/* 877 */     boolean windowOwned = false; int ignoreWindowSizeEventFrame = -1;
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\imgui\glfw\ImGuiImplGlfw.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */