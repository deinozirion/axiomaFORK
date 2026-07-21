/*     */ package org.apache.bcel;
/*     */ 
/*     */ import org.apache.commons.lang3.ArrayUtils;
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
/*     */ public final class ExceptionConst
/*     */ {
/*     */   public enum EXCS
/*     */   {
/*  33 */     EXCS_CLASS_AND_INTERFACE_RESOLUTION, EXCS_FIELD_AND_METHOD_RESOLUTION, EXCS_INTERFACE_METHOD_RESOLUTION, EXCS_STRING_RESOLUTION, EXCS_ARRAY_EXCEPTION;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*  39 */   public static final Class<Throwable> THROWABLE = Throwable.class;
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*  44 */   public static final Class<RuntimeException> RUNTIME_EXCEPTION = RuntimeException.class;
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*  49 */   public static final Class<LinkageError> LINKING_EXCEPTION = LinkageError.class;
/*     */ 
/*     */ 
/*     */   
/*  53 */   public static final Class<ClassCircularityError> CLASS_CIRCULARITY_ERROR = ClassCircularityError.class;
/*  54 */   public static final Class<ClassFormatError> CLASS_FORMAT_ERROR = ClassFormatError.class;
/*  55 */   public static final Class<ExceptionInInitializerError> EXCEPTION_IN_INITIALIZER_ERROR = ExceptionInInitializerError.class;
/*  56 */   public static final Class<IncompatibleClassChangeError> INCOMPATIBLE_CLASS_CHANGE_ERROR = IncompatibleClassChangeError.class;
/*  57 */   public static final Class<AbstractMethodError> ABSTRACT_METHOD_ERROR = AbstractMethodError.class;
/*  58 */   public static final Class<IllegalAccessError> ILLEGAL_ACCESS_ERROR = IllegalAccessError.class;
/*  59 */   public static final Class<InstantiationError> INSTANTIATION_ERROR = InstantiationError.class;
/*  60 */   public static final Class<NoSuchFieldError> NO_SUCH_FIELD_ERROR = NoSuchFieldError.class;
/*  61 */   public static final Class<NoSuchMethodError> NO_SUCH_METHOD_ERROR = NoSuchMethodError.class;
/*  62 */   public static final Class<NoClassDefFoundError> NO_CLASS_DEF_FOUND_ERROR = NoClassDefFoundError.class;
/*  63 */   public static final Class<UnsatisfiedLinkError> UNSATISFIED_LINK_ERROR = UnsatisfiedLinkError.class;
/*     */   
/*  65 */   public static final Class<VerifyError> VERIFY_ERROR = VerifyError.class;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*  71 */   public static final Class<NullPointerException> NULL_POINTER_EXCEPTION = NullPointerException.class;
/*  72 */   public static final Class<ArrayIndexOutOfBoundsException> ARRAY_INDEX_OUT_OF_BOUNDS_EXCEPTION = ArrayIndexOutOfBoundsException.class;
/*  73 */   public static final Class<ArithmeticException> ARITHMETIC_EXCEPTION = ArithmeticException.class;
/*  74 */   public static final Class<NegativeArraySizeException> NEGATIVE_ARRAY_SIZE_EXCEPTION = NegativeArraySizeException.class;
/*  75 */   public static final Class<ClassCastException> CLASS_CAST_EXCEPTION = ClassCastException.class;
/*     */   
/*  77 */   public static final Class<IllegalMonitorStateException> ILLEGAL_MONITOR_STATE = IllegalMonitorStateException.class;
/*     */ 
/*     */ 
/*     */   
/*  81 */   private static final Class<?>[] EXCS_CLASS_AND_INTERFACE_RESOLUTION = new Class[] { NO_CLASS_DEF_FOUND_ERROR, CLASS_FORMAT_ERROR, VERIFY_ERROR, ABSTRACT_METHOD_ERROR, EXCEPTION_IN_INITIALIZER_ERROR, ILLEGAL_ACCESS_ERROR };
/*     */ 
/*     */   
/*  84 */   private static final Class<?>[] EXCS_FIELD_AND_METHOD_RESOLUTION = new Class[] { NO_SUCH_FIELD_ERROR, ILLEGAL_ACCESS_ERROR, NO_SUCH_METHOD_ERROR };
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*  89 */   private static final Class<?>[] EXCS_INTERFACE_METHOD_RESOLUTION = new Class[0];
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*  94 */   private static final Class<?>[] EXCS_STRING_RESOLUTION = new Class[0];
/*     */ 
/*     */   
/*  97 */   private static final Class<?>[] EXCS_ARRAY_EXCEPTION = new Class[] { NULL_POINTER_EXCEPTION, ARRAY_INDEX_OUT_OF_BOUNDS_EXCEPTION };
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Class<?>[] createExceptions(EXCS type, Class<?>... extraClasses) {
/* 107 */     switch (type) {
/*     */       case EXCS_CLASS_AND_INTERFACE_RESOLUTION:
/* 109 */         return mergeExceptions(EXCS_CLASS_AND_INTERFACE_RESOLUTION, extraClasses);
/*     */       case EXCS_ARRAY_EXCEPTION:
/* 111 */         return mergeExceptions(EXCS_ARRAY_EXCEPTION, extraClasses);
/*     */       case EXCS_FIELD_AND_METHOD_RESOLUTION:
/* 113 */         return mergeExceptions(EXCS_FIELD_AND_METHOD_RESOLUTION, extraClasses);
/*     */       case EXCS_INTERFACE_METHOD_RESOLUTION:
/* 115 */         return mergeExceptions(EXCS_INTERFACE_METHOD_RESOLUTION, extraClasses);
/*     */       case EXCS_STRING_RESOLUTION:
/* 117 */         return mergeExceptions(EXCS_STRING_RESOLUTION, extraClasses);
/*     */     } 
/* 119 */     throw new AssertionError("Cannot happen; unexpected enum value: " + type);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private static Class<?>[] mergeExceptions(Class<?>[] input, Class<?>... extraClasses) {
/* 125 */     return (Class[])ArrayUtils.addAll((Object[])input, (Object[])extraClasses);
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\org\apache\bcel\ExceptionConst.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */