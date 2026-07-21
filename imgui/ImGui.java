/*      */ package imgui;
/*      */ 
/*      */ import imgui.assertion.ImAssertCallback;
/*      */ import imgui.callback.ImGuiInputTextCallback;
/*      */ import imgui.internal.ImGuiContext;
/*      */ import imgui.type.ImBoolean;
/*      */ import imgui.type.ImDouble;
/*      */ import imgui.type.ImFloat;
/*      */ import imgui.type.ImInt;
/*      */ import imgui.type.ImLong;
/*      */ import imgui.type.ImShort;
/*      */ import imgui.type.ImString;
/*      */ import java.io.IOException;
/*      */ import java.io.InputStream;
/*      */ import java.io.UncheckedIOException;
/*      */ import java.lang.ref.WeakReference;
/*      */ import java.nio.file.AccessDeniedException;
/*      */ import java.nio.file.CopyOption;
/*      */ import java.nio.file.Files;
/*      */ import java.nio.file.Path;
/*      */ import java.nio.file.Paths;
/*      */ import java.nio.file.StandardCopyOption;
/*      */ import java.nio.file.attribute.FileAttribute;
/*      */ import java.util.Optional;
/*      */ import java.util.Properties;
/*      */ 
/*      */ 
/*      */ public class ImGui
/*      */ {
/*      */   private static final String LIB_PATH_PROP = "imgui.library.path";
/*      */   private static final String LIB_NAME_PROP = "imgui.library.name";
/*      */   private static final String LIB_NAME_BASE = "imgui-java";
/*   33 */   private static final boolean is64Bit = (System.getProperty("os.arch").contains("64") || System.getProperty("os.arch").startsWith("armv8"));
/*   34 */   private static final boolean isARM = (System.getProperty("os.arch").equals("arm") || System.getProperty("os.arch").startsWith("aarch64"));
/*      */   
/*   36 */   private static final String LIB_TMP_DIR_PREFIX = "imgui-java-natives_" + System.currentTimeMillis();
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
/*      */   static {
/*   54 */     String libPath = System.getProperty("imgui.library.path");
/*   55 */     String genLibName = "imgui-java";
/*      */     
/*   57 */     if (isARM) {
/*   58 */       genLibName = genLibName + "arm";
/*      */     }
/*   60 */     if (is64Bit) {
/*   61 */       genLibName = genLibName + "64";
/*      */     }
/*      */     
/*   64 */     String libName = System.getProperty("imgui.library.name", genLibName);
/*   65 */     String fullLibName = resolveFullLibName();
/*      */     
/*   67 */     if (libPath != null) {
/*   68 */       System.load(Paths.get(libPath, new String[0]).resolve(fullLibName).toAbsolutePath().toString());
/*      */     } else {
/*      */       try {
/*   71 */         System.loadLibrary(libName);
/*   72 */       } catch (Exception|Error e) {
/*   73 */         String extractedLibAbsPath = tryLoadFromClasspath(fullLibName);
/*   74 */         if (extractedLibAbsPath != null) {
/*   75 */           System.load(extractedLibAbsPath);
/*      */         } else {
/*   77 */           throw e;
/*      */         } 
/*      */       } 
/*      */     } 
/*      */   }
/*   82 */   private static final ImGuiContext IMGUI_CONTEXT = new ImGuiContext(0L);
/*   83 */   private static final ImGuiIO IMGUI_IO = new ImGuiIO(0L);
/*   84 */   private static final ImDrawList WINDOW_DRAW_LIST = new ImDrawList(0L);
/*   85 */   private static final ImDrawList BACKGROUND_DRAW_LIST = new ImDrawList(0L);
/*   86 */   private static final ImDrawList FOREGROUND_DRAW_LIST = new ImDrawList(0L);
/*   87 */   private static final ImGuiStorage IMGUI_STORAGE = new ImGuiStorage(0L);
/*   88 */   private static final ImGuiViewport WINDOW_VIEWPORT = new ImGuiViewport(0L);
/*   89 */   private static final ImGuiViewport FIND_VIEWPORT = new ImGuiViewport(0L);
/*      */   
/*   91 */   private static final ImDrawData DRAW_DATA = new ImDrawData(0L);
/*   92 */   private static final ImFont FONT = new ImFont(0L);
/*   93 */   private static final ImGuiStyle STYLE = new ImGuiStyle(0L);
/*   94 */   private static final ImGuiViewport MAIN_VIEWPORT = new ImGuiViewport(0L);
/*   95 */   private static final ImGuiPlatformIO PLATFORM_IO = new ImGuiPlatformIO(0L);
/*      */   static {
/*   97 */     nInitJni();
/*   98 */     ImFontAtlas.nInit();
/*   99 */     ImGuiPlatformIO.init();
/*  100 */     nInitInputTextData();
/*  101 */     setAssertCallback(new ImAssertCallback()
/*      */         {
/*      */           public void imAssertCallback(String assertion, int line, String file) {
/*  104 */             System.err.println("Dear ImGui Assertion Failed: " + assertion);
/*  105 */             System.err.println("Assertion Located At: " + file + ":" + line);
/*  106 */             Thread.dumpStack();
/*      */           }
/*      */         });
/*      */   }
/*      */   private static String resolveFullLibName() {
/*      */     String libPrefix, libSuffix;
/*  112 */     boolean isWin = System.getProperty("os.name").toLowerCase().contains("win");
/*  113 */     boolean isMac = System.getProperty("os.name").toLowerCase().contains("mac");
/*      */ 
/*      */ 
/*      */     
/*  117 */     if (isWin) {
/*  118 */       libPrefix = "";
/*  119 */       libSuffix = ".dll";
/*  120 */     } else if (isMac) {
/*  121 */       libPrefix = "lib";
/*  122 */       libSuffix = ".dylib";
/*      */     } else {
/*  124 */       libPrefix = "lib";
/*  125 */       libSuffix = ".so";
/*      */     } 
/*      */     
/*  128 */     String genLibName = "imgui-java";
/*      */     
/*  130 */     if (isARM) {
/*  131 */       genLibName = genLibName + "arm";
/*      */     }
/*  133 */     if (is64Bit) {
/*  134 */       genLibName = genLibName + "64";
/*      */     }
/*      */ 
/*      */     
/*  138 */     return System.getProperty("imgui.library.name", libPrefix + genLibName + libSuffix);
/*      */   }
/*      */ 
/*      */   
/*      */   private static String tryLoadFromClasspath(String fullLibName) {
/*  143 */     try (InputStream is = ImGui.class.getClassLoader().getResourceAsStream("io/imgui/java/native-bin/" + fullLibName)) {
/*  144 */       if (is == null) {
/*  145 */         return null;
/*      */       }
/*      */       
/*  148 */       String version = getVersionString().orElse("undefined");
/*  149 */       Path tmpDir = Paths.get(System.getProperty("java.io.tmpdir"), new String[0]).resolve(LIB_TMP_DIR_PREFIX).resolve(version);
/*  150 */       if (!Files.exists(tmpDir, new java.nio.file.LinkOption[0])) {
/*  151 */         Files.createDirectories(tmpDir, (FileAttribute<?>[])new FileAttribute[0]);
/*      */       }
/*      */       
/*  154 */       Path libBin = tmpDir.resolve(fullLibName);
/*      */       try {
/*  156 */         Files.copy(is, libBin, new CopyOption[] { StandardCopyOption.REPLACE_EXISTING });
/*  157 */       } catch (AccessDeniedException e) {
/*  158 */         if (!Files.exists(libBin, new java.nio.file.LinkOption[0])) {
/*  159 */           throw e;
/*      */         }
/*      */       } 
/*      */       
/*  163 */       return libBin.toAbsolutePath().toString();
/*  164 */     } catch (IOException e) {
/*  165 */       throw new UncheckedIOException(e);
/*      */     } 
/*      */   }
/*      */   
/*      */   private static Optional<String> getVersionString() {
/*  170 */     Properties properties = new Properties();
/*  171 */     try (InputStream is = ImGui.class.getResourceAsStream("/imgui/imgui-java.properties")) {
/*  172 */       if (is != null) {
/*  173 */         properties.load(is);
/*  174 */         return Optional.of(properties.get("imgui.java.version").toString());
/*      */       } 
/*  176 */     } catch (IOException e) {
/*  177 */       throw new UncheckedIOException(e);
/*      */     } 
/*  179 */     return Optional.empty();
/*      */   }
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
/*      */   public static void init() {}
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
/*      */   public static ImGuiContext createContext() {
/*  210 */     IMGUI_CONTEXT.ptr = nCreateContext();
/*  211 */     return IMGUI_CONTEXT;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static ImGuiContext createContext(ImFontAtlas sharedFontAtlas) {
/*  219 */     IMGUI_CONTEXT.ptr = nCreateContext(sharedFontAtlas.ptr);
/*  220 */     return IMGUI_CONTEXT;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void destroyContext(ImGuiContext ctx) {
/*  232 */     nDestroyContext(ctx.ptr);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static ImGuiContext getCurrentContext() {
/*  240 */     IMGUI_CONTEXT.ptr = nGetCurrentContext();
/*  241 */     return IMGUI_CONTEXT;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void setCurrentContext(ImGuiContext ctx) {
/*  249 */     nSetCurrentContext(ctx.ptr);
/*      */   }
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
/*      */   public static ImGuiIO getIO() {
/*  273 */     IMGUI_IO.ptr = nGetIO();
/*  274 */     return IMGUI_IO;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static ImGuiStyle getStyle() {
/*  285 */     STYLE.ptr = nGetStyle();
/*  286 */     return STYLE;
/*      */   }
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
/*      */   public static ImDrawData getDrawData() {
/*  319 */     DRAW_DATA.ptr = nGetDrawData();
/*  320 */     return DRAW_DATA;
/*      */   }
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
/*      */   public static void showDemoWindow(ImBoolean pOpen) {
/*  337 */     nShowDemoWindow(pOpen.getData());
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void showMetricsWindow(ImBoolean pOpen) {
/*  348 */     nShowMetricsWindow(pOpen.getData());
/*      */   }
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
/*      */   public static void showStackToolWindow(ImBoolean pOpen) {
/*  366 */     nShowMetricsWindow(pOpen.getData());
/*      */   }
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
/*      */   public static void showAboutWindow(ImBoolean pOpen) {
/*  388 */     nShowAboutWindow(pOpen.getData());
/*      */   }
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
/*      */   public static void showStyleEditor(ImGuiStyle ref) {
/*  404 */     nShowStyleEditor(ref.ptr);
/*      */   }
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
/*      */   public static void styleColorsDark(ImGuiStyle style) {
/*  449 */     nStyleColorsDark(style.ptr);
/*      */   }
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
/*      */   public static void styleColorsLight(ImGuiStyle style) {
/*  464 */     nStyleColorsLight(style.ptr);
/*      */   }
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
/*      */   public static void styleColorsClassic(ImGuiStyle style) {
/*  479 */     nStyleColorsClassic(style.ptr);
/*      */   }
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
/*      */   public static boolean begin(String title, ImBoolean pOpen) {
/*  505 */     return nBegin(title, pOpen.getData(), 0);
/*      */   }
/*      */   
/*      */   public static boolean begin(String title, int imGuiWindowFlags) {
/*  509 */     return nBegin(title, imGuiWindowFlags);
/*      */   }
/*      */   
/*      */   public static boolean begin(String title, ImBoolean pOpen, int imGuiWindowFlags) {
/*  513 */     return nBegin(title, pOpen.getData(), imGuiWindowFlags);
/*      */   }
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
/*      */ 
/*      */   
/*      */   public static ImDrawList getWindowDrawList() {
/*  616 */     WINDOW_DRAW_LIST.ptr = nGetWindowDrawList();
/*  617 */     return WINDOW_DRAW_LIST;
/*      */   }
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
/*      */   public static ImVec2 getWindowPos() {
/*  635 */     ImVec2 value = new ImVec2();
/*  636 */     getWindowPos(value);
/*  637 */     return value;
/*      */   }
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
/*      */   public static ImVec2 getWindowSize() {
/*  665 */     ImVec2 value = new ImVec2();
/*  666 */     getWindowSize(value);
/*  667 */     return value;
/*      */   }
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
/*      */   public static ImGuiViewport getWindowViewport() {
/*  709 */     WINDOW_VIEWPORT.ptr = nGetWindowViewport();
/*  710 */     return WINDOW_VIEWPORT;
/*      */   }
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
/*      */   public static ImVec2 getContentRegionAvail() {
/*  929 */     ImVec2 value = new ImVec2();
/*  930 */     getContentRegionAvail(value);
/*  931 */     return value;
/*      */   }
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
/*      */   public static ImVec2 getContentRegionMax() {
/*  959 */     ImVec2 value = new ImVec2();
/*  960 */     getContentRegionMax(value);
/*  961 */     return value;
/*      */   }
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
/*      */   public static ImVec2 getWindowContentRegionMin() {
/*  989 */     ImVec2 value = new ImVec2();
/*  990 */     getWindowContentRegionMin(value);
/*  991 */     return value;
/*      */   }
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
/*      */   public static ImVec2 getWindowContentRegionMax() {
/* 1016 */     ImVec2 value = new ImVec2();
/* 1017 */     getWindowContentRegionMax(value);
/* 1018 */     return value;
/*      */   }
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
/*      */   public static void pushFont(ImFont font) {
/* 1140 */     nPushFont(font.ptr);
/*      */   }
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
/*      */   public static ImFont getFont() {
/* 1280 */     FONT.ptr = nGetFont();
/* 1281 */     return FONT;
/*      */   }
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
/*      */   public static ImVec2 getFontTexUvWhitePixel() {
/* 1299 */     ImVec2 value = new ImVec2();
/* 1300 */     getFontTexUvWhitePixel(value);
/* 1301 */     return value;
/*      */   }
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
/*      */   public ImVec4 getStyleColorVec4(int imGuiStyleVar) {
/* 1360 */     ImVec4 value = new ImVec4();
/* 1361 */     getStyleColorVec4(imGuiStyleVar, value);
/* 1362 */     return value;
/*      */   }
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
/*      */   public static ImVec2 getCursorPos() {
/* 1481 */     ImVec2 value = new ImVec2();
/* 1482 */     getCursorPos(value);
/* 1483 */     return value;
/*      */   }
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
/*      */   public static ImVec2 getCursorStartPos() {
/* 1532 */     ImVec2 value = new ImVec2();
/* 1533 */     getCursorStartPos(value);
/* 1534 */     return value;
/*      */   }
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
/*      */   public static ImVec2 getCursorScreenPos() {
/* 1564 */     ImVec2 value = new ImVec2();
/* 1565 */     getCursorScreenPos(value);
/* 1566 */     return value;
/*      */   }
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
/*      */   public static boolean checkbox(String label, ImBoolean active) {
/* 1886 */     return nCheckbox(label, active.getData());
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static boolean checkboxFlags(String label, ImInt v, int flagsValue) {
/* 1894 */     return nCheckboxFlags(label, v.getData(), flagsValue);
/*      */   }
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
/*      */   public static boolean radioButton(String label, ImInt v, int vButton) {
/* 1912 */     return nRadioButton(label, v.getData(), vButton);
/*      */   }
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
/*      */   public static boolean combo(String label, ImInt currentItem, String[] items) {
/* 1958 */     return nCombo(label, currentItem.getData(), items, items.length, -1);
/*      */   }
/*      */   
/*      */   public static boolean combo(String label, ImInt currentItem, String[] items, int popupMaxHeightInItems) {
/* 1962 */     return nCombo(label, currentItem.getData(), items, items.length, popupMaxHeightInItems);
/*      */   }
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
/*      */   public static boolean combo(String label, ImInt currentItem, String itemsSeparatedByZeros) {
/* 1988 */     return nCombo(label, currentItem.getData(), itemsSeparatedByZeros, -1);
/*      */   }
/*      */   
/*      */   public static boolean combo(String label, ImInt currentItem, String itemsSeparatedByZeros, int popupMaxHeightInItems) {
/* 1992 */     return nCombo(label, currentItem.getData(), itemsSeparatedByZeros, popupMaxHeightInItems);
/*      */   }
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
/*      */   public static boolean dragScalar(String label, int dataType, ImInt pData, float vSpeed) {
/* 2252 */     return nDragScalar(label, dataType, pData.getData(), vSpeed);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static boolean dragScalar(String label, int dataType, ImInt pData, float vSpeed, int pMin) {
/* 2260 */     return nDragScalar(label, dataType, pData.getData(), vSpeed, pMin);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static boolean dragScalar(String label, int dataType, ImInt pData, float vSpeed, int pMin, int pMax) {
/* 2268 */     return nDragScalar(label, dataType, pData.getData(), vSpeed, pMin, pMax);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static boolean dragScalar(String label, int dataType, ImInt pData, float vSpeed, int pMin, int pMax, String format) {
/* 2276 */     return nDragScalar(label, dataType, pData.getData(), vSpeed, pMin, pMax, format, 0);
/*      */   }
/*      */   
/*      */   public static boolean dragScalar(String label, int dataType, ImInt pData, float vSpeed, int pMin, int pMax, String format, int imGuiSliderFlags) {
/* 2280 */     return nDragScalar(label, dataType, pData.getData(), vSpeed, pMin, pMax, format, imGuiSliderFlags);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static boolean dragScalar(String label, int dataType, ImFloat pData, float vSpeed) {
/* 2288 */     return nDragScalar(label, dataType, pData.getData(), vSpeed);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static boolean dragScalar(String label, int dataType, ImFloat pData, float vSpeed, float pMin) {
/* 2296 */     return nDragScalar(label, dataType, pData.getData(), vSpeed, pMin);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static boolean dragScalar(String label, int dataType, ImFloat pData, float vSpeed, float pMin, float pMax) {
/* 2304 */     return nDragScalar(label, dataType, pData.getData(), vSpeed, pMin, pMax);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static boolean dragScalar(String label, int dataType, ImFloat pData, float vSpeed, float pMin, float pMax, String format) {
/* 2312 */     return nDragScalar(label, dataType, pData.getData(), vSpeed, pMin, pMax, format, 0);
/*      */   }
/*      */   
/*      */   public static boolean dragScalar(String label, int dataType, ImFloat pData, float vSpeed, float pMin, float pMax, String format, int imGuiSliderFlags) {
/* 2316 */     return nDragScalar(label, dataType, pData.getData(), vSpeed, pMin, pMax, format, imGuiSliderFlags);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static boolean dragScalar(String label, int dataType, ImDouble pData, float vSpeed) {
/* 2324 */     return nDragScalar(label, dataType, pData.getData(), vSpeed);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static boolean dragScalar(String label, int dataType, ImDouble pData, float vSpeed, double pMin) {
/* 2332 */     return nDragScalar(label, dataType, pData.getData(), vSpeed, pMin);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static boolean dragScalar(String label, int dataType, ImDouble pData, float vSpeed, double pMin, double pMax) {
/* 2340 */     return nDragScalar(label, dataType, pData.getData(), vSpeed, pMin, pMax);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static boolean dragScalar(String label, int dataType, ImDouble pData, float vSpeed, double pMin, double pMax, String format) {
/* 2348 */     return nDragScalar(label, dataType, pData.getData(), vSpeed, pMin, pMax, format, 0);
/*      */   }
/*      */   
/*      */   public static boolean dragScalar(String label, int dataType, ImDouble pData, float vSpeed, double pMin, double pMax, String format, int imGuiSliderFlags) {
/* 2352 */     return nDragScalar(label, dataType, pData.getData(), vSpeed, pMin, pMax, format, imGuiSliderFlags);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static boolean dragScalar(String label, int dataType, ImLong pData, float vSpeed) {
/* 2360 */     return nDragScalar(label, dataType, pData.getData(), vSpeed);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static boolean dragScalar(String label, int dataType, ImLong pData, float vSpeed, long pMin) {
/* 2368 */     return nDragScalar(label, dataType, pData.getData(), vSpeed, pMin);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static boolean dragScalar(String label, int dataType, ImLong pData, float vSpeed, long pMin, long pMax) {
/* 2376 */     return nDragScalar(label, dataType, pData.getData(), vSpeed, pMin, pMax);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static boolean dragScalar(String label, int dataType, ImLong pData, float vSpeed, long pMin, long pMax, String format) {
/* 2384 */     return nDragScalar(label, dataType, pData.getData(), vSpeed, pMin, pMax, format, 0);
/*      */   }
/*      */   
/*      */   public static boolean dragScalar(String label, int dataType, ImLong pData, float vSpeed, long pMin, long pMax, String format, int imGuiSliderFlags) {
/* 2388 */     return nDragScalar(label, dataType, pData.getData(), vSpeed, pMin, pMax, format, imGuiSliderFlags);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static boolean dragScalar(String label, int dataType, ImShort pData, float vSpeed) {
/* 2396 */     return nDragScalar(label, dataType, pData.getData(), vSpeed);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static boolean dragScalar(String label, int dataType, ImShort pData, float vSpeed, short pMin) {
/* 2404 */     return nDragScalar(label, dataType, pData.getData(), vSpeed, pMin);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static boolean dragScalar(String label, int dataType, ImShort pData, float vSpeed, short pMin, short pMax) {
/* 2412 */     return nDragScalar(label, dataType, pData.getData(), vSpeed, pMin, pMax);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static boolean dragScalar(String label, int dataType, ImShort pData, float vSpeed, short pMin, short pMax, String format) {
/* 2420 */     return nDragScalar(label, dataType, pData.getData(), vSpeed, pMin, pMax, format, 0);
/*      */   }
/*      */   
/*      */   public static boolean dragScalar(String label, int dataType, ImShort pData, float vSpeed, short pMin, short pMax, String format, int imGuiSliderFlags) {
/* 2424 */     return nDragScalar(label, dataType, pData.getData(), vSpeed, pMin, pMax, format, imGuiSliderFlags);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static boolean dragScalarN(String label, int dataType, ImInt pData, int components, float vSpeed) {
/* 2432 */     return nDragScalarN(label, dataType, pData.getData(), components, vSpeed);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static boolean dragScalarN(String label, int dataType, ImInt pData, int components, float vSpeed, int pMin) {
/* 2440 */     return nDragScalarN(label, dataType, pData.getData(), components, vSpeed, pMin);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static boolean dragScalarN(String label, int dataType, ImInt pData, int components, float vSpeed, int pMin, int pMax) {
/* 2448 */     return nDragScalarN(label, dataType, pData.getData(), components, vSpeed, pMin, pMax);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static boolean dragScalarN(String label, int dataType, ImInt pData, int components, float vSpeed, int pMin, int pMax, String format) {
/* 2456 */     return nDragScalarN(label, dataType, pData.getData(), components, vSpeed, pMin, pMax, format, 0);
/*      */   }
/*      */   
/*      */   public static boolean dragScalarN(String label, int dataType, ImInt pData, int components, float vSpeed, int pMin, int pMax, String format, int imGuiSliderFlags) {
/* 2460 */     return nDragScalarN(label, dataType, pData.getData(), components, vSpeed, pMin, pMax, format, imGuiSliderFlags);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static boolean dragScalarN(String label, int dataType, ImFloat pData, int components, float vSpeed) {
/* 2468 */     return nDragScalarN(label, dataType, pData.getData(), components, vSpeed);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static boolean dragScalarN(String label, int dataType, ImFloat pData, int components, float vSpeed, float pMin) {
/* 2476 */     return nDragScalarN(label, dataType, pData.getData(), components, vSpeed, pMin);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static boolean dragScalarN(String label, int dataType, ImFloat pData, int components, float vSpeed, float pMin, float pMax) {
/* 2484 */     return nDragScalarN(label, dataType, pData.getData(), components, vSpeed, pMin, pMax);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static boolean dragScalarN(String label, int dataType, ImFloat pData, int components, float vSpeed, float pMin, float pMax, String format) {
/* 2492 */     return nDragScalarN(label, dataType, pData.getData(), components, vSpeed, pMin, pMax, format, 0);
/*      */   }
/*      */   
/*      */   public static boolean dragScalarN(String label, int dataType, ImFloat pData, int components, float vSpeed, float pMin, float pMax, String format, int imGuiSliderFlags) {
/* 2496 */     return nDragScalarN(label, dataType, pData.getData(), components, vSpeed, pMin, pMax, format, imGuiSliderFlags);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static boolean dragScalarN(String label, int dataType, ImDouble pData, int components, float vSpeed) {
/* 2504 */     return nDragScalarN(label, dataType, pData.getData(), components, vSpeed);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static boolean dragScalarN(String label, int dataType, ImDouble pData, int components, float vSpeed, double pMin) {
/* 2512 */     return nDragScalarN(label, dataType, pData.getData(), components, vSpeed, pMin);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static boolean dragScalarN(String label, int dataType, ImDouble pData, int components, float vSpeed, double pMin, double pMax) {
/* 2520 */     return nDragScalarN(label, dataType, pData.getData(), components, vSpeed, pMin, pMax);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static boolean dragScalarN(String label, int dataType, ImDouble pData, int components, float vSpeed, double pMin, double pMax, String format) {
/* 2528 */     return nDragScalarN(label, dataType, pData.getData(), components, vSpeed, pMin, pMax, format, 0);
/*      */   }
/*      */   
/*      */   public static boolean dragScalarN(String label, int dataType, ImDouble pData, int components, float vSpeed, double pMin, double pMax, String format, int imGuiSliderFlags) {
/* 2532 */     return nDragScalarN(label, dataType, pData.getData(), components, vSpeed, pMin, pMax, format, imGuiSliderFlags);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static boolean dragScalarN(String label, int dataType, ImLong pData, int components, float vSpeed) {
/* 2540 */     return nDragScalarN(label, dataType, pData.getData(), components, vSpeed);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static boolean dragScalarN(String label, int dataType, ImLong pData, int components, float vSpeed, long pMin) {
/* 2548 */     return nDragScalarN(label, dataType, pData.getData(), components, vSpeed, pMin);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static boolean dragScalarN(String label, int dataType, ImLong pData, int components, float vSpeed, long pMin, long pMax) {
/* 2556 */     return nDragScalarN(label, dataType, pData.getData(), components, vSpeed, pMin, pMax);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static boolean dragScalarN(String label, int dataType, ImLong pData, int components, float vSpeed, long pMin, long pMax, String format) {
/* 2564 */     return nDragScalarN(label, dataType, pData.getData(), components, vSpeed, pMin, pMax, format, 0);
/*      */   }
/*      */   
/*      */   public static boolean dragScalarN(String label, int dataType, ImLong pData, int components, float vSpeed, long pMin, long pMax, String format, int imGuiSliderFlags) {
/* 2568 */     return nDragScalarN(label, dataType, pData.getData(), components, vSpeed, pMin, pMax, format, imGuiSliderFlags);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static boolean dragScalarN(String label, int dataType, ImShort pData, int components, float vSpeed) {
/* 2576 */     return nDragScalarN(label, dataType, pData.getData(), components, vSpeed);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static boolean dragScalarN(String label, int dataType, ImShort pData, int components, float vSpeed, short pMin) {
/* 2584 */     return nDragScalarN(label, dataType, pData.getData(), components, vSpeed, pMin);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static boolean dragScalarN(String label, int dataType, ImShort pData, int components, float vSpeed, short pMin, short pMax) {
/* 2592 */     return nDragScalarN(label, dataType, pData.getData(), components, vSpeed, pMin, pMax);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static boolean dragScalarN(String label, int dataType, ImShort pData, int components, float vSpeed, short pMin, short pMax, String format) {
/* 2600 */     return nDragScalarN(label, dataType, pData.getData(), components, vSpeed, pMin, pMax, format, 0);
/*      */   }
/*      */   
/*      */   public static boolean dragScalarN(String label, int dataType, ImShort pData, int components, float vSpeed, short pMin, short pMax, String format, int imGuiSliderFlags) {
/* 2604 */     return nDragScalarN(label, dataType, pData.getData(), components, vSpeed, pMin, pMax, format, imGuiSliderFlags);
/*      */   }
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
/*      */   public static boolean sliderScalar(String label, int dataType, ImInt v, int vMin, int vMax) {
/* 2718 */     return nSliderScalar(label, dataType, v.getData(), vMin, vMax);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static boolean sliderScalar(String label, int dataType, ImInt v, int vMin, int vMax, String format) {
/* 2726 */     return nSliderScalar(label, dataType, v.getData(), vMin, vMax, format, 0);
/*      */   }
/*      */   
/*      */   public static boolean sliderScalar(String label, int dataType, ImInt v, int vMin, int vMax, String format, int imGuiSliderFlags) {
/* 2730 */     return nSliderScalar(label, dataType, v.getData(), vMin, vMax, format, imGuiSliderFlags);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static boolean sliderScalar(String label, int dataType, ImFloat v, float vMin, float vMax) {
/* 2738 */     return nSliderScalar(label, dataType, v.getData(), vMin, vMax);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static boolean sliderScalar(String label, int dataType, ImFloat v, float vMin, float vMax, String format) {
/* 2746 */     return nSliderScalar(label, dataType, v.getData(), vMin, vMax, format, 0);
/*      */   }
/*      */   
/*      */   public static boolean sliderScalar(String label, int dataType, ImFloat v, float vMin, float vMax, String format, int imGuiSliderFlags) {
/* 2750 */     return nSliderScalar(label, dataType, v.getData(), vMin, vMax, format, imGuiSliderFlags);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static boolean sliderScalar(String label, int dataType, ImLong v, long vMin, long vMax) {
/* 2758 */     return nSliderScalar(label, dataType, v.getData(), vMin, vMax);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static boolean sliderScalar(String label, int dataType, ImLong v, long vMin, long vMax, String format) {
/* 2766 */     return nSliderScalar(label, dataType, v.getData(), vMin, vMax, format, 0);
/*      */   }
/*      */   
/*      */   public static boolean sliderScalar(String label, int dataType, ImLong v, long vMin, long vMax, String format, int imGuiSliderFlags) {
/* 2770 */     return nSliderScalar(label, dataType, v.getData(), vMin, vMax, format, imGuiSliderFlags);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static boolean sliderScalar(String label, int dataType, ImDouble v, double vMin, double vMax) {
/* 2778 */     return nSliderScalar(label, dataType, v.getData(), vMin, vMax);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static boolean sliderScalar(String label, int dataType, ImDouble v, double vMin, double vMax, String format) {
/* 2786 */     return nSliderScalar(label, dataType, v.getData(), vMin, vMax, format, 0);
/*      */   }
/*      */   
/*      */   public static boolean sliderScalar(String label, int dataType, ImDouble v, double vMin, double vMax, String format, int imGuiSliderFlags) {
/* 2790 */     return nSliderScalar(label, dataType, v.getData(), vMin, vMax, format, imGuiSliderFlags);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static boolean sliderScalar(String label, int dataType, ImShort v, short vMin, short vMax) {
/* 2798 */     return nSliderScalar(label, dataType, v.getData(), vMin, vMax);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static boolean sliderScalar(String label, int dataType, ImShort v, short vMin, short vMax, String format) {
/* 2806 */     return nSliderScalar(label, dataType, v.getData(), vMin, vMax, format, 0);
/*      */   }
/*      */   
/*      */   public static boolean sliderScalar(String label, int dataType, ImShort v, short vMin, short vMax, String format, int imGuiSliderFlags) {
/* 2810 */     return nSliderScalar(label, dataType, v.getData(), vMin, vMax, format, imGuiSliderFlags);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static boolean sliderScalarN(String label, int dataType, int components, ImInt v, int vMin, int vMax) {
/* 2818 */     return nSliderScalarN(label, dataType, components, v.getData(), vMin, vMax);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static boolean sliderScalarN(String label, int dataType, int components, ImInt v, int vMin, int vMax, String format) {
/* 2826 */     return nSliderScalarN(label, dataType, components, v.getData(), vMin, vMax, format, 0);
/*      */   }
/*      */   
/*      */   public static boolean sliderScalarN(String label, int dataType, int components, ImInt v, int vMin, int vMax, String format, int imGuiSliderFlags) {
/* 2830 */     return nSliderScalarN(label, dataType, components, v.getData(), vMin, vMax, format, imGuiSliderFlags);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static boolean sliderScalarN(String label, int dataType, int components, ImFloat v, float vMin, float vMax) {
/* 2838 */     return nSliderScalarN(label, dataType, components, v.getData(), vMin, vMax);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static boolean sliderScalarN(String label, int dataType, int components, ImFloat v, float vMin, float vMax, String format) {
/* 2846 */     return nSliderScalarN(label, dataType, components, v.getData(), vMin, vMax, format, 0);
/*      */   }
/*      */   
/*      */   public static boolean sliderScalarN(String label, int dataType, int components, ImFloat v, float vMin, float vMax, String format, int imGuiSliderFlags) {
/* 2850 */     return nSliderScalarN(label, dataType, components, v.getData(), vMin, vMax, format, imGuiSliderFlags);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static boolean sliderScalarN(String label, int dataType, int components, ImLong v, long vMin, long vMax) {
/* 2858 */     return nSliderScalarN(label, dataType, components, v.getData(), vMin, vMax);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static boolean sliderScalarN(String label, int dataType, int components, ImLong v, long vMin, long vMax, String format) {
/* 2866 */     return nSliderScalarN(label, dataType, components, v.getData(), vMin, vMax, format, 0);
/*      */   }
/*      */   
/*      */   public static boolean sliderScalarN(String label, int dataType, int components, ImLong v, long vMin, long vMax, String format, int imGuiSliderFlags) {
/* 2870 */     return nSliderScalarN(label, dataType, components, v.getData(), vMin, vMax, format, imGuiSliderFlags);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static boolean sliderScalarN(String label, int dataType, int components, ImDouble v, double vMin, double vMax) {
/* 2878 */     return nSliderScalarN(label, dataType, components, v.getData(), vMin, vMax);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static boolean sliderScalarN(String label, int dataType, int components, ImDouble v, double vMin, double vMax, String format) {
/* 2886 */     return nSliderScalarN(label, dataType, components, v.getData(), vMin, vMax, format, 0);
/*      */   }
/*      */   
/*      */   public static boolean sliderScalarN(String label, int dataType, int components, ImDouble v, double vMin, double vMax, String format, int imGuiSliderFlags) {
/* 2890 */     return nSliderScalarN(label, dataType, components, v.getData(), vMin, vMax, format, imGuiSliderFlags);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static boolean sliderScalarN(String label, int dataType, int components, ImShort v, short vMin, short vMax) {
/* 2898 */     return nSliderScalarN(label, dataType, components, v.getData(), vMin, vMax);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static boolean sliderScalarN(String label, int dataType, int components, ImShort v, short vMin, short vMax, String format) {
/* 2906 */     return nSliderScalarN(label, dataType, components, v.getData(), vMin, vMax, format, 0);
/*      */   }
/*      */   
/*      */   public static boolean sliderScalarN(String label, int dataType, int components, ImShort v, short vMin, short vMax, String format, int imGuiSliderFlags) {
/* 2910 */     return nSliderScalarN(label, dataType, components, v.getData(), vMin, vMax, format, imGuiSliderFlags);
/*      */   }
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
/*      */   public static boolean vSliderScalar(String label, float sizeX, float sizeY, int dataType, ImInt v, int vMin, int vMax) {
/* 2938 */     return nVSliderScalar(label, sizeX, sizeY, dataType, v.getData(), vMin, vMax);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static boolean vSliderScalar(String label, float sizeX, float sizeY, int dataType, ImInt v, int vMin, int vMax, String format) {
/* 2946 */     return nVSliderScalar(label, sizeX, sizeY, dataType, v.getData(), vMin, vMax, format, 0);
/*      */   }
/*      */   
/*      */   public static boolean vSliderScalar(String label, float sizeX, float sizeY, int dataType, ImInt v, int vMin, int vMax, String format, int imGuiSliderFlags) {
/* 2950 */     return nVSliderScalar(label, sizeX, sizeY, dataType, v.getData(), vMin, vMax, format, imGuiSliderFlags);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static boolean vSliderScalar(String label, float sizeX, float sizeY, int dataType, ImFloat v, float vMin, float vMax) {
/* 2958 */     return nVSliderScalar(label, sizeX, sizeY, dataType, v.getData(), vMin, vMax);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static boolean vSliderScalar(String label, float sizeX, float sizeY, int dataType, ImFloat v, float vMin, float vMax, String format) {
/* 2966 */     return nVSliderScalar(label, sizeX, sizeY, dataType, v.getData(), vMin, vMax, format, 0);
/*      */   }
/*      */   
/*      */   public static boolean vSliderScalar(String label, float sizeX, float sizeY, int dataType, ImFloat v, float vMin, float vMax, String format, int imGuiSliderFlags) {
/* 2970 */     return nVSliderScalar(label, sizeX, sizeY, dataType, v.getData(), vMin, vMax, format, imGuiSliderFlags);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static boolean vSliderScalar(String label, float sizeX, float sizeY, int dataType, ImLong v, long vMin, long vMax) {
/* 2978 */     return nVSliderScalar(label, sizeX, sizeY, dataType, v.getData(), vMin, vMax);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static boolean vSliderScalar(String label, float sizeX, float sizeY, int dataType, ImLong v, long vMin, long vMax, String format) {
/* 2986 */     return nVSliderScalar(label, sizeX, sizeY, dataType, v.getData(), vMin, vMax, format, 0);
/*      */   }
/*      */   
/*      */   public static boolean vSliderScalar(String label, float sizeX, float sizeY, int dataType, ImLong v, long vMin, long vMax, String format, int imGuiSliderFlags) {
/* 2990 */     return nVSliderScalar(label, sizeX, sizeY, dataType, v.getData(), vMin, vMax, format, imGuiSliderFlags);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static boolean vSliderScalar(String label, float sizeX, float sizeY, int dataType, ImDouble v, double vMin, double vMax) {
/* 2998 */     return nVSliderScalar(label, sizeX, sizeY, dataType, v.getData(), vMin, vMax);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static boolean vSliderScalar(String label, float sizeX, float sizeY, int dataType, ImDouble v, double vMin, double vMax, String format) {
/* 3006 */     return nVSliderScalar(label, sizeX, sizeY, dataType, v.getData(), vMin, vMax, format, 0);
/*      */   }
/*      */   
/*      */   public static boolean vSliderScalar(String label, float sizeX, float sizeY, int dataType, ImDouble v, double vMin, double vMax, String format, int imGuiSliderFlags) {
/* 3010 */     return nVSliderScalar(label, sizeX, sizeY, dataType, v.getData(), vMin, vMax, format, imGuiSliderFlags);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static boolean vSliderScalar(String label, float sizeX, float sizeY, int dataType, ImShort v, short vMin, short vMax) {
/* 3018 */     return nVSliderScalar(label, sizeX, sizeY, dataType, v.getData(), vMin, vMax);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static boolean vSliderScalar(String label, float sizeX, float sizeY, int dataType, ImShort v, short vMin, short vMax, String format) {
/* 3026 */     return nVSliderScalar(label, sizeX, sizeY, dataType, v.getData(), vMin, vMax, format, 0);
/*      */   }
/*      */   
/*      */   public static boolean vSliderScalar(String label, float sizeX, float sizeY, int dataType, ImShort v, short vMin, short vMax, String format, int imGuiSliderFlags) {
/* 3030 */     return nVSliderScalar(label, sizeX, sizeY, dataType, v.getData(), vMin, vMax, format, imGuiSliderFlags);
/*      */   }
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
/*      */   public static boolean inputText(String label, ImString text) {
/* 3114 */     return preInputText(false, label, null, text);
/*      */   }
/*      */   
/*      */   public static boolean inputText(String label, ImString text, int imGuiInputTextFlags) {
/* 3118 */     return preInputText(false, label, null, text, 0.0F, 0.0F, imGuiInputTextFlags);
/*      */   }
/*      */   
/*      */   public static boolean inputText(String label, ImString text, int imGuiInputTextFlags, ImGuiInputTextCallback callback) {
/* 3122 */     return preInputText(false, label, null, text, 0.0F, 0.0F, imGuiInputTextFlags, callback);
/*      */   }
/*      */   
/*      */   public static boolean inputTextMultiline(String label, ImString text) {
/* 3126 */     return preInputText(true, label, null, text);
/*      */   }
/*      */   
/*      */   public static boolean inputTextMultiline(String label, ImString text, float width, float height) {
/* 3130 */     return preInputText(true, label, null, text, width, height);
/*      */   }
/*      */   
/*      */   public static boolean inputTextMultiline(String label, ImString text, int imGuiInputTextFlags) {
/* 3134 */     return preInputText(true, label, null, text, 0.0F, 0.0F, imGuiInputTextFlags);
/*      */   }
/*      */   
/*      */   public static boolean inputTextMultiline(String label, ImString text, int imGuiInputTextFlags, ImGuiInputTextCallback callback) {
/* 3138 */     return preInputText(true, label, null, text, 0.0F, 0.0F, imGuiInputTextFlags, callback);
/*      */   }
/*      */   
/*      */   public static boolean inputTextMultiline(String label, ImString text, float width, float height, int imGuiInputTextFlags) {
/* 3142 */     return preInputText(true, label, null, text, width, height, imGuiInputTextFlags);
/*      */   }
/*      */   
/*      */   public static boolean inputTextMultiline(String label, ImString text, float width, float height, int imGuiInputTextFlags, ImGuiInputTextCallback callback) {
/* 3146 */     return preInputText(true, label, null, text, width, height, imGuiInputTextFlags, callback);
/*      */   }
/*      */   
/*      */   public static boolean inputTextWithHint(String label, String hint, ImString text) {
/* 3150 */     return preInputText(false, label, hint, text);
/*      */   }
/*      */   
/*      */   public static boolean inputTextWithHint(String label, String hint, ImString text, int imGuiInputTextFlags) {
/* 3154 */     return preInputText(false, label, hint, text, 0.0F, 0.0F, imGuiInputTextFlags);
/*      */   }
/*      */   
/*      */   public static boolean inputTextWithHint(String label, String hint, ImString text, int imGuiInputTextFlags, ImGuiInputTextCallback callback) {
/* 3158 */     return preInputText(false, label, hint, text, 0.0F, 0.0F, imGuiInputTextFlags, callback);
/*      */   }
/*      */   
/*      */   private static boolean preInputText(boolean multiline, String label, String hint, ImString text) {
/* 3162 */     return preInputText(multiline, label, hint, text, 0.0F, 0.0F);
/*      */   }
/*      */   
/*      */   private static boolean preInputText(boolean multiline, String label, String hint, ImString text, float width, float height) {
/* 3166 */     return preInputText(multiline, label, hint, text, width, height, 0);
/*      */   }
/*      */   
/*      */   private static boolean preInputText(boolean multiline, String label, String hint, ImString text, float width, float height, int flags) {
/* 3170 */     return preInputText(multiline, label, hint, text, width, height, flags, null);
/*      */   }
/*      */   
/*      */   private static boolean preInputText(boolean multiline, String label, String hint, ImString text, float width, float height, int flags, ImGuiInputTextCallback callback) {
/* 3174 */     ImString.InputData inputData = text.inputData;
/*      */     
/* 3176 */     if (inputData.isResizable) {
/* 3177 */       flags |= 0x40000;
/*      */     }
/*      */     
/* 3180 */     if (!inputData.allowedChars.isEmpty()) {
/* 3181 */       flags |= 0x200;
/*      */     }
/*      */     
/* 3184 */     String hintLabel = hint;
/* 3185 */     if (hintLabel == null) {
/* 3186 */       hintLabel = "";
/*      */     }
/*      */     
/* 3189 */     return nInputText(multiline, (hint != null), label, hintLabel, text, text.getData(), (text.getData()).length, width, height, flags, inputData, inputData.allowedChars, callback);
/*      */   }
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
/*      */   public static boolean inputFloat(String label, ImFloat v) {
/* 3231 */     return nInputFloat(label, v.getData(), 0.0F, 0.0F, "%.3f", 0);
/*      */   }
/*      */   
/*      */   public static boolean inputFloat(String label, ImFloat v, float step) {
/* 3235 */     return nInputFloat(label, v.getData(), step, 0.0F, "%.3f", 0);
/*      */   }
/*      */   
/*      */   public static boolean inputFloat(String label, ImFloat v, float step, float stepFast) {
/* 3239 */     return nInputFloat(label, v.getData(), step, stepFast, "%.3f", 0);
/*      */   }
/*      */   
/*      */   public static boolean inputFloat(String label, ImFloat v, float step, float stepFast, String format) {
/* 3243 */     return nInputFloat(label, v.getData(), step, stepFast, format, 0);
/*      */   }
/*      */   
/*      */   public static boolean inputFloat(String label, ImFloat v, float step, float stepFast, String format, int imGuiInputTextFlags) {
/* 3247 */     return nInputFloat(label, v.getData(), step, stepFast, format, imGuiInputTextFlags);
/*      */   }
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
/*      */   public static boolean inputInt(String label, ImInt v) {
/* 3291 */     return nInputInt(label, v.getData(), 1, 100, 0);
/*      */   }
/*      */   
/*      */   public static boolean inputInt(String label, ImInt v, int step) {
/* 3295 */     return nInputInt(label, v.getData(), step, 100, 0);
/*      */   }
/*      */   
/*      */   public static boolean inputInt(String label, ImInt v, int step, int stepFast) {
/* 3299 */     return nInputInt(label, v.getData(), step, stepFast, 0);
/*      */   }
/*      */   
/*      */   public static boolean inputInt(String label, ImInt v, int step, int stepFast, int imGuiInputTextFlags) {
/* 3303 */     return nInputInt(label, v.getData(), step, stepFast, imGuiInputTextFlags);
/*      */   }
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
/*      */   public static boolean inputDouble(String label, ImDouble v) {
/* 3335 */     return nInputDouble(label, v.getData(), 0.0D, 0.0D, "%.6f", 0);
/*      */   }
/*      */   
/*      */   public static boolean inputDouble(String label, ImDouble v, double step) {
/* 3339 */     return nInputDouble(label, v.getData(), step, 0.0D, "%.6f", 0);
/*      */   }
/*      */   
/*      */   public static boolean inputDouble(String label, ImDouble v, double step, double stepFast) {
/* 3343 */     return nInputDouble(label, v.getData(), step, stepFast, "%.6f", 0);
/*      */   }
/*      */   
/*      */   public static boolean inputDouble(String label, ImDouble v, double step, double stepFast, String format) {
/* 3347 */     return nInputDouble(label, v.getData(), step, stepFast, format, 0);
/*      */   }
/*      */   
/*      */   public static boolean inputDouble(String label, ImDouble v, double step, double stepFast, String format, int imGuiInputTextFlags) {
/* 3351 */     return nInputDouble(label, v.getData(), step, stepFast, format, imGuiInputTextFlags);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static boolean inputScalar(String label, int dataType, ImInt pData) {
/* 3359 */     return nInputScalar(label, dataType, pData.getData());
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static boolean inputScalar(String label, int dataType, ImInt pData, int pStep) {
/* 3367 */     return nInputScalar(label, dataType, pData.getData(), pStep);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static boolean inputScalar(String label, int dataType, ImInt pData, int pStep, int pStepFast) {
/* 3375 */     return nInputScalar(label, dataType, pData.getData(), pStep, pStepFast);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static boolean inputScalar(String label, int dataType, ImInt pData, int pStep, int pStepFast, String format) {
/* 3383 */     return nInputScalar(label, dataType, pData.getData(), pStep, pStepFast, format);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static boolean inputScalar(String label, int dataType, ImInt pData, int pStep, int pStepFast, String format, int imGuiInputTextFlags) {
/* 3391 */     return nInputScalar(label, dataType, pData.getData(), pStep, pStepFast, format, imGuiInputTextFlags);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static boolean inputScalar(String label, int dataType, ImFloat pData) {
/* 3399 */     return nInputScalar(label, dataType, pData.getData());
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static boolean inputScalar(String label, int dataType, ImFloat pData, float pStep) {
/* 3407 */     return nInputScalar(label, dataType, pData.getData(), pStep);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static boolean inputScalar(String label, int dataType, ImFloat pData, float pStep, float pStepFast) {
/* 3415 */     return nInputScalar(label, dataType, pData.getData(), pStep, pStepFast);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static boolean inputScalar(String label, int dataType, ImFloat pData, float pStep, float pStepFast, String format) {
/* 3423 */     return nInputScalar(label, dataType, pData.getData(), pStep, pStepFast, format);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static boolean inputScalar(String label, int dataType, ImFloat pData, float pStep, float pStepFast, String format, int imGuiInputTextFlags) {
/* 3431 */     return nInputScalar(label, dataType, pData.getData(), pStep, pStepFast, format, imGuiInputTextFlags);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static boolean inputScalar(String label, int dataType, ImLong pData) {
/* 3439 */     return nInputScalar(label, dataType, pData.getData());
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static boolean inputScalar(String label, int dataType, ImLong pData, long pStep) {
/* 3447 */     return nInputScalar(label, dataType, pData.getData(), pStep);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static boolean inputScalar(String label, int dataType, ImLong pData, long pStep, long pStepFast) {
/* 3455 */     return nInputScalar(label, dataType, pData.getData(), pStep, pStepFast);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static boolean inputScalar(String label, int dataType, ImLong pData, long pStep, long pStepFast, String format) {
/* 3463 */     return nInputScalar(label, dataType, pData.getData(), pStep, pStepFast, format);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static boolean inputScalar(String label, int dataType, ImLong pData, long pStep, long pStepFast, String format, int imGuiInputTextFlags) {
/* 3471 */     return nInputScalar(label, dataType, pData.getData(), pStep, pStepFast, format, imGuiInputTextFlags);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static boolean inputScalar(String label, int dataType, ImDouble pData) {
/* 3479 */     return nInputScalar(label, dataType, pData.getData());
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static boolean inputScalar(String label, int dataType, ImDouble pData, double pStep) {
/* 3487 */     return nInputScalar(label, dataType, pData.getData(), pStep);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static boolean inputScalar(String label, int dataType, ImDouble pData, double pStep, double pStepFast) {
/* 3495 */     return nInputScalar(label, dataType, pData.getData(), pStep, pStepFast);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static boolean inputScalar(String label, int dataType, ImDouble pData, double pStep, double pStepFast, String format) {
/* 3503 */     return nInputScalar(label, dataType, pData.getData(), pStep, pStepFast, format);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static boolean inputScalar(String label, int dataType, ImDouble pData, double pStep, double pStepFast, String format, int imGuiInputTextFlags) {
/* 3511 */     return nInputScalar(label, dataType, pData.getData(), pStep, pStepFast, format, imGuiInputTextFlags);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static boolean inputScalar(String label, int dataType, ImShort pData) {
/* 3519 */     return nInputScalar(label, dataType, pData.getData());
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static boolean inputScalar(String label, int dataType, ImShort pData, short pStep) {
/* 3527 */     return nInputScalar(label, dataType, pData.getData(), pStep);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static boolean inputScalar(String label, int dataType, ImShort pData, short pStep, short pStepFast) {
/* 3535 */     return nInputScalar(label, dataType, pData.getData(), pStep, pStepFast);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static boolean inputScalar(String label, int dataType, ImShort pData, short pStep, short pStepFast, String format) {
/* 3543 */     return nInputScalar(label, dataType, pData.getData(), pStep, pStepFast, format);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static boolean inputScalar(String label, int dataType, ImShort pData, short pStep, short pStepFast, String format, int imGuiInputTextFlags) {
/* 3551 */     return nInputScalar(label, dataType, pData.getData(), pStep, pStepFast, format, imGuiInputTextFlags);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static boolean inputScalarN(String label, int dataType, ImInt pData, int components) {
/* 3559 */     return nInputScalarN(label, dataType, pData.getData(), components);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static boolean inputScalarN(String label, int dataType, ImInt pData, int components, int pStep) {
/* 3567 */     return nInputScalarN(label, dataType, pData.getData(), components, pStep);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static boolean inputScalarN(String label, int dataType, ImInt pData, int components, int pStep, int pStepFast) {
/* 3575 */     return nInputScalarN(label, dataType, pData.getData(), components, pStep, pStepFast);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static boolean inputScalarN(String label, int dataType, ImInt pData, int components, int pStep, int pStepFast, String format) {
/* 3583 */     return nInputScalarN(label, dataType, pData.getData(), components, pStep, pStepFast, format);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static boolean inputScalarN(String label, int dataType, ImInt pData, int components, int pStep, int pStepFast, String format, int imGuiInputTextFlags) {
/* 3591 */     return nInputScalarN(label, dataType, pData.getData(), components, pStep, pStepFast, format, imGuiInputTextFlags);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static boolean inputScalarN(String label, int dataType, ImFloat pData, int components) {
/* 3599 */     return nInputScalarN(label, dataType, pData.getData(), components);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static boolean inputScalarN(String label, int dataType, ImFloat pData, int components, float pStep) {
/* 3607 */     return nInputScalarN(label, dataType, pData.getData(), components, pStep);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static boolean inputScalarN(String label, int dataType, ImFloat pData, int components, float pStep, float pStepFast) {
/* 3615 */     return nInputScalarN(label, dataType, pData.getData(), components, pStep, pStepFast);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static boolean inputScalarN(String label, int dataType, ImFloat pData, int components, float pStep, float pStepFast, String format) {
/* 3623 */     return nInputScalarN(label, dataType, pData.getData(), components, pStep, pStepFast, format);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static boolean inputScalarN(String label, int dataType, ImFloat pData, int components, float pStep, float pStepFast, String format, int imGuiInputTextFlags) {
/* 3631 */     return nInputScalarN(label, dataType, pData.getData(), components, pStep, pStepFast, format, imGuiInputTextFlags);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static boolean inputScalarN(String label, int dataType, ImLong pData, int components) {
/* 3639 */     return nInputScalarN(label, dataType, pData.getData(), components);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static boolean inputScalarN(String label, int dataType, ImLong pData, int components, long pStep) {
/* 3647 */     return nInputScalarN(label, dataType, pData.getData(), components, pStep);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static boolean inputScalarN(String label, int dataType, ImLong pData, int components, long pStep, long pStepFast) {
/* 3655 */     return nInputScalarN(label, dataType, pData.getData(), components, pStep, pStepFast);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static boolean inputScalarN(String label, int dataType, ImLong pData, int components, long pStep, long pStepFast, String format) {
/* 3663 */     return nInputScalarN(label, dataType, pData.getData(), components, pStep, pStepFast, format);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static boolean inputScalarN(String label, int dataType, ImLong pData, int components, long pStep, long pStepFast, String format, int imGuiInputTextFlags) {
/* 3671 */     return nInputScalarN(label, dataType, pData.getData(), components, pStep, pStepFast, format, imGuiInputTextFlags);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static boolean inputScalarN(String label, int dataType, ImDouble pData, int components) {
/* 3679 */     return nInputScalarN(label, dataType, pData.getData(), components);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static boolean inputScalarN(String label, int dataType, ImDouble pData, int components, double pStep) {
/* 3687 */     return nInputScalarN(label, dataType, pData.getData(), components, pStep);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static boolean inputScalarN(String label, int dataType, ImDouble pData, int components, double pStep, double pStepFast) {
/* 3695 */     return nInputScalarN(label, dataType, pData.getData(), components, pStep, pStepFast);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static boolean inputScalarN(String label, int dataType, ImDouble pData, int components, double pStep, double pStepFast, String format) {
/* 3703 */     return nInputScalarN(label, dataType, pData.getData(), components, pStep, pStepFast, format);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static boolean inputScalarN(String label, int dataType, ImDouble pData, int components, double pStep, double pStepFast, String format, int imGuiInputTextFlags) {
/* 3711 */     return nInputScalarN(label, dataType, pData.getData(), components, pStep, pStepFast, format, imGuiInputTextFlags);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static boolean inputScalarN(String label, int dataType, ImShort pData, int components) {
/* 3719 */     return nInputScalarN(label, dataType, pData.getData(), components);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static boolean inputScalarN(String label, int dataType, ImShort pData, int components, short pStep) {
/* 3727 */     return nInputScalarN(label, dataType, pData.getData(), components, pStep);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static boolean inputScalarN(String label, int dataType, ImShort pData, int components, short pStep, short pStepFast) {
/* 3735 */     return nInputScalarN(label, dataType, pData.getData(), components, pStep, pStepFast);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static boolean inputScalarN(String label, int dataType, ImShort pData, int components, short pStep, short pStepFast, String format) {
/* 3743 */     return nInputScalarN(label, dataType, pData.getData(), components, pStep, pStepFast, format);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static boolean inputScalarN(String label, int dataType, ImShort pData, int components, short pStep, short pStepFast, String format, int imGuiInputTextFlags) {
/* 3751 */     return nInputScalarN(label, dataType, pData.getData(), components, pStep, pStepFast, format, imGuiInputTextFlags);
/*      */   }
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
/*      */   public static boolean collapsingHeader(String label, ImBoolean pVisible) {
/* 3910 */     return nCollapsingHeader(label, pVisible.getData(), 0);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static boolean collapsingHeader(String label, ImBoolean pVisible, int imGuiTreeNodeFlags) {
/* 3918 */     return nCollapsingHeader(label, pVisible.getData(), imGuiTreeNodeFlags);
/*      */   }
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
/*      */   public static boolean selectable(String label, ImBoolean selected) {
/* 3960 */     return nSelectable(label, selected.getData(), 0, 0.0F, 0.0F);
/*      */   }
/*      */   
/*      */   public static boolean selectable(String label, ImBoolean selected, int imGuiSelectableFlags) {
/* 3964 */     return nSelectable(label, selected.getData(), imGuiSelectableFlags, 0.0F, 0.0F);
/*      */   }
/*      */   
/*      */   public static boolean selectable(String label, ImBoolean selected, int imGuiSelectableFlags, float sizeX, float sizeY) {
/* 3968 */     return nSelectable(label, selected.getData(), imGuiSelectableFlags, sizeX, sizeY);
/*      */   }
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
/*      */   public static void listBox(String label, ImInt currentItem, String[] items) {
/* 4004 */     nListBox(label, currentItem.getData(), items, items.length, -1);
/*      */   }
/*      */   
/*      */   public static void listBox(String label, ImInt currentItem, String[] items, int heightInItems) {
/* 4008 */     nListBox(label, currentItem.getData(), items, items.length, heightInItems);
/*      */   }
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
/*      */   public static boolean menuItem(String label, String shortcut) {
/* 4177 */     return nMenuItem(label, shortcut, false, true);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static boolean menuItem(String label, String shortcut, boolean selected) {
/* 4184 */     return nMenuItem(label, shortcut, selected, true);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static boolean menuItem(String label, String shortcut, boolean selected, boolean enabled) {
/* 4191 */     return nMenuItem(label, shortcut, selected, enabled);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static boolean menuItem(String label, String shortcut, ImBoolean pSelected) {
/* 4198 */     return nMenuItem(label, shortcut, pSelected.getData(), true);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static boolean menuItem(String label, String shortcut, ImBoolean pSelected, boolean enabled) {
/* 4205 */     return nMenuItem(label, shortcut, pSelected.getData(), enabled);
/*      */   }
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
/*      */   public static boolean beginPopupModal(String name, ImBoolean pOpen) {
/* 4304 */     return nBeginPopupModal(name, pOpen.getData(), 0);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static boolean beginPopupModal(String name, int imGuiWindowFlags) {
/* 4311 */     return nBeginPopupModal(name, imGuiWindowFlags);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static boolean beginPopupModal(String name, ImBoolean pOpen, int imGuiWindowFlags) {
/* 4318 */     return nBeginPopupModal(name, pOpen.getData(), imGuiWindowFlags);
/*      */   }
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
/*      */   public static boolean beginTabItem(String label, ImBoolean pOpen) {
/* 4825 */     return nBeginTabItem(label, pOpen.getData(), 0);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static boolean beginTabItem(String label, int imGuiTabItemFlags) {
/* 4832 */     return nBeginTabItem(label, imGuiTabItemFlags);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static boolean beginTabItem(String label, ImBoolean pOpen, int imGuiTabItemFlags) {
/* 4839 */     return nBeginTabItem(label, pOpen.getData(), imGuiTabItemFlags);
/*      */   }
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
/*      */   public static int dockSpace(int imGuiID) {
/* 4889 */     return nDockSpace(imGuiID, 0.0F, 0.0F, 0, 0L);
/*      */   }
/*      */   
/*      */   public static int dockSpace(int imGuiID, float sizeX, float sizeY) {
/* 4893 */     return nDockSpace(imGuiID, sizeX, sizeY, 0, 0L);
/*      */   }
/*      */   
/*      */   public static int dockSpace(int imGuiID, float sizeX, float sizeY, int imGuiDockNodeFlags) {
/* 4897 */     return nDockSpace(imGuiID, sizeX, sizeY, imGuiDockNodeFlags, 0L);
/*      */   }
/*      */   
/*      */   public static int dockSpace(int imGuiID, float sizeX, float sizeY, int imGuiDockNodeFlags, ImGuiWindowClass imGuiWindowClass) {
/* 4901 */     return nDockSpace(imGuiID, sizeX, sizeY, imGuiDockNodeFlags, imGuiWindowClass.ptr);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static int dockSpaceOverViewport() {
/* 4909 */     return nDockSpaceOverViewport(0L, 0, 0L);
/*      */   }
/*      */   
/*      */   public static int dockSpaceOverViewport(ImGuiViewport viewport) {
/* 4913 */     return nDockSpaceOverViewport(viewport.ptr, 0, 0L);
/*      */   }
/*      */   
/*      */   public static int dockSpaceOverViewport(ImGuiViewport viewport, int imGuiDockNodeFlags) {
/* 4917 */     return nDockSpaceOverViewport(viewport.ptr, imGuiDockNodeFlags, 0L);
/*      */   }
/*      */   
/*      */   public static int dockSpaceOverViewport(ImGuiViewport viewport, int imGuiDockNodeFlags, ImGuiWindowClass windowClass) {
/* 4921 */     return nDockSpaceOverViewport(viewport.ptr, imGuiDockNodeFlags, windowClass.ptr);
/*      */   }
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
/*      */   public static void setNextWindowClass(ImGuiWindowClass windowClass) {
/* 4946 */     nSetNextWindowClass(windowClass.ptr);
/*      */   }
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
/* 5041 */   private static WeakReference<Object> payloadRef = null;
/* 5042 */   private static final byte[] PAYLOAD_PLACEHOLDER_DATA = new byte[1];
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
/*      */   public static boolean setDragDropPayload(String dataType, Object payload) {
/* 5066 */     return setDragDropPayload(dataType, payload, 0);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static boolean setDragDropPayload(String dataType, Object payload, int imGuiCond) {
/* 5077 */     if (payloadRef == null || payloadRef.get() != payload) {
/* 5078 */       payloadRef = new WeakReference(payload);
/*      */     }
/* 5080 */     return nSetDragDropPayload(dataType, PAYLOAD_PLACEHOLDER_DATA, 1, imGuiCond);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static boolean setDragDropPayload(Object payload) {
/* 5087 */     return setDragDropPayload(payload, 0);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static boolean setDragDropPayload(Object payload, int imGuiCond) {
/* 5094 */     return setDragDropPayload(String.valueOf(payload.getClass().hashCode()), payload, imGuiCond);
/*      */   }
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
/*      */   public static <T> T acceptDragDropPayload(String dataType) {
/* 5119 */     return acceptDragDropPayload(dataType, 0);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static <T> T acceptDragDropPayload(String dataType, Class<T> aClass) {
/* 5126 */     return acceptDragDropPayload(dataType, 0, aClass);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static <T> T acceptDragDropPayload(String dataType, int imGuiDragDropFlags) {
/* 5133 */     return acceptDragDropPayload(dataType, imGuiDragDropFlags, null);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static <T> T acceptDragDropPayload(String dataType, int imGuiDragDropFlags, Class<T> aClass) {
/* 5141 */     if (payloadRef != null && nAcceptDragDropPayload(dataType, imGuiDragDropFlags)) {
/* 5142 */       Object rawPayload = payloadRef.get();
/* 5143 */       if (rawPayload != null && (
/* 5144 */         aClass == null || rawPayload.getClass().isAssignableFrom(aClass))) {
/* 5145 */         return (T)rawPayload;
/*      */       }
/*      */     } 
/*      */     
/* 5149 */     return null;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static <T> T acceptDragDropPayload(Class<T> aClass) {
/* 5156 */     return acceptDragDropPayload(String.valueOf(aClass.hashCode()), 0, aClass);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static <T> T acceptDragDropPayload(Class<T> aClass, int imGuiDragDropFlags) {
/* 5163 */     return acceptDragDropPayload(String.valueOf(aClass.hashCode()), imGuiDragDropFlags, aClass);
/*      */   }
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
/*      */   public static <T> T getDragDropPayload() {
/* 5182 */     if (payloadRef != null && nHasDragDropPayload()) {
/* 5183 */       Object rawPayload = payloadRef.get();
/* 5184 */       if (rawPayload != null) {
/* 5185 */         return (T)rawPayload;
/*      */       }
/*      */     } 
/* 5188 */     return null;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static <T> T getDragDropPayload(String dataType) {
/* 5196 */     if (payloadRef != null && nHasDragDropPayload(dataType)) {
/* 5197 */       Object rawPayload = payloadRef.get();
/* 5198 */       if (rawPayload != null) {
/* 5199 */         return (T)rawPayload;
/*      */       }
/*      */     } 
/* 5202 */     return null;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static <T> T getDragDropPayload(Class<T> aClass) {
/* 5209 */     return getDragDropPayload(String.valueOf(aClass.hashCode()));
/*      */   }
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
/*      */   public static void beginDisabled() {
/* 5228 */     beginDisabled(true);
/*      */   }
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
/*      */   public static ImVec2 getItemRectMin() {
/* 5396 */     ImVec2 value = new ImVec2();
/* 5397 */     getItemRectMin(value);
/* 5398 */     return value;
/*      */   }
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
/*      */   public static ImVec2 getItemRectMax() {
/* 5426 */     ImVec2 value = new ImVec2();
/* 5427 */     getItemRectMax(value);
/* 5428 */     return value;
/*      */   }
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
/*      */   public static ImVec2 getItemRectSize() {
/* 5456 */     ImVec2 value = new ImVec2();
/* 5457 */     getItemRectSize(value);
/* 5458 */     return value;
/*      */   }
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
/*      */   public static ImGuiViewport getMainViewport() {
/* 5498 */     MAIN_VIEWPORT.ptr = nGetMainViewport();
/* 5499 */     return MAIN_VIEWPORT;
/*      */   }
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
/*      */   public static ImDrawList getBackgroundDrawList() {
/* 5541 */     BACKGROUND_DRAW_LIST.ptr = nGetBackgroundDrawList();
/* 5542 */     return BACKGROUND_DRAW_LIST;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static ImDrawList getForegroundDrawList() {
/* 5554 */     FOREGROUND_DRAW_LIST.ptr = nGetForegroundDrawList();
/* 5555 */     return FOREGROUND_DRAW_LIST;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static ImDrawList getBackgroundDrawList(ImGuiViewport viewport) {
/* 5567 */     BACKGROUND_DRAW_LIST.ptr = nGetBackgroundDrawList(viewport.ptr);
/* 5568 */     return BACKGROUND_DRAW_LIST;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static ImDrawList getForegroundDrawList(ImGuiViewport viewport) {
/* 5580 */     BACKGROUND_DRAW_LIST.ptr = nGetForegroundDrawList(viewport.ptr);
/* 5581 */     return BACKGROUND_DRAW_LIST;
/*      */   }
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
/*      */   public static void setStateStorage(ImGuiStorage storage) {
/* 5601 */     nSetStateStorage(storage.ptr);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static ImGuiStorage getStateStorage() {
/* 5609 */     IMGUI_STORAGE.ptr = nGetStateStorage();
/* 5610 */     return IMGUI_STORAGE;
/*      */   }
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
/*      */   public static ImVec2 calcTextSize(String text) {
/* 5641 */     ImVec2 value = new ImVec2();
/* 5642 */     calcTextSize(value, text);
/* 5643 */     return value;
/*      */   }
/*      */   
/*      */   public static ImVec2 calcTextSize(String text, boolean hideTextAfterDoubleHash) {
/* 5647 */     ImVec2 value = new ImVec2();
/* 5648 */     calcTextSize(value, text, hideTextAfterDoubleHash);
/* 5649 */     return value;
/*      */   }
/*      */   
/*      */   public static ImVec2 calcTextSize(String text, boolean hideTextAfterDoubleHash, float wrapWidth) {
/* 5653 */     ImVec2 value = new ImVec2();
/* 5654 */     calcTextSize(value, text, hideTextAfterDoubleHash, wrapWidth);
/* 5655 */     return value;
/*      */   }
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
/*      */   public final ImVec4 colorConvertU32ToFloat4(int in) {
/* 5681 */     ImVec4 value = new ImVec4();
/* 5682 */     colorConvertU32ToFloat4(in, value);
/* 5683 */     return value;
/*      */   }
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
/*      */   public static ImVec2 getMousePos() {
/* 5865 */     ImVec2 value = new ImVec2();
/* 5866 */     getMousePos(value);
/* 5867 */     return value;
/*      */   }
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
/*      */   public static ImVec2 getMousePosOnOpeningCurrentPopup() {
/* 5895 */     ImVec2 value = new ImVec2();
/* 5896 */     getMousePosOnOpeningCurrentPopup(value);
/* 5897 */     return value;
/*      */   }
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
/*      */   public static ImVec2 getMouseDragDelta() {
/* 5926 */     ImVec2 value = new ImVec2();
/* 5927 */     getMouseDragDelta(value);
/* 5928 */     return value;
/*      */   }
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
/*      */   public static ImVec2 getMouseDragDelta(int button) {
/* 5960 */     ImVec2 value = new ImVec2();
/* 5961 */     getMouseDragDelta(value, button);
/* 5962 */     return value;
/*      */   }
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
/*      */   public static ImVec2 getMouseDragDelta(int button, float lockThreshold) {
/* 5994 */     ImVec2 value = new ImVec2();
/* 5995 */     getMouseDragDelta(value, button, lockThreshold);
/* 5996 */     return value;
/*      */   }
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
/*      */   public static ImGuiPlatformIO getPlatformIO() {
/* 6129 */     PLATFORM_IO.ptr = nGetPlatformIO();
/* 6130 */     return PLATFORM_IO;
/*      */   }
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
/*      */   public static ImGuiViewport findViewportByID(int imGuiID) {
/* 6165 */     FIND_VIEWPORT.ptr = nFindViewportByID(imGuiID);
/* 6166 */     return FIND_VIEWPORT;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static ImGuiViewport findViewportByPlatformHandle(long platformHandle) {
/* 6177 */     FIND_VIEWPORT.ptr = nFindViewportByPlatformHandle(platformHandle);
/* 6178 */     return FIND_VIEWPORT;
/*      */   }
/*      */   
/*      */   private static native void nInitJni();
/*      */   
/*      */   private static native long nCreateContext();
/*      */   
/*      */   private static native long nCreateContext(long paramLong);
/*      */   
/*      */   public static native void destroyContext();
/*      */   
/*      */   private static native void nDestroyContext(long paramLong);
/*      */   
/*      */   private static native long nGetCurrentContext();
/*      */   
/*      */   private static native void nSetCurrentContext(long paramLong);
/*      */   
/*      */   public static native void setAssertCallback(ImAssertCallback paramImAssertCallback);
/*      */   
/*      */   private static native long nGetIO();
/*      */   
/*      */   private static native long nGetStyle();
/*      */   
/*      */   public static native void newFrame();
/*      */   
/*      */   public static native void endFrame();
/*      */   
/*      */   public static native void render();
/*      */   
/*      */   private static native long nGetDrawData();
/*      */   
/*      */   public static native void showDemoWindow();
/*      */   
/*      */   private static native void nShowDemoWindow(boolean[] paramArrayOfboolean);
/*      */   
/*      */   public static native void showMetricsWindow();
/*      */   
/*      */   private static native void nShowMetricsWindow(boolean[] paramArrayOfboolean);
/*      */   
/*      */   public static native void showStackToolWindow();
/*      */   
/*      */   private static native void nShowStackToolWindow(boolean[] paramArrayOfboolean);
/*      */   
/*      */   public static native void showAboutWindow();
/*      */   
/*      */   private static native void nShowAboutWindow(boolean[] paramArrayOfboolean);
/*      */   
/*      */   public static native void showStyleEditor();
/*      */   
/*      */   private static native void nShowStyleEditor(long paramLong);
/*      */   
/*      */   public static native boolean showStyleSelector(String paramString);
/*      */   
/*      */   public static native void showFontSelector(String paramString);
/*      */   
/*      */   public static native void showUserGuide();
/*      */   
/*      */   public static native String getVersion();
/*      */   
/*      */   public static native void styleColorsDark();
/*      */   
/*      */   private static native void nStyleColorsDark(long paramLong);
/*      */   
/*      */   public static native void styleColorsLight();
/*      */   
/*      */   private static native void nStyleColorsLight(long paramLong);
/*      */   
/*      */   public static native void styleColorsClassic();
/*      */   
/*      */   private static native void nStyleColorsClassic(long paramLong);
/*      */   
/*      */   public static native boolean begin(String paramString);
/*      */   
/*      */   private static native boolean nBegin(String paramString, int paramInt);
/*      */   
/*      */   private static native boolean nBegin(String paramString, boolean[] paramArrayOfboolean, int paramInt);
/*      */   
/*      */   public static native void end();
/*      */   
/*      */   public static native boolean beginChild(String paramString);
/*      */   
/*      */   public static native boolean beginChild(String paramString, float paramFloat1, float paramFloat2);
/*      */   
/*      */   public static native boolean beginChild(String paramString, float paramFloat1, float paramFloat2, boolean paramBoolean);
/*      */   
/*      */   public static native boolean beginChild(String paramString, float paramFloat1, float paramFloat2, boolean paramBoolean, int paramInt);
/*      */   
/*      */   public static native boolean beginChild(int paramInt);
/*      */   
/*      */   public static native boolean beginChild(int paramInt, float paramFloat1, float paramFloat2, boolean paramBoolean);
/*      */   
/*      */   public static native boolean beginChild(int paramInt1, float paramFloat1, float paramFloat2, boolean paramBoolean, int paramInt2);
/*      */   
/*      */   public static native void endChild();
/*      */   
/*      */   public static native boolean isWindowAppearing();
/*      */   
/*      */   public static native boolean isWindowCollapsed();
/*      */   
/*      */   public static native boolean isWindowFocused();
/*      */   
/*      */   public static native boolean isWindowFocused(int paramInt);
/*      */   
/*      */   public static native boolean isWindowHovered();
/*      */   
/*      */   public static native boolean isWindowHovered(int paramInt);
/*      */   
/*      */   private static native long nGetWindowDrawList();
/*      */   
/*      */   public static native float getWindowDpiScale();
/*      */   
/*      */   public static native void getWindowPos(ImVec2 paramImVec2);
/*      */   
/*      */   public static native float getWindowPosX();
/*      */   
/*      */   public static native float getWindowPosY();
/*      */   
/*      */   public static native void getWindowSize(ImVec2 paramImVec2);
/*      */   
/*      */   public static native float getWindowSizeX();
/*      */   
/*      */   public static native float getWindowSizeY();
/*      */   
/*      */   public static native float getWindowWidth();
/*      */   
/*      */   public static native float getWindowHeight();
/*      */   
/*      */   private static native long nGetWindowViewport();
/*      */   
/*      */   public static native void setNextWindowPos(float paramFloat1, float paramFloat2);
/*      */   
/*      */   public static native void setNextWindowPos(float paramFloat1, float paramFloat2, int paramInt);
/*      */   
/*      */   public static native void setNextWindowPos(float paramFloat1, float paramFloat2, int paramInt, float paramFloat3, float paramFloat4);
/*      */   
/*      */   public static native void setNextWindowSize(float paramFloat1, float paramFloat2);
/*      */   
/*      */   public static native void setNextWindowSize(float paramFloat1, float paramFloat2, int paramInt);
/*      */   
/*      */   public static native void setNextWindowSizeConstraints(float paramFloat1, float paramFloat2, float paramFloat3, float paramFloat4);
/*      */   
/*      */   public static native void setNextWindowContentSize(float paramFloat1, float paramFloat2);
/*      */   
/*      */   public static native void setNextWindowCollapsed(boolean paramBoolean);
/*      */   
/*      */   public static native void setNextWindowCollapsed(boolean paramBoolean, int paramInt);
/*      */   
/*      */   public static native void setNextWindowFocus();
/*      */   
/*      */   public static native void setNextWindowBgAlpha(float paramFloat);
/*      */   
/*      */   public static native void setNextWindowViewport(int paramInt);
/*      */   
/*      */   public static native void setWindowPos(float paramFloat1, float paramFloat2);
/*      */   
/*      */   public static native void setWindowPos(float paramFloat1, float paramFloat2, int paramInt);
/*      */   
/*      */   public static native void setWindowSize(float paramFloat1, float paramFloat2);
/*      */   
/*      */   public static native void setWindowSize(float paramFloat1, float paramFloat2, int paramInt);
/*      */   
/*      */   public static native void setWindowCollapsed(boolean paramBoolean);
/*      */   
/*      */   public static native void setWindowCollapsed(boolean paramBoolean, int paramInt);
/*      */   
/*      */   public static native void setWindowFocus();
/*      */   
/*      */   public native void setWindowFontScale(float paramFloat);
/*      */   
/*      */   public static native void setWindowPos(String paramString, float paramFloat1, float paramFloat2);
/*      */   
/*      */   public static native void setWindowPos(String paramString, float paramFloat1, float paramFloat2, int paramInt);
/*      */   
/*      */   public static native void setWindowSize(String paramString, float paramFloat1, float paramFloat2);
/*      */   
/*      */   public static native void setWindowSize(String paramString, float paramFloat1, float paramFloat2, int paramInt);
/*      */   
/*      */   public static native void setWindowCollapsed(String paramString, boolean paramBoolean);
/*      */   
/*      */   public static native void setWindowCollapsed(String paramString, boolean paramBoolean, int paramInt);
/*      */   
/*      */   public static native void setWindowFocus(String paramString);
/*      */   
/*      */   public static native void getContentRegionAvail(ImVec2 paramImVec2);
/*      */   
/*      */   public static native float getContentRegionAvailX();
/*      */   
/*      */   public static native float getContentRegionAvailY();
/*      */   
/*      */   public static native void getContentRegionMax(ImVec2 paramImVec2);
/*      */   
/*      */   public static native float getContentRegionMaxX();
/*      */   
/*      */   public static native float getContentRegionMaxY();
/*      */   
/*      */   public static native void getWindowContentRegionMin(ImVec2 paramImVec2);
/*      */   
/*      */   public static native float getWindowContentRegionMinX();
/*      */   
/*      */   public static native float getWindowContentRegionMinY();
/*      */   
/*      */   public static native void getWindowContentRegionMax(ImVec2 paramImVec2);
/*      */   
/*      */   public static native float getWindowContentRegionMaxX();
/*      */   
/*      */   public static native float getWindowContentRegionMaxY();
/*      */   
/*      */   public static native float getScrollX();
/*      */   
/*      */   public static native float getScrollY();
/*      */   
/*      */   public static native void setScrollX(float paramFloat);
/*      */   
/*      */   public static native void setScrollY(float paramFloat);
/*      */   
/*      */   public static native float getScrollMaxX();
/*      */   
/*      */   public static native float getScrollMaxY();
/*      */   
/*      */   public static native void setScrollHereX();
/*      */   
/*      */   public static native void setScrollHereX(float paramFloat);
/*      */   
/*      */   public static native void setScrollHereY();
/*      */   
/*      */   public static native void setScrollHereY(float paramFloat);
/*      */   
/*      */   public static native void setScrollFromPosX(float paramFloat);
/*      */   
/*      */   public static native void setScrollFromPosX(float paramFloat1, float paramFloat2);
/*      */   
/*      */   public static native void setScrollFromPosY(float paramFloat);
/*      */   
/*      */   public static native void setScrollFromPosY(float paramFloat1, float paramFloat2);
/*      */   
/*      */   private static native void nPushFont(long paramLong);
/*      */   
/*      */   public static native void popFont();
/*      */   
/*      */   public static native void pushStyleColor(int paramInt, float paramFloat1, float paramFloat2, float paramFloat3, float paramFloat4);
/*      */   
/*      */   public static native void pushStyleColor(int paramInt1, int paramInt2, int paramInt3, int paramInt4, int paramInt5);
/*      */   
/*      */   public static native void pushStyleColor(int paramInt1, int paramInt2);
/*      */   
/*      */   public static native void popStyleColor();
/*      */   
/*      */   public static native void popStyleColor(int paramInt);
/*      */   
/*      */   public static native void pushStyleVar(int paramInt, float paramFloat);
/*      */   
/*      */   public static native void pushStyleVar(int paramInt, float paramFloat1, float paramFloat2);
/*      */   
/*      */   public static native void popStyleVar();
/*      */   
/*      */   public static native void popStyleVar(int paramInt);
/*      */   
/*      */   public static native void pushAllowKeyboardFocus(boolean paramBoolean);
/*      */   
/*      */   public static native void popAllowKeyboardFocus();
/*      */   
/*      */   public static native void pushButtonRepeat(boolean paramBoolean);
/*      */   
/*      */   public static native void popButtonRepeat();
/*      */   
/*      */   public static native void pushItemWidth(float paramFloat);
/*      */   
/*      */   public static native void popItemWidth();
/*      */   
/*      */   public static native void setNextItemWidth(float paramFloat);
/*      */   
/*      */   public static native float calcItemWidth();
/*      */   
/*      */   public static native void pushTextWrapPos();
/*      */   
/*      */   public static native void pushTextWrapPos(float paramFloat);
/*      */   
/*      */   public static native void popTextWrapPos();
/*      */   
/*      */   private static native long nGetFont();
/*      */   
/*      */   public static native int getFontSize();
/*      */   
/*      */   public static native void getFontTexUvWhitePixel(ImVec2 paramImVec2);
/*      */   
/*      */   public static native float getFontTexUvWhitePixelX();
/*      */   
/*      */   public static native float getFontTexUvWhitePixelY();
/*      */   
/*      */   public static native int getColorU32(int paramInt);
/*      */   
/*      */   public static native int getColorU32(int paramInt, float paramFloat);
/*      */   
/*      */   public static native int getColorU32(float paramFloat1, float paramFloat2, float paramFloat3, float paramFloat4);
/*      */   
/*      */   public static native int getColorU32i(int paramInt);
/*      */   
/*      */   public static native void getStyleColorVec4(int paramInt, ImVec4 paramImVec4);
/*      */   
/*      */   public static native void separator();
/*      */   
/*      */   public static native void sameLine();
/*      */   
/*      */   public static native void sameLine(float paramFloat);
/*      */   
/*      */   public static native void sameLine(float paramFloat1, float paramFloat2);
/*      */   
/*      */   public static native void newLine();
/*      */   
/*      */   public static native void spacing();
/*      */   
/*      */   public static native void dummy(float paramFloat1, float paramFloat2);
/*      */   
/*      */   public static native void indent();
/*      */   
/*      */   public static native void indent(float paramFloat);
/*      */   
/*      */   public static native void unindent();
/*      */   
/*      */   public static native void unindent(float paramFloat);
/*      */   
/*      */   public static native void beginGroup();
/*      */   
/*      */   public static native void endGroup();
/*      */   
/*      */   public static native void getCursorPos(ImVec2 paramImVec2);
/*      */   
/*      */   public static native float getCursorPosX();
/*      */   
/*      */   public static native float getCursorPosY();
/*      */   
/*      */   public static native void setCursorPos(float paramFloat1, float paramFloat2);
/*      */   
/*      */   public static native void setCursorPosX(float paramFloat);
/*      */   
/*      */   public static native void setCursorPosY(float paramFloat);
/*      */   
/*      */   public static native void getCursorStartPos(ImVec2 paramImVec2);
/*      */   
/*      */   public static native float getCursorStartPosX();
/*      */   
/*      */   public static native float getCursorStartPosY();
/*      */   
/*      */   public static native void getCursorScreenPos(ImVec2 paramImVec2);
/*      */   
/*      */   public static native float getCursorScreenPosX();
/*      */   
/*      */   public static native float getCursorScreenPosY();
/*      */   
/*      */   public static native void setCursorScreenPos(float paramFloat1, float paramFloat2);
/*      */   
/*      */   public static native void alignTextToFramePadding();
/*      */   
/*      */   public static native float getTextLineHeight();
/*      */   
/*      */   public static native float getTextLineHeightWithSpacing();
/*      */   
/*      */   public static native float getFrameHeight();
/*      */   
/*      */   public static native float getFrameHeightWithSpacing();
/*      */   
/*      */   public static native void pushID(String paramString);
/*      */   
/*      */   public static native void pushID(String paramString1, String paramString2);
/*      */   
/*      */   public static native void pushID(long paramLong);
/*      */   
/*      */   public static native void pushID(int paramInt);
/*      */   
/*      */   public static native void popID();
/*      */   
/*      */   public static native int getID(String paramString);
/*      */   
/*      */   public static native int getID(String paramString1, String paramString2);
/*      */   
/*      */   public static native int getID(long paramLong);
/*      */   
/*      */   public static native void textUnformatted(String paramString);
/*      */   
/*      */   public static native void text(String paramString);
/*      */   
/*      */   public static native void textColored(float paramFloat1, float paramFloat2, float paramFloat3, float paramFloat4, String paramString);
/*      */   
/*      */   public static native void textColored(int paramInt1, int paramInt2, int paramInt3, int paramInt4, String paramString);
/*      */   
/*      */   public static native void textColored(int paramInt, String paramString);
/*      */   
/*      */   public static native void textDisabled(String paramString);
/*      */   
/*      */   public static native void textWrapped(String paramString);
/*      */   
/*      */   public static native void labelText(String paramString1, String paramString2);
/*      */   
/*      */   public static native void bulletText(String paramString);
/*      */   
/*      */   public static native boolean button(String paramString);
/*      */   
/*      */   public static native boolean button(String paramString, float paramFloat1, float paramFloat2);
/*      */   
/*      */   public static native boolean smallButton(String paramString);
/*      */   
/*      */   public static native boolean invisibleButton(String paramString, float paramFloat1, float paramFloat2);
/*      */   
/*      */   public static native boolean invisibleButton(String paramString, float paramFloat1, float paramFloat2, int paramInt);
/*      */   
/*      */   public static native boolean arrowButton(String paramString, int paramInt);
/*      */   
/*      */   public static native void image(int paramInt, float paramFloat1, float paramFloat2);
/*      */   
/*      */   public static native void image(int paramInt, float paramFloat1, float paramFloat2, float paramFloat3, float paramFloat4);
/*      */   
/*      */   public static native void image(int paramInt, float paramFloat1, float paramFloat2, float paramFloat3, float paramFloat4, float paramFloat5, float paramFloat6);
/*      */   
/*      */   public static native void image(int paramInt, float paramFloat1, float paramFloat2, float paramFloat3, float paramFloat4, float paramFloat5, float paramFloat6, float paramFloat7, float paramFloat8, float paramFloat9, float paramFloat10);
/*      */   
/*      */   public static native void image(int paramInt, float paramFloat1, float paramFloat2, float paramFloat3, float paramFloat4, float paramFloat5, float paramFloat6, float paramFloat7, float paramFloat8, float paramFloat9, float paramFloat10, float paramFloat11, float paramFloat12, float paramFloat13, float paramFloat14);
/*      */   
/*      */   public static native boolean imageButton(int paramInt, float paramFloat1, float paramFloat2);
/*      */   
/*      */   public static native boolean imageButton(int paramInt, float paramFloat1, float paramFloat2, float paramFloat3, float paramFloat4);
/*      */   
/*      */   public static native boolean imageButton(int paramInt, float paramFloat1, float paramFloat2, float paramFloat3, float paramFloat4, float paramFloat5, float paramFloat6);
/*      */   
/*      */   public static native boolean imageButton(int paramInt1, float paramFloat1, float paramFloat2, float paramFloat3, float paramFloat4, float paramFloat5, float paramFloat6, int paramInt2);
/*      */   
/*      */   public static native boolean imageButton(int paramInt1, float paramFloat1, float paramFloat2, float paramFloat3, float paramFloat4, float paramFloat5, float paramFloat6, int paramInt2, float paramFloat7, float paramFloat8, float paramFloat9, float paramFloat10);
/*      */   
/*      */   public static native boolean imageButton(int paramInt1, float paramFloat1, float paramFloat2, float paramFloat3, float paramFloat4, float paramFloat5, float paramFloat6, int paramInt2, float paramFloat7, float paramFloat8, float paramFloat9, float paramFloat10, float paramFloat11, float paramFloat12, float paramFloat13, float paramFloat14);
/*      */   
/*      */   public static native boolean checkbox(String paramString, boolean paramBoolean);
/*      */   
/*      */   private static native boolean nCheckbox(String paramString, boolean[] paramArrayOfboolean);
/*      */   
/*      */   private static native boolean nCheckboxFlags(String paramString, int[] paramArrayOfint, int paramInt);
/*      */   
/*      */   public static native boolean radioButton(String paramString, boolean paramBoolean);
/*      */   
/*      */   private static native boolean nRadioButton(String paramString, int[] paramArrayOfint, int paramInt);
/*      */   
/*      */   public static native void progressBar(float paramFloat);
/*      */   
/*      */   public static native void progressBar(float paramFloat1, float paramFloat2, float paramFloat3);
/*      */   
/*      */   public static native void progressBar(float paramFloat1, float paramFloat2, float paramFloat3, String paramString);
/*      */   
/*      */   public static native void bullet();
/*      */   
/*      */   public static native boolean beginCombo(String paramString1, String paramString2);
/*      */   
/*      */   public static native boolean beginCombo(String paramString1, String paramString2, int paramInt);
/*      */   
/*      */   public static native void endCombo();
/*      */   
/*      */   private static native boolean nCombo(String paramString, int[] paramArrayOfint, String[] paramArrayOfString, int paramInt1, int paramInt2);
/*      */   
/*      */   private static native boolean nCombo(String paramString1, int[] paramArrayOfint, String paramString2, int paramInt);
/*      */   
/*      */   public static native boolean dragFloat(String paramString, float[] paramArrayOffloat);
/*      */   
/*      */   public static native boolean dragFloat(String paramString, float[] paramArrayOffloat, float paramFloat);
/*      */   
/*      */   public static native boolean dragFloat(String paramString, float[] paramArrayOffloat, float paramFloat1, float paramFloat2, float paramFloat3);
/*      */   
/*      */   public static native boolean dragFloat(String paramString1, float[] paramArrayOffloat, float paramFloat1, float paramFloat2, float paramFloat3, String paramString2);
/*      */   
/*      */   public static native boolean dragFloat(String paramString1, float[] paramArrayOffloat, float paramFloat1, float paramFloat2, float paramFloat3, String paramString2, int paramInt);
/*      */   
/*      */   public static native boolean dragFloat2(String paramString, float[] paramArrayOffloat);
/*      */   
/*      */   public static native boolean dragFloat2(String paramString, float[] paramArrayOffloat, float paramFloat);
/*      */   
/*      */   public static native boolean dragFloat2(String paramString, float[] paramArrayOffloat, float paramFloat1, float paramFloat2);
/*      */   
/*      */   public static native boolean dragFloat2(String paramString, float[] paramArrayOffloat, float paramFloat1, float paramFloat2, float paramFloat3);
/*      */   
/*      */   public static native boolean dragFloat2(String paramString1, float[] paramArrayOffloat, float paramFloat1, float paramFloat2, float paramFloat3, String paramString2);
/*      */   
/*      */   public static native boolean dragFloat2(String paramString1, float[] paramArrayOffloat, float paramFloat1, float paramFloat2, float paramFloat3, String paramString2, int paramInt);
/*      */   
/*      */   public static native boolean dragFloat3(String paramString, float[] paramArrayOffloat);
/*      */   
/*      */   public static native boolean dragFloat3(String paramString, float[] paramArrayOffloat, float paramFloat);
/*      */   
/*      */   public static native boolean dragFloat3(String paramString, float[] paramArrayOffloat, float paramFloat1, float paramFloat2);
/*      */   
/*      */   public static native boolean dragFloat3(String paramString, float[] paramArrayOffloat, float paramFloat1, float paramFloat2, float paramFloat3);
/*      */   
/*      */   public static native boolean dragFloat3(String paramString1, float[] paramArrayOffloat, float paramFloat1, float paramFloat2, float paramFloat3, String paramString2);
/*      */   
/*      */   public static native boolean dragFloat3(String paramString1, float[] paramArrayOffloat, float paramFloat1, float paramFloat2, float paramFloat3, String paramString2, int paramInt);
/*      */   
/*      */   public static native boolean dragFloat4(String paramString, float[] paramArrayOffloat);
/*      */   
/*      */   public static native boolean dragFloat4(String paramString, float[] paramArrayOffloat, float paramFloat);
/*      */   
/*      */   public static native boolean dragFloat4(String paramString, float[] paramArrayOffloat, float paramFloat1, float paramFloat2);
/*      */   
/*      */   public static native boolean dragFloat4(String paramString, float[] paramArrayOffloat, float paramFloat1, float paramFloat2, float paramFloat3);
/*      */   
/*      */   public static native boolean dragFloat4(String paramString1, float[] paramArrayOffloat, float paramFloat1, float paramFloat2, float paramFloat3, String paramString2);
/*      */   
/*      */   public static native boolean dragFloat4(String paramString1, float[] paramArrayOffloat, float paramFloat1, float paramFloat2, float paramFloat3, String paramString2, int paramInt);
/*      */   
/*      */   public static native boolean dragFloatRange2(String paramString, float[] paramArrayOffloat1, float[] paramArrayOffloat2);
/*      */   
/*      */   public static native boolean dragFloatRange2(String paramString, float[] paramArrayOffloat1, float[] paramArrayOffloat2, float paramFloat);
/*      */   
/*      */   public static native boolean dragFloatRange2(String paramString, float[] paramArrayOffloat1, float[] paramArrayOffloat2, float paramFloat1, float paramFloat2);
/*      */   
/*      */   public static native boolean dragFloatRange2(String paramString, float[] paramArrayOffloat1, float[] paramArrayOffloat2, float paramFloat1, float paramFloat2, float paramFloat3);
/*      */   
/*      */   public static native boolean dragFloatRange2(String paramString1, float[] paramArrayOffloat1, float[] paramArrayOffloat2, float paramFloat1, float paramFloat2, float paramFloat3, String paramString2);
/*      */   
/*      */   public static native boolean dragFloatRange2(String paramString1, float[] paramArrayOffloat1, float[] paramArrayOffloat2, float paramFloat1, float paramFloat2, float paramFloat3, String paramString2, String paramString3);
/*      */   
/*      */   public static native boolean dragFloatRange2(String paramString1, float[] paramArrayOffloat1, float[] paramArrayOffloat2, float paramFloat1, float paramFloat2, float paramFloat3, String paramString2, String paramString3, int paramInt);
/*      */   
/*      */   public static native boolean dragInt(String paramString, int[] paramArrayOfint);
/*      */   
/*      */   public static native boolean dragInt(String paramString, int[] paramArrayOfint, float paramFloat);
/*      */   
/*      */   public static native boolean dragInt(String paramString, int[] paramArrayOfint, float paramFloat1, float paramFloat2);
/*      */   
/*      */   public static native boolean dragInt(String paramString, int[] paramArrayOfint, float paramFloat1, float paramFloat2, float paramFloat3);
/*      */   
/*      */   public static native boolean dragInt(String paramString1, int[] paramArrayOfint, float paramFloat1, float paramFloat2, float paramFloat3, String paramString2);
/*      */   
/*      */   public static native boolean dragInt2(String paramString, int[] paramArrayOfint);
/*      */   
/*      */   public static native boolean dragInt2(String paramString, int[] paramArrayOfint, float paramFloat);
/*      */   
/*      */   public static native boolean dragInt2(String paramString, int[] paramArrayOfint, float paramFloat1, float paramFloat2);
/*      */   
/*      */   public static native boolean dragInt2(String paramString, int[] paramArrayOfint, float paramFloat1, float paramFloat2, float paramFloat3);
/*      */   
/*      */   public static native boolean dragInt2(String paramString1, int[] paramArrayOfint, float paramFloat1, float paramFloat2, float paramFloat3, String paramString2);
/*      */   
/*      */   public static native boolean dragInt3(String paramString, int[] paramArrayOfint);
/*      */   
/*      */   public static native boolean dragInt3(String paramString, int[] paramArrayOfint, float paramFloat);
/*      */   
/*      */   public static native boolean dragInt3(String paramString, int[] paramArrayOfint, float paramFloat1, float paramFloat2);
/*      */   
/*      */   public static native boolean dragInt3(String paramString, int[] paramArrayOfint, float paramFloat1, float paramFloat2, float paramFloat3);
/*      */   
/*      */   public static native boolean dragInt3(String paramString1, int[] paramArrayOfint, float paramFloat1, float paramFloat2, float paramFloat3, String paramString2);
/*      */   
/*      */   public static native boolean dragInt4(String paramString, int[] paramArrayOfint);
/*      */   
/*      */   public static native boolean dragInt4(String paramString, int[] paramArrayOfint, float paramFloat);
/*      */   
/*      */   public static native boolean dragInt4(String paramString, int[] paramArrayOfint, float paramFloat1, float paramFloat2);
/*      */   
/*      */   public static native boolean dragInt4(String paramString, int[] paramArrayOfint, float paramFloat1, float paramFloat2, float paramFloat3);
/*      */   
/*      */   public static native boolean dragInt4(String paramString1, int[] paramArrayOfint, float paramFloat1, float paramFloat2, float paramFloat3, String paramString2);
/*      */   
/*      */   public static native boolean dragIntRange2(String paramString, int[] paramArrayOfint1, int[] paramArrayOfint2);
/*      */   
/*      */   public static native boolean dragIntRange2(String paramString, int[] paramArrayOfint1, int[] paramArrayOfint2, float paramFloat);
/*      */   
/*      */   public static native boolean dragIntRange2(String paramString, int[] paramArrayOfint1, int[] paramArrayOfint2, float paramFloat1, float paramFloat2);
/*      */   
/*      */   public static native boolean dragIntRange2(String paramString, int[] paramArrayOfint1, int[] paramArrayOfint2, float paramFloat1, float paramFloat2, float paramFloat3);
/*      */   
/*      */   public static native boolean dragIntRange2(String paramString1, int[] paramArrayOfint1, int[] paramArrayOfint2, float paramFloat1, float paramFloat2, float paramFloat3, String paramString2);
/*      */   
/*      */   public static native boolean dragIntRange2(String paramString1, int[] paramArrayOfint1, int[] paramArrayOfint2, float paramFloat1, float paramFloat2, float paramFloat3, String paramString2, String paramString3);
/*      */   
/*      */   private static native boolean nDragScalar(String paramString, int paramInt, int[] paramArrayOfint, float paramFloat);
/*      */   
/*      */   private static native boolean nDragScalar(String paramString, int paramInt1, int[] paramArrayOfint, float paramFloat, int paramInt2);
/*      */   
/*      */   private static native boolean nDragScalar(String paramString, int paramInt1, int[] paramArrayOfint, float paramFloat, int paramInt2, int paramInt3);
/*      */   
/*      */   private static native boolean nDragScalar(String paramString1, int paramInt1, int[] paramArrayOfint, float paramFloat, int paramInt2, int paramInt3, String paramString2, int paramInt4);
/*      */   
/*      */   private static native boolean nDragScalar(String paramString, int paramInt, float[] paramArrayOffloat, float paramFloat);
/*      */   
/*      */   private static native boolean nDragScalar(String paramString, int paramInt, float[] paramArrayOffloat, float paramFloat1, float paramFloat2);
/*      */   
/*      */   private static native boolean nDragScalar(String paramString, int paramInt, float[] paramArrayOffloat, float paramFloat1, float paramFloat2, float paramFloat3);
/*      */   
/*      */   private static native boolean nDragScalar(String paramString1, int paramInt1, float[] paramArrayOffloat, float paramFloat1, float paramFloat2, float paramFloat3, String paramString2, int paramInt2);
/*      */   
/*      */   private static native boolean nDragScalar(String paramString, int paramInt, double[] paramArrayOfdouble, float paramFloat);
/*      */   
/*      */   private static native boolean nDragScalar(String paramString, int paramInt, double[] paramArrayOfdouble, float paramFloat, double paramDouble);
/*      */   
/*      */   private static native boolean nDragScalar(String paramString, int paramInt, double[] paramArrayOfdouble, float paramFloat, double paramDouble1, double paramDouble2);
/*      */   
/*      */   private static native boolean nDragScalar(String paramString1, int paramInt1, double[] paramArrayOfdouble, float paramFloat, double paramDouble1, double paramDouble2, String paramString2, int paramInt2);
/*      */   
/*      */   private static native boolean nDragScalar(String paramString, int paramInt, long[] paramArrayOflong, float paramFloat);
/*      */   
/*      */   private static native boolean nDragScalar(String paramString, int paramInt, long[] paramArrayOflong, float paramFloat, long paramLong);
/*      */   
/*      */   private static native boolean nDragScalar(String paramString, int paramInt, long[] paramArrayOflong, float paramFloat, long paramLong1, long paramLong2);
/*      */   
/*      */   private static native boolean nDragScalar(String paramString1, int paramInt1, long[] paramArrayOflong, float paramFloat, long paramLong1, long paramLong2, String paramString2, int paramInt2);
/*      */   
/*      */   private static native boolean nDragScalar(String paramString, int paramInt, short[] paramArrayOfshort, float paramFloat);
/*      */   
/*      */   private static native boolean nDragScalar(String paramString, int paramInt, short[] paramArrayOfshort, float paramFloat, short paramShort);
/*      */   
/*      */   private static native boolean nDragScalar(String paramString, int paramInt, short[] paramArrayOfshort, float paramFloat, short paramShort1, short paramShort2);
/*      */   
/*      */   private static native boolean nDragScalar(String paramString1, int paramInt1, short[] paramArrayOfshort, float paramFloat, short paramShort1, short paramShort2, String paramString2, int paramInt2);
/*      */   
/*      */   private static native boolean nDragScalarN(String paramString, int paramInt1, int[] paramArrayOfint, int paramInt2, float paramFloat);
/*      */   
/*      */   private static native boolean nDragScalarN(String paramString, int paramInt1, int[] paramArrayOfint, int paramInt2, float paramFloat, int paramInt3);
/*      */   
/*      */   private static native boolean nDragScalarN(String paramString, int paramInt1, int[] paramArrayOfint, int paramInt2, float paramFloat, int paramInt3, int paramInt4);
/*      */   
/*      */   private static native boolean nDragScalarN(String paramString1, int paramInt1, int[] paramArrayOfint, int paramInt2, float paramFloat, int paramInt3, int paramInt4, String paramString2, int paramInt5);
/*      */   
/*      */   private static native boolean nDragScalarN(String paramString, int paramInt1, float[] paramArrayOffloat, int paramInt2, float paramFloat);
/*      */   
/*      */   private static native boolean nDragScalarN(String paramString, int paramInt1, float[] paramArrayOffloat, int paramInt2, float paramFloat1, float paramFloat2);
/*      */   
/*      */   private static native boolean nDragScalarN(String paramString, int paramInt1, float[] paramArrayOffloat, int paramInt2, float paramFloat1, float paramFloat2, float paramFloat3);
/*      */   
/*      */   private static native boolean nDragScalarN(String paramString1, int paramInt1, float[] paramArrayOffloat, int paramInt2, float paramFloat1, float paramFloat2, float paramFloat3, String paramString2, int paramInt3);
/*      */   
/*      */   private static native boolean nDragScalarN(String paramString, int paramInt1, double[] paramArrayOfdouble, int paramInt2, float paramFloat);
/*      */   
/*      */   private static native boolean nDragScalarN(String paramString, int paramInt1, double[] paramArrayOfdouble, int paramInt2, float paramFloat, double paramDouble);
/*      */   
/*      */   private static native boolean nDragScalarN(String paramString, int paramInt1, double[] paramArrayOfdouble, int paramInt2, float paramFloat, double paramDouble1, double paramDouble2);
/*      */   
/*      */   private static native boolean nDragScalarN(String paramString1, int paramInt1, double[] paramArrayOfdouble, int paramInt2, float paramFloat, double paramDouble1, double paramDouble2, String paramString2, int paramInt3);
/*      */   
/*      */   private static native boolean nDragScalarN(String paramString, int paramInt1, long[] paramArrayOflong, int paramInt2, float paramFloat);
/*      */   
/*      */   private static native boolean nDragScalarN(String paramString, int paramInt1, long[] paramArrayOflong, int paramInt2, float paramFloat, long paramLong);
/*      */   
/*      */   private static native boolean nDragScalarN(String paramString, int paramInt1, long[] paramArrayOflong, int paramInt2, float paramFloat, long paramLong1, long paramLong2);
/*      */   
/*      */   private static native boolean nDragScalarN(String paramString1, int paramInt1, long[] paramArrayOflong, int paramInt2, float paramFloat, long paramLong1, long paramLong2, String paramString2, int paramInt3);
/*      */   
/*      */   private static native boolean nDragScalarN(String paramString, int paramInt1, short[] paramArrayOfshort, int paramInt2, float paramFloat);
/*      */   
/*      */   private static native boolean nDragScalarN(String paramString, int paramInt1, short[] paramArrayOfshort, int paramInt2, float paramFloat, short paramShort);
/*      */   
/*      */   private static native boolean nDragScalarN(String paramString, int paramInt1, short[] paramArrayOfshort, int paramInt2, float paramFloat, short paramShort1, short paramShort2);
/*      */   
/*      */   private static native boolean nDragScalarN(String paramString1, int paramInt1, short[] paramArrayOfshort, int paramInt2, float paramFloat, short paramShort1, short paramShort2, String paramString2, int paramInt3);
/*      */   
/*      */   public static native boolean sliderFloat(String paramString, float[] paramArrayOffloat, float paramFloat1, float paramFloat2);
/*      */   
/*      */   public static native boolean sliderFloat(String paramString1, float[] paramArrayOffloat, float paramFloat1, float paramFloat2, String paramString2);
/*      */   
/*      */   public static native boolean sliderFloat(String paramString1, float[] paramArrayOffloat, float paramFloat1, float paramFloat2, String paramString2, int paramInt);
/*      */   
/*      */   public static native boolean sliderFloat2(String paramString, float[] paramArrayOffloat, float paramFloat1, float paramFloat2);
/*      */   
/*      */   public static native boolean sliderFloat2(String paramString1, float[] paramArrayOffloat, float paramFloat1, float paramFloat2, String paramString2);
/*      */   
/*      */   public static native boolean sliderFloat2(String paramString1, float[] paramArrayOffloat, float paramFloat1, float paramFloat2, String paramString2, int paramInt);
/*      */   
/*      */   public static native boolean sliderFloat3(String paramString, float[] paramArrayOffloat, float paramFloat1, float paramFloat2);
/*      */   
/*      */   public static native boolean sliderFloat3(String paramString1, float[] paramArrayOffloat, float paramFloat1, float paramFloat2, String paramString2);
/*      */   
/*      */   public static native boolean sliderFloat3(String paramString1, float[] paramArrayOffloat, float paramFloat1, float paramFloat2, String paramString2, int paramInt);
/*      */   
/*      */   public static native boolean sliderFloat4(String paramString, float[] paramArrayOffloat, float paramFloat1, float paramFloat2);
/*      */   
/*      */   public static native boolean sliderFloat4(String paramString1, float[] paramArrayOffloat, float paramFloat1, float paramFloat2, String paramString2);
/*      */   
/*      */   public static native boolean sliderFloat4(String paramString1, float[] paramArrayOffloat, float paramFloat1, float paramFloat2, String paramString2, int paramInt);
/*      */   
/*      */   public static native boolean sliderAngle(String paramString, float[] paramArrayOffloat);
/*      */   
/*      */   public static native boolean sliderAngle(String paramString, float[] paramArrayOffloat, float paramFloat);
/*      */   
/*      */   public static native boolean sliderAngle(String paramString, float[] paramArrayOffloat, float paramFloat1, float paramFloat2);
/*      */   
/*      */   public static native boolean sliderAngle(String paramString1, float[] paramArrayOffloat, float paramFloat1, float paramFloat2, String paramString2);
/*      */   
/*      */   public static native boolean sliderInt(String paramString, int[] paramArrayOfint, int paramInt1, int paramInt2);
/*      */   
/*      */   public static native boolean sliderInt(String paramString1, int[] paramArrayOfint, int paramInt1, int paramInt2, String paramString2);
/*      */   
/*      */   public static native boolean sliderInt2(String paramString, int[] paramArrayOfint, int paramInt1, int paramInt2);
/*      */   
/*      */   public static native boolean sliderInt2(String paramString1, int[] paramArrayOfint, int paramInt1, int paramInt2, String paramString2);
/*      */   
/*      */   public static native boolean sliderInt3(String paramString, int[] paramArrayOfint, int paramInt1, int paramInt2);
/*      */   
/*      */   public static native boolean sliderInt3(String paramString1, int[] paramArrayOfint, int paramInt1, int paramInt2, String paramString2);
/*      */   
/*      */   public static native boolean sliderInt4(String paramString, int[] paramArrayOfint, int paramInt1, int paramInt2);
/*      */   
/*      */   public static native boolean sliderInt4(String paramString1, int[] paramArrayOfint, int paramInt1, int paramInt2, String paramString2);
/*      */   
/*      */   private static native boolean nSliderScalar(String paramString, int paramInt1, int[] paramArrayOfint, int paramInt2, int paramInt3);
/*      */   
/*      */   private static native boolean nSliderScalar(String paramString1, int paramInt1, int[] paramArrayOfint, int paramInt2, int paramInt3, String paramString2, int paramInt4);
/*      */   
/*      */   private static native boolean nSliderScalar(String paramString, int paramInt, float[] paramArrayOffloat, float paramFloat1, float paramFloat2);
/*      */   
/*      */   private static native boolean nSliderScalar(String paramString1, int paramInt1, float[] paramArrayOffloat, float paramFloat1, float paramFloat2, String paramString2, int paramInt2);
/*      */   
/*      */   private static native boolean nSliderScalar(String paramString, int paramInt, long[] paramArrayOflong, long paramLong1, long paramLong2);
/*      */   
/*      */   private static native boolean nSliderScalar(String paramString1, int paramInt1, long[] paramArrayOflong, long paramLong1, long paramLong2, String paramString2, int paramInt2);
/*      */   
/*      */   private static native boolean nSliderScalar(String paramString, int paramInt, double[] paramArrayOfdouble, double paramDouble1, double paramDouble2);
/*      */   
/*      */   private static native boolean nSliderScalar(String paramString1, int paramInt1, double[] paramArrayOfdouble, double paramDouble1, double paramDouble2, String paramString2, int paramInt2);
/*      */   
/*      */   private static native boolean nSliderScalar(String paramString, int paramInt, short[] paramArrayOfshort, short paramShort1, short paramShort2);
/*      */   
/*      */   private static native boolean nSliderScalar(String paramString1, int paramInt1, short[] paramArrayOfshort, short paramShort1, short paramShort2, String paramString2, int paramInt2);
/*      */   
/*      */   private static native boolean nSliderScalarN(String paramString, int paramInt1, int paramInt2, int[] paramArrayOfint, int paramInt3, int paramInt4);
/*      */   
/*      */   private static native boolean nSliderScalarN(String paramString1, int paramInt1, int paramInt2, int[] paramArrayOfint, int paramInt3, int paramInt4, String paramString2, int paramInt5);
/*      */   
/*      */   private static native boolean nSliderScalarN(String paramString, int paramInt1, int paramInt2, float[] paramArrayOffloat, float paramFloat1, float paramFloat2);
/*      */   
/*      */   private static native boolean nSliderScalarN(String paramString1, int paramInt1, int paramInt2, float[] paramArrayOffloat, float paramFloat1, float paramFloat2, String paramString2, int paramInt3);
/*      */   
/*      */   private static native boolean nSliderScalarN(String paramString, int paramInt1, int paramInt2, long[] paramArrayOflong, long paramLong1, long paramLong2);
/*      */   
/*      */   private static native boolean nSliderScalarN(String paramString1, int paramInt1, int paramInt2, long[] paramArrayOflong, long paramLong1, long paramLong2, String paramString2, int paramInt3);
/*      */   
/*      */   private static native boolean nSliderScalarN(String paramString, int paramInt1, int paramInt2, double[] paramArrayOfdouble, double paramDouble1, double paramDouble2);
/*      */   
/*      */   private static native boolean nSliderScalarN(String paramString1, int paramInt1, int paramInt2, double[] paramArrayOfdouble, double paramDouble1, double paramDouble2, String paramString2, int paramInt3);
/*      */   
/*      */   private static native boolean nSliderScalarN(String paramString, int paramInt1, int paramInt2, short[] paramArrayOfshort, short paramShort1, short paramShort2);
/*      */   
/*      */   private static native boolean nSliderScalarN(String paramString1, int paramInt1, int paramInt2, short[] paramArrayOfshort, short paramShort1, short paramShort2, String paramString2, int paramInt3);
/*      */   
/*      */   public static native boolean vSliderFloat(String paramString, float paramFloat1, float paramFloat2, float[] paramArrayOffloat, float paramFloat3, float paramFloat4);
/*      */   
/*      */   public static native boolean vSliderFloat(String paramString1, float paramFloat1, float paramFloat2, float[] paramArrayOffloat, float paramFloat3, float paramFloat4, String paramString2);
/*      */   
/*      */   public static native boolean vSliderFloat(String paramString1, float paramFloat1, float paramFloat2, float[] paramArrayOffloat, float paramFloat3, float paramFloat4, String paramString2, int paramInt);
/*      */   
/*      */   public static native boolean vSliderInt(String paramString, float paramFloat1, float paramFloat2, int[] paramArrayOfint, int paramInt1, int paramInt2);
/*      */   
/*      */   public static native boolean vSliderInt(String paramString1, float paramFloat1, float paramFloat2, int[] paramArrayOfint, int paramInt1, int paramInt2, String paramString2);
/*      */   
/*      */   private static native boolean nVSliderScalar(String paramString, float paramFloat1, float paramFloat2, int paramInt1, int[] paramArrayOfint, int paramInt2, int paramInt3);
/*      */   
/*      */   private static native boolean nVSliderScalar(String paramString1, float paramFloat1, float paramFloat2, int paramInt1, int[] paramArrayOfint, int paramInt2, int paramInt3, String paramString2, int paramInt4);
/*      */   
/*      */   private static native boolean nVSliderScalar(String paramString, float paramFloat1, float paramFloat2, int paramInt, float[] paramArrayOffloat, float paramFloat3, float paramFloat4);
/*      */   
/*      */   private static native boolean nVSliderScalar(String paramString1, float paramFloat1, float paramFloat2, int paramInt1, float[] paramArrayOffloat, float paramFloat3, float paramFloat4, String paramString2, int paramInt2);
/*      */   
/*      */   private static native boolean nVSliderScalar(String paramString, float paramFloat1, float paramFloat2, int paramInt, long[] paramArrayOflong, long paramLong1, long paramLong2);
/*      */   
/*      */   private static native boolean nVSliderScalar(String paramString1, float paramFloat1, float paramFloat2, int paramInt1, long[] paramArrayOflong, long paramLong1, long paramLong2, String paramString2, int paramInt2);
/*      */   
/*      */   private static native boolean nVSliderScalar(String paramString, float paramFloat1, float paramFloat2, int paramInt, double[] paramArrayOfdouble, double paramDouble1, double paramDouble2);
/*      */   
/*      */   private static native boolean nVSliderScalar(String paramString1, float paramFloat1, float paramFloat2, int paramInt1, double[] paramArrayOfdouble, double paramDouble1, double paramDouble2, String paramString2, int paramInt2);
/*      */   
/*      */   private static native boolean nVSliderScalar(String paramString, float paramFloat1, float paramFloat2, int paramInt, short[] paramArrayOfshort, short paramShort1, short paramShort2);
/*      */   
/*      */   private static native boolean nVSliderScalar(String paramString1, float paramFloat1, float paramFloat2, int paramInt1, short[] paramArrayOfshort, short paramShort1, short paramShort2, String paramString2, int paramInt2);
/*      */   
/*      */   private static native void nInitInputTextData();
/*      */   
/*      */   private static native boolean nInputText(boolean paramBoolean1, boolean paramBoolean2, String paramString1, String paramString2, ImString paramImString, byte[] paramArrayOfbyte, int paramInt1, float paramFloat1, float paramFloat2, int paramInt2, ImString.InputData paramInputData, String paramString3, ImGuiInputTextCallback paramImGuiInputTextCallback);
/*      */   
/*      */   private static native boolean nInputFloat(String paramString1, float[] paramArrayOffloat, float paramFloat1, float paramFloat2, String paramString2, int paramInt);
/*      */   
/*      */   public static native boolean inputFloat2(String paramString, float[] paramArrayOffloat);
/*      */   
/*      */   public static native boolean inputFloat2(String paramString1, float[] paramArrayOffloat, String paramString2);
/*      */   
/*      */   public static native boolean inputFloat2(String paramString1, float[] paramArrayOffloat, String paramString2, int paramInt);
/*      */   
/*      */   public static native boolean inputFloat3(String paramString, float[] paramArrayOffloat);
/*      */   
/*      */   public static native boolean inputFloat3(String paramString1, float[] paramArrayOffloat, String paramString2);
/*      */   
/*      */   public static native boolean inputFloat3(String paramString1, float[] paramArrayOffloat, String paramString2, int paramInt);
/*      */   
/*      */   public static native boolean inputFloat4(String paramString, float[] paramArrayOffloat);
/*      */   
/*      */   public static native boolean inputFloat4(String paramString1, float[] paramArrayOffloat, String paramString2);
/*      */   
/*      */   public static native boolean inputFloat4(String paramString1, float[] paramArrayOffloat, String paramString2, int paramInt);
/*      */   
/*      */   private static native boolean nInputInt(String paramString, int[] paramArrayOfint, int paramInt1, int paramInt2, int paramInt3);
/*      */   
/*      */   public static native boolean inputInt2(String paramString, int[] paramArrayOfint);
/*      */   
/*      */   public static native boolean inputInt2(String paramString, int[] paramArrayOfint, int paramInt);
/*      */   
/*      */   public static native boolean inputInt3(String paramString, int[] paramArrayOfint);
/*      */   
/*      */   public static native boolean inputInt3(String paramString, int[] paramArrayOfint, int paramInt);
/*      */   
/*      */   public static native boolean inputInt4(String paramString, int[] paramArrayOfint);
/*      */   
/*      */   public static native boolean inputInt4(String paramString, int[] paramArrayOfint, int paramInt);
/*      */   
/*      */   private static native boolean nInputDouble(String paramString1, double[] paramArrayOfdouble, double paramDouble1, double paramDouble2, String paramString2, int paramInt);
/*      */   
/*      */   private static native boolean nInputScalar(String paramString, int paramInt, int[] paramArrayOfint);
/*      */   
/*      */   private static native boolean nInputScalar(String paramString, int paramInt1, int[] paramArrayOfint, int paramInt2);
/*      */   
/*      */   private static native boolean nInputScalar(String paramString, int paramInt1, int[] paramArrayOfint, int paramInt2, int paramInt3);
/*      */   
/*      */   private static native boolean nInputScalar(String paramString1, int paramInt1, int[] paramArrayOfint, int paramInt2, int paramInt3, String paramString2);
/*      */   
/*      */   private static native boolean nInputScalar(String paramString1, int paramInt1, int[] paramArrayOfint, int paramInt2, int paramInt3, String paramString2, int paramInt4);
/*      */   
/*      */   private static native boolean nInputScalar(String paramString, int paramInt, float[] paramArrayOffloat);
/*      */   
/*      */   private static native boolean nInputScalar(String paramString, int paramInt, float[] paramArrayOffloat, float paramFloat);
/*      */   
/*      */   private static native boolean nInputScalar(String paramString, int paramInt, float[] paramArrayOffloat, float paramFloat1, float paramFloat2);
/*      */   
/*      */   private static native boolean nInputScalar(String paramString1, int paramInt, float[] paramArrayOffloat, float paramFloat1, float paramFloat2, String paramString2);
/*      */   
/*      */   private static native boolean nInputScalar(String paramString1, int paramInt1, float[] paramArrayOffloat, float paramFloat1, float paramFloat2, String paramString2, int paramInt2);
/*      */   
/*      */   private static native boolean nInputScalar(String paramString, int paramInt, long[] paramArrayOflong);
/*      */   
/*      */   private static native boolean nInputScalar(String paramString, int paramInt, long[] paramArrayOflong, long paramLong);
/*      */   
/*      */   private static native boolean nInputScalar(String paramString, int paramInt, long[] paramArrayOflong, long paramLong1, long paramLong2);
/*      */   
/*      */   private static native boolean nInputScalar(String paramString1, int paramInt, long[] paramArrayOflong, long paramLong1, long paramLong2, String paramString2);
/*      */   
/*      */   private static native boolean nInputScalar(String paramString1, int paramInt1, long[] paramArrayOflong, long paramLong1, long paramLong2, String paramString2, int paramInt2);
/*      */   
/*      */   private static native boolean nInputScalar(String paramString, int paramInt, double[] paramArrayOfdouble);
/*      */   
/*      */   private static native boolean nInputScalar(String paramString, int paramInt, double[] paramArrayOfdouble, double paramDouble);
/*      */   
/*      */   private static native boolean nInputScalar(String paramString, int paramInt, double[] paramArrayOfdouble, double paramDouble1, double paramDouble2);
/*      */   
/*      */   private static native boolean nInputScalar(String paramString1, int paramInt, double[] paramArrayOfdouble, double paramDouble1, double paramDouble2, String paramString2);
/*      */   
/*      */   private static native boolean nInputScalar(String paramString1, int paramInt1, double[] paramArrayOfdouble, double paramDouble1, double paramDouble2, String paramString2, int paramInt2);
/*      */   
/*      */   private static native boolean nInputScalar(String paramString, int paramInt, short[] paramArrayOfshort);
/*      */   
/*      */   private static native boolean nInputScalar(String paramString, int paramInt, short[] paramArrayOfshort, short paramShort);
/*      */   
/*      */   private static native boolean nInputScalar(String paramString, int paramInt, short[] paramArrayOfshort, short paramShort1, short paramShort2);
/*      */   
/*      */   private static native boolean nInputScalar(String paramString1, int paramInt, short[] paramArrayOfshort, short paramShort1, short paramShort2, String paramString2);
/*      */   
/*      */   private static native boolean nInputScalar(String paramString1, int paramInt1, short[] paramArrayOfshort, short paramShort1, short paramShort2, String paramString2, int paramInt2);
/*      */   
/*      */   private static native boolean nInputScalarN(String paramString, int paramInt1, int[] paramArrayOfint, int paramInt2);
/*      */   
/*      */   private static native boolean nInputScalarN(String paramString, int paramInt1, int[] paramArrayOfint, int paramInt2, int paramInt3);
/*      */   
/*      */   private static native boolean nInputScalarN(String paramString, int paramInt1, int[] paramArrayOfint, int paramInt2, int paramInt3, int paramInt4);
/*      */   
/*      */   private static native boolean nInputScalarN(String paramString1, int paramInt1, int[] paramArrayOfint, int paramInt2, int paramInt3, int paramInt4, String paramString2);
/*      */   
/*      */   private static native boolean nInputScalarN(String paramString1, int paramInt1, int[] paramArrayOfint, int paramInt2, int paramInt3, int paramInt4, String paramString2, int paramInt5);
/*      */   
/*      */   private static native boolean nInputScalarN(String paramString, int paramInt1, float[] paramArrayOffloat, int paramInt2);
/*      */   
/*      */   private static native boolean nInputScalarN(String paramString, int paramInt1, float[] paramArrayOffloat, int paramInt2, float paramFloat);
/*      */   
/*      */   private static native boolean nInputScalarN(String paramString, int paramInt1, float[] paramArrayOffloat, int paramInt2, float paramFloat1, float paramFloat2);
/*      */   
/*      */   private static native boolean nInputScalarN(String paramString1, int paramInt1, float[] paramArrayOffloat, int paramInt2, float paramFloat1, float paramFloat2, String paramString2);
/*      */   
/*      */   private static native boolean nInputScalarN(String paramString1, int paramInt1, float[] paramArrayOffloat, int paramInt2, float paramFloat1, float paramFloat2, String paramString2, int paramInt3);
/*      */   
/*      */   private static native boolean nInputScalarN(String paramString, int paramInt1, long[] paramArrayOflong, int paramInt2);
/*      */   
/*      */   private static native boolean nInputScalarN(String paramString, int paramInt1, long[] paramArrayOflong, int paramInt2, long paramLong);
/*      */   
/*      */   private static native boolean nInputScalarN(String paramString, int paramInt1, long[] paramArrayOflong, int paramInt2, long paramLong1, long paramLong2);
/*      */   
/*      */   private static native boolean nInputScalarN(String paramString1, int paramInt1, long[] paramArrayOflong, int paramInt2, long paramLong1, long paramLong2, String paramString2);
/*      */   
/*      */   private static native boolean nInputScalarN(String paramString1, int paramInt1, long[] paramArrayOflong, int paramInt2, long paramLong1, long paramLong2, String paramString2, int paramInt3);
/*      */   
/*      */   private static native boolean nInputScalarN(String paramString, int paramInt1, double[] paramArrayOfdouble, int paramInt2);
/*      */   
/*      */   private static native boolean nInputScalarN(String paramString, int paramInt1, double[] paramArrayOfdouble, int paramInt2, double paramDouble);
/*      */   
/*      */   private static native boolean nInputScalarN(String paramString, int paramInt1, double[] paramArrayOfdouble, int paramInt2, double paramDouble1, double paramDouble2);
/*      */   
/*      */   private static native boolean nInputScalarN(String paramString1, int paramInt1, double[] paramArrayOfdouble, int paramInt2, double paramDouble1, double paramDouble2, String paramString2);
/*      */   
/*      */   private static native boolean nInputScalarN(String paramString1, int paramInt1, double[] paramArrayOfdouble, int paramInt2, double paramDouble1, double paramDouble2, String paramString2, int paramInt3);
/*      */   
/*      */   private static native boolean nInputScalarN(String paramString, int paramInt1, short[] paramArrayOfshort, int paramInt2);
/*      */   
/*      */   private static native boolean nInputScalarN(String paramString, int paramInt1, short[] paramArrayOfshort, int paramInt2, short paramShort);
/*      */   
/*      */   private static native boolean nInputScalarN(String paramString, int paramInt1, short[] paramArrayOfshort, int paramInt2, short paramShort1, short paramShort2);
/*      */   
/*      */   private static native boolean nInputScalarN(String paramString1, int paramInt1, short[] paramArrayOfshort, int paramInt2, short paramShort1, short paramShort2, String paramString2);
/*      */   
/*      */   private static native boolean nInputScalarN(String paramString1, int paramInt1, short[] paramArrayOfshort, int paramInt2, short paramShort1, short paramShort2, String paramString2, int paramInt3);
/*      */   
/*      */   public static native boolean colorEdit3(String paramString, float[] paramArrayOffloat);
/*      */   
/*      */   public static native boolean colorEdit3(String paramString, float[] paramArrayOffloat, int paramInt);
/*      */   
/*      */   public static native boolean colorEdit4(String paramString, float[] paramArrayOffloat);
/*      */   
/*      */   public static native boolean colorEdit4(String paramString, float[] paramArrayOffloat, int paramInt);
/*      */   
/*      */   public static native boolean colorPicker3(String paramString, float[] paramArrayOffloat);
/*      */   
/*      */   public static native boolean colorPicker3(String paramString, float[] paramArrayOffloat, int paramInt);
/*      */   
/*      */   public static native boolean colorPicker4(String paramString, float[] paramArrayOffloat);
/*      */   
/*      */   public static native boolean colorPicker4(String paramString, float[] paramArrayOffloat, int paramInt);
/*      */   
/*      */   public static native boolean colorPicker4(String paramString, float[] paramArrayOffloat, int paramInt, float paramFloat);
/*      */   
/*      */   public static native boolean colorButton(String paramString, float[] paramArrayOffloat);
/*      */   
/*      */   public static native boolean colorButton(String paramString, float[] paramArrayOffloat, int paramInt);
/*      */   
/*      */   public static native boolean colorButton(String paramString, float[] paramArrayOffloat, int paramInt, float paramFloat1, float paramFloat2);
/*      */   
/*      */   public static native void setColorEditOptions(int paramInt);
/*      */   
/*      */   public static native boolean treeNode(String paramString);
/*      */   
/*      */   public static native boolean treeNode(String paramString1, String paramString2);
/*      */   
/*      */   public static native boolean treeNode(long paramLong, String paramString);
/*      */   
/*      */   public static native boolean treeNodeEx(String paramString);
/*      */   
/*      */   public static native boolean treeNodeEx(String paramString, int paramInt);
/*      */   
/*      */   public static native boolean treeNodeEx(String paramString1, int paramInt, String paramString2);
/*      */   
/*      */   public static native boolean treeNodeEx(long paramLong, int paramInt, String paramString);
/*      */   
/*      */   public static native void treePush();
/*      */   
/*      */   public static native void treePush(String paramString);
/*      */   
/*      */   public static native void treePush(long paramLong);
/*      */   
/*      */   public static native void treePop();
/*      */   
/*      */   public static native float getTreeNodeToLabelSpacing();
/*      */   
/*      */   public static native boolean collapsingHeader(String paramString);
/*      */   
/*      */   public static native boolean collapsingHeader(String paramString, int paramInt);
/*      */   
/*      */   private static native boolean nCollapsingHeader(String paramString, boolean[] paramArrayOfboolean, int paramInt);
/*      */   
/*      */   public static native void setNextItemOpen(boolean paramBoolean);
/*      */   
/*      */   public static native void setNextItemOpen(boolean paramBoolean, int paramInt);
/*      */   
/*      */   public static native boolean selectable(String paramString);
/*      */   
/*      */   public static native boolean selectable(String paramString, boolean paramBoolean);
/*      */   
/*      */   public static native boolean selectable(String paramString, boolean paramBoolean, int paramInt);
/*      */   
/*      */   public static native boolean selectable(String paramString, boolean paramBoolean, int paramInt, float paramFloat1, float paramFloat2);
/*      */   
/*      */   private static native boolean nSelectable(String paramString, boolean[] paramArrayOfboolean, int paramInt, float paramFloat1, float paramFloat2);
/*      */   
/*      */   public static native boolean beginListBox(String paramString);
/*      */   
/*      */   public static native boolean beginListBox(String paramString, float paramFloat1, float paramFloat2);
/*      */   
/*      */   public static native void endListBox();
/*      */   
/*      */   private static native boolean nListBox(String paramString, int[] paramArrayOfint, String[] paramArrayOfString, int paramInt1, int paramInt2);
/*      */   
/*      */   public static native void plotLines(String paramString, float[] paramArrayOffloat, int paramInt);
/*      */   
/*      */   public static native void plotLines(String paramString, float[] paramArrayOffloat, int paramInt1, int paramInt2);
/*      */   
/*      */   public static native void plotLines(String paramString1, float[] paramArrayOffloat, int paramInt1, int paramInt2, String paramString2);
/*      */   
/*      */   public static native void plotLines(String paramString1, float[] paramArrayOffloat, int paramInt1, int paramInt2, String paramString2, float paramFloat);
/*      */   
/*      */   public static native void plotLines(String paramString1, float[] paramArrayOffloat, int paramInt1, int paramInt2, String paramString2, float paramFloat1, float paramFloat2);
/*      */   
/*      */   public static native void plotLines(String paramString1, float[] paramArrayOffloat, int paramInt1, int paramInt2, String paramString2, float paramFloat1, float paramFloat2, float paramFloat3, float paramFloat4);
/*      */   
/*      */   public static native void plotLines(String paramString1, float[] paramArrayOffloat, int paramInt1, int paramInt2, String paramString2, float paramFloat1, float paramFloat2, float paramFloat3, float paramFloat4, int paramInt3);
/*      */   
/*      */   public static native void plotHistogram(String paramString, float[] paramArrayOffloat, int paramInt);
/*      */   
/*      */   public static native void plotHistogram(String paramString, float[] paramArrayOffloat, int paramInt1, int paramInt2);
/*      */   
/*      */   public static native void plotHistogram(String paramString1, float[] paramArrayOffloat, int paramInt1, int paramInt2, String paramString2);
/*      */   
/*      */   public static native void plotHistogram(String paramString1, float[] paramArrayOffloat, int paramInt1, int paramInt2, String paramString2, float paramFloat);
/*      */   
/*      */   public static native void plotHistogram(String paramString1, float[] paramArrayOffloat, int paramInt1, int paramInt2, String paramString2, float paramFloat1, float paramFloat2);
/*      */   
/*      */   public static native void plotHistogram(String paramString1, float[] paramArrayOffloat, int paramInt1, int paramInt2, String paramString2, float paramFloat1, float paramFloat2, float paramFloat3, float paramFloat4);
/*      */   
/*      */   public static native void plotHistogram(String paramString1, float[] paramArrayOffloat, int paramInt1, int paramInt2, String paramString2, float paramFloat1, float paramFloat2, float paramFloat3, float paramFloat4, int paramInt3);
/*      */   
/*      */   public static native void value(String paramString, boolean paramBoolean);
/*      */   
/*      */   public static native void value(String paramString, int paramInt);
/*      */   
/*      */   public static native void value(String paramString, long paramLong);
/*      */   
/*      */   public static native void value(String paramString, float paramFloat);
/*      */   
/*      */   public static native void value(String paramString1, float paramFloat, String paramString2);
/*      */   
/*      */   public static native boolean beginMenuBar();
/*      */   
/*      */   public static native void endMenuBar();
/*      */   
/*      */   public static native boolean beginMainMenuBar();
/*      */   
/*      */   public static native void endMainMenuBar();
/*      */   
/*      */   public static native boolean beginMenu(String paramString);
/*      */   
/*      */   public static native boolean beginMenu(String paramString, boolean paramBoolean);
/*      */   
/*      */   public static native void endMenu();
/*      */   
/*      */   public static native boolean menuItem(String paramString);
/*      */   
/*      */   private static native boolean nMenuItem(String paramString1, String paramString2, boolean paramBoolean1, boolean paramBoolean2);
/*      */   
/*      */   private static native boolean nMenuItem(String paramString1, String paramString2, boolean[] paramArrayOfboolean, boolean paramBoolean);
/*      */   
/*      */   public static native void beginTooltip();
/*      */   
/*      */   public static native void endTooltip();
/*      */   
/*      */   public static native void setTooltip(String paramString);
/*      */   
/*      */   public static native boolean beginPopup(String paramString);
/*      */   
/*      */   public static native boolean beginPopup(String paramString, int paramInt);
/*      */   
/*      */   public static native boolean beginPopupModal(String paramString);
/*      */   
/*      */   private static native boolean nBeginPopupModal(String paramString, int paramInt);
/*      */   
/*      */   private static native boolean nBeginPopupModal(String paramString, boolean[] paramArrayOfboolean, int paramInt);
/*      */   
/*      */   public static native void endPopup();
/*      */   
/*      */   public static native void openPopup(String paramString);
/*      */   
/*      */   public static native void openPopup(String paramString, int paramInt);
/*      */   
/*      */   public static native void openPopupOnItemClick();
/*      */   
/*      */   public static native void openPopupOnItemClick(String paramString);
/*      */   
/*      */   public static native void openPopupOnItemClick(int paramInt);
/*      */   
/*      */   public static native void openPopupOnItemClick(String paramString, int paramInt);
/*      */   
/*      */   public static native void closeCurrentPopup();
/*      */   
/*      */   public static native boolean beginPopupContextItem();
/*      */   
/*      */   public static native boolean beginPopupContextItem(String paramString);
/*      */   
/*      */   public static native boolean beginPopupContextItem(int paramInt);
/*      */   
/*      */   public static native boolean beginPopupContextItem(String paramString, int paramInt);
/*      */   
/*      */   public static native boolean beginPopupContextWindow();
/*      */   
/*      */   public static native boolean beginPopupContextWindow(String paramString);
/*      */   
/*      */   public static native boolean beginPopupContextWindow(int paramInt);
/*      */   
/*      */   public static native boolean beginPopupContextWindow(String paramString, int paramInt);
/*      */   
/*      */   public static native boolean beginPopupContextVoid();
/*      */   
/*      */   public static native boolean beginPopupContextVoid(String paramString);
/*      */   
/*      */   public static native boolean beginPopupContextVoid(int paramInt);
/*      */   
/*      */   public static native boolean beginPopupContextVoid(String paramString, int paramInt);
/*      */   
/*      */   public static native boolean isPopupOpen(String paramString);
/*      */   
/*      */   public static native boolean isPopupOpen(String paramString, int paramInt);
/*      */   
/*      */   public static native boolean beginTable(String paramString, int paramInt);
/*      */   
/*      */   public static native boolean beginTable(String paramString, int paramInt1, int paramInt2);
/*      */   
/*      */   public static native boolean beginTable(String paramString, int paramInt1, int paramInt2, float paramFloat1, float paramFloat2);
/*      */   
/*      */   public static native boolean beginTable(String paramString, int paramInt1, int paramInt2, float paramFloat1, float paramFloat2, float paramFloat3);
/*      */   
/*      */   public static native void endTable();
/*      */   
/*      */   public static native void tableNextRow();
/*      */   
/*      */   public static native void tableNextRow(int paramInt);
/*      */   
/*      */   public static native void tableNextRow(int paramInt, float paramFloat);
/*      */   
/*      */   public static native boolean tableNextColumn();
/*      */   
/*      */   public static native boolean tableSetColumnIndex(int paramInt);
/*      */   
/*      */   public static native void tableSetupColumn(String paramString);
/*      */   
/*      */   public static native void tableSetupColumn(String paramString, int paramInt);
/*      */   
/*      */   public static native void tableSetupColumn(String paramString, int paramInt, float paramFloat);
/*      */   
/*      */   public static native void tableSetupColumn(String paramString, int paramInt1, float paramFloat, int paramInt2);
/*      */   
/*      */   public static native void tableSetupScrollFreeze(int paramInt1, int paramInt2);
/*      */   
/*      */   public static native void tableHeadersRow();
/*      */   
/*      */   public static native void tableHeader(String paramString);
/*      */   
/*      */   public static native int tableGetColumnCount();
/*      */   
/*      */   public static native int tableGetColumnIndex();
/*      */   
/*      */   public static native int tableGetRowIndex();
/*      */   
/*      */   public static native String tableGetColumnName();
/*      */   
/*      */   public static native String tableGetColumnName(int paramInt);
/*      */   
/*      */   public static native int tableGetColumnFlags();
/*      */   
/*      */   public static native int tableGetColumnFlags(int paramInt);
/*      */   
/*      */   public static native void tableSetBgColor(int paramInt1, int paramInt2);
/*      */   
/*      */   public static native void tableSetBgColor(int paramInt1, int paramInt2, int paramInt3);
/*      */   
/*      */   public static native void columns();
/*      */   
/*      */   public static native void columns(int paramInt);
/*      */   
/*      */   public static native void columns(int paramInt, String paramString);
/*      */   
/*      */   public static native void columns(int paramInt, String paramString, boolean paramBoolean);
/*      */   
/*      */   public static native void nextColumn();
/*      */   
/*      */   public static native int getColumnIndex();
/*      */   
/*      */   public static native float getColumnWidth();
/*      */   
/*      */   public static native float getColumnWidth(int paramInt);
/*      */   
/*      */   public static native void setColumnWidth(int paramInt, float paramFloat);
/*      */   
/*      */   public static native float getColumnOffset();
/*      */   
/*      */   public static native float getColumnOffset(int paramInt);
/*      */   
/*      */   public static native void setColumnOffset(int paramInt, float paramFloat);
/*      */   
/*      */   public static native int getColumnsCount();
/*      */   
/*      */   public static native boolean beginTabBar(String paramString);
/*      */   
/*      */   public static native boolean beginTabBar(String paramString, int paramInt);
/*      */   
/*      */   public static native void endTabBar();
/*      */   
/*      */   public static native boolean beginTabItem(String paramString);
/*      */   
/*      */   private static native boolean nBeginTabItem(String paramString, int paramInt);
/*      */   
/*      */   private static native boolean nBeginTabItem(String paramString, boolean[] paramArrayOfboolean, int paramInt);
/*      */   
/*      */   public static native void endTabItem();
/*      */   
/*      */   public static native boolean tabItemButton(String paramString);
/*      */   
/*      */   public static native boolean tabItemButton(String paramString, int paramInt);
/*      */   
/*      */   public static native void setTabItemClosed(String paramString);
/*      */   
/*      */   private static native int nDockSpace(int paramInt1, float paramFloat1, float paramFloat2, int paramInt2, long paramLong);
/*      */   
/*      */   private static native int nDockSpaceOverViewport(long paramLong1, int paramInt, long paramLong2);
/*      */   
/*      */   public static native void setNextWindowDockID(int paramInt);
/*      */   
/*      */   public static native void setNextWindowDockID(int paramInt1, int paramInt2);
/*      */   
/*      */   private static native void nSetNextWindowClass(long paramLong);
/*      */   
/*      */   public static native int getWindowDockID();
/*      */   
/*      */   public static native boolean isWindowDocked();
/*      */   
/*      */   public static native void logToTTY();
/*      */   
/*      */   public static native void logToTTY(int paramInt);
/*      */   
/*      */   public static native void logToFile();
/*      */   
/*      */   public static native void logToFile(int paramInt);
/*      */   
/*      */   public static native void logToFile(int paramInt, String paramString);
/*      */   
/*      */   public static native void logToClipboard();
/*      */   
/*      */   public static native void logToClipboard(int paramInt);
/*      */   
/*      */   public static native void logFinish();
/*      */   
/*      */   public static native void logButtons();
/*      */   
/*      */   public static native void logText(String paramString);
/*      */   
/*      */   public static native boolean beginDragDropSource();
/*      */   
/*      */   public static native boolean beginDragDropSource(int paramInt);
/*      */   
/*      */   private static native boolean nSetDragDropPayload(String paramString, byte[] paramArrayOfbyte, int paramInt1, int paramInt2);
/*      */   
/*      */   public static native void endDragDropSource();
/*      */   
/*      */   public static native boolean beginDragDropTarget();
/*      */   
/*      */   private static native boolean nAcceptDragDropPayload(String paramString, int paramInt);
/*      */   
/*      */   public static native void endDragDropTarget();
/*      */   
/*      */   private static native boolean nHasDragDropPayload();
/*      */   
/*      */   private static native boolean nHasDragDropPayload(String paramString);
/*      */   
/*      */   public static native void beginDisabled(boolean paramBoolean);
/*      */   
/*      */   public static native void endDisabled();
/*      */   
/*      */   public static native void pushClipRect(float paramFloat1, float paramFloat2, float paramFloat3, float paramFloat4, boolean paramBoolean);
/*      */   
/*      */   public static native void popClipRect();
/*      */   
/*      */   public static native void setItemDefaultFocus();
/*      */   
/*      */   public static native void setKeyboardFocusHere();
/*      */   
/*      */   public static native void setKeyboardFocusHere(int paramInt);
/*      */   
/*      */   public static native boolean isItemHovered();
/*      */   
/*      */   public static native boolean isItemHovered(int paramInt);
/*      */   
/*      */   public static native boolean isItemActive();
/*      */   
/*      */   public static native boolean isItemFocused();
/*      */   
/*      */   public static native boolean isItemClicked();
/*      */   
/*      */   public static native boolean isItemClicked(int paramInt);
/*      */   
/*      */   public static native boolean isItemVisible();
/*      */   
/*      */   public static native boolean isItemEdited();
/*      */   
/*      */   public static native boolean isItemActivated();
/*      */   
/*      */   public static native boolean isItemDeactivated();
/*      */   
/*      */   public static native boolean isItemDeactivatedAfterEdit();
/*      */   
/*      */   public static native boolean isItemToggledOpen();
/*      */   
/*      */   public static native boolean isAnyItemHovered();
/*      */   
/*      */   public static native boolean isAnyItemActive();
/*      */   
/*      */   public static native boolean isAnyItemFocused();
/*      */   
/*      */   public static native void getItemRectMin(ImVec2 paramImVec2);
/*      */   
/*      */   public static native float getItemRectMinX();
/*      */   
/*      */   public static native float getItemRectMinY();
/*      */   
/*      */   public static native void getItemRectMax(ImVec2 paramImVec2);
/*      */   
/*      */   public static native float getItemRectMaxX();
/*      */   
/*      */   public static native float getItemRectMaxY();
/*      */   
/*      */   public static native void getItemRectSize(ImVec2 paramImVec2);
/*      */   
/*      */   public static native float getItemRectSizeX();
/*      */   
/*      */   public static native float getItemRectSizeY();
/*      */   
/*      */   public static native void setItemAllowOverlap();
/*      */   
/*      */   private static native long nGetMainViewport();
/*      */   
/*      */   public static native boolean isRectVisible(float paramFloat1, float paramFloat2);
/*      */   
/*      */   public static native boolean isRectVisible(float paramFloat1, float paramFloat2, float paramFloat3, float paramFloat4);
/*      */   
/*      */   public static native double getTime();
/*      */   
/*      */   public static native int getFrameCount();
/*      */   
/*      */   private static native long nGetBackgroundDrawList();
/*      */   
/*      */   private static native long nGetForegroundDrawList();
/*      */   
/*      */   private static native long nGetBackgroundDrawList(long paramLong);
/*      */   
/*      */   private static native long nGetForegroundDrawList(long paramLong);
/*      */   
/*      */   public static native String getStyleColorName(int paramInt);
/*      */   
/*      */   private static native void nSetStateStorage(long paramLong);
/*      */   
/*      */   private static native long nGetStateStorage();
/*      */   
/*      */   public static native boolean beginChildFrame(int paramInt, float paramFloat1, float paramFloat2);
/*      */   
/*      */   public static native boolean beginChildFrame(int paramInt1, float paramFloat1, float paramFloat2, int paramInt2);
/*      */   
/*      */   public static native void endChildFrame();
/*      */   
/*      */   public static native void calcTextSize(ImVec2 paramImVec2, String paramString);
/*      */   
/*      */   public static native void calcTextSize(ImVec2 paramImVec2, String paramString, boolean paramBoolean);
/*      */   
/*      */   public static native void calcTextSize(ImVec2 paramImVec2, String paramString, float paramFloat);
/*      */   
/*      */   public static native void calcTextSize(ImVec2 paramImVec2, String paramString, boolean paramBoolean, float paramFloat);
/*      */   
/*      */   public static native void colorConvertU32ToFloat4(int paramInt, ImVec4 paramImVec4);
/*      */   
/*      */   public static native int colorConvertFloat4ToU32(float paramFloat1, float paramFloat2, float paramFloat3, float paramFloat4);
/*      */   
/*      */   public static native void colorConvertRGBtoHSV(float[] paramArrayOffloat1, float[] paramArrayOffloat2);
/*      */   
/*      */   public static native void colorConvertHSVtoRGB(float[] paramArrayOffloat1, float[] paramArrayOffloat2);
/*      */   
/*      */   public static native int getKeyIndex(int paramInt);
/*      */   
/*      */   public static native boolean isKeyDown(int paramInt);
/*      */   
/*      */   public static native boolean isKeyPressed(int paramInt);
/*      */   
/*      */   public static native boolean isKeyPressed(int paramInt, boolean paramBoolean);
/*      */   
/*      */   public static native boolean isKeyReleased(int paramInt);
/*      */   
/*      */   public static native boolean getKeyPressedAmount(int paramInt, float paramFloat1, float paramFloat2);
/*      */   
/*      */   public static native void captureKeyboardFromApp();
/*      */   
/*      */   public static native void captureKeyboardFromApp(boolean paramBoolean);
/*      */   
/*      */   public static native boolean isMouseDown(int paramInt);
/*      */   
/*      */   public static native boolean isAnyMouseDown();
/*      */   
/*      */   public static native boolean isMouseClicked(int paramInt);
/*      */   
/*      */   public static native boolean isMouseClicked(int paramInt, boolean paramBoolean);
/*      */   
/*      */   public static native boolean isMouseDoubleClicked(int paramInt);
/*      */   
/*      */   public static native int getMouseClickedCount(int paramInt);
/*      */   
/*      */   public static native boolean isMouseReleased(int paramInt);
/*      */   
/*      */   public static native boolean isMouseDragging(int paramInt);
/*      */   
/*      */   public static native boolean isMouseDragging(int paramInt, float paramFloat);
/*      */   
/*      */   public static native boolean isMouseHoveringRect(float paramFloat1, float paramFloat2, float paramFloat3, float paramFloat4);
/*      */   
/*      */   public static native boolean isMouseHoveringRect(float paramFloat1, float paramFloat2, float paramFloat3, float paramFloat4, boolean paramBoolean);
/*      */   
/*      */   public static native boolean isMousePosValid();
/*      */   
/*      */   public static native boolean isMousePosValid(float paramFloat1, float paramFloat2);
/*      */   
/*      */   public static native void getMousePos(ImVec2 paramImVec2);
/*      */   
/*      */   public static native float getMousePosX();
/*      */   
/*      */   public static native float getMousePosY();
/*      */   
/*      */   public static native void getMousePosOnOpeningCurrentPopup(ImVec2 paramImVec2);
/*      */   
/*      */   public static native float getMousePosOnOpeningCurrentPopupX();
/*      */   
/*      */   public static native float getMousePosOnOpeningCurrentPopupY();
/*      */   
/*      */   public static native void getMouseDragDelta(ImVec2 paramImVec2);
/*      */   
/*      */   public static native float getMouseDragDeltaX();
/*      */   
/*      */   public static native float getMouseDragDeltaY();
/*      */   
/*      */   public static native void getMouseDragDelta(ImVec2 paramImVec2, int paramInt);
/*      */   
/*      */   public static native float getMouseDragDeltaX(int paramInt);
/*      */   
/*      */   public static native float getMouseDragDeltaY(int paramInt);
/*      */   
/*      */   public static native void getMouseDragDelta(ImVec2 paramImVec2, int paramInt, float paramFloat);
/*      */   
/*      */   public static native float getMouseDragDeltaX(int paramInt, float paramFloat);
/*      */   
/*      */   public static native float getMouseDragDeltaY(int paramInt, float paramFloat);
/*      */   
/*      */   public static native void resetMouseDragDelta();
/*      */   
/*      */   public static native void resetMouseDragDelta(int paramInt);
/*      */   
/*      */   public static native int getMouseCursor();
/*      */   
/*      */   public static native void setMouseCursor(int paramInt);
/*      */   
/*      */   public static native void captureMouseFromApp();
/*      */   
/*      */   public static native void captureMouseFromApp(boolean paramBoolean);
/*      */   
/*      */   public static native String getClipboardText();
/*      */   
/*      */   public static native void setClipboardText(String paramString);
/*      */   
/*      */   public static native void loadIniSettingsFromDisk(String paramString);
/*      */   
/*      */   public static native void loadIniSettingsFromMemory(String paramString);
/*      */   
/*      */   public static native void loadIniSettingsFromMemory(String paramString, int paramInt);
/*      */   
/*      */   public static native void saveIniSettingsToDisk(String paramString);
/*      */   
/*      */   public static native String saveIniSettingsToMemory();
/*      */   
/*      */   public static native String saveIniSettingsToMemory(long paramLong);
/*      */   
/*      */   private static native long nGetPlatformIO();
/*      */   
/*      */   public static native void updatePlatformWindows();
/*      */   
/*      */   public static native void renderPlatformWindowsDefault();
/*      */   
/*      */   public static native void destroyPlatformWindows();
/*      */   
/*      */   private static native long nFindViewportByID(int paramInt);
/*      */   
/*      */   private static native long nFindViewportByPlatformHandle(long paramLong);
/*      */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\imgui\ImGui.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */