/*    */ package com.moulberry.axiom.editor.tutorial;
/*    */ 
/*    */ import com.moulberry.axiom.editor.EditorWindowType;
/*    */ import com.moulberry.axiom.tools.ToolManager;
/*    */ import com.moulberry.axiom.tools.rock.RockTool;
/*    */ import org.jetbrains.annotations.Nullable;
/*    */ 
/*    */ 
/*    */ 
/*    */ public class TutorialManager
/*    */ {
/* 12 */   private static TutorialStage currentStage = null;
/*    */   
/*    */   public static void reset(Tutorial tutorial) {
/* 15 */     tutorial.uncomplete();
/* 16 */     Tutorial.INTRODUCTION.initiateIfNotCompleted();
/*    */   }
/*    */   
/*    */   public static void skip() {
/* 20 */     for (Tutorial tutorial : Tutorial.values()) {
/* 21 */       tutorial.complete();
/*    */     }
/* 23 */     setStage(null);
/*    */   }
/*    */   
/*    */   public static void initialize() {
/* 27 */     Tutorial.INTRODUCTION.initiateIfNotCompleted();
/*    */   }
/*    */   
/*    */   public static void setStage(TutorialStage tutorialStage) {
/* 31 */     currentStage = tutorialStage;
/*    */   }
/*    */   @Nullable
/*    */   public static TutorialStage getCurrentStage() {
/* 35 */     return currentStage;
/*    */   }
/*    */   @Nullable
/*    */   public static EditorWindowType getCurrentStageLinkedWindow() {
/* 39 */     if (currentStage == null) return null; 
/* 40 */     return currentStage.getLinkedWindow();
/*    */   }
/*    */   
/*    */   public static void nextTutorialStage() {
/* 44 */     TutorialStage nextStage = currentStage.getNextStage();
/*    */     
/* 46 */     if (nextStage == null) {
/* 47 */       currentStage.getTutorial().complete();
/* 48 */       currentStage = null;
/*    */     } else {
/* 50 */       currentStage = nextStage;
/* 51 */       if (currentStage == TutorialStage.TOOL_OPTIONS && !ToolManager.isToolActive()) {
/* 52 */         ToolManager.setTool(RockTool.class);
/* 53 */         ToolManager.setToolSelected(true);
/*    */       } 
/*    */     } 
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\editor\tutorial\TutorialManager.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */