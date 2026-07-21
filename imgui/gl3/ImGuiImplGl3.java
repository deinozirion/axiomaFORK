/*     */ package imgui.gl3;
/*     */ 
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public final class ImGuiImplGl3
/*     */ {
/*  36 */   private int glVersion = 0;
/*  37 */   private String glslVersion = "";
/*  38 */   private int gFontTexture = 0;
/*  39 */   private int gShaderHandle = 0;
/*  40 */   private int gVertHandle = 0;
/*  41 */   private int gFragHandle = 0;
/*  42 */   private int gAttribLocationTex = 0;
/*  43 */   private int gAttribLocationProjMtx = 0;
/*  44 */   private int gAttribLocationVtxPos = 0;
/*  45 */   private int gAttribLocationVtxUV = 0;
/*  46 */   private int gAttribLocationVtxColor = 0;
/*  47 */   private int gVboHandle = 0;
/*  48 */   private int gElementsHandle = 0;
/*  49 */   private int gVertexArrayObjectHandle = 0;
/*     */ 
/*     */   
/*  52 */   private final ImVec2 displaySize = new ImVec2();
/*  53 */   private final ImVec2 framebufferScale = new ImVec2();
/*  54 */   private final ImVec2 displayPos = new ImVec2();
/*  55 */   private final ImVec4 clipRect = new ImVec4();
/*  56 */   private final float[] orthoProjMatrix = new float[16];
/*     */ 
/*     */   
/*  59 */   private final int[] lastActiveTexture = new int[1];
/*  60 */   private final int[] lastProgram = new int[1];
/*  61 */   private final int[] lastTexture = new int[1];
/*  62 */   private final int[] lastArrayBuffer = new int[1];
/*  63 */   private final int[] lastVertexArrayObject = new int[1];
/*  64 */   private final int[] lastViewport = new int[4];
/*  65 */   private final int[] lastScissorBox = new int[4];
/*  66 */   private final int[] lastBlendSrcRgb = new int[1];
/*  67 */   private final int[] lastBlendDstRgb = new int[1];
/*  68 */   private final int[] lastBlendSrcAlpha = new int[1];
/*  69 */   private final int[] lastBlendDstAlpha = new int[1];
/*  70 */   private final int[] lastBlendEquationRgb = new int[1];
/*  71 */   private final int[] lastBlendEquationAlpha = new int[1];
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
/*  86 */     init(null);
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
/* 118 */     readGlVersion();
/* 119 */     setupBackendCapabilitiesFlags();
/*     */     
/* 121 */     if (glslVersion == null) {
/* 122 */       this.glslVersion = "#version 130";
/*     */     } else {
/* 124 */       this.glslVersion = glslVersion;
/*     */     } 
/*     */     
/* 127 */     createDeviceObjects();
/*     */     
/* 129 */     if (ImGui.getIO().hasConfigFlags(1024)) {
/* 130 */       initPlatformInterface();
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void renderDrawData(ImDrawData drawData) {
/* 140 */     if (drawData.getCmdListsCount() <= 0) {
/*     */       return;
/*     */     }
/*     */ 
/*     */     
/* 145 */     drawData.getDisplaySize(this.displaySize);
/* 146 */     drawData.getDisplayPos(this.displayPos);
/* 147 */     drawData.getFramebufferScale(this.framebufferScale);
/*     */     
/* 149 */     float clipOffX = this.displayPos.x;
/* 150 */     float clipOffY = this.displayPos.y;
/* 151 */     float clipScaleX = this.framebufferScale.x;
/* 152 */     float clipScaleY = this.framebufferScale.y;
/*     */ 
/*     */     
/* 155 */     int fbWidth = (int)(this.displaySize.x * this.framebufferScale.x);
/* 156 */     int fbHeight = (int)(this.displaySize.y * this.framebufferScale.y);
/*     */     
/* 158 */     if (fbWidth <= 0 || fbHeight <= 0) {
/*     */       return;
/*     */     }
/*     */     
/* 162 */     backupGlState();
/* 163 */     bind(fbWidth, fbHeight);
/*     */ 
/*     */     
/* 166 */     for (int cmdListIdx = 0; cmdListIdx < drawData.getCmdListsCount(); cmdListIdx++) {
/*     */       
/* 168 */       GL32.glBufferData(34962, drawData.getCmdListVtxBufferData(cmdListIdx), 35040);
/* 169 */       GL32.glBufferData(34963, drawData.getCmdListIdxBufferData(cmdListIdx), 35040);
/*     */       
/* 171 */       for (int cmdBufferIdx = 0; cmdBufferIdx < drawData.getCmdListCmdBufferSize(cmdListIdx); cmdBufferIdx++) {
/* 172 */         drawData.getCmdListCmdBufferClipRect(cmdListIdx, cmdBufferIdx, this.clipRect);
/*     */         
/* 174 */         float clipMinX = (this.clipRect.x - clipOffX) * clipScaleX;
/* 175 */         float clipMinY = (this.clipRect.y - clipOffY) * clipScaleY;
/* 176 */         float clipMaxX = (this.clipRect.z - clipOffX) * clipScaleX;
/* 177 */         float clipMaxY = (this.clipRect.w - clipOffY) * clipScaleY;
/*     */         
/* 179 */         if (clipMaxX > clipMinX && clipMaxY > clipMinY) {
/*     */ 
/*     */ 
/*     */ 
/*     */           
/* 184 */           GL32.glScissor((int)clipMinX, (int)(fbHeight - clipMaxY), (int)(clipMaxX - clipMinX), (int)(clipMaxY - clipMinY));
/*     */ 
/*     */           
/* 187 */           int textureId = drawData.getCmdListCmdBufferTextureId(cmdListIdx, cmdBufferIdx);
/* 188 */           int elemCount = drawData.getCmdListCmdBufferElemCount(cmdListIdx, cmdBufferIdx);
/* 189 */           int idxBufferOffset = drawData.getCmdListCmdBufferIdxOffset(cmdListIdx, cmdBufferIdx);
/* 190 */           int vtxBufferOffset = drawData.getCmdListCmdBufferVtxOffset(cmdListIdx, cmdBufferIdx);
/* 191 */           int indices = idxBufferOffset * 2;
/*     */           
/* 193 */           GL32.glBindTexture(3553, textureId);
/*     */           
/* 195 */           if (this.glVersion >= 320) {
/* 196 */             GL32.glDrawElementsBaseVertex(4, elemCount, 5123, indices, vtxBufferOffset);
/*     */           } else {
/* 198 */             GL32.glDrawElements(4, elemCount, 5123, indices);
/*     */           } 
/*     */         } 
/*     */       } 
/*     */     } 
/* 203 */     unbind();
/* 204 */     restoreModifiedGlState();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void dispose() {
/* 211 */     GL32.glDeleteBuffers(this.gVboHandle);
/* 212 */     GL32.glDeleteBuffers(this.gElementsHandle);
/* 213 */     GL32.glDetachShader(this.gShaderHandle, this.gVertHandle);
/* 214 */     GL32.glDetachShader(this.gShaderHandle, this.gFragHandle);
/* 215 */     GL32.glDeleteProgram(this.gShaderHandle);
/* 216 */     GL32.glDeleteTextures(this.gFontTexture);
/* 217 */     shutdownPlatformInterface();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void updateFontsTexture() {
/* 224 */     GL32.glDeleteTextures(this.gFontTexture);
/*     */     
/* 226 */     ImFontAtlas fontAtlas = ImGui.getIO().getFonts();
/* 227 */     ImInt width = new ImInt();
/* 228 */     ImInt height = new ImInt();
/* 229 */     ByteBuffer buffer = fontAtlas.getTexDataAsRGBA32(width, height);
/*     */     
/* 231 */     this.gFontTexture = GL32.glGenTextures();
/*     */     
/* 233 */     GL32.glBindTexture(3553, this.gFontTexture);
/* 234 */     GL32.glTexParameteri(3553, 10241, 9729);
/* 235 */     GL32.glTexParameteri(3553, 10240, 9729);
/*     */     
/* 237 */     GL32.glTexImage2D(3553, 0, 6408, width.get(), height.get(), 0, 6408, 5121, buffer);
/*     */     
/* 239 */     fontAtlas.setTexID(this.gFontTexture);
/*     */   }
/*     */   
/*     */   private void readGlVersion() {
/* 243 */     int[] major = new int[1];
/* 244 */     int[] minor = new int[1];
/* 245 */     GL32.glGetIntegerv(33307, major);
/* 246 */     GL32.glGetIntegerv(33308, minor);
/* 247 */     this.glVersion = major[0] * 100 + minor[0] * 10;
/*     */   }
/*     */   
/*     */   private void setupBackendCapabilitiesFlags() {
/* 251 */     ImGuiIO io = ImGui.getIO();
/* 252 */     io.setBackendRendererName("imgui_java_impl_opengl3");
/*     */ 
/*     */     
/* 255 */     if (this.glVersion >= 320) {
/* 256 */       io.addBackendFlags(8);
/*     */     }
/*     */ 
/*     */     
/* 260 */     io.addBackendFlags(4096);
/*     */   }
/*     */ 
/*     */   
/*     */   private void createDeviceObjects() {
/* 265 */     int[] lastTexture = new int[1];
/* 266 */     int[] lastArrayBuffer = new int[1];
/* 267 */     int[] lastVertexArray = new int[1];
/* 268 */     GL32.glGetIntegerv(32873, lastTexture);
/* 269 */     GL32.glGetIntegerv(34964, lastArrayBuffer);
/* 270 */     GL32.glGetIntegerv(34229, lastVertexArray);
/*     */     
/* 272 */     createShaders();
/*     */     
/* 274 */     this.gAttribLocationTex = GL32.glGetUniformLocation(this.gShaderHandle, "Texture");
/* 275 */     this.gAttribLocationProjMtx = GL32.glGetUniformLocation(this.gShaderHandle, "ProjMtx");
/* 276 */     this.gAttribLocationVtxPos = GL32.glGetAttribLocation(this.gShaderHandle, "Position");
/* 277 */     this.gAttribLocationVtxUV = GL32.glGetAttribLocation(this.gShaderHandle, "UV");
/* 278 */     this.gAttribLocationVtxColor = GL32.glGetAttribLocation(this.gShaderHandle, "Color");
/*     */ 
/*     */     
/* 281 */     this.gVboHandle = GL32.glGenBuffers();
/* 282 */     this.gElementsHandle = GL32.glGenBuffers();
/*     */     
/* 284 */     updateFontsTexture();
/*     */ 
/*     */     
/* 287 */     GL32.glBindTexture(3553, lastTexture[0]);
/* 288 */     GL32.glBindBuffer(34962, lastArrayBuffer[0]);
/* 289 */     GL32.glBindVertexArray(lastVertexArray[0]);
/*     */   }
/*     */   private void createShaders() {
/*     */     CharSequence vertShaderSource, fragShaderSource;
/* 293 */     int glslVersionValue = parseGlslVersionString();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 299 */     if (glslVersionValue < 130) {
/* 300 */       vertShaderSource = getVertexShaderGlsl120();
/* 301 */       fragShaderSource = getFragmentShaderGlsl120();
/* 302 */     } else if (glslVersionValue == 300) {
/* 303 */       vertShaderSource = getVertexShaderGlsl300es();
/* 304 */       fragShaderSource = getFragmentShaderGlsl300es();
/* 305 */     } else if (glslVersionValue >= 410) {
/* 306 */       vertShaderSource = getVertexShaderGlsl410Core();
/* 307 */       fragShaderSource = getFragmentShaderGlsl410Core();
/*     */     } else {
/* 309 */       vertShaderSource = getVertexShaderGlsl130();
/* 310 */       fragShaderSource = getFragmentShaderGlsl130();
/*     */     } 
/*     */     
/* 313 */     this.gVertHandle = createAndCompileShader(35633, vertShaderSource);
/* 314 */     this.gFragHandle = createAndCompileShader(35632, fragShaderSource);
/*     */     
/* 316 */     this.gShaderHandle = GL32.glCreateProgram();
/* 317 */     GL32.glAttachShader(this.gShaderHandle, this.gVertHandle);
/* 318 */     GL32.glAttachShader(this.gShaderHandle, this.gFragHandle);
/* 319 */     GL32.glLinkProgram(this.gShaderHandle);
/*     */     
/* 321 */     if (GL32.glGetProgrami(this.gShaderHandle, 35714) == 0) {
/* 322 */       throw new IllegalStateException("Failed to link shader program:\n" + GL32.glGetProgramInfoLog(this.gShaderHandle));
/*     */     }
/*     */   }
/*     */   
/*     */   private int parseGlslVersionString() {
/* 327 */     Pattern p = Pattern.compile("\\d+");
/* 328 */     Matcher m = p.matcher(this.glslVersion);
/*     */     
/* 330 */     if (m.find()) {
/* 331 */       return Integer.parseInt(m.group());
/*     */     }
/* 333 */     throw new IllegalArgumentException("Invalid GLSL version string: " + this.glslVersion);
/*     */   }
/*     */ 
/*     */   
/*     */   private void backupGlState() {
/* 338 */     GL32.glGetIntegerv(34016, this.lastActiveTexture);
/* 339 */     GL32.glActiveTexture(33984);
/* 340 */     GL32.glGetIntegerv(35725, this.lastProgram);
/* 341 */     GL32.glGetIntegerv(32873, this.lastTexture);
/* 342 */     GL32.glGetIntegerv(34964, this.lastArrayBuffer);
/* 343 */     GL32.glGetIntegerv(34229, this.lastVertexArrayObject);
/* 344 */     GL32.glGetIntegerv(2978, this.lastViewport);
/* 345 */     GL32.glGetIntegerv(3088, this.lastScissorBox);
/* 346 */     GL32.glGetIntegerv(32969, this.lastBlendSrcRgb);
/* 347 */     GL32.glGetIntegerv(32968, this.lastBlendDstRgb);
/* 348 */     GL32.glGetIntegerv(32971, this.lastBlendSrcAlpha);
/* 349 */     GL32.glGetIntegerv(32970, this.lastBlendDstAlpha);
/* 350 */     GL32.glGetIntegerv(32777, this.lastBlendEquationRgb);
/* 351 */     GL32.glGetIntegerv(34877, this.lastBlendEquationAlpha);
/* 352 */     this.lastEnableBlend = GL32.glIsEnabled(3042);
/* 353 */     this.lastEnableCullFace = GL32.glIsEnabled(2884);
/* 354 */     this.lastEnableDepthTest = GL32.glIsEnabled(2929);
/* 355 */     this.lastEnableStencilTest = GL32.glIsEnabled(2960);
/* 356 */     this.lastEnableScissorTest = GL32.glIsEnabled(3089);
/*     */   }
/*     */   
/*     */   private void restoreModifiedGlState() {
/* 360 */     GL32.glUseProgram(this.lastProgram[0]);
/* 361 */     GL32.glBindTexture(3553, this.lastTexture[0]);
/* 362 */     GL32.glActiveTexture(this.lastActiveTexture[0]);
/* 363 */     GL32.glBindVertexArray(this.lastVertexArrayObject[0]);
/* 364 */     GL32.glBindBuffer(34962, this.lastArrayBuffer[0]);
/* 365 */     GL32.glBlendEquationSeparate(this.lastBlendEquationRgb[0], this.lastBlendEquationAlpha[0]);
/* 366 */     GL32.glBlendFuncSeparate(this.lastBlendSrcRgb[0], this.lastBlendDstRgb[0], this.lastBlendSrcAlpha[0], this.lastBlendDstAlpha[0]);
/*     */     
/* 368 */     if (this.lastEnableBlend) { GL32.glEnable(3042); } else { GL32.glDisable(3042); }
/* 369 */      if (this.lastEnableCullFace) { GL32.glEnable(2884); } else { GL32.glDisable(2884); }
/* 370 */      if (this.lastEnableDepthTest) { GL32.glEnable(2929); } else { GL32.glDisable(2929); }
/* 371 */      if (this.lastEnableStencilTest) { GL32.glEnable(2960); } else { GL32.glDisable(2960); }
/* 372 */      if (this.lastEnableScissorTest) { GL32.glEnable(3089); } else { GL32.glDisable(3089); }
/*     */     
/* 374 */     GL32.glViewport(this.lastViewport[0], this.lastViewport[1], this.lastViewport[2], this.lastViewport[3]);
/* 375 */     GL32.glScissor(this.lastScissorBox[0], this.lastScissorBox[1], this.lastScissorBox[2], this.lastScissorBox[3]);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private void bind(int fbWidth, int fbHeight) {
/* 382 */     this.gVertexArrayObjectHandle = GL32.glGenVertexArrays();
/*     */ 
/*     */     
/* 385 */     GL32.glEnable(3042);
/* 386 */     GL32.glBlendEquation(32774);
/* 387 */     GL32.glBlendFuncSeparate(770, 771, 1, 771);
/* 388 */     GL32.glDisable(2884);
/* 389 */     GL32.glDisable(2929);
/* 390 */     GL32.glDisable(2960);
/* 391 */     GL32.glEnable(3089);
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 396 */     GL32.glViewport(0, 0, fbWidth, fbHeight);
/* 397 */     float left = this.displayPos.x;
/* 398 */     float right = this.displayPos.x + this.displaySize.x;
/* 399 */     float top = this.displayPos.y;
/* 400 */     float bottom = this.displayPos.y + this.displaySize.y;
/*     */ 
/*     */     
/* 403 */     this.orthoProjMatrix[0] = 2.0F / (right - left);
/* 404 */     this.orthoProjMatrix[5] = 2.0F / (top - bottom);
/* 405 */     this.orthoProjMatrix[10] = -1.0F;
/* 406 */     this.orthoProjMatrix[12] = (right + left) / (left - right);
/* 407 */     this.orthoProjMatrix[13] = (top + bottom) / (bottom - top);
/* 408 */     this.orthoProjMatrix[15] = 1.0F;
/*     */ 
/*     */     
/* 411 */     GL32.glUseProgram(this.gShaderHandle);
/* 412 */     GL32.glUniform1i(this.gAttribLocationTex, 0);
/* 413 */     GL32.glUniformMatrix4fv(this.gAttribLocationProjMtx, false, this.orthoProjMatrix);
/*     */     
/* 415 */     GL32.glBindVertexArray(this.gVertexArrayObjectHandle);
/*     */ 
/*     */     
/* 418 */     GL32.glBindBuffer(34962, this.gVboHandle);
/* 419 */     GL32.glBindBuffer(34963, this.gElementsHandle);
/* 420 */     GL32.glEnableVertexAttribArray(this.gAttribLocationVtxPos);
/* 421 */     GL32.glEnableVertexAttribArray(this.gAttribLocationVtxUV);
/* 422 */     GL32.glEnableVertexAttribArray(this.gAttribLocationVtxColor);
/* 423 */     GL32.glVertexAttribPointer(this.gAttribLocationVtxPos, 2, 5126, false, 20, 0L);
/* 424 */     GL32.glVertexAttribPointer(this.gAttribLocationVtxUV, 2, 5126, false, 20, 8L);
/* 425 */     GL32.glVertexAttribPointer(this.gAttribLocationVtxColor, 4, 5121, true, 20, 16L);
/*     */   }
/*     */ 
/*     */   
/*     */   private void unbind() {
/* 430 */     GL32.glDeleteVertexArrays(this.gVertexArrayObjectHandle);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private void initPlatformInterface() {
/* 440 */     ImGui.getPlatformIO().setRendererRenderWindow(new ImPlatformFuncViewport()
/*     */         {
/*     */           public void accept(ImGuiViewport vp) {
/* 443 */             if (!vp.hasFlags(256)) {
/* 444 */               GL32.glClearColor(0.0F, 0.0F, 0.0F, 0.0F);
/* 445 */               GL32.glClear(16384);
/*     */             } 
/* 447 */             ImGuiImplGl3.this.renderDrawData(vp.getDrawData());
/*     */           }
/*     */         });
/*     */   }
/*     */   
/*     */   private void shutdownPlatformInterface() {
/* 453 */     ImGui.destroyPlatformWindows();
/*     */   }
/*     */   
/*     */   private int createAndCompileShader(int type, CharSequence source) {
/* 457 */     int id = GL32.glCreateShader(type);
/*     */     
/* 459 */     GL32.glShaderSource(id, source);
/* 460 */     GL32.glCompileShader(id);
/*     */     
/* 462 */     if (GL32.glGetShaderi(id, 35713) == 0) {
/* 463 */       throw new IllegalStateException("Failed to compile shader:\n" + GL32.glGetShaderInfoLog(id));
/*     */     }
/*     */     
/* 466 */     return id;
/*     */   }
/*     */   
/*     */   private String getVertexShaderGlsl120() {
/* 470 */     return this.glslVersion + "\nuniform mat4 ProjMtx;\nattribute vec2 Position;\nattribute vec2 UV;\nattribute vec4 Color;\nvarying vec2 Frag_UV;\nvarying vec4 Frag_Color;\nvoid main()\n{\n    Frag_UV = UV;\n    Frag_Color = Color;\n    gl_Position = ProjMtx * vec4(Position.xy,0,1);\n}\n";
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
/* 486 */     return this.glslVersion + "\nuniform mat4 ProjMtx;\nin vec2 Position;\nin vec2 UV;\nin vec4 Color;\nout vec2 Frag_UV;\nout vec4 Frag_Color;\nvoid main()\n{\n    Frag_UV = UV;\n    Frag_Color = Color;\n    gl_Position = ProjMtx * vec4(Position.xy,0,1);\n}\n";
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
/* 502 */     return this.glslVersion + "\nprecision highp float;\nlayout (location = 0) in vec2 Position;\nlayout (location = 1) in vec2 UV;\nlayout (location = 2) in vec4 Color;\nuniform mat4 ProjMtx;\nout vec2 Frag_UV;\nout vec4 Frag_Color;\nvoid main()\n{\n    Frag_UV = UV;\n    Frag_Color = Color;\n    gl_Position = ProjMtx * vec4(Position.xy,0,1);\n}\n";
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
/* 519 */     return this.glslVersion + "\nlayout (location = 0) in vec2 Position;\nlayout (location = 1) in vec2 UV;\nlayout (location = 2) in vec4 Color;\nuniform mat4 ProjMtx;\nout vec2 Frag_UV;\nout vec4 Frag_Color;\nvoid main()\n{\n    Frag_UV = UV;\n    Frag_Color = Color;\n    gl_Position = ProjMtx * vec4(Position.xy,0,1);\n}\n";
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
/* 535 */     return this.glslVersion + "\n#ifdef GL_ES\n    precision mediump float;\n#endif\nuniform sampler2D Texture;\nvarying vec2 Frag_UV;\nvarying vec4 Frag_Color;\nvoid main()\n{\n    gl_FragColor = Frag_Color * texture2D(Texture, Frag_UV.st);\n}\n";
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
/* 549 */     return this.glslVersion + "\nuniform sampler2D Texture;\nin vec2 Frag_UV;\nin vec4 Frag_Color;\nout vec4 Out_Color;\nvoid main()\n{\n    Out_Color = Frag_Color * texture(Texture, Frag_UV.st);\n}\n";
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
/* 561 */     return this.glslVersion + "\nprecision mediump float;\nuniform sampler2D Texture;\nin vec2 Frag_UV;\nin vec4 Frag_Color;\nlayout (location = 0) out vec4 Out_Color;\nvoid main()\n{\n    Out_Color = Frag_Color * texture(Texture, Frag_UV.st);\n}\n";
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
/* 574 */     return this.glslVersion + "\nin vec2 Frag_UV;\nin vec4 Frag_Color;\nuniform sampler2D Texture;\nlayout (location = 0) out vec4 Out_Color;\nvoid main()\n{\n    Out_Color = Frag_Color * texture(Texture, Frag_UV.st);\n}\n";
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\imgui\gl3\ImGuiImplGl3.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */