/*     */ package com.moulberry.axiom.editor;
/*     */ 
/*     */ import com.mojang.blaze3d.platform.GlStateManager;
/*     */ import imgui.ImDrawData;
/*     */ import imgui.ImFontAtlas;
/*     */ import imgui.ImGui;
/*     */ import imgui.ImGuiIO;
/*     */ import imgui.ImGuiViewport;
/*     */ import imgui.ImVec2;
/*     */ import imgui.ImVec4;
/*     */ import imgui.callback.ImPlatformFuncViewport;
/*     */ import imgui.type.ImInt;
/*     */ import java.nio.ByteBuffer;
/*     */ import java.util.regex.Matcher;
/*     */ import java.util.regex.Pattern;
/*     */ import org.lwjgl.opengl.GL32;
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
/*     */ public final class CustomImGuiImplGl3
/*     */ {
/*  32 */   private int glVersion = 0;
/*  33 */   private String glslVersion = "";
/*  34 */   private int gFontTexture = -1;
/*  35 */   private int gShaderHandle = 0;
/*  36 */   private int gVertHandle = 0;
/*  37 */   private int gFragHandle = 0;
/*  38 */   private int gAttribLocationTex = 0;
/*  39 */   private int gAttribLocationProjMtx = 0;
/*  40 */   private int gAttribLocationVtxPos = 0;
/*  41 */   private int gAttribLocationVtxUV = 0;
/*  42 */   private int gAttribLocationVtxColor = 0;
/*  43 */   private int gVboHandle = 0;
/*  44 */   private int gElementsHandle = 0;
/*  45 */   private int gVertexArrayObjectHandle = 0;
/*     */ 
/*     */   
/*  48 */   private final ImVec2 displaySize = new ImVec2();
/*  49 */   private final ImVec2 framebufferScale = new ImVec2();
/*  50 */   private final ImVec2 displayPos = new ImVec2();
/*  51 */   private final ImVec4 clipRect = new ImVec4();
/*  52 */   private final float[] orthoProjMatrix = new float[16];
/*     */ 
/*     */   
/*  55 */   private final int[] lastActiveTexture = new int[1];
/*  56 */   private final int[] lastProgram = new int[1];
/*  57 */   private final int[] lastTexture = new int[1];
/*  58 */   private final int[] lastArrayBuffer = new int[1];
/*  59 */   private final int[] lastVertexArrayObject = new int[1];
/*  60 */   private final int[] lastFramebuffer = new int[1];
/*  61 */   private final int[] lastViewport = new int[4];
/*  62 */   private final int[] lastScissorBox = new int[4];
/*  63 */   private final int[] lastBlendSrcRgb = new int[1];
/*  64 */   private final int[] lastBlendDstRgb = new int[1];
/*  65 */   private final int[] lastBlendSrcAlpha = new int[1];
/*  66 */   private final int[] lastBlendDstAlpha = new int[1];
/*  67 */   private final int[] lastBlendEquationRgb = new int[1];
/*  68 */   private final int[] lastBlendEquationAlpha = new int[1];
/*     */ 
/*     */   
/*     */   private boolean lastEnableBlend = false;
/*     */   
/*     */   private boolean lastEnableCullFace = false;
/*     */   
/*     */   private boolean lastEnableDepthTest = false;
/*     */   
/*     */   private boolean lastEnableStencilTest = false;
/*     */   
/*     */   private boolean lastEnableScissorTest = false;
/*     */ 
/*     */   
/*     */   public void init() {
/*  83 */     init(null);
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
/*     */   public void init(String glslVersion) {
/* 115 */     readGlVersion();
/* 116 */     setupBackendCapabilitiesFlags();
/*     */     
/* 118 */     if (glslVersion == null) {
/* 119 */       this.glslVersion = "#version 130";
/*     */     } else {
/* 121 */       this.glslVersion = glslVersion;
/*     */     } 
/*     */     
/* 124 */     createDeviceObjects();
/*     */     
/* 126 */     if (EditorUI.getIO().hasConfigFlags(1024)) {
/* 127 */       initPlatformInterface();
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void renderDrawData(ImDrawData drawData) {
/* 137 */     if (drawData.getCmdListsCount() <= 0) {
/*     */       return;
/*     */     }
/*     */ 
/*     */     
/* 142 */     drawData.getDisplaySize(this.displaySize);
/* 143 */     drawData.getDisplayPos(this.displayPos);
/* 144 */     drawData.getFramebufferScale(this.framebufferScale);
/*     */     
/* 146 */     float clipOffX = this.displayPos.x;
/* 147 */     float clipOffY = this.displayPos.y;
/* 148 */     float clipScaleX = this.framebufferScale.x;
/* 149 */     float clipScaleY = this.framebufferScale.y;
/*     */ 
/*     */     
/* 152 */     int fbWidth = (int)(this.displaySize.x * this.framebufferScale.x);
/* 153 */     int fbHeight = (int)(this.displaySize.y * this.framebufferScale.y);
/*     */     
/* 155 */     if (fbWidth <= 0 || fbHeight <= 0) {
/*     */       return;
/*     */     }
/*     */     
/* 159 */     backupGlState();
/* 160 */     bind(fbWidth, fbHeight);
/*     */ 
/*     */     
/* 163 */     for (int cmdListIdx = 0; cmdListIdx < drawData.getCmdListsCount(); cmdListIdx++) {
/*     */       
/* 165 */       GL32.glBufferData(34962, drawData.getCmdListVtxBufferData(cmdListIdx), 35040);
/* 166 */       GL32.glBufferData(34963, drawData.getCmdListIdxBufferData(cmdListIdx), 35040);
/*     */       
/* 168 */       for (int cmdBufferIdx = 0; cmdBufferIdx < drawData.getCmdListCmdBufferSize(cmdListIdx); cmdBufferIdx++) {
/* 169 */         drawData.getCmdListCmdBufferClipRect(cmdListIdx, cmdBufferIdx, this.clipRect);
/*     */         
/* 171 */         float clipMinX = (this.clipRect.x - clipOffX) * clipScaleX;
/* 172 */         float clipMinY = (this.clipRect.y - clipOffY) * clipScaleY;
/* 173 */         float clipMaxX = (this.clipRect.z - clipOffX) * clipScaleX;
/* 174 */         float clipMaxY = (this.clipRect.w - clipOffY) * clipScaleY;
/*     */         
/* 176 */         if (clipMaxX > clipMinX && clipMaxY > clipMinY) {
/*     */ 
/*     */ 
/*     */ 
/*     */           
/* 181 */           GL32.glScissor((int)clipMinX, (int)(fbHeight - clipMaxY), (int)(clipMaxX - clipMinX), (int)(clipMaxY - clipMinY));
/*     */ 
/*     */           
/* 184 */           int textureId = drawData.getCmdListCmdBufferTextureId(cmdListIdx, cmdBufferIdx);
/* 185 */           int elemCount = drawData.getCmdListCmdBufferElemCount(cmdListIdx, cmdBufferIdx);
/* 186 */           int idxBufferOffset = drawData.getCmdListCmdBufferIdxOffset(cmdListIdx, cmdBufferIdx);
/* 187 */           int vtxBufferOffset = drawData.getCmdListCmdBufferVtxOffset(cmdListIdx, cmdBufferIdx);
/* 188 */           int indices = idxBufferOffset * 2;
/*     */           
/* 190 */           GL32.glBindTexture(3553, textureId);
/*     */           
/* 192 */           if (this.glVersion >= 320) {
/* 193 */             GL32.glDrawElementsBaseVertex(4, elemCount, 5123, indices, vtxBufferOffset);
/*     */           } else {
/* 195 */             GL32.glDrawElements(4, elemCount, 5123, indices);
/*     */           } 
/*     */         } 
/*     */       } 
/*     */     } 
/* 200 */     unbind();
/* 201 */     restoreModifiedGlState();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void dispose() {
/* 208 */     GL32.glDeleteBuffers(this.gVboHandle);
/* 209 */     GL32.glDeleteBuffers(this.gElementsHandle);
/* 210 */     GL32.glDetachShader(this.gShaderHandle, this.gVertHandle);
/* 211 */     GL32.glDetachShader(this.gShaderHandle, this.gFragHandle);
/* 212 */     GL32.glDeleteProgram(this.gShaderHandle);
/* 213 */     GL32.glDeleteTextures(this.gFontTexture);
/* 214 */     shutdownPlatformInterface();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void updateFontsTexture() {
/* 221 */     if (this.gFontTexture != -1) GL32.glDeleteTextures(this.gFontTexture);
/*     */     
/* 223 */     ImFontAtlas fontAtlas = EditorUI.getIO().getFonts();
/* 224 */     ImInt width = new ImInt();
/* 225 */     ImInt height = new ImInt();
/* 226 */     ByteBuffer buffer = fontAtlas.getTexDataAsRGBA32(width, height);
/*     */     
/* 228 */     int previousTexture = GL32.glGetInteger(32873);
/* 229 */     this.gFontTexture = GL32.glGenTextures();
/*     */     
/* 231 */     GlStateManager._bindTexture(this.gFontTexture);
/* 232 */     GL32.glTexParameteri(3553, 10241, 9729);
/* 233 */     GL32.glTexParameteri(3553, 10240, 9729);
/*     */     
/* 235 */     GL32.glPixelStorei(3317, 1);
/* 236 */     GL32.glPixelStorei(3314, 0);
/* 237 */     GL32.glPixelStorei(3316, 0);
/* 238 */     GL32.glPixelStorei(3315, 0);
/* 239 */     GL32.glTexImage2D(3553, 0, 6408, width.get(), height.get(), 0, 6408, 5121, buffer);
/*     */     
/* 241 */     fontAtlas.setTexID(this.gFontTexture);
/* 242 */     GlStateManager._bindTexture(previousTexture);
/*     */   }
/*     */   
/*     */   private void readGlVersion() {
/* 246 */     int[] major = new int[1];
/* 247 */     int[] minor = new int[1];
/* 248 */     GL32.glGetIntegerv(33307, major);
/* 249 */     GL32.glGetIntegerv(33308, minor);
/* 250 */     this.glVersion = major[0] * 100 + minor[0] * 10;
/*     */   }
/*     */   
/*     */   private void setupBackendCapabilitiesFlags() {
/* 254 */     ImGuiIO io = EditorUI.getIO();
/* 255 */     io.setBackendRendererName("imgui_java_impl_opengl3");
/*     */ 
/*     */     
/* 258 */     if (this.glVersion >= 320) {
/* 259 */       io.addBackendFlags(8);
/*     */     }
/*     */ 
/*     */     
/* 263 */     io.addBackendFlags(4096);
/*     */   }
/*     */ 
/*     */   
/*     */   private void createDeviceObjects() {
/* 268 */     int[] lastTexture = new int[1];
/* 269 */     int[] lastArrayBuffer = new int[1];
/* 270 */     int[] lastVertexArray = new int[1];
/* 271 */     GL32.glGetIntegerv(32873, lastTexture);
/* 272 */     GL32.glGetIntegerv(34964, lastArrayBuffer);
/* 273 */     GL32.glGetIntegerv(34229, lastVertexArray);
/*     */     
/* 275 */     createShaders();
/*     */     
/* 277 */     this.gAttribLocationTex = GL32.glGetUniformLocation(this.gShaderHandle, "Texture");
/* 278 */     this.gAttribLocationProjMtx = GL32.glGetUniformLocation(this.gShaderHandle, "ProjMtx");
/* 279 */     this.gAttribLocationVtxPos = GL32.glGetAttribLocation(this.gShaderHandle, "Position");
/* 280 */     this.gAttribLocationVtxUV = GL32.glGetAttribLocation(this.gShaderHandle, "UV");
/* 281 */     this.gAttribLocationVtxColor = GL32.glGetAttribLocation(this.gShaderHandle, "Color");
/*     */ 
/*     */     
/* 284 */     this.gVboHandle = GL32.glGenBuffers();
/* 285 */     this.gElementsHandle = GL32.glGenBuffers();
/*     */     
/* 287 */     updateFontsTexture();
/*     */ 
/*     */     
/* 290 */     GL32.glBindTexture(3553, lastTexture[0]);
/* 291 */     GL32.glBindBuffer(34962, lastArrayBuffer[0]);
/* 292 */     GL32.glBindVertexArray(lastVertexArray[0]);
/*     */   }
/*     */   private void createShaders() {
/*     */     CharSequence vertShaderSource, fragShaderSource;
/* 296 */     int glslVersionValue = parseGlslVersionString();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 302 */     if (glslVersionValue < 130) {
/* 303 */       vertShaderSource = getVertexShaderGlsl120();
/* 304 */       fragShaderSource = getFragmentShaderGlsl120();
/* 305 */     } else if (glslVersionValue == 300) {
/* 306 */       vertShaderSource = getVertexShaderGlsl300es();
/* 307 */       fragShaderSource = getFragmentShaderGlsl300es();
/* 308 */     } else if (glslVersionValue >= 410) {
/* 309 */       vertShaderSource = getVertexShaderGlsl410Core();
/* 310 */       fragShaderSource = getFragmentShaderGlsl410Core();
/*     */     } else {
/* 312 */       vertShaderSource = getVertexShaderGlsl130();
/* 313 */       fragShaderSource = getFragmentShaderGlsl130();
/*     */     } 
/*     */     
/* 316 */     this.gVertHandle = createAndCompileShader(35633, vertShaderSource);
/* 317 */     this.gFragHandle = createAndCompileShader(35632, fragShaderSource);
/*     */     
/* 319 */     this.gShaderHandle = GL32.glCreateProgram();
/* 320 */     GL32.glAttachShader(this.gShaderHandle, this.gVertHandle);
/* 321 */     GL32.glAttachShader(this.gShaderHandle, this.gFragHandle);
/* 322 */     GL32.glLinkProgram(this.gShaderHandle);
/*     */     
/* 324 */     if (GL32.glGetProgrami(this.gShaderHandle, 35714) == 0) {
/* 325 */       throw new IllegalStateException("Failed to link shader program:\n" + GL32.glGetProgramInfoLog(this.gShaderHandle));
/*     */     }
/*     */   }
/*     */   
/*     */   private int parseGlslVersionString() {
/* 330 */     Pattern p = Pattern.compile("\\d+");
/* 331 */     Matcher m = p.matcher(this.glslVersion);
/*     */     
/* 333 */     if (m.find()) {
/* 334 */       return Integer.parseInt(m.group());
/*     */     }
/* 336 */     throw new IllegalArgumentException("Invalid GLSL version string: " + this.glslVersion);
/*     */   }
/*     */ 
/*     */   
/*     */   private void backupGlState() {
/* 341 */     GL32.glGetIntegerv(34016, this.lastActiveTexture);
/* 342 */     GL32.glActiveTexture(33984);
/* 343 */     GL32.glGetIntegerv(35725, this.lastProgram);
/* 344 */     GL32.glGetIntegerv(32873, this.lastTexture);
/* 345 */     GL32.glGetIntegerv(34964, this.lastArrayBuffer);
/* 346 */     GL32.glGetIntegerv(34229, this.lastVertexArrayObject);
/* 347 */     GL32.glGetIntegerv(36006, this.lastFramebuffer);
/* 348 */     GL32.glGetIntegerv(2978, this.lastViewport);
/* 349 */     GL32.glGetIntegerv(3088, this.lastScissorBox);
/* 350 */     GL32.glGetIntegerv(32969, this.lastBlendSrcRgb);
/* 351 */     GL32.glGetIntegerv(32968, this.lastBlendDstRgb);
/* 352 */     GL32.glGetIntegerv(32971, this.lastBlendSrcAlpha);
/* 353 */     GL32.glGetIntegerv(32970, this.lastBlendDstAlpha);
/* 354 */     GL32.glGetIntegerv(32777, this.lastBlendEquationRgb);
/* 355 */     GL32.glGetIntegerv(34877, this.lastBlendEquationAlpha);
/* 356 */     this.lastEnableBlend = GL32.glIsEnabled(3042);
/* 357 */     this.lastEnableCullFace = GL32.glIsEnabled(2884);
/* 358 */     this.lastEnableDepthTest = GL32.glIsEnabled(2929);
/* 359 */     this.lastEnableStencilTest = GL32.glIsEnabled(2960);
/* 360 */     this.lastEnableScissorTest = GL32.glIsEnabled(3089);
/*     */   }
/*     */   
/*     */   private void restoreModifiedGlState() {
/* 364 */     GL32.glUseProgram(this.lastProgram[0]);
/* 365 */     GL32.glBindTexture(3553, this.lastTexture[0]);
/* 366 */     GL32.glActiveTexture(this.lastActiveTexture[0]);
/* 367 */     GL32.glBindVertexArray(this.lastVertexArrayObject[0]);
/* 368 */     GL32.glBindFramebuffer(36160, this.lastFramebuffer[0]);
/* 369 */     GL32.glBindBuffer(34962, this.lastArrayBuffer[0]);
/* 370 */     GL32.glBlendEquationSeparate(this.lastBlendEquationRgb[0], this.lastBlendEquationAlpha[0]);
/* 371 */     GL32.glBlendFuncSeparate(this.lastBlendSrcRgb[0], this.lastBlendDstRgb[0], this.lastBlendSrcAlpha[0], this.lastBlendDstAlpha[0]);
/*     */     
/* 373 */     if (this.lastEnableBlend) { GL32.glEnable(3042); } else { GL32.glDisable(3042); }
/* 374 */      if (this.lastEnableCullFace) { GL32.glEnable(2884); } else { GL32.glDisable(2884); }
/* 375 */      if (this.lastEnableDepthTest) { GL32.glEnable(2929); } else { GL32.glDisable(2929); }
/* 376 */      if (this.lastEnableStencilTest) { GL32.glEnable(2960); } else { GL32.glDisable(2960); }
/* 377 */      if (this.lastEnableScissorTest) { GL32.glEnable(3089); } else { GL32.glDisable(3089); }
/*     */     
/* 379 */     GL32.glViewport(this.lastViewport[0], this.lastViewport[1], this.lastViewport[2], this.lastViewport[3]);
/* 380 */     GL32.glScissor(this.lastScissorBox[0], this.lastScissorBox[1], this.lastScissorBox[2], this.lastScissorBox[3]);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private void bind(int fbWidth, int fbHeight) {
/* 387 */     this.gVertexArrayObjectHandle = GL32.glGenVertexArrays();
/*     */ 
/*     */     
/* 390 */     GL32.glEnable(3042);
/* 391 */     GL32.glBlendEquation(32774);
/* 392 */     GL32.glBlendFuncSeparate(770, 771, 1, 771);
/* 393 */     GL32.glDisable(2884);
/* 394 */     GL32.glDisable(2929);
/* 395 */     GL32.glDisable(2960);
/* 396 */     GL32.glEnable(3089);
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 401 */     GL32.glViewport(0, 0, fbWidth, fbHeight);
/* 402 */     float left = this.displayPos.x;
/* 403 */     float right = this.displayPos.x + this.displaySize.x;
/* 404 */     float top = this.displayPos.y;
/* 405 */     float bottom = this.displayPos.y + this.displaySize.y;
/*     */ 
/*     */     
/* 408 */     this.orthoProjMatrix[0] = 2.0F / (right - left);
/* 409 */     this.orthoProjMatrix[5] = 2.0F / (top - bottom);
/* 410 */     this.orthoProjMatrix[10] = -1.0F;
/* 411 */     this.orthoProjMatrix[12] = (right + left) / (left - right);
/* 412 */     this.orthoProjMatrix[13] = (top + bottom) / (bottom - top);
/* 413 */     this.orthoProjMatrix[15] = 1.0F;
/*     */ 
/*     */     
/* 416 */     GL32.glUseProgram(this.gShaderHandle);
/* 417 */     GL32.glUniform1i(this.gAttribLocationTex, 0);
/* 418 */     GL32.glUniformMatrix4fv(this.gAttribLocationProjMtx, false, this.orthoProjMatrix);
/*     */     
/* 420 */     GL32.glBindVertexArray(this.gVertexArrayObjectHandle);
/* 421 */     GL32.glBindFramebuffer(36160, 0);
/*     */ 
/*     */     
/* 424 */     GL32.glBindBuffer(34962, this.gVboHandle);
/* 425 */     GL32.glBindBuffer(34963, this.gElementsHandle);
/* 426 */     GL32.glEnableVertexAttribArray(this.gAttribLocationVtxPos);
/* 427 */     GL32.glEnableVertexAttribArray(this.gAttribLocationVtxUV);
/* 428 */     GL32.glEnableVertexAttribArray(this.gAttribLocationVtxColor);
/* 429 */     GL32.glVertexAttribPointer(this.gAttribLocationVtxPos, 2, 5126, false, 20, 0L);
/* 430 */     GL32.glVertexAttribPointer(this.gAttribLocationVtxUV, 2, 5126, false, 20, 8L);
/* 431 */     GL32.glVertexAttribPointer(this.gAttribLocationVtxColor, 4, 5121, true, 20, 16L);
/*     */   }
/*     */ 
/*     */   
/*     */   private void unbind() {
/* 436 */     GL32.glDeleteVertexArrays(this.gVertexArrayObjectHandle);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private void initPlatformInterface() {
/* 446 */     ImGui.getPlatformIO().setRendererRenderWindow(new ImPlatformFuncViewport()
/*     */         {
/*     */           public void accept(ImGuiViewport vp) {
/* 449 */             if (!vp.hasFlags(256)) {
/* 450 */               GL32.glClearColor(0.0F, 0.0F, 0.0F, 0.0F);
/* 451 */               GL32.glClear(16384);
/*     */             } 
/* 453 */             CustomImGuiImplGl3.this.renderDrawData(vp.getDrawData());
/*     */           }
/*     */         });
/*     */   }
/*     */   
/*     */   private void shutdownPlatformInterface() {
/* 459 */     ImGui.destroyPlatformWindows();
/*     */   }
/*     */   
/*     */   private int createAndCompileShader(int type, CharSequence source) {
/* 463 */     int id = GL32.glCreateShader(type);
/*     */     
/* 465 */     GL32.glShaderSource(id, source);
/* 466 */     GL32.glCompileShader(id);
/*     */     
/* 468 */     if (GL32.glGetShaderi(id, 35713) == 0) {
/* 469 */       throw new IllegalStateException("Failed to compile shader:\n" + GL32.glGetShaderInfoLog(id));
/*     */     }
/*     */     
/* 472 */     return id;
/*     */   }
/*     */   
/*     */   private String getVertexShaderGlsl120() {
/* 476 */     return this.glslVersion + "\nuniform mat4 ProjMtx;\nattribute vec2 Position;\nattribute vec2 UV;\nattribute vec4 Color;\nvarying vec2 Frag_UV;\nvarying vec4 Frag_Color;\nvoid main()\n{\n    Frag_UV = UV;\n    Frag_Color = Color;\n    gl_Position = ProjMtx * vec4(Position.xy,0,1);\n}\n";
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
/*     */ 
/*     */ 
/*     */   
/*     */   private String getVertexShaderGlsl130() {
/* 492 */     return this.glslVersion + "\nuniform mat4 ProjMtx;\nin vec2 Position;\nin vec2 UV;\nin vec4 Color;\nout vec2 Frag_UV;\nout vec4 Frag_Color;\nvoid main()\n{\n    Frag_UV = UV;\n    Frag_Color = Color;\n    gl_Position = ProjMtx * vec4(Position.xy,0,1);\n}\n";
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
/*     */ 
/*     */ 
/*     */   
/*     */   private String getVertexShaderGlsl300es() {
/* 508 */     return this.glslVersion + "\nprecision highp float;\nlayout (location = 0) in vec2 Position;\nlayout (location = 1) in vec2 UV;\nlayout (location = 2) in vec4 Color;\nuniform mat4 ProjMtx;\nout vec2 Frag_UV;\nout vec4 Frag_Color;\nvoid main()\n{\n    Frag_UV = UV;\n    Frag_Color = Color;\n    gl_Position = ProjMtx * vec4(Position.xy,0,1);\n}\n";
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
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private String getVertexShaderGlsl410Core() {
/* 525 */     return this.glslVersion + "\nlayout (location = 0) in vec2 Position;\nlayout (location = 1) in vec2 UV;\nlayout (location = 2) in vec4 Color;\nuniform mat4 ProjMtx;\nout vec2 Frag_UV;\nout vec4 Frag_Color;\nvoid main()\n{\n    Frag_UV = UV;\n    Frag_Color = Color;\n    gl_Position = ProjMtx * vec4(Position.xy,0,1);\n}\n";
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
/*     */ 
/*     */ 
/*     */   
/*     */   private String getFragmentShaderGlsl120() {
/* 541 */     return this.glslVersion + "\n#ifdef GL_ES\n    precision mediump float;\n#endif\nuniform sampler2D Texture;\nvarying vec2 Frag_UV;\nvarying vec4 Frag_Color;\nvoid main()\n{\n    gl_FragColor = Frag_Color * texture2D(Texture, Frag_UV.st);\n}\n";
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
/*     */   
/*     */   private String getFragmentShaderGlsl130() {
/* 555 */     return this.glslVersion + "\nuniform sampler2D Texture;\nin vec2 Frag_UV;\nin vec4 Frag_Color;\nout vec4 Out_Color;\nvoid main()\n{\n    Out_Color = Frag_Color * texture(Texture, Frag_UV.st);\n}\n";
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
/*     */   private String getFragmentShaderGlsl300es() {
/* 567 */     return this.glslVersion + "\nprecision mediump float;\nuniform sampler2D Texture;\nin vec2 Frag_UV;\nin vec4 Frag_Color;\nlayout (location = 0) out vec4 Out_Color;\nvoid main()\n{\n    Out_Color = Frag_Color * texture(Texture, Frag_UV.st);\n}\n";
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
/*     */   private String getFragmentShaderGlsl410Core() {
/* 580 */     return this.glslVersion + "\nin vec2 Frag_UV;\nin vec4 Frag_Color;\nuniform sampler2D Texture;\nlayout (location = 0) out vec4 Out_Color;\nvoid main()\n{\n    Out_Color = Frag_Color * texture(Texture, Frag_UV.st);\n}\n";
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\editor\CustomImGuiImplGl3.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */