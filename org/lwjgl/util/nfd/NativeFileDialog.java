/*     */ package org.lwjgl.util.nfd;
/*     */ 
/*     */ import java.nio.ByteBuffer;
/*     */ import java.nio.IntBuffer;
/*     */ import javax.annotation.Nullable;
/*     */ import org.lwjgl.PointerBuffer;
/*     */ import org.lwjgl.system.Checks;
/*     */ import org.lwjgl.system.CustomBuffer;
/*     */ import org.lwjgl.system.MemoryStack;
/*     */ import org.lwjgl.system.MemoryUtil;
/*     */ import org.lwjgl.system.NativeType;
/*     */ import org.lwjgl.system.Pointer;
/*     */ import org.lwjgl.system.Struct;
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
/*     */ public class NativeFileDialog
/*     */ {
/*     */   public static final int NFD_ERROR = 0;
/*     */   public static final int NFD_OKAY = 1;
/*     */   public static final int NFD_CANCEL = 2;
/*     */   
/*     */   static {
/*  93 */     LibNFD.initialize();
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
/*     */   protected NativeFileDialog() {
/* 112 */     throw new UnsupportedOperationException();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void NFD_FreePath(@NativeType("nfdchar_t *") ByteBuffer filePath) {
/* 122 */     if (Checks.CHECKS) {
/* 123 */       Checks.checkNT1(filePath);
/*     */     }
/* 125 */     nNFD_FreePath(MemoryUtil.memAddress(filePath));
/*     */   }
/*     */ 
/*     */   
/*     */   public static void NFD_FreePath(@NativeType("nfdchar_t *") long filePath) {
/* 130 */     nNFD_FreePath(filePath);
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
/*     */   @NativeType("nfdresult_t")
/*     */   public static int NFD_OpenDialog(@NativeType("nfdchar_t **") PointerBuffer outPath, @Nullable @NativeType("nfdfilteritem_t const *") NFDFilterItem.Buffer filterList, @Nullable @NativeType("nfdchar_t const *") ByteBuffer defaultPath) {
/* 162 */     if (Checks.CHECKS) {
/* 163 */       Checks.check((CustomBuffer)outPath, 1);
/* 164 */       Checks.checkNT1Safe(defaultPath);
/* 165 */       if (filterList != null) Struct.validate(filterList.address(), Checks.remainingSafe((CustomBuffer)filterList), NFDFilterItem.SIZEOF, NFDFilterItem::validate); 
/*     */     } 
/* 167 */     return nNFD_OpenDialog(MemoryUtil.memAddress((CustomBuffer)outPath), MemoryUtil.memAddressSafe((Pointer)filterList), Checks.remainingSafe((CustomBuffer)filterList), MemoryUtil.memAddressSafe(defaultPath));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   @NativeType("nfdresult_t")
/*     */   public static int NFD_OpenDialog(@NativeType("nfdchar_t **") PointerBuffer outPath, @Nullable @NativeType("nfdfilteritem_t const *") NFDFilterItem.Buffer filterList, @Nullable @NativeType("nfdchar_t const *") CharSequence defaultPath) {
/* 179 */     if (Checks.CHECKS) {
/* 180 */       Checks.check((CustomBuffer)outPath, 1);
/* 181 */       if (filterList != null) Struct.validate(filterList.address(), Checks.remainingSafe((CustomBuffer)filterList), NFDFilterItem.SIZEOF, NFDFilterItem::validate); 
/*     */     } 
/* 183 */     MemoryStack stack = MemoryStack.stackGet(); int stackPointer = stack.getPointer();
/*     */     try {
/* 185 */       stack.nUTF8Safe(defaultPath, true);
/* 186 */       long defaultPathEncoded = (defaultPath == null) ? 0L : stack.getPointerAddress();
/* 187 */       return nNFD_OpenDialog(MemoryUtil.memAddress((CustomBuffer)outPath), MemoryUtil.memAddressSafe((Pointer)filterList), Checks.remainingSafe((CustomBuffer)filterList), defaultPathEncoded);
/*     */     } finally {
/* 189 */       stack.setPointer(stackPointer);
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   @NativeType("nfdresult_t")
/*     */   public static int NFD_OpenDialogMultiple(@NativeType("nfdpathset_t const **") PointerBuffer outPath, @Nullable @NativeType("nfdfilteritem_t const *") NFDFilterItem.Buffer filterList, @Nullable @NativeType("nfdchar_t const *") ByteBuffer defaultPath) {
/* 211 */     if (Checks.CHECKS) {
/* 212 */       Checks.check((CustomBuffer)outPath, 1);
/* 213 */       Checks.checkNT1Safe(defaultPath);
/* 214 */       if (filterList != null) Struct.validate(filterList.address(), Checks.remainingSafe((CustomBuffer)filterList), NFDFilterItem.SIZEOF, NFDFilterItem::validate); 
/*     */     } 
/* 216 */     return nNFD_OpenDialogMultiple(MemoryUtil.memAddress((CustomBuffer)outPath), MemoryUtil.memAddressSafe((Pointer)filterList), Checks.remainingSafe((CustomBuffer)filterList), MemoryUtil.memAddressSafe(defaultPath));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   @NativeType("nfdresult_t")
/*     */   public static int NFD_OpenDialogMultiple(@NativeType("nfdpathset_t const **") PointerBuffer outPath, @Nullable @NativeType("nfdfilteritem_t const *") NFDFilterItem.Buffer filterList, @Nullable @NativeType("nfdchar_t const *") CharSequence defaultPath) {
/* 228 */     if (Checks.CHECKS) {
/* 229 */       Checks.check((CustomBuffer)outPath, 1);
/* 230 */       if (filterList != null) Struct.validate(filterList.address(), Checks.remainingSafe((CustomBuffer)filterList), NFDFilterItem.SIZEOF, NFDFilterItem::validate); 
/*     */     } 
/* 232 */     MemoryStack stack = MemoryStack.stackGet(); int stackPointer = stack.getPointer();
/*     */     try {
/* 234 */       stack.nUTF8Safe(defaultPath, true);
/* 235 */       long defaultPathEncoded = (defaultPath == null) ? 0L : stack.getPointerAddress();
/* 236 */       return nNFD_OpenDialogMultiple(MemoryUtil.memAddress((CustomBuffer)outPath), MemoryUtil.memAddressSafe((Pointer)filterList), Checks.remainingSafe((CustomBuffer)filterList), defaultPathEncoded);
/*     */     } finally {
/* 238 */       stack.setPointer(stackPointer);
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   @NativeType("nfdresult_t")
/*     */   public static int NFD_SaveDialog(@NativeType("nfdchar_t **") PointerBuffer outPath, @Nullable @NativeType("nfdfilteritem_t const *") NFDFilterItem.Buffer filterList, @Nullable @NativeType("nfdchar_t const *") ByteBuffer defaultPath, @Nullable @NativeType("nfdchar_t const *") ByteBuffer defaultName) {
/* 260 */     if (Checks.CHECKS) {
/* 261 */       Checks.check((CustomBuffer)outPath, 1);
/* 262 */       Checks.checkNT1Safe(defaultPath);
/* 263 */       Checks.checkNT1Safe(defaultName);
/* 264 */       if (filterList != null) Struct.validate(filterList.address(), Checks.remainingSafe((CustomBuffer)filterList), NFDFilterItem.SIZEOF, NFDFilterItem::validate); 
/*     */     } 
/* 266 */     return nNFD_SaveDialog(MemoryUtil.memAddress((CustomBuffer)outPath), MemoryUtil.memAddressSafe((Pointer)filterList), Checks.remainingSafe((CustomBuffer)filterList), MemoryUtil.memAddressSafe(defaultPath), MemoryUtil.memAddressSafe(defaultName));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   @NativeType("nfdresult_t")
/*     */   public static int NFD_SaveDialog(@NativeType("nfdchar_t **") PointerBuffer outPath, @Nullable @NativeType("nfdfilteritem_t const *") NFDFilterItem.Buffer filterList, @Nullable @NativeType("nfdchar_t const *") CharSequence defaultPath, @Nullable @NativeType("nfdchar_t const *") CharSequence defaultName) {
/* 278 */     if (Checks.CHECKS) {
/* 279 */       Checks.check((CustomBuffer)outPath, 1);
/* 280 */       if (filterList != null) Struct.validate(filterList.address(), Checks.remainingSafe((CustomBuffer)filterList), NFDFilterItem.SIZEOF, NFDFilterItem::validate); 
/*     */     } 
/* 282 */     MemoryStack stack = MemoryStack.stackGet(); int stackPointer = stack.getPointer();
/*     */     try {
/* 284 */       stack.nUTF8Safe(defaultPath, true);
/* 285 */       long defaultPathEncoded = (defaultPath == null) ? 0L : stack.getPointerAddress();
/* 286 */       stack.nUTF8Safe(defaultName, true);
/* 287 */       long defaultNameEncoded = (defaultName == null) ? 0L : stack.getPointerAddress();
/* 288 */       return nNFD_SaveDialog(MemoryUtil.memAddress((CustomBuffer)outPath), MemoryUtil.memAddressSafe((Pointer)filterList), Checks.remainingSafe((CustomBuffer)filterList), defaultPathEncoded, defaultNameEncoded);
/*     */     } finally {
/* 290 */       stack.setPointer(stackPointer);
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
/*     */ 
/*     */ 
/*     */   
/*     */   @NativeType("nfdresult_t")
/*     */   public static int NFD_PickFolder(@NativeType("nfdchar_t **") PointerBuffer outPath, @Nullable @NativeType("nfdchar_t const *") ByteBuffer defaultPath) {
/* 308 */     if (Checks.CHECKS) {
/* 309 */       Checks.check((CustomBuffer)outPath, 1);
/* 310 */       Checks.checkNT1Safe(defaultPath);
/*     */     } 
/* 312 */     return nNFD_PickFolder(MemoryUtil.memAddress((CustomBuffer)outPath), MemoryUtil.memAddressSafe(defaultPath));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   @NativeType("nfdresult_t")
/*     */   public static int NFD_PickFolder(@NativeType("nfdchar_t **") PointerBuffer outPath, @Nullable @NativeType("nfdchar_t const *") CharSequence defaultPath) {
/* 324 */     if (Checks.CHECKS) {
/* 325 */       Checks.check((CustomBuffer)outPath, 1);
/*     */     }
/* 327 */     MemoryStack stack = MemoryStack.stackGet(); int stackPointer = stack.getPointer();
/*     */     try {
/* 329 */       stack.nUTF8Safe(defaultPath, true);
/* 330 */       long defaultPathEncoded = (defaultPath == null) ? 0L : stack.getPointerAddress();
/* 331 */       return nNFD_PickFolder(MemoryUtil.memAddress((CustomBuffer)outPath), defaultPathEncoded);
/*     */     } finally {
/* 333 */       stack.setPointer(stackPointer);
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
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   @NativeType("char const *")
/*     */   public static String NFD_GetError() {
/* 351 */     long __result = nNFD_GetError();
/* 352 */     return MemoryUtil.memUTF8Safe(__result);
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
/*     */   @NativeType("nfdresult_t")
/*     */   public static int NFD_PathSet_GetCount(@NativeType("nfdpathset_t const *") long pathSet, @NativeType("nfdpathsetsize_t *") IntBuffer count) {
/* 372 */     if (Checks.CHECKS) {
/* 373 */       Checks.check(pathSet);
/* 374 */       Checks.check(count, 1);
/*     */     } 
/* 376 */     return nNFD_PathSet_GetCount(pathSet, MemoryUtil.memAddress(count));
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
/*     */   @NativeType("nfdresult_t")
/*     */   public static int NFD_PathSet_GetPath(@NativeType("nfdpathset_t const *") long pathSet, @NativeType("nfdpathsetsize_t") int index, @NativeType("nfdchar_t **") PointerBuffer outPath) {
/* 391 */     if (Checks.CHECKS) {
/* 392 */       Checks.check(pathSet);
/* 393 */       Checks.check((CustomBuffer)outPath, 1);
/*     */     } 
/* 395 */     return nNFD_PathSet_GetPath(pathSet, index, MemoryUtil.memAddress((CustomBuffer)outPath));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void NFD_PathSet_FreePath(@NativeType("nfdchar_t *") ByteBuffer filePath) {
/* 405 */     if (Checks.CHECKS) {
/* 406 */       Checks.checkNT1(filePath);
/*     */     }
/* 408 */     nNFD_PathSet_FreePath(MemoryUtil.memAddress(filePath));
/*     */   }
/*     */ 
/*     */   
/*     */   public static void NFD_PathSet_FreePath(@NativeType("nfdchar_t *") long filePath) {
/* 413 */     nNFD_PathSet_FreePath(filePath);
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
/*     */   @NativeType("nfdresult_t")
/*     */   public static int NFD_PathSet_GetEnum(@NativeType("nfdpathset_t const *") long pathSet, @NativeType("nfdpathsetenum_t *") NFDPathSetEnum outEnumerator) {
/* 429 */     if (Checks.CHECKS) {
/* 430 */       Checks.check(pathSet);
/*     */     }
/* 432 */     return nNFD_PathSet_GetEnum(pathSet, outEnumerator.address());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void NFD_PathSet_FreeEnum(@NativeType("nfdpathsetenum_t *") NFDPathSetEnum enumerator) {
/* 442 */     nNFD_PathSet_FreeEnum(enumerator.address());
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
/*     */   @NativeType("nfdresult_t")
/*     */   public static int NFD_PathSet_EnumNext(@NativeType("nfdpathsetenum_t *") NFDPathSetEnum enumerator, @NativeType("nfdchar_t **") PointerBuffer outPath) {
/* 459 */     if (Checks.CHECKS) {
/* 460 */       Checks.check((CustomBuffer)outPath, 1);
/*     */     }
/* 462 */     return nNFD_PathSet_EnumNext(enumerator.address(), MemoryUtil.memAddress((CustomBuffer)outPath));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void NFD_PathSet_Free(@NativeType("nfdpathset_t const *") long pathSet) {
/* 472 */     if (Checks.CHECKS) {
/* 473 */       Checks.check(pathSet);
/*     */     }
/* 475 */     nNFD_PathSet_Free(pathSet);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   @NativeType("nfdresult_t")
/*     */   public static int NFD_PathSet_GetCount(@NativeType("nfdpathset_t const *") long pathSet, @NativeType("nfdpathsetsize_t *") int[] count) {
/* 484 */     if (Checks.CHECKS) {
/* 485 */       Checks.check(pathSet);
/* 486 */       Checks.check(count, 1);
/*     */     } 
/* 488 */     return nNFD_PathSet_GetCount(pathSet, count);
/*     */   }
/*     */   
/*     */   public static native void nNFD_FreePath(long paramLong);
/*     */   
/*     */   @NativeType("nfdresult_t")
/*     */   public static native int NFD_Init();
/*     */   
/*     */   public static native void NFD_Quit();
/*     */   
/*     */   public static native int nNFD_OpenDialog(long paramLong1, long paramLong2, int paramInt, long paramLong3);
/*     */   
/*     */   public static native int nNFD_OpenDialogMultiple(long paramLong1, long paramLong2, int paramInt, long paramLong3);
/*     */   
/*     */   public static native int nNFD_SaveDialog(long paramLong1, long paramLong2, int paramInt, long paramLong3, long paramLong4);
/*     */   
/*     */   public static native int nNFD_PickFolder(long paramLong1, long paramLong2);
/*     */   
/*     */   public static native long nNFD_GetError();
/*     */   
/*     */   public static native void NFD_ClearError();
/*     */   
/*     */   public static native int nNFD_PathSet_GetCount(long paramLong1, long paramLong2);
/*     */   
/*     */   public static native int nNFD_PathSet_GetPath(long paramLong1, int paramInt, long paramLong2);
/*     */   
/*     */   public static native void nNFD_PathSet_FreePath(long paramLong);
/*     */   
/*     */   public static native int nNFD_PathSet_GetEnum(long paramLong1, long paramLong2);
/*     */   
/*     */   public static native void nNFD_PathSet_FreeEnum(long paramLong);
/*     */   
/*     */   public static native int nNFD_PathSet_EnumNext(long paramLong1, long paramLong2);
/*     */   
/*     */   public static native void nNFD_PathSet_Free(long paramLong);
/*     */   
/*     */   public static native int nNFD_PathSet_GetCount(long paramLong, int[] paramArrayOfint);
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\org\lwjg\\util\nfd\NativeFileDialog.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */