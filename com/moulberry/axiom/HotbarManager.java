/*     */ package com.moulberry.axiom;
/*     */ 
/*     */ import com.mojang.serialization.Dynamic;
/*     */ import com.mojang.serialization.DynamicOps;
/*     */ import com.moulberry.axiom.utils.DFUHelper;
/*     */ import com.moulberry.axiom.utils.ItemStackDataHelper;
/*     */ import com.moulberry.axiom.utils.StringUtils;
/*     */ import it.unimi.dsi.fastutil.ints.Int2ObjectMap;
/*     */ import it.unimi.dsi.fastutil.ints.Int2ObjectOpenHashMap;
/*     */ import it.unimi.dsi.fastutil.ints.IntIterator;
/*     */ import it.unimi.dsi.fastutil.ints.IntRBTreeSet;
/*     */ import it.unimi.dsi.fastutil.objects.ObjectIterator;
/*     */ import java.net.InetSocketAddress;
/*     */ import java.net.SocketAddress;
/*     */ import java.nio.file.Files;
/*     */ import java.nio.file.Path;
/*     */ import java.nio.file.attribute.FileAttribute;
/*     */ import java.util.Objects;
/*     */ import java.util.concurrent.locks.ReentrantLock;
/*     */ import net.minecraft.class_1208;
/*     */ import net.minecraft.class_1799;
/*     */ import net.minecraft.class_2487;
/*     */ import net.minecraft.class_2505;
/*     */ import net.minecraft.class_2507;
/*     */ import net.minecraft.class_2509;
/*     */ import net.minecraft.class_2520;
/*     */ import net.minecraft.class_310;
/*     */ import net.minecraft.class_3551;
/*     */ import net.minecraft.class_636;
/*     */ import net.minecraft.class_746;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ 
/*     */ public class HotbarManager
/*     */ {
/*  35 */   private static int activeHotbarIndex = 0;
/*  36 */   private static Int2ObjectMap<class_1799> items = (Int2ObjectMap<class_1799>)new Int2ObjectOpenHashMap();
/*     */   
/*  38 */   private static String location = null;
/*  39 */   private static String altLocation = null;
/*  40 */   private static int saveTimer = 0;
/*  41 */   private static ReentrantLock lock = new ReentrantLock();
/*     */   
/*     */   public static void clearPage() {
/*  44 */     lock.lock();
/*     */     try {
/*  46 */       int page = activeHotbarIndex / 9;
/*  47 */       int itemIndexOffset = page * 81;
/*  48 */       for (int i = 0; i < 81; i++) {
/*  49 */         items.remove(i + itemIndexOffset);
/*     */       }
/*     */       
/*  52 */       activeHotbarIndex = page * 9;
/*  53 */       if (saveTimer <= 0) {
/*  54 */         saveTimer = 200;
/*     */       }
/*     */     } finally {
/*  57 */       lock.unlock();
/*     */     } 
/*     */   }
/*     */   
/*     */   public static void clearAll() {
/*  62 */     lock.lock();
/*     */     try {
/*  64 */       activeHotbarIndex = 0;
/*  65 */       items.clear();
/*  66 */       saveTimer = 0;
/*     */     } finally {
/*  68 */       lock.unlock();
/*     */     } 
/*     */   }
/*     */   
/*     */   public static void tickSaving() {
/*  73 */     lock.lock();
/*     */     try {
/*  75 */       if (Objects.equals(location, "__global__") != Axiom.configuration.contextMenu.globalHotbars) {
/*  76 */         updateLocation();
/*     */         return;
/*     */       } 
/*  79 */       class_746 player = (class_310.method_1551()).field_1724;
/*  80 */       if (location == null || player == null) {
/*  81 */         saveTimer = 0;
/*     */         return;
/*     */       } 
/*  84 */       if (saveTimer > 0) {
/*  85 */         saveTimer--;
/*  86 */         if (saveTimer == 0) {
/*  87 */           trySave(player, true);
/*     */         }
/*     */       } 
/*     */     } finally {
/*  91 */       lock.unlock();
/*     */     } 
/*     */   }
/*     */   
/*     */   public static void trySave(@Nullable class_746 player, boolean force) {
/*  96 */     lock.lock();
/*     */     try {
/*  98 */       boolean isGlobal = Objects.equals(location, "__global__");
/*  99 */       if (!force) {
/* 100 */         boolean hasChanges = (saveTimer > 0);
/*     */         
/* 102 */         if (player != null && isGlobal) {
/* 103 */           for (int j = 0; j < 9; j++) {
/* 104 */             boolean sameItem; class_1799 itemStack = player.method_31548().method_5438(j);
/* 105 */             class_1799 current = (class_1799)items.get(activeHotbarIndex * 9 + j);
/*     */ 
/*     */             
/* 108 */             if (itemStack.method_7960()) {
/* 109 */               sameItem = (current == null || current.method_7960());
/*     */             } else {
/* 111 */               sameItem = (current != null && class_1799.method_7973(itemStack, current));
/*     */             } 
/*     */             
/* 114 */             if (!sameItem) {
/* 115 */               hasChanges = true;
/* 116 */               if (itemStack.method_7960()) {
/* 117 */                 items.remove(activeHotbarIndex * 9 + j);
/*     */               } else {
/* 119 */                 items.put(activeHotbarIndex * 9 + j, itemStack);
/*     */               } 
/*     */             } 
/*     */           } 
/*     */         }
/*     */         
/* 125 */         for (int i = 0; i < 9; i++);
/*     */ 
/*     */         
/* 128 */         if (!hasChanges) {
/*     */           return;
/*     */         }
/*     */       } 
/* 132 */       saveTimer = 0;
/* 133 */       if (location == null) {
/*     */         return;
/*     */       }
/*     */       try {
/* 137 */         Path hotbarDataPath = Axiom.getInstance().getConfigDirectory().resolve("hotbars").resolve(location);
/* 138 */         Path altPath = (altLocation == null) ? null : Axiom.getInstance().getConfigDirectory().resolve("hotbars").resolve(altLocation);
/*     */         
/* 140 */         if (altPath != null && !Files.exists(hotbarDataPath, new java.nio.file.LinkOption[0]) && Files.exists(altPath, new java.nio.file.LinkOption[0])) {
/* 141 */           hotbarDataPath = altPath;
/*     */         }
/*     */         
/* 144 */         if (activeHotbarIndex == 0 && items.isEmpty()) {
/* 145 */           Files.deleteIfExists(hotbarDataPath);
/* 146 */           if (altPath != null) {
/* 147 */             Files.deleteIfExists(altPath);
/*     */           }
/*     */           
/*     */           return;
/*     */         } 
/* 152 */         class_2487 compoundTag = new class_2487();
/* 153 */         if (isGlobal) {
/* 154 */           compoundTag.method_10556("AutomaticHotbarIndex", true);
/*     */         } else {
/* 156 */           compoundTag.method_10569("ActiveHotbarIndex", activeHotbarIndex);
/*     */         } 
/* 158 */         compoundTag.method_10569("DataVersion", DFUHelper.DATA_VERSION);
/*     */         
/* 160 */         class_2487 itemsTag = new class_2487();
/* 161 */         for (ObjectIterator<Int2ObjectMap.Entry<class_1799>> objectIterator = items.int2ObjectEntrySet().iterator(); objectIterator.hasNext(); ) { Int2ObjectMap.Entry<class_1799> entry = objectIterator.next();
/* 162 */           int key = entry.getIntKey();
/* 163 */           class_1799 itemStack = (class_1799)entry.getValue();
/* 164 */           if (!itemStack.method_7960()) {
/* 165 */             itemsTag.method_10566("" + key, ItemStackDataHelper.save(itemStack));
/*     */           } }
/*     */         
/* 168 */         compoundTag.method_10566("Items", (class_2520)itemsTag);
/*     */         
/* 170 */         Files.createDirectories(hotbarDataPath.getParent(), (FileAttribute<?>[])new FileAttribute[0]);
/* 171 */         class_2507.method_30614(compoundTag, hotbarDataPath);
/*     */         
/* 173 */         if (altPath != null && altPath != hotbarDataPath && !Files.exists(altPath, new java.nio.file.LinkOption[0])) {
/*     */           try {
/* 175 */             Files.createLink(altPath, hotbarDataPath);
/* 176 */           } catch (Exception exception) {}
/*     */         }
/* 178 */       } catch (Exception e) {
/* 179 */         Axiom.LOGGER.error("Error saving hotbars", e);
/*     */       } 
/*     */     } finally {
/* 182 */       lock.unlock();
/*     */     } 
/*     */   }
/*     */   
/*     */   public static void updateLocation() {
/* 187 */     lock.lock();
/*     */     try {
/* 189 */       class_746 player = (class_310.method_1551()).field_1724;
/* 190 */       if (location != null) {
/* 191 */         trySave(player, false);
/*     */       }
/*     */       
/* 194 */       String oldLocation = location;
/*     */       
/* 196 */       location = null;
/* 197 */       altLocation = null;
/*     */       
/* 199 */       if (player == null) {
/* 200 */         clearAll();
/*     */ 
/*     */         
/*     */         return;
/*     */       } 
/*     */       
/* 206 */       if (Axiom.configuration.contextMenu.globalHotbars) {
/* 207 */         location = "__global__";
/* 208 */       } else if (class_310.method_1551().method_1496()) {
/* 209 */         location = (class_310.method_1551().method_1576()).field_23784.method_27005();
/*     */       } else {
/* 211 */         SocketAddress address = class_310.method_1551().method_1562().method_48296().method_10755();
/*     */         
/* 213 */         if (address instanceof InetSocketAddress) { InetSocketAddress inetSocketAddress = (InetSocketAddress)address;
/* 214 */           location = inetSocketAddress.getAddress().getHostAddress(); }
/*     */         else
/* 216 */         { location = address.toString(); }
/*     */ 
/*     */         
/* 219 */         if (ClientEvents.lastServerAddress != null) {
/* 220 */           altLocation = ClientEvents.lastServerAddress.method_2952();
/* 221 */           altLocation = StringUtils.sanitizePath(altLocation);
/*     */         } 
/*     */       } 
/*     */       
/* 225 */       location = StringUtils.sanitizePath(location);
/*     */       
/* 227 */       if (!Objects.equals(oldLocation, location)) {
/* 228 */         clearAll();
/* 229 */         if (location != null) {
/*     */ 
/*     */           
/* 232 */           Path hotbarDataPath = Axiom.getInstance().getConfigDirectory().resolve("hotbars").resolve(location);
/*     */           
/* 234 */           if (!Files.exists(hotbarDataPath, new java.nio.file.LinkOption[0])) {
/* 235 */             if (altLocation == null) {
/*     */               return;
/*     */             }
/*     */ 
/*     */ 
/*     */             
/* 241 */             hotbarDataPath = Axiom.getInstance().getConfigDirectory().resolve("hotbars").resolve(altLocation);
/*     */             
/* 243 */             if (!Files.exists(hotbarDataPath, new java.nio.file.LinkOption[0])) {
/*     */               return;
/*     */             }
/*     */           } 
/*     */           
/*     */           try {
/* 249 */             class_2487 compoundTag = class_2507.method_30613(hotbarDataPath, class_2505.method_53898());
/*     */             
/* 251 */             int currentDataVersion = DFUHelper.DATA_VERSION;
/*     */             
/* 253 */             boolean automaticHotbarIndex = VersionUtilsNbt.helperCompoundTagGetBooleanOr(compoundTag, "AutomaticHotbarIndex", false);
/* 254 */             activeHotbarIndex = Math.max(0, VersionUtilsNbt.helperCompoundTagGetIntOr(compoundTag, "ActiveHotbarIndex", 0));
/* 255 */             int dataVersion = VersionUtilsNbt.helperCompoundTagGetIntOr(compoundTag, "DataVersion", currentDataVersion);
/*     */             
/* 257 */             if (dataVersion > currentDataVersion) {
/* 258 */               Axiom.LOGGER.info("Refusing to load hotbars since dataVersion (" + dataVersion + ") > currentDataVersion (" + currentDataVersion + ")");
/*     */             } else {
/* 260 */               class_2487 itemsTag = compoundTag.method_10562("Items");
/*     */               
/* 262 */               for (String key : itemsTag.method_10541()) {
/* 263 */                 int keyInt = -1;
/*     */                 try {
/* 265 */                   keyInt = Integer.parseInt(key);
/* 266 */                 } catch (Exception exception) {}
/*     */                 
/* 268 */                 if (keyInt < 0) {
/*     */                   continue;
/*     */                 }
/*     */                 
/* 272 */                 class_2487 itemCompound = itemsTag.method_10562(key);
/*     */                 
/* 274 */                 if (dataVersion != currentDataVersion) {
/*     */                   try {
/* 276 */                     Dynamic<class_2520> dynamic = new Dynamic((DynamicOps)class_2509.field_11560, itemCompound);
/* 277 */                     Dynamic<class_2520> output = class_3551.method_15450().update(class_1208.field_5712, dynamic, dataVersion, currentDataVersion);
/*     */                     
/* 279 */                     itemCompound = (class_2487)output.getValue();
/* 280 */                   } catch (Exception e) {
/* 281 */                     Axiom.LOGGER.error("Failed to data fix item stack for hotbar", e);
/*     */                   } 
/*     */                 }
/*     */                 
/* 285 */                 class_1799 itemStack = ItemStackDataHelper.loadOrEmpty(itemCompound);
/* 286 */                 if (!itemStack.method_7960()) {
/* 287 */                   items.put(keyInt, itemStack);
/*     */                 }
/*     */               } 
/*     */               
/* 291 */               if (dataVersion != currentDataVersion) {
/* 292 */                 trySave(player, true);
/*     */               }
/*     */               
/* 295 */               if (automaticHotbarIndex) {
/* 296 */                 class_1799[] hotbarItems = new class_1799[9];
/* 297 */                 for (int i = 0; i < 9; i++) {
/* 298 */                   hotbarItems[i] = player.method_31548().method_5438(i);
/*     */                 }
/*     */                 
/* 301 */                 IntRBTreeSet hotbarIndexes = new IntRBTreeSet();
/* 302 */                 IntIterator intIterator = items.keySet().intIterator();
/* 303 */                 while (intIterator.hasNext()) {
/* 304 */                   hotbarIndexes.add(intIterator.nextInt() / 9);
/*     */                 }
/*     */                 
/* 307 */                 intIterator = hotbarIndexes.intIterator();
/* 308 */                 while (intIterator.hasNext()) {
/* 309 */                   int candidateHotbarIndex = intIterator.nextInt();
/* 310 */                   boolean matches = true;
/*     */                   
/* 312 */                   for (int j = 0; j < 9; j++) {
/* 313 */                     class_1799 storedItemStack = (class_1799)items.get(candidateHotbarIndex * 9 + j);
/* 314 */                     if (hotbarItems[j].method_7960()) {
/* 315 */                       if (storedItemStack != null && !storedItemStack.method_7960()) {
/* 316 */                         matches = false;
/*     */                         
/*     */                         break;
/*     */                       } 
/* 320 */                     } else if (storedItemStack == null || !class_1799.method_7973(hotbarItems[j], storedItemStack)) {
/* 321 */                       matches = false;
/*     */                       
/*     */                       break;
/*     */                     } 
/*     */                   } 
/*     */                   
/* 327 */                   if (matches) {
/* 328 */                     activeHotbarIndex = candidateHotbarIndex;
/*     */                     break;
/*     */                   } 
/*     */                 } 
/*     */               } 
/*     */             } 
/* 334 */           } catch (Exception e) {
/* 335 */             Axiom.LOGGER.error("Failed to load hotbars", e);
/*     */           } 
/*     */         } 
/*     */       } 
/*     */     } finally {
/* 340 */       lock.unlock();
/*     */     } 
/*     */   }
/*     */   
/*     */   public static int findHotbarWithMatchingItem(class_1799 matching) {
/* 345 */     lock.lock();
/*     */     try {
/* 347 */       for (ObjectIterator<Int2ObjectMap.Entry<class_1799>> objectIterator = items.int2ObjectEntrySet().iterator(); objectIterator.hasNext(); ) { Int2ObjectMap.Entry<class_1799> entry = objectIterator.next();
/* 348 */         class_1799 itemStack = (class_1799)entry.getValue();
/* 349 */         if (itemStack == null || itemStack.method_7960()) {
/*     */           continue;
/*     */         }
/*     */         
/* 353 */         int hotbarIndex = entry.getIntKey() / 9;
/* 354 */         if (hotbarIndex == activeHotbarIndex) {
/*     */           continue;
/*     */         }
/*     */         
/* 358 */         if (class_1799.method_31577(matching, itemStack)) {
/* 359 */           return hotbarIndex;
/*     */         } }
/*     */       
/* 362 */       return -1;
/*     */     } finally {
/* 364 */       lock.unlock();
/*     */     } 
/*     */   }
/*     */   
/*     */   public static int getActiveHotbarIndex() {
/* 369 */     return activeHotbarIndex;
/*     */   }
/*     */   
/*     */   public static void setActiveHotbarIndex(int activeHotbarIndex) {
/* 373 */     lock.lock();
/*     */     try {
/* 375 */       if (activeHotbarIndex == HotbarManager.activeHotbarIndex)
/*     */         return; 
/* 377 */       class_636 gameMode = (class_310.method_1551()).field_1761;
/* 378 */       if (gameMode == null)
/* 379 */         return;  if (!(class_310.method_1551()).field_1724.method_56992())
/*     */         return; 
/* 381 */       class_746 player = (class_310.method_1551()).field_1724;
/* 382 */       if (player == null)
/*     */         return; 
/* 384 */       for (int i = 0; i < 9; i++) {
/* 385 */         class_1799 oldStack = player.method_31548().method_5438(i);
/* 386 */         if (oldStack.method_7960()) {
/* 387 */           items.remove(HotbarManager.activeHotbarIndex * 9 + i);
/*     */         } else {
/* 389 */           items.put(HotbarManager.activeHotbarIndex * 9 + i, oldStack);
/*     */         } 
/*     */         
/* 392 */         class_1799 itemStack = getItemStack(activeHotbarIndex, i);
/* 393 */         player.method_31548().method_5447(i, itemStack);
/* 394 */         gameMode.method_2909(itemStack, 36 + i);
/*     */       } 
/*     */       
/* 397 */       HotbarManager.activeHotbarIndex = activeHotbarIndex;
/* 398 */       player.field_7498.method_7623();
/*     */       
/* 400 */       if (saveTimer <= 0) {
/* 401 */         saveTimer = 200;
/*     */       }
/*     */     } finally {
/* 404 */       lock.unlock();
/*     */     } 
/*     */   }
/*     */   
/*     */   public static void setItemStack(int hotbarIndex, int itemIndex, class_1799 itemStack) {
/* 409 */     lock.lock();
/*     */     try {
/* 411 */       if (hotbarIndex == activeHotbarIndex) {
/* 412 */         class_636 gameMode = (class_310.method_1551()).field_1761;
/* 413 */         if (gameMode == null)
/* 414 */           return;  if (!(class_310.method_1551()).field_1724.method_56992())
/*     */           return; 
/* 416 */         class_746 player = (class_310.method_1551()).field_1724;
/* 417 */         if (player == null)
/*     */           return; 
/* 419 */         player.method_31548().method_5447(itemIndex, itemStack);
/* 420 */         gameMode.method_2909(itemStack, 36 + itemIndex);
/* 421 */         player.field_7498.method_7623();
/*     */       } else {
/* 423 */         if (itemStack.method_7960()) {
/* 424 */           items.remove(hotbarIndex * 9 + itemIndex);
/*     */         } else {
/* 426 */           items.put(hotbarIndex * 9 + itemIndex, itemStack.method_7972());
/*     */         } 
/*     */         
/* 429 */         if (saveTimer <= 0) {
/* 430 */           saveTimer = 200;
/*     */         }
/*     */       } 
/*     */     } finally {
/* 434 */       lock.unlock();
/*     */     } 
/*     */   }
/*     */   
/*     */   public static class_1799 getItemStack(int hotbarIndex, int itemIndex) {
/* 439 */     lock.lock();
/*     */     try {
/* 441 */       if (hotbarIndex == activeHotbarIndex) {
/* 442 */         return (class_310.method_1551()).field_1724.method_31548().method_5438(itemIndex).method_7972();
/*     */       }
/* 444 */       return ((class_1799)Objects.requireNonNullElse(items.get(hotbarIndex * 9 + itemIndex), class_1799.field_8037)).method_7972();
/*     */     } finally {
/*     */       
/* 447 */       lock.unlock();
/*     */     } 
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\HotbarManager.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */