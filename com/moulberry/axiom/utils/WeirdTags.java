/*    */ package com.moulberry.axiom.utils;
/*    */ 
/*    */ import java.util.Set;
/*    */ import net.minecraft.class_2248;
/*    */ import net.minecraft.class_2960;
/*    */ import net.minecraft.class_6862;
/*    */ 
/*    */ 
/*    */ public class WeirdTags
/*    */ {
/* 11 */   private static final Set<class_2960> WEIRD_TAGS = Set.of((Object[])new class_2960[] { 
/* 12 */         class_2960.method_60655("minecraft", "lava_pool_stone_cannot_replace"), 
/* 13 */         class_2960.method_60655("minecraft", "sword_efficient"), 
/* 14 */         class_2960.method_60655("minecraft", "wall_post_override"), 
/* 15 */         class_2960.method_60655("minecraft", "sculk_replaceable_world_gen"), 
/* 16 */         class_2960.method_60655("minecraft", "completes_find_tree_tutorial"), 
/* 17 */         class_2960.method_60655("minecraft", "parrots_spawnable_on"), 
/* 18 */         class_2960.method_60655("minecraft", "overworld_carver_replaceables"), 
/* 19 */         class_2960.method_60655("minecraft", "sculk_replaceable"), 
/* 20 */         class_2960.method_60655("minecraft", "needs_stone_tool"), 
/* 21 */         class_2960.method_60655("minecraft", "enderman_holdable"), 
/* 22 */         class_2960.method_60655("minecraft", "azalea_root_replaceable"), 
/* 23 */         class_2960.method_60655("minecraft", "dampens_vibrations"), 
/* 24 */         class_2960.method_60655("minecraft", "azalea_grows_on"), 
/* 25 */         class_2960.method_60655("minecraft", "dead_bush_may_place_on"), 
/* 26 */         class_2960.method_60655("minecraft", "replaceable_by_trees"), 
/* 27 */         class_2960.method_60655("minecraft", "guarded_by_piglins"), 
/* 28 */         class_2960.method_60655("minecraft", "enchantment_power_transmitter"), 
/* 29 */         class_2960.method_60655("minecraft", "nether_carver_replaceables"), 
/* 30 */         class_2960.method_60655("minecraft", "combination_step_sound_blocks"), 
/* 31 */         class_2960.method_60655("minecraft", "moss_replaceable"), 
/* 32 */         class_2960.method_60655("minecraft", "bamboo_plantable_on"), 
/* 33 */         class_2960.method_60655("minecraft", "occludes_vibration_signals"), 
/* 34 */         class_2960.method_60655("minecraft", "ancient_city_replaceable"), 
/* 35 */         class_2960.method_60655("minecraft", "big_dripleaf_placeable"), 
/* 36 */         class_2960.method_60655("minecraft", "fall_damage_resetting"), 
/* 37 */         class_2960.method_60655("minecraft", "mangrove_logs_can_grow_through"), 
/* 38 */         class_2960.method_60655("minecraft", "sniffer_diggable_block"), 
/* 39 */         class_2960.method_60655("minecraft", "mangrove_roots_can_grow_through"), 
/* 40 */         class_2960.method_60655("minecraft", "dripstone_replaceable_blocks"), 
/* 41 */         class_2960.method_60655("minecraft", "geode_invalid_blocks"), 
/* 42 */         class_2960.method_60655("minecraft", "goats_spawnable_on"), 
/* 43 */         class_2960.method_60655("minecraft", "inside_step_sound_blocks"), 
/* 44 */         class_2960.method_60655("minecraft", "lush_ground_replaceable") });
/*    */ 
/*    */ 
/*    */   
/*    */   public static boolean isWeird(class_6862<class_2248> key) {
/* 49 */     return WEIRD_TAGS.contains(key.comp_327());
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axio\\utils\WeirdTags.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */