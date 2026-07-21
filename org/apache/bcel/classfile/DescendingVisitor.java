/*     */ package org.apache.bcel.classfile;
/*     */ 
/*     */ import java.util.Objects;
/*     */ import java.util.Stack;
/*     */ import java.util.stream.Stream;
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
/*     */ public class DescendingVisitor
/*     */   implements Visitor
/*     */ {
/*     */   private final JavaClass clazz;
/*     */   private final Visitor visitor;
/*  32 */   private final Stack<Object> stack = new Stack();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public DescendingVisitor(JavaClass clazz, Visitor visitor) {
/*  39 */     this.clazz = clazz;
/*  40 */     this.visitor = visitor;
/*     */   }
/*     */   
/*     */   private <E extends Node> void accept(E[] node) {
/*  44 */     Stream.<E>of(node).forEach(e -> e.accept(this));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Object current() {
/*  51 */     return this.stack.peek();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Object predecessor() {
/*  58 */     return predecessor(0);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Object predecessor(int level) {
/*  66 */     int size = this.stack.size();
/*  67 */     if (size < 2 || level < 0) {
/*  68 */       return null;
/*     */     }
/*  70 */     return this.stack.elementAt(size - level + 2);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void visit() {
/*  77 */     this.clazz.accept(this);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void visitAnnotation(Annotations annotation) {
/*  85 */     this.stack.push(annotation);
/*  86 */     annotation.accept(this.visitor);
/*  87 */     accept(annotation.getAnnotationEntries());
/*  88 */     this.stack.pop();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void visitAnnotationDefault(AnnotationDefault obj) {
/*  96 */     this.stack.push(obj);
/*  97 */     obj.accept(this.visitor);
/*  98 */     this.stack.pop();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void visitAnnotationEntry(AnnotationEntry annotationEntry) {
/* 106 */     this.stack.push(annotationEntry);
/* 107 */     annotationEntry.accept(this.visitor);
/* 108 */     this.stack.pop();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void visitBootstrapMethods(BootstrapMethods bm) {
/* 116 */     this.stack.push(bm);
/* 117 */     bm.accept(this.visitor);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 123 */     this.stack.pop();
/*     */   }
/*     */ 
/*     */   
/*     */   public void visitCode(Code code) {
/* 128 */     this.stack.push(code);
/* 129 */     code.accept(this.visitor);
/* 130 */     accept(code.getExceptionTable());
/* 131 */     accept(code.getAttributes());
/* 132 */     this.stack.pop();
/*     */   }
/*     */ 
/*     */   
/*     */   public void visitCodeException(CodeException ce) {
/* 137 */     this.stack.push(ce);
/* 138 */     ce.accept(this.visitor);
/* 139 */     this.stack.pop();
/*     */   }
/*     */ 
/*     */   
/*     */   public void visitConstantClass(ConstantClass constant) {
/* 144 */     this.stack.push(constant);
/* 145 */     constant.accept(this.visitor);
/* 146 */     this.stack.pop();
/*     */   }
/*     */ 
/*     */   
/*     */   public void visitConstantDouble(ConstantDouble constant) {
/* 151 */     this.stack.push(constant);
/* 152 */     constant.accept(this.visitor);
/* 153 */     this.stack.pop();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void visitConstantDynamic(ConstantDynamic obj) {
/* 159 */     this.stack.push(obj);
/* 160 */     obj.accept(this.visitor);
/* 161 */     this.stack.pop();
/*     */   }
/*     */ 
/*     */   
/*     */   public void visitConstantFieldref(ConstantFieldref constant) {
/* 166 */     this.stack.push(constant);
/* 167 */     constant.accept(this.visitor);
/* 168 */     this.stack.pop();
/*     */   }
/*     */ 
/*     */   
/*     */   public void visitConstantFloat(ConstantFloat constant) {
/* 173 */     this.stack.push(constant);
/* 174 */     constant.accept(this.visitor);
/* 175 */     this.stack.pop();
/*     */   }
/*     */ 
/*     */   
/*     */   public void visitConstantInteger(ConstantInteger constant) {
/* 180 */     this.stack.push(constant);
/* 181 */     constant.accept(this.visitor);
/* 182 */     this.stack.pop();
/*     */   }
/*     */ 
/*     */   
/*     */   public void visitConstantInterfaceMethodref(ConstantInterfaceMethodref constant) {
/* 187 */     this.stack.push(constant);
/* 188 */     constant.accept(this.visitor);
/* 189 */     this.stack.pop();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void visitConstantInvokeDynamic(ConstantInvokeDynamic constant) {
/* 197 */     this.stack.push(constant);
/* 198 */     constant.accept(this.visitor);
/* 199 */     this.stack.pop();
/*     */   }
/*     */ 
/*     */   
/*     */   public void visitConstantLong(ConstantLong constant) {
/* 204 */     this.stack.push(constant);
/* 205 */     constant.accept(this.visitor);
/* 206 */     this.stack.pop();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void visitConstantMethodHandle(ConstantMethodHandle obj) {
/* 212 */     this.stack.push(obj);
/* 213 */     obj.accept(this.visitor);
/* 214 */     this.stack.pop();
/*     */   }
/*     */ 
/*     */   
/*     */   public void visitConstantMethodref(ConstantMethodref constant) {
/* 219 */     this.stack.push(constant);
/* 220 */     constant.accept(this.visitor);
/* 221 */     this.stack.pop();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void visitConstantMethodType(ConstantMethodType obj) {
/* 227 */     this.stack.push(obj);
/* 228 */     obj.accept(this.visitor);
/* 229 */     this.stack.pop();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void visitConstantModule(ConstantModule obj) {
/* 235 */     this.stack.push(obj);
/* 236 */     obj.accept(this.visitor);
/* 237 */     this.stack.pop();
/*     */   }
/*     */ 
/*     */   
/*     */   public void visitConstantNameAndType(ConstantNameAndType constant) {
/* 242 */     this.stack.push(constant);
/* 243 */     constant.accept(this.visitor);
/* 244 */     this.stack.pop();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void visitConstantPackage(ConstantPackage obj) {
/* 250 */     this.stack.push(obj);
/* 251 */     obj.accept(this.visitor);
/* 252 */     this.stack.pop();
/*     */   }
/*     */ 
/*     */   
/*     */   public void visitConstantPool(ConstantPool cp) {
/* 257 */     this.stack.push(cp);
/* 258 */     cp.accept(this.visitor);
/* 259 */     Stream.<Constant>of(cp.getConstantPool()).filter(Objects::nonNull).forEach(e -> e.accept(this));
/* 260 */     this.stack.pop();
/*     */   }
/*     */ 
/*     */   
/*     */   public void visitConstantString(ConstantString constant) {
/* 265 */     this.stack.push(constant);
/* 266 */     constant.accept(this.visitor);
/* 267 */     this.stack.pop();
/*     */   }
/*     */ 
/*     */   
/*     */   public void visitConstantUtf8(ConstantUtf8 constant) {
/* 272 */     this.stack.push(constant);
/* 273 */     constant.accept(this.visitor);
/* 274 */     this.stack.pop();
/*     */   }
/*     */ 
/*     */   
/*     */   public void visitConstantValue(ConstantValue cv) {
/* 279 */     this.stack.push(cv);
/* 280 */     cv.accept(this.visitor);
/* 281 */     this.stack.pop();
/*     */   }
/*     */ 
/*     */   
/*     */   public void visitDeprecated(Deprecated attribute) {
/* 286 */     this.stack.push(attribute);
/* 287 */     attribute.accept(this.visitor);
/* 288 */     this.stack.pop();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void visitEnclosingMethod(EnclosingMethod obj) {
/* 296 */     this.stack.push(obj);
/* 297 */     obj.accept(this.visitor);
/* 298 */     this.stack.pop();
/*     */   }
/*     */ 
/*     */   
/*     */   public void visitExceptionTable(ExceptionTable table) {
/* 303 */     this.stack.push(table);
/* 304 */     table.accept(this.visitor);
/* 305 */     this.stack.pop();
/*     */   }
/*     */ 
/*     */   
/*     */   public void visitField(Field field) {
/* 310 */     this.stack.push(field);
/* 311 */     field.accept(this.visitor);
/* 312 */     accept(field.getAttributes());
/* 313 */     this.stack.pop();
/*     */   }
/*     */ 
/*     */   
/*     */   public void visitInnerClass(InnerClass inner) {
/* 318 */     this.stack.push(inner);
/* 319 */     inner.accept(this.visitor);
/* 320 */     this.stack.pop();
/*     */   }
/*     */ 
/*     */   
/*     */   public void visitInnerClasses(InnerClasses ic) {
/* 325 */     this.stack.push(ic);
/* 326 */     ic.accept(this.visitor);
/* 327 */     accept(ic.getInnerClasses());
/* 328 */     this.stack.pop();
/*     */   }
/*     */ 
/*     */   
/*     */   public void visitJavaClass(JavaClass clazz) {
/* 333 */     this.stack.push(clazz);
/* 334 */     clazz.accept(this.visitor);
/* 335 */     accept(clazz.getFields());
/* 336 */     accept(clazz.getMethods());
/* 337 */     accept(clazz.getAttributes());
/* 338 */     clazz.getConstantPool().accept(this);
/* 339 */     this.stack.pop();
/*     */   }
/*     */ 
/*     */   
/*     */   public void visitLineNumber(LineNumber number) {
/* 344 */     this.stack.push(number);
/* 345 */     number.accept(this.visitor);
/* 346 */     this.stack.pop();
/*     */   }
/*     */ 
/*     */   
/*     */   public void visitLineNumberTable(LineNumberTable table) {
/* 351 */     this.stack.push(table);
/* 352 */     table.accept(this.visitor);
/* 353 */     accept(table.getLineNumberTable());
/* 354 */     this.stack.pop();
/*     */   }
/*     */ 
/*     */   
/*     */   public void visitLocalVariable(LocalVariable var) {
/* 359 */     this.stack.push(var);
/* 360 */     var.accept(this.visitor);
/* 361 */     this.stack.pop();
/*     */   }
/*     */ 
/*     */   
/*     */   public void visitLocalVariableTable(LocalVariableTable table) {
/* 366 */     this.stack.push(table);
/* 367 */     table.accept(this.visitor);
/* 368 */     accept(table.getLocalVariableTable());
/* 369 */     this.stack.pop();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void visitLocalVariableTypeTable(LocalVariableTypeTable obj) {
/* 377 */     this.stack.push(obj);
/* 378 */     obj.accept(this.visitor);
/* 379 */     this.stack.pop();
/*     */   }
/*     */ 
/*     */   
/*     */   public void visitMethod(Method method) {
/* 384 */     this.stack.push(method);
/* 385 */     method.accept(this.visitor);
/* 386 */     accept(method.getAttributes());
/* 387 */     this.stack.pop();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void visitMethodParameter(MethodParameter obj) {
/* 395 */     this.stack.push(obj);
/* 396 */     obj.accept(this.visitor);
/* 397 */     this.stack.pop();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void visitMethodParameters(MethodParameters obj) {
/* 405 */     this.stack.push(obj);
/* 406 */     obj.accept(this.visitor);
/* 407 */     Stream.<MethodParameter>of(obj.getParameters()).forEach(e -> e.accept(this));
/* 408 */     this.stack.pop();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void visitModule(Module obj) {
/* 414 */     this.stack.push(obj);
/* 415 */     obj.accept(this.visitor);
/* 416 */     accept(obj.getRequiresTable());
/* 417 */     accept(obj.getExportsTable());
/* 418 */     accept(obj.getOpensTable());
/* 419 */     accept(obj.getProvidesTable());
/* 420 */     this.stack.pop();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void visitModuleExports(ModuleExports obj) {
/* 426 */     this.stack.push(obj);
/* 427 */     obj.accept(this.visitor);
/* 428 */     this.stack.pop();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void visitModuleMainClass(ModuleMainClass obj) {
/* 434 */     this.stack.push(obj);
/* 435 */     obj.accept(this.visitor);
/* 436 */     this.stack.pop();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void visitModuleOpens(ModuleOpens obj) {
/* 442 */     this.stack.push(obj);
/* 443 */     obj.accept(this.visitor);
/* 444 */     this.stack.pop();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void visitModulePackages(ModulePackages obj) {
/* 450 */     this.stack.push(obj);
/* 451 */     obj.accept(this.visitor);
/* 452 */     this.stack.pop();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void visitModuleProvides(ModuleProvides obj) {
/* 458 */     this.stack.push(obj);
/* 459 */     obj.accept(this.visitor);
/* 460 */     this.stack.pop();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void visitModuleRequires(ModuleRequires obj) {
/* 466 */     this.stack.push(obj);
/* 467 */     obj.accept(this.visitor);
/* 468 */     this.stack.pop();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void visitNestHost(NestHost obj) {
/* 474 */     this.stack.push(obj);
/* 475 */     obj.accept(this.visitor);
/* 476 */     this.stack.pop();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void visitNestMembers(NestMembers obj) {
/* 482 */     this.stack.push(obj);
/* 483 */     obj.accept(this.visitor);
/* 484 */     this.stack.pop();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void visitParameterAnnotation(ParameterAnnotations obj) {
/* 492 */     this.stack.push(obj);
/* 493 */     obj.accept(this.visitor);
/* 494 */     this.stack.pop();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void visitParameterAnnotationEntry(ParameterAnnotationEntry obj) {
/* 500 */     this.stack.push(obj);
/* 501 */     obj.accept(this.visitor);
/* 502 */     this.stack.pop();
/*     */   }
/*     */ 
/*     */   
/*     */   public void visitSignature(Signature attribute) {
/* 507 */     this.stack.push(attribute);
/* 508 */     attribute.accept(this.visitor);
/* 509 */     this.stack.pop();
/*     */   }
/*     */ 
/*     */   
/*     */   public void visitSourceFile(SourceFile attribute) {
/* 514 */     this.stack.push(attribute);
/* 515 */     attribute.accept(this.visitor);
/* 516 */     this.stack.pop();
/*     */   }
/*     */ 
/*     */   
/*     */   public void visitStackMap(StackMap table) {
/* 521 */     this.stack.push(table);
/* 522 */     table.accept(this.visitor);
/* 523 */     accept(table.getStackMap());
/* 524 */     this.stack.pop();
/*     */   }
/*     */ 
/*     */   
/*     */   public void visitStackMapEntry(StackMapEntry var) {
/* 529 */     this.stack.push(var);
/* 530 */     var.accept(this.visitor);
/* 531 */     this.stack.pop();
/*     */   }
/*     */ 
/*     */   
/*     */   public void visitSynthetic(Synthetic attribute) {
/* 536 */     this.stack.push(attribute);
/* 537 */     attribute.accept(this.visitor);
/* 538 */     this.stack.pop();
/*     */   }
/*     */ 
/*     */   
/*     */   public void visitUnknown(Unknown attribute) {
/* 543 */     this.stack.push(attribute);
/* 544 */     attribute.accept(this.visitor);
/* 545 */     this.stack.pop();
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\org\apache\bcel\classfile\DescendingVisitor.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */