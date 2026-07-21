/*    */ package org.apache.bcel;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ @Deprecated
/*    */ public interface ExceptionConstants
/*    */ {
/* 30 */   public static final Class<Throwable> THROWABLE = Throwable.class;
/*    */ 
/*    */ 
/*    */   
/* 34 */   public static final Class<RuntimeException> RUNTIME_EXCEPTION = RuntimeException.class;
/*    */ 
/*    */ 
/*    */   
/* 38 */   public static final Class<LinkageError> LINKING_EXCEPTION = LinkageError.class;
/*    */ 
/*    */ 
/*    */   
/* 42 */   public static final Class<ClassCircularityError> CLASS_CIRCULARITY_ERROR = ClassCircularityError.class;
/* 43 */   public static final Class<ClassFormatError> CLASS_FORMAT_ERROR = ClassFormatError.class;
/* 44 */   public static final Class<ExceptionInInitializerError> EXCEPTION_IN_INITIALIZER_ERROR = ExceptionInInitializerError.class;
/* 45 */   public static final Class<IncompatibleClassChangeError> INCOMPATIBLE_CLASS_CHANGE_ERROR = IncompatibleClassChangeError.class;
/* 46 */   public static final Class<AbstractMethodError> ABSTRACT_METHOD_ERROR = AbstractMethodError.class;
/* 47 */   public static final Class<IllegalAccessError> ILLEGAL_ACCESS_ERROR = IllegalAccessError.class;
/* 48 */   public static final Class<InstantiationError> INSTANTIATION_ERROR = InstantiationError.class;
/* 49 */   public static final Class<NoSuchFieldError> NO_SUCH_FIELD_ERROR = NoSuchFieldError.class;
/* 50 */   public static final Class<NoSuchMethodError> NO_SUCH_METHOD_ERROR = NoSuchMethodError.class;
/* 51 */   public static final Class<NoClassDefFoundError> NO_CLASS_DEF_FOUND_ERROR = NoClassDefFoundError.class;
/* 52 */   public static final Class<UnsatisfiedLinkError> UNSATISFIED_LINK_ERROR = UnsatisfiedLinkError.class;
/* 53 */   public static final Class<VerifyError> VERIFY_ERROR = VerifyError.class;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/* 59 */   public static final Class<NullPointerException> NULL_POINTER_EXCEPTION = NullPointerException.class;
/* 60 */   public static final Class<ArrayIndexOutOfBoundsException> ARRAY_INDEX_OUT_OF_BOUNDS_EXCEPTION = ArrayIndexOutOfBoundsException.class;
/* 61 */   public static final Class<ArithmeticException> ARITHMETIC_EXCEPTION = ArithmeticException.class;
/* 62 */   public static final Class<NegativeArraySizeException> NEGATIVE_ARRAY_SIZE_EXCEPTION = NegativeArraySizeException.class;
/* 63 */   public static final Class<ClassCastException> CLASS_CAST_EXCEPTION = ClassCastException.class;
/* 64 */   public static final Class<IllegalMonitorStateException> ILLEGAL_MONITOR_STATE = IllegalMonitorStateException.class;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   @Deprecated
/* 72 */   public static final Class<?>[] EXCS_CLASS_AND_INTERFACE_RESOLUTION = new Class[] { NO_CLASS_DEF_FOUND_ERROR, CLASS_FORMAT_ERROR, VERIFY_ERROR, ABSTRACT_METHOD_ERROR, EXCEPTION_IN_INITIALIZER_ERROR, ILLEGAL_ACCESS_ERROR };
/*    */   
/*    */   @Deprecated
/* 75 */   public static final Class<?>[] EXCS_FIELD_AND_METHOD_RESOLUTION = new Class[] { NO_SUCH_FIELD_ERROR, ILLEGAL_ACCESS_ERROR, NO_SUCH_METHOD_ERROR };
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   @Deprecated
/* 81 */   public static final Class<?>[] EXCS_INTERFACE_METHOD_RESOLUTION = new Class[0];
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   @Deprecated
/* 87 */   public static final Class<?>[] EXCS_STRING_RESOLUTION = new Class[0];
/*    */   
/*    */   @Deprecated
/* 90 */   public static final Class<?>[] EXCS_ARRAY_EXCEPTION = new Class[] { NULL_POINTER_EXCEPTION, ARRAY_INDEX_OUT_OF_BOUNDS_EXCEPTION };
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\org\apache\bcel\ExceptionConstants.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */