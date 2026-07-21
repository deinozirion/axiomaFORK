/*     */ package com.moulberry.axiom.displayentity;
/*     */ import com.google.gson.Gson;
/*     */ import com.google.gson.JsonArray;
/*     */ import com.google.gson.JsonElement;
/*     */ import com.google.gson.JsonObject;
/*     */ import com.google.gson.JsonPrimitive;
/*     */ import com.mojang.serialization.DataResult;
/*     */ import com.moulberry.axiom.i18n.AxiomI18n;
/*     */ import com.moulberry.axiom.utils.ItemStackDataHelper;
/*     */ import java.io.BufferedReader;
/*     */ import java.util.ArrayList;
/*     */ import java.util.Collections;
/*     */ import java.util.Comparator;
/*     */ import java.util.HashSet;
/*     */ import java.util.List;
/*     */ import net.minecraft.class_10430;
/*     */ import net.minecraft.class_10434;
/*     */ import net.minecraft.class_10435;
/*     */ import net.minecraft.class_10437;
/*     */ import net.minecraft.class_10439;
/*     */ import net.minecraft.class_10448;
/*     */ import net.minecraft.class_10451;
/*     */ import net.minecraft.class_10460;
/*     */ import net.minecraft.class_10461;
/*     */ import net.minecraft.class_10478;
/*     */ import net.minecraft.class_10489;
/*     */ import net.minecraft.class_10494;
/*     */ import net.minecraft.class_124;
/*     */ import net.minecraft.class_1799;
/*     */ import net.minecraft.class_1800;
/*     */ import net.minecraft.class_2561;
/*     */ import net.minecraft.class_2583;
/*     */ import net.minecraft.class_2960;
/*     */ import net.minecraft.class_310;
/*     */ import net.minecraft.class_3298;
/*     */ import net.minecraft.class_3300;
/*     */ import net.minecraft.class_4590;
/*     */ import net.minecraft.class_746;
/*     */ import net.minecraft.class_7706;
/*     */ import net.minecraft.class_8104;
/*     */ import net.minecraft.class_811;
/*     */ import net.minecraft.class_9280;
/*     */ import net.minecraft.class_9334;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ import org.joml.Quaternionf;
/*     */ import org.joml.Vector3f;
/*     */ 
/*     */ public class ItemList {
/*  49 */   public static ItemList INSTANCE = new ItemList();
/*     */   
/*  51 */   public List<Entry> customEntriesDefinedByPacket = new ArrayList<>(); public static final class Entry extends Record { private final class_1799 itemStack; private final class_2960 location; private final String searchKey; @Nullable
/*     */     private final class_4590 defaultItemDisplayTransformation; @Nullable
/*  53 */     private final class_8104 defaultItemDisplayBrightness; public Entry(class_1799 itemStack, class_2960 location, String searchKey, @Nullable class_4590 defaultItemDisplayTransformation, @Nullable class_8104 defaultItemDisplayBrightness) { this.itemStack = itemStack; this.location = location; this.searchKey = searchKey; this.defaultItemDisplayTransformation = defaultItemDisplayTransformation; this.defaultItemDisplayBrightness = defaultItemDisplayBrightness; } public final String toString() { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> toString : (Lcom/moulberry/axiom/displayentity/ItemList$Entry;)Ljava/lang/String;
/*     */       //   6: areturn
/*     */       // Line number table:
/*     */       //   Java source line number -> byte code offset
/*     */       //   #53	-> 0
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*  53 */       //   0	7	0	this	Lcom/moulberry/axiom/displayentity/ItemList$Entry; } public class_1799 itemStack() { return this.itemStack; } public final int hashCode() { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> hashCode : (Lcom/moulberry/axiom/displayentity/ItemList$Entry;)I
/*     */       //   6: ireturn
/*     */       // Line number table:
/*     */       //   Java source line number -> byte code offset
/*     */       //   #53	-> 0
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lcom/moulberry/axiom/displayentity/ItemList$Entry; } public final boolean equals(Object o) { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: aload_1
/*     */       //   2: <illegal opcode> equals : (Lcom/moulberry/axiom/displayentity/ItemList$Entry;Ljava/lang/Object;)Z
/*     */       //   7: ireturn
/*     */       // Line number table:
/*     */       //   Java source line number -> byte code offset
/*     */       //   #53	-> 0
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	8	0	this	Lcom/moulberry/axiom/displayentity/ItemList$Entry;
/*  53 */       //   0	8	1	o	Ljava/lang/Object; } public class_2960 location() { return this.location; } public String searchKey() { return this.searchKey; } @Nullable public class_4590 defaultItemDisplayTransformation() { return this.defaultItemDisplayTransformation; } @Nullable public class_8104 defaultItemDisplayBrightness() { return this.defaultItemDisplayBrightness; }
/*     */      }
/*     */   
/*  56 */   private String lastSearch = "";
/*     */   
/*     */   private boolean lastOnlyCustomModels = false;
/*     */   
/*     */   private List<Entry> searchedItems;
/*  61 */   private final List<Entry> itemsStartsWith = new ArrayList<>();
/*  62 */   private final List<Entry> itemsContains = new ArrayList<>();
/*     */   
/*     */   private List<Entry> itemsAll;
/*     */   
/*     */   private List<Entry> itemsAllLengthSorted;
/*     */   
/*     */   private List<Entry> itemsCustom;
/*     */   private List<Entry> itemsCustomLengthSorted;
/*     */   private boolean isDirty = false;
/*     */   
/*     */   private ItemList() {
/*  73 */     this.searchedItems = this.itemsAll = List.of();
/*  74 */     this.itemsAllLengthSorted = List.of();
/*     */     
/*  76 */     CommonLifecycleEvents.TAGS_LOADED.register((registries, client) -> {
/*     */           if (client)
/*     */             this.isDirty = true; 
/*     */         });
/*     */   }
/*     */   public void markDirty() {
/*  82 */     this.isDirty = true;
/*     */   }
/*     */   
/*     */   private void reload() {
/*  86 */     this.isDirty = false;
/*     */ 
/*     */     
/*  89 */     ArrayList<Entry> itemsAll = new ArrayList<>();
/*  90 */     ArrayList<Entry> itemsCustom = new ArrayList<>();
/*  91 */     ArrayList<Entry> itemsCustomImportant = new ArrayList<>();
/*     */     
/*  93 */     class_746 player = (class_310.method_1551()).field_1724;
/*  94 */     if (player != null) {
/*  95 */       class_7706.method_47330(player.field_3944.method_45735(), (player
/*  96 */           .method_7338() && ((Boolean)(class_310.method_1551()).field_1690.method_47395().method_41753()).booleanValue()), (class_7225.class_7874)player
/*  97 */           .method_37908().method_30349());
/*     */     }
/*     */     
/* 100 */     class_3300 resourceManager = class_310.method_1551().method_1478();
/*     */     
/* 102 */     Vector3f defaultTranslation = new Vector3f();
/* 103 */     Quaternionf defaultLeftRotation = new Quaternionf();
/* 104 */     Vector3f defaultScale = new Vector3f(1.0F, 1.0F, 1.0F);
/* 105 */     Quaternionf defaultRightRotation = new Quaternionf();
/*     */     
/* 107 */     HashSet<String> registeredModels = new HashSet<>();
/*     */     
/* 109 */     boolean loggedError = false;
/*     */     
/* 111 */     for (class_1799 stack : class_7706.method_47344().method_45414()) {
/* 112 */       if (stack.method_7960()) {
/*     */         continue;
/*     */       }
/*     */       
/* 116 */       class_2960 location = class_7923.field_41178.method_10221(stack.method_7909());
/*     */       
/* 118 */       String name = AxiomI18n.get(stack.method_7909().method_7876());
/* 119 */       Entry defaultItemEntry = new Entry(stack, location, createSearchKey(name), null, null);
/* 120 */       itemsAll.add(defaultItemEntry);
/*     */ 
/*     */       
/* 123 */       List<class_3298> resourceStack = resourceManager.method_14489(class_2960.method_60655(location.method_12836(), "items/" + location.method_12832() + ".json"));
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 128 */       Gson gson = new Gson();
/* 129 */       for (class_3298 resource : resourceStack) { 
/* 130 */         try { BufferedReader bufferedReader = resource.method_43039(); 
/* 131 */           try { JsonObject object = (JsonObject)class_3518.method_15276(gson, bufferedReader, JsonObject.class);
/*     */ 
/*     */             
/* 134 */             registerAdditionalCustomModelsModern(stack, object, registeredModels, defaultTranslation, defaultLeftRotation, defaultScale, defaultRightRotation, location, itemsCustomImportant, itemsCustom);
/*     */ 
/*     */ 
/*     */             
/* 138 */             if (bufferedReader != null) bufferedReader.close();  } catch (Throwable throwable) { if (bufferedReader != null) try { bufferedReader.close(); } catch (Throwable throwable1) { throwable.addSuppressed(throwable1); }   throw throwable; }  } catch (Exception e)
/* 139 */         { if (!loggedError) {
/* 140 */             Axiom.LOGGER.error("Error finding custom model data in resourcepack", e);
/* 141 */             loggedError = true;
/*     */           }  }
/*     */          }
/*     */     
/*     */     } 
/*     */     
/* 147 */     itemsCustom.addAll(0, itemsCustomImportant);
/* 148 */     itemsCustom.addAll(0, this.customEntriesDefinedByPacket);
/* 149 */     itemsAll.addAll(0, itemsCustom);
/*     */     
/* 151 */     this.searchedItems = this.itemsAll = Collections.unmodifiableList(itemsAll);
/* 152 */     this.itemsCustom = Collections.unmodifiableList(itemsCustom);
/*     */     
/* 154 */     ArrayList<Entry> itemsAllLengthSorted = new ArrayList<>(itemsAll);
/* 155 */     itemsAllLengthSorted.sort(Comparator.comparingInt(entry -> entry.location.method_12832().length()));
/* 156 */     this.itemsAllLengthSorted = Collections.unmodifiableList(itemsAllLengthSorted);
/*     */     
/* 158 */     ArrayList<Entry> itemsCustomLengthSorted = new ArrayList<>(itemsCustom);
/* 159 */     itemsCustomLengthSorted.sort(Comparator.comparingInt(entry -> entry.location.method_12832().length()));
/* 160 */     this.itemsCustomLengthSorted = Collections.unmodifiableList(itemsCustomLengthSorted);
/*     */     
/* 162 */     this.lastSearch = "";
/* 163 */     this.lastOnlyCustomModels = false;
/*     */   }
/*     */ 
/*     */   
/*     */   private static void registerAdditionalCustomModelsModern(class_1799 stack, JsonObject object, HashSet<String> registeredModels, Vector3f defaultTranslation, Quaternionf defaultLeftRotation, Vector3f defaultScale, Quaternionf defaultRightRotation, class_2960 location, ArrayList<Entry> itemsCustomImportant, ArrayList<Entry> itemsCustom) {
/* 168 */     DataResult<class_10434> model = class_10434.field_55327.parse((DynamicOps)JsonOps.INSTANCE, object);
/* 169 */     if (!model.isSuccess()) {
/*     */       return;
/*     */     }
/* 172 */     class_10434 clientItem = (class_10434)model.getOrThrow();
/* 173 */     registerAdditionalCustomModelsModernUsingModel(stack, clientItem.comp_3385(), false, registeredModels, defaultTranslation, defaultLeftRotation, defaultScale, defaultRightRotation, location, itemsCustomImportant, itemsCustom);
/*     */   }
/*     */   
/* 176 */   private static final HashSet<Class<?>> unknownUnbakedClasses = new HashSet<>();
/*     */   
/*     */   private static void registerAdditionalCustomModelsModernUsingModel(class_1799 stack, class_10439.class_10441 unbaked, boolean hadOverride, HashSet<String> registeredModels, Vector3f defaultTranslation, Quaternionf defaultLeftRotation, Vector3f defaultScale, Quaternionf defaultRightRotation, class_2960 location, ArrayList<Entry> itemsCustomImportant, ArrayList<Entry> itemsCustom) {
/* 179 */     String modelName = null;
/*     */     
/* 181 */     if (unbaked instanceof class_10430.class_10431) { class_10430.class_10431 blockModel = (class_10430.class_10431)unbaked;
/* 182 */       modelName = blockModel.comp_3383().toString(); }
/* 183 */     else { if (unbaked instanceof net.minecraft.class_10432.class_10433)
/*     */         return; 
/* 185 */       if (unbaked instanceof class_10435.class_10436) { class_10435.class_10436 composite = (class_10435.class_10436)unbaked;
/* 186 */         for (class_10439.class_10441 model : composite.comp_3386())
/* 187 */           registerAdditionalCustomModelsModernUsingModel(stack.method_7972(), model, hadOverride, registeredModels, defaultTranslation, defaultLeftRotation, defaultScale, defaultRightRotation, location, itemsCustomImportant, itemsCustom); 
/*     */         return; }
/*     */       
/* 190 */       if (unbaked instanceof class_10437.class_10438) { class_10461 customModelDataProperty; class_10437.class_10438 conditional = (class_10437.class_10438)unbaked;
/* 191 */         boolean wasConditionAlreadyTrue = conditional.comp_3387().method_65638(stack, null, null, 0, class_811.field_4319);
/* 192 */         if (hadOverride) {
/* 193 */           class_10439.class_10441 class_104411 = wasConditionAlreadyTrue ? conditional.comp_3388() : conditional.comp_3389();
/* 194 */           registerAdditionalCustomModelsModernUsingModel(stack.method_7972(), class_104411, true, registeredModels, defaultTranslation, defaultLeftRotation, defaultScale, defaultRightRotation, location, itemsCustomImportant, itemsCustom);
/*     */         } 
/*     */         
/* 197 */         class_10460 class_10460 = conditional.comp_3387(); if (class_10460 instanceof class_10461) { customModelDataProperty = (class_10461)class_10460; }
/*     */         else
/*     */         { return; }
/*     */         
/* 201 */         boolean modifiedCondition = !wasConditionAlreadyTrue;
/*     */         
/* 203 */         class_1799 modifiedStack = stack.method_7972();
/* 204 */         class_9280 customModelData = (class_9280)modifiedStack.method_57824(class_9334.field_49637);
/* 205 */         if (customModelData == null) {
/* 206 */           customModelData = class_9280.field_55212;
/*     */         }
/*     */         
/* 209 */         ArrayList<Boolean> booleans = new ArrayList<>(customModelData.comp_3355());
/* 210 */         while (booleans.size() <= customModelDataProperty.comp_3407()) {
/* 211 */           booleans.add(Boolean.valueOf(false));
/*     */         }
/* 213 */         booleans.set(customModelDataProperty.comp_3407(), Boolean.valueOf(modifiedCondition));
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */         
/* 219 */         class_9280 newCustomModelData = new class_9280(customModelData.comp_3354(), booleans, customModelData.comp_3356(), customModelData.comp_3357());
/*     */ 
/*     */         
/* 222 */         modifiedStack.method_57379(class_9334.field_49637, newCustomModelData);
/*     */         
/* 224 */         class_10439.class_10441 model = modifiedCondition ? conditional.comp_3388() : conditional.comp_3389();
/* 225 */         registerAdditionalCustomModelsModernUsingModel(modifiedStack, model, true, registeredModels, defaultTranslation, defaultLeftRotation, defaultScale, defaultRightRotation, location, itemsCustomImportant, itemsCustom); return; }
/*     */       
/* 227 */       if (unbaked instanceof net.minecraft.class_10544.class_10545)
/*     */         return; 
/* 229 */       if (unbaked instanceof class_10448.class_10450) { class_10478 customModelDataProperty; class_10448.class_10450 rangeSelect = (class_10448.class_10450)unbaked;
/* 230 */         if (hadOverride && rangeSelect.comp_3398().isPresent()) {
/* 231 */           boolean alreadyMatches = false;
/* 232 */           float value = rangeSelect.comp_3395().method_65644(stack, null, null, 0) * rangeSelect.comp_3396();
/* 233 */           if (!Float.isNaN(value)) {
/* 234 */             for (class_10448.class_10449 class_10449 : rangeSelect.comp_3397()) {
/* 235 */               if (class_10449.comp_3393() <= value) {
/* 236 */                 alreadyMatches = true;
/*     */                 break;
/*     */               } 
/*     */             } 
/*     */           }
/* 241 */           if (!alreadyMatches) {
/* 242 */             registerAdditionalCustomModelsModernUsingModel(stack.method_7972(), rangeSelect.comp_3398().get(), true, registeredModels, defaultTranslation, defaultLeftRotation, defaultScale, defaultRightRotation, location, itemsCustomImportant, itemsCustom);
/*     */           }
/*     */         } 
/*     */         
/* 246 */         class_1800 class_1800 = rangeSelect.comp_3395(); if (class_1800 instanceof class_10478) { customModelDataProperty = (class_10478)class_1800; }
/*     */         else
/*     */         { return; }
/*     */         
/* 250 */         List<class_10448.class_10449> list = new ArrayList<>(rangeSelect.comp_3397());
/* 251 */         list.sort(class_10448.class_10449.field_55360);
/*     */         
/* 253 */         for (class_10448.class_10449 class_10449 : list) {
/* 254 */           float conditionValue = class_10449.comp_3393() / rangeSelect.comp_3396();
/*     */           
/* 256 */           class_1799 modifiedStack = stack.method_7972();
/* 257 */           class_9280 customModelData = (class_9280)modifiedStack.method_57824(class_9334.field_49637);
/* 258 */           if (customModelData == null) {
/* 259 */             customModelData = class_9280.field_55212;
/*     */           }
/*     */           
/* 262 */           ArrayList<Float> floats = new ArrayList<>(customModelData.comp_3354());
/* 263 */           while (floats.size() <= customModelDataProperty.comp_3411()) {
/* 264 */             floats.add(Float.valueOf(0.0F));
/*     */           }
/* 266 */           floats.set(customModelDataProperty.comp_3411(), Float.valueOf(conditionValue));
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */           
/* 272 */           class_9280 newCustomModelData = new class_9280(floats, customModelData.comp_3355(), customModelData.comp_3356(), customModelData.comp_3357());
/*     */ 
/*     */           
/* 275 */           modifiedStack.method_57379(class_9334.field_49637, newCustomModelData);
/*     */           
/* 277 */           registerAdditionalCustomModelsModernUsingModel(modifiedStack, class_10449.comp_3394(), true, registeredModels, defaultTranslation, defaultLeftRotation, defaultScale, defaultRightRotation, location, itemsCustomImportant, itemsCustom);
/*     */         }  }
/* 279 */       else { if (unbaked instanceof class_10451.class_10453) { class_10489 customModelDataProperty; class_10451.class_10453 select = (class_10451.class_10453)unbaked;
/* 280 */           if (hadOverride && select.comp_3402().isPresent()) {
/* 281 */             boolean bool = false;
/* 282 */             Object value = select.comp_3401().comp_3403().method_65676(stack, null, null, 0, class_811.field_4319);
/* 283 */             if (value != null) {
/* 284 */               for (class_10451.class_10452<?> aCase : (Iterable<class_10451.class_10452<?>>)select.comp_3401().comp_3404()) {
/* 285 */                 if (aCase.comp_3399().contains(value)) {
/* 286 */                   bool = true;
/*     */                   break;
/*     */                 } 
/*     */               } 
/*     */             }
/* 291 */             if (!bool) {
/* 292 */               registerAdditionalCustomModelsModernUsingModel(stack.method_7972(), select.comp_3402().get(), true, registeredModels, defaultTranslation, defaultLeftRotation, defaultScale, defaultRightRotation, location, itemsCustomImportant, itemsCustom);
/*     */             }
/*     */           } 
/*     */           
/* 296 */           class_10494 class_10494 = select.comp_3401().comp_3403(); if (class_10494 instanceof class_10489) { customModelDataProperty = (class_10489)class_10494; }
/*     */           else
/*     */           { return; }
/*     */           
/* 300 */           for (class_10451.class_10452<?> class_10452 : (Iterable<class_10451.class_10452<?>>)select.comp_3401().comp_3404()) {
/* 301 */             if (class_10452.comp_3399().isEmpty()) {
/*     */               continue;
/*     */             }
/* 304 */             String str = (String)class_10452.comp_3399().get(0); if (str instanceof String) { String string = str;
/*     */ 
/*     */               
/* 307 */               class_1799 modifiedStack = stack.method_7972();
/* 308 */               class_9280 customModelData = (class_9280)modifiedStack.method_57824(class_9334.field_49637);
/* 309 */               if (customModelData == null) {
/* 310 */                 customModelData = class_9280.field_55212;
/*     */               }
/*     */               
/* 313 */               ArrayList<String> strings = new ArrayList<>(customModelData.comp_3356());
/* 314 */               while (strings.size() <= customModelDataProperty.comp_3415()) {
/* 315 */                 strings.add("");
/*     */               }
/* 317 */               strings.set(customModelDataProperty.comp_3415(), string);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */               
/* 323 */               class_9280 newCustomModelData = new class_9280(customModelData.comp_3354(), customModelData.comp_3355(), strings, customModelData.comp_3357());
/*     */ 
/*     */               
/* 326 */               modifiedStack.method_57379(class_9334.field_49637, newCustomModelData);
/*     */               
/* 328 */               registerAdditionalCustomModelsModernUsingModel(modifiedStack, class_10452.comp_3400(), true, registeredModels, defaultTranslation, defaultLeftRotation, defaultScale, defaultRightRotation, location, itemsCustomImportant, itemsCustom); }
/*     */           
/*     */           }  return; }
/* 331 */          if (unbaked instanceof net.minecraft.class_10455.class_10456)
/*     */           return; 
/* 333 */         if (unknownUnbakedClasses.add(unbaked.getClass())) {
/* 334 */           System.err.println("Axiom: Unknown unbaked model type, unhandled: " + String.valueOf(unbaked.getClass())); return;
/*     */         }  }
/*     */        }
/*     */     
/* 338 */     if (!hadOverride || modelName == null || !registeredModels.add(modelName)) {
/*     */       return;
/*     */     }
/*     */     
/* 342 */     stack = stack.method_7972();
/* 343 */     ItemStackDataHelper.setHoverName(stack, (class_2561)class_2561.method_43470(modelName).method_10862(class_2583.field_24360.method_10978(Boolean.valueOf(false)).method_10977(class_124.field_1054)));
/*     */     
/* 345 */     String searchKey = modelName.replaceAll("[^a-zA-Z]", "");
/* 346 */     if (searchKey.isEmpty()) {
/* 347 */       searchKey = AxiomI18n.get(stack.method_7909().method_7876());
/*     */     }
/* 349 */     Entry entry = new Entry(stack, location, createSearchKey(searchKey), null, null);
/*     */     
/* 351 */     itemsCustom.add(entry);
/*     */   }
/*     */ 
/*     */   
/*     */   private static void registerAdditionalCustomModelsLegacy(class_1799 stack, JsonObject object, HashSet<String> registeredModels, Vector3f defaultTranslation, Quaternionf defaultLeftRotation, Vector3f defaultScale, Quaternionf defaultRightRotation, class_2960 location, ArrayList<Entry> itemsCustomImportant, ArrayList<Entry> itemsCustom) {
/* 356 */     JsonArray overrides = object.getAsJsonArray("overrides");
/* 357 */     if (overrides == null) {
/*     */       return;
/*     */     }
/* 360 */     for (JsonElement override : overrides) {
/*     */       try {
/* 362 */         JsonObject overrideObj = override.getAsJsonObject();
/* 363 */         JsonObject predicate = overrideObj.getAsJsonObject("predicate");
/* 364 */         JsonElement customModelData = predicate.get("custom_model_data");
/* 365 */         if (customModelData != null) {
/* 366 */           int customModelDataInt = customModelData.getAsInt();
/*     */           
/* 368 */           class_1799 customStack = stack.method_7972();
/*     */ 
/*     */           
/* 371 */           String model = overrideObj.get("model").getAsString();
/*     */ 
/*     */           
/* 374 */           JsonElement jsonElement1 = overrideObj.get("axiom:hide"); if (jsonElement1 instanceof JsonPrimitive) { JsonPrimitive jsonPrimitive = (JsonPrimitive)jsonElement1; if (jsonPrimitive.getAsBoolean()) {
/*     */               continue;
/*     */             } }
/*     */ 
/*     */           
/* 379 */           if (!registeredModels.add(model)) {
/*     */             continue;
/*     */           }
/*     */ 
/*     */           
/* 384 */           ItemStackDataHelper.setCustomModelData(customStack, customModelDataInt);
/* 385 */           ItemStackDataHelper.setHoverName(customStack, (class_2561)class_2561.method_43470(model).method_10862(class_2583.field_24360.method_10978(Boolean.valueOf(false))
/* 386 */                 .method_10977(class_124.field_1054)));
/*     */           
/* 388 */           class_4590 defaultItemDisplayTransformation = null;
/*     */           
/* 390 */           JsonElement jsonElement2 = overrideObj.get("axiom:default_transform"); if (jsonElement2 instanceof JsonObject) { JsonObject defaultTransform = (JsonObject)jsonElement2;
/* 391 */             Vector3f translation = defaultTranslation;
/* 392 */             Quaternionf leftRotation = defaultLeftRotation;
/* 393 */             Vector3f scale = defaultScale;
/* 394 */             Quaternionf rightRotation = defaultRightRotation;
/*     */             
/* 396 */             JsonElement jsonElement = defaultTransform.get("translation"); if (jsonElement instanceof JsonArray) { JsonArray jsonArray = (JsonArray)jsonElement; if (jsonArray.size() == 3)
/*     */               {
/*     */ 
/*     */                 
/* 400 */                 translation = new Vector3f(jsonArray.get(0).getAsFloat(), jsonArray.get(1).getAsFloat(), jsonArray.get(2).getAsFloat());
/*     */               } }
/*     */ 
/*     */             
/* 404 */             jsonElement = defaultTransform.get("left_rotation"); if (jsonElement instanceof JsonArray) { JsonArray jsonArray = (JsonArray)jsonElement; if (jsonArray.size() == 4)
/*     */               {
/*     */ 
/*     */ 
/*     */                 
/* 409 */                 leftRotation = new Quaternionf(jsonArray.get(0).getAsFloat(), jsonArray.get(1).getAsFloat(), jsonArray.get(2).getAsFloat(), jsonArray.get(3).getAsFloat());
/*     */               } }
/*     */ 
/*     */             
/* 413 */             jsonElement = defaultTransform.get("scale"); if (jsonElement instanceof JsonArray) { JsonArray jsonArray = (JsonArray)jsonElement; if (jsonArray.size() == 3)
/*     */               {
/*     */ 
/*     */                 
/* 417 */                 scale = new Vector3f(jsonArray.get(0).getAsFloat(), jsonArray.get(1).getAsFloat(), jsonArray.get(2).getAsFloat());
/*     */               } }
/*     */ 
/*     */             
/* 421 */             jsonElement = defaultTransform.get("right_rotation"); if (jsonElement instanceof JsonArray) { JsonArray jsonArray = (JsonArray)jsonElement; if (jsonArray.size() == 4)
/*     */               {
/*     */ 
/*     */ 
/*     */                 
/* 426 */                 rightRotation = new Quaternionf(jsonArray.get(0).getAsFloat(), jsonArray.get(1).getAsFloat(), jsonArray.get(2).getAsFloat(), jsonArray.get(3).getAsFloat());
/*     */               } }
/*     */ 
/*     */             
/* 430 */             defaultItemDisplayTransformation = new class_4590(translation, leftRotation, scale, rightRotation); }
/*     */ 
/*     */           
/* 433 */           class_8104 defaultItemDisplayBrightness = null;
/*     */           
/* 435 */           JsonElement jsonElement3 = overrideObj.get("axiom:default_brightness"); if (jsonElement3 instanceof JsonObject) { JsonObject jsonObject = (JsonObject)jsonElement3;
/* 436 */             defaultItemDisplayBrightness = new class_8104(jsonObject.get("block").getAsInt(), jsonObject.get("sky").getAsInt()); }
/*     */ 
/*     */           
/* 439 */           String searchKey = model.replaceAll("[^a-zA-Z]", "");
/* 440 */           if (searchKey.isEmpty()) {
/* 441 */             searchKey = AxiomI18n.get(stack.method_7909().method_7876());
/*     */           }
/* 443 */           Entry entry = new Entry(customStack, location, createSearchKey(searchKey), defaultItemDisplayTransformation, defaultItemDisplayBrightness);
/*     */           
/* 445 */           JsonElement jsonElement4 = overrideObj.get("axiom:important"); if (jsonElement4 instanceof JsonPrimitive) { JsonPrimitive jsonPrimitive = (JsonPrimitive)jsonElement4; if (jsonPrimitive.getAsBoolean()) {
/* 446 */               itemsCustomImportant.add(entry); continue;
/*     */             }  }
/* 448 */            itemsCustom.add(entry);
/*     */         }
/*     */       
/* 451 */       } catch (Exception exception) {}
/*     */     } 
/*     */   }
/*     */   
/*     */   public static String createSearchKey(String string) {
/* 456 */     StringBuilder searchKey = new StringBuilder();
/* 457 */     for (char c : string.toLowerCase(Locale.ROOT).toCharArray()) {
/* 458 */       if (!Character.isWhitespace(c)) searchKey.append(c); 
/*     */     } 
/* 460 */     return searchKey.toString();
/*     */   }
/*     */   
/*     */   public void search(String search, boolean onlyCustomModels) {
/* 464 */     if (this.isDirty) reload();
/*     */     
/* 466 */     search = createSearchKey(search);
/*     */     
/* 468 */     if (search.equals(this.lastSearch) && this.lastOnlyCustomModels == onlyCustomModels)
/*     */       return; 
/* 470 */     if (search.isBlank()) {
/* 471 */       if (onlyCustomModels) {
/* 472 */         this.searchedItems = this.itemsCustom;
/*     */       } else {
/* 474 */         this.searchedItems = this.itemsAll;
/*     */       } 
/* 476 */       this.lastOnlyCustomModels = onlyCustomModels;
/* 477 */       this.lastSearch = search;
/*     */       
/*     */       return;
/*     */     } 
/* 481 */     if (!(this.searchedItems instanceof JoinedList) || !search.startsWith(this.lastSearch) || this.lastOnlyCustomModels != onlyCustomModels) {
/* 482 */       this.itemsStartsWith.clear();
/* 483 */       this.itemsContains.clear();
/* 484 */       for (Entry entry : onlyCustomModels ? this.itemsCustomLengthSorted : this.itemsAllLengthSorted) {
/* 485 */         if (entry.searchKey.startsWith(search)) {
/* 486 */           this.itemsStartsWith.add(entry); continue;
/* 487 */         }  if (entry.searchKey.contains(search)) {
/* 488 */           this.itemsContains.add(entry);
/*     */         }
/*     */       } 
/* 491 */       this.searchedItems = (List<Entry>)new JoinedList(this.itemsStartsWith, this.itemsContains);
/*     */     } else {
/* 493 */       String searchF = search;
/* 494 */       this.itemsContains.removeIf(entry -> !entry.searchKey.contains(searchF));
/* 495 */       this.itemsStartsWith.removeIf(entry -> {
/*     */             if (entry.searchKey.startsWith(searchF))
/*     */               return false;  if (entry.searchKey.contains(searchF))
/*     */               this.itemsContains.add(entry); 
/*     */             return true;
/*     */           });
/*     */     } 
/* 502 */     this.lastSearch = search;
/* 503 */     this.lastOnlyCustomModels = onlyCustomModels;
/*     */   }
/*     */   
/*     */   public String getLastSearch() {
/* 507 */     return this.lastSearch;
/*     */   }
/*     */   
/*     */   public List<Entry> getItems() {
/* 511 */     if (this.isDirty) reload(); 
/* 512 */     return this.searchedItems;
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\displayentity\ItemList.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */