/*     */ package org.spongepowered.configurate.hocon;
/*     */ 
/*     */ import com.typesafe.config.Config;
/*     */ import com.typesafe.config.ConfigException;
/*     */ import com.typesafe.config.ConfigFactory;
/*     */ import com.typesafe.config.ConfigList;
/*     */ import com.typesafe.config.ConfigObject;
/*     */ import com.typesafe.config.ConfigOrigin;
/*     */ import com.typesafe.config.ConfigOriginFactory;
/*     */ import com.typesafe.config.ConfigRenderOptions;
/*     */ import com.typesafe.config.ConfigValue;
/*     */ import com.typesafe.config.ConfigValueFactory;
/*     */ import com.typesafe.config.ConfigValueType;
/*     */ import java.io.BufferedReader;
/*     */ import java.io.IOException;
/*     */ import java.io.Writer;
/*     */ import java.lang.reflect.Constructor;
/*     */ import java.util.ArrayList;
/*     */ import java.util.Arrays;
/*     */ import java.util.Collections;
/*     */ import java.util.List;
/*     */ import java.util.Map;
/*     */ import java.util.Set;
/*     */ import java.util.stream.Collectors;
/*     */ import org.spongepowered.configurate.CommentedConfigurationNode;
/*     */ import org.spongepowered.configurate.CommentedConfigurationNodeIntermediary;
/*     */ import org.spongepowered.configurate.ConfigurateException;
/*     */ import org.spongepowered.configurate.ConfigurationNode;
/*     */ import org.spongepowered.configurate.ConfigurationOptions;
/*     */ import org.spongepowered.configurate.ScopedConfigurationNode;
/*     */ import org.spongepowered.configurate.loader.AbstractConfigurationLoader;
/*     */ import org.spongepowered.configurate.loader.CommentHandler;
/*     */ import org.spongepowered.configurate.loader.CommentHandlers;
/*     */ import org.spongepowered.configurate.loader.ParsingException;
/*     */ import org.spongepowered.configurate.util.UnmodifiableCollections;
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
/*     */ public final class HoconConfigurationLoader
/*     */   extends AbstractConfigurationLoader<CommentedConfigurationNode>
/*     */ {
/*     */   static {
/*     */     Class<? extends ConfigValue> objectClass, listClass;
/*     */   }
/*     */   
/*  63 */   private static final Set<Class<?>> NATIVE_TYPES = UnmodifiableCollections.toSet((Object[])new Class[] { Double.class, Long.class, Integer.class, Boolean.class, String.class, Number.class });
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*  69 */   private static final ConfigRenderOptions DEFAULT_RENDER_OPTIONS = ConfigRenderOptions.defaults()
/*  70 */     .setOriginComments(false)
/*  71 */     .setJson(false);
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*  76 */   private static final ConfigOrigin CONFIGURATE_ORIGIN = ConfigOriginFactory.newSimple("configurate-hocon");
/*     */   
/*     */   private final ConfigRenderOptions render;
/*     */   
/*     */   private static final Constructor<? extends ConfigValue> CONFIG_OBJECT_CONSTRUCTOR;
/*     */   
/*     */   private static final Constructor<? extends ConfigValue> CONFIG_LIST_CONSTRUCTOR;
/*     */   
/*     */   public static Builder builder() {
/*  85 */     return new Builder();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static final class Builder
/*     */     extends AbstractConfigurationLoader.Builder<Builder, HoconConfigurationLoader>
/*     */   {
/*  94 */     private ConfigRenderOptions render = HoconConfigurationLoader.DEFAULT_RENDER_OPTIONS;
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
/*     */     public Builder prettyPrinting(boolean prettyPrinting) {
/* 111 */       this.render = this.render.setFormatted(prettyPrinting);
/* 112 */       return this;
/*     */     }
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
/*     */     public Builder emitComments(boolean emitComments) {
/* 126 */       this.render = this.render.setComments(emitComments);
/* 127 */       return this;
/*     */     }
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
/*     */     public Builder emitJsonCompatible(boolean jsonCompatible) {
/* 143 */       this.render = this.render.setJson(jsonCompatible);
/* 144 */       return this;
/*     */     }
/*     */ 
/*     */     
/*     */     public HoconConfigurationLoader build() {
/* 149 */       defaultOptions(o -> o.nativeTypes(HoconConfigurationLoader.NATIVE_TYPES));
/* 150 */       return new HoconConfigurationLoader(this);
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private HoconConfigurationLoader(Builder build) {
/* 157 */     super(build, new CommentHandler[] { (CommentHandler)CommentHandlers.HASH, (CommentHandler)CommentHandlers.DOUBLE_SLASH });
/* 158 */     this.render = build.render;
/*     */   }
/*     */ 
/*     */   
/*     */   protected void checkCanWrite(ConfigurationNode node) throws ConfigurateException {
/* 163 */     if (!node.isMap() && !node.virtual() && node.raw() != null) {
/* 164 */       throw new ConfigurateException(node, "HOCON can only write nodes that are in map format!");
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   protected void loadInternal(CommentedConfigurationNode node, BufferedReader reader) throws ParsingException {
/*     */     Config hoconConfig;
/*     */     try {
/* 172 */       hoconConfig = ConfigFactory.parseReader(reader);
/* 173 */       hoconConfig = hoconConfig.resolve();
/* 174 */     } catch (ConfigException ex) {
/* 175 */       throw new ParsingException(node, ex.origin().lineNumber(), 0, ex.origin().description(), null, ex);
/*     */     } 
/*     */     
/* 178 */     for (Map.Entry<String, ConfigValue> ent : (Iterable<Map.Entry<String, ConfigValue>>)hoconConfig.root().entrySet()) {
/* 179 */       readConfigValue(ent.getValue(), (CommentedConfigurationNode)node.node(new Object[] { ent.getKey() }));
/*     */     } 
/*     */   } private static void readConfigValue(ConfigValue value, CommentedConfigurationNode node) {
/*     */     ConfigObject object;
/*     */     ConfigList list;
/* 184 */     if (!value.origin().comments().isEmpty()) {
/* 185 */       node.comment(value.origin().comments().stream()
/* 186 */           .map(input -> {
/*     */               String lineStripped = input.replace("\r", "");
/* 188 */               return (!lineStripped.isEmpty() && lineStripped.charAt(0) == ' ') ? lineStripped.substring(1) : lineStripped;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */             
/* 194 */             }).collect(Collectors.joining("\n")));
/*     */     }
/*     */     
/* 197 */     switch (value.valueType()) {
/*     */       case OBJECT:
/* 199 */         object = (ConfigObject)value;
/* 200 */         if (object.isEmpty()) {
/* 201 */           node.raw(Collections.emptyMap());
/*     */         } else {
/* 203 */           for (Map.Entry<String, ConfigValue> ent : (Iterable<Map.Entry<String, ConfigValue>>)object.entrySet()) {
/* 204 */             readConfigValue(ent.getValue(), (CommentedConfigurationNode)node.node(new Object[] { ent.getKey() }));
/*     */           } 
/*     */         } 
/*     */         return;
/*     */       case LIST:
/* 209 */         list = (ConfigList)value;
/* 210 */         if (list.isEmpty()) {
/* 211 */           node.raw(Collections.emptyList());
/*     */         } else {
/* 213 */           for (int i = 0; i < list.size(); i++) {
/* 214 */             readConfigValue((ConfigValue)list.get(i), (CommentedConfigurationNode)node.node(new Object[] { Integer.valueOf(i) }));
/*     */           } 
/*     */         } 
/*     */         return;
/*     */       case NULL:
/*     */         return;
/*     */     } 
/* 221 */     node.raw(value.unwrapped());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected void saveInternal(ConfigurationNode node, Writer writer) throws ConfigurateException {
/*     */     try {
/* 229 */       if (!node.isMap() && (node.virtual() || node.raw() == null)) {
/* 230 */         writer.write(SYSTEM_LINE_SEPARATOR);
/*     */         return;
/*     */       } 
/* 233 */       ConfigValue value = fromValue(node);
/* 234 */       String renderedValue = value.render(this.render);
/* 235 */       writer.write(renderedValue);
/* 236 */     } catch (IOException io) {
/* 237 */       throw new ConfigurateException(node, io);
/*     */     } 
/*     */   }
/*     */   
/*     */   private static ConfigValue fromValue(ConfigurationNode node) {
/*     */     ConfigValue ret;
/* 243 */     if (node.isMap()) {
/* 244 */       Map<String, ConfigValue> children = node.options().mapFactory().create();
/* 245 */       for (Map.Entry<Object, ? extends ConfigurationNode> ent : (Iterable<Map.Entry<Object, ? extends ConfigurationNode>>)node.childrenMap().entrySet()) {
/* 246 */         children.put(String.valueOf(ent.getKey()), fromValue(ent.getValue()));
/*     */       }
/* 248 */       ret = newConfigObject(children);
/* 249 */     } else if (node.isList()) {
/* 250 */       List<ConfigValue> children = new ArrayList<>();
/* 251 */       for (ConfigurationNode ent : node.childrenList()) {
/* 252 */         children.add(fromValue(ent));
/*     */       }
/* 254 */       ret = newConfigList(children);
/*     */     } else {
/*     */       
/* 257 */       ret = ConfigValueFactory.fromAnyRef(node.rawScalar(), CONFIGURATE_ORIGIN.description());
/*     */     } 
/* 259 */     if (node instanceof CommentedConfigurationNodeIntermediary) {
/* 260 */       CommentedConfigurationNodeIntermediary<?> commentedNode = (CommentedConfigurationNodeIntermediary)node;
/* 261 */       String origComment = commentedNode.comment();
/* 262 */       if (origComment != null) {
/* 263 */         ret = ret.withOrigin(ret.origin().withComments(Arrays.asList(CONFIGURATE_LINE_PATTERN.split(origComment))));
/*     */       }
/*     */     } 
/* 266 */     return ret;
/*     */   }
/*     */   
/*     */   static ConfigValue newConfigObject(Map<String, ConfigValue> vals) {
/*     */     try {
/* 271 */       return CONFIG_OBJECT_CONSTRUCTOR.newInstance(new Object[] { CONFIGURATE_ORIGIN, vals });
/* 272 */     } catch (InstantiationException|IllegalAccessException|java.lang.reflect.InvocationTargetException e) {
/* 273 */       throw new RuntimeException(e);
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   static ConfigValue newConfigList(List<ConfigValue> vals) {
/*     */     try {
/* 280 */       return CONFIG_LIST_CONSTRUCTOR.newInstance(new Object[] { CONFIGURATE_ORIGIN, vals });
/* 281 */     } catch (InstantiationException|IllegalAccessException|java.lang.reflect.InvocationTargetException e) {
/* 282 */       throw new RuntimeException(e);
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public CommentedConfigurationNode createNode(ConfigurationOptions options) {
/* 288 */     return CommentedConfigurationNode.root(options.nativeTypes(NATIVE_TYPES));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   static {
/*     */     try {
/* 300 */       objectClass = Class.forName("com.typesafe.config.impl.SimpleConfigObject").asSubclass(ConfigValue.class);
/* 301 */       listClass = Class.forName("com.typesafe.config.impl.SimpleConfigList").asSubclass(ConfigValue.class);
/* 302 */     } catch (ClassNotFoundException e) {
/* 303 */       throw new ExceptionInInitializerError(e);
/*     */     } 
/*     */     
/*     */     try {
/* 307 */       CONFIG_OBJECT_CONSTRUCTOR = objectClass.getDeclaredConstructor(new Class[] { ConfigOrigin.class, Map.class });
/* 308 */       CONFIG_OBJECT_CONSTRUCTOR.setAccessible(true);
/* 309 */       CONFIG_LIST_CONSTRUCTOR = listClass.getDeclaredConstructor(new Class[] { ConfigOrigin.class, List.class });
/* 310 */       CONFIG_LIST_CONSTRUCTOR.setAccessible(true);
/* 311 */     } catch (NoSuchMethodException e) {
/* 312 */       throw new ExceptionInInitializerError(e);
/*     */     } 
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\org\spongepowered\configurate\hocon\HoconConfigurationLoader.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */