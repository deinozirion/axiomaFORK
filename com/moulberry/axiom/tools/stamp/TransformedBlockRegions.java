/*    */ package com.moulberry.axiom.tools.stamp;
/*    */ 
/*    */ import com.moulberry.axiom.render.regions.ChunkedBlockRegion;
/*    */ import com.moulberry.axiom.utils.IntMatrix;
/*    */ import com.moulberry.axiom.world_modification.CompressedBlockEntity;
/*    */ import it.unimi.dsi.fastutil.longs.Long2ObjectMap;
/*    */ import it.unimi.dsi.fastutil.longs.Long2ObjectOpenHashMap;
/*    */ import it.unimi.dsi.fastutil.objects.ObjectIterator;
/*    */ import net.minecraft.class_2338;
/*    */ import net.minecraft.class_2350;
/*    */ 
/*    */ public class TransformedBlockRegions {
/* 13 */   private final ChunkedBlockRegion[] regions = new ChunkedBlockRegion[16];
/* 14 */   private final Long2ObjectMap<CompressedBlockEntity>[] blockEntities = (Long2ObjectMap<CompressedBlockEntity>[])new Long2ObjectMap[16];
/*    */   
/*    */   public TransformedBlockRegions(ChunkedBlockRegion base, Long2ObjectMap<CompressedBlockEntity> blockEntities) {
/* 17 */     this.regions[0] = base;
/* 18 */     this.blockEntities[0] = blockEntities;
/*    */   }
/*    */   
/*    */   public ChunkedBlockRegion getBlocks(int rotation, boolean flipX, boolean flipZ) {
/* 22 */     int index = rotation % 4;
/* 23 */     if (index < 0) index += 4; 
/* 24 */     if (flipX) index += 4; 
/* 25 */     if (flipZ) index += 8;
/*    */     
/* 27 */     ChunkedBlockRegion region = this.regions[index];
/*    */     
/* 29 */     if (region == null) {
/*    */       
/* 31 */       region = this.regions[0];
/* 32 */       if (flipX) region = region.flip(class_2350.class_2351.field_11048); 
/* 33 */       if (flipZ) region = region.flip(class_2350.class_2351.field_11051); 
/* 34 */       region = region.rotate(class_2350.class_2351.field_11052, rotation);
/*    */ 
/*    */       
/* 37 */       this.regions[index] = region;
/*    */     } 
/*    */     
/* 40 */     return region;
/*    */   }
/*    */   public Long2ObjectMap<CompressedBlockEntity> getBlockEntities(int rotation, boolean flipX, boolean flipZ) {
/*    */     Long2ObjectOpenHashMap long2ObjectOpenHashMap;
/* 44 */     int index = rotation % 4;
/* 45 */     if (index < 0) index += 4; 
/* 46 */     if (flipX) index += 4; 
/* 47 */     if (flipZ) index += 8;
/*    */     
/* 49 */     Long2ObjectMap<CompressedBlockEntity> blockEntities = this.blockEntities[index];
/*    */     
/* 51 */     if (blockEntities == null) {
/*    */       
/* 53 */       IntMatrix matrix = new IntMatrix();
/* 54 */       if (flipX) matrix.flip(class_2350.class_2351.field_11048); 
/* 55 */       if (flipZ) matrix.flip(class_2350.class_2351.field_11051); 
/* 56 */       matrix.rotate(class_2350.class_2351.field_11052, rotation);
/*    */ 
/*    */       
/* 59 */       long2ObjectOpenHashMap = new Long2ObjectOpenHashMap();
/* 60 */       for (ObjectIterator<Long2ObjectMap.Entry<CompressedBlockEntity>> objectIterator = this.blockEntities[0].long2ObjectEntrySet().iterator(); objectIterator.hasNext(); ) { Long2ObjectMap.Entry<CompressedBlockEntity> entry = objectIterator.next();
/* 61 */         long pos = entry.getLongKey();
/* 62 */         int x = class_2338.method_10061(pos);
/* 63 */         int y = class_2338.method_10071(pos);
/* 64 */         int z = class_2338.method_10083(pos);
/* 65 */         int nx = matrix.transformX(x, y, z);
/* 66 */         int ny = matrix.transformY(x, y, z);
/* 67 */         int nz = matrix.transformZ(x, y, z);
/* 68 */         long2ObjectOpenHashMap.put(class_2338.method_10064(nx, ny, nz), entry.getValue()); }
/*    */ 
/*    */ 
/*    */       
/* 72 */       this.blockEntities[index] = (Long2ObjectMap<CompressedBlockEntity>)long2ObjectOpenHashMap;
/*    */     } 
/*    */     
/* 75 */     return (Long2ObjectMap<CompressedBlockEntity>)long2ObjectOpenHashMap;
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\tools\stamp\TransformedBlockRegions.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */