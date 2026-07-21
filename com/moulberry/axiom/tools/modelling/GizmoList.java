/*     */ package com.moulberry.axiom.tools.modelling;
/*     */ 
/*     */ import com.moulberry.axiom.editor.EditorUI;
/*     */ import com.moulberry.axiom.gizmo.ExtrudedGizmo;
/*     */ import com.moulberry.axiom.gizmo.Gizmo;
/*     */ import com.moulberry.axiom.tools.Tool;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ import net.minecraft.class_2338;
/*     */ import net.minecraft.class_2382;
/*     */ import net.minecraft.class_243;
/*     */ import net.minecraft.class_310;
/*     */ import net.minecraft.class_4184;
/*     */ import net.minecraft.class_4587;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class GizmoList
/*     */ {
/*  22 */   private final List<Gizmo> gizmos = new ArrayList<>(); public static final class GizmoListHistoryEntry extends Record {
/*     */     private final GizmoList.GizmoListHistoryAction undo; private final GizmoList.GizmoListHistoryAction redo; public final String toString() {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> toString : (Lcom/moulberry/axiom/tools/modelling/GizmoList$GizmoListHistoryEntry;)Ljava/lang/String;
/*     */       //   6: areturn
/*     */       // Line number table:
/*     */       //   Java source line number -> byte code offset
/*     */       //   #28	-> 0
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lcom/moulberry/axiom/tools/modelling/GizmoList$GizmoListHistoryEntry;
/*     */     } public final int hashCode() {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> hashCode : (Lcom/moulberry/axiom/tools/modelling/GizmoList$GizmoListHistoryEntry;)I
/*     */       //   6: ireturn
/*     */       // Line number table:
/*     */       //   Java source line number -> byte code offset
/*     */       //   #28	-> 0
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lcom/moulberry/axiom/tools/modelling/GizmoList$GizmoListHistoryEntry;
/*     */     }
/*  28 */     public GizmoListHistoryEntry(GizmoList.GizmoListHistoryAction undo, GizmoList.GizmoListHistoryAction redo) { this.undo = undo; this.redo = redo; } public final boolean equals(Object o) { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: aload_1
/*     */       //   2: <illegal opcode> equals : (Lcom/moulberry/axiom/tools/modelling/GizmoList$GizmoListHistoryEntry;Ljava/lang/Object;)Z
/*     */       //   7: ireturn
/*     */       // Line number table:
/*     */       //   Java source line number -> byte code offset
/*     */       //   #28	-> 0
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	8	0	this	Lcom/moulberry/axiom/tools/modelling/GizmoList$GizmoListHistoryEntry;
/*  28 */       //   0	8	1	o	Ljava/lang/Object; } public GizmoList.GizmoListHistoryAction undo() { return this.undo; } public GizmoList.GizmoListHistoryAction redo() { return this.redo; }
/*     */      }
/*  30 */   private List<GizmoListHistoryEntry> history = new ArrayList<>();
/*  31 */   private int historyPosition = 0;
/*     */   
/*     */   private boolean renderGizmos = false;
/*     */   private boolean hasGrabbedGizmo = false;
/*     */   private boolean isCtrlDown = false;
/*  36 */   private int activeGizmo = -1;
/*     */   
/*     */   private boolean pendingDeselect = false;
/*     */   
/*     */   private void pushHistory(GizmoListHistoryEntry entry, boolean apply) {
/*  41 */     while (this.history.size() > this.historyPosition) {
/*  42 */       this.history.remove(this.history.size() - 1);
/*     */     }
/*     */     
/*  45 */     if (apply) {
/*  46 */       entry.redo.apply(this);
/*     */     }
/*     */ 
/*     */     
/*  50 */     if (!this.history.isEmpty()) { GizmoListHistoryAction gizmoListHistoryAction = entry.undo; if (gizmoListHistoryAction instanceof MoveGizmo) { MoveGizmo backMoveGizmo = (MoveGizmo)gizmoListHistoryAction;
/*  51 */         GizmoListHistoryEntry last = this.history.get(this.history.size() - 1);
/*  52 */         GizmoListHistoryAction gizmoListHistoryAction1 = last.redo; if (gizmoListHistoryAction1 instanceof MoveGizmo) { MoveGizmo forwardsMoveGizmo = (MoveGizmo)gizmoListHistoryAction1;
/*  53 */           if (backMoveGizmo.index == forwardsMoveGizmo.index) {
/*  54 */             this.history.remove(this.history.size() - 1);
/*  55 */             entry = new GizmoListHistoryEntry(last.undo, entry.redo);
/*     */           }  }
/*     */          }
/*     */        }
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*  63 */     this.history.add(entry);
/*  64 */     this.historyPosition = this.history.size();
/*     */   }
/*     */   
/*     */   public List<Gizmo> getGizmos() {
/*  68 */     return this.gizmos;
/*     */   }
/*     */   
/*     */   @Nullable
/*     */   public ExtrudedGizmo extrude() {
/*  73 */     if (this.activeGizmo >= 0) {
/*  74 */       Gizmo gizmo = this.gizmos.get(this.activeGizmo);
/*  75 */       return new ExtrudedGizmo((class_310.method_1551()).field_1724, gizmo);
/*     */     } 
/*  77 */     return null;
/*     */   }
/*     */   
/*     */   public void finishExtrude(ExtrudedGizmo extrudedGizmo, class_243 lookDirection) {
/*  81 */     if (lookDirection != null) {
/*  82 */       int addIndex = this.gizmos.size();
/*     */       
/*  84 */       for (int i = 0; i < this.gizmos.size(); i++) {
/*  85 */         Gizmo gizmo = this.gizmos.get(i);
/*  86 */         if (gizmo == extrudedGizmo.extrudeGizmoFrom) {
/*  87 */           addIndex = i + 1;
/*     */         }
/*     */       } 
/*     */       
/*  91 */       class_2338 pos = extrudedGizmo.getBlockPos(lookDirection);
/*  92 */       if (pos != null) {
/*  93 */         pushHistory(new GizmoListHistoryEntry(new RemoveGizmo(addIndex), new AddGizmo(addIndex, 
/*     */                 
/*  95 */                 class_243.method_24953((class_2382)pos))), true);
/*     */       }
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean handleScroll(int xScroll, int yScroll) {
/* 102 */     for (int i = 0; i < this.gizmos.size(); i++) {
/* 103 */       Gizmo gizmo = this.gizmos.get(i);
/*     */       
/* 105 */       if (gizmo.isCenterGrabbed()) {
/* 106 */         class_243 look = Tool.getLookDirection();
/*     */         
/* 108 */         class_243 oldTarget = gizmo.getTargetVec();
/* 109 */         gizmo.handleScroll(xScroll, yScroll, EditorUI.isCtrlOrCmdDown(), look);
/* 110 */         class_243 newTarget = gizmo.getTargetVec();
/*     */         
/* 112 */         if (!oldTarget.equals(newTarget)) {
/* 113 */           pushHistory(new GizmoListHistoryEntry(new MoveGizmo(i, oldTarget), new MoveGizmo(i, newTarget)), false);
/*     */         }
/*     */ 
/*     */ 
/*     */ 
/*     */         
/* 119 */         return true;
/*     */       } 
/*     */     } 
/* 122 */     return false;
/*     */   }
/*     */   
/*     */   public boolean hasActiveGizmo() {
/* 126 */     return (this.activeGizmo >= 0);
/*     */   }
/*     */   
/*     */   public int getActiveGizmoIndex() {
/* 130 */     return this.activeGizmo;
/*     */   }
/*     */   
/*     */   public boolean hasGrabbedGizmo() {
/* 134 */     return this.hasGrabbedGizmo;
/*     */   }
/*     */   
/*     */   public boolean isEmpty() {
/* 138 */     return this.gizmos.isEmpty();
/*     */   }
/*     */   
/*     */   public void deselectActiveGizmo() {
/* 142 */     setActiveGizmo(-1);
/*     */   }
/*     */   
/*     */   public boolean undo() {
/* 146 */     if (this.historyPosition == 0) {
/* 147 */       return false;
/*     */     }
/*     */     
/* 150 */     this.historyPosition--;
/* 151 */     ((GizmoListHistoryEntry)this.history.get(this.historyPosition)).undo.apply(this);
/* 152 */     return true;
/*     */   }
/*     */   
/*     */   public boolean redo() {
/* 156 */     if (this.historyPosition == this.history.size()) {
/* 157 */       return false;
/*     */     }
/*     */     
/* 160 */     ((GizmoListHistoryEntry)this.history.get(this.historyPosition)).redo.apply(this);
/* 161 */     this.historyPosition++;
/* 162 */     return true;
/*     */   }
/*     */   
/*     */   public void delete() {
/* 166 */     if (this.activeGizmo >= 0) {
/* 167 */       Gizmo gizmo = this.gizmos.get(this.activeGizmo);
/* 168 */       pushHistory(new GizmoListHistoryEntry(new AddGizmo(this.activeGizmo, gizmo
/* 169 */               .getTargetVec()), new RemoveGizmo(this.activeGizmo)), true);
/*     */     }
/*     */     else {
/*     */       
/* 173 */       clear();
/*     */     } 
/*     */   }
/*     */   
/*     */   public void clear() {
/* 178 */     if (!this.gizmos.isEmpty()) {
/* 179 */       List<class_243> positions = new ArrayList<>();
/* 180 */       for (Gizmo gizmo : this.gizmos) {
/* 181 */         positions.add(gizmo.getTargetVec());
/*     */       }
/* 183 */       pushHistory(new GizmoListHistoryEntry(new SetGizmos(positions), new ClearGizmos()), true);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setActiveGizmo(int index) {
/* 191 */     this.pendingDeselect = false;
/*     */     
/* 193 */     if (this.activeGizmo >= 0 && this.activeGizmo < this.gizmos.size()) {
/* 194 */       ((Gizmo)this.gizmos.get(this.activeGizmo)).enableAxes = false;
/*     */     }
/*     */     
/* 197 */     if (index >= 0 && index < this.gizmos.size()) {
/* 198 */       ((Gizmo)this.gizmos.get(index)).enableAxes = true;
/* 199 */       this.activeGizmo = index;
/*     */     } else {
/* 201 */       this.activeGizmo = -1;
/*     */     } 
/*     */   }
/*     */   
/*     */   public void addGizmo(class_243 position) {
/*     */     int addIndex;
/* 207 */     if (this.activeGizmo >= 0) {
/* 208 */       addIndex = this.activeGizmo + 1;
/*     */     } else {
/* 210 */       addIndex = this.gizmos.size();
/*     */     } 
/*     */     
/* 213 */     pushHistory(new GizmoListHistoryEntry(new RemoveGizmo(addIndex), new AddGizmo(addIndex, position)), true);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean leftClick() {
/* 221 */     if (this.activeGizmo >= 0) {
/* 222 */       Gizmo gizmo = this.gizmos.get(this.activeGizmo);
/* 223 */       if (gizmo.leftClick()) {
/* 224 */         return true;
/*     */       }
/*     */     } 
/*     */ 
/*     */     
/* 229 */     for (int i = 0; i < this.gizmos.size(); i++) {
/* 230 */       if (i != this.activeGizmo) {
/* 231 */         Gizmo gizmo = this.gizmos.get(i);
/* 232 */         if (gizmo.leftClick()) {
/* 233 */           setActiveGizmo(i);
/* 234 */           return true;
/*     */         } 
/*     */       } 
/*     */     } 
/*     */ 
/*     */     
/* 240 */     this.pendingDeselect = true;
/* 241 */     return false;
/*     */   }
/*     */   
/*     */   public boolean updateGizmos(class_4184 camera, long time) {
/* 245 */     if (this.pendingDeselect) {
/* 246 */       this.pendingDeselect = false;
/* 247 */       setActiveGizmo(-1);
/*     */     } 
/*     */     
/* 250 */     class_243 lookDirection = Tool.getLookDirection();
/* 251 */     boolean isLeftDown = Tool.isMouseDown(0);
/* 252 */     this.isCtrlDown = EditorUI.isCtrlOrCmdDown();
/* 253 */     boolean showGizmo = (!EditorUI.isActive() || !this.isCtrlDown);
/* 254 */     this.renderGizmos = showGizmo;
/*     */     
/* 256 */     boolean positionChanged = false;
/* 257 */     this.hasGrabbedGizmo = false;
/*     */     
/* 259 */     for (int i = 0; i < this.gizmos.size(); i++) {
/* 260 */       Gizmo gizmo = this.gizmos.get(i);
/*     */       
/* 262 */       class_243 before = gizmo.getTargetVec();
/*     */       
/* 264 */       gizmo.update(time, lookDirection, isLeftDown, this.isCtrlDown, showGizmo);
/*     */       
/* 266 */       gizmo.setAxisDirections(((camera.method_19326()).field_1352 > gizmo.getTargetPosition().method_10263()), 
/* 267 */           ((camera.method_19326()).field_1351 > gizmo.getTargetPosition().method_10264()), 
/* 268 */           ((camera.method_19326()).field_1350 > gizmo.getTargetPosition().method_10260()));
/*     */       
/* 270 */       if (gizmo.isGrabbed()) {
/* 271 */         this.renderGizmos = true;
/* 272 */         this.hasGrabbedGizmo = true;
/*     */       } 
/*     */       
/* 275 */       class_243 after = gizmo.getTargetVec();
/*     */       
/* 277 */       if (!before.equals(after)) {
/* 278 */         positionChanged = true;
/* 279 */         pushHistory(new GizmoListHistoryEntry(new MoveGizmo(i, before), new MoveGizmo(i, after)), false);
/*     */       } 
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 286 */     return positionChanged;
/*     */   }
/*     */   
/*     */   public void renderGizmos(class_4587 matrices, class_4184 camera) {
/* 290 */     if (!this.renderGizmos) {
/*     */       return;
/*     */     }
/*     */     
/* 294 */     for (Gizmo gizmo : this.gizmos)
/* 295 */       gizmo.render(matrices, camera, this.isCtrlDown); 
/*     */   }
/*     */   
/*     */   public static final class MoveGizmo extends Record implements GizmoListHistoryAction { private final int index;
/*     */     private final class_243 newPosition;
/*     */     
/* 301 */     public MoveGizmo(int index, class_243 newPosition) { this.index = index; this.newPosition = newPosition; } public final String toString() { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> toString : (Lcom/moulberry/axiom/tools/modelling/GizmoList$MoveGizmo;)Ljava/lang/String;
/*     */       //   6: areturn
/*     */       // Line number table:
/*     */       //   Java source line number -> byte code offset
/*     */       //   #301	-> 0
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lcom/moulberry/axiom/tools/modelling/GizmoList$MoveGizmo; } public final int hashCode() { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> hashCode : (Lcom/moulberry/axiom/tools/modelling/GizmoList$MoveGizmo;)I
/*     */       //   6: ireturn
/*     */       // Line number table:
/*     */       //   Java source line number -> byte code offset
/*     */       //   #301	-> 0
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lcom/moulberry/axiom/tools/modelling/GizmoList$MoveGizmo; } public final boolean equals(Object o) { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: aload_1
/*     */       //   2: <illegal opcode> equals : (Lcom/moulberry/axiom/tools/modelling/GizmoList$MoveGizmo;Ljava/lang/Object;)Z
/*     */       //   7: ireturn
/*     */       // Line number table:
/*     */       //   Java source line number -> byte code offset
/*     */       //   #301	-> 0
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	8	0	this	Lcom/moulberry/axiom/tools/modelling/GizmoList$MoveGizmo;
/* 301 */       //   0	8	1	o	Ljava/lang/Object; } public int index() { return this.index; } public class_243 newPosition() { return this.newPosition; }
/*     */     
/*     */     public void apply(GizmoList gizmoList) {
/* 304 */       ((Gizmo)gizmoList.gizmos.get(this.index)).moveToVecInstantly(this.newPosition);
/*     */     } }
/*     */   public static final class AddGizmo extends Record implements GizmoListHistoryAction { private final int index; private final class_243 position;
/*     */     
/* 308 */     public AddGizmo(int index, class_243 position) { this.index = index; this.position = position; } public final String toString() { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> toString : (Lcom/moulberry/axiom/tools/modelling/GizmoList$AddGizmo;)Ljava/lang/String;
/*     */       //   6: areturn
/*     */       // Line number table:
/*     */       //   Java source line number -> byte code offset
/*     */       //   #308	-> 0
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lcom/moulberry/axiom/tools/modelling/GizmoList$AddGizmo; } public final int hashCode() { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> hashCode : (Lcom/moulberry/axiom/tools/modelling/GizmoList$AddGizmo;)I
/*     */       //   6: ireturn
/*     */       // Line number table:
/*     */       //   Java source line number -> byte code offset
/*     */       //   #308	-> 0
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lcom/moulberry/axiom/tools/modelling/GizmoList$AddGizmo; } public final boolean equals(Object o) { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: aload_1
/*     */       //   2: <illegal opcode> equals : (Lcom/moulberry/axiom/tools/modelling/GizmoList$AddGizmo;Ljava/lang/Object;)Z
/*     */       //   7: ireturn
/*     */       // Line number table:
/*     */       //   Java source line number -> byte code offset
/*     */       //   #308	-> 0
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	8	0	this	Lcom/moulberry/axiom/tools/modelling/GizmoList$AddGizmo;
/* 308 */       //   0	8	1	o	Ljava/lang/Object; } public int index() { return this.index; } public class_243 position() { return this.position; }
/*     */     
/*     */     public void apply(GizmoList gizmoList) {
/* 311 */       Gizmo gizmo = new Gizmo(this.position);
/* 312 */       gizmo.enableAxes = false;
/* 313 */       gizmoList.gizmos.add(this.index, gizmo);
/*     */       
/* 315 */       gizmoList.setActiveGizmo(this.index);
/*     */     } }
/*     */   public static final class RemoveGizmo extends Record implements GizmoListHistoryAction { private final int index;
/*     */     
/* 319 */     public RemoveGizmo(int index) { this.index = index; } public final String toString() { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> toString : (Lcom/moulberry/axiom/tools/modelling/GizmoList$RemoveGizmo;)Ljava/lang/String;
/*     */       //   6: areturn
/*     */       // Line number table:
/*     */       //   Java source line number -> byte code offset
/*     */       //   #319	-> 0
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lcom/moulberry/axiom/tools/modelling/GizmoList$RemoveGizmo; } public final int hashCode() { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> hashCode : (Lcom/moulberry/axiom/tools/modelling/GizmoList$RemoveGizmo;)I
/*     */       //   6: ireturn
/*     */       // Line number table:
/*     */       //   Java source line number -> byte code offset
/*     */       //   #319	-> 0
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lcom/moulberry/axiom/tools/modelling/GizmoList$RemoveGizmo; } public final boolean equals(Object o) { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: aload_1
/*     */       //   2: <illegal opcode> equals : (Lcom/moulberry/axiom/tools/modelling/GizmoList$RemoveGizmo;Ljava/lang/Object;)Z
/*     */       //   7: ireturn
/*     */       // Line number table:
/*     */       //   Java source line number -> byte code offset
/*     */       //   #319	-> 0
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	8	0	this	Lcom/moulberry/axiom/tools/modelling/GizmoList$RemoveGizmo;
/* 319 */       //   0	8	1	o	Ljava/lang/Object; } public int index() { return this.index; }
/*     */     
/*     */     public void apply(GizmoList gizmoList) {
/* 322 */       gizmoList.gizmos.remove(this.index);
/*     */       
/* 324 */       if (gizmoList.activeGizmo >= 0)
/* 325 */         if (gizmoList.activeGizmo == this.index) {
/* 326 */           gizmoList.setActiveGizmo(-1);
/* 327 */         } else if (gizmoList.activeGizmo > this.index) {
/* 328 */           gizmoList.setActiveGizmo(gizmoList.activeGizmo - 1);
/*     */         }  
/*     */     } }
/*     */   
/*     */   public static final class SetGizmos extends Record implements GizmoListHistoryAction { private final List<class_243> positions;
/*     */     
/* 334 */     public SetGizmos(List<class_243> positions) { this.positions = positions; } public final String toString() { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> toString : (Lcom/moulberry/axiom/tools/modelling/GizmoList$SetGizmos;)Ljava/lang/String;
/*     */       //   6: areturn
/*     */       // Line number table:
/*     */       //   Java source line number -> byte code offset
/*     */       //   #334	-> 0
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lcom/moulberry/axiom/tools/modelling/GizmoList$SetGizmos; } public final int hashCode() { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> hashCode : (Lcom/moulberry/axiom/tools/modelling/GizmoList$SetGizmos;)I
/*     */       //   6: ireturn
/*     */       // Line number table:
/*     */       //   Java source line number -> byte code offset
/*     */       //   #334	-> 0
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lcom/moulberry/axiom/tools/modelling/GizmoList$SetGizmos; } public final boolean equals(Object o) { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: aload_1
/*     */       //   2: <illegal opcode> equals : (Lcom/moulberry/axiom/tools/modelling/GizmoList$SetGizmos;Ljava/lang/Object;)Z
/*     */       //   7: ireturn
/*     */       // Line number table:
/*     */       //   Java source line number -> byte code offset
/*     */       //   #334	-> 0
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	8	0	this	Lcom/moulberry/axiom/tools/modelling/GizmoList$SetGizmos;
/* 334 */       //   0	8	1	o	Ljava/lang/Object; } public List<class_243> positions() { return this.positions; }
/*     */ 
/*     */     
/* 337 */     public void apply(GizmoList gizmoList) { gizmoList.setActiveGizmo(-1);
/* 338 */       gizmoList.gizmos.clear();
/* 339 */       for (class_243 position : this.positions) {
/* 340 */         Gizmo gizmo = new Gizmo(position);
/* 341 */         gizmo.enableAxes = false;
/* 342 */         gizmoList.gizmos.add(gizmo);
/*     */       }  } } public static final class ClearGizmos extends Record implements GizmoListHistoryAction { public final boolean equals(Object o) {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: aload_1
/*     */       //   2: <illegal opcode> equals : (Lcom/moulberry/axiom/tools/modelling/GizmoList$ClearGizmos;Ljava/lang/Object;)Z
/*     */       //   7: ireturn
/*     */       // Line number table:
/*     */       //   Java source line number -> byte code offset
/*     */       //   #347	-> 0
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	8	0	this	Lcom/moulberry/axiom/tools/modelling/GizmoList$ClearGizmos;
/*     */       //   0	8	1	o	Ljava/lang/Object;
/*     */     } public final int hashCode() {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> hashCode : (Lcom/moulberry/axiom/tools/modelling/GizmoList$ClearGizmos;)I
/*     */       //   6: ireturn
/*     */       // Line number table:
/*     */       //   Java source line number -> byte code offset
/*     */       //   #347	-> 0
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lcom/moulberry/axiom/tools/modelling/GizmoList$ClearGizmos;
/*     */     } public final String toString() {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> toString : (Lcom/moulberry/axiom/tools/modelling/GizmoList$ClearGizmos;)Ljava/lang/String;
/*     */       //   6: areturn
/*     */       // Line number table:
/*     */       //   Java source line number -> byte code offset
/*     */       //   #347	-> 0
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lcom/moulberry/axiom/tools/modelling/GizmoList$ClearGizmos;
/*     */     } public void apply(GizmoList gizmoList) {
/* 350 */       gizmoList.setActiveGizmo(-1);
/* 351 */       gizmoList.gizmos.clear();
/*     */     } }
/*     */ 
/*     */   
/*     */   public static interface GizmoListHistoryAction {
/*     */     void apply(GizmoList param1GizmoList);
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\tools\modelling\GizmoList.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */