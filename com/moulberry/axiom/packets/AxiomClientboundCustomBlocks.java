/*     */ package com.moulberry.axiom.packets;
/*     */ import com.moulberry.axiom.custom_blocks.ServerCustomBlocks;
/*     */ import com.moulberry.axiom.custom_blocks.StringProperty;
/*     */ import com.moulberry.axiom.utils.NetworkHelper;
/*     */ import java.util.ArrayList;
/*     */ import java.util.HashMap;
/*     */ import java.util.HashSet;
/*     */ import java.util.List;
/*     */ import java.util.Map;
/*     */ import java.util.Set;
/*     */ import net.minecraft.class_1799;
/*     */ import net.minecraft.class_2248;
/*     */ import net.minecraft.class_2540;
/*     */ import net.minecraft.class_2680;
/*     */ import net.minecraft.class_2741;
/*     */ import net.minecraft.class_2754;
/*     */ import net.minecraft.class_2758;
/*     */ import net.minecraft.class_2769;
/*     */ import net.minecraft.class_2960;
/*     */ import net.minecraft.class_3542;
/*     */ import net.minecraft.class_7923;
/*     */ 
/*     */ public class AxiomClientboundCustomBlocks implements AxiomClientboundPacket {
/*  24 */   private static final class_2960 IDENTIFIER = class_2960.method_60654("axiom:custom_blocks");
/*     */   private final List<CustomBlockEntry> customBlockEntries;
/*     */   
/*     */   public AxiomClientboundCustomBlocks(List<CustomBlockEntry> customBlockEntries) {
/*  28 */     this.customBlockEntries = List.copyOf(customBlockEntries);
/*     */   }
/*     */   
/*     */   public AxiomClientboundCustomBlocks(class_2540 friendlyByteBuf) {
/*  32 */     this.customBlockEntries = friendlyByteBuf.method_34066(CustomBlockEntry::read);
/*     */   }
/*     */ 
/*     */   
/*     */   public class_2960 packetIdentifier() {
/*  37 */     return IDENTIFIER;
/*     */   }
/*     */ 
/*     */   
/*     */   public void write(class_2540 friendlyByteBuf) {
/*  42 */     friendlyByteBuf.method_34062(this.customBlockEntries, CustomBlockEntry::write);
/*     */   }
/*     */ 
/*     */   
/*     */   public void handle(class_310 client, class_5455 registryAccess) {
/*  47 */     ServerCustomBlocks.clearRegisteredCustomBlocks();
/*  48 */     for (CustomBlockEntry customBlockEntry : this.customBlockEntries) {
/*     */       try {
/*  50 */         ServerCustomBlocks.registerCustomBlock(customBlockEntry.id, customBlockEntry.translationKey, customBlockEntry.properties, customBlockEntry.blockStates, customBlockEntry.pickBlockStack, false, !customBlockEntry.doNormalInteractions, true, customBlockEntry.updaters, true, 
/*     */ 
/*     */             
/*  53 */             Map.of(), Map.of(), Map.of(), Map.of());
/*  54 */       } catch (Exception e) {
/*  55 */         if (FabricLoader.getInstance().isDevelopmentEnvironment()) {
/*  56 */           throw e;
/*     */         }
/*  58 */         Axiom.LOGGER.error("Failed to register custom block", e);
/*     */       } 
/*     */     } 
/*     */     
/*  62 */     ServerCustomBlocks.update();
/*     */   }
/*     */   
/*     */   public static void register() {
/*  66 */     AxiomClientboundPacket.register(IDENTIFIER, AxiomClientboundCustomBlocks::new);
/*     */   }
/*     */   public static final class CustomBlockEntry extends Record { private final class_2960 id; private final String translationKey; private final class_1799 pickBlockStack; private final boolean doNormalInteractions; private final List<class_2769<?>> properties; private final List<class_2960> updaters; private final List<class_2680> blockStates;
/*  69 */     public CustomBlockEntry(class_2960 id, String translationKey, class_1799 pickBlockStack, boolean doNormalInteractions, List<class_2769<?>> properties, List<class_2960> updaters, List<class_2680> blockStates) { this.id = id; this.translationKey = translationKey; this.pickBlockStack = pickBlockStack; this.doNormalInteractions = doNormalInteractions; this.properties = properties; this.updaters = updaters; this.blockStates = blockStates; } public final String toString() { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> toString : (Lcom/moulberry/axiom/packets/AxiomClientboundCustomBlocks$CustomBlockEntry;)Ljava/lang/String;
/*     */       //   6: areturn
/*     */       // Line number table:
/*     */       //   Java source line number -> byte code offset
/*     */       //   #69	-> 0
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*  69 */       //   0	7	0	this	Lcom/moulberry/axiom/packets/AxiomClientboundCustomBlocks$CustomBlockEntry; } public class_2960 id() { return this.id; } public final int hashCode() { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> hashCode : (Lcom/moulberry/axiom/packets/AxiomClientboundCustomBlocks$CustomBlockEntry;)I
/*     */       //   6: ireturn
/*     */       // Line number table:
/*     */       //   Java source line number -> byte code offset
/*     */       //   #69	-> 0
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lcom/moulberry/axiom/packets/AxiomClientboundCustomBlocks$CustomBlockEntry; } public final boolean equals(Object o) { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: aload_1
/*     */       //   2: <illegal opcode> equals : (Lcom/moulberry/axiom/packets/AxiomClientboundCustomBlocks$CustomBlockEntry;Ljava/lang/Object;)Z
/*     */       //   7: ireturn
/*     */       // Line number table:
/*     */       //   Java source line number -> byte code offset
/*     */       //   #69	-> 0
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	8	0	this	Lcom/moulberry/axiom/packets/AxiomClientboundCustomBlocks$CustomBlockEntry;
/*  69 */       //   0	8	1	o	Ljava/lang/Object; } public String translationKey() { return this.translationKey; } public class_1799 pickBlockStack() { return this.pickBlockStack; } public boolean doNormalInteractions() { return this.doNormalInteractions; } public List<class_2769<?>> properties() { return this.properties; } public List<class_2960> updaters() { return this.updaters; } public List<class_2680> blockStates() { return this.blockStates; }
/*     */     
/*     */     public static CustomBlockEntry read(class_2540 friendlyByteBuf) {
/*  72 */       class_2960 id = friendlyByteBuf.method_10810();
/*  73 */       String translationKey = friendlyByteBuf.method_19772();
/*  74 */       class_1799 pickBlockStack = NetworkHelper.readItemStack(friendlyByteBuf);
/*  75 */       boolean doNormalInteractions = friendlyByteBuf.readBoolean();
/*  76 */       List<class_2769<?>> properties = friendlyByteBuf.method_34066(AxiomClientboundCustomBlocks::readProperty);
/*  77 */       List<class_2960> updaters = friendlyByteBuf.method_34066(class_2540::method_10810);
/*  78 */       List<class_2680> blockStates = friendlyByteBuf.method_34066(NetworkHelper::readBlockState);
/*     */       
/*  80 */       return new CustomBlockEntry(id, translationKey, pickBlockStack, doNormalInteractions, properties, updaters, blockStates);
/*     */     }
/*     */     
/*     */     public static void write(class_2540 friendlyByteBuf, CustomBlockEntry entry) {
/*  84 */       friendlyByteBuf.method_10812(entry.id);
/*  85 */       friendlyByteBuf.method_10814(entry.translationKey);
/*  86 */       NetworkHelper.writeItemStack(friendlyByteBuf, entry.pickBlockStack);
/*  87 */       friendlyByteBuf.method_52964(entry.doNormalInteractions);
/*  88 */       friendlyByteBuf.method_34062(entry.properties, AxiomClientboundCustomBlocks::writeProperty);
/*  89 */       friendlyByteBuf.method_34062(entry.updaters, class_2540::method_10812);
/*  90 */       friendlyByteBuf.method_34062(entry.blockStates, NetworkHelper::writeBlockState);
/*     */     } }
/*     */ 
/*     */   
/*  94 */   private static Map<String, Map<List<String>, class_2754<?>>> allEnumProperties = null;
/*     */   
/*  96 */   private static class_2754<?> findEnumProperty(String name, List<String> values) { if (allEnumProperties == null) {
/*  97 */       allEnumProperties = new LinkedHashMap<>();
/*     */       
/*  99 */       for (class_2248 block : class_7923.field_41175) {
/*     */         
/* 101 */         label29: for (class_2769<?> property : (Iterable<class_2769<?>>)block.method_9595().method_11659()) {
/*     */           try {
/* 103 */             if (property instanceof class_2754) { class_2754<?> enumProperty = (class_2754)property;
/* 104 */               Map<List<String>, class_2754<?>> map = allEnumProperties.computeIfAbsent(enumProperty.method_11899(), k -> new HashMap<>());
/* 105 */               List possibleValues = enumProperty.method_11898();
/* 106 */               List<String> allKeys = new ArrayList<>(possibleValues.size());
/* 107 */               for (Enum<?> possibleValue : (Iterable<Enum<?>>)possibleValues) {
/* 108 */                 if (possibleValue instanceof class_3542) { class_3542 stringRepresentable = (class_3542)possibleValue;
/*     */ 
/*     */                   
/* 111 */                   allKeys.add(stringRepresentable.method_15434()); continue; }
/*     */                  continue label29;
/* 113 */               }  map.put(allKeys, enumProperty); }
/*     */           
/* 115 */           } catch (Exception exception) {}
/*     */         } 
/*     */       } 
/*     */     } 
/* 119 */     Map<List<String>, class_2754<?>> properties = allEnumProperties.get(name);
/* 120 */     if (properties == null) {
/* 121 */       return null;
/*     */     }
/* 123 */     return properties.get(values); } public static class_2769<?> readProperty(class_2540 friendlyByteBuf) { String name; int min; List<String> values; int max;
/*     */     Set<String> seenValues;
/*     */     int i;
/*     */     class_2754<?> namedProperty;
/* 127 */     byte type = friendlyByteBuf.readByte();
/* 128 */     switch (type) { default:
/* 129 */         throw new RuntimeException("Unknown property type: " + type);
/*     */       case 0:
/* 131 */         name = friendlyByteBuf.method_19772();
/*     */ 
/*     */       
/*     */       case 1:
/* 135 */         name = friendlyByteBuf.method_19772();
/* 136 */         min = friendlyByteBuf.readInt();
/* 137 */         max = friendlyByteBuf.readInt();
/*     */ 
/*     */       
/*     */       case 2:
/* 141 */         name = friendlyByteBuf.method_19772();
/* 142 */         values = friendlyByteBuf.method_34066(class_2540::method_19772);
/*     */         
/* 144 */         if (values.size() < 2) {
/* 145 */           throw new IllegalArgumentException("Size of list must be greater than 1");
/*     */         }
/*     */         
/* 148 */         seenValues = new HashSet<>();
/* 149 */         for (i = 0; i < values.size(); i++) {
/* 150 */           String value = ((String)values.get(i)).toLowerCase(Locale.ROOT);
/* 151 */           values.set(i, value);
/* 152 */           if (seenValues.contains(value)) {
/* 153 */             throw new IllegalArgumentException("Duplicate property name: " + value);
/*     */           }
/* 155 */           seenValues.add(value);
/*     */         } 
/*     */         
/* 158 */         namedProperty = findEnumProperty(name, values);
/* 159 */         return (namedProperty != null) ? 
/* 160 */           (class_2769<?>)namedProperty : 
/*     */ 
/*     */           
/* 163 */           (class_2769<?>)new StringProperty(name, values);
/*     */       case 3: 
/*     */       case 4: 
/*     */       case 5: 
/*     */       case 6: 
/*     */       case 7: 
/*     */       case 8: 
/*     */       case 9: 
/*     */       case 10: 
/*     */       case 11: 
/*     */       case 12: 
/*     */       case 13: 
/*     */       case 14: 
/*     */       case 15:
/* 177 */         break; }  return (class_2769<?>)class_2741.field_28062; }
/*     */ 
/*     */ 
/*     */   
/*     */   public static void writeProperty(class_2540 friendlyByteBuf, class_2769<?> property) {
/* 182 */     if (property == class_2741.field_12496)
/* 183 */     { friendlyByteBuf.method_52997(3); }
/* 184 */     else if (property == class_2741.field_12529)
/* 185 */     { friendlyByteBuf.method_52997(4); }
/* 186 */     else if (property == class_2741.field_12525)
/* 187 */     { friendlyByteBuf.method_52997(5); }
/* 188 */     else if (property == class_2741.field_12481)
/* 189 */     { friendlyByteBuf.method_52997(6); }
/* 190 */     else if (property == class_2741.field_12519)
/* 191 */     { friendlyByteBuf.method_52997(7); }
/* 192 */     else if (property == class_2741.field_12546)
/* 193 */     { friendlyByteBuf.method_52997(8); }
/* 194 */     else if (property == class_2741.field_12489)
/* 195 */     { friendlyByteBuf.method_52997(9); }
/* 196 */     else if (property == class_2741.field_12487)
/* 197 */     { friendlyByteBuf.method_52997(10); }
/* 198 */     else if (property == class_2741.field_12540)
/* 199 */     { friendlyByteBuf.method_52997(11); }
/* 200 */     else if (property == class_2741.field_12527)
/* 201 */     { friendlyByteBuf.method_52997(12); }
/* 202 */     else if (property == class_2741.field_12508)
/* 203 */     { friendlyByteBuf.method_52997(13); }
/* 204 */     else if (property == class_2741.field_12518)
/* 205 */     { friendlyByteBuf.method_52997(14); }
/* 206 */     else if (property == class_2741.field_28062)
/* 207 */     { friendlyByteBuf.method_52997(15); }
/* 208 */     else if (property instanceof net.minecraft.class_2746)
/* 209 */     { friendlyByteBuf.method_52997(0);
/* 210 */       friendlyByteBuf.method_10814(property.method_11899()); }
/* 211 */     else if (property instanceof class_2758) { class_2758 integerProperty = (class_2758)property;
/* 212 */       friendlyByteBuf.method_52997(1);
/* 213 */       friendlyByteBuf.method_10814(property.method_11899());
/* 214 */       friendlyByteBuf.method_53002(integerProperty.field_37655);
/* 215 */       friendlyByteBuf.method_53002(integerProperty.field_37656); }
/* 216 */     else if (property instanceof StringProperty) { StringProperty stringProperty = (StringProperty)property;
/* 217 */       friendlyByteBuf.method_52997(2);
/* 218 */       friendlyByteBuf.method_10814(property.method_11899());
/* 219 */       friendlyByteBuf.method_34062(stringProperty.method_11898(), class_2540::method_10814); }
/* 220 */     else if (property instanceof class_2754) { class_2754<?> enumProperty = (class_2754)property;
/* 221 */       friendlyByteBuf.method_52997(2);
/* 222 */       friendlyByteBuf.method_10814(property.method_11899());
/* 223 */       friendlyByteBuf.method_34062(enumProperty.method_11898(), (buf, e) -> buf.method_10814(((class_3542)e).method_15434())); }
/*     */     else
/* 225 */     { throw new UnsupportedOperationException("Unknown property type: " + String.valueOf(property.getClass())); }
/*     */   
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\packets\AxiomClientboundCustomBlocks.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */