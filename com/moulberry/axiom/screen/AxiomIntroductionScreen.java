/*     */ package com.moulberry.axiom.screen;
/*     */ import com.moulberry.axiom.Axiom;
/*     */ import com.moulberry.axiom.configuration.FlightDirection;
/*     */ import com.moulberry.axiom.editor.keybinds.KeybindDefaults;
/*     */ import java.util.Objects;
/*     */ import net.minecraft.class_124;
/*     */ import net.minecraft.class_2561;
/*     */ import net.minecraft.class_310;
/*     */ import net.minecraft.class_332;
/*     */ import net.minecraft.class_3532;
/*     */ import net.minecraft.class_364;
/*     */ import net.minecraft.class_4185;
/*     */ import net.minecraft.class_437;
/*     */ import net.minecraft.class_5244;
/*     */ import net.minecraft.class_5250;
/*     */ import net.minecraft.class_5489;
/*     */ 
/*     */ public class AxiomIntroductionScreen extends class_437 {
/*  19 */   private class_5489 message = class_5489.field_26528;
/*  20 */   private class_4185 vanillaFlight = null;
/*  21 */   private class_4185 enhancedFlight = null;
/*     */   
/*     */   public AxiomIntroductionScreen() {
/*  24 */     super((class_2561)class_2561.method_43470("Welcome to Axiom").method_27692(class_124.field_1054));
/*     */   }
/*     */ 
/*     */   
/*     */   protected void method_25426() {
/*  29 */     super.method_25426();
/*  30 */     initStage1();
/*     */   }
/*     */ 
/*     */   
/*     */   protected void method_37067() {
/*  35 */     super.method_37067();
/*  36 */     this.vanillaFlight = null;
/*  37 */     this.enhancedFlight = null;
/*     */   }
/*     */   
/*     */   private class_2561 keybind(String id) {
/*  41 */     return (class_2561)class_2561.method_43473()
/*  42 */       .method_27693("[")
/*  43 */       .method_10852((class_2561)class_2561.method_43472(id))
/*  44 */       .method_27693("]").method_27692(class_124.field_1060);
/*     */   }
/*     */   
/*     */   private void initStage1() {
/*  48 */     method_37067();
/*     */     
/*  50 */     class_5250 class_52501 = class_2561.method_43470("Builder Mode").method_27692(class_124.field_1076);
/*  51 */     class_5250 class_52502 = class_2561.method_43470("Editor Mode").method_27692(class_124.field_1076);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*  60 */     class_5250 class_52503 = class_2561.method_43473().method_27693("It seems like this is your first time...\n\n").method_27693("To access the ").method_10852((class_2561)class_52501).method_27693(" menu, hold ").method_10852(keybind("axiom.keybind.context")).method_27693("\n").method_27693("To open/close the ").method_10852((class_2561)class_52502).method_27693(", press ").method_10852(keybind("axiom.keybind.toggle_editor_ui")).method_27693("\n\n").method_27693("To view this introduction again, run ").method_10852((class_2561)class_2561.method_43470("/axiomintro").method_27692(class_124.field_1054)).method_27693("\n").method_27693("To view Axiom's web documentation, run ").method_10852((class_2561)class_2561.method_43470("/axiomdocs").method_27692(class_124.field_1054)).method_27693("\n").method_27693("To open Axiom's config documentation, run ").method_10852((class_2561)class_2561.method_43470("/axiomconfig").method_27692(class_124.field_1054)).method_27693("\n\n").method_27693("Would you like to run through a quick introduction?");
/*     */     
/*  62 */     this.message = class_5489.method_30890(this.field_22793, (class_2561)class_52503, this.field_22789 - 50);
/*  63 */     Objects.requireNonNull(this.field_22793); int buttonY = this.message.method_30887() * 9;
/*  64 */     int clampedY = class_3532.method_15340(90 + buttonY + 12, this.field_22790 / 6 + 96, this.field_22790 - 24);
/*     */     
/*  66 */     class_4185.class_4241 cancel = button -> class_310.method_1551().method_1507(null);
/*  67 */     class_4185.class_4241 proceed = button -> initStage2();
/*     */     
/*  69 */     method_37063((class_364)class_4185.method_46430(class_5244.field_24335, cancel).method_46434((this.field_22789 - 150) / 2, clampedY, 74, 20).method_46431());
/*  70 */     method_37063((class_364)class_4185.method_46430(class_5244.field_41873, proceed).method_46434((this.field_22789 - 150) / 2 + 76, clampedY, 74, 20).method_46431());
/*     */   }
/*     */   
/*     */   private void initStage2() {
/*  74 */     method_37067();
/*     */     
/*  76 */     class_5250 class_52501 = class_2561.method_43470("Editor Mode").method_27692(class_124.field_1076);
/*  77 */     class_5250 class_52502 = class_2561.method_43470("Builder Tools").method_27692(class_124.field_1065);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*  84 */     class_5250 class_52503 = class_2561.method_43473().method_10852((class_2561)class_52502).method_27693("\n\n").method_27693("These tools are simple and are intended to ease structural/small scale building where use of the more powerful ").method_10852((class_2561)class_52501).method_27693(" is too slow\n\n").method_27693("To start using the tools, scroll to the 10th slot or press ").method_10852(keybind("axiom.keybind.builder_tool_slot")).method_27693("\n").method_27693("To swap to a different tool, hold ").method_10852(keybind("axiom.keybind.context")).method_27693(" and scroll");
/*     */     
/*  86 */     this.message = class_5489.method_30890(this.field_22793, (class_2561)class_52503, this.field_22789 - 50);
/*  87 */     Objects.requireNonNull(this.field_22793); int buttonY = this.message.method_30887() * 9;
/*  88 */     int clampedY = class_3532.method_15340(90 + buttonY + 12, this.field_22790 / 6 + 96, this.field_22790 - 24);
/*     */     
/*  90 */     class_4185.class_4241 cancel = button -> initStage1();
/*  91 */     class_4185.class_4241 proceed = button -> initStage3();
/*     */     
/*  93 */     method_37063((class_364)class_4185.method_46430(class_5244.field_24339, cancel).method_46434((this.field_22789 - 150) / 2, clampedY, 74, 20).method_46431());
/*  94 */     method_37063((class_364)class_4185.method_46430(class_5244.field_41873, proceed).method_46434((this.field_22789 - 150) / 2 + 76, clampedY, 74, 20).method_46431());
/*     */   }
/*     */   
/*     */   private void initStage3() {
/*  98 */     method_37067();
/*     */     
/* 100 */     class_5250 class_52501 = class_2561.method_43470("Builder Mode").method_27692(class_124.field_1076);
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 105 */     class_5250 class_52502 = class_2561.method_43473().method_27693("Would you like to try Enhanced Flight?\n").method_27693("Enhanced Flight changes flight direction to be 3D and removes momentum\n").method_27693("You can always adjust the flight settings in the ").method_10852((class_2561)class_52501).method_27693(" toolbox later");
/*     */     
/* 107 */     this.message = class_5489.method_30890(this.field_22793, (class_2561)class_52502, this.field_22789 - 50);
/* 108 */     Objects.requireNonNull(this.field_22793); int buttonY = this.message.method_30887() * 9;
/* 109 */     int clampedY = class_3532.method_15340(90 + buttonY + 12, this.field_22790 / 6 + 96, this.field_22790 - 24);
/*     */     
/* 111 */     class_4185.class_4241 vanilla = button -> {
/*     */         Axiom.configuration.movement.flightMomentum = 100;
/*     */         Axiom.configuration.movement.flightDirection = FlightDirection.HORIZONTAL;
/*     */       };
/* 115 */     class_4185.class_4241 enhanced = button -> {
/*     */         Axiom.configuration.movement.flightMomentum = 0;
/*     */         
/*     */         Axiom.configuration.movement.flightDirection = FlightDirection.CAMERA;
/*     */       };
/* 120 */     this.vanillaFlight = (class_4185)method_37063((class_364)class_4185.method_46430((class_2561)class_2561.method_43470("Vanilla"), vanilla)
/* 121 */         .method_46434((this.field_22789 - 150) / 2, clampedY, 74, 20).method_46431());
/* 122 */     this.enhancedFlight = (class_4185)method_37063((class_364)class_4185.method_46430((class_2561)class_2561.method_43470("Enhanced"), enhanced)
/* 123 */         .method_46434((this.field_22789 - 150) / 2 + 76, clampedY, 74, 20).method_46431());
/*     */     
/* 125 */     class_4185.class_4241 back = button -> initStage2();
/* 126 */     class_4185.class_4241 proceed = button -> initStage4();
/*     */     
/* 128 */     method_37063((class_364)class_4185.method_46430(class_5244.field_24339, back)
/* 129 */         .method_46434((this.field_22789 - 150) / 2, clampedY + 42, 74, 20).method_46431());
/* 130 */     method_37063((class_364)class_4185.method_46430(class_5244.field_41873, proceed)
/* 131 */         .method_46434((this.field_22789 - 150) / 2 + 76, clampedY + 42, 74, 20).method_46431());
/*     */   }
/*     */   
/*     */   private void initStage4() {
/* 135 */     method_37067();
/*     */     
/* 137 */     class_5250 class_52501 = class_2561.method_43470("Editor Mode").method_27692(class_124.field_1076);
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 142 */     class_5250 class_52502 = class_2561.method_43473().method_10852((class_2561)class_52501).method_27693(" default keybinds\n\n").method_27693("Would you like to use the default Axiom keybinds or Blender-like keybinds?\n").method_27693("You can always adjust the keybinds later in the ").method_10852((class_2561)class_52501).method_27693(" through Help > Keybinds");
/*     */     
/* 144 */     this.message = class_5489.method_30890(this.field_22793, (class_2561)class_52502, this.field_22789 - 50);
/* 145 */     Objects.requireNonNull(this.field_22793); int buttonY = this.message.method_30887() * 9;
/* 146 */     int clampedY = class_3532.method_15340(90 + buttonY + 12, this.field_22790 / 6 + 96, this.field_22790 - 24);
/*     */     
/* 148 */     class_4185.class_4241 axiomDefaults = button -> KeybindDefaults.loadAxiom();
/* 149 */     class_4185.class_4241 blenderLike = button -> KeybindDefaults.loadBlender();
/*     */     
/* 151 */     method_37063((class_364)class_4185.method_46430((class_2561)class_2561.method_43470("Axiom Default"), axiomDefaults)
/* 152 */         .method_46434((this.field_22789 - 150) / 2, clampedY, 74, 20).method_46431());
/* 153 */     method_37063((class_364)class_4185.method_46430((class_2561)class_2561.method_43470("Blender-like"), blenderLike)
/* 154 */         .method_46434((this.field_22789 - 150) / 2 + 76, clampedY, 74, 20).method_46431());
/*     */     
/* 156 */     class_4185.class_4241 back = button -> initStage3();
/* 157 */     class_4185.class_4241 proceed = button -> initStage5();
/*     */     
/* 159 */     method_37063((class_364)class_4185.method_46430(class_5244.field_24339, back)
/* 160 */         .method_46434((this.field_22789 - 150) / 2, clampedY + 42, 74, 20).method_46431());
/* 161 */     method_37063((class_364)class_4185.method_46430(class_5244.field_41873, proceed)
/* 162 */         .method_46434((this.field_22789 - 150) / 2 + 76, clampedY + 42, 74, 20).method_46431());
/*     */   }
/*     */   
/*     */   private void initStage5() {
/* 166 */     method_37067();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 172 */     class_5250 class_5250 = class_2561.method_43473().method_10852((class_2561)class_2561.method_43470("That's it for this short introduction!").method_27692(class_124.field_1065)).method_27693("\n\n").method_27693("I hope you enjoy using Axiom\n\n").method_27693("To view this introduction again, run ").method_10852((class_2561)class_2561.method_43470("/axiomintro").method_27692(class_124.field_1054)).method_27693("\n").method_27693("To view Axiom's web documentation, run ").method_10852((class_2561)class_2561.method_43470("/axiomdocs").method_27692(class_124.field_1054));
/*     */     
/* 174 */     this.message = class_5489.method_30890(this.field_22793, (class_2561)class_5250, this.field_22789 - 50);
/* 175 */     Objects.requireNonNull(this.field_22793); int buttonY = this.message.method_30887() * 9;
/* 176 */     int clampedY = class_3532.method_15340(90 + buttonY + 12, this.field_22790 / 6 + 96, this.field_22790 - 24);
/*     */     
/* 178 */     class_4185.class_4241 back = button -> initStage4();
/* 179 */     class_4185.class_4241 done = button -> class_310.method_1551().method_1507(null);
/*     */     
/* 181 */     method_37063((class_364)class_4185.method_46430(class_5244.field_24339, back).method_46434((this.field_22789 - 150) / 2, clampedY, 74, 20).method_46431());
/* 182 */     method_37063((class_364)class_4185.method_46430(class_5244.field_24334, done).method_46434((this.field_22789 - 150) / 2 + 76, clampedY, 74, 20).method_46431());
/*     */   }
/*     */ 
/*     */   
/*     */   public void method_25394(class_332 guiGraphics, int mouseX, int mouseY, float partialTick) {
/* 187 */     int flightMomentum = Axiom.configuration.movement.flightMomentum;
/* 188 */     FlightDirection flightDirection = Axiom.configuration.movement.flightDirection;
/*     */     
/* 190 */     if (this.vanillaFlight != null) {
/* 191 */       this.vanillaFlight.field_22763 = (flightMomentum != 100 || flightDirection != FlightDirection.HORIZONTAL);
/*     */     }
/* 193 */     if (this.enhancedFlight != null) {
/* 194 */       this.enhancedFlight.field_22763 = (flightMomentum != 0 || flightDirection != FlightDirection.CAMERA);
/*     */     }
/*     */     
/* 197 */     super.method_25394(guiGraphics, mouseX, mouseY, partialTick);
/*     */     
/* 199 */     guiGraphics.method_27534(this.field_22793, this.field_22785, this.field_22789 / 2, 70, -1);
/* 200 */     this.message.method_30888(guiGraphics, this.field_22789 / 2, 90);
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\screen\AxiomIntroductionScreen.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */