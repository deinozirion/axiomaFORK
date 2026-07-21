/*     */ package com.moulberry.axiom;
/*     */ 
/*     */ import com.moulberry.axiom.hooks.ServerPlayerExt;
/*     */ import com.moulberry.axiom.packets.AxiomClientboundEnable;
/*     */ import com.moulberry.axiom.packets.AxiomClientboundRedoHandshake;
/*     */ import com.moulberry.axiom.packets.AxiomClientboundRestrictions;
/*     */ import com.moulberry.axiom.packets.AxiomClientboundUpdateAvailableDispatchSends;
/*     */ import com.moulberry.axiom.restrictions.AxiomPermission;
/*     */ import com.moulberry.axiom.restrictions.AxiomPermissionSet;
/*     */ import com.moulberry.axiom.restrictions.Restrictions;
/*     */ import it.unimi.dsi.fastutil.objects.Object2IntOpenHashMap;
/*     */ import java.lang.reflect.Method;
/*     */ import java.util.EnumSet;
/*     */ import java.util.HashMap;
/*     */ import java.util.HashSet;
/*     */ import java.util.Map;
/*     */ import java.util.Objects;
/*     */ import java.util.Set;
/*     */ import java.util.UUID;
/*     */ import net.fabricmc.api.EnvType;
/*     */ import net.fabricmc.fabric.api.entity.event.v1.ServerEntityWorldChangeEvents;
/*     */ import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents;
/*     */ import net.fabricmc.fabric.api.util.TriState;
/*     */ import net.fabricmc.loader.api.FabricLoader;
/*     */ import net.minecraft.class_1297;
/*     */ import net.minecraft.class_2561;
/*     */ import net.minecraft.class_3218;
/*     */ import net.minecraft.class_3222;
/*     */ import net.minecraft.server.MinecraftServer;
/*     */ 
/*     */ 
/*     */ 
/*     */ public class AxiomServer
/*     */ {
/*     */   private static final int ALLOWED_DISPATCH_SENDS_PER_SECOND = 1024;
/*  36 */   public static final Set<UUID> activeAxiomPlayers = new HashSet<>();
/*  37 */   public static final Set<UUID> failedPermissionPlayers = new HashSet<>();
/*  38 */   private static final Map<UUID, Restrictions> playerRestrictions = new HashMap<>();
/*  39 */   private static final Map<UUID, AxiomPermissionSet> playerPermissions = new HashMap<>();
/*  40 */   private static final Object2IntOpenHashMap<UUID> availableDispatchSends = new Object2IntOpenHashMap();
/*     */   
/*     */   public static void register() {
/*  43 */     ServerTickEvents.END_SERVER_TICK.register(minecraftServer -> {
/*     */           Set<UUID> stillActiveAxiomPlayers = new HashSet<>();
/*     */           
/*     */           Set<UUID> stillFailedAxiomPlayers = new HashSet<>();
/*     */           
/*     */           playerPermissions.clear();
/*     */           
/*     */           for (class_3222 player : minecraftServer.method_3760().method_14571()) {
/*     */             if (activeAxiomPlayers.contains(player.method_5667())) {
/*     */               if (!hasPermission(player, AxiomPermission.USE)) {
/*     */                 (new AxiomClientboundEnable(false, null)).send(player);
/*     */                 
/*     */                 failedPermissionPlayers.add(player.method_5667());
/*     */                 
/*     */                 continue;
/*     */               } 
/*     */               
/*     */               stillActiveAxiomPlayers.add(player.method_5667());
/*     */               
/*     */               tickPlayer(player);
/*     */               
/*     */               continue;
/*     */             } 
/*     */             
/*     */             if (failedPermissionPlayers.contains(player.method_5667())) {
/*     */               if (hasPermission(player, AxiomPermission.USE)) {
/*     */                 (new AxiomClientboundRedoHandshake()).send(player);
/*     */                 
/*     */                 failedPermissionPlayers.remove(player.method_5667());
/*     */                 
/*     */                 continue;
/*     */               } 
/*     */               
/*     */               stillFailedAxiomPlayers.add(player.method_5667());
/*     */             } 
/*     */           } 
/*     */           
/*     */           activeAxiomPlayers.retainAll(stillActiveAxiomPlayers);
/*     */           availableDispatchSends.keySet().retainAll(stillActiveAxiomPlayers);
/*     */           playerRestrictions.keySet().retainAll(stillActiveAxiomPlayers);
/*     */           failedPermissionPlayers.retainAll(stillFailedAxiomPlayers);
/*     */         });
/*  85 */     ServerEntityWorldChangeEvents.AFTER_PLAYER_CHANGE_WORLD.register((player, origin, destination) -> {
/*     */           playerPermissions.remove(player.method_5667());
/*     */           playerRestrictions.remove(player.method_5667());
/*     */           availableDispatchSends.removeInt(player.method_5667());
/*     */         });
/*     */   }
/*     */   
/*     */   public static boolean supportsServerBlueprints() {
/*  93 */     return (FabricLoader.getInstance().getEnvironmentType() == EnvType.SERVER);
/*     */   }
/*     */   
/*     */   public static boolean consumeDispatchSends(class_3222 player, int sends, int clientAvailableDispatchSends) {
/*  97 */     int currentSends = availableDispatchSends.getOrDefault(player.method_5667(), 20480);
/*  98 */     currentSends -= sends * 20;
/*  99 */     currentSends = Math.min(currentSends, clientAvailableDispatchSends * 20);
/* 100 */     availableDispatchSends.put(player.method_5667(), currentSends);
/*     */     
/* 102 */     if (currentSends < -20480) {
/* 103 */       player.field_13987.method_52396((class_2561)class_2561.method_43470("You are sending updates too fast!"));
/* 104 */       return false;
/*     */     } 
/* 106 */     return true;
/*     */   }
/*     */   
/*     */   public static void tickPlayer(class_3222 player) {
/*     */     boolean restrictionsChanged;
/* 111 */     if (!availableDispatchSends.containsKey(player.method_5667())) {
/* 112 */       availableDispatchSends.put(player.method_5667(), 20480);
/* 113 */       (new AxiomClientboundUpdateAvailableDispatchSends(1024, 1024)).send(player);
/*     */     } else {
/* 115 */       int previousAllowed20 = availableDispatchSends.getInt(player.method_5667());
/* 116 */       int newAllowed20 = Math.min(20480, previousAllowed20 + 1024);
/* 117 */       availableDispatchSends.put(player.method_5667(), newAllowed20);
/*     */       
/* 119 */       int previousAllowed = previousAllowed20 / 20;
/* 120 */       int newAllowed = newAllowed20 / 20;
/* 121 */       if (previousAllowed != newAllowed) {
/* 122 */         (new AxiomClientboundUpdateAvailableDispatchSends(newAllowed - previousAllowed, 1024)).send(player);
/*     */       }
/*     */     } 
/*     */     
/* 126 */     Restrictions restrictions = calculateRestrictions(player);
/*     */ 
/*     */ 
/*     */     
/* 130 */     if (playerRestrictions.containsKey(player.method_5667())) {
/* 131 */       Restrictions oldRestrictions = playerRestrictions.get(player.method_5667());
/* 132 */       restrictionsChanged = !Objects.equals(restrictions, oldRestrictions);
/*     */     } else {
/* 134 */       restrictionsChanged = true;
/*     */     } 
/*     */     
/* 137 */     if (restrictionsChanged) {
/* 138 */       (new AxiomClientboundRestrictions(restrictions)).send(player);
/* 139 */       playerRestrictions.put(player.method_5667(), restrictions);
/*     */     } 
/*     */   }
/*     */   
/*     */   private static Restrictions calculateRestrictions(class_3222 player) {
/* 144 */     if (player.method_64475(2)) {
/* 145 */       Restrictions restrictions1 = new Restrictions();
/* 146 */       restrictions1.allowedPermissions = EnumSet.of(AxiomPermission.ALL);
/* 147 */       return restrictions1;
/*     */     } 
/*     */     
/* 150 */     AxiomPermissionSet permissionSet = getPermissions(player);
/*     */     
/* 152 */     if (permissionSet.contains(AxiomPermission.ALL)) {
/* 153 */       Restrictions restrictions1 = new Restrictions();
/* 154 */       restrictions1.allowedPermissions = EnumSet.of(AxiomPermission.ALL);
/* 155 */       return restrictions1;
/*     */     } 
/*     */     
/* 158 */     EnumSet<AxiomPermission> allowed = EnumSet.noneOf(AxiomPermission.class);
/* 159 */     EnumSet<AxiomPermission> denied = EnumSet.noneOf(AxiomPermission.class);
/*     */     
/* 161 */     for (AxiomPermission permission : permissionSet.explicitlyAllowed) {
/* 162 */       if (permission.parent != null && permissionSet.explicitlyAllowed.contains(permission.parent)) {
/*     */         continue;
/*     */       }
/* 165 */       allowed.add(permission);
/*     */     } 
/* 167 */     for (AxiomPermission permission : permissionSet.explicitlyDenied) {
/* 168 */       if (permission.parent != null && permissionSet.explicitlyDenied.contains(permission.parent)) {
/*     */         continue;
/*     */       }
/* 171 */       denied.add(permission);
/*     */     } 
/*     */     
/* 174 */     Restrictions restrictions = new Restrictions();
/* 175 */     restrictions.allowedPermissions = allowed;
/* 176 */     restrictions.deniedPermissions = denied;
/* 177 */     return restrictions;
/*     */   }
/*     */ 
/*     */   
/*     */   private static AxiomPermissionSet calculatePermissions(class_3222 player) {
/* 182 */     if (player.method_64475(2)) {
/* 183 */       return AxiomPermissionSet.ALL;
/*     */     }
/*     */     
/* 186 */     checkForFabricPermissionAPI();
/* 187 */     if (permissionCheckMethod == null) {
/* 188 */       return AxiomPermissionSet.NONE;
/*     */     }
/*     */     
/*     */     try {
/* 192 */       EnumSet<AxiomPermission> allowed = EnumSet.noneOf(AxiomPermission.class);
/* 193 */       EnumSet<AxiomPermission> denied = EnumSet.noneOf(AxiomPermission.class);
/*     */       
/* 195 */       for (AxiomPermission permission : AxiomPermission.values()) {
/* 196 */         TriState value = (TriState)permissionCheckMethod.invoke(null, new Object[] { player, permission.name });
/* 197 */         switch (value) { case FALSE:
/* 198 */             denied.add(permission);
/*     */             break;
/*     */           case TRUE:
/* 201 */             allowed.add(permission);
/*     */             break; }
/*     */       
/*     */       } 
/* 205 */       return new AxiomPermissionSet(allowed, denied);
/* 206 */     } catch (Throwable t) {
/* 207 */       Axiom.LOGGER.error("Error when trying to check permission using fabric permission api", t);
/* 208 */       permissionCheckMethod = null;
/* 209 */       return AxiomPermissionSet.NONE;
/*     */     } 
/*     */   }
/*     */   
/*     */   public static boolean isNoPhysicalTrigger(class_3222 serverPlayer) {
/* 214 */     return (canUseAxiom(serverPlayer, AxiomPermission.PLAYER_SETNOPHYSICALTRIGGER) && ((ServerPlayerExt)serverPlayer)
/* 215 */       .axiom$isNoPhysicalTrigger());
/*     */   }
/*     */ 
/*     */   
/*     */   private static boolean checkedForFabricPermissionAPI = false;
/* 220 */   private static Method permissionCheckMethod = null;
/*     */   
/*     */   public static boolean canUseAxiom(class_3222 player) {
/* 223 */     return activeAxiomPlayers.contains(player.method_5667());
/*     */   }
/*     */   
/*     */   public static boolean canUseAxiom(class_3222 player, AxiomPermission axiomPermission) {
/* 227 */     return (activeAxiomPlayers.contains(player.method_5667()) && hasPermission(player, axiomPermission));
/*     */   }
/*     */   
/*     */   private static void checkForFabricPermissionAPI() {
/* 231 */     if (!checkedForFabricPermissionAPI) {
/* 232 */       checkedForFabricPermissionAPI = true;
/*     */       
/*     */       try {
/* 235 */         Class<?> clazz = Class.forName("me.lucko.fabric.api.permissions.v0.Permissions");
/* 236 */         permissionCheckMethod = clazz.getMethod("getPermissionValue", new Class[] { class_1297.class, String.class });
/* 237 */       } catch (Throwable throwable) {}
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public static AxiomPermissionSet getPermissions(class_3222 player) {
/* 243 */     return playerPermissions.computeIfAbsent(player.method_5667(), uuid -> calculatePermissions(player));
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static boolean hasPermission(class_3222 player, AxiomPermission axiomPermission) {
/* 249 */     if (player.method_64475(2)) {
/* 250 */       return true;
/*     */     }
/* 252 */     return getPermissions(player).contains(axiomPermission);
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\AxiomServer.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */