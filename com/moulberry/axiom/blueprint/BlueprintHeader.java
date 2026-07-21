/*    */ package com.moulberry.axiom.blueprint;
/*    */ 
/*    */ public final class BlueprintHeader extends Record {
/*    */   private final int version;
/*    */   private final String name;
/*    */   private final String author;
/*    */   private final List<String> tags;
/*    */   private final float thumbnailYaw;
/*    */   private final float thumbnailPitch;
/*    */   private final boolean lockedThumbnail;
/*    */   private final int blockCount;
/*    */   private final boolean containsAir;
/*    */   public static final int CURRENT_VERSION = 2;
/*    */   
/* 15 */   public BlueprintHeader(int version, String name, String author, List<String> tags, float thumbnailYaw, float thumbnailPitch, boolean lockedThumbnail, int blockCount, boolean containsAir) { this.version = version; this.name = name; this.author = author; this.tags = tags; this.thumbnailYaw = thumbnailYaw; this.thumbnailPitch = thumbnailPitch; this.lockedThumbnail = lockedThumbnail; this.blockCount = blockCount; this.containsAir = containsAir; } public final String toString() { // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> toString : (Lcom/moulberry/axiom/blueprint/BlueprintHeader;)Ljava/lang/String;
/*    */     //   6: areturn
/*    */     // Line number table:
/*    */     //   Java source line number -> byte code offset
/*    */     //   #15	-> 0
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/* 15 */     //   0	7	0	this	Lcom/moulberry/axiom/blueprint/BlueprintHeader; } public int version() { return this.version; } public final int hashCode() { // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lcom/moulberry/axiom/blueprint/BlueprintHeader;)I
/*    */     //   6: ireturn
/*    */     // Line number table:
/*    */     //   Java source line number -> byte code offset
/*    */     //   #15	-> 0
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lcom/moulberry/axiom/blueprint/BlueprintHeader; } public final boolean equals(Object o) { // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lcom/moulberry/axiom/blueprint/BlueprintHeader;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Line number table:
/*    */     //   Java source line number -> byte code offset
/*    */     //   #15	-> 0
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lcom/moulberry/axiom/blueprint/BlueprintHeader;
/* 15 */     //   0	8	1	o	Ljava/lang/Object; } public String name() { return this.name; } public String author() { return this.author; } public List<String> tags() { return this.tags; } public float thumbnailYaw() { return this.thumbnailYaw; } public float thumbnailPitch() { return this.thumbnailPitch; } public boolean lockedThumbnail() { return this.lockedThumbnail; } public int blockCount() { return this.blockCount; } public boolean containsAir() { return this.containsAir; }
/*    */   
/*    */   public BlueprintHeader(String name, String author, List<String> tags, float thumbnailYaw, float thumbnailPitch, boolean lockedThumbnail, int blockCount, boolean containsAir) {
/* 18 */     this(2, name, author, tags, thumbnailYaw, thumbnailPitch, lockedThumbnail, blockCount, containsAir);
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public class_2680 emptyBlockState() {
/* 24 */     if (this.version <= 1) {
/* 25 */       return class_2246.field_10369.method_9564();
/*    */     }
/* 27 */     return class_2246.field_10243.method_9564();
/*    */   }
/*    */ 
/*    */   
/*    */   public void write(class_2540 friendlyByteBuf) {
/* 32 */     friendlyByteBuf.method_10804(2);
/* 33 */     friendlyByteBuf.method_10814(this.name);
/* 34 */     friendlyByteBuf.method_10814(this.author);
/* 35 */     friendlyByteBuf.method_34062(this.tags, class_2540::method_10814);
/* 36 */     friendlyByteBuf.method_53002(this.blockCount);
/* 37 */     friendlyByteBuf.method_52964(this.containsAir);
/*    */   }
/*    */   
/*    */   public static BlueprintHeader read(class_2540 friendlyByteBuf) {
/* 41 */     int version = friendlyByteBuf.method_10816();
/* 42 */     String name = friendlyByteBuf.method_19772();
/* 43 */     String author = friendlyByteBuf.method_19772();
/* 44 */     List<String> tags = friendlyByteBuf.method_34066(class_2540::method_19772);
/* 45 */     int blockCount = friendlyByteBuf.readInt();
/* 46 */     boolean containsAir = friendlyByteBuf.readBoolean();
/* 47 */     return new BlueprintHeader(version, name, author, tags, 0.0F, 0.0F, true, blockCount, containsAir);
/*    */   }
/*    */   
/*    */   public static BlueprintHeader load(class_2487 tag) {
/* 51 */     int version = VersionUtilsNbt.helperCompoundTagGetIntOr(tag, "Version", 0);
/* 52 */     String name = VersionUtilsNbt.helperCompoundTagGetStringOr(tag, "Name", "");
/* 53 */     String author = VersionUtilsNbt.helperCompoundTagGetStringOr(tag, "Author", "");
/* 54 */     float thumbnailYaw = VersionUtilsNbt.helperCompoundTagGetFloatOr(tag, "ThumbnailYaw", 135.0F);
/* 55 */     float thumbnailPitch = VersionUtilsNbt.helperCompoundTagGetFloatOr(tag, "ThumbnailPitch", 30.0F);
/* 56 */     boolean lockedThumbnail = VersionUtilsNbt.helperCompoundTagGetBooleanOr(tag, "LockedThumbnail", false);
/* 57 */     int blockCount = VersionUtilsNbt.helperCompoundTagGetIntOr(tag, "BlockCount", 0);
/* 58 */     boolean containsAir = VersionUtilsNbt.helperCompoundTagGetBooleanOr(tag, "ContainsAir", false);
/*    */     
/* 60 */     List<String> tags = new ArrayList<>();
/* 61 */     for (class_2520 string : NbtHelper.getList(tag, "Tags", 8)) {
/* 62 */       Objects.requireNonNull(tags); VersionUtilsNbt.helperTagAsString(string).ifPresent(tags::add);
/*    */     } 
/*    */     
/* 65 */     return new BlueprintHeader(version, name, author, tags, thumbnailYaw, thumbnailPitch, lockedThumbnail, blockCount, containsAir);
/*    */   }
/*    */   
/*    */   public class_2487 save(class_2487 tag) {
/* 69 */     class_2499 listTag = new class_2499();
/* 70 */     for (String string : this.tags) {
/* 71 */       listTag.add(class_2519.method_23256(string));
/*    */     }
/*    */     
/* 74 */     tag.method_10569("Version", 2);
/* 75 */     tag.method_10582("Name", this.name);
/* 76 */     tag.method_10582("Author", this.author);
/* 77 */     tag.method_10566("Tags", (class_2520)listTag);
/* 78 */     tag.method_10548("ThumbnailYaw", this.thumbnailYaw);
/* 79 */     tag.method_10548("ThumbnailPitch", this.thumbnailPitch);
/* 80 */     tag.method_10556("LockedThumbnail", this.lockedThumbnail);
/* 81 */     tag.method_10569("BlockCount", this.blockCount);
/* 82 */     tag.method_10556("ContainsAir", this.containsAir);
/* 83 */     return tag;
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\blueprint\BlueprintHeader.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */