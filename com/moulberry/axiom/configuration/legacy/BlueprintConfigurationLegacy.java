/*    */ package com.moulberry.axiom.configuration.legacy;
/*    */ 
/*    */ import com.moulberry.axiom.configuration.AxiomConfig;
/*    */ import org.spongepowered.configurate.CommentedConfigurationNode;
/*    */ 
/*    */ class BlueprintConfigurationLegacy
/*    */   extends LegacyAbstractConfigurationCategory {
/*    */   public boolean automaticRefreshing;
/*    */   public boolean recursiveSearch;
/*    */   public String customPath;
/*    */   public String defaultTags;
/*    */   
/*    */   public BlueprintConfigurationLegacy(CommentedConfigurationNode node) {
/* 14 */     super(node);
/*    */     
/* 16 */     this.automaticRefreshing = ((Boolean)load(Boolean.class, "automaticRefreshing", Boolean.valueOf(true))).booleanValue();
/* 17 */     this.recursiveSearch = ((Boolean)load(Boolean.class, "recursiveSearch", Boolean.valueOf(false))).booleanValue();
/* 18 */     this.customPath = load(String.class, "customPath", "");
/* 19 */     this.defaultTags = load(String.class, "defaultTags", "small,medium,large,massive,organic,structure,terrain,interior,house,tower,bridge,castle,statue,temple,monument,barn,stable,windmill,store,watermill,ship,airship,balloon,palace,watchtower,mansion,grave,marketplace,mine,obelisk,warehouse,silo,shipwreck,mausoleum,cemetery,bunker,airplane,helicopter,car,truck,vehicle,blacksmith,crypt,factory,mountain,cliff,rock,iceberg,spike,stone,wood,brick,natural,sand,metal,winter,spring,summer,autumn,tree,bush,mushroom,spruce,oak,birch,coniferous,deciduous,acacia,mangrove,cherryblossom,darkoak,jungle,baobab,azalea,cypress,coral,sapling,grass,seagrass,bamboo,flowers,animal,creature,dead,lamp,streetlight,brazier,bed,bookshelf,closet,table,chair,fireplace,carpet,fountain,clock,banner,flag,bell,modern,medieval,steampunk,gothic,oriental,victorian,fantasy,sci-fi,elven,dwarven,futuristic,retro,classic,rustic,baroque,rococo,industrial,artnouveau,artdeco,cyberpunk,space,arabic,indian,egyptian,greek,roman,norse,mesoamerican,japanese,western,spanish,tudor,spooky,pirate,dungeons,rubble,crates,redstone,wall,window,roof,stairs,pillar,arch,stairs,chimney,well");
/*    */   }
/*    */ 
/*    */   
/*    */   public void applyToNewConfiguration(AxiomConfig newConfiguration) {
/* 24 */     newConfiguration.blueprint.automaticRefreshing = this.automaticRefreshing;
/* 25 */     newConfiguration.blueprint.recursiveSearch = this.recursiveSearch;
/* 26 */     newConfiguration.blueprint.customPath = this.customPath;
/* 27 */     newConfiguration.blueprint.defaultTags = this.defaultTags;
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\configuration\legacy\BlueprintConfigurationLegacy.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */