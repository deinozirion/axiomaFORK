/*     */ package com.moulberry.axiom.editor.views;
/*     */ 
/*     */ import com.moulberry.axiom.Axiom;
/*     */ import com.moulberry.axiom.AxiomClient;
/*     */ import com.moulberry.axiom.ClientEvents;
/*     */ import com.moulberry.axiom.i18n.AxiomI18n;
/*     */ import com.moulberry.axiom.restrictions.AxiomPermission;
/*     */ import com.moulberry.axiom.utils.NbtHelper;
/*     */ import com.moulberry.axiom.utils.StringUtils;
/*     */ import java.net.InetSocketAddress;
/*     */ import java.net.SocketAddress;
/*     */ import java.nio.file.Files;
/*     */ import java.nio.file.Path;
/*     */ import java.nio.file.attribute.FileAttribute;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ import java.util.Objects;
/*     */ import java.util.UUID;
/*     */ import net.minecraft.class_1657;
/*     */ import net.minecraft.class_2487;
/*     */ import net.minecraft.class_2499;
/*     */ import net.minecraft.class_2505;
/*     */ import net.minecraft.class_2507;
/*     */ import net.minecraft.class_2520;
/*     */ import net.minecraft.class_310;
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
/*     */ public class ViewManager
/*     */ {
/*     */   public static final int MAX_VIEWS = 16;
/*  39 */   private static final List<View> views = new ArrayList<>();
/*  40 */   static UUID activeView = null;
/*  41 */   static int activeFrames = 0;
/*     */   static {
/*  43 */     addMainView();
/*     */   }
/*     */   
/*  46 */   private static String location = null;
/*  47 */   private static String altLocation = null;
/*  48 */   private static int saveTimer = 0;
/*     */   
/*     */   public static List<View> getViews() {
/*  51 */     return views;
/*     */   }
/*     */   
/*     */   public static void clear() {
/*  55 */     views.clear();
/*  56 */     addMainView();
/*     */   }
/*     */   
/*     */   public static void tickSaving() {
/*  60 */     if (location == null) {
/*  61 */       saveTimer = 0;
/*     */       return;
/*     */     } 
/*  64 */     if (saveTimer > 0) {
/*  65 */       saveTimer--;
/*  66 */       if (saveTimer == 0) {
/*  67 */         trySave(true);
/*     */       }
/*     */     } 
/*     */   }
/*     */   
/*     */   public static void trySave(boolean force) {
/*  73 */     if (!force && saveTimer <= 0) {
/*     */       return;
/*     */     }
/*  76 */     saveTimer = 0;
/*  77 */     if (location == null) {
/*     */       return;
/*     */     }
/*     */     try {
/*  81 */       Path viewDataPath = Axiom.getInstance().getConfigDirectory().resolve("views").resolve(location);
/*  82 */       Path altPath = (altLocation == null) ? null : Axiom.getInstance().getConfigDirectory().resolve("views").resolve(altLocation);
/*     */       
/*  84 */       if (altPath != null && !Files.exists(viewDataPath, new java.nio.file.LinkOption[0]) && Files.exists(altPath, new java.nio.file.LinkOption[0])) {
/*  85 */         viewDataPath = altPath;
/*     */       }
/*     */       
/*  88 */       if (areViewsEmpty()) {
/*  89 */         Files.deleteIfExists(viewDataPath);
/*  90 */         if (altPath != null) {
/*  91 */           Files.deleteIfExists(altPath);
/*     */         }
/*     */         
/*     */         return;
/*     */       } 
/*  96 */       class_2487 compoundTag = new class_2487();
/*  97 */       if (activeView != null) {
/*  98 */         NbtHelper.putUUID(compoundTag, "ActiveView", activeView);
/*     */       }
/*     */       
/* 101 */       class_2499 viewsTag = new class_2499();
/* 102 */       for (View view : views) {
/* 103 */         viewsTag.add(view.save());
/*     */       }
/* 105 */       compoundTag.method_10566("Views", (class_2520)viewsTag);
/*     */       
/* 107 */       Files.createDirectories(viewDataPath.getParent(), (FileAttribute<?>[])new FileAttribute[0]);
/* 108 */       class_2507.method_30614(compoundTag, viewDataPath);
/*     */       
/* 110 */       if (altPath != null && altPath != viewDataPath && !Files.exists(altPath, new java.nio.file.LinkOption[0])) {
/*     */         try {
/* 112 */           Files.createLink(altPath, viewDataPath);
/* 113 */         } catch (Exception exception) {}
/*     */       }
/* 115 */     } catch (Exception e) {
/* 116 */       Axiom.LOGGER.error("Error saving views", e);
/*     */     } 
/*     */   }
/*     */   
/*     */   private static boolean areViewsEmpty() {
/* 121 */     if (views.isEmpty()) {
/* 122 */       return true;
/*     */     }
/* 124 */     if (views.size() == 1) {
/* 125 */       View view = views.get(0);
/* 126 */       return (!view.pinLocation && !view.pinLevel);
/*     */     } 
/* 128 */     return false;
/*     */   }
/*     */   
/*     */   public static void updateLocation() {
/* 132 */     if (location != null) {
/* 133 */       trySave(false);
/*     */     }
/*     */     
/* 136 */     String oldLocation = location;
/*     */     
/* 138 */     location = null;
/* 139 */     altLocation = null;
/* 140 */     if (class_310.method_1551().method_1496()) {
/* 141 */       location = (class_310.method_1551().method_1576()).field_23784.method_27005();
/*     */     } else {
/* 143 */       SocketAddress address = class_310.method_1551().method_1562().method_48296().method_10755();
/*     */       
/* 145 */       if (address instanceof InetSocketAddress) { InetSocketAddress inetSocketAddress = (InetSocketAddress)address;
/* 146 */         location = inetSocketAddress.getAddress().getHostAddress(); }
/*     */       else
/* 148 */       { location = address.toString(); }
/*     */ 
/*     */       
/* 151 */       if (ClientEvents.lastServerAddress != null) {
/* 152 */         altLocation = ClientEvents.lastServerAddress.method_2952();
/* 153 */         altLocation = StringUtils.sanitizePath(altLocation);
/*     */       } 
/*     */     } 
/*     */     
/* 157 */     location = StringUtils.sanitizePath(location);
/*     */     
/* 159 */     if (!Objects.equals(oldLocation, location)) {
/* 160 */       views.clear();
/* 161 */       if (location != null) {
/* 162 */         Path viewDataPath = Axiom.getInstance().getConfigDirectory().resolve("views").resolve(location);
/*     */         
/* 164 */         if (!Files.exists(viewDataPath, new java.nio.file.LinkOption[0])) {
/* 165 */           if (altLocation == null) {
/*     */             return;
/*     */           }
/*     */ 
/*     */ 
/*     */           
/* 171 */           viewDataPath = Axiom.getInstance().getConfigDirectory().resolve("views").resolve(altLocation);
/*     */           
/* 173 */           if (!Files.exists(viewDataPath, new java.nio.file.LinkOption[0])) {
/*     */             return;
/*     */           }
/*     */         } 
/*     */         
/*     */         try {
/* 179 */           class_2487 compoundTag = class_2507.method_30613(viewDataPath, class_2505.method_53898());
/*     */           
/* 181 */           if (compoundTag.method_10545("ActiveView")) {
/* 182 */             activeView = NbtHelper.getUUID(compoundTag, "ActiveView");
/*     */           }
/*     */           
/* 185 */           class_2499 tagList = NbtHelper.getList(compoundTag, "Views", 10);
/* 186 */           for (class_2520 viewTag : tagList) {
/* 187 */             if (viewTag instanceof class_2487) { class_2487 viewCompoundTag = (class_2487)viewTag;
/* 188 */               views.add(View.load(viewCompoundTag)); }
/*     */           
/*     */           } 
/* 191 */         } catch (Exception e) {
/* 192 */           Axiom.LOGGER.error("Failed to load views", e);
/*     */         } 
/*     */       } 
/* 195 */       if (views.isEmpty()) {
/* 196 */         addMainView();
/*     */       }
/* 198 */       boolean activeViewIsValid = false;
/* 199 */       for (View view : views) {
/* 200 */         if (view.uuid.equals(activeView)) {
/* 201 */           activeViewIsValid = true;
/*     */           
/*     */           break;
/*     */         } 
/*     */       } 
/* 206 */       if (!activeViewIsValid) {
/* 207 */         activeView = ((View)views.get(0)).uuid;
/*     */       }
/*     */     } 
/*     */   }
/*     */   
/*     */   public static void addNewView() {
/* 213 */     if (AxiomClient.hasPermission(AxiomPermission.EDITOR_VIEWS) && views.size() < 16) {
/* 214 */       views.add(new View(AxiomI18n.get("axiom.editorui.view.new_view_name"), UUID.randomUUID(), (class_1657)(class_310.method_1551()).field_1724));
/* 215 */       dirty();
/*     */     } 
/*     */   }
/*     */   
/*     */   private static void addMainView() {
/* 220 */     if (views.isEmpty() || (AxiomClient.hasPermission(AxiomPermission.EDITOR_VIEWS) && views.size() < 16)) {
/* 221 */       UUID uuid = UUID.randomUUID();
/* 222 */       views.add(new View(AxiomI18n.get("axiom.editorui.view.main_name"), uuid, (class_1657)(class_310.method_1551()).field_1724));
/* 223 */       activeView = uuid;
/* 224 */       dirty();
/*     */     } 
/*     */   }
/*     */   
/*     */   public static void dirty() {
/* 229 */     if (saveTimer <= 0)
/* 230 */       saveTimer = 200; 
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\editor\views\ViewManager.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */