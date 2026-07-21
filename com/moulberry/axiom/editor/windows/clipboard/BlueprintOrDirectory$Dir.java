/*    */ package com.moulberry.axiom.editor.windows.clipboard;
/*    */ 
/*    */ import java.nio.file.Path;
/*    */ import java.util.Collection;
/*    */ import java.util.Locale;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public final class Dir
/*    */   extends BlueprintOrDirectory
/*    */ {
/*    */   public final BlueprintDirectory blueprintDirectory;
/*    */   
/*    */   public Dir(BlueprintDirectory blueprintDirectory) {
/* 40 */     this.blueprintDirectory = blueprintDirectory;
/*    */   }
/*    */ 
/*    */   
/*    */   public PathWrapper path() {
/* 45 */     return this.blueprintDirectory.path();
/*    */   }
/*    */ 
/*    */   
/*    */   public void path(Path path) {
/* 50 */     this.blueprintDirectory.setPath(new PathWrapper(path, null));
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean nameContainsLower(String string) {
/* 55 */     return this.blueprintDirectory.path().getFileName().toLowerCase(Locale.ROOT).contains(string);
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean containsAllTags(Collection<String> tags) {
/* 60 */     return this.blueprintDirectory.tags().containsAll(tags);
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean equals(Object o) {
/* 65 */     if (this == o) return true; 
/* 66 */     if (o == null || getClass() != o.getClass()) return false; 
/* 67 */     Dir dir = (Dir)o;
/* 68 */     return this.blueprintDirectory.equals(dir.blueprintDirectory);
/*    */   }
/*    */ 
/*    */   
/*    */   public int hashCode() {
/* 73 */     return this.blueprintDirectory.hashCode();
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\editor\windows\clipboard\BlueprintOrDirectory$Dir.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */