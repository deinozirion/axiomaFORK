/*     */ package org.lwjgl.util.nfd;
/*     */ 
/*     */ import java.nio.ByteBuffer;
/*     */ import java.nio.IntBuffer;
/*     */ import javax.annotation.Nullable;
/*     */ import org.lwjgl.BufferUtils;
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
/*     */ @NativeType("struct nfdpathsetenum_t")
/*     */ public class NFDPathSetEnum
/*     */   extends Struct<NFDPathSetEnum>
/*     */   implements NativeResource
/*     */ {
/*     */   public static final int SIZEOF;
/*     */   public static final int ALIGNOF;
/*     */   
/*     */   static {
/*  29 */     LibNFD.initialize();
/*     */     
/*  31 */     try (MemoryStack stack = MemoryStack.stackPush()) {
/*  32 */       IntBuffer offsets = stack.mallocInt(1);
/*  33 */       SIZEOF = offsets(MemoryUtil.memAddress(offsets));
/*  34 */       ALIGNOF = offsets.get(0);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected NFDPathSetEnum(long address, @Nullable ByteBuffer container) {
/*  41 */     super(address, container);
/*     */   }
/*     */ 
/*     */   
/*     */   protected NFDPathSetEnum create(long address, @Nullable ByteBuffer container) {
/*  46 */     return new NFDPathSetEnum(address, container);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public NFDPathSetEnum(ByteBuffer container) {
/*  56 */     super(MemoryUtil.memAddress(container), __checkContainer(container, SIZEOF));
/*     */   }
/*     */   
/*     */   public int sizeof() {
/*  60 */     return SIZEOF;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static NFDPathSetEnum malloc() {
/*  66 */     return new NFDPathSetEnum(MemoryUtil.nmemAllocChecked(SIZEOF), null);
/*     */   }
/*     */ 
/*     */   
/*     */   public static NFDPathSetEnum calloc() {
/*  71 */     return new NFDPathSetEnum(MemoryUtil.nmemCallocChecked(1L, SIZEOF), null);
/*     */   }
/*     */ 
/*     */   
/*     */   public static NFDPathSetEnum create() {
/*  76 */     ByteBuffer container = BufferUtils.createByteBuffer(SIZEOF);
/*  77 */     return new NFDPathSetEnum(MemoryUtil.memAddress(container), container);
/*     */   }
/*     */ 
/*     */   
/*     */   public static NFDPathSetEnum create(long address) {
/*  82 */     return new NFDPathSetEnum(address, null);
/*     */   }
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   public static NFDPathSetEnum createSafe(long address) {
/*  88 */     return (address == 0L) ? null : new NFDPathSetEnum(address, null);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Buffer malloc(int capacity) {
/*  97 */     return new Buffer(MemoryUtil.nmemAllocChecked(__checkMalloc(capacity, SIZEOF)), capacity);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Buffer calloc(int capacity) {
/* 106 */     return new Buffer(MemoryUtil.nmemCallocChecked(capacity, SIZEOF), capacity);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Buffer create(int capacity) {
/* 115 */     ByteBuffer container = __create(capacity, SIZEOF);
/* 116 */     return new Buffer(MemoryUtil.memAddress(container), container, -1, 0, capacity, capacity);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Buffer create(long address, int capacity) {
/* 126 */     return new Buffer(address, capacity);
/*     */   }
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   public static Buffer createSafe(long address, int capacity) {
/* 132 */     return (address == 0L) ? null : new Buffer(address, capacity);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static NFDPathSetEnum malloc(MemoryStack stack) {
/* 141 */     return new NFDPathSetEnum(stack.nmalloc(ALIGNOF, SIZEOF), null);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static NFDPathSetEnum calloc(MemoryStack stack) {
/* 150 */     return new NFDPathSetEnum(stack.ncalloc(ALIGNOF, 1, SIZEOF), null);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Buffer malloc(int capacity, MemoryStack stack) {
/* 160 */     return new Buffer(stack.nmalloc(ALIGNOF, capacity * SIZEOF), capacity);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Buffer calloc(int capacity, MemoryStack stack) {
/* 170 */     return new Buffer(stack.ncalloc(ALIGNOF, capacity, SIZEOF), capacity);
/*     */   }
/*     */ 
/*     */   
/*     */   private static native int offsets(long paramLong);
/*     */   
/*     */   public static class Buffer
/*     */     extends StructBuffer<NFDPathSetEnum, Buffer>
/*     */     implements NativeResource
/*     */   {
/* 180 */     private static final NFDPathSetEnum ELEMENT_FACTORY = NFDPathSetEnum.create(-1L);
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
/* 192 */       super(container, container.remaining() / NFDPathSetEnum.SIZEOF);
/*     */     }
/*     */     
/*     */     public Buffer(long address, int cap) {
/* 196 */       super(address, null, -1, 0, cap, cap);
/*     */     }
/*     */     
/*     */     Buffer(long address, @Nullable ByteBuffer container, int mark, int pos, int lim, int cap) {
/* 200 */       super(address, container, mark, pos, lim, cap);
/*     */     }
/*     */ 
/*     */     
/*     */     protected Buffer self() {
/* 205 */       return this;
/*     */     }
/*     */ 
/*     */     
/*     */     protected NFDPathSetEnum getElementFactory() {
/* 210 */       return ELEMENT_FACTORY;
/*     */     }
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\org\lwjg\\util\nfd\NFDPathSetEnum.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */