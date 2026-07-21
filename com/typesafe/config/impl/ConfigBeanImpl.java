/*     */ package com.typesafe.config.impl;
/*     */ 
/*     */ import com.typesafe.config.Config;
/*     */ import com.typesafe.config.ConfigException;
/*     */ import com.typesafe.config.ConfigList;
/*     */ import com.typesafe.config.ConfigMemorySize;
/*     */ import com.typesafe.config.ConfigObject;
/*     */ import com.typesafe.config.ConfigValue;
/*     */ import com.typesafe.config.ConfigValueType;
/*     */ import com.typesafe.config.Optional;
/*     */ import java.beans.BeanInfo;
/*     */ import java.beans.IntrospectionException;
/*     */ import java.beans.Introspector;
/*     */ import java.beans.PropertyDescriptor;
/*     */ import java.lang.reflect.Field;
/*     */ import java.lang.reflect.InvocationTargetException;
/*     */ import java.lang.reflect.Method;
/*     */ import java.lang.reflect.ParameterizedType;
/*     */ import java.lang.reflect.Type;
/*     */ import java.time.Duration;
/*     */ import java.util.ArrayList;
/*     */ import java.util.HashMap;
/*     */ import java.util.HashSet;
/*     */ import java.util.List;
/*     */ import java.util.Map;
/*     */ import java.util.Set;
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
/*     */ public class ConfigBeanImpl
/*     */ {
/*     */   public static <T> T createInternal(Config config, Class<T> clazz) {
/*  44 */     if (((SimpleConfig)config).root().resolveStatus() != ResolveStatus.RESOLVED) {
/*  45 */       throw new ConfigException.NotResolved("need to Config#resolve() a config before using it to initialize a bean, see the API docs for Config#resolve()");
/*     */     }
/*     */     
/*  48 */     Map<String, AbstractConfigValue> configProps = new HashMap<>();
/*  49 */     Map<String, String> originalNames = new HashMap<>();
/*  50 */     for (Map.Entry<String, ConfigValue> configProp : (Iterable<Map.Entry<String, ConfigValue>>)config.root().entrySet()) {
/*  51 */       String originalName = configProp.getKey();
/*  52 */       String camelName = ConfigImplUtil.toCamelCase(originalName);
/*     */ 
/*     */       
/*  55 */       if (originalNames.containsKey(camelName) && !originalName.equals(camelName)) {
/*     */         continue;
/*     */       }
/*     */       
/*  59 */       configProps.put(camelName, (AbstractConfigValue)configProp.getValue());
/*  60 */       originalNames.put(camelName, originalName);
/*     */     } 
/*     */ 
/*     */     
/*  64 */     BeanInfo beanInfo = null;
/*     */     try {
/*  66 */       beanInfo = Introspector.getBeanInfo(clazz);
/*  67 */     } catch (IntrospectionException e) {
/*  68 */       throw new ConfigException.BadBean("Could not get bean information for class " + clazz.getName(), e);
/*     */     } 
/*     */     
/*     */     try {
/*  72 */       List<PropertyDescriptor> beanProps = new ArrayList<>();
/*  73 */       for (PropertyDescriptor beanProp : beanInfo.getPropertyDescriptors()) {
/*  74 */         if (beanProp.getReadMethod() != null && beanProp.getWriteMethod() != null)
/*     */         {
/*     */           
/*  77 */           beanProps.add(beanProp);
/*     */         }
/*     */       } 
/*     */ 
/*     */       
/*  82 */       List<ConfigException.ValidationProblem> problems = new ArrayList<>();
/*  83 */       for (PropertyDescriptor beanProp : beanProps) {
/*  84 */         Method setter = beanProp.getWriteMethod();
/*  85 */         Class<?> parameterClass = setter.getParameterTypes()[0];
/*     */         
/*  87 */         ConfigValueType expectedType = getValueTypeOrNull(parameterClass);
/*  88 */         if (expectedType != null) {
/*  89 */           String name = originalNames.get(beanProp.getName());
/*  90 */           if (name == null)
/*  91 */             name = beanProp.getName(); 
/*  92 */           Path path = Path.newKey(name);
/*  93 */           AbstractConfigValue configValue = configProps.get(beanProp.getName());
/*  94 */           if (configValue != null) {
/*  95 */             SimpleConfig.checkValid(path, expectedType, configValue, problems); continue;
/*     */           } 
/*  97 */           if (!isOptionalProperty(clazz, beanProp)) {
/*  98 */             SimpleConfig.addMissing(problems, expectedType, path, config.origin());
/*     */           }
/*     */         } 
/*     */       } 
/*     */ 
/*     */       
/* 104 */       if (!problems.isEmpty()) {
/* 105 */         throw new ConfigException.ValidationFailed(problems);
/*     */       }
/*     */ 
/*     */       
/* 109 */       T bean = clazz.newInstance();
/* 110 */       for (PropertyDescriptor beanProp : beanProps) {
/* 111 */         Method setter = beanProp.getWriteMethod();
/* 112 */         Type parameterType = setter.getGenericParameterTypes()[0];
/* 113 */         Class<?> parameterClass = setter.getParameterTypes()[0];
/* 114 */         String configPropName = originalNames.get(beanProp.getName());
/*     */         
/* 116 */         if (configPropName == null) {
/*     */           
/* 118 */           if (isOptionalProperty(clazz, beanProp)) {
/*     */             continue;
/*     */           }
/*     */           
/* 122 */           throw new ConfigException.Missing(beanProp.getName());
/*     */         } 
/* 124 */         Object unwrapped = getValue(clazz, parameterType, parameterClass, config, configPropName);
/* 125 */         setter.invoke(bean, new Object[] { unwrapped });
/*     */       } 
/* 127 */       return bean;
/* 128 */     } catch (InstantiationException e) {
/* 129 */       throw new ConfigException.BadBean(clazz.getName() + " needs a public no-args constructor to be used as a bean", e);
/* 130 */     } catch (IllegalAccessException e) {
/* 131 */       throw new ConfigException.BadBean(clazz.getName() + " getters and setters are not accessible, they must be for use as a bean", e);
/* 132 */     } catch (InvocationTargetException e) {
/* 133 */       throw new ConfigException.BadBean("Calling bean method on " + clazz.getName() + " caused an exception", e);
/*     */     } 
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
/*     */   private static Object getValue(Class<?> beanClass, Type parameterType, Class<?> parameterClass, Config config, String configPropName) {
/* 147 */     if (parameterClass == Boolean.class || parameterClass == boolean.class)
/* 148 */       return Boolean.valueOf(config.getBoolean(configPropName)); 
/* 149 */     if (parameterClass == Integer.class || parameterClass == int.class)
/* 150 */       return Integer.valueOf(config.getInt(configPropName)); 
/* 151 */     if (parameterClass == Double.class || parameterClass == double.class)
/* 152 */       return Double.valueOf(config.getDouble(configPropName)); 
/* 153 */     if (parameterClass == Long.class || parameterClass == long.class)
/* 154 */       return Long.valueOf(config.getLong(configPropName)); 
/* 155 */     if (parameterClass == String.class)
/* 156 */       return config.getString(configPropName); 
/* 157 */     if (parameterClass == Duration.class)
/* 158 */       return config.getDuration(configPropName); 
/* 159 */     if (parameterClass == ConfigMemorySize.class)
/* 160 */       return config.getMemorySize(configPropName); 
/* 161 */     if (parameterClass == Object.class)
/* 162 */       return config.getAnyRef(configPropName); 
/* 163 */     if (parameterClass == List.class)
/* 164 */       return getListValue(beanClass, parameterType, parameterClass, config, configPropName); 
/* 165 */     if (parameterClass == Set.class)
/* 166 */       return getSetValue(beanClass, parameterType, parameterClass, config, configPropName); 
/* 167 */     if (parameterClass == Map.class) {
/*     */       
/* 169 */       Type[] typeArgs = ((ParameterizedType)parameterType).getActualTypeArguments();
/* 170 */       if (typeArgs[0] != String.class || typeArgs[1] != Object.class) {
/* 171 */         throw new ConfigException.BadBean("Bean property '" + configPropName + "' of class " + beanClass.getName() + " has unsupported Map<" + typeArgs[0] + "," + typeArgs[1] + ">, only Map<String,Object> is supported right now");
/*     */       }
/* 173 */       return config.getObject(configPropName).unwrapped();
/* 174 */     }  if (parameterClass == Config.class)
/* 175 */       return config.getConfig(configPropName); 
/* 176 */     if (parameterClass == ConfigObject.class)
/* 177 */       return config.getObject(configPropName); 
/* 178 */     if (parameterClass == ConfigValue.class)
/* 179 */       return config.getValue(configPropName); 
/* 180 */     if (parameterClass == ConfigList.class)
/* 181 */       return config.getList(configPropName); 
/* 182 */     if (parameterClass.isEnum()) {
/*     */       
/* 184 */       Enum enumValue = config.getEnum(parameterClass, configPropName);
/* 185 */       return enumValue;
/* 186 */     }  if (hasAtLeastOneBeanProperty(parameterClass)) {
/* 187 */       return createInternal(config.getConfig(configPropName), parameterClass);
/*     */     }
/* 189 */     throw new ConfigException.BadBean("Bean property " + configPropName + " of class " + beanClass.getName() + " has unsupported type " + parameterType);
/*     */   }
/*     */ 
/*     */   
/*     */   private static Object getSetValue(Class<?> beanClass, Type parameterType, Class<?> parameterClass, Config config, String configPropName) {
/* 194 */     return new HashSet((List)getListValue(beanClass, parameterType, parameterClass, config, configPropName));
/*     */   }
/*     */   
/*     */   private static Object getListValue(Class<?> beanClass, Type parameterType, Class<?> parameterClass, Config config, String configPropName) {
/* 198 */     Type elementType = ((ParameterizedType)parameterType).getActualTypeArguments()[0];
/*     */     
/* 200 */     if (elementType == Boolean.class)
/* 201 */       return config.getBooleanList(configPropName); 
/* 202 */     if (elementType == Integer.class)
/* 203 */       return config.getIntList(configPropName); 
/* 204 */     if (elementType == Double.class)
/* 205 */       return config.getDoubleList(configPropName); 
/* 206 */     if (elementType == Long.class)
/* 207 */       return config.getLongList(configPropName); 
/* 208 */     if (elementType == String.class)
/* 209 */       return config.getStringList(configPropName); 
/* 210 */     if (elementType == Duration.class)
/* 211 */       return config.getDurationList(configPropName); 
/* 212 */     if (elementType == ConfigMemorySize.class)
/* 213 */       return config.getMemorySizeList(configPropName); 
/* 214 */     if (elementType == Object.class)
/* 215 */       return config.getAnyRefList(configPropName); 
/* 216 */     if (elementType == Config.class)
/* 217 */       return config.getConfigList(configPropName); 
/* 218 */     if (elementType == ConfigObject.class)
/* 219 */       return config.getObjectList(configPropName); 
/* 220 */     if (elementType == ConfigValue.class)
/* 221 */       return config.getList(configPropName); 
/* 222 */     if (((Class)elementType).isEnum()) {
/*     */       
/* 224 */       List<Enum> enumValues = config.getEnumList((Class)elementType, configPropName);
/* 225 */       return enumValues;
/* 226 */     }  if (hasAtLeastOneBeanProperty((Class)elementType)) {
/* 227 */       List<Object> beanList = new ArrayList();
/* 228 */       List<? extends Config> configList = config.getConfigList(configPropName);
/* 229 */       for (Config listMember : configList) {
/* 230 */         beanList.add(createInternal(listMember, (Class)elementType));
/*     */       }
/* 232 */       return beanList;
/*     */     } 
/* 234 */     throw new ConfigException.BadBean("Bean property '" + configPropName + "' of class " + beanClass.getName() + " has unsupported list element type " + elementType);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private static ConfigValueType getValueTypeOrNull(Class<?> parameterClass) {
/* 240 */     if (parameterClass == Boolean.class || parameterClass == boolean.class)
/* 241 */       return ConfigValueType.BOOLEAN; 
/* 242 */     if (parameterClass == Integer.class || parameterClass == int.class)
/* 243 */       return ConfigValueType.NUMBER; 
/* 244 */     if (parameterClass == Double.class || parameterClass == double.class)
/* 245 */       return ConfigValueType.NUMBER; 
/* 246 */     if (parameterClass == Long.class || parameterClass == long.class)
/* 247 */       return ConfigValueType.NUMBER; 
/* 248 */     if (parameterClass == String.class)
/* 249 */       return ConfigValueType.STRING; 
/* 250 */     if (parameterClass == Duration.class)
/* 251 */       return null; 
/* 252 */     if (parameterClass == ConfigMemorySize.class)
/* 253 */       return null; 
/* 254 */     if (parameterClass == List.class)
/* 255 */       return ConfigValueType.LIST; 
/* 256 */     if (parameterClass == Map.class)
/* 257 */       return ConfigValueType.OBJECT; 
/* 258 */     if (parameterClass == Config.class)
/* 259 */       return ConfigValueType.OBJECT; 
/* 260 */     if (parameterClass == ConfigObject.class)
/* 261 */       return ConfigValueType.OBJECT; 
/* 262 */     if (parameterClass == ConfigList.class) {
/* 263 */       return ConfigValueType.LIST;
/*     */     }
/* 265 */     return null;
/*     */   }
/*     */ 
/*     */   
/*     */   private static boolean hasAtLeastOneBeanProperty(Class<?> clazz) {
/* 270 */     BeanInfo beanInfo = null;
/*     */     try {
/* 272 */       beanInfo = Introspector.getBeanInfo(clazz);
/* 273 */     } catch (IntrospectionException e) {
/* 274 */       return false;
/*     */     } 
/*     */     
/* 277 */     for (PropertyDescriptor beanProp : beanInfo.getPropertyDescriptors()) {
/* 278 */       if (beanProp.getReadMethod() != null && beanProp.getWriteMethod() != null) {
/* 279 */         return true;
/*     */       }
/*     */     } 
/*     */     
/* 283 */     return false;
/*     */   }
/*     */   
/*     */   private static boolean isOptionalProperty(Class beanClass, PropertyDescriptor beanProp) {
/* 287 */     Field field = getField(beanClass, beanProp.getName());
/* 288 */     return (field != null) ? ((((Optional[])field.getAnnotationsByType((Class)Optional.class)).length > 0)) : ((((Optional[])beanProp.getReadMethod().getAnnotationsByType((Class)Optional.class)).length > 0));
/*     */   }
/*     */   
/*     */   private static Field getField(Class beanClass, String fieldName) {
/*     */     try {
/* 293 */       Field field = beanClass.getDeclaredField(fieldName);
/* 294 */       field.setAccessible(true);
/* 295 */       return field;
/* 296 */     } catch (NoSuchFieldException noSuchFieldException) {
/*     */ 
/*     */       
/* 299 */       beanClass = beanClass.getSuperclass();
/* 300 */       if (beanClass == null) {
/* 301 */         return null;
/*     */       }
/* 303 */       return getField(beanClass, fieldName);
/*     */     } 
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\typesafe\config\impl\ConfigBeanImpl.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */