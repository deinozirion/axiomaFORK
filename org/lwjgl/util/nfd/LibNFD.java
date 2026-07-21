/*    */ package org.lwjgl.util.nfd;
/*    */ 
/*    */ import org.lwjgl.system.Configuration;
/*    */ import org.lwjgl.system.Library;
/*    */ import org.lwjgl.system.MemoryUtil;
/*    */ import org.lwjgl.system.Platform;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ final class LibNFD
/*    */ {
/*    */   static {
/* 16 */     String libName = Platform.mapLibraryNameBundled((Platform.get() == Platform.LINUX && ((Boolean)Configuration.NFD_LINUX_PORTAL.get(Boolean.valueOf(false))).booleanValue()) ? "lwjgl_nfd_portal" : "lwjgl_nfd");
/* 17 */     Library.loadSystem(System::load, System::loadLibrary, LibNFD.class, "org.lwjgl.nfd", libName);
/*    */     
/* 19 */     MemoryUtil.MemoryAllocator allocator = MemoryUtil.getAllocator(((Boolean)Configuration.DEBUG_MEMORY_ALLOCATOR_INTERNAL.get(Boolean.valueOf(true))).booleanValue());
/* 20 */     setupMalloc(allocator
/* 21 */         .getMalloc(), allocator
/* 22 */         .getCalloc(), allocator
/* 23 */         .getRealloc(), allocator
/* 24 */         .getFree(), allocator
/* 25 */         .getAlignedAlloc(), allocator
/* 26 */         .getAlignedFree());
/*    */   }
/*    */   
/*    */   private static native void setupMalloc(long paramLong1, long paramLong2, long paramLong3, long paramLong4, long paramLong5, long paramLong6);
/*    */   
/*    */   static void initialize() {}
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\org\lwjg\\util\nfd\LibNFD.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */