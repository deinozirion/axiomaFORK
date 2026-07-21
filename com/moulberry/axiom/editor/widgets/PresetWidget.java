/*     */ package com.moulberry.axiom.editor.widgets;
/*     */ 
/*     */ import com.moulberry.axiom.editor.ImGuiHelper;
/*     */ import com.moulberry.axiom.i18n.AxiomI18n;
/*     */ import com.moulberry.axiom.tools.Tool;
/*     */ import imgui.ImGui;
/*     */ import java.nio.file.DirectoryStream;
/*     */ import java.nio.file.Files;
/*     */ import java.nio.file.Path;
/*     */ import java.util.List;
/*     */ import java.util.Map;
/*     */ import java.util.Optional;
/*     */ import java.util.Set;
/*     */ import java.util.function.Consumer;
/*     */ import net.minecraft.class_2487;
/*     */ 
/*     */ public class PresetWidget {
/*     */   private final Consumer<class_2487> loadSettings;
/*     */   private final Consumer<class_2487> writeSettings;
/*     */   private final Path path;
/*     */   
/*     */   private static final class NamedPreset extends Record {
/*     */     private final String name;
/*     */     
/*  25 */     private NamedPreset(String name, Path path, class_2487 settings) { this.name = name; this.path = path; this.settings = settings; } private final Path path; private final class_2487 settings; public final String toString() { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> toString : (Lcom/moulberry/axiom/editor/widgets/PresetWidget$NamedPreset;)Ljava/lang/String;
/*     */       //   6: areturn
/*     */       // Line number table:
/*     */       //   Java source line number -> byte code offset
/*     */       //   #25	-> 0
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lcom/moulberry/axiom/editor/widgets/PresetWidget$NamedPreset; } public final int hashCode() { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> hashCode : (Lcom/moulberry/axiom/editor/widgets/PresetWidget$NamedPreset;)I
/*     */       //   6: ireturn
/*     */       // Line number table:
/*     */       //   Java source line number -> byte code offset
/*     */       //   #25	-> 0
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lcom/moulberry/axiom/editor/widgets/PresetWidget$NamedPreset; } public final boolean equals(Object o) { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: aload_1
/*     */       //   2: <illegal opcode> equals : (Lcom/moulberry/axiom/editor/widgets/PresetWidget$NamedPreset;Ljava/lang/Object;)Z
/*     */       //   7: ireturn
/*     */       // Line number table:
/*     */       //   Java source line number -> byte code offset
/*     */       //   #25	-> 0
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	8	0	this	Lcom/moulberry/axiom/editor/widgets/PresetWidget$NamedPreset;
/*  25 */       //   0	8	1	o	Ljava/lang/Object; } public String name() { return this.name; } public Path path() { return this.path; } public class_2487 settings() { return this.settings; }
/*     */   
/*     */   }
/*     */ 
/*     */   
/*  30 */   private final int[] activePreset = new int[] { 0 };
/*  31 */   private final ImString createPresetName = new ImString(64);
/*  32 */   private NamedPreset[] loadedPresets = new NamedPreset[0];
/*  33 */   private String[] presetNames = new String[] { AxiomI18n.getOrDefault("axiom.preset.default", "Default") };
/*  34 */   private final SearchableCombo searchableCombo = new SearchableCombo(new String[0]);
/*     */   
/*     */   private boolean loaded = false;
/*     */   private Map<String, class_2487> defaultPresets;
/*     */   
/*     */   public PresetWidget(Consumer<class_2487> loadSettings, Consumer<class_2487> writeSettings, String identifier, Map<String, class_2487> defaultPresets) {
/*  40 */     this.loadSettings = loadSettings;
/*  41 */     this.writeSettings = writeSettings;
/*  42 */     this.path = Axiom.getInstance().getConfigDirectory().resolve("tool_presets").resolve(identifier);
/*  43 */     this.activePreset[0] = 0;
/*  44 */     this.defaultPresets = defaultPresets;
/*     */   }
/*     */   
/*     */   public PresetWidget(Consumer<class_2487> loadSettings, Consumer<class_2487> writeSettings, String identifier) {
/*  48 */     this(loadSettings, writeSettings, identifier, null);
/*     */   }
/*     */   
/*     */   public PresetWidget(Tool tool, String identifier) {
/*  52 */     this(tool::loadSettings, tool::writeSettings, identifier);
/*     */   }
/*     */   
/*     */   private Set<String> getLoadedDefaults() {
/*     */     try {
/*  57 */       Set<String> defaults = new HashSet<>();
/*     */       
/*  59 */       DirectoryStream<Path> stream = Files.newDirectoryStream(this.path); 
/*  60 */       try { for (Path child : stream) {
/*  61 */           if (child.endsWith(".defaults")) {
/*  62 */             defaults.addAll(Files.readAllLines(child));
/*     */           }
/*     */         } 
/*  65 */         if (stream != null) stream.close();  } catch (Throwable throwable) { if (stream != null)
/*     */           try { stream.close(); } catch (Throwable throwable1) { throwable.addSuppressed(throwable1); }   throw throwable; }
/*  67 */        return defaults;
/*  68 */     } catch (Exception e) {
/*  69 */       return Set.of();
/*     */     } 
/*     */   }
/*     */   
/*     */   private void loadPresetsFromDisk(@Nullable Path select) {
/*     */     try {
/*  75 */       List<NamedPreset> namedPresets = new ArrayList<>();
/*     */       
/*  77 */       DirectoryStream<Path> stream = Files.newDirectoryStream(this.path); 
/*  78 */       try { for (Path child : stream) {
/*  79 */           if (child.toString().endsWith(".nbt")) {
/*  80 */             class_2487 preset = class_2507.method_30613(child, class_2505.method_53898());
/*     */             
/*  82 */             Optional<String> nameOptional = VersionUtilsNbt.helperCompoundTagGetString(preset, "Name");
/*  83 */             if (nameOptional.isEmpty())
/*  84 */               continue;  Optional<class_2487> settingsOptional = VersionUtilsNbt.helperCompoundTagGetCompound(preset, "Settings");
/*  85 */             if (settingsOptional.isEmpty())
/*     */               continue; 
/*  87 */             String name = nameOptional.get();
/*  88 */             class_2487 settings = settingsOptional.get();
/*  89 */             namedPresets.add(new NamedPreset(name, child, settings));
/*     */           } 
/*     */         } 
/*  92 */         if (stream != null) stream.close();  } catch (Throwable throwable) { if (stream != null)
/*     */           try { stream.close(); } catch (Throwable throwable1) { throwable.addSuppressed(throwable1); }   throw throwable; }
/*  94 */        namedPresets.sort(Comparator.comparing(preset -> ((NamedPreset)preset).name(), String::compareToIgnoreCase)
/*  95 */           .thenComparing(preset -> ((NamedPreset)preset).path().toString(), String::compareToIgnoreCase));
/*     */       
/*  97 */       List<String> presetNames = new ArrayList<>();
/*  98 */       presetNames.add(AxiomI18n.getOrDefault("axiom.preset.default", "Default"));
/*     */       
/* 100 */       int selectedIndex = -1;
/*     */       
/* 102 */       for (int i = 0; i < namedPresets.size(); i++) {
/* 103 */         NamedPreset preset = namedPresets.get(i);
/*     */         
/* 105 */         presetNames.add(preset.name());
/* 106 */         if (preset.path.equals(select)) {
/* 107 */           selectedIndex = i + 1;
/*     */         }
/*     */       } 
/*     */       
/* 111 */       this.activePreset[0] = selectedIndex;
/* 112 */       this.presetNames = presetNames.<String>toArray(new String[0]);
/* 113 */       this.searchableCombo.setElements(this.presetNames);
/* 114 */       this.loadedPresets = namedPresets.<NamedPreset>toArray(new NamedPreset[0]);
/* 115 */     } catch (Exception e) {
/* 116 */       e.printStackTrace();
/* 117 */       this.activePreset[0] = -1;
/* 118 */       this.presetNames = new String[] { AxiomI18n.getOrDefault("axiom.preset.default", "Default") };
/* 119 */       this.searchableCombo.setElements(this.presetNames);
/* 120 */       this.loadedPresets = new NamedPreset[0];
/*     */     } 
/*     */   }
/*     */   
/*     */   public int getPresetCount() {
/* 125 */     loadIfNeeded();
/* 126 */     return this.loadedPresets.length;
/*     */   }
/*     */   
/*     */   public void setDefault() {
/* 130 */     this.activePreset[0] = 0;
/*     */   }
/*     */   
/*     */   public void displayImgui(boolean changed) {
/* 134 */     displayImgui(changed, true);
/*     */   }
/*     */   
/*     */   public void displayImgui(boolean changed, boolean canCreatePreset) {
/* 138 */     loadIfNeeded();
/*     */     
/* 140 */     if (changed || this.activePreset[0] >= this.presetNames.length) {
/* 141 */       this.activePreset[0] = -1;
/*     */     }
/*     */     
/* 144 */     if (this.searchableCombo.render("##PresetCombo", this.activePreset)) {
/* 145 */       if (this.activePreset[0] == 0) {
/*     */         
/* 147 */         this.loadSettings.accept(new class_2487());
/* 148 */       } else if (this.activePreset[0] > 0) {
/* 149 */         this.loadSettings.accept((this.loadedPresets[this.activePreset[0] - 1]).settings);
/*     */       } 
/*     */     }
/*     */     
/* 153 */     if (ImGuiHelper.beginPopup("CreatePreset")) {
/* 154 */       ImGui.setNextItemWidth(160.0F);
/* 155 */       ImGui.inputText(AxiomI18n.get("axiom.preset.name"), this.createPresetName);
/* 156 */       if (ImGui.button(AxiomI18n.get("axiom.preset.save"))) {
/* 157 */         String name = ImGuiHelper.getString(this.createPresetName);
/*     */         
/* 159 */         Path saveTo = null;
/*     */         
/*     */         try {
/* 162 */           String filename = class_4239.method_19773(this.path, name
/* 163 */               .toLowerCase(Locale.ROOT).replace(" ", "_"), ".nbt");
/*     */           
/* 165 */           class_2487 settings = new class_2487();
/* 166 */           this.writeSettings.accept(settings);
/*     */           
/* 168 */           class_2487 preset = new class_2487();
/* 169 */           preset.method_10582("Name", name);
/* 170 */           preset.method_10582("Version", Authorization.getUserAgent());
/* 171 */           preset.method_10566("Settings", (class_2520)settings);
/*     */           
/* 173 */           saveTo = this.path.resolve(filename);
/* 174 */           class_2507.method_30614(preset, saveTo);
/* 175 */         } catch (Exception e) {
/* 176 */           e.printStackTrace();
/*     */         } 
/*     */ 
/*     */         
/* 180 */         loadPresetsFromDisk(saveTo);
/*     */         
/* 182 */         ImGui.closeCurrentPopup();
/*     */       } 
/* 184 */       ImGui.endPopup();
/*     */     } 
/*     */     
/* 187 */     if (this.activePreset[0] < 0) {
/* 188 */       if (canCreatePreset) {
/* 189 */         ImGui.sameLine();
/* 190 */         if (ImGui.button("+")) {
/* 191 */           ImGui.openPopup("CreatePreset");
/* 192 */           this.createPresetName.set("", false);
/*     */         } 
/* 194 */         ImGuiHelper.tooltip(AxiomI18n.get("axiom.preset.create_new_preset"));
/*     */       } 
/* 196 */     } else if (this.activePreset[0] > 0) {
/* 197 */       String tooltip = AxiomI18n.get("axiom.preset.delete", new Object[] { this.presetNames[this.activePreset[0]] });
/* 198 */       ImGui.sameLine();
/* 199 */       if (ImGui.button("X")) {
/*     */         try {
/* 201 */           NamedPreset preset = this.loadedPresets[this.activePreset[0] - 1];
/* 202 */           Files.delete(preset.path);
/* 203 */         } catch (Exception e) {
/* 204 */           e.printStackTrace();
/*     */         } 
/*     */ 
/*     */         
/* 208 */         loadPresetsFromDisk(null);
/*     */       } 
/* 210 */       ImGuiHelper.tooltip(tooltip);
/*     */     } 
/*     */   }
/*     */   
/*     */   private void loadIfNeeded() {
/* 215 */     if (!this.loaded) {
/* 216 */       this.loaded = true;
/*     */       
/*     */       try {
/* 219 */         Files.createDirectories(this.path, (FileAttribute<?>[])new FileAttribute[0]);
/* 220 */       } catch (Exception e) {
/* 221 */         e.printStackTrace();
/*     */       } 
/*     */       
/* 224 */       loadPresetsFromDisk(null);
/*     */       
/* 226 */       boolean reloadFromDisk = false;
/*     */       
/* 228 */       if (this.defaultPresets != null) {
/* 229 */         Set<String> alreadyLoaded = getLoadedDefaults();
/*     */         
/* 231 */         if (!alreadyLoaded.containsAll(this.defaultPresets.keySet())) {
/* 232 */           StringBuilder defaultFile = new StringBuilder();
/*     */           
/* 234 */           label40: for (Map.Entry<String, class_2487> entry : this.defaultPresets.entrySet()) {
/* 235 */             defaultFile.append(entry.getKey());
/* 236 */             defaultFile.append("\n");
/*     */ 
/*     */             
/* 239 */             if (alreadyLoaded.contains(entry.getKey())) {
/*     */               continue;
/*     */             }
/*     */             
/* 243 */             for (NamedPreset loadedPreset : this.loadedPresets) {
/* 244 */               if (loadedPreset.name.trim().equalsIgnoreCase(((String)entry.getKey()).trim())) {
/*     */                 continue label40;
/*     */               }
/*     */             } 
/*     */             
/* 249 */             String name = entry.getKey();
/* 250 */             class_2487 settings = entry.getValue();
/*     */             
/*     */             try {
/* 253 */               String filename = class_4239.method_19773(this.path, name
/* 254 */                   .toLowerCase(Locale.ROOT).replace(" ", "_"), ".nbt");
/*     */               
/* 256 */               class_2487 preset = new class_2487();
/* 257 */               preset.method_10582("Name", name);
/* 258 */               preset.method_10582("Version", Authorization.getUserAgent());
/* 259 */               preset.method_10566("Settings", (class_2520)settings);
/*     */               
/* 261 */               class_2507.method_30614(preset, this.path.resolve(filename));
/* 262 */               reloadFromDisk = true;
/* 263 */             } catch (Exception e) {
/* 264 */               e.printStackTrace();
/*     */             } 
/*     */           } 
/*     */           
/*     */           try {
/* 269 */             Files.writeString(this.path.resolve(".defaults"), defaultFile.toString(), new java.nio.file.OpenOption[0]);
/* 270 */           } catch (Exception exception) {}
/*     */         } 
/*     */       } 
/*     */ 
/*     */       
/* 275 */       if (reloadFromDisk) {
/* 276 */         loadPresetsFromDisk(null);
/*     */       }
/*     */       
/* 279 */       this.activePreset[0] = 0;
/*     */     } 
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\editor\widgets\PresetWidget.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */