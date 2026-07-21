/*     */ package org.apache.bcel.verifier;
/*     */ 
/*     */ import java.awt.Color;
/*     */ import java.awt.Dialog;
/*     */ import java.awt.Frame;
/*     */ import java.awt.LayoutManager;
/*     */ import java.awt.SystemColor;
/*     */ import java.awt.event.ActionEvent;
/*     */ import java.awt.event.ActionListener;
/*     */ import java.awt.event.WindowAdapter;
/*     */ import java.awt.event.WindowEvent;
/*     */ import javax.swing.JButton;
/*     */ import javax.swing.JDialog;
/*     */ import javax.swing.JPanel;
/*     */ import org.apache.bcel.Repository;
/*     */ import org.apache.bcel.classfile.JavaClass;
/*     */ import org.apache.bcel.classfile.Utility;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class VerifyDialog
/*     */   extends JDialog
/*     */ {
/*     */   private static final long serialVersionUID = -6374807677043142313L;
/*     */   private static int classesToVerify;
/*     */   private JPanel ivjJDialogContentPane;
/*     */   private JPanel ivjPass1Panel;
/*     */   private JPanel ivjPass2Panel;
/*     */   private JPanel ivjPass3Panel;
/*     */   private JButton ivjPass1Button;
/*     */   private JButton ivjPass2Button;
/*     */   private JButton ivjPass3Button;
/*     */   
/*     */   class IvjEventHandler
/*     */     implements ActionListener
/*     */   {
/*     */     public void actionPerformed(ActionEvent e) {
/*  54 */       if (e.getSource() == VerifyDialog.this.getPass1Button()) {
/*  55 */         VerifyDialog.this.connEtoC1(e);
/*     */       }
/*  57 */       if (e.getSource() == VerifyDialog.this.getPass2Button()) {
/*  58 */         VerifyDialog.this.connEtoC2(e);
/*     */       }
/*  60 */       if (e.getSource() == VerifyDialog.this.getPass3Button()) {
/*  61 */         VerifyDialog.this.connEtoC3(e);
/*     */       }
/*  63 */       if (e.getSource() == VerifyDialog.this.getFlushButton()) {
/*  64 */         VerifyDialog.this.connEtoC4(e);
/*     */       }
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void main(String[] args) {
/*  83 */     classesToVerify = args.length;
/*  84 */     for (String arg : args) {
/*     */       
/*     */       try {
/*  87 */         VerifyDialog aVerifyDialog = new VerifyDialog(arg);
/*  88 */         aVerifyDialog.setModal(true);
/*  89 */         aVerifyDialog.addWindowListener(new WindowAdapter()
/*     */             {
/*     */               public void windowClosing(WindowEvent e)
/*     */               {
/*     */                 VerifyDialog.classesToVerify--;
/*  94 */                 if (VerifyDialog.classesToVerify == 0) {
/*  95 */                   System.exit(0);
/*     */                 }
/*     */               }
/*     */             });
/*  99 */         aVerifyDialog.setVisible(true);
/* 100 */       } catch (Throwable exception) {
/* 101 */         System.err.println("Exception occurred in main() of JDialog");
/* 102 */         exception.printStackTrace(System.out);
/*     */       } 
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/* 123 */   private final IvjEventHandler ivjEventHandler = new IvjEventHandler();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/* 129 */   private String className = "java.lang.Object";
/*     */ 
/*     */   
/*     */   private JButton ivjFlushButton;
/*     */ 
/*     */   
/*     */   public VerifyDialog() {
/* 136 */     initialize();
/*     */   }
/*     */ 
/*     */   
/*     */   public VerifyDialog(Dialog owner) {
/* 141 */     super(owner);
/*     */   }
/*     */ 
/*     */   
/*     */   public VerifyDialog(Dialog owner, boolean modal) {
/* 146 */     super(owner, modal);
/*     */   }
/*     */ 
/*     */   
/*     */   public VerifyDialog(Dialog owner, String title) {
/* 151 */     super(owner, title);
/*     */   }
/*     */ 
/*     */   
/*     */   public VerifyDialog(Dialog owner, String title, boolean modal) {
/* 156 */     super(owner, title, modal);
/*     */   }
/*     */ 
/*     */   
/*     */   public VerifyDialog(Frame owner) {
/* 161 */     super(owner);
/*     */   }
/*     */ 
/*     */   
/*     */   public VerifyDialog(Frame owner, boolean modal) {
/* 166 */     super(owner, modal);
/*     */   }
/*     */ 
/*     */   
/*     */   public VerifyDialog(Frame owner, String title) {
/* 171 */     super(owner, title);
/*     */   }
/*     */ 
/*     */   
/*     */   public VerifyDialog(Frame owner, String title, boolean modal) {
/* 176 */     super(owner, title, modal);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public VerifyDialog(String fullyQualifiedClassName) {
/* 185 */     int dotclasspos = fullyQualifiedClassName.lastIndexOf(".class");
/* 186 */     if (dotclasspos != -1) {
/* 187 */       fullyQualifiedClassName = fullyQualifiedClassName.substring(0, dotclasspos);
/*     */     }
/* 189 */     fullyQualifiedClassName = Utility.pathToPackage(fullyQualifiedClassName);
/* 190 */     this.className = fullyQualifiedClassName;
/* 191 */     initialize();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private void connEtoC1(ActionEvent arg1) {
/*     */     try {
/* 199 */       pass1Button_ActionPerformed(arg1);
/*     */     
/*     */     }
/* 202 */     catch (Throwable ivjExc) {
/*     */ 
/*     */       
/* 205 */       handleException(ivjExc);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private void connEtoC2(ActionEvent arg1) {
/*     */     try {
/* 214 */       pass2Button_ActionPerformed(arg1);
/*     */     
/*     */     }
/* 217 */     catch (Throwable ivjExc) {
/*     */ 
/*     */       
/* 220 */       handleException(ivjExc);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private void connEtoC3(ActionEvent arg1) {
/*     */     try {
/* 229 */       pass4Button_ActionPerformed(arg1);
/*     */     
/*     */     }
/* 232 */     catch (Throwable ivjExc) {
/*     */ 
/*     */       
/* 235 */       handleException(ivjExc);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private void connEtoC4(ActionEvent arg1) {
/*     */     try {
/* 244 */       flushButton_ActionPerformed(arg1);
/*     */     
/*     */     }
/* 247 */     catch (Throwable ivjExc) {
/*     */ 
/*     */       
/* 250 */       handleException(ivjExc);
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public void flushButton_ActionPerformed(ActionEvent actionEvent) {
/* 256 */     VerifierFactory.getVerifier(this.className).flush();
/* 257 */     Repository.removeClass(this.className);
/* 258 */     getPass1Panel().setBackground(Color.gray);
/* 259 */     getPass1Panel().repaint();
/* 260 */     getPass2Panel().setBackground(Color.gray);
/* 261 */     getPass2Panel().repaint();
/* 262 */     getPass3Panel().setBackground(Color.gray);
/* 263 */     getPass3Panel().repaint();
/*     */   }
/*     */ 
/*     */   
/*     */   private JButton getFlushButton() {
/* 268 */     if (this.ivjFlushButton == null) {
/*     */       try {
/* 270 */         this.ivjFlushButton = new JButton();
/* 271 */         this.ivjFlushButton.setName("FlushButton");
/* 272 */         this.ivjFlushButton.setText("Flush: Forget old verification results");
/* 273 */         this.ivjFlushButton.setBackground(SystemColor.controlHighlight);
/* 274 */         this.ivjFlushButton.setBounds(60, 215, 300, 30);
/* 275 */         this.ivjFlushButton.setForeground(Color.red);
/* 276 */         this.ivjFlushButton.setActionCommand("FlushButton");
/*     */       
/*     */       }
/* 279 */       catch (Throwable ivjExc) {
/*     */ 
/*     */         
/* 282 */         handleException(ivjExc);
/*     */       } 
/*     */     }
/* 285 */     return this.ivjFlushButton;
/*     */   }
/*     */ 
/*     */   
/*     */   private JPanel getJDialogContentPane() {
/* 290 */     if (this.ivjJDialogContentPane == null) {
/*     */       try {
/* 292 */         this.ivjJDialogContentPane = new JPanel();
/* 293 */         this.ivjJDialogContentPane.setName("JDialogContentPane");
/* 294 */         this.ivjJDialogContentPane.setLayout((LayoutManager)null);
/* 295 */         getJDialogContentPane().add(getPass1Panel(), getPass1Panel().getName());
/* 296 */         getJDialogContentPane().add(getPass3Panel(), getPass3Panel().getName());
/* 297 */         getJDialogContentPane().add(getPass2Panel(), getPass2Panel().getName());
/* 298 */         getJDialogContentPane().add(getPass1Button(), getPass1Button().getName());
/* 299 */         getJDialogContentPane().add(getPass2Button(), getPass2Button().getName());
/* 300 */         getJDialogContentPane().add(getPass3Button(), getPass3Button().getName());
/* 301 */         getJDialogContentPane().add(getFlushButton(), getFlushButton().getName());
/*     */       
/*     */       }
/* 304 */       catch (Throwable ivjExc) {
/*     */ 
/*     */         
/* 307 */         handleException(ivjExc);
/*     */       } 
/*     */     }
/* 310 */     return this.ivjJDialogContentPane;
/*     */   }
/*     */ 
/*     */   
/*     */   private JButton getPass1Button() {
/* 315 */     if (this.ivjPass1Button == null) {
/*     */       try {
/* 317 */         this.ivjPass1Button = new JButton();
/* 318 */         this.ivjPass1Button.setName("Pass1Button");
/* 319 */         this.ivjPass1Button.setText("Pass1: Verify binary layout of .class file");
/* 320 */         this.ivjPass1Button.setBackground(SystemColor.controlHighlight);
/* 321 */         this.ivjPass1Button.setBounds(100, 40, 300, 30);
/* 322 */         this.ivjPass1Button.setActionCommand("Button1");
/*     */       
/*     */       }
/* 325 */       catch (Throwable ivjExc) {
/*     */ 
/*     */         
/* 328 */         handleException(ivjExc);
/*     */       } 
/*     */     }
/* 331 */     return this.ivjPass1Button;
/*     */   }
/*     */ 
/*     */   
/*     */   private JPanel getPass1Panel() {
/* 336 */     if (this.ivjPass1Panel == null) {
/*     */       try {
/* 338 */         this.ivjPass1Panel = new JPanel();
/* 339 */         this.ivjPass1Panel.setName("Pass1Panel");
/* 340 */         this.ivjPass1Panel.setLayout((LayoutManager)null);
/* 341 */         this.ivjPass1Panel.setBackground(SystemColor.controlShadow);
/* 342 */         this.ivjPass1Panel.setBounds(30, 30, 50, 50);
/*     */       
/*     */       }
/* 345 */       catch (Throwable ivjExc) {
/*     */ 
/*     */         
/* 348 */         handleException(ivjExc);
/*     */       } 
/*     */     }
/* 351 */     return this.ivjPass1Panel;
/*     */   }
/*     */ 
/*     */   
/*     */   private JButton getPass2Button() {
/* 356 */     if (this.ivjPass2Button == null) {
/*     */       try {
/* 358 */         this.ivjPass2Button = new JButton();
/* 359 */         this.ivjPass2Button.setName("Pass2Button");
/* 360 */         this.ivjPass2Button.setText("Pass 2: Verify static .class file constraints");
/* 361 */         this.ivjPass2Button.setBackground(SystemColor.controlHighlight);
/* 362 */         this.ivjPass2Button.setBounds(100, 100, 300, 30);
/* 363 */         this.ivjPass2Button.setActionCommand("Button2");
/*     */       
/*     */       }
/* 366 */       catch (Throwable ivjExc) {
/*     */ 
/*     */         
/* 369 */         handleException(ivjExc);
/*     */       } 
/*     */     }
/* 372 */     return this.ivjPass2Button;
/*     */   }
/*     */ 
/*     */   
/*     */   private JPanel getPass2Panel() {
/* 377 */     if (this.ivjPass2Panel == null) {
/*     */       try {
/* 379 */         this.ivjPass2Panel = new JPanel();
/* 380 */         this.ivjPass2Panel.setName("Pass2Panel");
/* 381 */         this.ivjPass2Panel.setLayout((LayoutManager)null);
/* 382 */         this.ivjPass2Panel.setBackground(SystemColor.controlShadow);
/* 383 */         this.ivjPass2Panel.setBounds(30, 90, 50, 50);
/*     */       
/*     */       }
/* 386 */       catch (Throwable ivjExc) {
/*     */ 
/*     */         
/* 389 */         handleException(ivjExc);
/*     */       } 
/*     */     }
/* 392 */     return this.ivjPass2Panel;
/*     */   }
/*     */ 
/*     */   
/*     */   private JButton getPass3Button() {
/* 397 */     if (this.ivjPass3Button == null) {
/*     */       try {
/* 399 */         this.ivjPass3Button = new JButton();
/* 400 */         this.ivjPass3Button.setName("Pass3Button");
/* 401 */         this.ivjPass3Button.setText("Passes 3a+3b: Verify code arrays");
/* 402 */         this.ivjPass3Button.setBackground(SystemColor.controlHighlight);
/* 403 */         this.ivjPass3Button.setBounds(100, 160, 300, 30);
/* 404 */         this.ivjPass3Button.setActionCommand("Button2");
/*     */       
/*     */       }
/* 407 */       catch (Throwable ivjExc) {
/*     */ 
/*     */         
/* 410 */         handleException(ivjExc);
/*     */       } 
/*     */     }
/* 413 */     return this.ivjPass3Button;
/*     */   }
/*     */ 
/*     */   
/*     */   private JPanel getPass3Panel() {
/* 418 */     if (this.ivjPass3Panel == null) {
/*     */       try {
/* 420 */         this.ivjPass3Panel = new JPanel();
/* 421 */         this.ivjPass3Panel.setName("Pass3Panel");
/* 422 */         this.ivjPass3Panel.setLayout((LayoutManager)null);
/* 423 */         this.ivjPass3Panel.setBackground(SystemColor.controlShadow);
/* 424 */         this.ivjPass3Panel.setBounds(30, 150, 50, 50);
/*     */       
/*     */       }
/* 427 */       catch (Throwable ivjExc) {
/*     */ 
/*     */         
/* 430 */         handleException(ivjExc);
/*     */       } 
/*     */     }
/* 433 */     return this.ivjPass3Panel;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private void handleException(Throwable exception) {
/* 439 */     System.out.println("--------- UNCAUGHT EXCEPTION ---------");
/* 440 */     exception.printStackTrace(System.out);
/*     */     
/* 442 */     if (exception instanceof ThreadDeath) {
/* 443 */       throw (ThreadDeath)exception;
/*     */     }
/* 445 */     if (exception instanceof VirtualMachineError) {
/* 446 */       throw (VirtualMachineError)exception;
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private void initConnections() {
/* 454 */     getPass1Button().addActionListener(this.ivjEventHandler);
/* 455 */     getPass2Button().addActionListener(this.ivjEventHandler);
/* 456 */     getPass3Button().addActionListener(this.ivjEventHandler);
/* 457 */     getFlushButton().addActionListener(this.ivjEventHandler);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private void initialize() {
/*     */     try {
/* 465 */       setName("VerifyDialog");
/* 466 */       setDefaultCloseOperation(2);
/* 467 */       setSize(430, 280);
/* 468 */       setVisible(true);
/* 469 */       setModal(true);
/* 470 */       setResizable(false);
/* 471 */       setContentPane(getJDialogContentPane());
/* 472 */       initConnections();
/* 473 */     } catch (Throwable ivjExc) {
/* 474 */       handleException(ivjExc);
/*     */     } 
/*     */     
/* 477 */     setTitle("'" + this.className + "' verification - JustIce / BCEL");
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void pass1Button_ActionPerformed(ActionEvent actionEvent) {
/* 483 */     Verifier v = VerifierFactory.getVerifier(this.className);
/* 484 */     VerificationResult vr = v.doPass1();
/* 485 */     if (vr.getStatus() == 1) {
/* 486 */       getPass1Panel().setBackground(Color.green);
/* 487 */       getPass1Panel().repaint();
/*     */     } 
/* 489 */     if (vr.getStatus() == 2) {
/* 490 */       getPass1Panel().setBackground(Color.red);
/* 491 */       getPass1Panel().repaint();
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public void pass2Button_ActionPerformed(ActionEvent actionEvent) {
/* 497 */     pass1Button_ActionPerformed(actionEvent);
/* 498 */     Verifier v = VerifierFactory.getVerifier(this.className);
/* 499 */     VerificationResult vr = v.doPass2();
/* 500 */     if (vr.getStatus() == 1) {
/* 501 */       getPass2Panel().setBackground(Color.green);
/* 502 */       getPass2Panel().repaint();
/*     */     } 
/* 504 */     if (vr.getStatus() == 0) {
/* 505 */       getPass2Panel().setBackground(Color.yellow);
/* 506 */       getPass2Panel().repaint();
/*     */     } 
/* 508 */     if (vr.getStatus() == 2) {
/* 509 */       getPass2Panel().setBackground(Color.red);
/* 510 */       getPass2Panel().repaint();
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public void pass4Button_ActionPerformed(ActionEvent actionEvent) {
/* 516 */     pass2Button_ActionPerformed(actionEvent);
/* 517 */     Color color = Color.green;
/* 518 */     Verifier v = VerifierFactory.getVerifier(this.className);
/* 519 */     VerificationResult vr = v.doPass2();
/* 520 */     if (vr.getStatus() == 1) {
/* 521 */       JavaClass jc = null;
/*     */       try {
/* 523 */         jc = Repository.lookupClass(this.className);
/* 524 */         int nr = (jc.getMethods()).length;
/* 525 */         for (int i = 0; i < nr; i++) {
/* 526 */           vr = v.doPass3b(i);
/* 527 */           if (vr.getStatus() != 1) {
/* 528 */             color = Color.red;
/*     */             break;
/*     */           } 
/*     */         } 
/* 532 */       } catch (ClassNotFoundException ex) {
/*     */         
/* 534 */         ex.printStackTrace();
/*     */       } 
/*     */     } else {
/* 537 */       color = Color.yellow;
/*     */     } 
/* 539 */     getPass3Panel().setBackground(color);
/* 540 */     getPass3Panel().repaint();
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\org\apache\bcel\verifier\VerifyDialog.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */