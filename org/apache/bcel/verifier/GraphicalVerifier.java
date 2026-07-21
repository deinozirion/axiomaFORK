/*    */ package org.apache.bcel.verifier;
/*    */ 
/*    */ import java.awt.Dimension;
/*    */ import java.awt.Toolkit;
/*    */ import javax.swing.UIManager;
/*    */ import org.apache.bcel.generic.Type;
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
/*    */ public class GraphicalVerifier
/*    */ {
/*    */   private static final boolean packFrame = false;
/*    */   
/*    */   public static void main(String[] args) {
/*    */     try {
/* 34 */       UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
/* 35 */     } catch (Exception e) {
/* 36 */       e.printStackTrace();
/*    */     } 
/* 38 */     new GraphicalVerifier();
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public GraphicalVerifier() {
/* 45 */     VerifierAppFrame frame = new VerifierAppFrame();
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */     
/* 51 */     frame.validate();
/*    */ 
/*    */     
/* 54 */     Dimension screenSize = Toolkit.getDefaultToolkit().getScreenSize();
/* 55 */     Dimension frameSize = frame.getSize();
/* 56 */     if (frameSize.height > screenSize.height) {
/* 57 */       frameSize.height = screenSize.height;
/*    */     }
/* 59 */     if (frameSize.width > screenSize.width) {
/* 60 */       frameSize.width = screenSize.width;
/*    */     }
/* 62 */     frame.setLocation((screenSize.width - frameSize.width) / 2, (screenSize.height - frameSize.height) / 2);
/* 63 */     frame.setVisible(true);
/* 64 */     frame.getClassNamesJList().setModel(new VerifierFactoryListModel());
/* 65 */     VerifierFactory.getVerifier(Type.OBJECT.getClassName());
/* 66 */     frame.getClassNamesJList().setSelectedIndex(0);
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\org\apache\bcel\verifier\GraphicalVerifier.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */