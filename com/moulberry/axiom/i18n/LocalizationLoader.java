/*     */ package com.moulberry.axiom.i18n;
/*     */ import com.google.gson.Gson;
/*     */ import com.google.gson.GsonBuilder;
/*     */ import com.google.gson.JsonElement;
/*     */ import com.google.gson.JsonObject;
/*     */ import com.moulberry.axiom.Axiom;
/*     */ import com.moulberry.axiom.StaticValues;
/*     */ import java.io.IOException;
/*     */ import java.io.InputStream;
/*     */ import java.net.HttpURLConnection;
/*     */ import java.net.URL;
/*     */ import java.nio.channels.SeekableByteChannel;
/*     */ import java.nio.charset.StandardCharsets;
/*     */ import java.nio.file.Files;
/*     */ import java.nio.file.Path;
/*     */ import java.text.Bidi;
/*     */ import java.util.Enumeration;
/*     */ import java.util.HashMap;
/*     */ import java.util.Locale;
/*     */ import java.util.Map;
/*     */ import java.util.Set;
/*     */ import net.minecraft.class_2561;
/*     */ import net.minecraft.class_310;
/*     */ import org.apache.commons.compress.archivers.zip.ZipArchiveEntry;
/*     */ import org.apache.commons.compress.archivers.zip.ZipFile;
/*     */ import org.apache.commons.compress.utils.SeekableInMemoryByteChannel;
/*     */ 
/*     */ public class LocalizationLoader {
/*  29 */   private static final Gson GSON = (new GsonBuilder()).create();
/*     */   private static boolean attemptedLocalizationDownload = false;
/*     */   private static boolean appliedCachedTranslations = false;
/*     */   
/*     */   public static synchronized void applyCachedTranslations() {
/*     */     try {
/*  35 */       String languageCode = (class_310.method_1551()).field_1690.field_1883;
/*     */       
/*  37 */       if (!languageCode.startsWith("en")) {
/*  38 */         Path path = Axiom.getInstance().getConfigDirectory().resolve("translations.zip");
/*     */         
/*  40 */         if (Files.exists(path, new java.nio.file.LinkOption[0])) {
/*  41 */           Axiom.dbg("Using cached localizations...");
/*  42 */           byte[] cachedBytes = Files.readAllBytes(path);
/*  43 */           Map<String, byte[]> localizations = createLocalizations(cachedBytes);
/*  44 */           LocalizationSource.INSTANCE.setResources(new LoadedPackResources("axiom_translations", 
/*  45 */                 (class_2561)class_2561.method_43470("Axiom Translations"), localizations));
/*  46 */           appliedCachedTranslations = true;
/*     */         } 
/*     */       } 
/*  49 */     } catch (Exception e) {
/*  50 */       e.printStackTrace();
/*     */     } 
/*     */   }
/*     */   
/*     */   public static synchronized void languageChanged(String languageCode) {
/*  55 */     if (attemptedLocalizationDownload)
/*     */       return; 
/*  57 */     if (!languageCode.startsWith("en")) {
/*  58 */       attemptedLocalizationDownload = true;
/*  59 */       ForkJoinPool.commonPool().submit(() -> {
/*     */             try {
/*     */               Path path = Axiom.getInstance().getConfigDirectory().resolve("translations.zip");
/*     */               
/*     */               boolean wantDownload = true;
/*     */               
/*     */               boolean canDownload = true;
/*     */               
/*     */               boolean canUseCached = true;
/*     */               if (!Files.exists(path, new java.nio.file.LinkOption[0])) {
/*     */                 canUseCached = false;
/*     */               }
/*     */               int remoteCount = 0;
/*     */               try {
/*     */                 remoteCount = fetchUpdateCount();
/*     */                 Axiom.dbg("Localization update count: remote=" + remoteCount + ", last=" + Axiom.configuration.internal.lastTranslationCount);
/*     */                 if (Axiom.configuration.internal.lastTranslationCount == remoteCount) {
/*     */                   wantDownload = false;
/*     */                 }
/*  78 */               } catch (Exception e) {
/*     */                 canDownload = false;
/*     */                 
/*     */                 wantDownload = false;
/*     */               } 
/*     */               
/*     */               if (canUseCached && !wantDownload) {
/*     */                 if (appliedCachedTranslations) {
/*     */                   return;
/*     */                 }
/*     */                 
/*     */                 Axiom.dbg("Using cached localizations...");
/*     */                 byte[] cachedBytes = Files.readAllBytes(path);
/*     */                 try {
/*     */                   Map<String, byte[]> localizations = createLocalizations(cachedBytes);
/*     */                   LocalizationSource.INSTANCE.setResources(new LoadedPackResources("axiom_translations", (class_2561)class_2561.method_43470("Axiom Translations"), localizations));
/*     */                   StaticValues.shouldReloadResourcesForLanguage = true;
/*     */                   appliedCachedTranslations = true;
/*     */                   return;
/*  97 */                 } catch (Exception e) {
/*     */                   e.printStackTrace();
/*     */                 } 
/*     */               } 
/*     */               
/*     */               if (canDownload) {
/*     */                 Axiom.dbg("Downloading localizations...");
/*     */                 
/*     */                 try {
/*     */                   URL url = new URL("https://axiom.moulberry.com/weblate/api/components/axiom/mod/file/");
/*     */                   
/*     */                   HttpURLConnection conn = (HttpURLConnection)url.openConnection();
/*     */                   
/*     */                   conn.setConnectTimeout(5000);
/*     */                   
/*     */                   conn.setRequestMethod("GET");
/*     */                   
/*     */                   conn.setRequestProperty("Authorization", "Token wlp_tWKISyESQ0OAAmYj7MqvJEjDZAZvHWtju1WW");
/*     */                   
/*     */                   conn.setRequestProperty("Accept", "*/*");
/*     */                   
/*     */                   InputStream inputStream = conn.getInputStream();
/*     */                   byte[] allBytes = inputStream.readAllBytes();
/*     */                   Files.write(path, allBytes, new java.nio.file.OpenOption[0]);
/*     */                   Axiom.configuration.internal.lastTranslationCount = remoteCount;
/*     */                   Map<String, byte[]> localizations = createLocalizations(allBytes);
/*     */                   LocalizationSource.INSTANCE.setResources(new LoadedPackResources("axiom_translations", (class_2561)class_2561.method_43470("Axiom Translations"), localizations));
/*     */                   StaticValues.shouldReloadResourcesForLanguage = true;
/*     */                   return;
/* 126 */                 } catch (Exception e) {
/*     */                   e.printStackTrace();
/*     */                 } 
/*     */               } 
/*     */               
/*     */               if (canUseCached) {
/*     */                 if (appliedCachedTranslations) {
/*     */                   return;
/*     */                 }
/*     */                 
/*     */                 Axiom.dbg("Using cached localizations after download failed...");
/*     */                 
/*     */                 byte[] cachedBytes = Files.readAllBytes(path);
/*     */                 
/*     */                 try {
/*     */                   Map<String, byte[]> localizations = createLocalizations(cachedBytes);
/*     */                   LocalizationSource.INSTANCE.setResources(new LoadedPackResources("axiom_translations", (class_2561)class_2561.method_43470("Axiom Translations"), localizations));
/*     */                   StaticValues.shouldReloadResourcesForLanguage = true;
/*     */                   appliedCachedTranslations = true;
/* 145 */                 } catch (Exception exception) {}
/*     */               }
/*     */             
/* 148 */             } catch (Exception e) {
/*     */               e.printStackTrace();
/*     */             } 
/*     */           });
/*     */     } 
/*     */   }
/*     */   
/*     */   private static int fetchUpdateCount() throws IOException {
/* 156 */     URL url = new URL("https://axiom.moulberry.com/weblate/api/components/axiom/mod/changes/");
/* 157 */     HttpURLConnection conn = (HttpURLConnection)url.openConnection();
/* 158 */     conn.setConnectTimeout(5000);
/* 159 */     conn.setRequestMethod("GET");
/* 160 */     conn.setRequestProperty("Authorization", "Token wlp_tWKISyESQ0OAAmYj7MqvJEjDZAZvHWtju1WW");
/* 161 */     conn.setRequestProperty("Accept", "application/json");
/*     */     
/* 163 */     InputStream inputStream = conn.getInputStream();
/* 164 */     String input = new String(inputStream.readAllBytes(), StandardCharsets.UTF_8);
/* 165 */     conn.disconnect();
/*     */     
/* 167 */     JsonObject jsonObject = (JsonObject)GSON.fromJson(input, JsonObject.class);
/* 168 */     return jsonObject.get("count").getAsInt();
/*     */   }
/*     */   
/* 171 */   private static final Set<String> languages = Set.of((Object[])new String[] { "af_za", "ar_sa", "ast_es", "az_az", "ba_ru", "bar", "be_by", "bg_bg", "br_fr", "brb", "bs_ba", "ca_es", "cs_cz", "cy_gb", "da_dk", "de_at", "de_ch", "de_de", "el_gr", "en_au", "en_ca", "en_gb", "en_nz", "en_pt", "en_ud", "en_us", "enp", "enws", "eo_uy", "es_ar", "es_cl", "es_ec", "es_es", "es_mx", "es_uy", "es_ve", "esan", "et_ee", "eu_es", "fa_ir", "fi_fi", "fil_ph", "fo_fo", "fr_ca", "fr_fr", "fra_de", "fur_it", "fy_nl", "ga_ie", "gd_gb", "gl_es", "haw_us", "he_il", "hi_in", "hr_hr", "hu_hu", "hy_am", "id_id", "ig_ng", "io_en", "is_is", "isv", "it_it", "ja_jp", "jbo_en", "ka_ge", "kk_kz", "kn_in", "ko_kr", "ksh", "kw_gb", "la_la", "lb_lu", "li_li", "lmo", "lo_la", "lol_us", "lt_lt", "lv_lv", "lzh", "mk_mk", "mn_mn", "ms_my", "mt_mt", "nah", "nds_de", "nl_be", "nl_nl", "nn_no", "no_no", "oc_fr", "ovd", "pl_pl", "pt_br", "pt_pt", "qya_aa", "ro_ro", "rpr", "ru_ru", "ry_ua", "sah_sah", "se_no", "sk_sk", "sl_si", "so_so", "sq_al", "sr_cs", "sr_sp", "sv_se", "sxu", "szl", "ta_in", "th_th", "tl_ph", "tlh_aa", "tok", "tr_tr", "tt_ru", "uk_ua", "val_es", "vec_it", "vi_vn", "yi_de", "yo_ng", "zh_cn", "zh_hk", "zh_tw", "zlm_arab" });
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
/*     */   private static Map<String, byte[]> createLocalizations(byte[] translationsZip) throws IOException {
/* 201 */     ZipFile zipFile = new ZipFile((SeekableByteChannel)new SeekableInMemoryByteChannel(translationsZip));
/*     */     
/* 203 */     Map<String, byte[]> data = (Map)new HashMap<>();
/*     */     
/* 205 */     Enumeration<ZipArchiveEntry> enumeration = zipFile.getEntries();
/* 206 */     while (enumeration.hasMoreElements()) {
/* 207 */       ZipArchiveEntry entry = enumeration.nextElement();
/* 208 */       String name = entry.getName();
/* 209 */       String[] split = name.split("/");
/*     */       
/* 211 */       String lang = split[split.length - 1].replace(".json", "").toLowerCase(Locale.ROOT);
/* 212 */       switch (lang) { case "ru": 
/*     */         case "cs": 
/*     */         case "de": 
/*     */         case "en": 
/*     */         case "es": 
/*     */         case "fr": 
/*     */         case "ja": 
/*     */         case "nl": 
/*     */         case "uk": 
/*     */         case "tr": 
/*     */         case "zh_hans": 
/*     */         case "zh_hant": 
/*     */         case "pl": 
/*     */         case "da": 
/*     */         case "sv": 
/*     */         case "af": 
/*     */         case "ko": 
/*     */         default:
/* 230 */           break; }  lang = lang;
/*     */ 
/*     */       
/* 233 */       if (!languages.contains(lang)) {
/* 234 */         if (languages.contains(lang + "_" + lang)) {
/* 235 */           lang = lang + "_" + lang;
/*     */         } else {
/* 237 */           for (String language : languages) {
/* 238 */             if (language.startsWith(lang + "_")) {
/* 239 */               lang = language;
/*     */               
/*     */               break;
/*     */             } 
/*     */           } 
/*     */         } 
/*     */       }
/* 246 */       if (!languages.contains(lang)) {
/* 247 */         Axiom.LOGGER.error("Unknown language, need alias: {}", lang);
/*     */         
/*     */         continue;
/*     */       } 
/* 251 */       byte[] bytes = zipFile.getInputStream(entry).readAllBytes();
/*     */       
/* 253 */       if (lang.startsWith("he")) {
/* 254 */         JsonObject object = (JsonObject)GSON.fromJson(new String(bytes, StandardCharsets.UTF_8), JsonObject.class);
/* 255 */         JsonObject newObject = new JsonObject();
/* 256 */         for (Map.Entry<String, JsonElement> jsonEntry : (Iterable<Map.Entry<String, JsonElement>>)object.entrySet()) {
/* 257 */           String value = convertBidi(((JsonElement)jsonEntry.getValue()).getAsString());
/* 258 */           value = value.replace("s%", "%s");
/* 259 */           value = value.replace("s$1%", "%1$s");
/* 260 */           value = value.replace("s$2%", "%2$s");
/* 261 */           value = value.replace("s$3%", "%3$s");
/* 262 */           newObject.addProperty(jsonEntry.getKey(), value);
/*     */         } 
/* 264 */         bytes = GSON.toJson((JsonElement)newObject).getBytes(StandardCharsets.UTF_8);
/*     */       } 
/*     */       
/* 267 */       data.put("lang/" + lang + ".json", bytes);
/*     */       
/* 269 */       if (lang.equals("zh_tw")) {
/* 270 */         data.put("lang/zh_hk.json", bytes);
/*     */       }
/*     */     } 
/*     */     
/* 274 */     for (String languageKey : languages) {
/* 275 */       if (!data.containsKey("lang/" + languageKey + ".json")) {
/* 276 */         String code = languageKey.split("_")[0];
/*     */         
/* 278 */         for (Map.Entry<String, byte[]> entry : data.entrySet()) {
/* 279 */           if (((String)entry.getKey()).startsWith("lang/" + code + "_")) {
/* 280 */             data.put("lang/" + languageKey + ".json", entry.getValue());
/*     */           }
/*     */         } 
/*     */       } 
/*     */     } 
/*     */ 
/*     */     
/* 287 */     return data;
/*     */   }
/*     */   
/*     */   private static String convertBidi(String input) {
/* 291 */     Bidi bidi = new Bidi(input, -1);
/* 292 */     int runCount = bidi.getRunCount();
/*     */     
/* 294 */     StringBuilder builder = new StringBuilder();
/*     */     
/* 296 */     if (bidi.baseIsLeftToRight()) {
/* 297 */       for (int i = 0; i < runCount; i++) {
/* 298 */         String subString = input.substring(bidi.getRunStart(i), bidi.getRunLimit(i));
/* 299 */         if (bidi.getRunLevel(i) % 2 != 0) {
/* 300 */           for (int j = 0; j < subString.length(); j++) {
/* 301 */             char c = subString.charAt(j);
/* 302 */             if (c == '(') {
/* 303 */               builder.insert(0, ')');
/* 304 */             } else if (c == ')') {
/* 305 */               builder.insert(0, '(');
/*     */             } else {
/* 307 */               builder.insert(0, c);
/*     */             } 
/*     */           } 
/*     */         } else {
/* 311 */           builder.append(subString);
/*     */         } 
/*     */       } 
/*     */     } else {
/* 315 */       for (int i = 0; i < runCount; i++) {
/* 316 */         String subString = input.substring(bidi.getRunStart(i), bidi.getRunLimit(i));
/* 317 */         if (bidi.getRunLevel(i) % 2 != 0) {
/* 318 */           for (int j = 0; j < subString.length(); j++) {
/* 319 */             char c = subString.charAt(j);
/* 320 */             if (c == '(') {
/* 321 */               builder.insert(0, ')');
/* 322 */             } else if (c == ')') {
/* 323 */               builder.insert(0, '(');
/*     */             } else {
/* 325 */               builder.insert(0, c);
/*     */             } 
/*     */           } 
/*     */         } else {
/* 329 */           builder.insert(0, subString);
/*     */         } 
/*     */       } 
/*     */     } 
/* 333 */     return builder.toString();
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\i18n\LocalizationLoader.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */