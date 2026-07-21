/*     */ package io.leangen.geantyref;
/*     */ 
/*     */ import java.lang.annotation.Annotation;
/*     */ import java.lang.reflect.AnnotatedType;
/*     */ import java.lang.reflect.AnnotatedTypeVariable;
/*     */ import java.lang.reflect.AnnotatedWildcardType;
/*     */ import java.lang.reflect.Type;
/*     */ import java.lang.reflect.TypeVariable;
/*     */ import java.lang.reflect.WildcardType;
/*     */ import java.util.ArrayList;
/*     */ import java.util.Arrays;
/*     */ import java.util.List;
/*     */ import java.util.stream.Stream;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ class AnnotatedCaptureTypeImpl
/*     */   extends AnnotatedTypeImpl
/*     */   implements AnnotatedCaptureType
/*     */ {
/*     */   private final AnnotatedWildcardType wildcard;
/*     */   private final AnnotatedTypeVariable variable;
/*     */   private final AnnotatedType[] lowerBounds;
/*     */   private AnnotatedType[] upperBounds;
/*     */   private final CaptureType type;
/*     */   private final Annotation[] declaredAnnotations;
/*     */   
/*     */   AnnotatedCaptureTypeImpl(AnnotatedWildcardType wildcard, AnnotatedTypeVariable variable) {
/*  34 */     this(new CaptureTypeImpl((WildcardType)wildcard.getType(), (TypeVariable)variable.getType()), wildcard, variable);
/*     */   }
/*     */   
/*     */   AnnotatedCaptureTypeImpl(CaptureType type, AnnotatedWildcardType wildcard, AnnotatedTypeVariable variable) {
/*  38 */     this(type, wildcard, variable, null, null);
/*     */   }
/*     */   
/*     */   AnnotatedCaptureTypeImpl(CaptureType type, AnnotatedWildcardType wildcard, AnnotatedTypeVariable variable, AnnotatedType[] upperBounds, Annotation[] annotations) {
/*  42 */     super(type, (annotations != null) ? annotations : (Annotation[])Stream.concat(Arrays.stream((Object[])wildcard.getAnnotations()), Arrays.stream((Object[])variable.getAnnotations())).toArray(x$0 -> new Annotation[x$0]));
/*  43 */     this.type = type;
/*  44 */     this.wildcard = wildcard;
/*  45 */     this.variable = variable;
/*  46 */     this.lowerBounds = wildcard.getAnnotatedLowerBounds();
/*  47 */     this.upperBounds = upperBounds;
/*  48 */     this
/*     */ 
/*     */       
/*  51 */       .declaredAnnotations = (Annotation[])Stream.concat(Arrays.stream((Object[])wildcard.getDeclaredAnnotations()), Arrays.stream((Object[])variable.getDeclaredAnnotations())).toArray(x$0 -> new Annotation[x$0]);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   void init(VarMap varMap) {
/*  59 */     ArrayList<AnnotatedType> upperBoundsList = new ArrayList<>(Arrays.asList(varMap.map(this.variable.getAnnotatedBounds())));
/*     */     
/*  61 */     List<AnnotatedType> wildcardUpperBounds = Arrays.asList(this.wildcard.getAnnotatedUpperBounds());
/*  62 */     if (wildcardUpperBounds.size() > 0 && ((AnnotatedType)wildcardUpperBounds.get(0)).getType() == Object.class) {
/*     */       
/*  64 */       upperBoundsList.addAll(wildcardUpperBounds.subList(1, wildcardUpperBounds.size()));
/*     */     } else {
/*  66 */       upperBoundsList.addAll(wildcardUpperBounds);
/*     */     } 
/*  68 */     this.upperBounds = new AnnotatedType[upperBoundsList.size()];
/*  69 */     upperBoundsList.toArray(this.upperBounds);
/*     */     
/*  71 */     ((CaptureTypeImpl)this.type).init(varMap);
/*     */   }
/*     */ 
/*     */   
/*     */   public Annotation[] getDeclaredAnnotations() {
/*  76 */     return this.declaredAnnotations;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public AnnotatedType[] getAnnotatedUpperBounds() {
/*  87 */     assert this.upperBounds != null;
/*  88 */     return (AnnotatedType[])this.upperBounds.clone();
/*     */   }
/*     */ 
/*     */   
/*     */   public void setAnnotatedUpperBounds(AnnotatedType[] upperBounds) {
/*  93 */     this.upperBounds = upperBounds;
/*  94 */     this.type.setUpperBounds((Type[])Arrays.<AnnotatedType>stream(upperBounds).map(AnnotatedType::getType).toArray(x$0 -> new Type[x$0]));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public AnnotatedType[] getAnnotatedLowerBounds() {
/* 104 */     return (AnnotatedType[])this.lowerBounds.clone();
/*     */   }
/*     */ 
/*     */   
/*     */   public AnnotatedTypeVariable getAnnotatedTypeVariable() {
/* 109 */     return this.variable;
/*     */   }
/*     */ 
/*     */   
/*     */   public AnnotatedWildcardType getAnnotatedWildcardType() {
/* 114 */     return this.wildcard;
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\io\leangen\geantyref\AnnotatedCaptureTypeImpl.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */