/*      */ package com.moulberry.axiom.editor.windows.clipboard;
/*      */ import com.moulberry.axiom.Axiom;
/*      */ import com.moulberry.axiom.blueprint.Blueprint;
/*      */ import com.moulberry.axiom.blueprint.BlueprintHeader;
/*      */ import com.moulberry.axiom.blueprint.BlueprintIo;
/*      */ import com.moulberry.axiom.blueprint.RawBlueprint;
/*      */ import com.moulberry.axiom.blueprint.ServerBlueprintRegistry;
/*      */ import com.moulberry.axiom.configuration.AxiomConfig;
/*      */ import com.moulberry.axiom.core_rendering.AxiomGpuTexture;
/*      */ import com.moulberry.axiom.editor.EditorUI;
/*      */ import com.moulberry.axiom.editor.EditorWindowType;
/*      */ import com.moulberry.axiom.editor.ImGuiHelper;
/*      */ import com.moulberry.axiom.i18n.AxiomI18n;
/*      */ import com.moulberry.axiom.render.regions.ChunkedBlockRegion;
/*      */ import com.moulberry.axiom.utils.ChatUtils;
/*      */ import com.moulberry.axiom.utils.DynamicTextureSupplier;
/*      */ import com.moulberry.axiom.world_modification.CompressedBlockEntity;
/*      */ import imgui.ImGui;
/*      */ import imgui.ImVec2;
/*      */ import imgui.callback.ImListClipperCallback;
/*      */ import imgui.type.ImString;
/*      */ import it.unimi.dsi.fastutil.longs.Long2ObjectMap;
/*      */ import java.io.BufferedInputStream;
/*      */ import java.io.BufferedReader;
/*      */ import java.io.FileNotFoundException;
/*      */ import java.io.IOException;
/*      */ import java.io.InputStream;
/*      */ import java.io.OutputStream;
/*      */ import java.io.UncheckedIOException;
/*      */ import java.nio.ByteBuffer;
/*      */ import java.nio.file.DirectoryStream;
/*      */ import java.nio.file.FileAlreadyExistsException;
/*      */ import java.nio.file.Files;
/*      */ import java.nio.file.Path;
/*      */ import java.nio.file.StandardWatchEventKinds;
/*      */ import java.nio.file.WatchEvent;
/*      */ import java.nio.file.WatchKey;
/*      */ import java.util.ArrayList;
/*      */ import java.util.HashMap;
/*      */ import java.util.List;
/*      */ import java.util.Map;
/*      */ import java.util.Set;
/*      */ import java.util.function.Predicate;
/*      */ import net.minecraft.class_1011;
/*      */ import net.minecraft.class_1043;
/*      */ import net.minecraft.class_156;
/*      */ import net.minecraft.class_2487;
/*      */ import org.lwjgl.system.MemoryStack;
/*      */ 
/*      */ public class BlueprintBrowserWindow {
/*   51 */   public static final Thumbnail EMPTY_THUMBNAIL = new Thumbnail(null); public static final class Thumbnail extends Record {
/*   52 */     private final DynamicTextureSupplier textureSupplier; public Thumbnail(DynamicTextureSupplier textureSupplier) { this.textureSupplier = textureSupplier; } public final String toString() { // Byte code:
/*      */       //   0: aload_0
/*      */       //   1: <illegal opcode> toString : (Lcom/moulberry/axiom/editor/windows/clipboard/BlueprintBrowserWindow$Thumbnail;)Ljava/lang/String;
/*      */       //   6: areturn
/*      */       // Line number table:
/*      */       //   Java source line number -> byte code offset
/*      */       //   #52	-> 0
/*      */       // Local variable table:
/*      */       //   start	length	slot	name	descriptor
/*      */       //   0	7	0	this	Lcom/moulberry/axiom/editor/windows/clipboard/BlueprintBrowserWindow$Thumbnail; } public final int hashCode() { // Byte code:
/*      */       //   0: aload_0
/*      */       //   1: <illegal opcode> hashCode : (Lcom/moulberry/axiom/editor/windows/clipboard/BlueprintBrowserWindow$Thumbnail;)I
/*      */       //   6: ireturn
/*      */       // Line number table:
/*      */       //   Java source line number -> byte code offset
/*      */       //   #52	-> 0
/*      */       // Local variable table:
/*      */       //   start	length	slot	name	descriptor
/*      */       //   0	7	0	this	Lcom/moulberry/axiom/editor/windows/clipboard/BlueprintBrowserWindow$Thumbnail; } public final boolean equals(Object o) { // Byte code:
/*      */       //   0: aload_0
/*      */       //   1: aload_1
/*      */       //   2: <illegal opcode> equals : (Lcom/moulberry/axiom/editor/windows/clipboard/BlueprintBrowserWindow$Thumbnail;Ljava/lang/Object;)Z
/*      */       //   7: ireturn
/*      */       // Line number table:
/*      */       //   Java source line number -> byte code offset
/*      */       //   #52	-> 0
/*      */       // Local variable table:
/*      */       //   start	length	slot	name	descriptor
/*      */       //   0	8	0	this	Lcom/moulberry/axiom/editor/windows/clipboard/BlueprintBrowserWindow$Thumbnail;
/*   52 */       //   0	8	1	o	Ljava/lang/Object; } public DynamicTextureSupplier textureSupplier() { return this.textureSupplier; }
/*      */      public class_1043 getTextureOrMissing() {
/*   54 */       return (this.textureSupplier != null) ? this.textureSupplier.get() : MissingTextureImage.getDynamicTexture();
/*      */     }
/*      */   }
/*      */ 
/*      */   
/*      */   private static class MoveFileOperation
/*      */   {
/*      */     boolean pendingOverwriteConfirmation = false;
/*      */     boolean overwriteConfirmation = false;
/*      */     BlueprintDirectory from;
/*      */     BlueprintDirectory to;
/*      */     BlueprintOrDirectory file;
/*      */     BlueprintOrDirectory repositionReference;
/*      */     boolean repositionBefore;
/*      */     
/*      */     public MoveFileOperation(BlueprintDirectory from, BlueprintDirectory to, BlueprintOrDirectory file) {
/*   70 */       this.from = from;
/*   71 */       this.to = to;
/*   72 */       this.file = file;
/*      */     }
/*      */   }
/*      */   
/*      */   public static class EditBlueprintData
/*      */   {
/*      */     Path path;
/*      */     ChunkedBlockRegion blockRegion;
/*      */     Long2ObjectMap<CompressedBlockEntity> blockEntities;
/*      */     List<class_2487> entities;
/*      */     boolean isRotating = false;
/*   83 */     float lastMouseX = 0.0F;
/*   84 */     float lastMouseY = 0.0F;
/*      */     
/*      */     boolean previewLocked = false;
/*      */     DynamicTextureSupplier fallbackPreview;
/*   88 */     BlueprintPreview blueprintPreview = new BlueprintPreview();
/*   89 */     ImString blueprintName = new ImString();
/*   90 */     ImString authorName = new ImString();
/*      */     
/*   92 */     TagListWidget tagListWidget = new TagListWidget();
/*      */     
/*   94 */     CompletableFuture<class_1011> previewImageFuture = null;
/*      */     
/*      */     boolean containsAir;
/*      */ 
/*      */     
/*      */     public EditBlueprintData(Path path, DynamicTextureSupplier fallbackPreview, ChunkedBlockRegion blockRegion, Long2ObjectMap<CompressedBlockEntity> blockEntities, List<class_2487> entities, boolean containsAir) {
/*  100 */       this.path = path;
/*  101 */       this.blockRegion = blockRegion;
/*  102 */       this.blockEntities = blockEntities;
/*  103 */       this.entities = entities;
/*  104 */       this.fallbackPreview = fallbackPreview;
/*  105 */       this.blueprintPreview.setBlockRegion(blockRegion);
/*  106 */       this.containsAir = containsAir;
/*      */     }
/*      */     
/*      */     public void close() {
/*  110 */       this.fallbackPreview.close();
/*  111 */       if (this.previewImageFuture != null) {
/*  112 */         this.previewImageFuture.thenAccept(class_1011::close);
/*  113 */         this.previewImageFuture = null;
/*      */       } 
/*      */     }
/*      */   }
/*      */   
/*  118 */   public static final Set<Path> updatedBlueprintPaths = new HashSet<>();
/*      */   
/*  120 */   private static final ImString searchString = ImGuiHelper.createResizableString(64);
/*  121 */   private static final ImString renameFilenameString = ImGuiHelper.createResizableString(64);
/*  122 */   private static String noLongerExistsErrorFileName = null;
/*      */   private static boolean reloadDirectoryStructure = false;
/*  124 */   private static BlueprintDirectory rootDirectory = null;
/*  125 */   private static BlueprintDirectory currentDirectory = null;
/*  126 */   private static List<BlueprintOrDirectory.Bp> recursiveSearchInCurrentDirectory = null;
/*  127 */   private static String lastRecursiveSearch = null;
/*  128 */   private static Set<String> lastRecursiveSearchFilteredTags = null;
/*      */   
/*  130 */   private static EditBlueprintData editBlueprintData = null;
/*  131 */   private static final Set<String> filteredTags = new TreeSet<>();
/*      */   
/*      */   private static boolean filteredTagsChanged = false;
/*  134 */   private static Exception displayedException = null;
/*      */   
/*  136 */   private static MoveFileOperation moveFileOperation = null;
/*  137 */   public static BlueprintDirectory pendingSelectDirectory = null;
/*  138 */   private static List<BlueprintDirectory> forwardsQueue = new ArrayList<>();
/*      */   private static boolean dirStructureToggled = false;
/*      */   public static boolean anyOrderUpdated = false;
/*  141 */   private static int updateOrderingCounter = 0;
/*      */   
/*      */   private static boolean renderedAtLeastOnce = false;
/*      */   
/*  145 */   private static int tooManyFileChangesCount = -1;
/*      */   
/*  147 */   private static WatchService watchService = null;
/*  148 */   private static final Map<Path, BlueprintDirectory> dirStructureMap = new HashMap<>();
/*      */   
/*  150 */   private static ServerBlueprintRegistry serverBlueprintRegistry = null;
/*  151 */   private static BlueprintDirectory rootServerBlueprintDirectory = null;
/*      */   
/*  153 */   public static String pendingServerBlueprintDownload = null;
/*  154 */   public static Blueprint pendingServerBlueprintResult = null;
/*      */   
/*      */   private static boolean popupBrowserBecauseJustOpened = false;
/*      */   private static boolean makeActiveBecauseJustOpened = false;
/*      */   public static boolean selectMultiple = false;
/*  159 */   private static Predicate<Blueprint> callback = BlueprintBrowserWindow::defaultCallback; private static final FlowCache<PathWrapper, Thumbnail> loadedBlueprintThumbnails; private static final int ICON_SIZE = 100;
/*      */   static {
/*  161 */     loadedBlueprintThumbnails = new FlowCache(0, 16, 1, 1, true, path -> {
/*      */           if (path.real() != null) {
/*      */             if (Files.isDirectory(path.real(), new java.nio.file.LinkOption[0]))
/*      */               return EMPTY_THUMBNAIL;  try {
/*      */               InputStream inputStream = new BufferedInputStream(Files.newInputStream(path.real(), new java.nio.file.OpenOption[0])); 
/*      */               try { Thumbnail thumbnail = new Thumbnail(BlueprintIo.readThumbnail(inputStream)); inputStream.close(); return thumbnail; }
/*  167 */               catch (Throwable throwable) { try { inputStream.close(); } catch (Throwable throwable1) { throwable.addSuppressed(throwable1); }  throw throwable; }
/*      */             
/*  169 */             } catch (Exception e) {
/*      */               e.printStackTrace(); return EMPTY_THUMBNAIL;
/*      */             } 
/*      */           }  RawBlueprint rawBlueprint = (RawBlueprint)serverBlueprintRegistry.blueprints().get(path.fakePath()); if (rawBlueprint == null)
/*      */             return EMPTY_THUMBNAIL;  try {
/*      */             class_1011 nativeImage; MemoryStack memoryStack = MemoryStack.stackPush(); 
/*      */             try { ByteBuffer byteBuffer = memoryStack.malloc((rawBlueprint.thumbnail()).length); byteBuffer.put(rawBlueprint.thumbnail()); byteBuffer.rewind();
/*      */               nativeImage = class_1011.method_4324(byteBuffer);
/*      */               if (memoryStack != null)
/*      */                 memoryStack.close();  }
/*  179 */             catch (Throwable throwable) { if (memoryStack != null) try { memoryStack.close(); } catch (Throwable throwable1)
/*      */                 { throwable.addSuppressed(throwable1); }
/*      */               
/*      */ 
/*      */               
/*      */               throw throwable; }
/*      */             
/*      */             return new Thumbnail(new DynamicTextureSupplier(nativeImage));
/*  187 */           } catch (Exception ignored) {
/*      */             class_1011 nativeImage;
/*      */             return EMPTY_THUMBNAIL;
/*      */           } 
/*      */         });
/*      */   }
/*      */   
/*      */   public static void open(@Nullable Predicate<Blueprint> callback, boolean selectMultiple) {
/*  195 */     EditorWindowType.BLUEPRINT_BROWSER.setOpen(true);
/*  196 */     BlueprintBrowserWindow.callback = (callback == null) ? BlueprintBrowserWindow::defaultCallback : callback;
/*  197 */     BlueprintBrowserWindow.selectMultiple = selectMultiple;
/*      */     
/*  199 */     makeActiveBecauseJustOpened = true;
/*  200 */     if (!EditorWindowType.BLUEPRINT_BROWSER.isDocked()) {
/*  201 */       popupBrowserBecauseJustOpened = true;
/*      */     }
/*      */   }
/*      */   
/*      */   public static void resetCallback() {
/*  206 */     callback = BlueprintBrowserWindow::defaultCallback;
/*  207 */     selectMultiple = false;
/*      */   }
/*      */   
/*      */   public static void setServerBlueprintRegistry(boolean replace, ServerBlueprintRegistry registry) {
/*  211 */     pendingServerBlueprintDownload = null;
/*      */     
/*  213 */     if (registry == null) {
/*  214 */       serverBlueprintRegistry = null;
/*      */     }
/*  216 */     else if (replace || serverBlueprintRegistry == null) {
/*  217 */       serverBlueprintRegistry = registry;
/*      */     } else {
/*  219 */       for (Map.Entry<String, RawBlueprint> entry : (Iterable<Map.Entry<String, RawBlueprint>>)registry.blueprints().entrySet()) {
/*  220 */         serverBlueprintRegistry.blueprints().put(entry.getKey(), entry.getValue());
/*      */       }
/*      */     } 
/*      */ 
/*      */     
/*  225 */     if (rootServerBlueprintDirectory != null) {
/*  226 */       BlueprintDirectory currentRoot = currentDirectory;
/*  227 */       while (currentRoot.parent() != null) {
/*  228 */         currentRoot = currentRoot.parent();
/*      */       }
/*      */       
/*  231 */       if (rootServerBlueprintDirectory.equals(currentRoot)) {
/*  232 */         currentDirectory = rootDirectory;
/*  233 */         unsetRecursiveSearch();
/*      */       } 
/*  235 */       rootServerBlueprintDirectory = null;
/*      */     } 
/*      */   }
/*      */   
/*      */   private static void unsetRecursiveSearch() {
/*  240 */     recursiveSearchInCurrentDirectory = null;
/*  241 */     lastRecursiveSearch = null;
/*  242 */     lastRecursiveSearchFilteredTags = null;
/*      */   }
/*      */   
/*      */   private static BlueprintDirectory createHierarchical(Map<String, Object> hierarchical, String name, String path) {
/*  246 */     BlueprintDirectory directory = new BlueprintDirectory(new PathWrapper(null, path), name);
/*      */     
/*  248 */     for (Map.Entry<String, Object> child : hierarchical.entrySet()) {
/*  249 */       Object object = child.getValue(); if (object instanceof RawBlueprint) { RawBlueprint rawBlueprint = (RawBlueprint)object;
/*  250 */         directory.addLast(new BlueprintOrDirectory.Bp(new PathWrapper(null, path + path), rawBlueprint
/*  251 */               .header()));
/*      */         continue; }
/*      */       
/*  254 */       Map<String, Object> map = (Map<String, Object>)child.getValue();
/*  255 */       BlueprintDirectory childDirectory = createHierarchical(map, child.getKey(), path + path + "/");
/*  256 */       directory.addLast(new BlueprintOrDirectory.Dir(childDirectory));
/*      */     } 
/*      */ 
/*      */     
/*  260 */     directory.sort(BlueprintDirectory.SortMode.NAME);
/*      */     
/*  262 */     return directory;
/*      */   }
/*      */   
/*      */   private static boolean defaultCallback(Blueprint blueprint) {
/*  266 */     Clipboard.INSTANCE.setClipboard(blueprint);
/*  267 */     return true;
/*      */   }
/*      */   
/*      */   private static BlueprintOrDirectory loadBlueprintOrDirectory(Path path) {
/*  271 */     if (Files.isDirectory(path, new java.nio.file.LinkOption[0])) {
/*  272 */       String subname = path.getFileName().toString();
/*  273 */       BlueprintDirectory substructure = loadDirectory(subname, path);
/*  274 */       return new BlueprintOrDirectory.Dir(substructure);
/*      */     }  
/*  276 */     try { InputStream inputStream = new BufferedInputStream(Files.newInputStream(path, new java.nio.file.OpenOption[0]), 2048); 
/*  277 */       try { BlueprintHeader blueprintHeader = BlueprintIo.readHeader(inputStream);
/*  278 */         BlueprintOrDirectory.Bp bp = new BlueprintOrDirectory.Bp(new PathWrapper(path, null), blueprintHeader);
/*  279 */         inputStream.close(); return bp; } catch (Throwable throwable) { try { inputStream.close(); } catch (Throwable throwable1) { throwable.addSuppressed(throwable1); }  throw throwable; }  } catch (Exception exception)
/*      */     
/*  281 */     { return null; }
/*      */   
/*      */   }
/*      */   private static BlueprintDirectory loadDirectory(String name, Path path) {
/*  285 */     Set<Path> loadedPaths = new HashSet<>();
/*      */     
/*  287 */     BlueprintDirectory blueprintDirectory = new BlueprintDirectory(new PathWrapper(path, null), name);
/*      */     
/*      */     try {
/*  290 */       if (watchService != null) path.register(watchService, (WatchEvent.Kind<?>[])new WatchEvent.Kind[] { StandardWatchEventKinds.ENTRY_CREATE, StandardWatchEventKinds.ENTRY_MODIFY, StandardWatchEventKinds.ENTRY_DELETE }); 
/*  291 */       dirStructureMap.put(path, blueprintDirectory);
/*  292 */     } catch (IOException e) {
/*  293 */       throw new UncheckedIOException(e);
/*      */     } 
/*      */     
/*  296 */     Path dotfile = path.resolve(".axiom_blueprint_ordering");
/*  297 */     if (Files.exists(dotfile, new java.nio.file.LinkOption[0])) {
/*  298 */       try { BufferedReader reader = Files.newBufferedReader(dotfile); 
/*      */         try { String line;
/*  300 */           while ((line = reader.readLine()) != null) {
/*  301 */             Path subpath = path.resolve(line.replace("/", path.getFileSystem().getSeparator()));
/*  302 */             if (!loadedPaths.add(subpath))
/*      */               continue; 
/*  304 */             BlueprintOrDirectory blueprintOrDirectory = loadBlueprintOrDirectory(subpath);
/*  305 */             if (blueprintOrDirectory != null) {
/*  306 */               blueprintDirectory.addLast(blueprintOrDirectory);
/*      */             }
/*      */           } 
/*  309 */           if (reader != null) reader.close();  } catch (Throwable throwable) { if (reader != null) try { reader.close(); } catch (Throwable throwable1) { throwable.addSuppressed(throwable1); }   throw throwable; }  } catch (IOException e)
/*  310 */       { throw new UncheckedIOException(e); }
/*      */     
/*      */     }
/*      */     
/*  314 */     try { DirectoryStream<Path> ds = Files.newDirectoryStream(path); 
/*  315 */       try { for (Path subpath : ds) {
/*  316 */           if (loadedPaths.contains(subpath) || 
/*  317 */             subpath.getFileName().toString().startsWith("."))
/*      */             continue; 
/*  319 */           BlueprintOrDirectory blueprintOrDirectory = loadBlueprintOrDirectory(subpath);
/*  320 */           if (blueprintOrDirectory != null) {
/*  321 */             blueprintDirectory.addLast(blueprintOrDirectory);
/*      */           }
/*      */         } 
/*  324 */         if (ds != null) ds.close();  } catch (Throwable throwable) { if (ds != null) try { ds.close(); } catch (Throwable throwable1) { throwable.addSuppressed(throwable1); }   throw throwable; }  } catch (IOException e)
/*  325 */     { throw new UncheckedIOException(e); }
/*      */ 
/*      */     
/*  328 */     return blueprintDirectory;
/*      */   }
/*      */   
/*      */   private static void updateOrdering(BlueprintDirectory blueprintDirectory) {
/*  332 */     blueprintDirectory.saveOrdering();
/*  333 */     for (BlueprintDirectory child : blueprintDirectory.children()) {
/*  334 */       updateOrdering(child);
/*      */     }
/*      */   }
/*      */   
/*      */   public static void tick() {
/*  339 */     if (!renderedAtLeastOnce)
/*      */       return; 
/*  341 */     if (Authorization.hasCommercialLicense() && serverBlueprintRegistry != null && rootServerBlueprintDirectory == null) {
/*  342 */       Map<String, Object> hierarchical = new HashMap<>();
/*  343 */       for (Map.Entry<String, RawBlueprint> entry : (Iterable<Map.Entry<String, RawBlueprint>>)serverBlueprintRegistry.blueprints().entrySet()) {
/*  344 */         String path = entry.getKey();
/*      */         
/*  346 */         if (path.startsWith("/")) path = path.substring(1); 
/*  347 */         String[] paths = path.split("/");
/*      */         
/*  349 */         Map<String, Object> map = hierarchical;
/*  350 */         for (int i = 0; i < paths.length; i++) {
/*  351 */           String name = paths[i];
/*      */           
/*  353 */           if (i < paths.length - 1) {
/*      */             
/*  355 */             map = (Map<String, Object>)map.computeIfAbsent(name, k -> new HashMap<>());
/*      */           } else {
/*  357 */             map.put(name, entry.getValue());
/*      */           } 
/*      */         } 
/*      */       } 
/*      */       
/*  362 */       rootServerBlueprintDirectory = createHierarchical(hierarchical, "Server Blueprints", "/");
/*      */     } 
/*      */     
/*  365 */     boolean automaticRefreshing = Axiom.configuration.blueprint.automaticRefreshing;
/*      */     
/*  367 */     loadedBlueprintThumbnails.tick();
/*      */ 
/*      */     
/*  370 */     if (pendingSelectDirectory != null) {
/*  371 */       setCurrentDirectory(pendingSelectDirectory);
/*  372 */       pendingSelectDirectory = null;
/*      */       
/*  374 */       if (currentDirectory == null) {
/*  375 */         forwardsQueue.clear();
/*      */       }
/*  377 */       else if (!forwardsQueue.isEmpty()) {
/*  378 */         BlueprintDirectory head = forwardsQueue.get(0);
/*  379 */         if (!currentDirectory.children().contains(head)) {
/*  380 */           forwardsQueue.clear();
/*      */         }
/*      */       } 
/*      */     } 
/*      */ 
/*      */ 
/*      */     
/*  387 */     if (moveFileOperation != null) {
/*  388 */       handleMoveFileOperation();
/*      */     }
/*      */ 
/*      */     
/*  392 */     if (watchService != null) {
/*  393 */       if (!automaticRefreshing) {
/*      */         try {
/*  395 */           watchService.close();
/*  396 */           watchService = null;
/*  397 */         } catch (IOException e) {
/*  398 */           throw new UncheckedIOException(e);
/*      */         } 
/*      */       } else {
/*  401 */         pollAndUpdateWatchService();
/*      */       } 
/*      */     }
/*      */ 
/*      */     
/*  406 */     for (Path updatedPath : updatedBlueprintPaths) {
/*  407 */       BlueprintDirectory blueprintDirectory = dirStructureMap.get(updatedPath.getParent());
/*  408 */       if (blueprintDirectory == null)
/*      */         continue; 
/*  410 */       if (!Files.exists(updatedPath, new java.nio.file.LinkOption[0])) {
/*  411 */         blueprintDirectory.remove(new PathWrapper(updatedPath, null)); continue;
/*      */       } 
/*  413 */       Thumbnail texture = (Thumbnail)loadedBlueprintThumbnails.remove(new PathWrapper(updatedPath, null));
/*  414 */       BlueprintOrDirectory blueprintOrDirectory = loadBlueprintOrDirectory(updatedPath);
/*  415 */       if (blueprintOrDirectory != null) {
/*  416 */         blueprintDirectory.addLast(blueprintOrDirectory);
/*      */       }
/*      */     } 
/*      */     
/*  420 */     updatedBlueprintPaths.clear();
/*      */ 
/*      */     
/*  423 */     if (rootDirectory == null || reloadDirectoryStructure || (automaticRefreshing && watchService == null)) {
/*  424 */       if (rootDirectory != null && anyOrderUpdated) {
/*  425 */         updateOrdering(rootDirectory);
/*  426 */         anyOrderUpdated = false;
/*      */       } 
/*      */       
/*  429 */       searchString.clear();
/*  430 */       filteredTags.clear();
/*      */       
/*  432 */       if (automaticRefreshing) {
/*      */         try {
/*  434 */           if (watchService != null) watchService.close(); 
/*  435 */           watchService = FileSystems.getDefault().newWatchService();
/*  436 */         } catch (IOException e) {
/*  437 */           throw new UncheckedIOException(e);
/*      */         } 
/*      */       }
/*      */       
/*  441 */       dirStructureMap.clear();
/*      */       
/*  443 */       Path rootPath = Axiom.getInstance().getBlueprintDirectory();
/*  444 */       rootDirectory = currentDirectory = loadDirectory("Blueprints", rootPath);
/*  445 */       unsetRecursiveSearch();
/*  446 */       loadedBlueprintThumbnails.clear();
/*  447 */       reloadDirectoryStructure = false;
/*  448 */       anyOrderUpdated = false;
/*  449 */       updateOrderingCounter = 0;
/*      */     } 
/*      */     
/*  452 */     if (filteredTagsChanged) {
/*  453 */       updateSearch();
/*  454 */       filteredTagsChanged = false;
/*      */     } 
/*      */ 
/*      */     
/*  458 */     if (anyOrderUpdated) {
/*  459 */       if (updateOrderingCounter < 200) {
/*  460 */         updateOrderingCounter++;
/*      */       } else {
/*  462 */         updateOrdering(rootDirectory);
/*  463 */         updateOrderingCounter = 0;
/*  464 */         anyOrderUpdated = false;
/*      */       } 
/*      */     }
/*      */   }
/*      */   
/*      */   private static void updateSearch() {
/*  470 */     String search = ImGuiHelper.getString(searchString);
/*  471 */     search = search.toLowerCase(Locale.ROOT);
/*      */     
/*  473 */     boolean allowRecursiveSearch = (Axiom.configuration.blueprint.recursiveSearch && (!search.isEmpty() || !filteredTags.isEmpty()));
/*  474 */     if (allowRecursiveSearch) {
/*  475 */       if (recursiveSearchInCurrentDirectory == null) {
/*  476 */         recursiveSearchInCurrentDirectory = new ArrayList<>();
/*  477 */       } else if (lastRecursiveSearch != null && search.startsWith(lastRecursiveSearch) && lastRecursiveSearchFilteredTags != null && filteredTags.containsAll(lastRecursiveSearchFilteredTags)) {
/*  478 */         if (search.equals(lastRecursiveSearch) && filteredTags.equals(lastRecursiveSearchFilteredTags)) {
/*      */           return;
/*      */         }
/*      */         
/*  482 */         String searchF = search;
/*  483 */         lastRecursiveSearch = search;
/*  484 */         lastRecursiveSearchFilteredTags = Set.copyOf(filteredTags);
/*  485 */         recursiveSearchInCurrentDirectory.removeIf(bp -> (!bp.nameContainsLower(searchF) || !bp.containsAllTags(filteredTags)));
/*      */       } 
/*  487 */       lastRecursiveSearch = search;
/*  488 */       lastRecursiveSearchFilteredTags = Set.copyOf(filteredTags);
/*  489 */       recursiveSearchInCurrentDirectory.clear();
/*  490 */       currentDirectory.addRecursiveSearch(search, recursiveSearchInCurrentDirectory, filteredTags);
/*      */     } else {
/*  492 */       unsetRecursiveSearch();
/*  493 */       if (currentDirectory != null) {
/*  494 */         currentDirectory.search(search, filteredTags);
/*      */       }
/*      */     } 
/*      */   }
/*      */   
/*      */   private static void handleMoveFileOperation() {
/*  500 */     if (moveFileOperation.to.equals(moveFileOperation.from)) {
/*  501 */       if (moveFileOperation.repositionReference != null) {
/*  502 */         moveFileOperation.to.reposition(moveFileOperation.file, moveFileOperation.repositionReference, moveFileOperation.repositionBefore);
/*      */       }
/*  504 */       moveFileOperation = null;
/*  505 */     } else if (!moveFileOperation.pendingOverwriteConfirmation || moveFileOperation.overwriteConfirmation) {
/*      */       try {
/*  507 */         Path path = getNewPath(moveFileOperation.to, moveFileOperation.file);
/*  508 */         moveBlueprint(moveFileOperation.file, path, moveFileOperation.overwriteConfirmation);
/*  509 */         if (moveFileOperation.from.remove(moveFileOperation.file.path())) {
/*  510 */           moveFileOperation.file.path(path);
/*  511 */           if (moveFileOperation.overwriteConfirmation) moveFileOperation.to.remove(moveFileOperation.file.path()); 
/*  512 */           moveFileOperation.to.addLast(moveFileOperation.file);
/*      */         } else {
/*  514 */           reloadDirectoryStructure = true;
/*      */         } 
/*      */         
/*  517 */         moveFileOperation = null;
/*  518 */       } catch (FileNotFoundException|java.nio.file.NoSuchFileException e) {
/*  519 */         noLongerExistsErrorFileName = moveFileOperation.file.path().getFileName();
/*  520 */         moveFileOperation = null;
/*  521 */       } catch (FileAlreadyExistsException e) {
/*  522 */         if (moveFileOperation.overwriteConfirmation) {
/*  523 */           displayedException = e;
/*  524 */           moveFileOperation = null;
/*  525 */           e.printStackTrace();
/*      */         } else {
/*  527 */           moveFileOperation.pendingOverwriteConfirmation = true;
/*      */         } 
/*  529 */       } catch (Exception e) {
/*  530 */         displayedException = e;
/*  531 */         moveFileOperation = null;
/*  532 */         e.printStackTrace();
/*      */       } 
/*      */     } 
/*      */   }
/*      */   
/*      */   private static void pollAndUpdateWatchService() {
/*      */     WatchKey key;
/*  539 */     while ((key = watchService.poll()) != null) {
/*  540 */       Path keyPath = (Path)key.watchable();
/*      */       
/*  542 */       for (WatchEvent<?> event : key.pollEvents()) {
/*  543 */         WatchEvent.Kind<?> kind = event.kind();
/*  544 */         if (kind == StandardWatchEventKinds.OVERFLOW) {
/*  545 */           if (tooManyFileChangesCount < 0) tooManyFileChangesCount = 0; 
/*  546 */           tooManyFileChangesCount += Math.max(0, event.count());
/*      */           
/*      */           continue;
/*      */         } 
/*  550 */         Object object = event.context(); if (object instanceof Path) { Path filename = (Path)object;
/*  551 */           if (filename.getFileName().toString().startsWith("."))
/*  552 */             continue;  Path absolute = keyPath.resolve(filename);
/*  553 */           updatedBlueprintPaths.remove(absolute);
/*      */           
/*  555 */           BlueprintDirectory blueprintDirectory = dirStructureMap.get(keyPath);
/*  556 */           if (blueprintDirectory == null)
/*      */             continue; 
/*  558 */           if (kind == StandardWatchEventKinds.ENTRY_DELETE) {
/*  559 */             blueprintDirectory.remove(new PathWrapper(absolute, null)); continue;
/*  560 */           }  if (kind == StandardWatchEventKinds.ENTRY_CREATE || kind == StandardWatchEventKinds.ENTRY_MODIFY) {
/*  561 */             Thumbnail texture = (Thumbnail)loadedBlueprintThumbnails.remove(new PathWrapper(absolute, null));
/*  562 */             BlueprintOrDirectory blueprintOrDirectory = loadBlueprintOrDirectory(absolute);
/*  563 */             if (blueprintOrDirectory != null) {
/*  564 */               blueprintDirectory.addLast(blueprintOrDirectory);
/*      */             }
/*      */           }  }
/*      */       
/*      */       } 
/*      */       
/*  570 */       if (!key.reset()) {
/*      */         
/*  572 */         BlueprintDirectory blueprintDirectory = dirStructureMap.remove(keyPath);
/*  573 */         if (blueprintDirectory != null && blueprintDirectory.parent() != null) {
/*  574 */           blueprintDirectory.parent().remove(new PathWrapper(keyPath, null));
/*      */         }
/*      */         
/*  577 */         if (pendingSelectDirectory != null && pendingSelectDirectory.equals(blueprintDirectory)) {
/*  578 */           pendingSelectDirectory = null;
/*      */         }
/*  580 */         if (currentDirectory != null && currentDirectory.equals(blueprintDirectory)) {
/*  581 */           currentDirectory = rootDirectory;
/*  582 */           unsetRecursiveSearch();
/*      */         } 
/*      */       } 
/*      */     } 
/*      */   }
/*      */   
/*      */   private static void setCurrentDirectory(BlueprintDirectory structure) {
/*  589 */     if (currentDirectory != null && currentDirectory.equals(structure))
/*  590 */       return;  if (currentDirectory != null) {
/*  591 */       currentDirectory.search("", Set.of());
/*  592 */       searchString.set("");
/*      */     } 
/*  594 */     currentDirectory = structure;
/*  595 */     unsetRecursiveSearch();
/*  596 */     structure.search("", filteredTags);
/*      */   }
/*      */   
/*      */   private static void renderDirectoryOverview(BlueprintDirectory blueprintDirectory, String id) {
/*  600 */     int flags = 4096;
/*  601 */     if (blueprintDirectory.children().isEmpty()) {
/*  602 */       flags |= 0x200;
/*  603 */     } else if (currentDirectory != blueprintDirectory) {
/*  604 */       flags |= 0x80;
/*      */     } 
/*      */     
/*  607 */     if (blueprintDirectory.equals(rootDirectory)) {
/*  608 */       flags |= 0x20;
/*      */     }
/*      */     
/*  611 */     id = id + id;
/*      */     
/*  613 */     if (currentDirectory != null && currentDirectory.equals(blueprintDirectory)) flags |= 0x1; 
/*  614 */     String formattedCount = NumberFormat.getInstance().format(blueprintDirectory.blueprints().size());
/*  615 */     boolean treeNodeOpen = ImGui.treeNodeEx(blueprintDirectory.dirName() + " (" + blueprintDirectory.dirName() + ")###DirOverview" + formattedCount, flags);
/*      */     
/*  617 */     dirStructureToggled |= ImGui.isItemToggledOpen();
/*  618 */     if (ImGui.isItemHovered() && ImGui.isMouseReleased(0) && (!dirStructureToggled || blueprintDirectory.children().isEmpty())) {
/*  619 */       pendingSelectDirectory = blueprintDirectory;
/*      */     }
/*      */     
/*  622 */     if (ImGui.beginDragDropTarget()) {
/*  623 */       BlueprintOrDirectory blueprintOrDirectory = (BlueprintOrDirectory)ImGui.acceptDragDropPayload("BlueprintOrDirectory", 3072);
/*  624 */       if (blueprintOrDirectory != null) {
/*  625 */         ImVec2 min = ImGui.getItemRectMin();
/*  626 */         ImVec2 max = ImGui.getItemRectMax();
/*  627 */         ImGui.getForegroundDrawList().addRect(min.x - 3.5F, min.y - 3.5F, max.x + 3.5F, max.y + 3.5F, ImGui.getColorU32(50), 0.0F, 0, 2.0F);
/*      */ 
/*      */         
/*  630 */         if (ImGui.isMouseReleased(0)) {
/*  631 */           moveFileOperation = new MoveFileOperation(currentDirectory, blueprintDirectory, blueprintOrDirectory);
/*      */         }
/*      */       } 
/*  634 */       ImGui.endDragDropTarget();
/*      */     } 
/*      */     
/*  637 */     if (treeNodeOpen) {
/*  638 */       for (BlueprintDirectory child : blueprintDirectory.children()) {
/*  639 */         renderDirectoryOverview(child, id);
/*      */       }
/*  641 */       ImGui.treePop();
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public static void render() {
/*  648 */     if (pendingServerBlueprintDownload != null) {
/*  649 */       if (pendingServerBlueprintResult == null) {
/*  650 */         if (!ImGui.isPopupOpen("###DownloadingModal")) {
/*  651 */           ImGui.openPopup("###DownloadingModal");
/*      */         }
/*      */         
/*  654 */         if (ImGuiHelper.beginPopupModal("###DownloadingModal", 325)) {
/*      */           
/*  656 */           ImGui.text("Downloading blueprint...");
/*  657 */           if (ImGui.button("Cancel")) {
/*  658 */             pendingServerBlueprintDownload = null;
/*      */           }
/*  660 */           ImGui.endPopup();
/*      */         } 
/*      */         
/*      */         return;
/*      */       } 
/*      */       
/*  666 */       boolean success = callback.test(pendingServerBlueprintResult);
/*  667 */       if (!success) {
/*  668 */         callback = BlueprintBrowserWindow::defaultCallback;
/*  669 */         selectMultiple = false;
/*  670 */         callback.test(pendingServerBlueprintResult);
/*      */       } 
/*      */       
/*  673 */       if ((!selectMultiple || !EditorUI.getIO().getKeyShift()) && !EditorWindowType.BLUEPRINT_BROWSER.isDocked()) {
/*  674 */         EditorWindowType.BLUEPRINT_BROWSER.setOpen(false);
/*      */       }
/*      */       
/*  677 */       pendingServerBlueprintDownload = null;
/*  678 */       pendingServerBlueprintResult = null;
/*      */     } 
/*      */     
/*  681 */     if (pendingServerBlueprintResult != null) {
/*  682 */       pendingServerBlueprintResult.close();
/*  683 */       pendingServerBlueprintResult = null;
/*      */     } 
/*      */     
/*  686 */     if (!EditorWindowType.BLUEPRINT_BROWSER.isOpen()) {
/*  687 */       selectMultiple = false;
/*  688 */       callback = BlueprintBrowserWindow::defaultCallback;
/*  689 */       popupBrowserBecauseJustOpened = true;
/*      */       
/*      */       return;
/*      */     } 
/*  693 */     ImVec2 center = ImGui.getMainViewport().getCenter();
/*  694 */     if (popupBrowserBecauseJustOpened) {
/*  695 */       ImGui.setNextWindowSize(720.0F, 500.0F, 2);
/*  696 */       ImGui.setNextWindowPos(center.x, center.y, 1, 0.5F, 0.5F);
/*  697 */       popupBrowserBecauseJustOpened = false;
/*      */     } 
/*  699 */     if (makeActiveBecauseJustOpened) {
/*  700 */       ImGui.setNextWindowFocus();
/*  701 */       makeActiveBecauseJustOpened = false;
/*      */     } 
/*  703 */     ImGui.setNextWindowSizeConstraints(510.0F, 350.0F, 5000.0F, 3000.0F);
/*      */     
/*  705 */     if (EditorUI.canProcessKeybinds) {
/*  706 */       if (ImGui.isMouseClicked(3)) {
/*  707 */         goBack();
/*  708 */       } else if (ImGui.isMouseClicked(4)) {
/*  709 */         goForwards();
/*      */       } 
/*      */     }
/*      */     
/*  713 */     if (EditorWindowType.BLUEPRINT_BROWSER.begin("###OpenBlueprint", true)) {
/*  714 */       renderInner(center);
/*      */     }
/*  716 */     EditorWindowType.BLUEPRINT_BROWSER.end();
/*      */     
/*  718 */     if (!ImGui.isMouseDown(0)) {
/*  719 */       dirStructureToggled = false;
/*      */     }
/*      */   }
/*      */   
/*      */   private static void goBack() {
/*  724 */     if (currentDirectory == null) {
/*      */       return;
/*      */     }
/*      */     
/*  728 */     pendingSelectDirectory = currentDirectory.parent();
/*  729 */     forwardsQueue.add(0, currentDirectory);
/*      */   }
/*      */   
/*      */   private static void goForwards() {
/*  733 */     if (forwardsQueue.isEmpty()) {
/*      */       return;
/*      */     }
/*      */     
/*  737 */     BlueprintDirectory head = forwardsQueue.remove(0);
/*  738 */     if (currentDirectory == null || currentDirectory.children().contains(head)) {
/*  739 */       pendingSelectDirectory = head;
/*      */     } else {
/*  741 */       forwardsQueue.clear();
/*      */     } 
/*      */   }
/*      */   
/*      */   private static void renderInner(ImVec2 center) {
/*  746 */     renderedAtLeastOnce = true;
/*      */     
/*  748 */     AxiomConfig.SubcategoryBlueprint blueprintConfig = Axiom.configuration.blueprint;
/*      */     
/*  750 */     if (tooManyFileChangesCount >= 0) {
/*  751 */       ImGui.setNextWindowPos(center.x, center.y, 1, 0.5F, 0.5F);
/*  752 */       if (ImGuiHelper.beginPopupModal(AxiomI18n.get("axiom.editorui.window.blueprint_browser.overflow_files") + "###TooManyFileChangesPopup", 64)) {
/*      */         
/*  754 */         ImGui.pushTextWrapPos(600.0F);
/*      */         
/*  756 */         String message = AxiomI18n.get("axiom.editorui.window.blueprint_browser.overflow_files_message");
/*  757 */         if (tooManyFileChangesCount > 0) {
/*  758 */           message = message + " (" + message + "+)";
/*      */         }
/*  760 */         ImGui.text(message);
/*  761 */         ImGui.popTextWrapPos();
/*  762 */         if (ImGui.button(AxiomI18n.get("axiom.editorui.window.blueprint_browser.reload"))) {
/*  763 */           reloadDirectoryStructure = true;
/*  764 */           tooManyFileChangesCount = -1;
/*  765 */           ImGui.closeCurrentPopup();
/*      */         } 
/*  767 */         ImGui.sameLine();
/*  768 */         if (ImGui.button(AxiomI18n.get("axiom.editorui.window.blueprint_browser.disable_auto_refresh"))) {
/*  769 */           tooManyFileChangesCount = -1;
/*      */         }
/*      */         
/*  772 */         EditorUI.consumeNavClose();
/*      */         
/*  774 */         ImGui.endPopup();
/*      */       } else {
/*  776 */         ImGui.openPopup("###TooManyFileChangesPopup");
/*      */       } 
/*  778 */       moveFileOperation = null;
/*  779 */     } else if (noLongerExistsErrorFileName != null) {
/*  780 */       ImGui.setNextWindowPos(center.x, center.y, 1, 0.5F, 0.5F);
/*  781 */       if (ImGuiHelper.beginPopupModal(AxiomI18n.get("axiom.editorui.window.blueprint_browser.file_missing") + "###NoLongerExistsErrorPopup", 64)) {
/*      */ 
/*      */         
/*  784 */         switch (class_156.method_668()) { case field_1137: 
/*      */           case field_1133: 
/*      */           default:
/*  787 */             break; }  String osFileBrowser = AxiomI18n.get("axiom.editorui.window.blueprint_browser.file_browser_other");
/*      */ 
/*      */         
/*  790 */         ImGui.pushTextWrapPos(600.0F);
/*  791 */         ImGui.text(AxiomI18n.get("axiom.editorui.window.blueprint_browser.file_missing_message1", new Object[] { noLongerExistsErrorFileName }));
/*  792 */         ImGui.text(AxiomI18n.get("axiom.editorui.window.blueprint_browser.file_missing_message2", new Object[] { osFileBrowser }));
/*  793 */         ImGui.popTextWrapPos();
/*  794 */         if (ImGui.button(AxiomI18n.get("axiom.editorui.window.blueprint_browser.reload"))) {
/*  795 */           reloadDirectoryStructure = true;
/*  796 */           noLongerExistsErrorFileName = null;
/*  797 */           ImGui.closeCurrentPopup();
/*      */         } 
/*      */         
/*  800 */         EditorUI.consumeNavClose();
/*      */         
/*  802 */         ImGui.endPopup();
/*      */       } else {
/*  804 */         ImGui.openPopup("###NoLongerExistsErrorPopup");
/*      */       } 
/*  806 */       moveFileOperation = null;
/*  807 */     } else if (editBlueprintData != null) {
/*  808 */       ImGui.setNextWindowPos(center.x, center.y, 1, 0.5F, 0.5F);
/*      */       
/*  810 */       String editBlueprint = AxiomI18n.get("axiom.editorui.window.blueprint_browser.edit_blueprint");
/*  811 */       if (!ImGui.isPopupOpen(editBlueprint + "###EditBlueprintPopup")) ImGui.openPopup("###EditBlueprintPopup"); 
/*  812 */       if (ImGuiHelper.beginPopupModalCloseable(editBlueprint + "###EditBlueprintPopup", 64)) {
/*  813 */         editBlueprintPopup();
/*  814 */         ImGuiHelper.endPopupModalCloseable();
/*      */       } 
/*  816 */       if (!ImGui.isPopupOpen(editBlueprint + "###EditBlueprintPopup") && editBlueprintData != null) {
/*  817 */         editBlueprintData.close();
/*  818 */         editBlueprintData = null;
/*      */       } 
/*  820 */     } else if (displayedException != null) {
/*  821 */       ImGui.setNextWindowPos(center.x, center.y, 1, 0.5F, 0.5F);
/*  822 */       if (!ImGui.isPopupOpen("###BrowserErrorPopup")) ImGui.openPopup("###BrowserErrorPopup"); 
/*  823 */       if (ImGuiHelper.beginPopupModalCloseable(displayedException.getClass().getSimpleName() + "###BrowserErrorPopup", 64)) {
/*  824 */         ImGui.pushTextWrapPos(600.0F);
/*  825 */         ImGui.text(displayedException.getMessage());
/*  826 */         ImGui.popTextWrapPos();
/*  827 */         if (ImGui.button(AxiomI18n.get("axiom.editorui.window.blueprint_browser.close"))) {
/*  828 */           displayedException = null;
/*  829 */           ImGui.closeCurrentPopup();
/*      */         } 
/*  831 */         ImGuiHelper.endPopupModalCloseable();
/*      */       } 
/*  833 */       if (!ImGui.isPopupOpen("###BrowserErrorPopup")) displayedException = null; 
/*  834 */     } else if (moveFileOperation != null && 
/*  835 */       moveFileOperation.pendingOverwriteConfirmation) {
/*  836 */       if (!ImGui.isPopupOpen("###BrowserOverwritePopup")) ImGui.openPopup("###BrowserOverwritePopup"); 
/*  837 */       ImGui.setNextWindowPos(center.x, center.y, 1, 0.5F, 0.5F);
/*  838 */       if (ImGuiHelper.beginPopupModalCloseable(AxiomI18n.get("axiom.editorui.window.blueprint_browser.move_file") + "###BrowserOverwritePopup", 64)) {
/*      */         
/*  840 */         ImGui.pushTextWrapPos(600.0F);
/*  841 */         ImGui.text(AxiomI18n.get("axiom.editorui.window.blueprint_browser.move_file_already_exists", new Object[] { moveFileOperation.file
/*  842 */                 .path().getFileName() }));
/*  843 */         ImGui.popTextWrapPos();
/*  844 */         if (ImGui.button(AxiomI18n.get("axiom.editorui.window.blueprint_browser.move_file_overwrite"))) {
/*  845 */           moveFileOperation.overwriteConfirmation = true;
/*      */         }
/*  847 */         ImGui.sameLine();
/*  848 */         if (ImGui.button(AxiomI18n.get("axiom.editorui.window.blueprint_browser.close"))) {
/*  849 */           moveFileOperation = null;
/*  850 */           ImGui.closeCurrentPopup();
/*      */         } 
/*  852 */         ImGuiHelper.endPopupModalCloseable();
/*      */       } 
/*  854 */       if (!ImGui.isPopupOpen("###BrowserOverwritePopup") && moveFileOperation != null) moveFileOperation = null;
/*      */     
/*      */     } 
/*      */     
/*  858 */     ImGui.beginGroup();
/*  859 */     float size = 175.0F;
/*  860 */     if (ImGui.button(AxiomI18n.get("axiom.editorui.window.blueprint_browser.reload"), (int)Math.floor(size), 0.0F)) {
/*  861 */       reloadDirectoryStructure = true;
/*      */     }
/*      */     
/*  864 */     size = (175.0F - ImGui.getStyle().getItemSpacingX()) / 2.0F;
/*  865 */     boolean backDisabled = (currentDirectory == null || currentDirectory.parent() == null);
/*  866 */     if (backDisabled) ImGui.beginDisabled(); 
/*  867 */     if (ImGui.button(AxiomI18n.get("axiom.editorui.window.blueprint_browser.go_back"), (int)Math.floor(size), 0.0F)) {
/*  868 */       goBack();
/*      */     }
/*  870 */     if (backDisabled) ImGui.endDisabled();
/*      */     
/*  872 */     ImGui.sameLine();
/*      */     
/*  874 */     boolean forwardsDisabled = forwardsQueue.isEmpty();
/*  875 */     if (forwardsDisabled) ImGui.beginDisabled(); 
/*  876 */     if (ImGui.button(AxiomI18n.get("axiom.editorui.window.blueprint_browser.go_forwards"), (int)Math.ceil(size), 0.0F)) {
/*  877 */       goForwards();
/*      */     }
/*  879 */     if (forwardsDisabled) ImGui.endDisabled();
/*      */     
/*  881 */     if (ImGui.beginChild("DirList", 175.0F, ImGui.getWindowHeight() - 200.0F, false, 2048)) {
/*  882 */       if (rootDirectory != null) {
/*  883 */         renderDirectoryOverview(rootDirectory, "");
/*      */       }
/*  885 */       if (rootServerBlueprintDirectory != null) {
/*  886 */         renderDirectoryOverview(rootServerBlueprintDirectory, "");
/*  887 */       } else if (!Authorization.hasCommercialLicense() && !class_310.method_1551().method_1496()) {
/*  888 */         int flags = 4608;
/*      */         
/*  890 */         if (ImGui.treeNodeEx("Server Blueprints", flags)) {
/*  891 */           ImGui.treePop();
/*      */         }
/*  893 */         ImGuiHelper.tooltip("Server Blueprints are a Commercial License feature. Click for more information");
/*  894 */         ImGuiHelper.openCommercialLicenseOnClick();
/*      */       } 
/*      */     } 
/*  897 */     ImGui.endChild();
/*  898 */     ImGui.endGroup();
/*      */     
/*  900 */     ImGui.sameLine();
/*      */     
/*  902 */     ImGui.beginGroup();
/*  903 */     float tagFilterDropdownSize = ImGui.getContentRegionAvailX() * 0.75F;
/*  904 */     ImGui.setNextItemWidth(ImGui.getContentRegionAvailX() * 0.25F);
/*  905 */     if (ImGui.inputText("##Search", searchString)) {
/*  906 */       updateSearch();
/*      */     }
/*  908 */     if (currentDirectory != null) {
/*  909 */       Map<String, Integer> tagsWithCount = currentDirectory.tagsWithCount();
/*      */       
/*  911 */       boolean broke = false;
/*      */       
/*  913 */       for (String tag : filteredTags) {
/*  914 */         if (!tagsWithCount.containsKey(tag)) {
/*  915 */           ImGui.sameLine();
/*  916 */           if (renderTagFilterButton(tag, 0)) {
/*  917 */             broke = true;
/*      */             
/*      */             break;
/*      */           } 
/*      */         } 
/*      */       } 
/*  923 */       if (!broke) {
/*  924 */         List<Map.Entry<String, Integer>> list = new ArrayList<>(tagsWithCount.entrySet());
/*  925 */         list.sort(Comparator.comparingInt(entry -> -((Integer)entry.getValue()).intValue()));
/*      */         
/*  927 */         for (Map.Entry<String, Integer> tag : list) {
/*  928 */           ImGui.sameLine();
/*  929 */           if (renderTagFilterButton(tag.getKey(), ((Integer)tag.getValue()).intValue())) {
/*  930 */             broke = true;
/*      */             
/*      */             break;
/*      */           } 
/*      */         } 
/*      */       } 
/*  936 */       ImVec2 buttonPos = ImGui.getCursorScreenPos();
/*  937 */       if (broke && ImGui.arrowButton("##TagFilterDropdownButton", 3)) {
/*  938 */         ImGui.openPopup("##TagFilterDropdown");
/*      */       }
/*  940 */       float frameHeight = ImGui.getFrameHeight();
/*  941 */       ImGui.setNextWindowPos(buttonPos.x + frameHeight, buttonPos.y + frameHeight, 1, 1.0F, 0.0F);
/*  942 */       if (ImGuiHelper.beginPopup("##TagFilterDropdown")) {
/*  943 */         renderTagFilterDropdown(tagFilterDropdownSize, tagsWithCount);
/*  944 */         ImGui.endPopup();
/*      */       } 
/*      */     } 
/*      */     
/*  948 */     float bottomBarHeight = ImGui.getFrameHeightWithSpacing() + ImGui.getStyle().getItemSpacingY();
/*  949 */     if (ImGui.beginChild("Browser", 0.0F, ImGui.getContentRegionAvailY() - bottomBarHeight)) {
/*  950 */       final int countPerRow = Math.max(1, (int)Math.floor(((ImGui.getContentRegionAvailX() + ImGui.getStyle().getItemSpacingX() + 2.0F) / (100.0F + ImGui.getStyle().getItemSpacingX()))));
/*      */       
/*  952 */       if (ImGui.isWindowHovered() && recursiveSearchInCurrentDirectory == null && ImGui.isMouseClicked(1)) {
/*  953 */         ImGui.openPopup("##BrowserCtxMenu");
/*      */       }
/*  955 */       if (currentDirectory != null && currentDirectory.path().real() != null && recursiveSearchInCurrentDirectory == null && ImGuiHelper.beginPopup("##BrowserCtxMenu")) {
/*  956 */         if (ImGui.menuItem(AxiomI18n.get("axiom.editorui.window.blueprint_browser.add_folder"))) {
/*  957 */           Path currentDir = currentDirectory.path().real();
/*  958 */           for (int i = 0;; i++) {
/*      */             String filename;
/*  960 */             if (i == 0) {
/*  961 */               filename = AxiomI18n.get("axiom.editorui.window.blueprint_browser.new_folder");
/*      */             } else {
/*  963 */               filename = AxiomI18n.get("axiom.editorui.window.blueprint_browser.new_folder_i", new Object[] { Integer.toString(i) });
/*      */             } 
/*      */             
/*  966 */             Path folderPath = currentDir.resolve(filename);
/*      */             
/*      */             try {
/*  969 */               Files.createDirectory(folderPath, (FileAttribute<?>[])new FileAttribute[0]);
/*  970 */               updatedBlueprintPaths.add(folderPath); break;
/*  971 */             } catch (FileAlreadyExistsException ignored) {
/*      */             
/*  973 */             } catch (IOException e) {
/*  974 */               e.printStackTrace();
/*      */               break;
/*      */             } 
/*      */           } 
/*      */         } 
/*  979 */         if (ImGui.beginMenu(AxiomI18n.get("axiom.editorui.window.blueprint_browser.sort_by"))) {
/*  980 */           if (ImGui.menuItem(AxiomI18n.get("axiom.editorui.window.blueprint_browser.sort_by.name"))) {
/*  981 */             currentDirectory.sort(BlueprintDirectory.SortMode.NAME);
/*      */           }
/*  983 */           if (ImGui.beginMenu(AxiomI18n.get("axiom.editorui.window.blueprint_browser.sort_by.block_count"))) {
/*  984 */             if (ImGui.menuItem(AxiomI18n.get("axiom.editorui.window.blueprint_browser.sort_by.ascending"))) {
/*  985 */               currentDirectory.sort(BlueprintDirectory.SortMode.BLOCK_COUNT_ASC);
/*      */             }
/*  987 */             if (ImGui.menuItem(AxiomI18n.get("axiom.editorui.window.blueprint_browser.sort_by.descending"))) {
/*  988 */               currentDirectory.sort(BlueprintDirectory.SortMode.BLOCK_COUNT_DESC);
/*      */             }
/*  990 */             ImGui.endMenu();
/*      */           } 
/*  992 */           ImGui.endMenu();
/*      */         } 
/*  994 */         ImGui.endPopup();
/*      */       } 
/*      */       
/*  997 */       if (recursiveSearchInCurrentDirectory != null) {
/*  998 */         int vcount = (int)Math.ceil((recursiveSearchInCurrentDirectory.size() / countPerRow));
/*      */         
/* 1000 */         float itemHeightWithSpacing = 100.0F + ImGui.getTextLineHeightWithSpacing() * 2.0F + 7.0F + ImGui.getStyle().getItemSpacingY();
/* 1001 */         ImGuiListClipper.forEach(vcount, (int)itemHeightWithSpacing, new ImListClipperCallback()
/*      */             {
/*      */               public void accept(int index) {
/* 1004 */                 int from = index * countPerRow;
/* 1005 */                 int to = Math.min(from + countPerRow, BlueprintBrowserWindow.recursiveSearchInCurrentDirectory.size());
/*      */                 
/* 1007 */                 for (int i = from; i < to; i++) {
/* 1008 */                   BlueprintOrDirectory blueprintOrDirectory = BlueprintBrowserWindow.recursiveSearchInCurrentDirectory.get(i);
/* 1009 */                   if (blueprintOrDirectory instanceof BlueprintOrDirectory.Dir) { BlueprintOrDirectory.Dir dir = (BlueprintOrDirectory.Dir)blueprintOrDirectory;
/* 1010 */                     ImGui.pushID(i);
/* 1011 */                     BlueprintBrowserWindow.renderBlueprintDirectory(dir, i, (i == to - 1));
/* 1012 */                     ImGui.popID(); }
/* 1013 */                   else if (blueprintOrDirectory instanceof BlueprintOrDirectory.Bp) { BlueprintOrDirectory.Bp bp = (BlueprintOrDirectory.Bp)blueprintOrDirectory;
/* 1014 */                     ImGui.pushID(i);
/* 1015 */                     BlueprintBrowserWindow.renderBlueprintLoaded(bp, i, (i == to - 1));
/* 1016 */                     ImGui.popID(); }
/*      */ 
/*      */                   
/* 1019 */                   if (i < to - 1) {
/* 1020 */                     ImGui.sameLine();
/*      */                   }
/*      */                 } 
/*      */               }
/*      */             });
/* 1025 */       } else if (currentDirectory != null && !currentDirectory.searchedBlueprints().isEmpty()) {
/* 1026 */         int vcount = (int)Math.ceil((currentDirectory.searchedBlueprints().size() / countPerRow));
/*      */         
/* 1028 */         float itemHeightWithSpacing = 100.0F + ImGui.getTextLineHeightWithSpacing() * 2.0F + 7.0F + ImGui.getStyle().getItemSpacingY();
/* 1029 */         ImGuiListClipper.forEach(vcount, (int)itemHeightWithSpacing, new ImListClipperCallback() {
/* 1030 */               private BlueprintOrDirectory currentBlueprintOrDirectory = null;
/*      */               
/*      */               private boolean ended = false;
/*      */               
/*      */               public void accept(int index) {
/* 1035 */                 if (this.ended)
/*      */                   return; 
/* 1037 */                 int from = index * countPerRow;
/* 1038 */                 int to = Math.min(from + countPerRow, BlueprintBrowserWindow.currentDirectory.searchedBlueprints().size());
/*      */                 
/* 1040 */                 if (this.currentBlueprintOrDirectory == null) {
/* 1041 */                   this.currentBlueprintOrDirectory = BlueprintBrowserWindow.currentDirectory.setSearchVisibleStart(from);
/* 1042 */                   if (this.currentBlueprintOrDirectory == null) {
/* 1043 */                     this.ended = true;
/*      */                     
/*      */                     return;
/*      */                   } 
/*      */                 } 
/* 1048 */                 for (int i = from; i < to; i++) {
/* 1049 */                   BlueprintOrDirectory blueprintOrDirectory = this.currentBlueprintOrDirectory;
/* 1050 */                   if (blueprintOrDirectory instanceof BlueprintOrDirectory.Dir) { BlueprintOrDirectory.Dir dir = (BlueprintOrDirectory.Dir)blueprintOrDirectory;
/* 1051 */                     ImGui.pushID(i);
/* 1052 */                     BlueprintBrowserWindow.renderBlueprintDirectory(dir, i, (i == to - 1));
/* 1053 */                     ImGui.popID(); }
/* 1054 */                   else if (blueprintOrDirectory instanceof BlueprintOrDirectory.Bp) { BlueprintOrDirectory.Bp bp = (BlueprintOrDirectory.Bp)blueprintOrDirectory;
/* 1055 */                     ImGui.pushID(i);
/* 1056 */                     BlueprintBrowserWindow.renderBlueprintLoaded(bp, i, (i == to - 1));
/* 1057 */                     ImGui.popID(); }
/*      */ 
/*      */                   
/* 1060 */                   this.currentBlueprintOrDirectory = blueprintOrDirectory.nextSearchNode;
/* 1061 */                   if (this.currentBlueprintOrDirectory == null) {
/* 1062 */                     this.ended = true;
/*      */                     
/*      */                     return;
/*      */                   } 
/* 1066 */                   if (i < to - 1) {
/* 1067 */                     ImGui.sameLine();
/*      */                   }
/*      */                 } 
/*      */               }
/*      */             });
/*      */       } 
/*      */     } 
/* 1074 */     ImGui.endChild();
/* 1075 */     ImGui.endGroup();
/*      */     
/* 1077 */     ImGui.separator();
/*      */     
/* 1079 */     if (ImGui.button(AxiomI18n.get("axiom.editorui.window.blueprint_browser.open_folder"))) {
/* 1080 */       Path rootPath = Axiom.getInstance().getBlueprintDirectory();
/* 1081 */       class_156.method_668().method_673(rootPath.toUri());
/*      */     } 
/*      */     
/* 1084 */     ImGui.sameLine();
/*      */     
/* 1086 */     if (ImGui.checkbox(AxiomI18n.get("axiom.editorui.window.blueprint_browser.automatically_refresh"), blueprintConfig.automaticRefreshing)) {
/* 1087 */       blueprintConfig.automaticRefreshing = !blueprintConfig.automaticRefreshing;
/*      */     }
/* 1089 */     ImGuiHelper.tooltip(AxiomI18n.get("axiom.editorui.window.blueprint_browser.automatically_refresh.description"));
/* 1090 */     ImGui.sameLine();
/* 1091 */     if (ImGui.checkbox(AxiomI18n.get("axiom.editorui.window.blueprint_browser.search_inside_folders"), blueprintConfig.recursiveSearch)) {
/* 1092 */       blueprintConfig.recursiveSearch = !blueprintConfig.recursiveSearch;
/* 1093 */       updateSearch();
/*      */     } 
/* 1095 */     ImGuiHelper.tooltip(AxiomI18n.get("axiom.editorui.window.blueprint_browser.search_inside_folders.description"));
/*      */     
/* 1097 */     ImGui.sameLine();
/*      */   } private static void renderTagFilterDropdown(float width, Map<String, Integer> tagsWithCount) {
/*      */     static final class Tag extends Record {
/*      */       private final String tag; private final String tagWithCount;
/* 1101 */       Tag(String tag, String tagWithCount) { this.tag = tag; this.tagWithCount = tagWithCount; } public final String toString() { // Byte code:
/*      */         //   0: aload_0
/*      */         //   1: <illegal opcode> toString : (Lcom/moulberry/axiom/editor/windows/clipboard/BlueprintBrowserWindow$1Tag;)Ljava/lang/String;
/*      */         //   6: areturn
/*      */         // Line number table:
/*      */         //   Java source line number -> byte code offset
/*      */         //   #1101	-> 0
/*      */         // Local variable table:
/*      */         //   start	length	slot	name	descriptor
/*      */         //   0	7	0	this	Lcom/moulberry/axiom/editor/windows/clipboard/BlueprintBrowserWindow$1Tag; } public final int hashCode() { // Byte code:
/*      */         //   0: aload_0
/*      */         //   1: <illegal opcode> hashCode : (Lcom/moulberry/axiom/editor/windows/clipboard/BlueprintBrowserWindow$1Tag;)I
/*      */         //   6: ireturn
/*      */         // Line number table:
/*      */         //   Java source line number -> byte code offset
/*      */         //   #1101	-> 0
/*      */         // Local variable table:
/*      */         //   start	length	slot	name	descriptor
/*      */         //   0	7	0	this	Lcom/moulberry/axiom/editor/windows/clipboard/BlueprintBrowserWindow$1Tag; } public final boolean equals(Object o) { // Byte code:
/*      */         //   0: aload_0
/*      */         //   1: aload_1
/*      */         //   2: <illegal opcode> equals : (Lcom/moulberry/axiom/editor/windows/clipboard/BlueprintBrowserWindow$1Tag;Ljava/lang/Object;)Z
/*      */         //   7: ireturn
/*      */         // Line number table:
/*      */         //   Java source line number -> byte code offset
/*      */         //   #1101	-> 0
/*      */         // Local variable table:
/*      */         //   start	length	slot	name	descriptor
/*      */         //   0	8	0	this	Lcom/moulberry/axiom/editor/windows/clipboard/BlueprintBrowserWindow$1Tag;
/* 1101 */         //   0	8	1	o	Ljava/lang/Object; } public String tag() { return this.tag; } public String tagWithCount() { return this.tagWithCount; }
/*      */        };
/* 1103 */     List<Tag> tags = new ArrayList<>();
/* 1104 */     for (String tag : filteredTags) {
/* 1105 */       if (!tagsWithCount.containsKey(tag)) {
/* 1106 */         tags.add(new Tag(tag, tag + " (0)"));
/*      */       }
/*      */     } 
/* 1109 */     for (Map.Entry<String, Integer> tag : tagsWithCount.entrySet()) {
/* 1110 */       tags.add(new Tag(tag.getKey(), (String)tag.getKey() + " (" + (String)tag.getKey() + ")"));
/*      */     }
/*      */     
/* 1113 */     int minLines = 1;
/* 1114 */     int maxLines = 8;
/*      */     
/* 1116 */     float itemSpacingX = ImGui.getStyle().getItemSpacingX();
/* 1117 */     float framePaddingX = ImGui.getStyle().getFramePaddingX();
/* 1118 */     float availableSpace = width;
/*      */     
/* 1120 */     int lines = 0;
/* 1121 */     boolean scrollbar = false;
/* 1122 */     if (minLines == maxLines) {
/* 1123 */       lines = minLines;
/* 1124 */       scrollbar = true;
/*      */     } else {
/* 1126 */       float consumedWidth = 0.0F;
/* 1127 */       for (Tag tag : tags) {
/* 1128 */         float elementWidth = framePaddingX * 2.0F + ImGuiHelper.calcTextWidth(tag.tagWithCount);
/* 1129 */         if (consumedWidth + elementWidth < availableSpace && consumedWidth > 0.0F) {
/* 1130 */           consumedWidth += elementWidth + itemSpacingX; continue;
/*      */         } 
/* 1132 */         consumedWidth = elementWidth + itemSpacingX;
/* 1133 */         lines++;
/* 1134 */         if (lines > maxLines) {
/* 1135 */           lines = maxLines;
/* 1136 */           scrollbar = true;
/*      */           
/*      */           break;
/*      */         } 
/*      */       } 
/* 1141 */       if (lines < minLines) lines = minLines;
/*      */     
/*      */     } 
/* 1144 */     float lineHeight = ImGui.getFontSize() + ImGui.getStyle().getFramePaddingY() * 2.0F + ImGui.getStyle().getItemSpacingY();
/*      */     
/* 1146 */     if (ImGui.beginChild("##TagFilterDropdownScroller", width, lineHeight * lines - ImGui.getStyle().getItemSpacingY())) {
/* 1147 */       if (scrollbar) {
/* 1148 */         availableSpace -= ImGui.getStyle().getScrollbarSize();
/*      */       }
/*      */       
/* 1151 */       boolean disabledAlpha = false;
/* 1152 */       float consumedWidth = 0.0F;
/* 1153 */       for (Tag tag : tags) {
/* 1154 */         float elementWidth = framePaddingX * 2.0F + ImGuiHelper.calcTextWidth(tag.tagWithCount);
/* 1155 */         if (consumedWidth + elementWidth < availableSpace && consumedWidth > 0.0F) {
/* 1156 */           ImGui.sameLine();
/* 1157 */           consumedWidth += elementWidth + itemSpacingX;
/*      */         } else {
/* 1159 */           consumedWidth = elementWidth + itemSpacingX;
/*      */         } 
/*      */         
/* 1162 */         boolean contains = filteredTags.contains(tag.tag);
/*      */         
/* 1164 */         if (contains != disabledAlpha) {
/* 1165 */           disabledAlpha = contains;
/* 1166 */           if (disabledAlpha) {
/* 1167 */             ImGuiHelper.pushStyleVar(0, ImGui.getStyle().getAlpha() * ImGui.getStyle().getDisabledAlpha());
/*      */           } else {
/* 1169 */             ImGuiHelper.popStyleVar();
/*      */           } 
/*      */         } 
/* 1172 */         if (ImGui.button(tag.tagWithCount + "##" + tag.tagWithCount)) {
/* 1173 */           if (contains) {
/* 1174 */             filteredTags.remove(tag.tag);
/*      */           } else {
/* 1176 */             filteredTags.add(tag.tag);
/*      */           } 
/* 1178 */           filteredTagsChanged = true;
/*      */         } 
/*      */       } 
/* 1181 */       if (disabledAlpha) ImGuiHelper.popStyleVar(); 
/*      */     } 
/* 1183 */     ImGui.endChild();
/*      */   }
/*      */   
/*      */   private static boolean renderTagFilterButton(String tag, int count) {
/* 1187 */     String display = tag + " (" + tag + ")";
/*      */     
/* 1189 */     float available = ImGui.getContentRegionAvailX();
/* 1190 */     float needed = ImGui.getStyle().getFramePaddingX() * 2.0F + ImGuiHelper.calcTextWidth(display) + ImGui.getStyle().getItemSpacingX() + ImGui.getFrameHeight();
/* 1191 */     if (available < needed) return true;
/*      */     
/* 1193 */     boolean contains = filteredTags.contains(tag);
/*      */     
/* 1195 */     if (contains) ImGuiHelper.pushStyleVar(0, ImGui.getStyle().getAlpha() * ImGui.getStyle().getDisabledAlpha()); 
/* 1196 */     if (ImGui.button(display + "##" + display)) {
/* 1197 */       if (contains) {
/* 1198 */         filteredTags.remove(tag);
/*      */       } else {
/* 1200 */         filteredTags.add(tag);
/*      */       } 
/* 1202 */       filteredTagsChanged = true;
/*      */     } 
/* 1204 */     if (contains) ImGuiHelper.popStyleVar();
/*      */     
/* 1206 */     return false;
/*      */   }
/*      */   
/*      */   private static void editBlueprintPopup() {
/* 1210 */     if (!editBlueprintData.previewLocked && editBlueprintData.blockRegion.count() < 16777216) {
/* 1211 */       ImGui.image(editBlueprintData.blueprintPreview.render(512, true, true), 256.0F, 256.0F, 0.0F, 1.0F, 1.0F, 0.0F);
/*      */       
/* 1213 */       if (editBlueprintData.isRotating) {
/* 1214 */         if (!ImGui.isMouseDown(0)) {
/* 1215 */           editBlueprintData.isRotating = false;
/* 1216 */           editBlueprintData.blueprintPreview.mouseReleased();
/*      */         } else {
/* 1218 */           float mouseX = ImGui.getMousePosX();
/* 1219 */           float mouseY = ImGui.getMousePosY();
/* 1220 */           editBlueprintData.blueprintPreview.mouseMoved(mouseX - editBlueprintData.lastMouseX, mouseY - editBlueprintData.lastMouseY, EditorUI.isCtrlOrCmdDown());
/* 1221 */           editBlueprintData.lastMouseX = mouseX;
/* 1222 */           editBlueprintData.lastMouseY = mouseY;
/*      */         } 
/* 1224 */       } else if (ImGui.isItemClicked(0)) {
/* 1225 */         editBlueprintData.isRotating = true;
/* 1226 */         editBlueprintData.lastMouseX = ImGui.getMousePosX();
/* 1227 */         editBlueprintData.lastMouseY = ImGui.getMousePosY();
/*      */       } 
/*      */     } 
/*      */     
/* 1231 */     ImGui.inputText(AxiomI18n.get("axiom.editorui.window.create_blueprint.name"), editBlueprintData.blueprintName);
/* 1232 */     ImGui.inputText(AxiomI18n.get("axiom.editorui.window.create_blueprint.author"), editBlueprintData.authorName);
/*      */     
/* 1234 */     editBlueprintData.tagListWidget.render(256);
/*      */     
/* 1236 */     if (!editBlueprintData.previewLocked) {
/* 1237 */       float[] angleArray = { editBlueprintData.blueprintPreview.getYaw(), editBlueprintData.blueprintPreview.getPitch() };
/* 1238 */       if (ImGui.inputFloat2(AxiomI18n.get("axiom.editorui.window.create_blueprint.angle"), angleArray, "%.2f")) {
/* 1239 */         editBlueprintData.blueprintPreview.setYaw(angleArray[0], false);
/* 1240 */         editBlueprintData.blueprintPreview.setPitch(angleArray[1], false);
/*      */       } 
/*      */     } 
/*      */     
/* 1244 */     if (ImGui.button(AxiomI18n.get("axiom.editorui.window.create_blueprint.save"))) {
/* 1245 */       if (editBlueprintData.previewImageFuture != null) {
/* 1246 */         editBlueprintData.previewImageFuture.thenAccept(class_1011::close);
/*      */       }
/*      */       
/* 1249 */       if (editBlueprintData.blockRegion.count() < 16777216) {
/* 1250 */         editBlueprintData.blueprintPreview.render(960, false, false);
/* 1251 */         editBlueprintData.previewImageFuture = editBlueprintData.blueprintPreview.toNativeImage(96, true);
/*      */       } else {
/* 1253 */         editBlueprintData.previewImageFuture = CompletableFuture.completedFuture(new class_1011(96, 96, true));
/*      */       } 
/*      */     } 
/*      */     
/* 1257 */     if (editBlueprintData.previewImageFuture != null && editBlueprintData.previewImageFuture.isDone()) {
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */       
/* 1265 */       BlueprintHeader header = new BlueprintHeader(ImGuiHelper.getString(editBlueprintData.blueprintName).trim(), ImGuiHelper.getString(editBlueprintData.authorName).trim(), editBlueprintData.tagListWidget.tags(), editBlueprintData.blueprintPreview.getYaw(), editBlueprintData.blueprintPreview.getPitch(), false, editBlueprintData.blockRegion.count(), editBlueprintData.containsAir);
/*      */ 
/*      */ 
/*      */       
/* 1269 */       updatedBlueprintPaths.add(editBlueprintData.path);
/*      */       
/* 1271 */       class_1011 nativeImage = editBlueprintData.previewImageFuture.join();
/* 1272 */       editBlueprintData.previewImageFuture = null;
/*      */       
/* 1274 */       try { OutputStream outputStream = new BufferedOutputStream(Files.newOutputStream(editBlueprintData.path, new java.nio.file.OpenOption[0])); 
/* 1275 */         try { BlueprintIo.write(outputStream, header, nativeImage, editBlueprintData.blockRegion, editBlueprintData.blockEntities, editBlueprintData.entities);
/* 1276 */           outputStream.close(); } catch (Throwable throwable) { try { outputStream.close(); } catch (Throwable throwable1) { throwable.addSuppressed(throwable1); }  throw throwable; }  } catch (IOException e)
/* 1277 */       { e.printStackTrace(); }
/*      */ 
/*      */       
/* 1280 */       nativeImage.close();
/*      */       
/* 1282 */       ImGui.closeCurrentPopup();
/* 1283 */       editBlueprintData.close();
/* 1284 */       editBlueprintData = null;
/*      */     } 
/*      */     
/* 1287 */     ImGui.sameLine();
/* 1288 */     if (ImGui.button(AxiomI18n.get("axiom.widget.cancel"))) {
/* 1289 */       ImGui.closeCurrentPopup();
/* 1290 */       editBlueprintData.close();
/* 1291 */       editBlueprintData = null;
/*      */     } 
/*      */   }
/*      */ 
/*      */   
/*      */   private static void renderBlueprintDirectory(BlueprintOrDirectory.Dir directory, int index, boolean last) {
/* 1297 */     ImVec2 textSize = new ImVec2();
/* 1298 */     ImGui.calcTextSize(textSize, directory.blueprintDirectory.dirName(), 100.0F);
/* 1299 */     float childHeight = 100.0F + ImGui.getTextLineHeightWithSpacing() * 2.0F + 7.0F;
/*      */     
/* 1301 */     boolean openCtxMenu = false;
/*      */     
/* 1303 */     ImVec2 startCursorPos = ImGui.getCursorScreenPos();
/* 1304 */     float itemSpacingX = ImGui.getStyle().getItemSpacingX();
/*      */ 
/*      */     
/* 1307 */     ImGui.setCursorScreenPos(startCursorPos.x - itemSpacingX, startCursorPos.y);
/* 1308 */     ImGui.dummy(itemSpacingX + 20.0F, childHeight);
/* 1309 */     if (ImGui.beginDragDropTarget()) {
/* 1310 */       BlueprintOrDirectory blueprintOrDirectory = (BlueprintOrDirectory)ImGui.acceptDragDropPayload("BlueprintOrDirectory", 3072);
/* 1311 */       if (blueprintOrDirectory != null && directory.prevNode != blueprintOrDirectory && directory != blueprintOrDirectory) {
/* 1312 */         float lineX = startCursorPos.x - ImGui.getStyle().getItemSpacingX() / 2.0F;
/* 1313 */         ImGui.getForegroundDrawList().addRectFilled(lineX - 1.0F, startCursorPos.y, lineX + 1.0F, startCursorPos.y + 100.0F + 3.0F, 
/* 1314 */             ImGui.getColorU32(50));
/*      */         
/* 1316 */         if (ImGui.isMouseReleased(0)) {
/* 1317 */           moveFileOperation = new MoveFileOperation(currentDirectory, currentDirectory, blueprintOrDirectory);
/* 1318 */           moveFileOperation.repositionBefore = true;
/* 1319 */           moveFileOperation.repositionReference = directory;
/*      */         } 
/*      */       } 
/* 1322 */       ImGui.endDragDropTarget();
/*      */     } 
/*      */ 
/*      */     
/* 1326 */     ImGui.setCursorScreenPos(startCursorPos.x + 80.0F, startCursorPos.y);
/* 1327 */     ImGui.dummy(last ? ImGui.getContentRegionAvailX() : 20.0F, childHeight);
/* 1328 */     if (ImGui.beginDragDropTarget()) {
/* 1329 */       BlueprintOrDirectory blueprintOrDirectory = (BlueprintOrDirectory)ImGui.acceptDragDropPayload("BlueprintOrDirectory", 3072);
/* 1330 */       if (blueprintOrDirectory != null && directory.nextNode != blueprintOrDirectory && directory != blueprintOrDirectory) {
/* 1331 */         float lineX = startCursorPos.x + 100.0F + ImGui.getStyle().getItemSpacingX() / 2.0F;
/* 1332 */         ImGui.getForegroundDrawList().addRectFilled(lineX - 1.0F, startCursorPos.y, lineX + 1.0F, startCursorPos.y + 100.0F + 3.0F, 
/* 1333 */             ImGui.getColorU32(50));
/*      */         
/* 1335 */         if (ImGui.isMouseReleased(0)) {
/* 1336 */           moveFileOperation = new MoveFileOperation(currentDirectory, currentDirectory, blueprintOrDirectory);
/* 1337 */           moveFileOperation.repositionBefore = false;
/* 1338 */           moveFileOperation.repositionReference = directory;
/*      */         } 
/*      */       } 
/* 1341 */       ImGui.endDragDropTarget();
/*      */     } 
/*      */     
/* 1344 */     ImGui.setCursorScreenPos(startCursorPos.x, startCursorPos.y);
/* 1345 */     if (ImGui.beginChild("", 100.0F, childHeight, false, 59)) {
/* 1346 */       ImVec2 pos = ImGui.getCursorScreenPos();
/* 1347 */       ImGuiHelper.pushStyleVar(11, 0.0F, 0.0F);
/*      */       
/* 1349 */       ImVec2 buttonStartPos = ImGui.getCursorScreenPos();
/* 1350 */       ImGui.setCursorScreenPos(buttonStartPos.x + 20.0F, buttonStartPos.y);
/* 1351 */       ImGui.dummy(60.0F, 100.0F);
/* 1352 */       if (ImGui.beginDragDropTarget()) {
/* 1353 */         BlueprintOrDirectory blueprintOrDirectory1 = (BlueprintOrDirectory)ImGui.acceptDragDropPayload("BlueprintOrDirectory", 3072);
/* 1354 */         if (blueprintOrDirectory1 != null && directory != blueprintOrDirectory1) {
/* 1355 */           ImVec2 min = ImGui.getItemRectMin();
/* 1356 */           ImVec2 max = ImGui.getItemRectMax();
/* 1357 */           ImGui.getForegroundDrawList().addRect(min.x - 3.5F - 20.0F, min.y - 3.5F, max.x + 3.5F + 20.0F, max.y + 3.5F, 
/* 1358 */               ImGui.getColorU32(50), 0.0F, 0, 2.0F);
/*      */           
/* 1360 */           if (ImGui.isMouseReleased(0)) {
/* 1361 */             moveFileOperation = new MoveFileOperation(currentDirectory, directory.blueprintDirectory, blueprintOrDirectory1);
/*      */           }
/*      */         } 
/* 1364 */         ImGui.endDragDropTarget();
/*      */       } 
/*      */       
/* 1367 */       ImGui.setCursorScreenPos(buttonStartPos.x, buttonStartPos.y);
/*      */       
/* 1369 */       ImGui.pushFont(EditorUI.icons);
/* 1370 */       if (ImGui.button("", 100.0F, 100.0F)) {
/* 1371 */         pendingSelectDirectory = directory.blueprintDirectory;
/*      */       }
/*      */       
/* 1374 */       BlueprintOrDirectory blueprintOrDirectory = directory.blueprintDirectory.head(); if (blueprintOrDirectory instanceof BlueprintOrDirectory.Bp) { BlueprintOrDirectory.Bp head = (BlueprintOrDirectory.Bp)blueprintOrDirectory;
/* 1375 */         Thumbnail thumbnail = (Thumbnail)loadedBlueprintThumbnails.get(head.path());
/* 1376 */         if (thumbnail != null) {
/* 1377 */           class_1043 texture = thumbnail.getTextureOrMissing();
/*      */           
/* 1379 */           if (texture != null) {
/* 1380 */             ImGui.getWindowDrawList().addImage((new AxiomGpuTexture(texture.method_4624())).glId(), buttonStartPos.x, buttonStartPos.y + 100.0F, buttonStartPos.x + 100.0F, buttonStartPos.y);
/*      */           }
/*      */           
/* 1383 */           ImGui.getWindowDrawList().addRectFilled(buttonStartPos.x + 17.0F, buttonStartPos.y + 33.0F, buttonStartPos.x + 83.0F, buttonStartPos.y + 81.0F, -1, 5.0F);
/*      */         }  }
/*      */ 
/*      */ 
/*      */       
/* 1388 */       openCtxMenu = ImGui.isItemClicked(1);
/* 1389 */       if (ImGui.beginDragDropSource()) {
/* 1390 */         ImGui.setDragDropPayload("BlueprintOrDirectory", directory);
/* 1391 */         ImGui.text("");
/* 1392 */         ImGui.endDragDropSource();
/*      */       } 
/* 1394 */       ImGui.popFont();
/*      */       
/* 1396 */       String countText = NumberFormat.getInstance().format(directory.blueprintDirectory.blueprints().size());
/* 1397 */       ImVec2 countTextSize = new ImVec2();
/* 1398 */       ImGui.calcTextSize(countTextSize, countText);
/* 1399 */       ImGui.getWindowDrawList().addText(pos.x + 50.0F - countTextSize.x / 2.0F, pos.y + 5.0F + 50.0F - countTextSize.y / 2.0F, -9155541, countText);
/*      */ 
/*      */       
/* 1402 */       ImVec2 cursorPos = ImGui.getCursorPos();
/* 1403 */       ImGui.setCursorPos(cursorPos.x + (100.0F - textSize.x) / 2.0F, cursorPos.y);
/* 1404 */       ImGui.pushTextWrapPos(100.0F);
/* 1405 */       ImGui.text(directory.blueprintDirectory.dirName());
/* 1406 */       ImGui.popTextWrapPos();
/*      */       
/* 1408 */       ImGuiHelper.popStyleVar();
/*      */     } 
/* 1410 */     ImGui.endChild();
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 1415 */     if (directory.path().real() != null) {
/* 1416 */       Path path = directory.path().real();
/*      */       
/* 1418 */       boolean openRename = false;
/* 1419 */       if (openCtxMenu) {
/* 1420 */         ImGui.openPopup("###BlueprintCtxMenu" + index);
/*      */       }
/* 1422 */       if (ImGuiHelper.beginPopup("###BlueprintCtxMenu" + index)) {
/* 1423 */         if (ImGui.menuItem(AxiomI18n.get("axiom.editorui.window.blueprint_browser.rename_file"))) openRename = true; 
/* 1424 */         if (ImGui.menuItem(AxiomI18n.get("axiom.editorui.window.blueprint_browser.delete"))) {
/*      */           try {
/* 1426 */             Files.delete(path);
/*      */             
/* 1428 */             BlueprintDirectory parent = dirStructureMap.get(path.getParent());
/* 1429 */             if (parent != null) parent.remove(directory.path()); 
/* 1430 */           } catch (FileNotFoundException|java.nio.file.NoSuchFileException e) {
/* 1431 */             noLongerExistsErrorFileName = directory.path().getFileName();
/* 1432 */           } catch (Exception e) {
/* 1433 */             displayedException = e;
/* 1434 */             e.printStackTrace();
/*      */           } 
/*      */         }
/* 1437 */         ImGui.endPopup();
/*      */       } 
/*      */ 
/*      */       
/* 1441 */       renameContextMenu(directory, index, openRename);
/*      */     } 
/*      */   }
/*      */   
/*      */   private static void renderBlueprintLoaded(BlueprintOrDirectory.Bp blueprint, int index, boolean last) {
/* 1446 */     boolean fileBasedBlueprint = (blueprint.path().real() != null);
/*      */     
/* 1448 */     String textToRender = blueprint.blueprint.name().trim();
/* 1449 */     if (textToRender.isBlank()) {
/* 1450 */       textToRender = AxiomI18n.get("axiom.editorui.window.blueprint_browser.unnamed_blueprint");
/*      */     }
/* 1452 */     ImVec2 textSize = new ImVec2();
/* 1453 */     ImGui.calcTextSize(textSize, textToRender, 100.0F);
/* 1454 */     float childHeight = 100.0F + ImGui.getTextLineHeightWithSpacing() * 2.0F + 7.0F;
/*      */     
/* 1456 */     boolean openCtxMenu = false;
/*      */     
/* 1458 */     if (fileBasedBlueprint) {
/* 1459 */       ImVec2 startCursorPos = ImGui.getCursorScreenPos();
/* 1460 */       float itemSpacingX = ImGui.getStyle().getItemSpacingX();
/*      */ 
/*      */       
/* 1463 */       ImGui.setCursorScreenPos(startCursorPos.x - itemSpacingX, startCursorPos.y);
/* 1464 */       ImGui.dummy(itemSpacingX + 50.0F, childHeight);
/* 1465 */       if (ImGui.beginDragDropTarget()) {
/* 1466 */         BlueprintOrDirectory blueprintOrDirectory = (BlueprintOrDirectory)ImGui.acceptDragDropPayload("BlueprintOrDirectory", 3072);
/* 1467 */         if (blueprintOrDirectory != null && blueprint.prevNode != blueprintOrDirectory && blueprint != blueprintOrDirectory) {
/* 1468 */           float lineX = startCursorPos.x - ImGui.getStyle().getItemSpacingX() / 2.0F;
/* 1469 */           ImGui.getForegroundDrawList().addRectFilled(lineX - 1.0F, startCursorPos.y, lineX + 1.0F, startCursorPos.y + 100.0F + 3.0F, 
/* 1470 */               ImGui.getColorU32(50));
/*      */           
/* 1472 */           if (ImGui.isMouseReleased(0)) {
/* 1473 */             moveFileOperation = new MoveFileOperation(currentDirectory, currentDirectory, blueprintOrDirectory);
/* 1474 */             moveFileOperation.repositionBefore = true;
/* 1475 */             moveFileOperation.repositionReference = blueprint;
/*      */           } 
/*      */         } 
/* 1478 */         ImGui.endDragDropTarget();
/*      */       } 
/*      */ 
/*      */       
/* 1482 */       ImGui.setCursorScreenPos(startCursorPos.x + 50.0F, startCursorPos.y);
/* 1483 */       ImGui.dummy(last ? ImGui.getContentRegionAvailX() : 50.0F, childHeight);
/* 1484 */       if (ImGui.beginDragDropTarget()) {
/* 1485 */         BlueprintOrDirectory blueprintOrDirectory = (BlueprintOrDirectory)ImGui.acceptDragDropPayload("BlueprintOrDirectory", 3072);
/* 1486 */         if (blueprintOrDirectory != null && blueprint.nextNode != blueprintOrDirectory && blueprint != blueprintOrDirectory) {
/* 1487 */           float lineX = startCursorPos.x + 100.0F + ImGui.getStyle().getItemSpacingX() / 2.0F;
/* 1488 */           ImGui.getForegroundDrawList().addRectFilled(lineX - 1.0F, startCursorPos.y, lineX + 1.0F, startCursorPos.y + 100.0F + 3.0F, 
/* 1489 */               ImGui.getColorU32(50));
/*      */           
/* 1491 */           if (ImGui.isMouseReleased(0)) {
/* 1492 */             moveFileOperation = new MoveFileOperation(currentDirectory, currentDirectory, blueprintOrDirectory);
/* 1493 */             moveFileOperation.repositionBefore = false;
/* 1494 */             moveFileOperation.repositionReference = blueprint;
/*      */           } 
/*      */         } 
/* 1497 */         ImGui.endDragDropTarget();
/*      */       } 
/* 1499 */       ImGui.setCursorScreenPos(startCursorPos.x, startCursorPos.y);
/*      */     } 
/*      */     
/* 1502 */     if (ImGui.beginChild("", 100.0F, childHeight, false, 59)) {
/* 1503 */       ImGuiHelper.pushStyleVar(11, 0.0F, 0.0F);
/*      */       
/* 1505 */       Thumbnail thumbnail = (Thumbnail)loadedBlueprintThumbnails.get(blueprint.path());
/* 1506 */       if (thumbnail != null) {
/* 1507 */         boolean openBlueprint; class_1043 texture = thumbnail.getTextureOrMissing();
/*      */ 
/*      */         
/* 1510 */         if (texture != null) {
/* 1511 */           openBlueprint = ImGui.imageButton((new AxiomGpuTexture(texture.method_4624())).glId(), 96.0F, 96.0F, 0.0F, 1.0F, 1.0F, 0.0F, 2);
/*      */         } else {
/* 1513 */           openBlueprint = ImGui.invisibleButton("##OpenBlueprintFallback", 96.0F, 96.0F, 2);
/*      */         } 
/* 1515 */         openCtxMenu = ImGui.isItemClicked(1);
/* 1516 */         if (fileBasedBlueprint && ImGui.beginDragDropSource()) {
/* 1517 */           ImGui.setDragDropPayload("BlueprintOrDirectory", blueprint);
/* 1518 */           if (texture != null) {
/* 1519 */             ImGui.image((new AxiomGpuTexture(texture.method_4624())).glId(), 100.0F, 100.0F, 0.0F, 1.0F, 1.0F, 0.0F);
/*      */           }
/* 1521 */           ImGui.endDragDropSource();
/*      */         } 
/* 1523 */         if (openBlueprint) {
/* 1524 */           if (fileBasedBlueprint) { 
/* 1525 */             try { InputStream inputStream = new BufferedInputStream(Files.newInputStream(blueprint.path().real(), new java.nio.file.OpenOption[0])); 
/* 1526 */               try { Blueprint fullBlueprint = BlueprintIo.readBlueprint(inputStream);
/* 1527 */                 if (fullBlueprint.blockRegion().isEmpty()) {
/* 1528 */                   ChatUtils.error("Failed to load blueprint: empty");
/* 1529 */                   fullBlueprint.close();
/*      */                 } else {
/* 1531 */                   boolean success = callback.test(fullBlueprint);
/* 1532 */                   if (!success) {
/* 1533 */                     callback = BlueprintBrowserWindow::defaultCallback;
/* 1534 */                     selectMultiple = false;
/* 1535 */                     callback.test(fullBlueprint);
/*      */                   } 
/*      */                 } 
/* 1538 */                 if ((!selectMultiple || !EditorUI.getIO().getKeyShift()) && !EditorWindowType.BLUEPRINT_BROWSER.isDocked()) {
/* 1539 */                   EditorWindowType.BLUEPRINT_BROWSER.setOpen(false);
/*      */                 }
/* 1541 */                 inputStream.close(); } catch (Throwable throwable) { try { inputStream.close(); } catch (Throwable throwable1) { throwable.addSuppressed(throwable1); }  throw throwable; }  } catch (FileNotFoundException|java.nio.file.NoSuchFileException e)
/* 1542 */             { noLongerExistsErrorFileName = blueprint.path().getFileName(); }
/* 1543 */             catch (IOException e)
/* 1544 */             { e.printStackTrace(); }
/*      */              }
/* 1546 */           else if ((Axiom.getInstance()).serverConfig == null || (Axiom.getInstance()).serverConfig.blueprintVersion() != 2)
/* 1547 */           { ChatUtils.error("Unable to request blueprint since server is running a version with a different blueprint format. Please ensure both the client & server are running the most up-to-date versions of Axiom"); }
/* 1548 */           else if (!AxiomClient.hasPermission(AxiomPermission.BLUEPRINT_REQUEST))
/* 1549 */           { ChatUtils.error("Server has not given you permission to download blueprints"); }
/*      */           else
/* 1551 */           { pendingServerBlueprintDownload = blueprint.path().fakePath();
/* 1552 */             if (pendingServerBlueprintResult != null) {
/* 1553 */               pendingServerBlueprintResult.close();
/* 1554 */               pendingServerBlueprintResult = null;
/*      */             } 
/* 1556 */             (new AxiomServerboundRequestBlueprint(blueprint.path().fakePath())).send(); }
/*      */         
/*      */         }
/*      */       } else {
/* 1560 */         ImGui.button("##LoadingTexturePlaceholder", 100.0F, 100.0F);
/*      */       } 
/* 1562 */       ImVec2 cursorPos = ImGui.getCursorPos();
/* 1563 */       ImGui.setCursorPos(cursorPos.x + (100.0F - textSize.x) / 2.0F, cursorPos.y);
/* 1564 */       ImGui.pushTextWrapPos(100.0F);
/* 1565 */       ImGui.text(textToRender);
/* 1566 */       ImGui.popTextWrapPos();
/*      */       
/* 1568 */       if (textSize.y > ImGui.getTextLineHeight() + ImGui.getTextLineHeightWithSpacing() && ImGui.isItemHovered()) {
/* 1569 */         ImGui.beginTooltip();
/* 1570 */         ImGui.pushTextWrapPos(ImGui.getFontSize() * 20.0F);
/* 1571 */         ImGui.textUnformatted(textToRender);
/* 1572 */         ImGui.popTextWrapPos();
/* 1573 */         ImGui.endTooltip();
/*      */       } 
/*      */       
/* 1576 */       ImGuiHelper.popStyleVar();
/*      */     } 
/* 1578 */     ImGui.endChild();
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 1583 */     if (fileBasedBlueprint) {
/* 1584 */       Path path = blueprint.path().real();
/*      */       
/* 1586 */       boolean openRename = false;
/* 1587 */       if (openCtxMenu) {
/* 1588 */         ImGui.openPopup("###BlueprintCtxMenu" + index);
/*      */       }
/* 1590 */       if (ImGuiHelper.beginPopup("###BlueprintCtxMenu" + index)) {
/* 1591 */         if (ImGui.menuItem(AxiomI18n.get("axiom.editorui.window.blueprint_browser.rename_file"))) openRename = true; 
/* 1592 */         if (ImGui.menuItem(AxiomI18n.get("axiom.editorui.window.blueprint_browser.edit_blueprint"))) {
/* 1593 */           try { InputStream inputStream = new BufferedInputStream(Files.newInputStream(path, new java.nio.file.OpenOption[0])); 
/* 1594 */             try { Blueprint fullBlueprint = BlueprintIo.readBlueprint(inputStream);
/* 1595 */               if (editBlueprintData != null) editBlueprintData.close();
/*      */               
/* 1597 */               editBlueprintData = new EditBlueprintData(path, fullBlueprint.thumbnail(), fullBlueprint.blockRegion(), fullBlueprint.blockEntities(), fullBlueprint.entities(), fullBlueprint.header().containsAir());
/* 1598 */               editBlueprintData.blueprintName.set(fullBlueprint.header().name());
/* 1599 */               editBlueprintData.authorName.set(fullBlueprint.header().author());
/* 1600 */               editBlueprintData.tagListWidget.tags().addAll(fullBlueprint.header().tags());
/* 1601 */               editBlueprintData.blueprintPreview.setYaw(fullBlueprint.header().thumbnailYaw(), false);
/* 1602 */               editBlueprintData.blueprintPreview.setPitch(fullBlueprint.header().thumbnailPitch(), false);
/* 1603 */               editBlueprintData.previewLocked = fullBlueprint.header().lockedThumbnail();
/* 1604 */               ImGui.closeCurrentPopup();
/* 1605 */               inputStream.close(); } catch (Throwable throwable) { try { inputStream.close(); } catch (Throwable throwable1) { throwable.addSuppressed(throwable1); }  throw throwable; }  } catch (FileNotFoundException|java.nio.file.NoSuchFileException e)
/* 1606 */           { noLongerExistsErrorFileName = path.getFileName().toString(); }
/* 1607 */           catch (IOException e)
/* 1608 */           { e.printStackTrace(); }
/*      */         
/*      */         }
/* 1611 */         if (ImGui.menuItem(AxiomI18n.get("axiom.editorui.window.blueprint_browser.delete"))) {
/*      */           try {
/* 1613 */             Files.delete(path);
/*      */             
/* 1615 */             BlueprintDirectory parent = dirStructureMap.get(path.getParent());
/* 1616 */             if (parent != null) parent.remove(blueprint.path()); 
/* 1617 */           } catch (FileNotFoundException|java.nio.file.NoSuchFileException e) {
/* 1618 */             noLongerExistsErrorFileName = path.getFileName().toString();
/* 1619 */           } catch (Exception e) {
/* 1620 */             displayedException = e;
/* 1621 */             e.printStackTrace();
/*      */           } 
/*      */         }
/* 1624 */         if (rootServerBlueprintDirectory != null) {
/* 1625 */           if (!AxiomClient.hasPermission(AxiomPermission.BLUEPRINT_UPLOAD)) {
/* 1626 */             ImGuiHelper.disabledMenuItem(AxiomI18n.get("axiom.editorui.window.blueprint_browser.upload_to_server"), "Server hasn't given you permission to upload blueprints");
/*      */           }
/* 1628 */           else if (ImGui.menuItem(AxiomI18n.get("axiom.editorui.window.blueprint_browser.upload_to_server"))) {
/* 1629 */             if ((Axiom.getInstance()).serverConfig == null || (Axiom.getInstance()).serverConfig.blueprintVersion() != 2)
/* 1630 */             { (class_310.method_1551()).field_1705.method_1743().method_1812((class_2561)class_2561.method_43470("Unable to upload blueprint since server is running a version with a different blueprint format. Please ensure both the client & server are running the most up-to-date versions of Axiom")); }
/*      */             else { 
/* 1632 */               try { InputStream inputStream = new BufferedInputStream(Files.newInputStream(path, new java.nio.file.OpenOption[0])); 
/* 1633 */                 try { RawBlueprint rawBlueprint = BlueprintIo.readRawBlueprint(inputStream);
/*      */                   
/* 1635 */                   Path rootPath = Axiom.getInstance().getBlueprintDirectory();
/* 1636 */                   Path relative = rootPath.relativize(path);
/*      */                   
/* 1638 */                   String relativeStr = relative.toString();
/* 1639 */                   relativeStr = relativeStr.replace("\\", "/");
/* 1640 */                   if (!relativeStr.startsWith("/")) relativeStr = "/" + relativeStr;
/*      */                   
/* 1642 */                   (new AxiomServerboundUploadBlueprint(relativeStr, rawBlueprint)).send();
/* 1643 */                   ImGui.closeCurrentPopup();
/* 1644 */                   inputStream.close(); } catch (Throwable throwable) { try { inputStream.close(); } catch (Throwable throwable1) { throwable.addSuppressed(throwable1); }  throw throwable; }  } catch (FileNotFoundException|java.nio.file.NoSuchFileException e)
/* 1645 */               { noLongerExistsErrorFileName = path.getFileName().toString(); }
/* 1646 */               catch (IOException e)
/* 1647 */               { e.printStackTrace(); }
/*      */                }
/*      */           
/*      */           } 
/*      */         }
/*      */         
/* 1653 */         ImGui.endPopup();
/*      */       } 
/*      */ 
/*      */       
/* 1657 */       renameContextMenu(blueprint, index, openRename);
/*      */     } 
/*      */   }
/*      */   
/*      */   private static void renameContextMenu(BlueprintOrDirectory blueprint, int index, boolean openRename) {
/* 1662 */     Path path = blueprint.path().real();
/*      */     
/* 1664 */     if (openRename) {
/* 1665 */       ImGui.openPopup("###BlueprintCtxMenu" + index + "Rename");
/* 1666 */       renameFilenameString.set(path.getFileName().toString());
/*      */     } 
/* 1668 */     ImVec2 center = ImGui.getMainViewport().getCenter();
/* 1669 */     ImGui.setNextWindowPos(center.x, center.y, 1, 0.5F, 0.5F);
/* 1670 */     if (ImGuiHelper.beginPopupModalCloseable(AxiomI18n.get("axiom.editorui.window.blueprint_browser.rename_file") + "###BlueprintCtxMenu" + AxiomI18n.get("axiom.editorui.window.blueprint_browser.rename_file") + "Rename", 64)) {
/*      */       
/* 1672 */       boolean confirm = ImGui.inputText("##Filename", renameFilenameString, 32);
/*      */       
/* 1674 */       if (ImGui.button(AxiomI18n.get("axiom.editorui.window.blueprint_browser.confirm")) || confirm) {
/* 1675 */         String filename = path.getFileName().toString();
/* 1676 */         String newFilename = ImGuiHelper.getString(renameFilenameString);
/*      */         
/* 1678 */         if (!newFilename.equals(filename)) {
/*      */           try {
/* 1680 */             Path newPath = path.getParent().resolve(newFilename);
/*      */             
/* 1682 */             BlueprintDirectory from = dirStructureMap.get(path.getParent());
/* 1683 */             BlueprintDirectory to = dirStructureMap.get(newPath.getParent());
/*      */             
/* 1685 */             Files.move(path, newPath, new java.nio.file.CopyOption[0]);
/* 1686 */             if (from == to) from.changeChildPath(path, newPath); 
/* 1687 */           } catch (FileNotFoundException|java.nio.file.NoSuchFileException e) {
/* 1688 */             noLongerExistsErrorFileName = path.getFileName().toString();
/* 1689 */           } catch (Exception e) {
/* 1690 */             displayedException = e;
/* 1691 */             e.printStackTrace();
/*      */           } 
/*      */         }
/*      */         
/* 1695 */         ImGui.closeCurrentPopup();
/*      */       } 
/* 1697 */       ImGui.sameLine();
/* 1698 */       if (ImGui.button(AxiomI18n.get("axiom.widget.cancel"))) {
/* 1699 */         ImGui.closeCurrentPopup();
/*      */       }
/* 1701 */       ImGuiHelper.endPopupModalCloseable();
/*      */     } 
/*      */   }
/*      */   
/*      */   private static Path getNewPath(BlueprintDirectory newDir, BlueprintOrDirectory blueprintOrDirectory) {
/* 1706 */     return newDir.path().real().resolve(blueprintOrDirectory.path().getFileName());
/*      */   }
/*      */   
/*      */   private static void moveBlueprint(BlueprintOrDirectory blueprintOrDirectory, Path path, boolean overwrite) throws IOException {
/* 1710 */     if (blueprintOrDirectory.path().real().equals(path))
/* 1711 */       return;  (new java.nio.file.CopyOption[1])[0] = StandardCopyOption.REPLACE_EXISTING; Files.move(blueprintOrDirectory.path().real(), path, overwrite ? new java.nio.file.CopyOption[1] : new java.nio.file.CopyOption[0]);
/*      */   }
/*      */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\editor\windows\clipboard\BlueprintBrowserWindow.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */