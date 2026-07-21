/*      */ package com.moulberry.axiom.clipboard;
/*      */ 
/*      */ import com.moulberry.axiom.Axiom;
/*      */ import com.moulberry.axiom.ServerConfig;
/*      */ import com.moulberry.axiom.collections.PositionSet;
/*      */ import com.moulberry.axiom.core_rendering.AxiomRenderPipeline;
/*      */ import com.moulberry.axiom.core_rendering.AxiomRenderPipelines;
/*      */ import com.moulberry.axiom.core_rendering.AxiomRenderer;
/*      */ import com.moulberry.axiom.i18n.AxiomI18n;
/*      */ import com.moulberry.axiom.render.EffectRenderer;
/*      */ import com.moulberry.axiom.render.Shapes;
/*      */ import com.moulberry.axiom.render.VertexConsumerProvider;
/*      */ import com.moulberry.axiom.render.regions.ChunkedBlockRegion;
/*      */ import com.moulberry.axiom.render.regions.ChunkedBooleanRegion;
/*      */ import com.moulberry.axiom.utils.IntWrapper;
/*      */ import com.moulberry.axiom.utils.RenderHelper;
/*      */ import com.moulberry.axiom.world_modification.BlockBuffer;
/*      */ import com.moulberry.axiom.world_modification.ClientBlockEntitySerializer;
/*      */ import com.moulberry.axiom.world_modification.CompressedBlockEntity;
/*      */ import com.moulberry.axiom.world_modification.Dispatcher;
/*      */ import com.moulberry.axiom.world_modification.HistoryEntry;
/*      */ import com.moulberry.axiomclientapi.funcinterfaces.TriIntConsumer;
/*      */ import it.unimi.dsi.fastutil.longs.Long2ObjectMap;
/*      */ import it.unimi.dsi.fastutil.longs.Long2ObjectOpenHashMap;
/*      */ import it.unimi.dsi.fastutil.longs.LongOpenHashSet;
/*      */ import it.unimi.dsi.fastutil.longs.LongSet;
/*      */ import java.io.ByteArrayOutputStream;
/*      */ import java.text.NumberFormat;
/*      */ import java.util.concurrent.CompletableFuture;
/*      */ import java.util.function.UnaryOperator;
/*      */ import net.minecraft.class_2246;
/*      */ import net.minecraft.class_2338;
/*      */ import net.minecraft.class_2487;
/*      */ import net.minecraft.class_2586;
/*      */ import net.minecraft.class_2680;
/*      */ import net.minecraft.class_276;
/*      */ import net.minecraft.class_2806;
/*      */ import net.minecraft.class_2818;
/*      */ import net.minecraft.class_2826;
/*      */ import net.minecraft.class_2841;
/*      */ import net.minecraft.class_287;
/*      */ import net.minecraft.class_290;
/*      */ import net.minecraft.class_293;
/*      */ import net.minecraft.class_310;
/*      */ import net.minecraft.class_4184;
/*      */ import net.minecraft.class_4587;
/*      */ import net.minecraft.class_4588;
/*      */ import net.minecraft.class_638;
/*      */ import net.minecraft.class_7225;
/*      */ import org.joml.Matrix4f;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ public final class AABB
/*      */   extends Record
/*      */   implements SelectionBuffer
/*      */ {
/*      */   private final class_2338 min;
/*      */   private final class_2338 max;
/*      */   
/*      */   public final String toString() {
/*      */     // Byte code:
/*      */     //   0: aload_0
/*      */     //   1: <illegal opcode> toString : (Lcom/moulberry/axiom/clipboard/SelectionBuffer$AABB;)Ljava/lang/String;
/*      */     //   6: areturn
/*      */     // Line number table:
/*      */     //   Java source line number -> byte code offset
/*      */     //   #674	-> 0
/*      */     // Local variable table:
/*      */     //   start	length	slot	name	descriptor
/*      */     //   0	7	0	this	Lcom/moulberry/axiom/clipboard/SelectionBuffer$AABB;
/*      */   }
/*      */   
/*      */   public final int hashCode() {
/*      */     // Byte code:
/*      */     //   0: aload_0
/*      */     //   1: <illegal opcode> hashCode : (Lcom/moulberry/axiom/clipboard/SelectionBuffer$AABB;)I
/*      */     //   6: ireturn
/*      */     // Line number table:
/*      */     //   Java source line number -> byte code offset
/*      */     //   #674	-> 0
/*      */     // Local variable table:
/*      */     //   start	length	slot	name	descriptor
/*      */     //   0	7	0	this	Lcom/moulberry/axiom/clipboard/SelectionBuffer$AABB;
/*      */   }
/*      */   
/*      */   public final boolean equals(Object o) {
/*      */     // Byte code:
/*      */     //   0: aload_0
/*      */     //   1: aload_1
/*      */     //   2: <illegal opcode> equals : (Lcom/moulberry/axiom/clipboard/SelectionBuffer$AABB;Ljava/lang/Object;)Z
/*      */     //   7: ireturn
/*      */     // Line number table:
/*      */     //   Java source line number -> byte code offset
/*      */     //   #674	-> 0
/*      */     // Local variable table:
/*      */     //   start	length	slot	name	descriptor
/*      */     //   0	8	0	this	Lcom/moulberry/axiom/clipboard/SelectionBuffer$AABB;
/*      */     //   0	8	1	o	Ljava/lang/Object;
/*      */   }
/*      */   
/*      */   public AABB(class_2338 min, class_2338 max) {
/*  676 */     if (min.method_10263() > max.method_10263() || min.method_10264() > max.method_10264() || min.method_10260() > max.method_10260()) {
/*  677 */       int minX = Math.min(min.method_10263(), max.method_10263());
/*  678 */       int minY = Math.min(min.method_10264(), max.method_10264());
/*  679 */       int minZ = Math.min(min.method_10260(), max.method_10260());
/*  680 */       int maxX = Math.max(min.method_10263(), max.method_10263());
/*  681 */       int maxY = Math.max(min.method_10264(), max.method_10264());
/*  682 */       int maxZ = Math.max(min.method_10260(), max.method_10260());
/*  683 */       min = new class_2338(minX, minY, minZ);
/*  684 */       max = new class_2338(maxX, maxY, maxZ);
/*      */     } else {
/*  686 */       min = min.method_10062();
/*  687 */       max = max.method_10062();
/*      */     } 
/*      */     this.min = min;
/*      */     this.max = max;
/*      */   }
/*      */   public int size() {
/*  693 */     return (this.max.method_10263() - this.min.method_10263() + 1) * (this.max
/*  694 */       .method_10264() - this.min.method_10264() + 1) * (this.max
/*  695 */       .method_10260() - this.min.method_10260() + 1);
/*      */   }
/*      */ 
/*      */   
/*      */   public class_2338 center() {
/*  700 */     return new class_2338(
/*  701 */         Math.floorDiv(this.max.method_10263() + this.min.method_10263(), 2), 
/*  702 */         Math.floorDiv(this.max.method_10264() + this.min.method_10264(), 2), 
/*  703 */         Math.floorDiv(this.max.method_10260() + this.min.method_10260(), 2));
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public class_2338 min() {
/*  709 */     return this.min;
/*      */   }
/*      */ 
/*      */   
/*      */   public class_2338 max() {
/*  714 */     return this.max;
/*      */   }
/*      */ 
/*      */   
/*      */   public SelectionHistoryElement createHistoryElement() {
/*  719 */     return new SelectionHistoryElement.AABB(this.min, this.max);
/*      */   }
/*      */ 
/*      */   
/*      */   public boolean contains(int x, int y, int z) {
/*  724 */     return (x >= this.min.method_10263() && x <= this.max.method_10263() && y >= this.min
/*  725 */       .method_10264() && y <= this.max.method_10264() && z >= this.min
/*  726 */       .method_10260() && z <= this.max.method_10260());
/*      */   }
/*      */ 
/*      */   
/*      */   public boolean isEmpty() {
/*  731 */     return false;
/*      */   }
/*      */ 
/*      */   
/*      */   public SelectionBuffer modify(UnaryOperator<ChunkedBooleanRegion> consumer, boolean history) {
/*  736 */     ChunkedBooleanRegion selectionRegion = new ChunkedBooleanRegion();
/*  737 */     SelectionBuffer.addAABBToBooleanRegion(selectionRegion, this.min, this.max);
/*  738 */     return (new SelectionBuffer.Set(selectionRegion)).modify(consumer, history);
/*      */   }
/*      */ 
/*      */   
/*      */   public SelectionBuffer addAABB(class_2338 min, class_2338 max, boolean history) {
/*  743 */     if (aabbCompletelyOverlapsAabb(this.min, this.max, min, max)) {
/*  744 */       return this;
/*      */     }
/*      */     
/*  747 */     if (aabbCompletelyOverlapsAabb(min, max, this.min, this.max)) {
/*  748 */       SelectionBuffer buffer = new AABB(min, max);
/*  749 */       if (history) buffer.pushActiveSelectionHistory(center(), size(), createHistoryElement()); 
/*  750 */       return buffer;
/*      */     } 
/*      */     
/*  753 */     if (min.method_10263() == this.min.method_10263() && max.method_10263() == this.max.method_10263()) {
/*  754 */       if (min.method_10264() == this.min.method_10264() && max.method_10264() == this.max.method_10264()) {
/*  755 */         if (areLineSegmentsContinuous(min.method_10260(), max.method_10260(), this.min.method_10260(), this.max.method_10260())) {
/*      */ 
/*      */           
/*  758 */           SelectionBuffer buffer = new AABB(new class_2338(min.method_10263(), min.method_10264(), Math.min(min.method_10260(), this.min.method_10260())), new class_2338(max.method_10263(), max.method_10264(), Math.max(max.method_10260(), this.max.method_10260())));
/*      */           
/*  760 */           if (history) buffer.pushActiveSelectionHistory(center(), size(), createHistoryElement()); 
/*  761 */           return buffer;
/*      */         } 
/*  763 */       } else if (min.method_10260() == this.min.method_10260() && max.method_10260() == this.max.method_10260() && 
/*  764 */         areLineSegmentsContinuous(min.method_10264(), max.method_10264(), this.min.method_10264(), this.max.method_10264())) {
/*      */ 
/*      */         
/*  767 */         SelectionBuffer buffer = new AABB(new class_2338(min.method_10263(), Math.min(min.method_10264(), this.min.method_10264()), min.method_10260()), new class_2338(max.method_10263(), Math.max(max.method_10264(), this.max.method_10264()), max.method_10260()));
/*      */         
/*  769 */         if (history) buffer.pushActiveSelectionHistory(center(), size(), createHistoryElement()); 
/*  770 */         return buffer;
/*      */       }
/*      */     
/*  773 */     } else if (min.method_10264() == this.min.method_10264() && max.method_10264() == this.max.method_10264() && min
/*  774 */       .method_10260() == this.min.method_10260() && max.method_10260() == this.max.method_10260() && 
/*  775 */       areLineSegmentsContinuous(min.method_10263(), max.method_10263(), this.min.method_10263(), this.max.method_10263())) {
/*      */ 
/*      */       
/*  778 */       SelectionBuffer buffer = new AABB(new class_2338(Math.min(min.method_10263(), this.min.method_10263()), min.method_10264(), min.method_10260()), new class_2338(Math.max(max.method_10263(), this.max.method_10263()), max.method_10264(), max.method_10260()));
/*      */       
/*  780 */       if (history) buffer.pushActiveSelectionHistory(center(), size(), createHistoryElement()); 
/*  781 */       return buffer;
/*      */     } 
/*      */ 
/*      */     
/*  785 */     ChunkedBooleanRegion selectionRegion = new ChunkedBooleanRegion();
/*  786 */     SelectionBuffer.addAABBToBooleanRegion(selectionRegion, this.min, this.max);
/*  787 */     return (new SelectionBuffer.Set(selectionRegion)).addAABB(min, max, history);
/*      */   }
/*      */ 
/*      */   
/*      */   public SelectionBuffer subtractAABB(class_2338 min, class_2338 max, boolean history) {
/*  792 */     if (!lineSegmentsIntersect(min.method_10263(), max.method_10263(), this.min.method_10263(), this.max.method_10263())) return this; 
/*  793 */     if (!lineSegmentsIntersect(min.method_10264(), max.method_10264(), this.min.method_10264(), this.max.method_10264())) return this; 
/*  794 */     if (!lineSegmentsIntersect(min.method_10260(), max.method_10260(), this.min.method_10260(), this.max.method_10260())) return this;
/*      */     
/*  796 */     boolean overlapsMinX = (min.method_10263() <= this.min.method_10263());
/*  797 */     boolean overlapsMaxX = (max.method_10263() >= this.max.method_10263());
/*  798 */     boolean completelyOverlapX = (overlapsMinX && overlapsMaxX);
/*  799 */     boolean overlapsMinY = (min.method_10264() <= this.min.method_10264());
/*  800 */     boolean overlapsMaxY = (max.method_10264() >= this.max.method_10264());
/*  801 */     boolean completelyOverlapY = (overlapsMinY && overlapsMaxY);
/*  802 */     boolean overlapsMinZ = (min.method_10260() <= this.min.method_10260());
/*  803 */     boolean overlapsMaxZ = (max.method_10260() >= this.max.method_10260());
/*  804 */     boolean completelyOverlapZ = (overlapsMinZ && overlapsMaxZ);
/*      */     
/*  806 */     if (completelyOverlapX && completelyOverlapY && completelyOverlapZ) {
/*  807 */       if (history) Dispatcher.clearActiveSelectionHistory(); 
/*  808 */       return EMPTY;
/*      */     } 
/*      */     
/*  811 */     class_2338 oldCenter = center();
/*  812 */     int oldCount = size();
/*  813 */     SelectionHistoryElement oldElement = history ? createHistoryElement() : null;
/*      */     
/*  815 */     if ((overlapsMinX || overlapsMaxX) && completelyOverlapY && completelyOverlapZ) {
/*  816 */       int minX = this.min.method_10263();
/*  817 */       int maxX = this.max.method_10263();
/*      */       
/*  819 */       if (overlapsMinX) {
/*  820 */         minX = max.method_10263() + 1;
/*      */       } else {
/*  822 */         maxX = min.method_10263() - 1;
/*      */       } 
/*      */ 
/*      */ 
/*      */       
/*  827 */       SelectionBuffer buffer = new AABB(new class_2338(minX, this.min.method_10264(), this.min.method_10260()), new class_2338(maxX, this.max.method_10264(), this.max.method_10260()));
/*      */       
/*  829 */       if (history) buffer.pushActiveSelectionHistory(oldCenter, oldCount, oldElement); 
/*  830 */       return buffer;
/*      */     } 
/*  832 */     if (completelyOverlapX && (overlapsMinY || overlapsMaxY) && completelyOverlapZ) {
/*  833 */       int minY = this.min.method_10264();
/*  834 */       int maxY = this.max.method_10264();
/*      */       
/*  836 */       if (overlapsMinY) {
/*  837 */         minY = max.method_10264() + 1;
/*      */       } else {
/*  839 */         maxY = min.method_10264() - 1;
/*      */       } 
/*      */ 
/*      */ 
/*      */       
/*  844 */       SelectionBuffer buffer = new AABB(new class_2338(this.min.method_10263(), minY, this.min.method_10260()), new class_2338(this.max.method_10263(), maxY, this.max.method_10260()));
/*      */       
/*  846 */       if (history) buffer.pushActiveSelectionHistory(oldCenter, oldCount, oldElement); 
/*  847 */       return buffer;
/*      */     } 
/*  849 */     if (completelyOverlapX && completelyOverlapY && (overlapsMinZ || overlapsMaxZ)) {
/*  850 */       int minZ = this.min.method_10260();
/*  851 */       int maxZ = this.max.method_10260();
/*      */       
/*  853 */       if (overlapsMinZ) {
/*  854 */         minZ = max.method_10260() + 1;
/*      */       } else {
/*  856 */         maxZ = min.method_10260() - 1;
/*      */       } 
/*      */ 
/*      */ 
/*      */       
/*  861 */       SelectionBuffer buffer = new AABB(new class_2338(this.min.method_10263(), this.min.method_10264(), minZ), new class_2338(this.max.method_10263(), this.max.method_10264(), maxZ));
/*      */       
/*  863 */       if (history) buffer.pushActiveSelectionHistory(oldCenter, oldCount, oldElement); 
/*  864 */       return buffer;
/*      */     } 
/*      */     
/*  867 */     ChunkedBooleanRegion selectionRegion = new ChunkedBooleanRegion();
/*  868 */     SelectionBuffer.addAABBToBooleanRegion(selectionRegion, this.min, this.max);
/*  869 */     return (new SelectionBuffer.Set(selectionRegion)).subtractAABB(min, max, history);
/*      */   }
/*      */ 
/*      */   
/*      */   public SelectionBuffer intersectAABB(class_2338 min, class_2338 max, boolean history) {
/*  874 */     class_2338 oldCenter = center();
/*  875 */     int oldCount = size();
/*  876 */     SelectionHistoryElement oldElement = history ? createHistoryElement() : null;
/*      */     
/*  878 */     int minX = Math.max(min.method_10263(), this.min.method_10263());
/*  879 */     int minY = Math.max(min.method_10264(), this.min.method_10264());
/*  880 */     int minZ = Math.max(min.method_10260(), this.min.method_10260());
/*  881 */     int maxX = Math.min(max.method_10263(), this.max.method_10263());
/*  882 */     int maxY = Math.min(max.method_10264(), this.max.method_10264());
/*  883 */     int maxZ = Math.min(max.method_10260(), this.max.method_10260());
/*      */     
/*  885 */     if (minX > maxX || minY > maxY || minZ > maxZ) {
/*  886 */       if (history) Dispatcher.clearActiveSelectionHistory(); 
/*  887 */       return EMPTY;
/*      */     } 
/*      */     
/*  890 */     SelectionBuffer buffer = new AABB(new class_2338(minX, minY, minZ), new class_2338(maxX, maxY, maxZ));
/*      */ 
/*      */ 
/*      */     
/*  894 */     if (history) buffer.pushActiveSelectionHistory(oldCenter, oldCount, oldElement); 
/*  895 */     return buffer;
/*      */   }
/*      */ 
/*      */   
/*      */   public SelectionBuffer addSet(PositionSet set, boolean history) {
/*  900 */     ChunkedBooleanRegion selectionRegion = new ChunkedBooleanRegion();
/*  901 */     SelectionBuffer.addAABBToBooleanRegion(selectionRegion, this.min, this.max);
/*  902 */     return (new SelectionBuffer.Set(selectionRegion)).addSet(set, history);
/*      */   }
/*      */ 
/*      */   
/*      */   public SelectionBuffer subtractSet(PositionSet set, boolean history) {
/*  907 */     class_2338 oldCenter = center();
/*  908 */     int oldCount = size();
/*  909 */     SelectionHistoryElement oldElement = history ? createHistoryElement() : null;
/*      */     
/*  911 */     ChunkedBooleanRegion region = new ChunkedBooleanRegion();
/*  912 */     int minX = this.min.method_10263();
/*  913 */     int minY = this.min.method_10264();
/*  914 */     int minZ = this.min.method_10260();
/*  915 */     int maxX = this.max.method_10263();
/*  916 */     int maxY = this.max.method_10264();
/*  917 */     int maxZ = this.max.method_10260();
/*  918 */     for (int x = minX; x <= maxX; x++) {
/*  919 */       for (int y = minY; y <= maxY; y++) {
/*  920 */         for (int z = minZ; z <= maxZ; z++) {
/*  921 */           if (!set.contains(x, y, z)) region.add(x, y, z);
/*      */         
/*      */         } 
/*      */       } 
/*      */     } 
/*  926 */     SelectionBuffer buffer = (new SelectionBuffer.Set(region)).optimize();
/*  927 */     if (history) buffer.pushActiveSelectionHistory(oldCenter, oldCount, oldElement); 
/*  928 */     return buffer;
/*      */   }
/*      */ 
/*      */   
/*      */   public SelectionBuffer intersectSet(PositionSet set, boolean history) {
/*  933 */     class_2338 oldCenter = center();
/*  934 */     int oldCount = size();
/*  935 */     SelectionHistoryElement oldElement = history ? createHistoryElement() : null;
/*      */     
/*  937 */     ChunkedBooleanRegion region = new ChunkedBooleanRegion();
/*  938 */     int minX = this.min.method_10263();
/*  939 */     int minY = this.min.method_10264();
/*  940 */     int minZ = this.min.method_10260();
/*  941 */     int maxX = this.max.method_10263();
/*  942 */     int maxY = this.max.method_10264();
/*  943 */     int maxZ = this.max.method_10260();
/*  944 */     for (int x = minX; x <= maxX; x++) {
/*  945 */       for (int y = minY; y <= maxY; y++) {
/*  946 */         for (int z = minZ; z <= maxZ; z++) {
/*  947 */           if (set.contains(x, y, z)) region.add(x, y, z);
/*      */         
/*      */         } 
/*      */       } 
/*      */     } 
/*  952 */     SelectionBuffer buffer = (new SelectionBuffer.Set(region)).optimize();
/*  953 */     if (history) buffer.pushActiveSelectionHistory(oldCenter, oldCount, oldElement); 
/*  954 */     return buffer;
/*      */   }
/*      */ 
/*      */   
/*      */   public SelectionBuffer move(int x, int y, int z, boolean history) {
/*  959 */     class_2338 oldCenter = center();
/*  960 */     int oldCount = size();
/*  961 */     SelectionHistoryElement oldElement = history ? createHistoryElement() : null;
/*      */     
/*  963 */     SelectionBuffer buffer = new AABB(this.min.method_10069(x, y, z), this.max.method_10069(x, y, z));
/*      */     
/*  965 */     if (history) buffer.pushActiveSelectionHistory(oldCenter, oldCount, oldElement); 
/*  966 */     return buffer;
/*      */   }
/*      */ 
/*      */   
/*      */   public void callDelete() {
/*  971 */     class_638 world = (class_310.method_1551()).field_1687;
/*  972 */     if (world == null)
/*      */       return; 
/*  974 */     BlockBuffer setOperation = new BlockBuffer();
/*  975 */     BlockBuffer previousBlocksForUndo = new BlockBuffer();
/*      */     
/*  977 */     class_2338.class_2339 mutableBlockPos = new class_2338.class_2339();
/*      */     
/*  979 */     int changeCount = 0;
/*      */     
/*  981 */     class_2680 air = class_2246.field_10124.method_9564();
/*      */     
/*  983 */     for (int x = this.min.method_10263(); x <= this.max.method_10263(); x++) {
/*  984 */       for (int y = this.min.method_10264(); y <= this.max.method_10264(); y++) {
/*  985 */         for (int z = this.min.method_10260(); z <= this.max.method_10260(); z++) {
/*  986 */           class_2680 block = world.method_8320((class_2338)mutableBlockPos.method_10103(x, y, z));
/*  987 */           if (!block.method_26215()) {
/*  988 */             setOperation.set(x, y, z, air);
/*  989 */             previousBlocksForUndo.set(x, y, z, block);
/*  990 */             changeCount++;
/*      */           } 
/*      */         } 
/*      */       } 
/*      */     } 
/*      */     
/*  996 */     String countString = NumberFormat.getInstance().format(changeCount);
/*  997 */     String historyDescription = AxiomI18n.get("axiom.history_description.deleted", new Object[] { countString });
/*  998 */     Dispatcher.push(new HistoryEntry(setOperation, previousBlocksForUndo, center(), historyDescription, HistoryEntry.MODIFIER_SELECT_ON_BACKSTEP));
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public CompletableFuture<SelectionBuffer.CopyResult> callCopy(boolean cut, boolean copyAir) {
/* 1004 */     class_638 world = (class_310.method_1551()).field_1687;
/* 1005 */     if (world == null) return CompletableFuture.completedFuture(null);
/*      */     
/* 1007 */     class_2338 offset = center();
/*      */     
/* 1009 */     BlockBuffer forwards = cut ? new BlockBuffer() : null;
/* 1010 */     BlockBuffer backwards = cut ? new BlockBuffer() : null;
/* 1011 */     IntWrapper changeCount = cut ? new IntWrapper() : null;
/* 1012 */     class_2680 air = class_2246.field_10124.method_9564();
/*      */     
/* 1014 */     LongOpenHashSet longOpenHashSet1 = new LongOpenHashSet();
/* 1015 */     LongOpenHashSet longOpenHashSet2 = new LongOpenHashSet();
/* 1016 */     ChunkedBlockRegion blockBuffer = new ChunkedBlockRegion();
/* 1017 */     ByteArrayOutputStream baos = new ByteArrayOutputStream();
/* 1018 */     Long2ObjectOpenHashMap long2ObjectOpenHashMap = new Long2ObjectOpenHashMap();
/* 1019 */     class_2338.class_2339 mutableBlockPos = new class_2338.class_2339();
/*      */     
/* 1021 */     int minSectionX = this.min.method_10263() >> 4;
/* 1022 */     int minSectionY = Math.max(world.method_32891(), this.min.method_10264() >> 4);
/* 1023 */     int minSectionZ = this.min.method_10260() >> 4;
/*      */     
/* 1025 */     int maxSectionX = this.max.method_10263() >> 4;
/* 1026 */     int maxSectionY = Math.min(world.method_31597(), this.max.method_10264() >> 4);
/* 1027 */     int maxSectionZ = this.max.method_10260() >> 4;
/*      */     
/* 1029 */     ServerConfig serverConfig = (Axiom.getInstance()).serverConfig;
/*      */     
/* 1031 */     for (int sx = minSectionX; sx <= maxSectionX; sx++) {
/* 1032 */       for (int sz = minSectionZ; sz <= maxSectionZ; sz++) {
/* 1033 */         class_2818 chunk = (class_2818)world.method_8402(sx, sz, class_2806.field_12803, false);
/*      */         
/* 1035 */         if (chunk == null) {
/* 1036 */           for (int sy = minSectionY; sy <= maxSectionY; sy++) {
/* 1037 */             longOpenHashSet2.add(class_2338.method_10064(sx, sy, sz));
/*      */           }
/*      */         }
/*      */         else {
/*      */           
/* 1042 */           for (int sy = minSectionY; sy <= maxSectionY; sy++) {
/* 1043 */             class_2826 section = chunk.method_38259(chunk.method_31603(sy));
/* 1044 */             if (!section.method_38292()) {
/*      */ 
/*      */ 
/*      */               
/* 1048 */               int lx = Math.max(0, this.min.method_10263() - sx * 16);
/* 1049 */               int ux = Math.min(15, this.max.method_10263() - sx * 16);
/* 1050 */               int ly = Math.max(0, this.min.method_10264() - sy * 16);
/* 1051 */               int uy = Math.min(15, this.max.method_10264() - sy * 16);
/* 1052 */               int lz = Math.max(0, this.min.method_10260() - sz * 16);
/* 1053 */               int uz = Math.min(15, this.max.method_10260() - sz * 16);
/*      */               
/* 1055 */               class_2841<class_2680> container = section.method_12265();
/* 1056 */               for (int x = lx; x <= ux; x++) {
/* 1057 */                 for (int y = ly; y <= uy; y++) {
/* 1058 */                   for (int z = lz; z <= uz; z++) {
/* 1059 */                     class_2680 blockState = (class_2680)container.method_12321(x, y, z);
/* 1060 */                     if (copyAir || !blockState.method_26215()) {
/* 1061 */                       if (cut) {
/* 1062 */                         forwards.set(x + sx * 16, y + sy * 16, z + sz * 16, air);
/* 1063 */                         backwards.set(x + sx * 16, y + sy * 16, z + sz * 16, blockState);
/* 1064 */                         changeCount.value++;
/*      */                       } 
/*      */                       
/* 1067 */                       blockBuffer.addBlock(x + sx * 16 - offset
/* 1068 */                           .method_10263(), y + sy * 16 - offset
/* 1069 */                           .method_10264(), z + sz * 16 - offset
/* 1070 */                           .method_10260(), blockState);
/*      */ 
/*      */ 
/*      */                       
/* 1074 */                       if (serverConfig.blocksWithCustomData().contains(blockState.method_26204())) {
/* 1075 */                         longOpenHashSet1.add(class_2338.method_10064(x + sx * 16, y + sy * 16, z + sz * 16));
/* 1076 */                       } else if (blockState.method_31709()) {
/* 1077 */                         mutableBlockPos.method_10103(x + sx * 16, y + sy * 16, z + sz * 16);
/* 1078 */                         class_2586 blockEntity = chunk.method_12201((class_2338)mutableBlockPos, class_2818.class_2819.field_12859);
/* 1079 */                         if (blockEntity != null) {
/* 1080 */                           class_2487 nbt = ClientBlockEntitySerializer.serialize(blockEntity, (class_7225.class_7874)world.method_30349());
/* 1081 */                           if (nbt != null) {
/* 1082 */                             if (!nbt.method_33133()) {
/* 1083 */                               CompressedBlockEntity compressedBlockEntity = CompressedBlockEntity.compress(nbt, baos);
/* 1084 */                               long pos = class_2338.method_10064(x + sx * 16 - offset
/* 1085 */                                   .method_10263(), y + sy * 16 - offset
/* 1086 */                                   .method_10264(), z + sz * 16 - offset
/* 1087 */                                   .method_10260());
/*      */                               
/* 1089 */                               if (cut) {
/* 1090 */                                 backwards.putBlockEntity(x + sx * 16, y + sy * 16, z + sz * 16, compressedBlockEntity);
/*      */                               }
/* 1092 */                               long2ObjectOpenHashMap.put(pos, compressedBlockEntity);
/*      */                             } 
/*      */                           } else {
/* 1095 */                             longOpenHashSet1.add(mutableBlockPos.method_10063());
/*      */                           } 
/*      */                         } 
/*      */                       } 
/*      */                     } 
/*      */                   } 
/*      */                 } 
/*      */               } 
/*      */             } 
/*      */           } 
/*      */         } 
/*      */       } 
/* 1107 */     }  if (longOpenHashSet1.isEmpty() && longOpenHashSet2.isEmpty()) {
/* 1108 */       if (cut && !blockBuffer.isEmpty()) {
/* 1109 */         class_2338 newOffset = offset.method_10069((blockBuffer
/* 1110 */             .max().method_10263() + blockBuffer.min().method_10263()) / 2, (blockBuffer
/* 1111 */             .max().method_10264() + blockBuffer.min().method_10264()) / 2, (blockBuffer
/* 1112 */             .max().method_10260() + blockBuffer.min().method_10260()) / 2);
/*      */ 
/*      */         
/* 1115 */         String countString = NumberFormat.getInstance().format(changeCount.value);
/* 1116 */         String historyDescription = AxiomI18n.get("axiom.history_description.cut", new Object[] { countString });
/* 1117 */         Dispatcher.push(new HistoryEntry(forwards, backwards, newOffset, historyDescription, HistoryEntry.MODIFIER_CUT | HistoryEntry.MODIFIER_SELECT_ON_BACKSTEP));
/*      */       } 
/*      */       
/* 1120 */       return CompletableFuture.completedFuture(new SelectionBuffer.CopyResult(blockBuffer, (Long2ObjectMap<CompressedBlockEntity>)long2ObjectOpenHashMap, offset.method_35830(-1)));
/*      */     } 
/* 1122 */     CompletableFuture<SelectionBuffer.CopyResult> future = new CompletableFuture<>();
/* 1123 */     int minX = this.min.method_10263();
/* 1124 */     int minY = this.min.method_10264();
/* 1125 */     int minZ = this.min.method_10260();
/* 1126 */     int maxX = this.max.method_10263();
/* 1127 */     int maxY = this.max.method_10264();
/* 1128 */     int maxZ = this.max.method_10260();
/* 1129 */     Dispatcher.requestChunkData((LongSet)longOpenHashSet1, (LongSet)longOpenHashSet2, true, (compressedBlockEntities, chunkSections) -> {
/*      */           chunkSections.forEach(());
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */           
/*      */           compressedBlockEntities.forEach(());
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */           
/*      */           if (cut && !blockBuffer.isEmpty()) {
/*      */             class_2338 newOffset = offset.method_10069((blockBuffer.max().method_10263() + blockBuffer.min().method_10263()) / 2, (blockBuffer.max().method_10264() + blockBuffer.min().method_10264()) / 2, (blockBuffer.max().method_10260() + blockBuffer.min().method_10260()) / 2);
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */             
/*      */             String countString = NumberFormat.getInstance().format(changeCount.value);
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */             
/*      */             String historyDescription = AxiomI18n.get("axiom.history_description.cut", new Object[] { countString });
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */             
/*      */             Dispatcher.push(new HistoryEntry(forwards, backwards, newOffset, historyDescription, HistoryEntry.MODIFIER_CUT | HistoryEntry.MODIFIER_SELECT_ON_BACKSTEP));
/*      */           } 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */           
/*      */           future.complete(new SelectionBuffer.CopyResult(blockBuffer, loadedNbt, offset.method_35830(-1)));
/*      */         });
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 1194 */     return future;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public void forEach(TriIntConsumer consumer) {
/* 1200 */     int minX = this.min.method_10263();
/* 1201 */     int minY = this.min.method_10264();
/* 1202 */     int minZ = this.min.method_10260();
/* 1203 */     int maxX = this.max.method_10263();
/* 1204 */     int maxY = this.max.method_10264();
/* 1205 */     int maxZ = this.max.method_10260();
/* 1206 */     for (int x = minX; x <= maxX; x++) {
/* 1207 */       for (int y = minY; y <= maxY; y++) {
/* 1208 */         for (int z = minZ; z <= maxZ; z++) {
/* 1209 */           consumer.accept(x, y, z);
/*      */         }
/*      */       } 
/*      */     } 
/*      */   }
/*      */ 
/*      */   
/*      */   public void render(class_4184 camera, long time, class_4587 matrices, Matrix4f projection, int effects) {
/* 1217 */     VertexConsumerProvider provider = VertexConsumerProvider.shared();
/*      */     
/* 1219 */     double minX = this.min.method_10263() - 1.0E-4D;
/* 1220 */     double minY = this.min.method_10264() - 1.0E-4D;
/* 1221 */     double minZ = this.min.method_10260() - 1.0E-4D;
/* 1222 */     double maxX = (this.max.method_10263() + 1) + 1.0E-4D;
/* 1223 */     double maxY = (this.max.method_10264() + 1) + 1.0E-4D;
/* 1224 */     double maxZ = (this.max.method_10260() + 1) + 1.0E-4D;
/*      */     
/* 1226 */     matrices.method_22903();
/* 1227 */     matrices.method_22904(minX - (camera.method_19326()).field_1352, minY - (camera.method_19326()).field_1351, minZ - (camera.method_19326()).field_1350);
/* 1228 */     RenderHelper.tryApplyModelViewMatrix();
/*      */     
/* 1230 */     float sizeX = (float)(maxX - minX);
/* 1231 */     float sizeY = (float)(maxY - minY);
/* 1232 */     float sizeZ = (float)(maxZ - minZ);
/*      */     
/* 1234 */     if ((effects & 0x4) != 0) {
/*      */       
/* 1236 */       AxiomRenderer.setShaderColour(1.0F, 0.9F, 0.12F, 1.0F);
/*      */ 
/*      */       
/* 1239 */       class_287 bufferBuilder = provider.begin(class_293.class_5596.field_27377, class_290.field_29337);
/* 1240 */       Shapes.lineBox(matrices, (class_4588)bufferBuilder, 0.0F, 0.0F, 0.0F, sizeX, sizeY, sizeZ, 1.0F, 1.0F, 1.0F, 0.5F, 1.0F, 1.0F, 1.0F);
/*      */ 
/*      */       
/* 1243 */       AxiomRenderPipelines.LINES_WITHOUT_WRITE_DEPTH.render(provider.build());
/*      */ 
/*      */       
/* 1246 */       bufferBuilder = provider.begin(class_293.class_5596.field_27377, class_290.field_29337);
/* 1247 */       Shapes.lineBox(matrices, (class_4588)bufferBuilder, 0.0F, 0.0F, 0.0F, sizeX, sizeY, sizeZ, 1.0F, 1.0F, 1.0F, 0.15F, 1.0F, 1.0F, 1.0F);
/*      */ 
/*      */       
/* 1250 */       AxiomRenderPipelines.LINES_IGNORE_DEPTH.render(provider.build());
/*      */       
/* 1252 */       AxiomRenderer.setShaderColour(1.0F, 1.0F, 1.0F, 1.0F);
/*      */     } 
/*      */     
/* 1255 */     EffectRenderer.render((pipeline, target) -> { Shapes.shadedBox(provider, matrices.method_23760().method_23761(), sizeX, sizeY, sizeZ, -1); pipeline.render(target, provider.build()); }time, effects & 0xFFFFFFFB);
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 1260 */     matrices.method_22909();
/*      */   }
/*      */ 
/*      */   
/*      */   public SelectionBuffer optimize() {
/* 1265 */     if (this.min.method_10263() > this.max.method_10263()) {
/* 1266 */       close();
/* 1267 */       return EMPTY;
/*      */     } 
/* 1269 */     if (this.min.method_10264() > this.max.method_10264()) {
/* 1270 */       close();
/* 1271 */       return EMPTY;
/*      */     } 
/* 1273 */     if (this.min.method_10260() > this.max.method_10260()) {
/* 1274 */       close();
/* 1275 */       return EMPTY;
/*      */     } 
/* 1277 */     return this;
/*      */   }
/*      */   
/*      */   private static boolean aabbCompletelyOverlapsAabb(class_2338 min1, class_2338 max1, class_2338 min2, class_2338 max2) {
/* 1281 */     return (min1.method_10263() <= min2.method_10263() && min1.method_10264() <= min2.method_10264() && min1.method_10260() <= min2.method_10260() && max1
/* 1282 */       .method_10263() >= max2.method_10263() && max1.method_10264() >= max2.method_10264() && max1.method_10260() >= max2.method_10260());
/*      */   }
/*      */   
/*      */   private static boolean areLineSegmentsContinuous(int min1, int max1, int min2, int max2) {
/* 1286 */     int size1 = max1 - min1 + 1;
/* 1287 */     int size2 = max2 - min2 + 1;
/*      */     
/* 1289 */     float mid1 = (min1 + max1);
/* 1290 */     float mid2 = (min2 + max2);
/*      */     
/* 1292 */     float midDiff = Math.abs(mid1 - mid2);
/* 1293 */     return (midDiff <= (size1 + size2));
/*      */   }
/*      */   
/*      */   private static boolean lineSegmentsIntersect(int min1, int max1, int min2, int max2) {
/* 1297 */     int size1 = max1 - min1 + 1;
/* 1298 */     int size2 = max2 - min2 + 1;
/*      */     
/* 1300 */     float mid1 = (min1 + max1);
/* 1301 */     float mid2 = (min2 + max2);
/*      */     
/* 1303 */     float midDiff = Math.abs(mid1 - mid2);
/* 1304 */     return (midDiff < (size1 + size2));
/*      */   }
/*      */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\clipboard\SelectionBuffer$AABB.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */