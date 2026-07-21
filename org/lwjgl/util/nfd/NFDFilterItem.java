/*     */ package org.lwjgl.util.nfd;
/*     */ 
/*     */ import java.nio.ByteBuffer;
/*     */ import javax.annotation.Nullable;
/*     */ import org.lwjgl.BufferUtils;
/*     */ import org.lwjgl.system.Checks;
/*     */ import org.lwjgl.system.CustomBuffer;
/*     */ import org.lwjgl.system.MemoryStack;
/*     */ import org.lwjgl.system.MemoryUtil;
/*     */ import org.lwjgl.system.NativeResource;
/*     */ import org.lwjgl.system.NativeType;
/*     */ import org.lwjgl.system.Struct;
/*     */ import org.lwjgl.system.StructBuffer;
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
/*     */ @NativeType("struct nfdfilteritem_t")
/*     */ public class NFDFilterItem
/*     */   extends Struct<NFDFilterItem>
/*     */   implements NativeResource
/*     */ {
/*     */   public static final int SIZEOF;
/*     */   public static final int ALIGNOF;
/*     */   public static final int NAME;
/*     */   public static final int SPEC;
/*     */   
/*     */   static {
/*  43 */     Struct.Layout layout = __struct(new Struct.Member[] {
/*  44 */           __member(POINTER_SIZE), 
/*  45 */           __member(POINTER_SIZE)
/*     */         });
/*     */     
/*  48 */     SIZEOF = layout.getSize();
/*  49 */     ALIGNOF = layout.getAlignment();
/*     */     
/*  51 */     NAME = layout.offsetof(0);
/*  52 */     SPEC = layout.offsetof(1);
/*     */   }
/*     */   
/*     */   protected NFDFilterItem(long address, @Nullable ByteBuffer container) {
/*  56 */     super(address, container);
/*     */   }
/*     */ 
/*     */   
/*     */   protected NFDFilterItem create(long address, @Nullable ByteBuffer container) {
/*  61 */     return new NFDFilterItem(address, container);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public NFDFilterItem(ByteBuffer container) {
/*  71 */     super(MemoryUtil.memAddress(container), __checkContainer(container, SIZEOF));
/*     */   }
/*     */   
/*     */   public int sizeof() {
/*  75 */     return SIZEOF;
/*     */   }
/*     */   @NativeType("nfdchar_t const *")
/*     */   public ByteBuffer name() {
/*  79 */     return nname(address());
/*     */   } @NativeType("nfdchar_t const *")
/*     */   public String nameString() {
/*  82 */     return nnameString(address());
/*     */   } @NativeType("nfdchar_t const *")
/*     */   public ByteBuffer spec() {
/*  85 */     return nspec(address());
/*     */   } @NativeType("nfdchar_t const *")
/*     */   public String specString() {
/*  88 */     return nspecString(address());
/*     */   }
/*     */   public NFDFilterItem name(@NativeType("nfdchar_t const *") ByteBuffer value) {
/*  91 */     nname(address(), value); return this;
/*     */   } public NFDFilterItem spec(@NativeType("nfdchar_t const *") ByteBuffer value) {
/*  93 */     nspec(address(), value); return this;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public NFDFilterItem set(ByteBuffer name, ByteBuffer spec) {
/* 100 */     name(name);
/* 101 */     spec(spec);
/*     */     
/* 103 */     return this;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public NFDFilterItem set(NFDFilterItem src) {
/* 114 */     MemoryUtil.memCopy(src.address(), address(), SIZEOF);
/* 115 */     return this;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static NFDFilterItem malloc() {
/* 122 */     return new NFDFilterItem(MemoryUtil.nmemAllocChecked(SIZEOF), null);
/*     */   }
/*     */ 
/*     */   
/*     */   public static NFDFilterItem calloc() {
/* 127 */     return new NFDFilterItem(MemoryUtil.nmemCallocChecked(1L, SIZEOF), null);
/*     */   }
/*     */ 
/*     */   
/*     */   public static NFDFilterItem create() {
/* 132 */     ByteBuffer container = BufferUtils.createByteBuffer(SIZEOF);
/* 133 */     return new NFDFilterItem(MemoryUtil.memAddress(container), container);
/*     */   }
/*     */ 
/*     */   
/*     */   public static NFDFilterItem create(long address) {
/* 138 */     return new NFDFilterItem(address, null);
/*     */   }
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   public static NFDFilterItem createSafe(long address) {
/* 144 */     return (address == 0L) ? null : new NFDFilterItem(address, null);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Buffer malloc(int capacity) {
/* 153 */     return new Buffer(MemoryUtil.nmemAllocChecked(__checkMalloc(capacity, SIZEOF)), capacity);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Buffer calloc(int capacity) {
/* 162 */     return new Buffer(MemoryUtil.nmemCallocChecked(capacity, SIZEOF), capacity);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Buffer create(int capacity) {
/* 171 */     ByteBuffer container = __create(capacity, SIZEOF);
/* 172 */     return new Buffer(MemoryUtil.memAddress(container), container, -1, 0, capacity, capacity);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Buffer create(long address, int capacity) {
/* 182 */     return new Buffer(address, capacity);
/*     */   }
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   public static Buffer createSafe(long address, int capacity) {
/* 188 */     return (address == 0L) ? null : new Buffer(address, capacity);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static NFDFilterItem malloc(MemoryStack stack) {
/* 197 */     return new NFDFilterItem(stack.nmalloc(ALIGNOF, SIZEOF), null);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static NFDFilterItem calloc(MemoryStack stack) {
/* 206 */     return new NFDFilterItem(stack.ncalloc(ALIGNOF, 1, SIZEOF), null);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Buffer malloc(int capacity, MemoryStack stack) {
/* 216 */     return new Buffer(stack.nmalloc(ALIGNOF, capacity * SIZEOF), capacity);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Buffer calloc(int capacity, MemoryStack stack) {
/* 226 */     return new Buffer(stack.ncalloc(ALIGNOF, capacity, SIZEOF), capacity);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static ByteBuffer nname(long struct) {
/* 232 */     return MemoryUtil.memByteBufferNT1(MemoryUtil.memGetAddress(struct + NAME));
/*     */   } public static String nnameString(long struct) {
/* 234 */     return MemoryUtil.memUTF8(MemoryUtil.memGetAddress(struct + NAME));
/*     */   } public static ByteBuffer nspec(long struct) {
/* 236 */     return MemoryUtil.memByteBufferNT1(MemoryUtil.memGetAddress(struct + SPEC));
/*     */   } public static String nspecString(long struct) {
/* 238 */     return MemoryUtil.memUTF8(MemoryUtil.memGetAddress(struct + SPEC));
/*     */   }
/*     */   
/*     */   public static void nname(long struct, ByteBuffer value) {
/* 242 */     if (Checks.CHECKS) Checks.checkNT1(value); 
/* 243 */     MemoryUtil.memPutAddress(struct + NAME, MemoryUtil.memAddress(value));
/*     */   }
/*     */   
/*     */   public static void nspec(long struct, ByteBuffer value) {
/* 247 */     if (Checks.CHECKS) Checks.checkNT1(value); 
/* 248 */     MemoryUtil.memPutAddress(struct + SPEC, MemoryUtil.memAddress(value));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void validate(long struct) {
/* 257 */     Checks.check(MemoryUtil.memGetAddress(struct + NAME));
/* 258 */     Checks.check(MemoryUtil.memGetAddress(struct + SPEC));
/*     */   }
/*     */ 
/*     */   
/*     */   public static class Buffer
/*     */     extends StructBuffer<NFDFilterItem, Buffer>
/*     */     implements NativeResource
/*     */   {
/* 266 */     private static final NFDFilterItem ELEMENT_FACTORY = NFDFilterItem.create(-1L);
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
/*     */     public Buffer(ByteBuffer container) {
/* 278 */       super(container, container.remaining() / NFDFilterItem.SIZEOF);
/*     */     }
/*     */     
/*     */     public Buffer(long address, int cap) {
/* 282 */       super(address, null, -1, 0, cap, cap);
/*     */     }
/*     */     
/*     */     Buffer(long address, @Nullable ByteBuffer container, int mark, int pos, int lim, int cap) {
/* 286 */       super(address, container, mark, pos, lim, cap);
/*     */     }
/*     */ 
/*     */     
/*     */     protected Buffer self() {
/* 291 */       return this;
/*     */     }
/*     */ 
/*     */     
/*     */     protected NFDFilterItem getElementFactory() {
/* 296 */       return ELEMENT_FACTORY;
/*     */     }
/*     */     
/*     */     @NativeType("nfdchar_t const *")
/*     */     public ByteBuffer name() {
/* 301 */       return NFDFilterItem.nname(address());
/*     */     } @NativeType("nfdchar_t const *")
/*     */     public String nameString() {
/* 304 */       return NFDFilterItem.nnameString(address());
/*     */     } @NativeType("nfdchar_t const *")
/*     */     public ByteBuffer spec() {
/* 307 */       return NFDFilterItem.nspec(address());
/*     */     } @NativeType("nfdchar_t const *")
/*     */     public String specString() {
/* 310 */       return NFDFilterItem.nspecString(address());
/*     */     }
/*     */     public Buffer name(@NativeType("nfdchar_t const *") ByteBuffer value) {
/* 313 */       NFDFilterItem.nname(address(), value); return this;
/*     */     } public Buffer spec(@NativeType("nfdchar_t const *") ByteBuffer value) {
/* 315 */       NFDFilterItem.nspec(address(), value); return this;
/*     */     }
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\org\lwjg\\util\nfd\NFDFilterItem.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */