/*     */ package com.github.benmanes.caffeine.cache;
/*     */ 
/*     */ import java.time.Duration;
/*     */ import java.util.Locale;
/*     */ import java.util.Objects;
/*     */ import java.util.concurrent.TimeUnit;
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public final class CaffeineSpec
/*     */ {
/*     */   static final String SPLIT_OPTIONS = ",";
/*     */   static final String SPLIT_KEY_VALUE = "=";
/*     */   final String specification;
/*  79 */   int initialCapacity = -1;
/*  80 */   long maximumWeight = -1L;
/*  81 */   long maximumSize = -1L;
/*     */   
/*     */   boolean recordStats;
/*     */   Caffeine.Strength keyStrength;
/*     */   Caffeine.Strength valueStrength;
/*     */   Duration expireAfterWrite;
/*     */   Duration expireAfterAccess;
/*     */   Duration refreshAfterWrite;
/*     */   
/*     */   private CaffeineSpec(String specification) {
/*  91 */     this.specification = Objects.<String>requireNonNull(specification);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   Caffeine<Object, Object> toBuilder() {
/* 100 */     Caffeine<Object, Object> builder = Caffeine.newBuilder();
/* 101 */     if (this.initialCapacity != -1) {
/* 102 */       builder.initialCapacity(this.initialCapacity);
/*     */     }
/* 104 */     if (this.maximumSize != -1L) {
/* 105 */       builder.maximumSize(this.maximumSize);
/*     */     }
/* 107 */     if (this.maximumWeight != -1L) {
/* 108 */       builder.maximumWeight(this.maximumWeight);
/*     */     }
/* 110 */     if (this.keyStrength != null) {
/* 111 */       Caffeine.requireState((this.keyStrength == Caffeine.Strength.WEAK));
/* 112 */       builder.weakKeys();
/*     */     } 
/* 114 */     if (this.valueStrength != null) {
/* 115 */       if (this.valueStrength == Caffeine.Strength.WEAK) {
/* 116 */         builder.weakValues();
/* 117 */       } else if (this.valueStrength == Caffeine.Strength.SOFT) {
/* 118 */         builder.softValues();
/*     */       } 
/*     */     }
/* 121 */     if (this.expireAfterWrite != null) {
/* 122 */       builder.expireAfterWrite(this.expireAfterWrite);
/*     */     }
/* 124 */     if (this.expireAfterAccess != null) {
/* 125 */       builder.expireAfterAccess(this.expireAfterAccess);
/*     */     }
/* 127 */     if (this.refreshAfterWrite != null) {
/* 128 */       builder.refreshAfterWrite(this.refreshAfterWrite);
/*     */     }
/* 130 */     if (this.recordStats) {
/* 131 */       builder.recordStats();
/*     */     }
/* 133 */     return builder;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static CaffeineSpec parse(String specification) {
/* 144 */     CaffeineSpec spec = new CaffeineSpec(specification);
/* 145 */     for (String option : specification.split(",")) {
/* 146 */       spec.parseOption(option.trim());
/*     */     }
/* 148 */     return spec;
/*     */   }
/*     */ 
/*     */   
/*     */   void parseOption(String option) {
/* 153 */     if (option.isEmpty()) {
/*     */       return;
/*     */     }
/*     */ 
/*     */     
/* 158 */     String[] keyAndValue = option.split("=");
/* 159 */     Caffeine.requireArgument((keyAndValue.length <= 2), "key-value pair %s with more than one equals sign", new Object[] { option });
/*     */ 
/*     */     
/* 162 */     String key = keyAndValue[0].trim();
/* 163 */     String value = (keyAndValue.length == 1) ? null : keyAndValue[1].trim();
/*     */     
/* 165 */     configure(key, value);
/*     */   }
/*     */ 
/*     */   
/*     */   void configure(String key, String value) {
/* 170 */     switch (key) {
/*     */       case "initialCapacity":
/* 172 */         initialCapacity(key, value);
/*     */         return;
/*     */       case "maximumSize":
/* 175 */         maximumSize(key, value);
/*     */         return;
/*     */       case "maximumWeight":
/* 178 */         maximumWeight(key, value);
/*     */         return;
/*     */       case "weakKeys":
/* 181 */         weakKeys(value);
/*     */         return;
/*     */       case "weakValues":
/* 184 */         valueStrength(key, value, Caffeine.Strength.WEAK);
/*     */         return;
/*     */       case "softValues":
/* 187 */         valueStrength(key, value, Caffeine.Strength.SOFT);
/*     */         return;
/*     */       case "expireAfterAccess":
/* 190 */         expireAfterAccess(key, value);
/*     */         return;
/*     */       case "expireAfterWrite":
/* 193 */         expireAfterWrite(key, value);
/*     */         return;
/*     */       case "refreshAfterWrite":
/* 196 */         refreshAfterWrite(key, value);
/*     */         return;
/*     */       case "recordStats":
/* 199 */         recordStats(value);
/*     */         return;
/*     */     } 
/* 202 */     throw new IllegalArgumentException("Unknown key " + key);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   void initialCapacity(String key, String value) {
/* 208 */     Caffeine.requireArgument((this.initialCapacity == -1), "initial capacity was already set to %,d", new Object[] {
/* 209 */           Integer.valueOf(this.initialCapacity) });
/* 210 */     this.initialCapacity = parseInt(key, value);
/*     */   }
/*     */ 
/*     */   
/*     */   void maximumSize(String key, String value) {
/* 215 */     Caffeine.requireArgument((this.maximumSize == -1L), "maximum size was already set to %,d", new Object[] {
/* 216 */           Long.valueOf(this.maximumSize) });
/* 217 */     Caffeine.requireArgument((this.maximumWeight == -1L), "maximum weight was already set to %,d", new Object[] {
/* 218 */           Long.valueOf(this.maximumWeight) });
/* 219 */     this.maximumSize = parseLong(key, value);
/*     */   }
/*     */ 
/*     */   
/*     */   void maximumWeight(String key, String value) {
/* 224 */     Caffeine.requireArgument((this.maximumWeight == -1L), "maximum weight was already set to %,d", new Object[] {
/* 225 */           Long.valueOf(this.maximumWeight) });
/* 226 */     Caffeine.requireArgument((this.maximumSize == -1L), "maximum size was already set to %,d", new Object[] {
/* 227 */           Long.valueOf(this.maximumSize) });
/* 228 */     this.maximumWeight = parseLong(key, value);
/*     */   }
/*     */ 
/*     */   
/*     */   void weakKeys(String value) {
/* 233 */     Caffeine.requireArgument((value == null), "weak keys does not take a value", new Object[0]);
/* 234 */     Caffeine.requireArgument((this.keyStrength == null), "weak keys was already set", new Object[0]);
/* 235 */     this.keyStrength = Caffeine.Strength.WEAK;
/*     */   }
/*     */ 
/*     */   
/*     */   void valueStrength(String key, String value, Caffeine.Strength strength) {
/* 240 */     Caffeine.requireArgument((value == null), "%s does not take a value", new Object[] { key });
/* 241 */     Caffeine.requireArgument((this.valueStrength == null), "%s was already set to %s", new Object[] { key, this.valueStrength });
/* 242 */     this.valueStrength = strength;
/*     */   }
/*     */ 
/*     */   
/*     */   void expireAfterAccess(String key, String value) {
/* 247 */     Caffeine.requireArgument((this.expireAfterAccess == null), "expireAfterAccess was already set", new Object[0]);
/* 248 */     this.expireAfterAccess = parseDuration(key, value);
/*     */   }
/*     */ 
/*     */   
/*     */   void expireAfterWrite(String key, String value) {
/* 253 */     Caffeine.requireArgument((this.expireAfterWrite == null), "expireAfterWrite was already set", new Object[0]);
/* 254 */     this.expireAfterWrite = parseDuration(key, value);
/*     */   }
/*     */ 
/*     */   
/*     */   void refreshAfterWrite(String key, String value) {
/* 259 */     Caffeine.requireArgument((this.refreshAfterWrite == null), "refreshAfterWrite was already set", new Object[0]);
/* 260 */     this.refreshAfterWrite = parseDuration(key, value);
/*     */   }
/*     */ 
/*     */   
/*     */   void recordStats(String value) {
/* 265 */     Caffeine.requireArgument((value == null), "record stats does not take a value", new Object[0]);
/* 266 */     Caffeine.requireArgument(!this.recordStats, "record stats was already set", new Object[0]);
/* 267 */     this.recordStats = true;
/*     */   }
/*     */ 
/*     */   
/*     */   static int parseInt(String key, String value) {
/* 272 */     Caffeine.requireArgument((value != null && !value.isEmpty()), "value of key %s was omitted", new Object[] { key });
/*     */     try {
/* 274 */       return Integer.parseInt(value);
/* 275 */     } catch (NumberFormatException e) {
/* 276 */       throw new IllegalArgumentException(String.format(Locale.US, "key %s value was set to %s, must be an integer", new Object[] { key, value }), e);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   static long parseLong(String key, String value) {
/* 283 */     Caffeine.requireArgument((value != null && !value.isEmpty()), "value of key %s was omitted", new Object[] { key });
/*     */     try {
/* 285 */       return Long.parseLong(value);
/* 286 */     } catch (NumberFormatException e) {
/* 287 */       throw new IllegalArgumentException(String.format(Locale.US, "key %s value was set to %s, must be a long", new Object[] { key, value }), e);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   static Duration parseDuration(String key, String value) {
/* 294 */     Caffeine.requireArgument((value != null && !value.isEmpty()), "value of key %s omitted", new Object[] { key });
/*     */ 
/*     */     
/* 297 */     boolean isIsoFormat = (value.contains("p") || value.contains("P"));
/* 298 */     if (isIsoFormat) {
/* 299 */       Duration duration1 = Duration.parse(value);
/* 300 */       Caffeine.requireArgument(!duration1.isNegative(), "key %s invalid format; was %s, but the duration cannot be negative", new Object[] { key, value });
/*     */       
/* 302 */       return duration1;
/*     */     } 
/*     */ 
/*     */     
/* 306 */     long duration = parseLong(key, value.substring(0, value.length() - 1));
/* 307 */     TimeUnit unit = parseTimeUnit(key, value);
/* 308 */     return Duration.ofNanos(unit.toNanos(duration));
/*     */   }
/*     */ 
/*     */   
/*     */   static TimeUnit parseTimeUnit(String key, String value) {
/* 313 */     Caffeine.requireArgument((value != null && !value.isEmpty()), "value of key %s omitted", new Object[] { key });
/*     */     
/* 315 */     char lastChar = Character.toLowerCase(value.charAt(value.length() - 1));
/* 316 */     switch (lastChar) {
/*     */       case 'd':
/* 318 */         return TimeUnit.DAYS;
/*     */       case 'h':
/* 320 */         return TimeUnit.HOURS;
/*     */       case 'm':
/* 322 */         return TimeUnit.MINUTES;
/*     */       case 's':
/* 324 */         return TimeUnit.SECONDS;
/*     */     } 
/* 326 */     throw new IllegalArgumentException(String.format(Locale.US, "key %s invalid format; was %s, must end with one of [dDhHmMsS]", new Object[] { key, value }));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean equals(Object o) {
/* 333 */     if (this == o)
/* 334 */       return true; 
/* 335 */     if (!(o instanceof CaffeineSpec)) {
/* 336 */       return false;
/*     */     }
/* 338 */     CaffeineSpec spec = (CaffeineSpec)o;
/* 339 */     return (Objects.equals(this.refreshAfterWrite, spec.refreshAfterWrite) && 
/* 340 */       Objects.equals(this.expireAfterAccess, spec.expireAfterAccess) && 
/* 341 */       Objects.equals(this.expireAfterWrite, spec.expireAfterWrite) && this.initialCapacity == spec.initialCapacity && this.maximumWeight == spec.maximumWeight && this.valueStrength == spec.valueStrength && this.keyStrength == spec.keyStrength && this.maximumSize == spec.maximumSize && this.recordStats == spec.recordStats);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int hashCode() {
/* 352 */     return Objects.hash(new Object[] {
/* 353 */           Integer.valueOf(this.initialCapacity), Long.valueOf(this.maximumSize), Long.valueOf(this.maximumWeight), this.keyStrength, this.valueStrength, 
/* 354 */           Boolean.valueOf(this.recordStats), this.expireAfterWrite, this.expireAfterAccess, this.refreshAfterWrite
/*     */         });
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String toParsableString() {
/* 365 */     return this.specification;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String toString() {
/* 374 */     return getClass().getSimpleName() + "{" + getClass().getSimpleName() + "}";
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\github\benmanes\caffeine\cache\CaffeineSpec.class
 * Java compiler version: 11 (55.0)
 * JD-Core Version:       1.1.3
 */