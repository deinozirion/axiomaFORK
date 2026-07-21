/*     */ package com.fasterxml.jackson.axiom.databind.cfg;
/*     */ 
/*     */ import com.fasterxml.jackson.axiom.annotation.JsonAutoDetect;
/*     */ import com.fasterxml.jackson.axiom.annotation.JsonInclude;
/*     */ import com.fasterxml.jackson.axiom.annotation.JsonSetter;
/*     */ import com.fasterxml.jackson.axiom.annotation.JsonTypeInfo;
/*     */ import com.fasterxml.jackson.axiom.annotation.PropertyAccessor;
/*     */ import com.fasterxml.jackson.axiom.core.Base64Variant;
/*     */ import com.fasterxml.jackson.axiom.core.JsonGenerator;
/*     */ import com.fasterxml.jackson.axiom.core.JsonParser;
/*     */ import com.fasterxml.jackson.axiom.core.PrettyPrinter;
/*     */ import com.fasterxml.jackson.axiom.core.StreamReadFeature;
/*     */ import com.fasterxml.jackson.axiom.core.StreamWriteFeature;
/*     */ import com.fasterxml.jackson.axiom.core.TokenStreamFactory;
/*     */ import com.fasterxml.jackson.axiom.databind.AnnotationIntrospector;
/*     */ import com.fasterxml.jackson.axiom.databind.DeserializationFeature;
/*     */ import com.fasterxml.jackson.axiom.databind.InjectableValues;
/*     */ import com.fasterxml.jackson.axiom.databind.MapperFeature;
/*     */ import com.fasterxml.jackson.axiom.databind.Module;
/*     */ import com.fasterxml.jackson.axiom.databind.ObjectMapper;
/*     */ import com.fasterxml.jackson.axiom.databind.PropertyNamingStrategy;
/*     */ import com.fasterxml.jackson.axiom.databind.SerializationFeature;
/*     */ import com.fasterxml.jackson.axiom.databind.deser.DeserializationProblemHandler;
/*     */ import com.fasterxml.jackson.axiom.databind.introspect.AccessorNamingStrategy;
/*     */ import com.fasterxml.jackson.axiom.databind.introspect.DefaultAccessorNamingStrategy;
/*     */ import com.fasterxml.jackson.axiom.databind.introspect.VisibilityChecker;
/*     */ import com.fasterxml.jackson.axiom.databind.jsontype.NamedType;
/*     */ import com.fasterxml.jackson.axiom.databind.jsontype.PolymorphicTypeValidator;
/*     */ import com.fasterxml.jackson.axiom.databind.jsontype.SubtypeResolver;
/*     */ import com.fasterxml.jackson.axiom.databind.jsontype.TypeResolverBuilder;
/*     */ import com.fasterxml.jackson.axiom.databind.node.JsonNodeFactory;
/*     */ import com.fasterxml.jackson.axiom.databind.ser.FilterProvider;
/*     */ import com.fasterxml.jackson.axiom.databind.ser.SerializerFactory;
/*     */ import com.fasterxml.jackson.axiom.databind.type.LogicalType;
/*     */ import com.fasterxml.jackson.axiom.databind.type.TypeFactory;
/*     */ import java.security.AccessController;
/*     */ import java.security.PrivilegedAction;
/*     */ import java.text.DateFormat;
/*     */ import java.util.ArrayList;
/*     */ import java.util.Collection;
/*     */ import java.util.List;
/*     */ import java.util.Locale;
/*     */ import java.util.ServiceLoader;
/*     */ import java.util.TimeZone;
/*     */ import java.util.function.Consumer;
/*     */ 
/*     */ public abstract class MapperBuilder<M extends ObjectMapper, B extends MapperBuilder<M, B>> {
/*     */   protected final M _mapper;
/*     */   
/*     */   protected MapperBuilder(M mapper) {
/*  51 */     this._mapper = mapper;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public M build() {
/*  62 */     return this._mapper;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean isEnabled(MapperFeature f) {
/*  72 */     return this._mapper.isEnabled(f);
/*     */   }
/*     */   public boolean isEnabled(DeserializationFeature f) {
/*  75 */     return this._mapper.isEnabled(f);
/*     */   }
/*     */   public boolean isEnabled(SerializationFeature f) {
/*  78 */     return this._mapper.isEnabled(f);
/*     */   }
/*     */   
/*     */   public boolean isEnabled(JsonParser.Feature f) {
/*  82 */     return this._mapper.isEnabled(f);
/*     */   }
/*     */   public boolean isEnabled(JsonGenerator.Feature f) {
/*  85 */     return this._mapper.isEnabled(f);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public TokenStreamFactory streamFactory() {
/*  95 */     return (TokenStreamFactory)this._mapper.tokenStreamFactory();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public B enable(MapperFeature... features) {
/* 106 */     this._mapper.enable(features);
/* 107 */     return _this();
/*     */   }
/*     */ 
/*     */   
/*     */   public B disable(MapperFeature... features) {
/* 112 */     this._mapper.disable(features);
/* 113 */     return _this();
/*     */   }
/*     */ 
/*     */   
/*     */   public B configure(MapperFeature feature, boolean state) {
/* 118 */     this._mapper.configure(feature, state);
/* 119 */     return _this();
/*     */   }
/*     */   
/*     */   public B enable(SerializationFeature... features) {
/* 123 */     for (SerializationFeature f : features) {
/* 124 */       this._mapper.enable(f);
/*     */     }
/* 126 */     return _this();
/*     */   }
/*     */   
/*     */   public B disable(SerializationFeature... features) {
/* 130 */     for (SerializationFeature f : features) {
/* 131 */       this._mapper.disable(f);
/*     */     }
/* 133 */     return _this();
/*     */   }
/*     */   
/*     */   public B configure(SerializationFeature feature, boolean state) {
/* 137 */     this._mapper.configure(feature, state);
/* 138 */     return _this();
/*     */   }
/*     */   
/*     */   public B enable(DeserializationFeature... features) {
/* 142 */     for (DeserializationFeature f : features) {
/* 143 */       this._mapper.enable(f);
/*     */     }
/* 145 */     return _this();
/*     */   }
/*     */   
/*     */   public B disable(DeserializationFeature... features) {
/* 149 */     for (DeserializationFeature f : features) {
/* 150 */       this._mapper.disable(f);
/*     */     }
/* 152 */     return _this();
/*     */   }
/*     */   
/*     */   public B configure(DeserializationFeature feature, boolean state) {
/* 156 */     this._mapper.configure(feature, state);
/* 157 */     return _this();
/*     */   }
/*     */   
/*     */   public B enable(DatatypeFeature... features) {
/* 161 */     for (DatatypeFeature f : features) {
/* 162 */       this._mapper.configure(f, true);
/*     */     }
/* 164 */     return _this();
/*     */   }
/*     */   
/*     */   public B disable(DatatypeFeature... features) {
/* 168 */     for (DatatypeFeature f : features) {
/* 169 */       this._mapper.configure(f, false);
/*     */     }
/* 171 */     return _this();
/*     */   }
/*     */   
/*     */   public B configure(DatatypeFeature feature, boolean state) {
/* 175 */     this._mapper.configure(feature, state);
/* 176 */     return _this();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public B enable(JsonParser.Feature... features) {
/* 186 */     this._mapper.enable(features);
/* 187 */     return _this();
/*     */   }
/*     */   
/*     */   public B disable(JsonParser.Feature... features) {
/* 191 */     this._mapper.disable(features);
/* 192 */     return _this();
/*     */   }
/*     */   
/*     */   public B configure(JsonParser.Feature feature, boolean state) {
/* 196 */     this._mapper.configure(feature, state);
/* 197 */     return _this();
/*     */   }
/*     */   
/*     */   public B enable(JsonGenerator.Feature... features) {
/* 201 */     this._mapper.enable(features);
/* 202 */     return _this();
/*     */   }
/*     */   
/*     */   public B disable(JsonGenerator.Feature... features) {
/* 206 */     this._mapper.disable(features);
/* 207 */     return _this();
/*     */   }
/*     */   
/*     */   public B configure(JsonGenerator.Feature feature, boolean state) {
/* 211 */     this._mapper.configure(feature, state);
/* 212 */     return _this();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public B enable(StreamReadFeature... features) {
/* 222 */     for (StreamReadFeature f : features) {
/* 223 */       this._mapper.enable(new JsonParser.Feature[] { f.mappedFeature() });
/*     */     } 
/* 225 */     return _this();
/*     */   }
/*     */   
/*     */   public B disable(StreamReadFeature... features) {
/* 229 */     for (StreamReadFeature f : features) {
/* 230 */       this._mapper.disable(new JsonParser.Feature[] { f.mappedFeature() });
/*     */     } 
/* 232 */     return _this();
/*     */   }
/*     */   
/*     */   public B configure(StreamReadFeature feature, boolean state) {
/* 236 */     this._mapper.configure(feature.mappedFeature(), state);
/* 237 */     return _this();
/*     */   }
/*     */   
/*     */   public B enable(StreamWriteFeature... features) {
/* 241 */     for (StreamWriteFeature f : features) {
/* 242 */       this._mapper.enable(new JsonGenerator.Feature[] { f.mappedFeature() });
/*     */     } 
/* 244 */     return _this();
/*     */   }
/*     */   
/*     */   public B disable(StreamWriteFeature... features) {
/* 248 */     for (StreamWriteFeature f : features) {
/* 249 */       this._mapper.disable(new JsonGenerator.Feature[] { f.mappedFeature() });
/*     */     } 
/* 251 */     return _this();
/*     */   }
/*     */   
/*     */   public B configure(StreamWriteFeature feature, boolean state) {
/* 255 */     this._mapper.configure(feature.mappedFeature(), state);
/* 256 */     return _this();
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
/*     */   public B withConfigOverride(Class<?> forType, Consumer<MutableConfigOverride> handler) {
/* 277 */     handler.accept(this._mapper.configOverride(forType));
/* 278 */     return _this();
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
/*     */   public B withCoercionConfig(LogicalType forType, Consumer<MutableCoercionConfig> handler) {
/* 305 */     handler.accept(this._mapper.coercionConfigFor(forType));
/* 306 */     return _this();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public B withCoercionConfig(Class<?> forType, Consumer<MutableCoercionConfig> handler) {
/* 317 */     handler.accept(this._mapper.coercionConfigFor(forType));
/* 318 */     return _this();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public B withCoercionConfigDefaults(Consumer<MutableCoercionConfig> handler) {
/* 327 */     handler.accept(this._mapper.coercionConfigDefaults());
/* 328 */     return _this();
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
/*     */   public B addModule(Module module) {
/* 346 */     this._mapper.registerModule(module);
/* 347 */     return _this();
/*     */   }
/*     */ 
/*     */   
/*     */   public B addModules(Module... modules) {
/* 352 */     for (Module module : modules) {
/* 353 */       addModule(module);
/*     */     }
/* 355 */     return _this();
/*     */   }
/*     */ 
/*     */   
/*     */   public B addModules(Iterable<? extends Module> modules) {
/* 360 */     for (Module module : modules) {
/* 361 */       addModule(module);
/*     */     }
/* 363 */     return _this();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static List<Module> findModules() {
/* 374 */     return findModules(null);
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
/*     */   public static List<Module> findModules(ClassLoader classLoader) {
/* 386 */     ArrayList<Module> modules = new ArrayList<>();
/* 387 */     ServiceLoader<Module> loader = secureGetServiceLoader(Module.class, classLoader);
/* 388 */     for (Module module : loader) {
/* 389 */       modules.add(module);
/*     */     }
/* 391 */     return modules;
/*     */   }
/*     */   
/*     */   private static <T> ServiceLoader<T> secureGetServiceLoader(final Class<T> clazz, final ClassLoader classLoader) {
/* 395 */     SecurityManager sm = System.getSecurityManager();
/* 396 */     if (sm == null) {
/* 397 */       return (classLoader == null) ? 
/* 398 */         ServiceLoader.<T>load(clazz) : ServiceLoader.<T>load(clazz, classLoader);
/*     */     }
/* 400 */     return AccessController.<ServiceLoader<T>>doPrivileged((PrivilegedAction)new PrivilegedAction<ServiceLoader<ServiceLoader<T>>>()
/*     */         {
/*     */           public ServiceLoader<T> run() {
/* 403 */             return (classLoader == null) ? 
/* 404 */               ServiceLoader.<T>load(clazz) : ServiceLoader.<T>load(clazz, classLoader);
/*     */           }
/*     */         });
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
/*     */   public B findAndAddModules() {
/* 420 */     return addModules(findModules());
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
/*     */   public B annotationIntrospector(AnnotationIntrospector intr) {
/* 440 */     this._mapper.setAnnotationIntrospector(intr);
/* 441 */     return _this();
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
/*     */   public B defaultAttributes(ContextAttributes attrs) {
/* 457 */     this._mapper.setDefaultAttributes(attrs);
/* 458 */     return _this();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public B typeFactory(TypeFactory f) {
/* 468 */     this._mapper.setTypeFactory(f);
/* 469 */     return _this();
/*     */   }
/*     */   
/*     */   public B subtypeResolver(SubtypeResolver r) {
/* 473 */     this._mapper.setSubtypeResolver(r);
/* 474 */     return _this();
/*     */   }
/*     */   
/*     */   public B visibility(VisibilityChecker<?> vc) {
/* 478 */     this._mapper.setVisibility(vc);
/* 479 */     return _this();
/*     */   }
/*     */   
/*     */   public B visibility(PropertyAccessor forMethod, JsonAutoDetect.Visibility visibility) {
/* 483 */     this._mapper.setVisibility(forMethod, visibility);
/* 484 */     return _this();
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
/*     */   public B handlerInstantiator(HandlerInstantiator hi) {
/* 497 */     this._mapper.setHandlerInstantiator(hi);
/* 498 */     return _this();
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
/*     */   public B propertyNamingStrategy(PropertyNamingStrategy s) {
/* 510 */     this._mapper.setPropertyNamingStrategy(s);
/* 511 */     return _this();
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
/*     */   public B accessorNaming(AccessorNamingStrategy.Provider s) {
/*     */     DefaultAccessorNamingStrategy.Provider provider;
/* 525 */     if (s == null) {
/* 526 */       provider = new DefaultAccessorNamingStrategy.Provider();
/*     */     }
/* 528 */     this._mapper.setAccessorNaming((AccessorNamingStrategy.Provider)provider);
/* 529 */     return _this();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public B serializerFactory(SerializerFactory f) {
/* 539 */     this._mapper.setSerializerFactory(f);
/* 540 */     return _this();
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
/*     */   public B filterProvider(FilterProvider prov) {
/* 552 */     this._mapper.setFilterProvider(prov);
/* 553 */     return _this();
/*     */   }
/*     */   
/*     */   public B defaultPrettyPrinter(PrettyPrinter pp) {
/* 557 */     this._mapper.setDefaultPrettyPrinter(pp);
/* 558 */     return _this();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public B injectableValues(InjectableValues v) {
/* 568 */     this._mapper.setInjectableValues(v);
/* 569 */     return _this();
/*     */   }
/*     */   
/*     */   public B nodeFactory(JsonNodeFactory f) {
/* 573 */     this._mapper.setNodeFactory(f);
/* 574 */     return _this();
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
/*     */   public B constructorDetector(ConstructorDetector cd) {
/* 586 */     this._mapper.setConstructorDetector(cd);
/* 587 */     return _this();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public B addHandler(DeserializationProblemHandler h) {
/* 596 */     this._mapper.addHandler(h);
/* 597 */     return _this();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public B clearProblemHandlers() {
/* 605 */     this._mapper.clearProblemHandlers();
/* 606 */     return _this();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public B defaultSetterInfo(JsonSetter.Value v) {
/* 616 */     this._mapper.setDefaultSetterInfo(v);
/* 617 */     return _this();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public B defaultMergeable(Boolean b) {
/* 626 */     this._mapper.setDefaultMergeable(b);
/* 627 */     return _this();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public B defaultLeniency(Boolean b) {
/* 636 */     this._mapper.setDefaultLeniency(b);
/* 637 */     return _this();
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
/*     */   public B defaultDateFormat(DateFormat df) {
/* 653 */     this._mapper.setDateFormat(df);
/* 654 */     return _this();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public B defaultTimeZone(TimeZone tz) {
/* 662 */     this._mapper.setTimeZone(tz);
/* 663 */     return _this();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public B defaultLocale(Locale locale) {
/* 671 */     this._mapper.setLocale(locale);
/* 672 */     return _this();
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
/*     */   public B defaultBase64Variant(Base64Variant v) {
/* 690 */     this._mapper.setBase64Variant(v);
/* 691 */     return _this();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public B serializationInclusion(JsonInclude.Include incl) {
/* 702 */     this._mapper.setSerializationInclusion(incl);
/* 703 */     return _this();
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
/*     */   public B defaultPropertyInclusion(JsonInclude.Value incl) {
/* 716 */     this._mapper.setDefaultPropertyInclusion(incl);
/* 717 */     return _this();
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
/*     */   public B addMixIn(Class<?> target, Class<?> mixinSource) {
/* 748 */     this._mapper.addMixIn(target, mixinSource);
/* 749 */     return _this();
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
/*     */   public B removeMixIn(Class<?> target) {
/* 769 */     this._mapper.addMixIn(target, null);
/* 770 */     return _this();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public B registerSubtypes(Class<?>... subtypes) {
/* 780 */     this._mapper.registerSubtypes(subtypes);
/* 781 */     return _this();
/*     */   }
/*     */   
/*     */   public B registerSubtypes(NamedType... subtypes) {
/* 785 */     this._mapper.registerSubtypes(subtypes);
/* 786 */     return _this();
/*     */   }
/*     */   
/*     */   public B registerSubtypes(Collection<Class<?>> subtypes) {
/* 790 */     this._mapper.registerSubtypes(subtypes);
/* 791 */     return _this();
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
/*     */   public B polymorphicTypeValidator(PolymorphicTypeValidator ptv) {
/* 808 */     this._mapper.setPolymorphicTypeValidator(ptv);
/* 809 */     return _this();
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
/*     */   public B activateDefaultTyping(PolymorphicTypeValidator subtypeValidator) {
/* 828 */     this._mapper.activateDefaultTyping(subtypeValidator);
/* 829 */     return _this();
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
/*     */   public B activateDefaultTyping(PolymorphicTypeValidator subtypeValidator, ObjectMapper.DefaultTyping dti) {
/* 843 */     this._mapper.activateDefaultTyping(subtypeValidator, dti);
/* 844 */     return _this();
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
/*     */   public B activateDefaultTyping(PolymorphicTypeValidator subtypeValidator, ObjectMapper.DefaultTyping applicability, JsonTypeInfo.As includeAs) {
/* 865 */     this._mapper.activateDefaultTyping(subtypeValidator, applicability, includeAs);
/* 866 */     return _this();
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
/*     */   public B activateDefaultTypingAsProperty(PolymorphicTypeValidator subtypeValidator, ObjectMapper.DefaultTyping applicability, String propertyName) {
/* 883 */     this._mapper.activateDefaultTypingAsProperty(subtypeValidator, applicability, propertyName);
/* 884 */     return _this();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public B deactivateDefaultTyping() {
/* 894 */     this._mapper.deactivateDefaultTyping();
/* 895 */     return _this();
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
/*     */   public B setDefaultTyping(TypeResolverBuilder<?> typer) {
/* 916 */     this._mapper.setDefaultTyping(typer);
/* 917 */     return _this();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected final B _this() {
/* 928 */     return (B)this;
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\fasterxml\jackson\axiom\databind\cfg\MapperBuilder.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */