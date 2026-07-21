/*     */ package com.moulberry.axiom.pather.async;
/*     */ 
/*     */ import com.moulberry.axiom.Axiom;
/*     */ import com.moulberry.axiom.GlobalCleaner;
/*     */ import com.moulberry.axiom.RayCaster;
/*     */ import com.moulberry.axiom.editor.EditorUI;
/*     */ import com.moulberry.axiom.exceptions.FaultyImplementationError;
/*     */ import com.moulberry.axiom.pather.ToolPatherPoint;
/*     */ import com.moulberry.axiom.tools.Tool;
/*     */ import it.unimi.dsi.fastutil.doubles.DoubleArrayList;
/*     */ import it.unimi.dsi.fastutil.doubles.DoubleList;
/*     */ import it.unimi.dsi.fastutil.longs.LongArrayList;
/*     */ import java.util.List;
/*     */ import java.util.concurrent.ArrayBlockingQueue;
/*     */ import java.util.concurrent.TimeUnit;
/*     */ import java.util.concurrent.atomic.AtomicBoolean;
/*     */ import java.util.concurrent.locks.LockSupport;
/*     */ import net.minecraft.class_1297;
/*     */ import net.minecraft.class_2338;
/*     */ import net.minecraft.class_241;
/*     */ import net.minecraft.class_243;
/*     */ import net.minecraft.class_310;
/*     */ import net.minecraft.class_746;
/*     */ import org.jetbrains.annotations.NotNull;
/*     */ import org.joml.Vector3d;
/*     */ 
/*     */ 
/*     */ 
/*     */ public class AsyncToolPathProvider
/*     */ {
/*  31 */   private class_243 lastLookDirection = null;
/*  32 */   private class_243 lastPosition = null;
/*     */   
/*  34 */   private final DoubleList lastPositionsForSmoothing = (DoubleList)new DoubleArrayList();
/*     */   
/*     */   private final int smoothingAmount;
/*     */   
/*     */   private final ArrayBlockingQueue<long[]> inputPositions;
/*     */   private final AsyncToolPather pather;
/*     */   private final AtomicBoolean stopTask;
/*     */   private final AtomicBoolean stopTaskWhenInputEmpty;
/*     */   private final AtomicBoolean stoppedTask;
/*     */   private final GlobalCleaner.LeakChecker leakChecker;
/*     */   private boolean includeNonSolid = true;
/*  45 */   public boolean includeFluids = Tool.defaultIncludeFluids(); public static final int SMOOTH_DIVISIONS = 10; private static final double SMOOTH_DISTANCE = 0.1D;
/*     */   public static final class AsyncTask extends Record implements Runnable { private final ArrayBlockingQueue<long[]> in; private final AtomicBoolean stopTask; private final AtomicBoolean stopTaskWhenInputEmpty; private final AtomicBoolean stoppedTask; private final AsyncToolPather pather;
/*  47 */     public AsyncTask(ArrayBlockingQueue<long[]> in, AtomicBoolean stopTask, AtomicBoolean stopTaskWhenInputEmpty, AtomicBoolean stoppedTask, AsyncToolPather pather) { this.in = in; this.stopTask = stopTask; this.stopTaskWhenInputEmpty = stopTaskWhenInputEmpty; this.stoppedTask = stoppedTask; this.pather = pather; } public final String toString() { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> toString : (Lcom/moulberry/axiom/pather/async/AsyncToolPathProvider$AsyncTask;)Ljava/lang/String;
/*     */       //   6: areturn
/*     */       // Line number table:
/*     */       //   Java source line number -> byte code offset
/*     */       //   #47	-> 0
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*  47 */       //   0	7	0	this	Lcom/moulberry/axiom/pather/async/AsyncToolPathProvider$AsyncTask; } public ArrayBlockingQueue<long[]> in() { return this.in; } public final int hashCode() { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> hashCode : (Lcom/moulberry/axiom/pather/async/AsyncToolPathProvider$AsyncTask;)I
/*     */       //   6: ireturn
/*     */       // Line number table:
/*     */       //   Java source line number -> byte code offset
/*     */       //   #47	-> 0
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lcom/moulberry/axiom/pather/async/AsyncToolPathProvider$AsyncTask; } public final boolean equals(Object o) { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: aload_1
/*     */       //   2: <illegal opcode> equals : (Lcom/moulberry/axiom/pather/async/AsyncToolPathProvider$AsyncTask;Ljava/lang/Object;)Z
/*     */       //   7: ireturn
/*     */       // Line number table:
/*     */       //   Java source line number -> byte code offset
/*     */       //   #47	-> 0
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	8	0	this	Lcom/moulberry/axiom/pather/async/AsyncToolPathProvider$AsyncTask;
/*  47 */       //   0	8	1	o	Ljava/lang/Object; } public AtomicBoolean stopTask() { return this.stopTask; } public AtomicBoolean stopTaskWhenInputEmpty() { return this.stopTaskWhenInputEmpty; } public AtomicBoolean stoppedTask() { return this.stoppedTask; } public AsyncToolPather pather() { return this.pather; }
/*     */     
/*     */     public void run() {
/*     */       try {
/*  51 */         while (!this.stopTask.get()) {
/*  52 */           long[] firstPosition = this.in.poll(10L, TimeUnit.MILLISECONDS);
/*  53 */           if (firstPosition != null) {
/*  54 */             if (firstPosition.length != 1) throw new FaultyImplementationError(); 
/*  55 */             this.pather.acceptInitial(firstPosition[0]); break;
/*     */           } 
/*  57 */           if (this.stopTaskWhenInputEmpty.get()) {
/*     */             return;
/*     */           }
/*     */         } 
/*     */         
/*  62 */         while (!this.stopTask.get()) {
/*  63 */           long[] polled = this.in.poll(10L, TimeUnit.MILLISECONDS);
/*  64 */           if (polled != null) {
/*  65 */             this.pather.accept(polled); continue;
/*  66 */           }  if (this.stopTaskWhenInputEmpty.get()) {
/*     */             return;
/*     */           }
/*     */         } 
/*  70 */       } catch (Throwable t) {
/*  71 */         Axiom.LOGGER.error("Error inside AsyncToolPathProvider#AsyncTask", t);
/*     */       } finally {
/*  73 */         this.stopTask.set(true);
/*  74 */         this.stoppedTask.set(true);
/*  75 */         this.stopTaskWhenInputEmpty.set(true);
/*     */       } 
/*     */     } }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public AsyncToolPathProvider(@NotNull AsyncToolPather pather) {
/*  84 */     this.inputPositions = (ArrayBlockingQueue)new ArrayBlockingQueue<>(128);
/*  85 */     this.stopTask = new AtomicBoolean(false);
/*  86 */     this.stopTaskWhenInputEmpty = new AtomicBoolean(false);
/*  87 */     this.stoppedTask = new AtomicBoolean(false);
/*  88 */     this.smoothingAmount = (int)(Axiom.configuration.editor.toolStabilization * 10.0F);
/*  89 */     Tool.sharedPoolThreadExecutor.submit(new AsyncTask(this.inputPositions, this.stopTask, this.stopTaskWhenInputEmpty, this.stoppedTask, pather));
/*     */     
/*  91 */     this.pather = pather;
/*  92 */     this.leakChecker = GlobalCleaner.createLeakChecker(this, "AsyncToolPathProvider");
/*     */   }
/*     */   
/*     */   public AsyncToolPathProvider includeNonSolid(boolean includeNonSolid) {
/*  96 */     this.includeNonSolid = includeNonSolid;
/*  97 */     return this;
/*     */   }
/*     */   
/*     */   public void close() {
/* 101 */     this.stopTask.set(true);
/* 102 */     this.leakChecker.disarm();
/*     */   }
/*     */   
/*     */   public void finish() {
/* 106 */     if (this.stopTask.get()) {
/*     */       return;
/*     */     }
/*     */     
/* 110 */     class_746 class_746 = (class_310.method_1551()).field_1724;
/* 111 */     if (class_746 == null || class_746 != class_310.method_1551().method_1560())
/*     */       return; 
/* 113 */     if (!EditorUI.isActive())
/* 114 */       return;  if (EditorUI.isMovingCamera())
/*     */       return; 
/* 116 */     class_243 start = class_746.method_33571();
/*     */     
/* 118 */     update(false);
/*     */     
/* 120 */     if (this.smoothingAmount > 1) {
/* 121 */       LongArrayList positions = new LongArrayList();
/*     */       
/* 123 */       while (!this.lastPositionsForSmoothing.isEmpty()) {
/* 124 */         double sumX = 0.0D;
/* 125 */         double sumY = 0.0D;
/* 126 */         double sumZ = 0.0D;
/* 127 */         int count = 0;
/* 128 */         for (int j = 0; j < this.lastPositionsForSmoothing.size(); j += 3) {
/* 129 */           double targetX = this.lastPositionsForSmoothing.getDouble(j);
/* 130 */           double targetY = this.lastPositionsForSmoothing.getDouble(j + 1);
/* 131 */           double targetZ = this.lastPositionsForSmoothing.getDouble(j + 2);
/* 132 */           double deltaX = targetX - start.field_1352;
/* 133 */           double deltaY = targetY - start.field_1351;
/* 134 */           double deltaZ = targetZ - start.field_1350;
/*     */           
/* 136 */           class_243 normalizedLook = (new class_243(deltaX, deltaY, deltaZ)).method_1029();
/* 137 */           if (!normalizedLook.equals(class_243.field_1353)) {
/* 138 */             sumX += normalizedLook.field_1352;
/* 139 */             sumY += normalizedLook.field_1351;
/* 140 */             sumZ += normalizedLook.field_1350;
/* 141 */             count++;
/*     */           } 
/*     */         } 
/*     */         
/* 145 */         if (count == 0) {
/*     */           break;
/*     */         }
/*     */         
/* 149 */         Vector3d smoothedLook = new Vector3d(sumX / count, sumY / count, sumZ / count);
/* 150 */         RayCaster.RaycastResult raycastResult = RayCaster.raycast(class_746.method_37908(), new Vector3d(start.field_1352, start.field_1351, start.field_1350), smoothedLook, false, this.includeFluids, this.includeNonSolid);
/*     */ 
/*     */         
/* 153 */         if (raycastResult != null) {
/* 154 */           updateFromRaycastResult(raycastResult, (class_1297)class_746, positions);
/*     */         }
/*     */         
/* 157 */         this.lastPositionsForSmoothing.removeElements(0, 3);
/*     */       } 
/*     */       
/* 160 */       if (!positions.isEmpty()) {
/*     */         try {
/* 162 */           this.inputPositions.put(positions.toLongArray());
/* 163 */         } catch (InterruptedException e) {
/* 164 */           throw new RuntimeException(e);
/*     */         } 
/*     */       }
/*     */     } 
/*     */     
/* 169 */     this.stopTaskWhenInputEmpty.set(true);
/*     */     
/* 171 */     long waitingSince = System.currentTimeMillis();
/* 172 */     while (!this.stoppedTask.get()) {
/* 173 */       LockSupport.parkNanos("waiting for tool async path to finish task", 100000L);
/*     */       
/* 175 */       long now = System.currentTimeMillis();
/* 176 */       if (now < waitingSince || now > waitingSince + 5000L) {
/*     */         break;
/*     */       }
/*     */     } 
/*     */     
/* 181 */     this.leakChecker.disarm();
/*     */     
/* 183 */     this.pather.update();
/*     */   }
/*     */   
/*     */   public void update() {
/* 187 */     update(true);
/*     */   }
/*     */   
/*     */   public void update(boolean callUpdate) {
/* 191 */     if (this.stopTask.get()) {
/*     */       return;
/*     */     }
/*     */     
/* 195 */     if (callUpdate) {
/* 196 */       this.pather.update();
/*     */     }
/*     */     
/* 199 */     class_746 class_746 = (class_310.method_1551()).field_1724;
/* 200 */     if (class_746 == null || class_746 != class_310.method_1551().method_1560())
/*     */       return; 
/* 202 */     if (!EditorUI.isActive())
/* 203 */       return;  if (EditorUI.isMovingCamera())
/* 204 */       return;  class_243 currentLookDirection = EditorUI.getMouseLookVector();
/* 205 */     if (currentLookDirection == null) {
/*     */       return;
/*     */     }
/*     */     
/* 209 */     class_243 start = class_746.method_33571();
/*     */     
/* 211 */     if (this.lastLookDirection == null || this.lastPosition == null) {
/* 212 */       RayCaster.RaycastResult raycastResult = RayCaster.raycast(class_746.method_37908(), start, currentLookDirection, false, this.includeFluids, this.includeNonSolid);
/*     */       
/* 214 */       if (raycastResult != null) {
/* 215 */         this.lastLookDirection = currentLookDirection;
/* 216 */         this.lastPosition = raycastResult.getPositionWithinBlock();
/*     */         
/*     */         try {
/* 219 */           this.inputPositions.put(new long[] { raycastResult.blockPos().method_10063() });
/* 220 */           if (this.smoothingAmount > 1) {
/* 221 */             this.lastPositionsForSmoothing.add((raycastResult.getLocation()).field_1352);
/* 222 */             this.lastPositionsForSmoothing.add((raycastResult.getLocation()).field_1351);
/* 223 */             this.lastPositionsForSmoothing.add((raycastResult.getLocation()).field_1350);
/*     */           } 
/* 225 */         } catch (InterruptedException e) {
/* 226 */           throw new RuntimeException(e);
/*     */         } 
/*     */       } 
/*     */     } else {
/* 230 */       List<class_241> mousePositions = EditorUI.imguiGlfw.getCapturedInterframeMousePositions();
/*     */       
/* 232 */       LongArrayList positions = new LongArrayList();
/*     */       
/* 234 */       for (class_241 mousePosition : mousePositions) {
/* 235 */         class_243 lookDirection = EditorUI.getMouseLookVector(mousePosition.field_1343, mousePosition.field_1342);
/* 236 */         if (lookDirection == null)
/*     */           continue; 
/* 238 */         double dot = this.lastLookDirection.method_1026(lookDirection);
/* 239 */         double angleChange = Math.toDegrees(Math.acos(dot));
/*     */         
/* 241 */         int steps = 1;
/* 242 */         if (angleChange > 1.0D) steps = (int)Math.ceil(angleChange);
/*     */         
/* 244 */         for (int i = 1; i <= steps; i++) {
/* 245 */           float f = i / steps;
/* 246 */           class_243 look = this.lastLookDirection.method_35590(lookDirection, f);
/*     */           
/* 248 */           RayCaster.RaycastResult raycastResult = RayCaster.raycast(class_746.method_37908(), start, look, false, this.includeFluids, this.includeNonSolid);
/*     */           
/* 250 */           if (raycastResult != null)
/*     */           {
/*     */ 
/*     */             
/* 254 */             if (this.smoothingAmount <= 1) {
/* 255 */               updateFromRaycastResult(raycastResult, (class_1297)class_746, positions);
/*     */             } else {
/* 257 */               class_243 target = raycastResult.getLocation();
/*     */               
/* 259 */               for (int c = 0; c < this.smoothingAmount; c++) {
/* 260 */                 int size = this.lastPositionsForSmoothing.size();
/* 261 */                 double lastX = this.lastPositionsForSmoothing.getDouble(size - 3);
/* 262 */                 double lastY = this.lastPositionsForSmoothing.getDouble(size - 2);
/* 263 */                 double lastZ = this.lastPositionsForSmoothing.getDouble(size - 1);
/* 264 */                 double dx = target.field_1352 - lastX;
/* 265 */                 double dy = target.field_1351 - lastY;
/* 266 */                 double dz = target.field_1350 - lastZ;
/* 267 */                 double distance = Math.sqrt(dx * dx + dy * dy + dz * dz);
/*     */                 
/* 269 */                 if (distance < 0.1D) {
/*     */                   break;
/*     */                 }
/*     */                 
/* 273 */                 double newX = lastX + dx * 0.1D / distance;
/* 274 */                 double newY = lastY + dy * 0.1D / distance;
/* 275 */                 double newZ = lastZ + dz * 0.1D / distance;
/*     */                 
/* 277 */                 this.lastPositionsForSmoothing.add(newX);
/* 278 */                 this.lastPositionsForSmoothing.add(newY);
/* 279 */                 this.lastPositionsForSmoothing.add(newZ);
/*     */                 
/* 281 */                 if (this.lastPositionsForSmoothing.size() > this.smoothingAmount * 3) {
/* 282 */                   this.lastPositionsForSmoothing.removeElements(0, 3);
/*     */                 }
/*     */                 
/* 285 */                 if (this.lastPositionsForSmoothing.size() >= this.smoothingAmount * 3) {
/* 286 */                   double sumX = 0.0D;
/* 287 */                   double sumY = 0.0D;
/* 288 */                   double sumZ = 0.0D;
/* 289 */                   int count = 0;
/* 290 */                   for (int j = 0; j < this.lastPositionsForSmoothing.size(); j += 3) {
/* 291 */                     double targetX = this.lastPositionsForSmoothing.getDouble(j);
/* 292 */                     double targetY = this.lastPositionsForSmoothing.getDouble(j + 1);
/* 293 */                     double targetZ = this.lastPositionsForSmoothing.getDouble(j + 2);
/* 294 */                     double deltaX = targetX - start.field_1352;
/* 295 */                     double deltaY = targetY - start.field_1351;
/* 296 */                     double deltaZ = targetZ - start.field_1350;
/*     */                     
/* 298 */                     class_243 normalizedLook = (new class_243(deltaX, deltaY, deltaZ)).method_1029();
/* 299 */                     if (!normalizedLook.equals(class_243.field_1353)) {
/* 300 */                       sumX += normalizedLook.field_1352;
/* 301 */                       sumY += normalizedLook.field_1351;
/* 302 */                       sumZ += normalizedLook.field_1350;
/* 303 */                       count++;
/*     */                     } 
/*     */                   } 
/*     */                   
/* 307 */                   if (count != 0) {
/*     */ 
/*     */ 
/*     */                     
/* 311 */                     Vector3d smoothedLook = new Vector3d(sumX / count, sumY / count, sumZ / count);
/* 312 */                     raycastResult = RayCaster.raycast(class_746.method_37908(), new Vector3d(start.field_1352, start.field_1351, start.field_1350), smoothedLook, false, this.includeFluids, this.includeNonSolid);
/*     */                     
/* 314 */                     if (raycastResult != null)
/* 315 */                       updateFromRaycastResult(raycastResult, (class_1297)class_746, positions); 
/*     */                   } 
/*     */                 } 
/*     */               } 
/*     */             } 
/*     */           }
/*     */         } 
/* 322 */         this.lastLookDirection = lookDirection;
/*     */       } 
/*     */       
/* 325 */       if (!positions.isEmpty()) {
/*     */         try {
/* 327 */           this.inputPositions.put(positions.toLongArray());
/* 328 */         } catch (InterruptedException e) {
/* 329 */           throw new RuntimeException(e);
/*     */         } 
/*     */       }
/*     */     } 
/*     */   }
/*     */   
/*     */   private void updateFromRaycastResult(RayCaster.RaycastResult raycastResult, class_1297 entity, LongArrayList positions) {
/* 336 */     class_243 withinBlock = raycastResult.getPositionWithinBlock();
/* 337 */     ToolPatherPoint.smartDDASkipFrom(entity.method_37908(), this.lastPosition, withinBlock, this.includeNonSolid, (x, y, z) -> positions.add(class_2338.method_10064(x, y, z)));
/*     */ 
/*     */     
/* 340 */     this.lastPosition = withinBlock;
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\pather\async\AsyncToolPathProvider.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */