/*    */ package com.moulberry.axiom.datagen;
/*    */ 
/*    */ import net.fabricmc.fabric.api.datagen.v1.DataGeneratorEntrypoint;
/*    */ import net.fabricmc.fabric.api.datagen.v1.FabricDataGenerator;
/*    */ 
/*    */ public class DataGeneration
/*    */   implements DataGeneratorEntrypoint
/*    */ {
/*    */   public void onInitializeDataGenerator(FabricDataGenerator fabricDataGenerator) {
/* 10 */     FabricDataGenerator.Pack pack = fabricDataGenerator.createPack();
/* 11 */     pack.addProvider(BlockTagGenerator::new);
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\datagen\DataGeneration.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */