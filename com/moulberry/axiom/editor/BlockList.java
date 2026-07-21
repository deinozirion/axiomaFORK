/*     */ package com.moulberry.axiom.editor;
/*     */ 
/*     */ import com.mojang.datafixers.util.Pair;
/*     */ import com.moulberry.axiom.collections.JoinedList;
/*     */ import com.moulberry.axiom.custom_blocks.CustomBlock;
/*     */ import com.moulberry.axiom.custom_blocks.CustomBlockState;
/*     */ import com.moulberry.axiom.datagen.MaterialBlockTagGenerator;
/*     */ import com.moulberry.axiom.editor.palette.CustomBlockStateOrTombstone;
/*     */ import com.moulberry.axiom.editor.palette.EditorPalette;
/*     */ import java.util.ArrayList;
/*     */ import java.util.Collections;
/*     */ import java.util.Comparator;
/*     */ import java.util.List;
/*     */ import java.util.Map;
/*     */ import java.util.Set;
/*     */ import java.util.function.Predicate;
/*     */ import net.minecraft.class_1124;
/*     */ import net.minecraft.class_1767;
/*     */ import net.minecraft.class_1799;
/*     */ import net.minecraft.class_2248;
/*     */ import net.minecraft.class_2680;
/*     */ import net.minecraft.class_2960;
/*     */ import net.minecraft.class_6862;
/*     */ import net.minecraft.class_6885;
/*     */ import net.minecraft.class_7225;
/*     */ import net.minecraft.class_746;
/*     */ import net.minecraft.class_7706;
/*     */ import net.minecraft.class_7923;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ 
/*     */ public class BlockList {
/*     */   public static final class MinecraftOrCustomTagSet extends Record {
/*     */     private final class_2960 name;
/*     */     @Nullable
/*     */     private final class_6885<class_2248> minecraft;
/*     */     
/*     */     @Nullable
/*  38 */     public Set<class_2960> customSet() { return this.customSet; } @Nullable private final List<class_2960> customList; @Nullable private final Set<class_2960> customSet; @Nullable public List<class_2960> customList() { return this.customList; } @Nullable public class_6885<class_2248> minecraft() { return this.minecraft; } public class_2960 name() { return this.name; } public final boolean equals(Object o) { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: aload_1
/*     */       //   2: <illegal opcode> equals : (Lcom/moulberry/axiom/editor/BlockList$MinecraftOrCustomTagSet;Ljava/lang/Object;)Z
/*     */       //   7: ireturn
/*     */       // Line number table:
/*     */       //   Java source line number -> byte code offset
/*     */       //   #38	-> 0
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	8	0	this	Lcom/moulberry/axiom/editor/BlockList$MinecraftOrCustomTagSet;
/*     */       //   0	8	1	o	Ljava/lang/Object; } public final int hashCode() { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> hashCode : (Lcom/moulberry/axiom/editor/BlockList$MinecraftOrCustomTagSet;)I
/*     */       //   6: ireturn
/*     */       // Line number table:
/*     */       //   Java source line number -> byte code offset
/*     */       //   #38	-> 0
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lcom/moulberry/axiom/editor/BlockList$MinecraftOrCustomTagSet; } public final String toString() { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> toString : (Lcom/moulberry/axiom/editor/BlockList$MinecraftOrCustomTagSet;)Ljava/lang/String;
/*     */       //   6: areturn
/*     */       // Line number table:
/*     */       //   Java source line number -> byte code offset
/*     */       //   #38	-> 0
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*  38 */       //   0	7	0	this	Lcom/moulberry/axiom/editor/BlockList$MinecraftOrCustomTagSet; } public MinecraftOrCustomTagSet(class_2960 name, @Nullable class_6885<class_2248> minecraft, @Nullable List<class_2960> customList, @Nullable Set<class_2960> customSet) { this.name = name; this.minecraft = minecraft; this.customList = customList; this.customSet = customSet; }
/*     */      public MinecraftOrCustomTagSet(class_2960 name, @Nullable class_6885<class_2248> minecraft, @Nullable Set<class_2960> customSet) {
/*  40 */       this(name, minecraft, BlockList.sortedList(customSet), customSet);
/*     */     } }
/*     */   public static final class Entry extends Record { private final CustomBlockState state; private final class_2960 location; private final String searchKeyId; private final String searchKeyLocalized; private final String translationKey;
/*  43 */     public Entry(CustomBlockState state, class_2960 location, String searchKeyId, String searchKeyLocalized, String translationKey) { this.state = state; this.location = location; this.searchKeyId = searchKeyId; this.searchKeyLocalized = searchKeyLocalized; this.translationKey = translationKey; } public final String toString() { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> toString : (Lcom/moulberry/axiom/editor/BlockList$Entry;)Ljava/lang/String;
/*     */       //   6: areturn
/*     */       // Line number table:
/*     */       //   Java source line number -> byte code offset
/*     */       //   #43	-> 0
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lcom/moulberry/axiom/editor/BlockList$Entry; } public final int hashCode() { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> hashCode : (Lcom/moulberry/axiom/editor/BlockList$Entry;)I
/*     */       //   6: ireturn
/*     */       // Line number table:
/*     */       //   Java source line number -> byte code offset
/*     */       //   #43	-> 0
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lcom/moulberry/axiom/editor/BlockList$Entry; } public final boolean equals(Object o) { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: aload_1
/*     */       //   2: <illegal opcode> equals : (Lcom/moulberry/axiom/editor/BlockList$Entry;Ljava/lang/Object;)Z
/*     */       //   7: ireturn
/*     */       // Line number table:
/*     */       //   Java source line number -> byte code offset
/*     */       //   #43	-> 0
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	8	0	this	Lcom/moulberry/axiom/editor/BlockList$Entry;
/*  43 */       //   0	8	1	o	Ljava/lang/Object; } public CustomBlockState state() { return this.state; } public class_2960 location() { return this.location; } public String searchKeyId() { return this.searchKeyId; } public String searchKeyLocalized() { return this.searchKeyLocalized; } public String translationKey() { return this.translationKey; } } public static final class TagEntry extends Record { private final BlockList.MinecraftOrCustomTagSet tag; private final String searchKey;
/*  44 */     public TagEntry(BlockList.MinecraftOrCustomTagSet tag, String searchKey) { this.tag = tag; this.searchKey = searchKey; } public final String toString() { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> toString : (Lcom/moulberry/axiom/editor/BlockList$TagEntry;)Ljava/lang/String;
/*     */       //   6: areturn
/*     */       // Line number table:
/*     */       //   Java source line number -> byte code offset
/*     */       //   #44	-> 0
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lcom/moulberry/axiom/editor/BlockList$TagEntry; } public final int hashCode() { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> hashCode : (Lcom/moulberry/axiom/editor/BlockList$TagEntry;)I
/*     */       //   6: ireturn
/*     */       // Line number table:
/*     */       //   Java source line number -> byte code offset
/*     */       //   #44	-> 0
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lcom/moulberry/axiom/editor/BlockList$TagEntry; } public final boolean equals(Object o) { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: aload_1
/*     */       //   2: <illegal opcode> equals : (Lcom/moulberry/axiom/editor/BlockList$TagEntry;Ljava/lang/Object;)Z
/*     */       //   7: ireturn
/*     */       // Line number table:
/*     */       //   Java source line number -> byte code offset
/*     */       //   #44	-> 0
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	8	0	this	Lcom/moulberry/axiom/editor/BlockList$TagEntry;
/*  44 */       //   0	8	1	o	Ljava/lang/Object; } public BlockList.MinecraftOrCustomTagSet tag() { return this.tag; } public String searchKey() { return this.searchKey; }
/*     */      }
/*     */   private static List<class_2960> sortedList(Set<class_2960> set) {
/*  47 */     if (set == null) {
/*  48 */       return null;
/*     */     }
/*  50 */     List<class_2960> list = new ArrayList<>(set);
/*  51 */     list.sort(class_2960::method_12833);
/*  52 */     return list;
/*     */   }
/*     */ 
/*     */   
/*     */   private boolean needsReload = true;
/*  57 */   private String lastSearchClean = "";
/*  58 */   private String lastSearchRaw = "";
/*     */   private boolean lastSearchHadTagPrefix = false;
/*  60 */   private Predicate<CustomBlockState> lastFilter = null;
/*     */   
/*     */   private List<Entry> searchedBlocks;
/*     */   
/*     */   private List<TagEntry> searchedTags;
/*  65 */   private final List<Entry> blocksStartsWith = new ArrayList<>();
/*  66 */   private final List<Entry> blocksContains = new ArrayList<>();
/*  67 */   private final List<TagEntry> tagsStartsWith = new ArrayList<>();
/*  68 */   private final List<TagEntry> tagsContains = new ArrayList<>();
/*     */   
/*     */   private List<Entry> blocksAll;
/*     */   private List<Entry> blocksAllLengthSorted;
/*     */   private List<TagEntry> tagsAll;
/*     */   private List<TagEntry> tagsAllLengthSorted;
/*     */   
/*     */   public BlockList() {
/*  76 */     this.searchedBlocks = this.blocksAll = List.of();
/*  77 */     this.blocksAllLengthSorted = List.of();
/*  78 */     this.searchedTags = this.tagsAll = List.of();
/*  79 */     this.tagsAllLengthSorted = List.of();
/*     */     
/*  81 */     CommonLifecycleEvents.TAGS_LOADED.register((registries, client) -> {
/*     */           if (client)
/*     */             markNeedsReload(); 
/*     */         });
/*     */   }
/*     */   public void markNeedsReload() {
/*  87 */     this.needsReload = true;
/*     */   }
/*     */   
/*     */   private void doReload() {
/*  91 */     this.needsReload = false;
/*     */ 
/*     */     
/*  94 */     ArrayList<Entry> blocksAll = new ArrayList<>();
/*  95 */     Set<class_2248> processedBlocks = new HashSet<>();
/*     */     
/*  97 */     class_746 player = (class_310.method_1551()).field_1724;
/*  98 */     if (player != null) {
/*  99 */       boolean result = class_7706.method_47330(player.field_3944.method_45735(), (player
/* 100 */           .method_7338() && ((Boolean)(class_310.method_1551()).field_1690.method_47395().method_41753()).booleanValue()), (class_7225.class_7874)player.method_37908().method_30349());
/*     */       
/* 102 */       if (result) {
/* 103 */         class_1124 sessionSearchTrees = player.field_3944.method_60347();
/* 104 */         List<class_1799> list = List.copyOf(class_7706.method_47344().method_47313());
/* 105 */         sessionSearchTrees.method_60357((class_7225.class_7874)player.method_37908().method_30349(), list);
/* 106 */         sessionSearchTrees.method_60355(list);
/*     */       } 
/*     */     } 
/*     */ 
/*     */     
/* 111 */     for (class_2248 importantBlock : ImportantBlocks.IMPORTANT_BLOCKS) {
/* 112 */       addBlockToAll(blocksAll, processedBlocks, importantBlock, true);
/*     */     }
/*     */     
/* 115 */     for (Map.Entry<class_2960, CustomBlock> mapEntry : (Iterable<Map.Entry<class_2960, CustomBlock>>)ServerCustomBlocks.customBlockMap.entrySet()) {
/* 116 */       CustomBlockState state = ((CustomBlock)mapEntry.getValue()).axiom$defaultCustomState();
/* 117 */       String name = AxiomI18n.get(((CustomBlock)mapEntry.getValue()).axiom$translationKey());
/*     */       
/* 119 */       Entry entry = new Entry(state, mapEntry.getKey(), ((CustomBlock)mapEntry.getValue()).axiom$getResourceLocation().method_12832(), createSearchKey(name), ((CustomBlock)mapEntry.getValue()).axiom$translationKey());
/* 120 */       blocksAll.add(entry);
/*     */     } 
/*     */     
/* 123 */     for (class_1799 stack : class_7706.method_47344().method_45414()) {
/* 124 */       class_2248 block = class_2248.method_9503(stack.method_7909());
/* 125 */       addBlockToAll(blocksAll, processedBlocks, block, false);
/*     */     } 
/* 127 */     for (class_2248 block : class_7923.field_41175) {
/* 128 */       addBlockToAll(blocksAll, processedBlocks, block, false);
/*     */     }
/* 130 */     this.searchedBlocks = this.blocksAll = Collections.unmodifiableList(blocksAll);
/*     */     
/* 132 */     ArrayList<Entry> blocksAllLengthSorted = new ArrayList<>(blocksAll);
/* 133 */     blocksAllLengthSorted.sort(Comparator.comparingInt(entry -> entry.location.method_12832().length()));
/* 134 */     this.blocksAllLengthSorted = Collections.unmodifiableList(blocksAllLengthSorted);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 147 */     List<TagEntry> tagsAll = class_7923.field_41175.method_40272().map(named -> Pair.of(named.method_40251(), named)).sorted(Comparator.comparing(o -> Boolean.valueOf(WeirdTags.isWeird((class_6862)o.getFirst()))).thenComparing(o -> Boolean.valueOf(!((class_6862)o.getFirst()).comp_327().method_12836().equals("axiom"))).thenComparingInt(o -> -((class_6885.class_6888)o.getSecond()).method_40247()).thenComparing(o -> ((class_6862)o.getFirst()).comp_327().method_12832())).map(e -> new TagEntry(new MinecraftOrCustomTagSet(((class_6862)e.getFirst()).comp_327(), (class_6885<class_2248>)e.getSecond(), null), createSearchKey(((class_6862)e.getFirst()).comp_327().toString()))).toList();
/*     */     
/* 149 */     if (Axiom.configuration.internal.rootEditorPalette != null) {
/* 150 */       List<TagEntry> customTags = new ArrayList<>();
/* 151 */       addCustomTags("", Axiom.configuration.internal.rootEditorPalette, customTags);
/* 152 */       customTags.addAll(tagsAll);
/* 153 */       tagsAll = Collections.unmodifiableList(customTags);
/*     */     } 
/*     */     
/* 156 */     List<class_2960> builtinTagNames = new ArrayList<>(BUILTIN_AXIOM_TAGS);
/* 157 */     for (class_1767 dyeColor : class_1767.values()) {
/* 158 */       builtinTagNames.add(class_2960.method_60654("color:" + dyeColor.method_7792()));
/*     */     }
/* 160 */     for (String value : MaterialBlockTagGenerator.blockToMaterialMap.values()) {
/* 161 */       builtinTagNames.add(class_2960.method_60654("material:" + value));
/*     */     }
/* 163 */     for (String value : MaterialBlockTagGenerator.setTypeToMaterialMap.values()) {
/* 164 */       builtinTagNames.add(class_2960.method_60654("material:" + value));
/*     */     }
/* 166 */     for (String value : MaterialBlockTagGenerator.woodTypeToMaterialMap.values()) {
/* 167 */       builtinTagNames.add(class_2960.method_60654("material:" + value));
/*     */     }
/*     */     
/* 170 */     List<TagEntry> builtinTags = new ArrayList<>();
/* 171 */     label75: for (class_2960 builtinAxiomTag : builtinTagNames) {
/* 172 */       for (TagEntry tagEntry : tagsAll) {
/* 173 */         if (tagEntry.tag.name.equals(builtinAxiomTag)) {
/*     */           continue label75;
/*     */         }
/*     */       } 
/*     */       
/* 178 */       Set<class_2960> clientTag = ClientTags.getOrCreateLocalTag(class_6862.method_40092(class_7924.field_41254, builtinAxiomTag));
/* 179 */       if (clientTag != null && !clientTag.isEmpty()) {
/* 180 */         String searchKey = createSearchKey(builtinAxiomTag.toString());
/* 181 */         builtinTags.add(new TagEntry(new MinecraftOrCustomTagSet(builtinAxiomTag, null, clientTag), searchKey));
/*     */       } 
/*     */     } 
/* 184 */     if (!builtinTags.isEmpty()) {
/* 185 */       builtinTags.addAll(tagsAll);
/* 186 */       tagsAll = Collections.unmodifiableList(builtinTags);
/*     */     } 
/*     */     
/* 189 */     this.searchedTags = this.tagsAll = tagsAll;
/*     */     
/* 191 */     ArrayList<TagEntry> tagsAllLengthSorted = new ArrayList<>(tagsAll);
/* 192 */     tagsAllLengthSorted.sort(Comparator.comparingInt(entry -> entry.tag.name.method_12832().length()));
/* 193 */     this.tagsAllLengthSorted = Collections.unmodifiableList(tagsAllLengthSorted);
/*     */     
/* 195 */     this.lastSearchClean = "";
/* 196 */     this.lastSearchRaw = "";
/* 197 */     this.lastSearchHadTagPrefix = false;
/* 198 */     this.lastFilter = null;
/*     */   }
/*     */   
/*     */   private static void addCustomTags(String prefix, EditorPalette editorPalette, List<TagEntry> tags) {
/* 202 */     for (EditorPalette subcategory : editorPalette.getSubcategories()) {
/* 203 */       String name = subcategory.getName().toLowerCase(Locale.ROOT);
/*     */       
/* 205 */       StringBuilder pathBuilder = new StringBuilder();
/* 206 */       for (char c : name.toCharArray()) {
/* 207 */         if (class_2960.method_29184(c)) {
/* 208 */           pathBuilder.append(c);
/*     */         }
/*     */       } 
/*     */       
/* 212 */       String currentPath = pathBuilder.toString();
/* 213 */       if (currentPath.isEmpty()) {
/* 214 */         currentPath = "unknown";
/*     */       }
/* 216 */       currentPath = prefix + prefix;
/*     */       
/* 218 */       if (!subcategory.getBlocks().isEmpty()) {
/* 219 */         Set<class_2960> blocks = new HashSet<>();
/*     */         
/* 221 */         for (CustomBlockStateOrTombstone block : subcategory.getBlocks()) {
/* 222 */           if (block instanceof CustomBlockState) { CustomBlockState customBlockState = (CustomBlockState)block;
/* 223 */             blocks.add(customBlockState.getVanillaState().method_26204().method_40142().method_40237().method_29177()); }
/*     */         
/*     */         } 
/*     */         
/* 227 */         if (!blocks.isEmpty()) {
/* 228 */           class_2960 location = class_2960.method_60655("custom", currentPath);
/* 229 */           String searchKey = createSearchKey(location.toString());
/*     */           
/* 231 */           tags.add(new TagEntry(new MinecraftOrCustomTagSet(location, null, blocks), searchKey));
/*     */         } 
/*     */       } 
/*     */       
/* 235 */       addCustomTags(prefix + prefix + "/", subcategory, tags);
/*     */     } 
/*     */   }
/*     */   
/*     */   private static void addBlockToAll(ArrayList<Entry> all, Set<class_2248> processedBlocks, class_2248 block, boolean allowAir) {
/* 240 */     if (processedBlocks.contains(block))
/*     */       return; 
/* 242 */     if (!allowAir && block.method_9564().method_26215())
/* 243 */       return;  if (block instanceof net.minecraft.class_2667)
/*     */       return; 
/* 245 */     Entry entry = createEntry(block.method_9564());
/* 246 */     all.add(entry);
/* 247 */     processedBlocks.add(block);
/*     */   }
/*     */   
/*     */   public static Entry createEntry(class_2680 blockState) {
/* 251 */     class_2248 block = blockState.method_26204();
/* 252 */     class_2960 location = class_7923.field_41175.method_10221(block);
/* 253 */     CustomBlockState state = (CustomBlockState)DefaultBlocks.applyDefaultProperties(blockState);
/* 254 */     String name = AxiomI18n.get(block.method_63499());
/* 255 */     return new Entry(state, location, location.method_12832(), 
/* 256 */         createSearchKey(name), block.method_63499());
/*     */   }
/*     */   
/*     */   private static String createSearchKey(String string) {
/* 260 */     StringBuilder searchKey = new StringBuilder();
/* 261 */     for (char c : string.toLowerCase(Locale.ROOT).toCharArray()) {
/* 262 */       if (!Character.isWhitespace(c)) searchKey.append(c); 
/*     */     } 
/* 264 */     return searchKey.toString();
/*     */   }
/*     */   
/*     */   public void search(String search) {
/* 268 */     search(search, null);
/*     */   }
/*     */   
/*     */   public void search(String search, Predicate<CustomBlockState> filter) {
/* 272 */     search(search, filter, false);
/*     */   }
/*     */   
/*     */   public void search(String search, Predicate<CustomBlockState> filter, boolean force) {
/* 276 */     if (this.needsReload) {
/* 277 */       doReload();
/*     */     }
/*     */     
/* 280 */     this.lastSearchRaw = search;
/*     */     
/* 282 */     if (search.startsWith("#")) {
/* 283 */       search = search.substring(1);
/*     */     }
/* 285 */     search = createSearchKey(search);
/*     */     
/* 287 */     if (!force && search.equals(this.lastSearchClean) && filter == this.lastFilter)
/*     */       return; 
/* 289 */     if (search.isBlank()) {
/* 290 */       if (filter != null) {
/* 291 */         this.searchedBlocks = new ArrayList<>();
/* 292 */         for (Entry entry : this.blocksAll) {
/* 293 */           if (filter.test(entry.state)) {
/* 294 */             this.searchedBlocks.add(entry);
/*     */           }
/*     */         } 
/*     */       } else {
/* 298 */         this.searchedBlocks = this.blocksAll;
/*     */       } 
/* 300 */       this.searchedTags = this.tagsAll;
/* 301 */       this.lastSearchClean = search;
/* 302 */       this.lastFilter = filter;
/*     */       
/*     */       return;
/*     */     } 
/* 306 */     if (force || !(this.searchedBlocks instanceof JoinedList) || !search.startsWith(this.lastSearchClean) || filter != this.lastFilter) {
/* 307 */       this.blocksStartsWith.clear();
/* 308 */       this.blocksContains.clear();
/* 309 */       for (Entry entry : this.blocksAllLengthSorted) {
/* 310 */         if (filter != null && !filter.test(entry.state))
/* 311 */           continue;  if (entry.searchKeyId.startsWith(search) || entry.searchKeyLocalized.startsWith(search)) {
/* 312 */           this.blocksStartsWith.add(entry); continue;
/* 313 */         }  if (entry.searchKeyId.contains(search) || entry.searchKeyLocalized.contains(search)) {
/* 314 */           this.blocksContains.add(entry);
/*     */         }
/*     */       } 
/* 317 */       this.searchedBlocks = (List<Entry>)new JoinedList(this.blocksStartsWith, this.blocksContains);
/*     */     } else {
/* 319 */       String searchF = search;
/* 320 */       this.blocksContains.removeIf(entry -> (!entry.searchKeyId.contains(searchF) && !entry.searchKeyLocalized.contains(searchF)));
/* 321 */       this.blocksStartsWith.removeIf(entry -> {
/*     */             if (entry.searchKeyId.startsWith(searchF) || entry.searchKeyLocalized.startsWith(searchF)) {
/*     */               return false;
/*     */             }
/*     */             
/*     */             if (entry.searchKeyId.contains(searchF) || entry.searchKeyLocalized.contains(searchF)) {
/*     */               this.blocksContains.add(entry);
/*     */             }
/*     */             return true;
/*     */           });
/*     */     } 
/* 332 */     if (this.searchedTags == this.tagsAll || !search.startsWith(this.lastSearchClean)) {
/* 333 */       this.tagsStartsWith.clear();
/* 334 */       this.tagsContains.clear();
/* 335 */       for (TagEntry entry : this.tagsAllLengthSorted) {
/*     */         
/* 337 */         if (entry.searchKey.startsWith(search)) {
/* 338 */           this.tagsStartsWith.add(entry); continue;
/* 339 */         }  if (entry.searchKey.contains(search)) {
/* 340 */           this.tagsContains.add(entry);
/*     */         }
/*     */       } 
/* 343 */       this.searchedTags = (List<TagEntry>)new JoinedList(this.tagsStartsWith, this.tagsContains);
/*     */     } else {
/* 345 */       String searchF = search;
/* 346 */       this.tagsContains.removeIf(entry -> !entry.searchKey.contains(searchF));
/* 347 */       this.tagsStartsWith.removeIf(entry -> {
/*     */             if (entry.searchKey.startsWith(searchF))
/*     */               return false;  if (entry.searchKey.contains(searchF))
/*     */               this.tagsContains.add(entry); 
/*     */             return true;
/*     */           });
/*     */     } 
/* 354 */     this.lastSearchClean = search;
/* 355 */     this.lastFilter = filter;
/*     */   }
/*     */   
/*     */   public String getLastSearchRaw() {
/* 359 */     return this.lastSearchRaw;
/*     */   }
/*     */   
/*     */   public List<Entry> getBlocks() {
/* 363 */     if (this.needsReload) {
/* 364 */       doReload();
/*     */     }
/* 366 */     return this.searchedBlocks;
/*     */   }
/*     */   
/*     */   public List<TagEntry> getTags() {
/* 370 */     if (this.needsReload) {
/* 371 */       doReload();
/*     */     }
/* 373 */     return this.searchedTags;
/*     */   }
/*     */   
/* 376 */   private static final Set<class_2960> BUILTIN_AXIOM_TAGS = Set.of((Object[])new class_2960[] { 
/* 377 */         class_2960.method_60654("axiom:concrete"), 
/* 378 */         class_2960.method_60654("axiom:concrete_powder"), 
/* 379 */         class_2960.method_60654("axiom:grayscale_blocks"), 
/* 380 */         class_2960.method_60654("axiom:infested_blocks"), 
/* 381 */         class_2960.method_60654("axiom:ore_blocks"), 
/* 382 */         class_2960.method_60654("axiom:precious_materials"), 
/* 383 */         class_2960.method_60654("axiom:tree_blocks"), 
/* 384 */         class_2960.method_60654("axiom:can_be_waterlogged"), 
/* 385 */         class_2960.method_60654("axiom:colored_blocks"), 
/* 386 */         class_2960.method_60654("axiom:existing"), 
/* 387 */         class_2960.method_60654("axiom:falling_blocks"), 
/* 388 */         class_2960.method_60654("axiom:nonsolid"), 
/* 389 */         class_2960.method_60654("axiom:plants"), 
/* 390 */         class_2960.method_60654("axiom:solid"), 
/* 391 */         class_2960.method_60654("axiom:stained_glass"), 
/* 392 */         class_2960.method_60654("axiom:underwater_plants") });
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\editor\BlockList.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */