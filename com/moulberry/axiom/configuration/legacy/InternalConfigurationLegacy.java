/*    */ package com.moulberry.axiom.configuration.legacy;
/*    */ 
/*    */ import com.moulberry.axiom.configuration.AxiomConfig;
/*    */ import com.moulberry.axiom.editor.EditorWindowType;
/*    */ import com.moulberry.axiom.editor.palette.EditorPalette;
/*    */ import java.util.Collection;
/*    */ import java.util.LinkedHashMap;
/*    */ import java.util.LinkedHashSet;
/*    */ import java.util.List;
/*    */ import java.util.Map;
/*    */ import java.util.Set;
/*    */ import org.spongepowered.configurate.CommentedConfigurationNode;
/*    */ import org.spongepowered.configurate.ConfigurationNode;
/*    */ 
/*    */ class InternalConfigurationLegacy
/*    */   extends LegacyAbstractConfigurationCategory {
/*    */   public long nextUpdateNag;
/*    */   public boolean shownIntroduction;
/*    */   public Set<String> completedTutorials;
/*    */   public List<String> openEditorWindowTypes;
/*    */   public String defaultLayout;
/*    */   public int lastTranslationCount;
/*    */   public float globalScale;
/*    */   public String savedCustomTheme;
/*    */   public boolean showCloseWindowButton;
/*    */   public boolean showToolMaskOpenWarning;
/*    */   public boolean showNon90DegreeRotationWarning;
/*    */   public boolean showQuickReplaceCtrlClickTip;
/*    */   public boolean dockedInventoryWithPalette;
/*    */   public EditorPalette rootEditorPalette;
/*    */   public Map<String, String> customDowngradeSuggestions;
/*    */   
/*    */   public InternalConfigurationLegacy(CommentedConfigurationNode node) {
/* 34 */     super(node);
/* 35 */     this.nextUpdateNag = ((Long)load(Long.class, "nextUpdateNag", Long.valueOf(0L))).longValue();
/* 36 */     this.shownIntroduction = ((Boolean)load(Boolean.class, "shownIntroduction", Boolean.valueOf(false))).booleanValue();
/* 37 */     this.completedTutorials = new LinkedHashSet<>(load((Class)List.class, "completedTutorials", List.of()));
/* 38 */     this.openEditorWindowTypes = load((Class)List.class, "openEditorWindowTypes", EditorWindowType.getOpenByName());
/* 39 */     this.defaultLayout = load(String.class, "defaultLayout", "[Window][###Tools]\nPos=0,0\nSize=300,250\nCollapsed=0\nDockId=0x00000003,0\n\n[Window][###Tool Options]\nPos=0,250\nSize=300,750\nCollapsed=0\nDockId=0x00000004,0\n\n[Window][###Clipboard]\nPos=1700,0\nSize=300,200\nCollapsed=0\nDockId=0x0000000D,0\n\n[Window][###TargetInfo]\nPos=1700,0\nSize=300,200\nCollapsed=0\nDockId=0x0000000D,1\n\n[Window][###Palette]\nPos=1700,200\nSize=300,200\nCollapsed=0\nDockId=0x0000000E,0\n\n[Window][###ActiveBlock]\nPos=1700,400\nSize=300,100\nCollapsed=0\nDockId=0x0000000C,0\n\n[Window][###History]\nPos=1700,500\nSize=300,300\nCollapsed=0\nDockId=0x0000000A,0\n\n[Window][###WorldProperties]\nPos=1700,800\nSize=300,200\nCollapsed=0\nDockId=0x00000008,0\n\n[Docking][Data]\nDockSpace           ID=0x8B93E3BD Window=0xA787BDB4 Pos=0,0 Size=2000,1000 Split=X\nDockNode          ID=0x00000005 Parent=0x8B93E3BD SizeRef=1700,1000 Split=X\n DockNode        ID=0x00000001 Parent=0x00000005 SizeRef=300,1000 Split=Y\n   DockNode      ID=0x00000003 Parent=0x00000001 SizeRef=300,250 Selected=0x80AFE82B\n   DockNode      ID=0x00000004 Parent=0x00000001 SizeRef=300,750 Selected=0xECA27DCB\n DockNode        ID=0x00000002 Parent=0x00000005 SizeRef=1400,1000 CentralNode=1 Selected=0x1F1A625A\nDockNode          ID=0x00000006 Parent=0x8B93E3BD SizeRef=300,1000 Split=Y Selected=0x34064FA7\n DockNode        ID=0x00000007 Parent=0x00000006 SizeRef=300,800 Split=Y Selected=0x34064FA7\n   DockNode      ID=0x00000009 Parent=0x00000007 SizeRef=300,500 Split=Y Selected=0x34064FA7\n     DockNode    ID=0x0000000B Parent=0x00000009 SizeRef=300,400 Split=Y Selected=0x34064FA7\n       DockNode  ID=0x0000000D Parent=0x0000000B SizeRef=300,200 Selected=0x34064FA7\n       DockNode  ID=0x0000000E Parent=0x0000000B SizeRef=300,200 Selected=0x1E514AEA\n     DockNode    ID=0x0000000C Parent=0x00000009 SizeRef=300,100 Selected=0x1D216E21\n   DockNode      ID=0x0000000A Parent=0x00000007 SizeRef=300,300 Selected=0xFE0E9DDF\n DockNode        ID=0x00000008 Parent=0x00000006 SizeRef=300,200 Selected=0x602D8B84");
/* 40 */     this.lastTranslationCount = ((Number)load(Number.class, "lastTranslationCount", Integer.valueOf(0))).intValue();
/* 41 */     this.globalScale = ((Number)load(Number.class, "globalScale", Float.valueOf(1.0F))).floatValue();
/* 42 */     this.savedCustomTheme = load(String.class, "savedCustomTheme", "");
/* 43 */     this.showCloseWindowButton = ((Boolean)load(Boolean.class, "showCloseWindowButton", Boolean.valueOf(false))).booleanValue();
/* 44 */     this.showToolMaskOpenWarning = ((Boolean)load(Boolean.class, "showToolMaskOpenWarning", Boolean.valueOf(true))).booleanValue();
/* 45 */     this.showNon90DegreeRotationWarning = ((Boolean)load(Boolean.class, "showNon90DegreeRotationWarning", Boolean.valueOf(true))).booleanValue();
/* 46 */     this.showQuickReplaceCtrlClickTip = ((Boolean)load(Boolean.class, "showQuickReplaceCtrlClickTip", Boolean.valueOf(true))).booleanValue();
/* 47 */     this.dockedInventoryWithPalette = ((Boolean)load(Boolean.class, "dockedInventoryWithPalette", Boolean.valueOf(false))).booleanValue();
/*    */     
/* 49 */     CommentedConfigurationNode rootEditorPaletteNode = (CommentedConfigurationNode)this.node.node(new Object[] { "rootEditorPalette" });
/*    */     try {
/* 51 */       this.rootEditorPalette = EditorPalette.loadFromLegacyConfig("", (ConfigurationNode)rootEditorPaletteNode);
/* 52 */     } catch (Exception e) {
/* 53 */       this.rootEditorPalette = new EditorPalette("");
/*    */     } 
/*    */     
/* 56 */     List<String> customDowngradeSuggestions = load((Class)List.class, "customDowngradeSuggestions", List.of());
/* 57 */     this.customDowngradeSuggestions = new LinkedHashMap<>();
/* 58 */     for (String suggestion : customDowngradeSuggestions) {
/* 59 */       String[] split = suggestion.split("->");
/* 60 */       if (split.length == 2) {
/* 61 */         this.customDowngradeSuggestions.put(split[0], split[1]);
/*    */       }
/*    */     } 
/*    */   }
/*    */ 
/*    */   
/*    */   public void applyToNewConfiguration(AxiomConfig newConfiguration) {
/* 68 */     newConfiguration.internal.nextUpdateNag = this.nextUpdateNag;
/* 69 */     newConfiguration.internal.shownIntroduction = this.shownIntroduction;
/* 70 */     newConfiguration.internal.completedTutorials = this.completedTutorials;
/* 71 */     newConfiguration.internal.openEditorWindowTypes = this.openEditorWindowTypes;
/* 72 */     newConfiguration.internal.defaultLayout = this.defaultLayout;
/* 73 */     newConfiguration.internal.lastTranslationCount = this.lastTranslationCount;
/* 74 */     newConfiguration.internal.globalScale = this.globalScale;
/* 75 */     newConfiguration.internal.savedCustomTheme = this.savedCustomTheme;
/* 76 */     newConfiguration.internal.showCloseWindowButton = this.showCloseWindowButton;
/* 77 */     newConfiguration.internal.showToolMaskOpenWarning = this.showToolMaskOpenWarning;
/* 78 */     newConfiguration.internal.showNon90DegreeRotationWarning = this.showNon90DegreeRotationWarning;
/* 79 */     newConfiguration.internal.showQuickReplaceCtrlClickTip = this.showQuickReplaceCtrlClickTip;
/* 80 */     newConfiguration.internal.dockedInventoryWithPalette = this.dockedInventoryWithPalette;
/* 81 */     newConfiguration.internal.rootEditorPalette = this.rootEditorPalette;
/* 82 */     newConfiguration.internal.customDowngradeSuggestions = this.customDowngradeSuggestions;
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\configuration\legacy\InternalConfigurationLegacy.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */