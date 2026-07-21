/*     */ package com.moulberry.axiom.utils;
/*     */ 
/*     */ import java.util.concurrent.CompletableFuture;
/*     */ import java.util.concurrent.ExecutorService;
/*     */ import java.util.concurrent.Executors;
/*     */ import net.minecraft.class_310;
/*     */ import org.lwjgl.PointerBuffer;
/*     */ import org.lwjgl.system.MemoryStack;
/*     */ import org.lwjgl.util.nfd.NFDFilterItem;
/*     */ import org.lwjgl.util.nfd.NativeFileDialog;
/*     */ 
/*     */ 
/*     */ public class AsyncFileDialogs
/*     */ {
/*  15 */   private static CompletableFuture<String> currentSaveOrOpenFileDialog = null;
/*  16 */   private static final ExecutorService dialogThread = Executors.newSingleThreadExecutor();
/*     */   private static boolean initializedNfd = false;
/*     */   
/*     */   public static boolean hasDialog() {
/*  20 */     return (currentSaveOrOpenFileDialog != null);
/*     */   }
/*     */   
/*     */   public static CompletableFuture<String> saveFileDialog(String defaultPath, String defaultName, String filterDescription, String... filters) {
/*  24 */     if (hasDialog()) return CompletableFuture.completedFuture(null);
/*     */     
/*  26 */     currentSaveOrOpenFileDialog = new CompletableFuture<>();
/*  27 */     CompletableFuture<String> future = currentSaveOrOpenFileDialog;
/*     */     
/*  29 */     boolean initializedNfd = AsyncFileDialogs.initializedNfd;
/*  30 */     AsyncFileDialogs.initializedNfd = true;
/*     */     
/*  32 */     Runnable runnable = () -> { if (!initializedNfd)
/*     */           NativeFileDialog.NFD_Init();  try { MemoryStack stack = MemoryStack.stackPush(); try { PointerBuffer out = stack.callocPointer(1); StringBuilder filterBuilder = new StringBuilder(); for (String filter : filters) { if (!filterBuilder.isEmpty())
/*     */                 filterBuilder.append(",");  filterBuilder.append(filter(filter)); }  NFDFilterItem.Buffer filtersBuffer = NFDFilterItem.malloc(1); ((NFDFilterItem)filtersBuffer.get(0)).name(stack.UTF8(filter(filterDescription))).spec(stack.UTF8(filterBuilder.toString())); int result = NativeFileDialog.NFD_SaveDialog(out, filtersBuffer, filter(defaultPath), filter(defaultName)); if (result != 1) { currentSaveOrOpenFileDialog.complete(null); currentSaveOrOpenFileDialog = null; } else { currentSaveOrOpenFileDialog.complete(out.getStringUTF8(0)); currentSaveOrOpenFileDialog = null; NativeFileDialog.NFD_FreePath(out.get(0)); }
/*     */              if (stack != null)
/*     */               stack.close();  }
/*  37 */           catch (Throwable throwable) { if (stack != null) try { stack.close(); } catch (Throwable throwable1)
/*     */               { throwable.addSuppressed(throwable1); }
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
/*     */             throw throwable; }
/*     */            }
/*  62 */         catch (Throwable t)
/*     */         { t.printStackTrace(); }
/*     */         finally
/*     */         { if (currentSaveOrOpenFileDialog != null) {
/*     */             currentSaveOrOpenFileDialog.complete(null);
/*     */             
/*     */             currentSaveOrOpenFileDialog = null;
/*     */           }  }
/*     */       
/*     */       };
/*  72 */     if (class_310.field_1703) {
/*     */       
/*  74 */       class_310.method_1551().method_20493(runnable);
/*     */     } else {
/*  76 */       dialogThread.submit(runnable);
/*     */     } 
/*     */     
/*  79 */     return future;
/*     */   }
/*     */   
/*     */   public static CompletableFuture<String> openFileDialog(String defaultPath, String filterDescription, String... filters) {
/*  83 */     if (hasDialog()) return CompletableFuture.completedFuture(null);
/*     */     
/*  85 */     currentSaveOrOpenFileDialog = new CompletableFuture<>();
/*  86 */     CompletableFuture<String> future = currentSaveOrOpenFileDialog;
/*     */     
/*  88 */     boolean initializedNfd = AsyncFileDialogs.initializedNfd;
/*  89 */     AsyncFileDialogs.initializedNfd = true;
/*     */     
/*  91 */     Runnable runnable = () -> { if (!initializedNfd)
/*     */           NativeFileDialog.NFD_Init();  try { MemoryStack stack = MemoryStack.stackPush(); try { PointerBuffer out = stack.callocPointer(1); StringBuilder filterBuilder = new StringBuilder(); for (String filter : filters) { if (!filterBuilder.isEmpty())
/*     */                 filterBuilder.append(",");  filterBuilder.append(filter(filter)); }  NFDFilterItem.Buffer filtersBuffer = NFDFilterItem.malloc(1); ((NFDFilterItem)filtersBuffer.get(0)).name(stack.UTF8(filter(filterDescription))).spec(stack.UTF8(filterBuilder.toString())); int result = NativeFileDialog.NFD_OpenDialog(out, filtersBuffer, filter(defaultPath)); if (result != 1) { currentSaveOrOpenFileDialog.complete(null); currentSaveOrOpenFileDialog = null; } else { currentSaveOrOpenFileDialog.complete(out.getStringUTF8(0)); currentSaveOrOpenFileDialog = null; NativeFileDialog.NFD_FreePath(out.get(0)); }
/*     */              if (stack != null)
/*     */               stack.close();  }
/*  96 */           catch (Throwable throwable) { if (stack != null) try { stack.close(); } catch (Throwable throwable1)
/*     */               { throwable.addSuppressed(throwable1); }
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
/*     */             throw throwable; }
/*     */            }
/* 121 */         catch (Throwable t)
/*     */         { t.printStackTrace(); }
/*     */         finally
/*     */         { if (currentSaveOrOpenFileDialog != null) {
/*     */             currentSaveOrOpenFileDialog.complete(null);
/*     */             
/*     */             currentSaveOrOpenFileDialog = null;
/*     */           }  }
/*     */       
/*     */       };
/* 131 */     if (class_310.field_1703) {
/*     */       
/* 133 */       class_310.method_1551().method_20493(runnable);
/*     */     } else {
/* 135 */       dialogThread.submit(runnable);
/*     */     } 
/*     */     
/* 138 */     return future;
/*     */   }
/*     */   
/*     */   public static CompletableFuture<String> openFolderDialog(String defaultPath) {
/* 142 */     if (hasDialog()) return CompletableFuture.completedFuture(null);
/*     */     
/* 144 */     currentSaveOrOpenFileDialog = new CompletableFuture<>();
/* 145 */     CompletableFuture<String> future = currentSaveOrOpenFileDialog;
/*     */     
/* 147 */     boolean initializedNfd = AsyncFileDialogs.initializedNfd;
/* 148 */     AsyncFileDialogs.initializedNfd = true;
/*     */     
/* 150 */     Runnable runnable = () -> { if (!initializedNfd)
/*     */           NativeFileDialog.NFD_Init();  try { MemoryStack stack = MemoryStack.stackPush(); try { PointerBuffer out = stack.callocPointer(1); int result = NativeFileDialog.NFD_PickFolder(out, filter(defaultPath)); if (result != 1) { currentSaveOrOpenFileDialog.complete(null); currentSaveOrOpenFileDialog = null; }
/*     */             else { currentSaveOrOpenFileDialog.complete(out.getStringUTF8(0)); currentSaveOrOpenFileDialog = null; NativeFileDialog.NFD_FreePath(out.get(0)); }
/*     */              if (stack != null)
/*     */               stack.close();  }
/* 155 */           catch (Throwable throwable) { if (stack != null) try { stack.close(); } catch (Throwable throwable1)
/*     */               { throwable.addSuppressed(throwable1); }
/*     */             
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */             
/*     */             throw throwable; }
/*     */            }
/* 168 */         catch (Throwable t)
/*     */         { t.printStackTrace(); }
/*     */         finally
/*     */         { if (currentSaveOrOpenFileDialog != null) {
/*     */             currentSaveOrOpenFileDialog.complete(null);
/*     */             
/*     */             currentSaveOrOpenFileDialog = null;
/*     */           }  }
/*     */       
/*     */       };
/* 178 */     if (class_310.field_1703) {
/*     */       
/* 180 */       class_310.method_1551().method_20493(runnable);
/*     */     } else {
/* 182 */       dialogThread.submit(runnable);
/*     */     } 
/*     */     
/* 185 */     return future;
/*     */   }
/*     */   
/*     */   public static String filter(CharSequence in) {
/* 189 */     return filterLT20(in.toString()
/* 190 */         .replace("'", "")
/* 191 */         .replace("\"", "")
/* 192 */         .replace("$", "")
/* 193 */         .replace("`", ""));
/*     */   }
/*     */   
/*     */   public static String filterLT20(CharSequence in) {
/* 197 */     StringBuilder builder = new StringBuilder();
/* 198 */     for (int i = 0; i < in.length(); i++) {
/* 199 */       char c = in.charAt(i);
/* 200 */       if (c >= ' ' || c == '\n') builder.append(c); 
/*     */     } 
/* 202 */     return builder.toString();
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axio\\utils\AsyncFileDialogs.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */