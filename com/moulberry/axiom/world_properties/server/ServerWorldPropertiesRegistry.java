/*     */ package com.moulberry.axiom.world_properties.server;
/*     */ 
/*     */ import com.moulberry.axiom.packets.AxiomClientboundRegisterWorldProperties;
/*     */ import com.moulberry.axiom.world_properties.AxiomGameRules;
/*     */ import com.moulberry.axiom.world_properties.DefaultServerWorldProperties;
/*     */ import com.moulberry.axiom.world_properties.WorldPropertyCategory;
/*     */ import com.moulberry.axiom.world_properties.WorldPropertyWidgetType;
/*     */ import java.util.HashMap;
/*     */ import java.util.LinkedHashMap;
/*     */ import java.util.List;
/*     */ import java.util.Map;
/*     */ import net.minecraft.class_1928;
/*     */ import net.minecraft.class_2960;
/*     */ import net.minecraft.class_3218;
/*     */ import net.minecraft.class_3222;
/*     */ import net.minecraft.class_3902;
/*     */ 
/*     */ 
/*     */ public class ServerWorldPropertiesRegistry
/*     */ {
/*  21 */   public final LinkedHashMap<WorldPropertyCategory, List<ServerWorldProperty<?>>> propertyList = new LinkedHashMap<>();
/*  22 */   public final Map<class_2960, ServerWorldProperty<?>> propertyMap = new HashMap<>();
/*     */   
/*     */   public ServerWorldPropertiesRegistry(class_3218 serverLevel) {
/*  25 */     registerDefault(serverLevel);
/*     */   }
/*     */   
/*     */   public void clear() {
/*  29 */     this.propertyMap.clear();
/*  30 */     this.propertyList.clear();
/*     */   }
/*     */   
/*     */   public void addCategory(WorldPropertyCategory category, List<ServerWorldProperty<?>> properties) {
/*  34 */     this.propertyList.put(category, properties);
/*     */     
/*  36 */     for (ServerWorldProperty<?> property : properties) {
/*  37 */       class_2960 id = property.getId();
/*  38 */       if (this.propertyMap.containsKey(id)) {
/*  39 */         throw new RuntimeException("Duplicate property: " + String.valueOf(id));
/*     */       }
/*  41 */       this.propertyMap.put(id, property);
/*     */     } 
/*     */   }
/*     */   
/*     */   public void registerFor(class_3222 serverPlayer) {
/*  46 */     (new AxiomClientboundRegisterWorldProperties(this.propertyList)).send(serverPlayer);
/*     */   }
/*     */   
/*     */   public void registerDefault(class_3218 serverLevel) {
/*  50 */     class_1928 gameRules = serverLevel.method_64395();
/*     */ 
/*     */     
/*  53 */     WorldPropertyCategory timeCategory = new WorldPropertyCategory("axiom.editorui.window.world_properties.time", true);
/*     */     
/*  55 */     ServerWorldProperty<class_3902> time = new ServerWorldProperty<>(class_2960.method_60654("axiom:time"), "axiom.editorui.window.world_properties.time", true, WorldPropertyWidgetType.TIME, class_3902.field_17274, unit -> false);
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*  60 */     addCategory(timeCategory, List.of(time));
/*     */ 
/*     */     
/*  63 */     WorldPropertyCategory weatherCategory = new WorldPropertyCategory("axiom.editorui.window.world_properties.weather", true);
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*  68 */     ServerWorldProperty<Boolean> pauseWeather = new ServerWorldProperty<>(DefaultServerWorldProperties.PAUSE_WEATHER, "axiom.editorui.window.world_properties.pause_weather", true, WorldPropertyWidgetType.CHECKBOX, Boolean.valueOf(!((class_1928.class_4310)gameRules.method_20746(class_1928.field_19406)).method_20753()), bool -> {
/*     */           ((class_1928.class_4310)gameRules.method_20746(class_1928.field_19406)).method_20758(!bool.booleanValue(), serverLevel.method_8503());
/*     */ 
/*     */ 
/*     */           
/*     */           return false;
/*     */         });
/*     */ 
/*     */     
/*  77 */     ServerWorldProperty<Integer> weatherType = new ServerWorldProperty<>(DefaultServerWorldProperties.WEATHER_TYPE, "axiom.editorui.window.world_properties.clear_weather", true, (WorldPropertyWidgetType<Integer>)new WorldPropertyWidgetType.ButtonArray(List.of("axiom.editorui.window.world_properties.rain_weather", "axiom.editorui.window.world_properties.thunder_weather")), Integer.valueOf(0), index -> {
/*     */           if (index.intValue() == 0) {
/*     */             serverLevel.method_27910(class_3218.field_41749.method_35008(serverLevel.field_9229), 0, false, false);
/*     */           } else if (index.intValue() == 1) {
/*     */             serverLevel.method_27910(0, class_3218.field_41750.method_35008(serverLevel.field_9229), true, false);
/*     */           } else if (index.intValue() == 2) {
/*     */             serverLevel.method_27910(0, class_3218.field_41751.method_35008(serverLevel.field_9229), true, true);
/*     */           } 
/*     */           
/*     */           return false;
/*     */         });
/*  88 */     addCategory(weatherCategory, List.of(pauseWeather, weatherType));
/*     */ 
/*     */     
/*  91 */     WorldPropertyCategory playerCategory = new WorldPropertyCategory("axiom.editorui.window.world_properties.player", true);
/*     */ 
/*     */ 
/*     */     
/*  95 */     ServerWorldProperty<Boolean> playerInvulnerability = new ServerWorldProperty<>(DefaultServerWorldProperties.PLAYER_INVULNERABILITY, "axiom.editorui.window.world_properties.player_invulnerability", true, WorldPropertyWidgetType.CHECKBOX, Boolean.valueOf(((class_1928.class_4310)gameRules.method_20746(AxiomGameRules.RULE_PLAYERINVULNERABILITY)).method_20753()), bool -> {
/*     */           ((class_1928.class_4310)gameRules.method_20746(AxiomGameRules.RULE_PLAYERINVULNERABILITY)).method_20758(bool.booleanValue(), serverLevel.method_8503());
/*     */ 
/*     */           
/*     */           return false;
/*     */         });
/*     */     
/* 102 */     ServerWorldProperty<Boolean> trampleFarmland = new ServerWorldProperty<>(DefaultServerWorldProperties.TRAMPLE_FARMLAND, "axiom.editorui.window.world_properties.trample_farmland", true, WorldPropertyWidgetType.CHECKBOX, Boolean.valueOf(((class_1928.class_4310)gameRules.method_20746(AxiomGameRules.RULE_DOTRAMPLEFARMLAND)).method_20753()), bool -> {
/*     */           ((class_1928.class_4310)gameRules.method_20746(AxiomGameRules.RULE_DOTRAMPLEFARMLAND)).method_20758(bool.booleanValue(), serverLevel.method_8503());
/*     */ 
/*     */           
/*     */           return false;
/*     */         });
/*     */     
/* 109 */     ServerWorldProperty<Boolean> mobSpawning = new ServerWorldProperty<>(DefaultServerWorldProperties.MOB_SPAWNING, "axiom.editorui.window.world_properties.mob_spawning", true, WorldPropertyWidgetType.CHECKBOX, Boolean.valueOf(((class_1928.class_4310)gameRules.method_20746(class_1928.field_19390)).method_20753()), bool -> {
/*     */           ((class_1928.class_4310)gameRules.method_20746(class_1928.field_19390)).method_20758(bool.booleanValue(), serverLevel.method_8503());
/*     */           
/*     */           return false;
/*     */         });
/* 114 */     addCategory(playerCategory, List.of(playerInvulnerability, trampleFarmland, mobSpawning));
/*     */ 
/*     */     
/* 117 */     WorldPropertyCategory blocksCategory = new WorldPropertyCategory("axiom.editorui.window.world_properties.blocks", true);
/*     */ 
/*     */ 
/*     */     
/* 121 */     ServerWorldProperty<Boolean> blockDrops = new ServerWorldProperty<>(DefaultServerWorldProperties.BLOCK_DROPS, "axiom.editorui.window.world_properties.block_drops", true, WorldPropertyWidgetType.CHECKBOX, Boolean.valueOf(((class_1928.class_4310)gameRules.method_20746(AxiomGameRules.RULE_DOBLOCKDROPS)).method_20753()), bool -> {
/*     */           ((class_1928.class_4310)gameRules.method_20746(AxiomGameRules.RULE_DOBLOCKDROPS)).method_20758(bool.booleanValue(), serverLevel.method_8503());
/*     */           
/*     */           ((class_1928.class_4310)gameRules.method_20746(class_1928.field_19392)).method_20758(bool.booleanValue(), serverLevel.method_8503());
/*     */           
/*     */           return false;
/*     */         });
/*     */     
/* 129 */     ServerWorldProperty<Boolean> blockGravity = new ServerWorldProperty<>(DefaultServerWorldProperties.BLOCK_GRAVITY, "axiom.editorui.window.world_properties.block_gravity", true, WorldPropertyWidgetType.CHECKBOX, Boolean.valueOf(((class_1928.class_4310)gameRules.method_20746(AxiomGameRules.RULE_DOBLOCKGRAVITY)).method_20753()), bool -> {
/*     */           ((class_1928.class_4310)gameRules.method_20746(AxiomGameRules.RULE_DOBLOCKGRAVITY)).method_20758(bool.booleanValue(), serverLevel.method_8503());
/*     */ 
/*     */           
/*     */           return false;
/*     */         });
/*     */     
/* 136 */     ServerWorldProperty<Boolean> fireTick = new ServerWorldProperty<>(DefaultServerWorldProperties.FIRE_TICK, "axiom.editorui.window.world_properties.fire_tick", true, WorldPropertyWidgetType.CHECKBOX, Boolean.valueOf(((class_1928.class_4310)gameRules.method_20746(class_1928.field_19387)).method_20753()), bool -> {
/*     */           ((class_1928.class_4310)gameRules.method_20746(class_1928.field_19387)).method_20758(bool.booleanValue(), serverLevel.method_8503());
/*     */ 
/*     */           
/*     */           return false;
/*     */         });
/*     */     
/* 143 */     ServerWorldProperty<Integer> randomTickSpeed = new ServerWorldProperty<>(DefaultServerWorldProperties.RANDOM_TICK_SPEED, "axiom.editorui.window.world_properties.random_tick_speed", true, (WorldPropertyWidgetType<Integer>)new WorldPropertyWidgetType.Slider(0, 50), Integer.valueOf(((class_1928.class_4312)gameRules.method_20746(class_1928.field_19399)).method_20763()), integer -> {
/*     */           ((class_1928.class_4312)gameRules.method_20746(class_1928.field_19399)).method_35236(integer.intValue(), serverLevel.method_8503());
/*     */           
/*     */           return false;
/*     */         });
/* 148 */     addCategory(blocksCategory, List.of(blockDrops, blockGravity, fireTick, randomTickSpeed));
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\world_properties\server\ServerWorldPropertiesRegistry.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */