/*      */ package io.leangen.geantyref;
/*      */ 
/*      */ import java.io.Serializable;
/*      */ import java.lang.annotation.Annotation;
/*      */ import java.lang.reflect.AnnotatedArrayType;
/*      */ import java.lang.reflect.AnnotatedParameterizedType;
/*      */ import java.lang.reflect.AnnotatedType;
/*      */ import java.lang.reflect.AnnotatedTypeVariable;
/*      */ import java.lang.reflect.AnnotatedWildcardType;
/*      */ import java.lang.reflect.Executable;
/*      */ import java.lang.reflect.Field;
/*      */ import java.lang.reflect.GenericArrayType;
/*      */ import java.lang.reflect.Method;
/*      */ import java.lang.reflect.Modifier;
/*      */ import java.lang.reflect.ParameterizedType;
/*      */ import java.lang.reflect.Type;
/*      */ import java.lang.reflect.TypeVariable;
/*      */ import java.lang.reflect.WildcardType;
/*      */ import java.util.ArrayList;
/*      */ import java.util.Arrays;
/*      */ import java.util.Collections;
/*      */ import java.util.HashMap;
/*      */ import java.util.LinkedHashSet;
/*      */ import java.util.List;
/*      */ import java.util.Map;
/*      */ import java.util.Objects;
/*      */ import java.util.Set;
/*      */ import java.util.function.Function;
/*      */ import java.util.stream.Stream;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ public class GenericTypeReflector
/*      */ {
/*   47 */   private static final WildcardType UNBOUND_WILDCARD = new WildcardTypeImpl(new Type[] { Object.class }, new Type[0]);
/*      */   
/*      */   private static final Map<Class<?>, Class<?>> BOX_TYPES;
/*      */   
/*      */   static {
/*   52 */     Map<Class<?>, Class<?>> boxTypes = new HashMap<>();
/*   53 */     boxTypes.put(boolean.class, Boolean.class);
/*   54 */     boxTypes.put(byte.class, Byte.class);
/*   55 */     boxTypes.put(char.class, Character.class);
/*   56 */     boxTypes.put(double.class, Double.class);
/*   57 */     boxTypes.put(float.class, Float.class);
/*   58 */     boxTypes.put(int.class, Integer.class);
/*   59 */     boxTypes.put(long.class, Long.class);
/*   60 */     boxTypes.put(short.class, Short.class);
/*   61 */     boxTypes.put(void.class, Void.class);
/*   62 */     BOX_TYPES = Collections.unmodifiableMap(boxTypes);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static Class<?> erase(Type type) {
/*   69 */     if (type instanceof Class)
/*   70 */       return (Class)type; 
/*   71 */     if (type instanceof ParameterizedType)
/*   72 */       return (Class)((ParameterizedType)type).getRawType(); 
/*   73 */     if (type instanceof TypeVariable) {
/*   74 */       TypeVariable<?> tv = (TypeVariable)type;
/*   75 */       if ((tv.getBounds()).length == 0) {
/*   76 */         return Object.class;
/*      */       }
/*   78 */       return erase(tv.getBounds()[0]);
/*   79 */     }  if (type instanceof GenericArrayType) {
/*   80 */       GenericArrayType aType = (GenericArrayType)type;
/*   81 */       return GenericArrayTypeImpl.createArrayType(erase(aType.getGenericComponentType()));
/*   82 */     }  if (type instanceof WildcardType) {
/*   83 */       WildcardType wildcardType = (WildcardType)type;
/*   84 */       Type[] lowerBounds = wildcardType.getLowerBounds();
/*   85 */       return erase((lowerBounds.length > 0) ? lowerBounds[0] : wildcardType.getUpperBounds()[0]);
/*      */     } 
/*   87 */     throw new RuntimeException("not supported: " + type.getClass());
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public static Type box(Type type) {
/*   93 */     Class<?> boxed = BOX_TYPES.get(type);
/*   94 */     return (boxed != null) ? boxed : type;
/*      */   }
/*      */   
/*      */   public static boolean isFullyBound(Type type) {
/*   98 */     if (type instanceof Class) {
/*   99 */       return true;
/*      */     }
/*  101 */     if (type instanceof ParameterizedType) {
/*  102 */       return Arrays.<Type>stream(((ParameterizedType)type).getActualTypeArguments()).allMatch(GenericTypeReflector::isFullyBound);
/*      */     }
/*  104 */     if (type instanceof GenericArrayType) {
/*  105 */       return isFullyBound(((GenericArrayType)type).getGenericComponentType());
/*      */     }
/*  107 */     return false;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private static AnnotatedType mapTypeParameters(AnnotatedType toMapType, AnnotatedType typeAndParams) {
/*  117 */     return mapTypeParameters(toMapType, typeAndParams, VarMap.MappingMode.EXACT);
/*      */   }
/*      */   
/*      */   private static AnnotatedType mapTypeParameters(AnnotatedType toMapType, AnnotatedType typeAndParams, VarMap.MappingMode mappingMode) {
/*  121 */     if (isMissingTypeParameters(typeAndParams.getType())) {
/*  122 */       return new AnnotatedTypeImpl(erase(toMapType.getType()), toMapType.getAnnotations());
/*      */     }
/*  124 */     VarMap varMap = new VarMap();
/*  125 */     AnnotatedType handlingTypeAndParams = typeAndParams;
/*  126 */     while (handlingTypeAndParams instanceof AnnotatedParameterizedType) {
/*  127 */       AnnotatedParameterizedType pType = (AnnotatedParameterizedType)handlingTypeAndParams;
/*  128 */       Class<?> clazz = (Class)((ParameterizedType)pType.getType()).getRawType();
/*  129 */       TypeVariable[] vars = (TypeVariable[])clazz.getTypeParameters();
/*  130 */       varMap.addAll(vars, pType.getAnnotatedActualTypeArguments());
/*  131 */       Type owner = ((ParameterizedType)pType.getType()).getOwnerType();
/*  132 */       handlingTypeAndParams = (owner == null) ? null : annotate(owner);
/*      */     } 
/*  134 */     return varMap.map(toMapType, mappingMode);
/*      */   }
/*      */ 
/*      */   
/*      */   public static AnnotatedType resolveExactType(AnnotatedType unresolved, AnnotatedType typeAndParams) {
/*  139 */     return resolveType(unresolved, expandGenerics(typeAndParams), VarMap.MappingMode.EXACT);
/*      */   }
/*      */   
/*      */   public static Type resolveExactType(Type unresolved, Type typeAndParams) {
/*  143 */     return resolveType(annotate(unresolved), annotate(typeAndParams, true), VarMap.MappingMode.EXACT).getType();
/*      */   }
/*      */   
/*      */   public static AnnotatedType resolveType(AnnotatedType unresolved, AnnotatedType typeAndParams) {
/*  147 */     return resolveType(unresolved, expandGenerics(typeAndParams), VarMap.MappingMode.ALLOW_INCOMPLETE);
/*      */   }
/*      */   
/*      */   public static Type resolveType(Type unresolved, Type typeAndParams) {
/*  151 */     return resolveType(annotate(unresolved), annotate(typeAndParams, true), VarMap.MappingMode.ALLOW_INCOMPLETE).getType();
/*      */   }
/*      */   
/*      */   private static AnnotatedType resolveType(AnnotatedType unresolved, AnnotatedType typeAndParams, VarMap.MappingMode mappingMode) {
/*  155 */     if (unresolved instanceof AnnotatedParameterizedType) {
/*  156 */       AnnotatedParameterizedType parameterizedType = (AnnotatedParameterizedType)unresolved;
/*      */ 
/*      */       
/*  159 */       AnnotatedType[] params = (AnnotatedType[])Arrays.<AnnotatedType>stream(parameterizedType.getAnnotatedActualTypeArguments()).map(p -> resolveType(p, typeAndParams, mappingMode)).toArray(x$0 -> new AnnotatedType[x$0]);
/*  160 */       return replaceParameters(parameterizedType, params);
/*      */     } 
/*  162 */     if (unresolved instanceof AnnotatedWildcardType) {
/*      */ 
/*      */       
/*  165 */       AnnotatedType[] lower = (AnnotatedType[])Arrays.<AnnotatedType>stream(((AnnotatedWildcardType)unresolved).getAnnotatedLowerBounds()).map(b -> resolveType(b, typeAndParams, mappingMode)).toArray(x$0 -> new AnnotatedType[x$0]);
/*      */ 
/*      */       
/*  168 */       AnnotatedType[] upper = (AnnotatedType[])Arrays.<AnnotatedType>stream(((AnnotatedWildcardType)unresolved).getAnnotatedUpperBounds()).map(b -> resolveType(b, typeAndParams, mappingMode)).toArray(x$0 -> new AnnotatedType[x$0]);
/*  169 */       return new AnnotatedWildcardTypeImpl((WildcardType)unresolved.getType(), unresolved.getAnnotations(), lower, upper);
/*      */     } 
/*  171 */     if (unresolved instanceof AnnotatedTypeVariable) {
/*  172 */       TypeVariable<? extends Class<?>> var = (TypeVariable)unresolved.getType();
/*  173 */       if (var.getGenericDeclaration() instanceof Class) {
/*      */         
/*  175 */         AnnotatedType resolved = getTypeParameter(typeAndParams, var);
/*  176 */         if (resolved != null) {
/*  177 */           return updateAnnotations(resolved, unresolved.getAnnotations());
/*      */         }
/*      */       } 
/*  180 */       if (mappingMode.equals(VarMap.MappingMode.ALLOW_INCOMPLETE)) {
/*  181 */         return unresolved;
/*      */       }
/*  183 */       throw new IllegalArgumentException("Variable " + var.getName() + " is not declared by the given type " + typeAndParams
/*  184 */           .getType().getTypeName() + " or its super types");
/*      */     } 
/*  186 */     if (unresolved instanceof AnnotatedArrayType) {
/*  187 */       AnnotatedType componentType = resolveType(((AnnotatedArrayType)unresolved)
/*  188 */           .getAnnotatedGenericComponentType(), typeAndParams, mappingMode);
/*  189 */       return new AnnotatedArrayTypeImpl(TypeFactory.arrayOf(componentType.getType()), unresolved.getAnnotations(), componentType);
/*      */     } 
/*      */     
/*  192 */     return unresolved;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static boolean isMissingTypeParameters(Type type) {
/*  200 */     if (type instanceof Class) {
/*  201 */       Class<?> clazz = (Class)type;
/*  202 */       if (Modifier.isStatic(clazz.getModifiers())) {
/*  203 */         return ((clazz.getTypeParameters()).length != 0);
/*      */       }
/*  205 */       for (Class<?> enclosing = clazz; enclosing != null; enclosing = enclosing.getEnclosingClass()) {
/*  206 */         if ((enclosing.getTypeParameters()).length != 0)
/*  207 */           return true; 
/*      */       } 
/*  209 */       return false;
/*  210 */     }  if (type instanceof ParameterizedType) {
/*  211 */       return false;
/*      */     }
/*  213 */     throw new AssertionError("Unexpected type " + type.getClass());
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static Type addWildcardParameters(Class<?> clazz) {
/*  227 */     if (clazz.isArray())
/*  228 */       return GenericArrayTypeImpl.createArrayType(addWildcardParameters(clazz.getComponentType())); 
/*  229 */     if (isMissingTypeParameters(clazz)) {
/*  230 */       TypeVariable[] arrayOfTypeVariable = (TypeVariable[])clazz.getTypeParameters();
/*  231 */       Type[] arguments = new Type[arrayOfTypeVariable.length];
/*  232 */       Arrays.fill((Object[])arguments, UNBOUND_WILDCARD);
/*  233 */       Type owner = (clazz.getDeclaringClass() == null) ? null : addWildcardParameters(clazz.getDeclaringClass());
/*  234 */       return new ParameterizedTypeImpl(clazz, arguments, owner);
/*      */     } 
/*  236 */     return clazz;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static AnnotatedType getExactSuperType(AnnotatedType subType, Class<?> searchSuperClass) {
/*  249 */     if (subType instanceof AnnotatedParameterizedType || subType.getType() instanceof Class || subType instanceof AnnotatedArrayType) {
/*  250 */       Class<?> superClass = erase(subType.getType());
/*      */       
/*  252 */       if (searchSuperClass == superClass) {
/*  253 */         return subType;
/*      */       }
/*      */       
/*  256 */       if (!searchSuperClass.isAssignableFrom(superClass)) {
/*  257 */         return null;
/*      */       }
/*      */     } 
/*      */     
/*  261 */     for (AnnotatedType superType : getExactDirectSuperTypes(subType)) {
/*  262 */       AnnotatedType result = getExactSuperType(superType, searchSuperClass);
/*  263 */       if (result != null) {
/*  264 */         return result;
/*      */       }
/*      */     } 
/*  267 */     return null;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static Type getExactSuperType(Type subType, Class<?> searchSuperClass) {
/*  291 */     AnnotatedType superType = getExactSuperType(annotate(subType), searchSuperClass);
/*  292 */     return (superType == null) ? null : superType.getType();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static AnnotatedType getExactSubType(AnnotatedType superType, Class<?> searchSubClass) {
/*  304 */     Type<?> subType = searchSubClass;
/*  305 */     if ((searchSubClass.getTypeParameters()).length > 0) {
/*  306 */       subType = TypeFactory.parameterizedClass(searchSubClass, (Type[])searchSubClass.getTypeParameters());
/*      */     }
/*  308 */     AnnotatedType annotatedSubType = annotate(subType);
/*  309 */     Class<?> rawSuperType = erase(superType.getType());
/*  310 */     if (searchSubClass.isArray() && superType instanceof AnnotatedArrayType) {
/*  311 */       if (rawSuperType.isAssignableFrom(searchSubClass)) {
/*  312 */         return AnnotatedArrayTypeImpl.createArrayType(
/*  313 */             getExactSubType(((AnnotatedArrayType)superType).getAnnotatedGenericComponentType(), searchSubClass.getComponentType()), new Annotation[0]);
/*      */       }
/*      */       
/*  316 */       return null;
/*      */     } 
/*      */     
/*  319 */     if ((searchSubClass.getTypeParameters()).length == 0) {
/*  320 */       return annotatedSubType;
/*      */     }
/*  322 */     if (!(superType instanceof AnnotatedParameterizedType)) {
/*  323 */       return annotate(searchSubClass);
/*      */     }
/*  325 */     AnnotatedParameterizedType parameterizedSuperType = (AnnotatedParameterizedType)superType;
/*  326 */     AnnotatedParameterizedType matched = (AnnotatedParameterizedType)getExactSuperType(annotatedSubType, rawSuperType);
/*  327 */     if (matched == null) return null; 
/*  328 */     VarMap varMap = new VarMap();
/*      */     try {
/*  330 */       extractVariables(parameterizedSuperType, matched, searchSubClass, varMap);
/*  331 */       return varMap.map(annotatedSubType);
/*  332 */     } catch (UnresolvedTypeVariableException e) {
/*  333 */       return annotate(searchSubClass);
/*  334 */     } catch (IllegalArgumentException e) {
/*  335 */       return null;
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static Type getExactSubType(Type superType, Class<?> searchSubClass) {
/*  356 */     AnnotatedType resolvedSubtype = getExactSubType(annotate(superType), searchSubClass);
/*  357 */     return (resolvedSubtype == null) ? null : resolvedSubtype.getType();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static AnnotatedType getTypeParameter(AnnotatedType type, TypeVariable<? extends Class<?>> variable) {
/*  372 */     Class<?> clazz = variable.getGenericDeclaration();
/*  373 */     AnnotatedType superType = getExactSuperType(type, clazz);
/*  374 */     if (superType instanceof AnnotatedParameterizedType) {
/*  375 */       int index = Arrays.asList((Object[])clazz.getTypeParameters()).indexOf(variable);
/*  376 */       AnnotatedType resolvedVarType = ((AnnotatedParameterizedType)superType).getAnnotatedActualTypeArguments()[index];
/*  377 */       return updateAnnotations(resolvedVarType, variable.getAnnotations());
/*      */     } 
/*  379 */     return null;
/*      */   }
/*      */ 
/*      */   
/*      */   public static Type getTypeParameter(Type type, TypeVariable<? extends Class<?>> variable) {
/*  384 */     AnnotatedType typeParameter = getTypeParameter(annotate(type), variable);
/*  385 */     return (typeParameter == null) ? null : typeParameter.getType();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static boolean isSuperType(Type superType, Type subType) {
/*  392 */     if (superType instanceof ParameterizedType || superType instanceof Class || superType instanceof GenericArrayType) {
/*  393 */       Class<?> superClass = erase(superType);
/*  394 */       AnnotatedType annotatedMappedSubType = getExactSuperType(capture(annotate(subType)), superClass);
/*  395 */       Type mappedSubType = (annotatedMappedSubType == null) ? null : annotatedMappedSubType.getType();
/*  396 */       if (mappedSubType == null)
/*  397 */         return false; 
/*  398 */       if (superType instanceof Class)
/*  399 */         return true; 
/*  400 */       if (mappedSubType instanceof Class)
/*      */       {
/*  402 */         return true; } 
/*  403 */       if (mappedSubType instanceof GenericArrayType) {
/*  404 */         Type superComponentType = getArrayComponentType(superType);
/*  405 */         assert superComponentType != null;
/*  406 */         Type mappedSubComponentType = getArrayComponentType(mappedSubType);
/*  407 */         assert mappedSubComponentType != null;
/*  408 */         return isSuperType(superComponentType, mappedSubComponentType);
/*      */       } 
/*  410 */       assert mappedSubType instanceof ParameterizedType;
/*  411 */       assert superType instanceof ParameterizedType;
/*  412 */       ParameterizedType pMappedSubType = (ParameterizedType)mappedSubType;
/*  413 */       assert pMappedSubType.getRawType() == superClass;
/*  414 */       ParameterizedType pSuperType = (ParameterizedType)superType;
/*      */       
/*  416 */       Type[] superTypeArgs = pSuperType.getActualTypeArguments();
/*  417 */       Type[] subTypeArgs = pMappedSubType.getActualTypeArguments();
/*  418 */       assert superTypeArgs.length == subTypeArgs.length;
/*  419 */       for (int i = 0; i < superTypeArgs.length; i++) {
/*  420 */         if (!contains(superTypeArgs[i], subTypeArgs[i])) {
/*  421 */           return false;
/*      */         }
/*      */       } 
/*      */       
/*  425 */       return (pSuperType.getOwnerType() == null || isSuperType(pSuperType.getOwnerType(), pMappedSubType.getOwnerType()));
/*      */     } 
/*  427 */     if (superType instanceof CaptureType) {
/*  428 */       if (superType.equals(subType))
/*  429 */         return true; 
/*  430 */       for (Type lowerBound : ((CaptureType)superType).getLowerBounds()) {
/*  431 */         if (isSuperType(lowerBound, subType)) {
/*  432 */           return true;
/*      */         }
/*      */       } 
/*  435 */       return false;
/*      */     } 
/*      */ 
/*      */     
/*  439 */     throw new RuntimeException("Type not supported: " + superType.getClass());
/*      */   }
/*      */ 
/*      */   
/*      */   private static boolean isArraySupertype(Type arraySuperType, Type subType) {
/*  444 */     Type superTypeComponent = getArrayComponentType(arraySuperType);
/*  445 */     assert superTypeComponent != null;
/*  446 */     Type subTypeComponent = getArrayComponentType(subType);
/*  447 */     if (subTypeComponent == null) {
/*  448 */       return false;
/*      */     }
/*  450 */     return isSuperType(superTypeComponent, subTypeComponent);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static AnnotatedType getArrayComponentType(AnnotatedType type) {
/*  459 */     if (type.getType() instanceof Class) {
/*  460 */       Class<?> clazz = (Class)type.getType();
/*  461 */       return new AnnotatedTypeImpl(clazz.getComponentType(), clazz.getAnnotations());
/*  462 */     }  if (type instanceof AnnotatedArrayType) {
/*  463 */       AnnotatedArrayType aType = (AnnotatedArrayType)type;
/*  464 */       return aType.getAnnotatedGenericComponentType();
/*      */     } 
/*  466 */     return null;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static Type getArrayComponentType(Type type) {
/*  475 */     AnnotatedType componentType = getArrayComponentType(annotate(type));
/*  476 */     return (componentType == null) ? null : componentType.getType();
/*      */   }
/*      */   
/*      */   private static boolean contains(Type containingType, Type containedType) {
/*  480 */     if (containingType instanceof WildcardType) {
/*  481 */       WildcardType wContainingType = (WildcardType)containingType;
/*  482 */       for (Type upperBound : wContainingType.getUpperBounds()) {
/*  483 */         if (!isSuperType(upperBound, containedType)) {
/*  484 */           return false;
/*      */         }
/*      */       } 
/*  487 */       for (Type lowerBound : wContainingType.getLowerBounds()) {
/*  488 */         if (!isSuperType(containedType, lowerBound)) {
/*  489 */           return false;
/*      */         }
/*      */       } 
/*  492 */       return true;
/*      */     } 
/*  494 */     return containingType.equals(containedType);
/*      */   }
/*      */ 
/*      */   
/*      */   private static void extractVariables(AnnotatedParameterizedType resolvedTyped, AnnotatedParameterizedType unresolvedType, Class<?> declaringClass, VarMap variables) {
/*  499 */     for (int i = 0; i < (resolvedTyped.getAnnotatedActualTypeArguments()).length; i++) {
/*  500 */       AnnotatedType unresolvedParam = unresolvedType.getAnnotatedActualTypeArguments()[i];
/*  501 */       AnnotatedType resolvedParam = resolvedTyped.getAnnotatedActualTypeArguments()[i];
/*  502 */       Type var = unresolvedParam.getType();
/*  503 */       if (var instanceof TypeVariable && ((TypeVariable<Class<?>>)var).getGenericDeclaration() == declaringClass) {
/*  504 */         variables.add((TypeVariable)var, resolvedParam);
/*  505 */       } else if (unresolvedParam instanceof AnnotatedParameterizedType) {
/*  506 */         if (!(resolvedParam instanceof AnnotatedParameterizedType) || !erase(unresolvedParam.getType()).equals(erase(resolvedParam.getType()))) {
/*  507 */           throw new IllegalArgumentException("The provided types do not match in shape");
/*      */         }
/*  509 */         extractVariables((AnnotatedParameterizedType)resolvedParam, (AnnotatedParameterizedType)unresolvedParam, declaringClass, variables);
/*      */       } 
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private static AnnotatedType[] getExactDirectSuperTypes(AnnotatedType type) {
/*  518 */     if (type instanceof AnnotatedParameterizedType || (type != null && type.getType() instanceof Class)) {
/*      */       Class<?> clazz; AnnotatedType[] result; int resultIndex;
/*  520 */       if (type instanceof AnnotatedParameterizedType) {
/*  521 */         clazz = (Class)((ParameterizedType)type.getType()).getRawType();
/*      */       } else {
/*      */         
/*  524 */         clazz = (Class)type.getType();
/*  525 */         if (clazz.isArray()) {
/*  526 */           return getArrayExactDirectSuperTypes(annotate(clazz));
/*      */         }
/*      */       } 
/*  529 */       AnnotatedType[] superInterfaces = clazz.getAnnotatedInterfaces();
/*  530 */       AnnotatedType superClass = clazz.getAnnotatedSuperclass();
/*      */ 
/*      */       
/*  533 */       if (superClass == null && superInterfaces.length == 0 && clazz.isInterface()) {
/*  534 */         return new AnnotatedType[] { new AnnotatedTypeImpl(Object.class) };
/*      */       }
/*      */ 
/*      */ 
/*      */       
/*  539 */       if (superClass == null) {
/*  540 */         result = new AnnotatedType[superInterfaces.length];
/*  541 */         resultIndex = 0;
/*      */       } else {
/*  543 */         result = new AnnotatedType[superInterfaces.length + 1];
/*  544 */         resultIndex = 1;
/*  545 */         result[0] = mapTypeParameters(superClass, type);
/*      */       } 
/*  547 */       for (AnnotatedType superInterface : superInterfaces) {
/*  548 */         result[resultIndex++] = mapTypeParameters(superInterface, type);
/*      */       }
/*      */       
/*  551 */       return result;
/*  552 */     }  if (type instanceof AnnotatedTypeVariable) {
/*  553 */       AnnotatedTypeVariable tv = (AnnotatedTypeVariable)type;
/*  554 */       return tv.getAnnotatedBounds();
/*  555 */     }  if (type instanceof AnnotatedWildcardType)
/*      */     {
/*      */ 
/*      */       
/*  559 */       return ((AnnotatedWildcardType)type).getAnnotatedUpperBounds(); } 
/*  560 */     if (type instanceof AnnotatedCaptureTypeImpl)
/*  561 */       return ((AnnotatedCaptureTypeImpl)type).getAnnotatedUpperBounds(); 
/*  562 */     if (type instanceof AnnotatedArrayType)
/*  563 */       return getArrayExactDirectSuperTypes(type); 
/*  564 */     if (type == null) {
/*  565 */       throw new NullPointerException();
/*      */     }
/*  567 */     throw new RuntimeException("not implemented type: " + type);
/*      */   }
/*      */   
/*      */   private static AnnotatedType[] getArrayExactDirectSuperTypes(AnnotatedType arrayType) {
/*      */     AnnotatedType[] result;
/*      */     int resultIndex;
/*  573 */     AnnotatedType typeComponent = getArrayComponentType(arrayType);
/*      */ 
/*      */ 
/*      */     
/*  577 */     if (typeComponent != null && typeComponent.getType() instanceof Class && ((Class)typeComponent.getType()).isPrimitive()) {
/*  578 */       resultIndex = 0;
/*  579 */       result = new AnnotatedType[3];
/*      */     } else {
/*  581 */       AnnotatedType[] componentSupertypes = getExactDirectSuperTypes(typeComponent);
/*  582 */       result = new AnnotatedType[componentSupertypes.length + 3];
/*  583 */       for (resultIndex = 0; resultIndex < componentSupertypes.length; resultIndex++) {
/*  584 */         result[resultIndex] = AnnotatedArrayTypeImpl.createArrayType(componentSupertypes[resultIndex], new Annotation[0]);
/*      */       }
/*      */     } 
/*  587 */     result[resultIndex++] = new AnnotatedTypeImpl(Object.class);
/*  588 */     result[resultIndex++] = new AnnotatedTypeImpl(Cloneable.class);
/*  589 */     result[resultIndex++] = new AnnotatedTypeImpl(Serializable.class);
/*  590 */     return result;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static AnnotatedType getExactReturnType(Method m, AnnotatedType declaringType) {
/*  599 */     return getReturnType(m, declaringType, VarMap.MappingMode.EXACT);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static Type getExactReturnType(Method m, Type declaringType) {
/*  608 */     return getExactReturnType(m, annotate(declaringType)).getType();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static AnnotatedType getReturnType(Method m, AnnotatedType declaringType) {
/*  618 */     return getReturnType(m, declaringType, VarMap.MappingMode.ALLOW_INCOMPLETE);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static Type getReturnType(Method m, Type declaringType) {
/*  628 */     return getReturnType(m, annotate(declaringType)).getType();
/*      */   }
/*      */   
/*      */   private static AnnotatedType getReturnType(Method m, AnnotatedType declaringType, VarMap.MappingMode mappingMode) {
/*  632 */     AnnotatedType returnType = m.getAnnotatedReturnType();
/*  633 */     AnnotatedType exactDeclaringType = getExactSuperType(capture(declaringType), m.getDeclaringClass());
/*  634 */     if (exactDeclaringType == null) {
/*  635 */       throw new IllegalArgumentException("The method " + m + " is not a member of type " + declaringType);
/*      */     }
/*  637 */     return mapTypeParameters(returnType, exactDeclaringType, mappingMode);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static AnnotatedType getExactFieldType(Field f, AnnotatedType declaringType) {
/*  646 */     return getFieldType(f, declaringType, VarMap.MappingMode.EXACT);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static Type getExactFieldType(Field f, Type type) {
/*  655 */     return getExactFieldType(f, annotate(type)).getType();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static AnnotatedType getFieldType(Field f, AnnotatedType declaringType) {
/*  665 */     return getFieldType(f, declaringType, VarMap.MappingMode.ALLOW_INCOMPLETE);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static Type getFieldType(Field f, Type type) {
/*  675 */     return getFieldType(f, annotate(type)).getType();
/*      */   }
/*      */   
/*      */   private static AnnotatedType getFieldType(Field f, AnnotatedType declaringType, VarMap.MappingMode mappingMode) {
/*  679 */     AnnotatedType returnType = f.getAnnotatedType();
/*  680 */     AnnotatedType exactDeclaringType = getExactSuperType(capture(declaringType), f.getDeclaringClass());
/*  681 */     if (exactDeclaringType == null) {
/*  682 */       throw new IllegalArgumentException("The field " + f + " is not a member of type " + declaringType);
/*      */     }
/*  684 */     return mapTypeParameters(returnType, exactDeclaringType, mappingMode);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static AnnotatedType[] getExactParameterTypes(Executable exe, AnnotatedType declaringType) {
/*  693 */     return getParameterTypes(exe, declaringType, VarMap.MappingMode.EXACT);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static Type[] getExactParameterTypes(Executable exe, Type declaringType) {
/*  702 */     return (Type[])Arrays.<AnnotatedType>stream(getExactParameterTypes(exe, annotate(declaringType))).map(AnnotatedType::getType).toArray(x$0 -> new Type[x$0]);
/*      */   }
/*      */   
/*      */   public static AnnotatedType[] getParameterTypes(Executable exe, AnnotatedType declaringType) {
/*  706 */     return getParameterTypes(exe, declaringType, VarMap.MappingMode.ALLOW_INCOMPLETE);
/*      */   }
/*      */   
/*      */   public static Type[] getParameterTypes(Executable exe, Type declaringType) {
/*  710 */     return (Type[])Arrays.<AnnotatedType>stream(getParameterTypes(exe, annotate(declaringType))).map(AnnotatedType::getType).toArray(x$0 -> new Type[x$0]);
/*      */   }
/*      */   
/*      */   private static AnnotatedType[] getParameterTypes(Executable exe, AnnotatedType declaringType, VarMap.MappingMode mappingMode) {
/*  714 */     AnnotatedType[] parameterTypes = exe.getAnnotatedParameterTypes();
/*  715 */     AnnotatedType exactDeclaringType = getExactSuperType(capture(declaringType), exe.getDeclaringClass());
/*  716 */     if (exactDeclaringType == null) {
/*  717 */       throw new IllegalArgumentException("The method/constructor " + exe + " is not a member of type " + declaringType);
/*      */     }
/*      */     
/*  720 */     AnnotatedType[] result = new AnnotatedType[parameterTypes.length];
/*  721 */     for (int i = 0; i < parameterTypes.length; i++) {
/*  722 */       result[i] = mapTypeParameters(parameterTypes[i], exactDeclaringType, mappingMode);
/*      */     }
/*  724 */     return result;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static AnnotatedType capture(AnnotatedType type) {
/*  731 */     if (type instanceof AnnotatedParameterizedType) {
/*  732 */       return capture((AnnotatedParameterizedType)type);
/*      */     }
/*  734 */     return type;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static AnnotatedParameterizedType capture(AnnotatedParameterizedType type) {
/*  745 */     VarMap varMap = new VarMap();
/*      */ 
/*      */     
/*  748 */     List<AnnotatedCaptureTypeImpl> toInit = new ArrayList<>();
/*      */     
/*  750 */     Class<?> clazz = (Class)((ParameterizedType)type.getType()).getRawType();
/*  751 */     AnnotatedType[] arguments = type.getAnnotatedActualTypeArguments();
/*  752 */     TypeVariable[] arrayOfTypeVariable = (TypeVariable[])clazz.getTypeParameters();
/*  753 */     AnnotatedType[] capturedArguments = new AnnotatedType[arguments.length];
/*      */     
/*  755 */     assert arguments.length == arrayOfTypeVariable.length;
/*      */     
/*  757 */     for (int i = 0; i < arguments.length; i++) {
/*  758 */       AnnotatedType argument = arguments[i];
/*  759 */       if (argument instanceof AnnotatedWildcardType) {
/*  760 */         AnnotatedCaptureTypeImpl captured = new AnnotatedCaptureTypeImpl((AnnotatedWildcardType)argument, new AnnotatedTypeVariableImpl(arrayOfTypeVariable[i]));
/*  761 */         argument = captured;
/*  762 */         toInit.add(captured);
/*      */       } 
/*  764 */       capturedArguments[i] = argument;
/*  765 */       varMap.add(arrayOfTypeVariable[i], argument);
/*      */     } 
/*  767 */     for (AnnotatedCaptureTypeImpl captured : toInit) {
/*  768 */       captured.init(varMap);
/*      */     }
/*  770 */     ParameterizedType inner = (ParameterizedType)type.getType();
/*  771 */     AnnotatedType ownerType = (inner.getOwnerType() == null) ? null : capture(annotate(inner.getOwnerType()));
/*  772 */     Type[] rawArgs = (Type[])Arrays.<AnnotatedType>stream(capturedArguments).map(AnnotatedType::getType).toArray(x$0 -> new Type[x$0]);
/*  773 */     ParameterizedType nn = new ParameterizedTypeImpl(clazz, rawArgs, (ownerType == null) ? null : ownerType.getType());
/*  774 */     return new AnnotatedParameterizedTypeImpl(nn, type.getAnnotations(), capturedArguments);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static String getTypeName(Type type) {
/*  781 */     if (type instanceof Class) {
/*  782 */       Class<?> clazz = (Class)type;
/*  783 */       return clazz.isArray() ? (getTypeName(clazz.getComponentType()) + "[]") : clazz.getName();
/*      */     } 
/*  785 */     return type.toString();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static List<Class<?>> getUpperBoundClassAndInterfaces(Type type) {
/*  806 */     LinkedHashSet<Class<?>> result = new LinkedHashSet<>();
/*  807 */     buildUpperBoundClassAndInterfaces(type, result);
/*  808 */     return new ArrayList<>(result);
/*      */   }
/*      */   
/*      */   private static AnnotatedType annotate(Type type, boolean expandGenerics) {
/*  812 */     return annotate(type, expandGenerics, new HashMap<>());
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static AnnotatedType annotate(Type type) {
/*  823 */     return annotate(type, false);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static AnnotatedType annotate(Type type, Annotation[] annotations) {
/*  837 */     return updateAnnotations(annotate(type), annotations);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private static AnnotatedType annotate(Type type, boolean expandGenerics, Map<CaptureCacheKey, AnnotatedType> cache) {
/*  859 */     if (type instanceof ParameterizedType) {
/*  860 */       ParameterizedType parameterized = (ParameterizedType)type;
/*  861 */       AnnotatedType[] params = new AnnotatedType[(parameterized.getActualTypeArguments()).length];
/*  862 */       for (int i = 0; i < params.length; i++) {
/*  863 */         AnnotatedType param = annotate(parameterized.getActualTypeArguments()[i], expandGenerics, cache);
/*  864 */         params[i] = updateAnnotations(param, erase(type).getTypeParameters()[i].getAnnotations());
/*      */       } 
/*  866 */       return new AnnotatedParameterizedTypeImpl(parameterized, erase(type).getAnnotations(), params);
/*      */     } 
/*  868 */     if (type instanceof CaptureType) {
/*  869 */       CaptureCacheKey key = new CaptureCacheKey((CaptureType)type);
/*  870 */       if (cache.containsKey(key)) {
/*  871 */         return cache.get(key);
/*      */       }
/*  873 */       CaptureType capture = (CaptureType)type;
/*      */ 
/*      */       
/*  876 */       AnnotatedCaptureType annotatedCapture = new AnnotatedCaptureTypeImpl(capture, (AnnotatedWildcardType)annotate(capture.getWildcardType(), expandGenerics, cache), (AnnotatedTypeVariable)annotate(capture.getTypeVariable(), expandGenerics, cache));
/*      */       
/*  878 */       cache.put(new CaptureCacheKey(capture), annotatedCapture);
/*      */ 
/*      */       
/*  881 */       AnnotatedType[] upperBounds = (AnnotatedType[])Arrays.<Type>stream(capture.getUpperBounds()).map(bound -> annotate(bound, expandGenerics, cache)).toArray(x$0 -> new AnnotatedType[x$0]);
/*  882 */       annotatedCapture.setAnnotatedUpperBounds(upperBounds);
/*  883 */       return annotatedCapture;
/*      */     } 
/*  885 */     if (type instanceof WildcardType) {
/*  886 */       WildcardType wildcard = (WildcardType)type;
/*      */ 
/*      */       
/*  889 */       AnnotatedType[] lowerBounds = (AnnotatedType[])Arrays.<Type>stream(wildcard.getLowerBounds()).map(bound -> annotate(bound, expandGenerics, cache)).toArray(x$0 -> new AnnotatedType[x$0]);
/*      */ 
/*      */       
/*  892 */       AnnotatedType[] upperBounds = (AnnotatedType[])Arrays.<Type>stream(wildcard.getUpperBounds()).map(bound -> annotate(bound, expandGenerics, cache)).toArray(x$0 -> new AnnotatedType[x$0]);
/*  893 */       return new AnnotatedWildcardTypeImpl(wildcard, erase(type).getAnnotations(), lowerBounds, upperBounds);
/*      */     } 
/*  895 */     if (type instanceof TypeVariable) {
/*  896 */       return new AnnotatedTypeVariableImpl((TypeVariable)type);
/*      */     }
/*  898 */     if (type instanceof GenericArrayType) {
/*  899 */       GenericArrayType genArray = (GenericArrayType)type;
/*  900 */       return new AnnotatedArrayTypeImpl(genArray, new Annotation[0], annotate(genArray.getGenericComponentType(), expandGenerics, cache));
/*      */     } 
/*  902 */     if (type instanceof Class) {
/*  903 */       Class<?> clazz = (Class)type;
/*  904 */       if (clazz.isArray()) {
/*  905 */         Class<?> componentClass = clazz.getComponentType();
/*  906 */         return AnnotatedArrayTypeImpl.createArrayType(new AnnotatedTypeImpl(componentClass, componentClass
/*  907 */               .getAnnotations()), new Annotation[0]);
/*      */       } 
/*  909 */       if ((clazz.getTypeParameters()).length > 0 && expandGenerics) {
/*  910 */         return expandClassGenerics(clazz);
/*      */       }
/*  912 */       return new AnnotatedTypeImpl(clazz, clazz.getAnnotations());
/*      */     } 
/*  914 */     throw new IllegalArgumentException("Unrecognized type: " + type.getTypeName());
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static <T extends AnnotatedType> T replaceAnnotations(T original, Annotation[] annotations) {
/*  928 */     if (original instanceof AnnotatedParameterizedType) {
/*  929 */       return (T)new AnnotatedParameterizedTypeImpl((ParameterizedType)original.getType(), annotations, ((AnnotatedParameterizedType)original)
/*  930 */           .getAnnotatedActualTypeArguments());
/*      */     }
/*  932 */     if (original instanceof AnnotatedCaptureType) {
/*  933 */       AnnotatedCaptureType capture = (AnnotatedCaptureType)original;
/*  934 */       return (T)new AnnotatedCaptureTypeImpl((CaptureType)capture
/*  935 */           .getType(), capture
/*  936 */           .getAnnotatedWildcardType(), capture
/*  937 */           .getAnnotatedTypeVariable(), capture
/*  938 */           .getAnnotatedUpperBounds(), annotations);
/*      */     } 
/*      */     
/*  941 */     if (original instanceof AnnotatedWildcardType) {
/*  942 */       return (T)new AnnotatedWildcardTypeImpl((WildcardType)original.getType(), annotations, ((AnnotatedWildcardType)original)
/*  943 */           .getAnnotatedLowerBounds(), ((AnnotatedWildcardType)original)
/*  944 */           .getAnnotatedUpperBounds());
/*      */     }
/*  946 */     if (original instanceof AnnotatedTypeVariable) {
/*  947 */       return (T)new AnnotatedTypeVariableImpl((TypeVariable)original.getType(), annotations);
/*      */     }
/*  949 */     if (original instanceof AnnotatedArrayType) {
/*  950 */       return (T)new AnnotatedArrayTypeImpl(original.getType(), annotations, ((AnnotatedArrayType)original)
/*  951 */           .getAnnotatedGenericComponentType());
/*      */     }
/*  953 */     return (T)new AnnotatedTypeImpl(original.getType(), annotations);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static <T extends AnnotatedType> T updateAnnotations(T original, Annotation[] annotations) {
/*  966 */     if (annotations == null || annotations.length == 0 || Arrays.equals((Object[])original.getAnnotations(), (Object[])annotations)) {
/*  967 */       return original;
/*      */     }
/*  969 */     return replaceAnnotations(original, merge(new Annotation[][] { original.getAnnotations(), annotations }));
/*      */   }
/*      */ 
/*      */   
/*      */   public static <T extends AnnotatedType> T mergeAnnotations(T t1, T t2) {
/*  974 */     Annotation[] merged = merge(new Annotation[][] { t1.getAnnotations(), t2.getAnnotations() });
/*  975 */     if (t1 instanceof AnnotatedParameterizedType) {
/*  976 */       AnnotatedType[] p1 = ((AnnotatedParameterizedType)t1).getAnnotatedActualTypeArguments();
/*  977 */       AnnotatedType[] p2 = ((AnnotatedParameterizedType)t2).getAnnotatedActualTypeArguments();
/*  978 */       AnnotatedType[] params = new AnnotatedType[p1.length];
/*  979 */       for (int i = 0; i < p1.length; i++) {
/*  980 */         params[i] = mergeAnnotations(p1[i], p2[i]);
/*      */       }
/*  982 */       return (T)new AnnotatedParameterizedTypeImpl((ParameterizedType)t1.getType(), merged, params);
/*      */     } 
/*  984 */     if (t1 instanceof AnnotatedWildcardType) {
/*  985 */       AnnotatedType[] l1 = ((AnnotatedWildcardType)t1).getAnnotatedLowerBounds();
/*  986 */       AnnotatedType[] l2 = ((AnnotatedWildcardType)t2).getAnnotatedLowerBounds();
/*  987 */       AnnotatedType[] lowerBounds = new AnnotatedType[l1.length];
/*  988 */       for (int i = 0; i < l1.length; i++) {
/*  989 */         lowerBounds[i] = mergeAnnotations(l1[i], l2[i]);
/*      */       }
/*  991 */       AnnotatedType[] u1 = ((AnnotatedWildcardType)t1).getAnnotatedUpperBounds();
/*  992 */       AnnotatedType[] u2 = ((AnnotatedWildcardType)t2).getAnnotatedUpperBounds();
/*  993 */       AnnotatedType[] upperBounds = new AnnotatedType[u1.length];
/*  994 */       for (int j = 0; j < u1.length; j++) {
/*  995 */         upperBounds[j] = mergeAnnotations(u1[j], u2[j]);
/*      */       }
/*  997 */       return (T)new AnnotatedWildcardTypeImpl((WildcardType)t1.getType(), merged, lowerBounds, upperBounds);
/*      */     } 
/*  999 */     if (t1 instanceof AnnotatedTypeVariable) {
/* 1000 */       return (T)new AnnotatedTypeVariableImpl((TypeVariable)t1.getType(), merged);
/*      */     }
/* 1002 */     if (t1 instanceof AnnotatedArrayType) {
/* 1003 */       AnnotatedType componentType = mergeAnnotations(((AnnotatedArrayType)t1)
/* 1004 */           .getAnnotatedGenericComponentType(), ((AnnotatedArrayType)t2)
/* 1005 */           .getAnnotatedGenericComponentType());
/* 1006 */       return (T)new AnnotatedArrayTypeImpl(t1.getType(), merged, componentType);
/*      */     } 
/* 1008 */     return (T)new AnnotatedTypeImpl(t1.getType(), merged);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static AnnotatedParameterizedType replaceParameters(AnnotatedParameterizedType type, AnnotatedType[] typeParameters) {
/* 1020 */     return replaceParameters(type, new Annotation[0], typeParameters);
/*      */   }
/*      */   
/*      */   private static AnnotatedParameterizedType replaceParameters(AnnotatedParameterizedType type, Annotation[] annotations, AnnotatedType[] typeParameters) {
/* 1024 */     Type[] rawArguments = (Type[])Arrays.<AnnotatedType>stream(typeParameters).map(AnnotatedType::getType).toArray(x$0 -> new Type[x$0]);
/* 1025 */     ParameterizedType inner = (ParameterizedType)type.getType();
/* 1026 */     ParameterizedType rawType = (ParameterizedType)TypeFactory.parameterizedInnerClass(inner.getOwnerType(), erase(inner), rawArguments);
/* 1027 */     return new AnnotatedParameterizedTypeImpl(rawType, merge(new Annotation[][] { type.getAnnotations(), annotations }, ), typeParameters);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static <T extends AnnotatedType> T toCanonical(T type) {
/* 1039 */     return toCanonical(type, Function.identity());
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static <T extends AnnotatedType> T toCanonicalBoxed(T type) {
/* 1051 */     return toCanonical(type, GenericTypeReflector::box);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private static <T extends AnnotatedType> T toCanonical(T type, final Function<Type, Type> leafTransformer) {
/* 1071 */     return (T)transform((AnnotatedType)type, new TypeVisitor()
/*      */         {
/*      */           protected AnnotatedType visitClass(AnnotatedType type) {
/* 1074 */             Annotation[] annotations = type.getAnnotations();
/* 1075 */             Class<?> raw = (Class)type.getType();
/* 1076 */             annotations = GenericTypeReflector.merge(new Annotation[][] { annotations, raw.getAnnotations() });
/* 1077 */             return new AnnotatedTypeImpl(leafTransformer.apply(type.getType()), annotations);
/*      */           }
/*      */ 
/*      */           
/*      */           protected AnnotatedType visitArray(AnnotatedArrayType type) {
/* 1082 */             return new AnnotatedArrayTypeImpl(leafTransformer.apply(type.getType()), type.getAnnotations(), 
/* 1083 */                 GenericTypeReflector.transform(type.getAnnotatedGenericComponentType(), this));
/*      */           }
/*      */ 
/*      */ 
/*      */ 
/*      */           
/*      */           protected AnnotatedType visitParameterizedType(AnnotatedParameterizedType type) {
/* 1090 */             AnnotatedType[] params = (AnnotatedType[])Arrays.<AnnotatedType>stream(type.getAnnotatedActualTypeArguments()).map(param -> GenericTypeReflector.transform(param, this)).toArray(x$0 -> new AnnotatedType[x$0]);
/*      */             
/* 1092 */             Class<?> raw = (Class)((ParameterizedType)type.getType()).getRawType();
/* 1093 */             return GenericTypeReflector.replaceParameters(type, raw.getAnnotations(), params);
/*      */           }
/*      */         });
/*      */   }
/*      */   
/*      */   private static AnnotatedType expandGenerics(AnnotatedType type) {
/* 1099 */     return transform(type, new TypeVisitor()
/*      */         {
/*      */           public AnnotatedType visitClass(AnnotatedType type) {
/* 1102 */             Class<?> clazz = (Class)type.getType();
/* 1103 */             if ((clazz.getTypeParameters()).length > 0) {
/* 1104 */               return GenericTypeReflector.expandClassGenerics(clazz);
/*      */             }
/* 1106 */             return type;
/*      */           }
/*      */         });
/*      */   }
/*      */   
/*      */   public static AnnotatedType transform(AnnotatedType type, TypeVisitor visitor) {
/* 1112 */     if (type instanceof AnnotatedParameterizedType) {
/* 1113 */       return visitor.visitParameterizedType((AnnotatedParameterizedType)type);
/*      */     }
/* 1115 */     if (type instanceof AnnotatedWildcardType) {
/* 1116 */       return visitor.visitWildcardType((AnnotatedWildcardType)type);
/*      */     }
/* 1118 */     if (type instanceof AnnotatedTypeVariable) {
/* 1119 */       return visitor.visitVariable((AnnotatedTypeVariable)type);
/*      */     }
/* 1121 */     if (type instanceof AnnotatedArrayType) {
/* 1122 */       return visitor.visitArray((AnnotatedArrayType)type);
/*      */     }
/* 1124 */     if (type instanceof AnnotatedCaptureType) {
/* 1125 */       return visitor.visitCaptureType((AnnotatedCaptureType)type);
/*      */     }
/* 1127 */     if (type.getType() instanceof Class) {
/* 1128 */       return visitor.visitClass(type);
/*      */     }
/* 1130 */     return visitor.visitUnmatched(type);
/*      */   }
/*      */   
/*      */   private static AnnotatedParameterizedType expandClassGenerics(Class<?> type) {
/* 1134 */     ParameterizedType inner = new ParameterizedTypeImpl(type, (Type[])type.getTypeParameters(), type.getDeclaringClass());
/* 1135 */     AnnotatedType[] params = (AnnotatedType[])Arrays.stream((Object[])type.getTypeParameters()).map(GenericTypeReflector::annotate).toArray(x$0 -> new AnnotatedType[x$0]);
/* 1136 */     return new AnnotatedParameterizedTypeImpl(inner, type.getAnnotations(), params);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static Annotation[] merge(Annotation[]... annotations) {
/* 1147 */     return Arrays.<Annotation[]>stream(annotations).reduce((acc, arr) -> (Annotation[])Stream.concat(Arrays.stream((Object[])acc), Arrays.stream((Object[])arr)).distinct().toArray(()))
/*      */       
/* 1149 */       .orElse(new Annotation[0]);
/*      */   }
/*      */   
/*      */   static boolean typeArraysEqual(AnnotatedType[] t1, AnnotatedType[] t2) {
/* 1153 */     if (t1 == t2) return true; 
/* 1154 */     if (t1 == null) return false; 
/* 1155 */     if (t2 == null) return false; 
/* 1156 */     if (t1.length != t2.length) return false;
/*      */     
/* 1158 */     for (int i = 0; i < t1.length; i++) {
/* 1159 */       if (!t1[i].getType().equals(t2[i].getType()) || !Arrays.equals((Object[])t1[i].getAnnotations(), (Object[])t2[i].getAnnotations())) {
/* 1160 */         return false;
/*      */       }
/*      */     } 
/* 1163 */     return true;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public static int hashCode(AnnotatedType... types) {
/* 1169 */     int typeHash = Arrays.<AnnotatedType>stream(types).mapToInt(t -> t.getType().hashCode()).reduce(0, (x, y) -> 127 * x ^ y);
/* 1170 */     int annotationHash = hashCode(Arrays.<AnnotatedType>stream(types)
/* 1171 */         .flatMap(t -> Arrays.stream(t.getAnnotations())));
/* 1172 */     return 31 * typeHash ^ annotationHash;
/*      */   }
/*      */   
/*      */   static int hashCode(Stream<Annotation> annotations) {
/* 1176 */     return annotations
/* 1177 */       .mapToInt(a -> 31 * a.annotationType().hashCode() ^ a.hashCode())
/* 1178 */       .reduce(0, (x, y) -> 127 * x ^ y);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static boolean equals(AnnotatedType t1, AnnotatedType t2) {
/* 1190 */     Objects.requireNonNull(t1);
/* 1191 */     Objects.requireNonNull(t2);
/* 1192 */     t1 = (t1 instanceof AnnotatedTypeImpl) ? t1 : toCanonical(t1);
/* 1193 */     t2 = (t2 instanceof AnnotatedTypeImpl) ? t2 : toCanonical(t2);
/*      */     
/* 1195 */     return t1.equals(t2);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private static void buildUpperBoundClassAndInterfaces(Type type, Set<Class<?>> result) {
/* 1202 */     if (type instanceof ParameterizedType || type instanceof Class) {
/* 1203 */       result.add(erase(type));
/*      */       
/*      */       return;
/*      */     } 
/* 1207 */     for (AnnotatedType superType : getExactDirectSuperTypes(annotate(type))) {
/* 1208 */       buildUpperBoundClassAndInterfaces(superType.getType(), result);
/*      */     }
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   static class CaptureCacheKey
/*      */   {
/*      */     CaptureType capture;
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*      */     CaptureCacheKey(CaptureType capture) {
/* 1223 */       this.capture = capture;
/*      */     }
/*      */ 
/*      */     
/*      */     public int hashCode() {
/* 1228 */       return 127 * this.capture.getWildcardType().hashCode() ^ this.capture.getTypeVariable().hashCode();
/*      */     }
/*      */ 
/*      */     
/*      */     public boolean equals(Object obj) {
/* 1233 */       if (this == obj) return true; 
/* 1234 */       if (!(obj instanceof CaptureCacheKey)) return false;
/*      */       
/* 1236 */       CaptureType that = ((CaptureCacheKey)obj).capture;
/* 1237 */       return (this.capture == that || (this.capture
/* 1238 */         .getWildcardType().equals(that.getWildcardType()) && this.capture
/* 1239 */         .getTypeVariable().equals(that.getTypeVariable()) && 
/* 1240 */         Arrays.equals((Object[])this.capture.getUpperBounds(), (Object[])that.getUpperBounds())));
/*      */     }
/*      */   }
/*      */   
/*      */   private static class AnnotatedCaptureCacheKey {
/*      */     AnnotatedCaptureType capture;
/*      */     CaptureType raw;
/*      */     
/*      */     AnnotatedCaptureCacheKey(AnnotatedCaptureType capture) {
/* 1249 */       this.capture = capture;
/* 1250 */       this.raw = (CaptureType)capture.getType();
/*      */     }
/*      */ 
/*      */     
/*      */     public int hashCode() {
/* 1255 */       return 127 * this.raw.getWildcardType().hashCode() ^ this.raw.getTypeVariable().hashCode() ^ GenericTypeReflector.hashCode(Arrays.stream(this.capture.getAnnotations()));
/*      */     }
/*      */ 
/*      */     
/*      */     public boolean equals(Object obj) {
/* 1260 */       if (this == obj) return true; 
/* 1261 */       if (!(obj instanceof AnnotatedCaptureCacheKey)) return false;
/*      */       
/* 1263 */       AnnotatedCaptureCacheKey that = (AnnotatedCaptureCacheKey)obj;
/* 1264 */       return (this.capture == that.capture || ((new GenericTypeReflector.CaptureCacheKey(this.raw))
/* 1265 */         .equals(new GenericTypeReflector.CaptureCacheKey(that.raw)) && 
/* 1266 */         Arrays.equals((Object[])this.capture.getAnnotations(), (Object[])that.capture.getAnnotations())));
/*      */     }
/*      */   }
/*      */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\io\leangen\geantyref\GenericTypeReflector.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */