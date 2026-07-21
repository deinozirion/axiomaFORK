/*     */ package org.apache.bcel.verifier;
/*     */ 
/*     */ import java.awt.CardLayout;
/*     */ import java.awt.Color;
/*     */ import java.awt.Dimension;
/*     */ import java.awt.GridLayout;
/*     */ import java.awt.event.ActionEvent;
/*     */ import java.awt.event.WindowEvent;
/*     */ import java.util.Arrays;
/*     */ import javax.swing.BorderFactory;
/*     */ import javax.swing.JFrame;
/*     */ import javax.swing.JList;
/*     */ import javax.swing.JMenu;
/*     */ import javax.swing.JMenuBar;
/*     */ import javax.swing.JMenuItem;
/*     */ import javax.swing.JOptionPane;
/*     */ import javax.swing.JPanel;
/*     */ import javax.swing.JScrollPane;
/*     */ import javax.swing.JSplitPane;
/*     */ import javax.swing.JTextPane;
/*     */ import javax.swing.KeyStroke;
/*     */ import javax.swing.event.ListSelectionEvent;
/*     */ import org.apache.bcel.Repository;
/*     */ import org.apache.bcel.classfile.JavaClass;
/*     */ import org.apache.commons.lang3.ArrayUtils;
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class VerifierAppFrame
/*     */   extends JFrame
/*     */ {
/*     */   private static final long serialVersionUID = -542458133073307640L;
/*     */   private static final String JUSTICE_VERSION = "JustIce by Enver Haase";
/*     */   private JPanel contentPane;
/*  58 */   private final JSplitPane jSplitPane1 = new JSplitPane();
/*  59 */   private final JPanel jPanel1 = new JPanel();
/*  60 */   private final JPanel jPanel2 = new JPanel();
/*  61 */   private final JSplitPane jSplitPane2 = new JSplitPane();
/*  62 */   private final JPanel jPanel3 = new JPanel();
/*  63 */   private final JList<String> classNamesJList = new JList<>();
/*  64 */   private final GridLayout gridLayout1 = new GridLayout();
/*  65 */   private final JPanel messagesPanel = new JPanel();
/*  66 */   private final GridLayout gridLayout2 = new GridLayout();
/*  67 */   private final JMenuBar jMenuBar1 = new JMenuBar();
/*  68 */   private final JMenu jMenu1 = new JMenu();
/*  69 */   private final JScrollPane jScrollPane1 = new JScrollPane();
/*  70 */   private final JScrollPane messagesScrollPane = new JScrollPane();
/*  71 */   private final JScrollPane jScrollPane3 = new JScrollPane();
/*  72 */   private final GridLayout gridLayout4 = new GridLayout();
/*  73 */   private final JScrollPane jScrollPane4 = new JScrollPane();
/*  74 */   private final CardLayout cardLayout1 = new CardLayout();
/*     */   private String currentClass;
/*  76 */   private final GridLayout gridLayout3 = new GridLayout();
/*  77 */   private final JTextPane pass1TextPane = new JTextPane();
/*  78 */   private final JTextPane pass2TextPane = new JTextPane();
/*  79 */   private final JTextPane messagesTextPane = new JTextPane();
/*  80 */   private final JMenuItem newFileMenuItem = new JMenuItem();
/*  81 */   private final JSplitPane jSplitPane3 = new JSplitPane();
/*  82 */   private final JSplitPane jSplitPane4 = new JSplitPane();
/*  83 */   private final JScrollPane jScrollPane2 = new JScrollPane();
/*  84 */   private final JScrollPane jScrollPane5 = new JScrollPane();
/*  85 */   private final JScrollPane jScrollPane6 = new JScrollPane();
/*  86 */   private final JScrollPane jScrollPane7 = new JScrollPane();
/*  87 */   private final JList<String> pass3aJList = new JList<>();
/*  88 */   private final JList<String> pass3bJList = new JList<>();
/*  89 */   private final JTextPane pass3aTextPane = new JTextPane();
/*  90 */   private final JTextPane pass3bTextPane = new JTextPane();
/*  91 */   private final JMenu jMenu2 = new JMenu();
/*  92 */   private final JMenuItem whatisMenuItem = new JMenuItem();
/*  93 */   private final JMenuItem aboutMenuItem = new JMenuItem();
/*     */ 
/*     */   
/*     */   public VerifierAppFrame() {
/*  97 */     enableEvents(64L);
/*     */     try {
/*  99 */       jbInit();
/* 100 */     } catch (Exception e) {
/* 101 */       e.printStackTrace();
/*     */     } 
/*     */   }
/*     */   
/*     */   void aboutMenuItem_actionPerformed(ActionEvent e) {
/* 106 */     JOptionPane.showMessageDialog(this, "JustIce is a Java class file verifier.\nIt was implemented by Enver Haase in 2001, 2002.\n<https://commons.apache.org/bcel/>", "JustIce by Enver Haase", 1);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   synchronized void classNamesJList_valueChanged(ListSelectionEvent e) {
/* 112 */     if (e.getValueIsAdjusting()) {
/*     */       return;
/*     */     }
/* 115 */     this.currentClass = this.classNamesJList.getSelectedValue();
/*     */     try {
/* 117 */       verify();
/* 118 */     } catch (ClassNotFoundException ex) {
/*     */       
/* 120 */       ex.printStackTrace();
/*     */     } 
/* 122 */     this.classNamesJList.setSelectedValue(this.currentClass, true);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   JList<String> getClassNamesJList() {
/* 129 */     return this.classNamesJList;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private void jbInit() {
/* 135 */     this.contentPane = (JPanel)getContentPane();
/* 136 */     this.contentPane.setLayout(this.cardLayout1);
/* 137 */     setJMenuBar(this.jMenuBar1);
/* 138 */     setSize(new Dimension(708, 451));
/* 139 */     setTitle("JustIce");
/* 140 */     this.jPanel1.setMinimumSize(new Dimension(100, 100));
/* 141 */     this.jPanel1.setPreferredSize(new Dimension(100, 100));
/* 142 */     this.jPanel1.setLayout(this.gridLayout1);
/* 143 */     this.jSplitPane2.setOrientation(0);
/* 144 */     this.jPanel2.setLayout(this.gridLayout2);
/* 145 */     this.jPanel3.setMinimumSize(new Dimension(200, 100));
/* 146 */     this.jPanel3.setPreferredSize(new Dimension(400, 400));
/* 147 */     this.jPanel3.setLayout(this.gridLayout4);
/* 148 */     this.messagesPanel.setMinimumSize(new Dimension(100, 100));
/* 149 */     this.messagesPanel.setLayout(this.gridLayout3);
/* 150 */     this.jPanel2.setMinimumSize(new Dimension(200, 100));
/* 151 */     this.jMenu1.setText("File");
/* 152 */     this.jScrollPane1.getViewport().setBackground(Color.red);
/* 153 */     this.messagesScrollPane.getViewport().setBackground(Color.red);
/* 154 */     this.messagesScrollPane.setPreferredSize(new Dimension(10, 10));
/* 155 */     this.classNamesJList.addListSelectionListener(this::classNamesJList_valueChanged);
/* 156 */     this.classNamesJList.setSelectionMode(0);
/* 157 */     this.jScrollPane3.setBorder(BorderFactory.createLineBorder(Color.black));
/* 158 */     this.jScrollPane3.setPreferredSize(new Dimension(100, 100));
/* 159 */     this.gridLayout4.setRows(4);
/* 160 */     this.gridLayout4.setColumns(1);
/* 161 */     this.gridLayout4.setHgap(1);
/* 162 */     this.jScrollPane4.setBorder(BorderFactory.createLineBorder(Color.black));
/* 163 */     this.jScrollPane4.setPreferredSize(new Dimension(100, 100));
/* 164 */     this.pass1TextPane.setBorder(BorderFactory.createRaisedBevelBorder());
/* 165 */     this.pass1TextPane.setToolTipText("");
/* 166 */     this.pass1TextPane.setEditable(false);
/* 167 */     this.pass2TextPane.setBorder(BorderFactory.createRaisedBevelBorder());
/* 168 */     this.pass2TextPane.setEditable(false);
/* 169 */     this.messagesTextPane.setBorder(BorderFactory.createRaisedBevelBorder());
/* 170 */     this.messagesTextPane.setEditable(false);
/* 171 */     this.newFileMenuItem.setText("New...");
/* 172 */     this.newFileMenuItem.setAccelerator(KeyStroke.getKeyStroke(78, 2, true));
/* 173 */     this.newFileMenuItem.addActionListener(this::newFileMenuItem_actionPerformed);
/* 174 */     this.pass3aTextPane.setEditable(false);
/* 175 */     this.pass3bTextPane.setEditable(false);
/* 176 */     this.pass3aJList.addListSelectionListener(this::pass3aJList_valueChanged);
/* 177 */     this.pass3bJList.addListSelectionListener(this::pass3bJList_valueChanged);
/* 178 */     this.jMenu2.setText("Help");
/* 179 */     this.whatisMenuItem.setText("What is...");
/* 180 */     this.whatisMenuItem.addActionListener(this::whatisMenuItem_actionPerformed);
/* 181 */     this.aboutMenuItem.setText("About");
/* 182 */     this.aboutMenuItem.addActionListener(this::aboutMenuItem_actionPerformed);
/* 183 */     this.jSplitPane2.add(this.messagesPanel, "bottom");
/* 184 */     this.messagesPanel.add(this.messagesScrollPane, (Object)null);
/* 185 */     this.messagesScrollPane.getViewport().add(this.messagesTextPane, (Object)null);
/* 186 */     this.jSplitPane2.add(this.jPanel3, "top");
/* 187 */     this.jPanel3.add(this.jScrollPane3, (Object)null);
/* 188 */     this.jScrollPane3.getViewport().add(this.pass1TextPane, (Object)null);
/* 189 */     this.jPanel3.add(this.jScrollPane4, (Object)null);
/* 190 */     this.jPanel3.add(this.jSplitPane3, (Object)null);
/* 191 */     this.jSplitPane3.add(this.jScrollPane2, "left");
/* 192 */     this.jScrollPane2.getViewport().add(this.pass3aJList, (Object)null);
/* 193 */     this.jSplitPane3.add(this.jScrollPane5, "right");
/* 194 */     this.jScrollPane5.getViewport().add(this.pass3aTextPane, (Object)null);
/* 195 */     this.jPanel3.add(this.jSplitPane4, (Object)null);
/* 196 */     this.jSplitPane4.add(this.jScrollPane6, "left");
/* 197 */     this.jScrollPane6.getViewport().add(this.pass3bJList, (Object)null);
/* 198 */     this.jSplitPane4.add(this.jScrollPane7, "right");
/* 199 */     this.jScrollPane7.getViewport().add(this.pass3bTextPane, (Object)null);
/* 200 */     this.jScrollPane4.getViewport().add(this.pass2TextPane, (Object)null);
/* 201 */     this.jSplitPane1.add(this.jPanel2, "top");
/* 202 */     this.jPanel2.add(this.jScrollPane1, (Object)null);
/* 203 */     this.jSplitPane1.add(this.jPanel1, "bottom");
/* 204 */     this.jPanel1.add(this.jSplitPane2, (Object)null);
/* 205 */     this.jScrollPane1.getViewport().add(this.classNamesJList, (Object)null);
/* 206 */     this.jMenuBar1.add(this.jMenu1);
/* 207 */     this.jMenuBar1.add(this.jMenu2);
/* 208 */     this.contentPane.add(this.jSplitPane1, "jSplitPane1");
/* 209 */     this.jMenu1.add(this.newFileMenuItem);
/* 210 */     this.jMenu2.add(this.whatisMenuItem);
/* 211 */     this.jMenu2.add(this.aboutMenuItem);
/* 212 */     this.jSplitPane2.setDividerLocation(300);
/* 213 */     this.jSplitPane3.setDividerLocation(150);
/* 214 */     this.jSplitPane4.setDividerLocation(150);
/*     */   }
/*     */   
/*     */   void newFileMenuItem_actionPerformed(ActionEvent e) {
/* 218 */     String className = JOptionPane.showInputDialog("Please enter the fully qualified name of a class or interface to verify:");
/* 219 */     if (className == null || className.isEmpty()) {
/*     */       return;
/*     */     }
/* 222 */     VerifierFactory.getVerifier(className);
/* 223 */     this.classNamesJList.setSelectedValue(className, true);
/*     */   }
/*     */   
/*     */   synchronized void pass3aJList_valueChanged(ListSelectionEvent e) {
/* 227 */     if (e.getValueIsAdjusting()) {
/*     */       return;
/*     */     }
/* 230 */     Verifier v = VerifierFactory.getVerifier(this.currentClass);
/* 231 */     StringBuilder all3amsg = new StringBuilder();
/* 232 */     boolean all3aok = true;
/* 233 */     boolean rejected = false;
/* 234 */     for (int i = 0; i < this.pass3aJList.getModel().getSize(); i++) {
/* 235 */       if (this.pass3aJList.isSelectedIndex(i)) {
/* 236 */         VerificationResult vr = v.doPass3a(i);
/* 237 */         if (vr.getStatus() == 2) {
/* 238 */           all3aok = false;
/* 239 */           rejected = true;
/*     */         } 
/* 241 */         JavaClass jc = null;
/*     */         try {
/* 243 */           jc = Repository.lookupClass(v.getClassName());
/* 244 */           all3amsg.append("Method '").append(jc.getMethods()[i]).append("': ").append(vr.getMessage().replace('\n', ' ')).append("\n\n");
/* 245 */         } catch (ClassNotFoundException ex) {
/*     */           
/* 247 */           ex.printStackTrace();
/*     */         } 
/*     */       } 
/*     */     } 
/* 251 */     this.pass3aTextPane.setText(all3amsg.toString());
/* 252 */     this.pass3aTextPane.setBackground(all3aok ? Color.green : (rejected ? Color.red : Color.yellow));
/*     */   }
/*     */   
/*     */   synchronized void pass3bJList_valueChanged(ListSelectionEvent e) {
/* 256 */     if (e.getValueIsAdjusting()) {
/*     */       return;
/*     */     }
/* 259 */     Verifier v = VerifierFactory.getVerifier(this.currentClass);
/* 260 */     StringBuilder all3bmsg = new StringBuilder();
/* 261 */     boolean all3bok = true;
/* 262 */     boolean rejected = false;
/* 263 */     for (int i = 0; i < this.pass3bJList.getModel().getSize(); i++) {
/* 264 */       if (this.pass3bJList.isSelectedIndex(i)) {
/* 265 */         VerificationResult vr = v.doPass3b(i);
/* 266 */         if (vr.getStatus() == 2) {
/* 267 */           all3bok = false;
/* 268 */           rejected = true;
/*     */         } 
/* 270 */         JavaClass jc = null;
/*     */         try {
/* 272 */           jc = Repository.lookupClass(v.getClassName());
/* 273 */           all3bmsg.append("Method '").append(jc.getMethods()[i]).append("': ").append(vr.getMessage().replace('\n', ' ')).append("\n\n");
/* 274 */         } catch (ClassNotFoundException ex) {
/*     */           
/* 276 */           ex.printStackTrace();
/*     */         } 
/*     */       } 
/*     */     } 
/* 280 */     this.pass3bTextPane.setText(all3bmsg.toString());
/* 281 */     this.pass3bTextPane.setBackground(all3bok ? Color.green : (rejected ? Color.red : Color.yellow));
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected void processWindowEvent(WindowEvent e) {
/* 287 */     super.processWindowEvent(e);
/* 288 */     if (e.getID() == 201) {
/* 289 */       System.exit(0);
/*     */     }
/*     */   }
/*     */   
/*     */   private void verify() throws ClassNotFoundException {
/* 294 */     setTitle("PLEASE WAIT");
/* 295 */     Verifier v = VerifierFactory.getVerifier(this.currentClass);
/* 296 */     v.flush();
/*     */     
/* 298 */     VerificationResult vr = v.doPass1();
/* 299 */     if (vr.getStatus() == 2) {
/* 300 */       this.pass1TextPane.setText(vr.getMessage());
/* 301 */       this.pass1TextPane.setBackground(Color.red);
/* 302 */       this.pass2TextPane.setText("");
/* 303 */       this.pass2TextPane.setBackground(Color.yellow);
/* 304 */       this.pass3aTextPane.setText("");
/* 305 */       this.pass3aJList.setListData(ArrayUtils.EMPTY_STRING_ARRAY);
/* 306 */       this.pass3aTextPane.setBackground(Color.yellow);
/* 307 */       this.pass3bTextPane.setText("");
/* 308 */       this.pass3bJList.setListData(ArrayUtils.EMPTY_STRING_ARRAY);
/* 309 */       this.pass3bTextPane.setBackground(Color.yellow);
/*     */     } else {
/* 311 */       this.pass1TextPane.setBackground(Color.green);
/* 312 */       this.pass1TextPane.setText(vr.getMessage());
/* 313 */       vr = v.doPass2();
/* 314 */       if (vr.getStatus() == 2) {
/* 315 */         this.pass2TextPane.setText(vr.getMessage());
/* 316 */         this.pass2TextPane.setBackground(Color.red);
/* 317 */         this.pass3aTextPane.setText("");
/* 318 */         this.pass3aTextPane.setBackground(Color.yellow);
/* 319 */         this.pass3aJList.setListData(ArrayUtils.EMPTY_STRING_ARRAY);
/* 320 */         this.pass3bTextPane.setText("");
/* 321 */         this.pass3bTextPane.setBackground(Color.yellow);
/* 322 */         this.pass3bJList.setListData(ArrayUtils.EMPTY_STRING_ARRAY);
/*     */       } else {
/* 324 */         this.pass2TextPane.setText(vr.getMessage());
/* 325 */         this.pass2TextPane.setBackground(Color.green);
/* 326 */         JavaClass jc = Repository.lookupClass(this.currentClass);
/*     */ 
/*     */ 
/*     */         
/* 330 */         String[] methodNames = new String[(jc.getMethods()).length];
/* 331 */         Arrays.setAll(methodNames, i -> jc.getMethods()[i].toString().replace('\n', ' ').replace('\t', ' '));
/* 332 */         this.pass3aJList.setListData(methodNames);
/* 333 */         this.pass3aJList.setSelectionInterval(0, (jc.getMethods()).length - 1);
/* 334 */         this.pass3bJList.setListData(methodNames);
/* 335 */         this.pass3bJList.setSelectionInterval(0, (jc.getMethods()).length - 1);
/*     */       } 
/*     */     } 
/* 338 */     String[] msgs = v.getMessages();
/* 339 */     this.messagesTextPane.setBackground((msgs.length == 0) ? Color.green : Color.yellow);
/* 340 */     StringBuilder allmsgs = new StringBuilder();
/* 341 */     for (int i = 0; i < msgs.length; i++) {
/* 342 */       msgs[i] = msgs[i].replace('\n', ' ');
/* 343 */       allmsgs.append(msgs[i]).append("\n\n");
/*     */     } 
/* 345 */     this.messagesTextPane.setText(allmsgs.toString());
/* 346 */     setTitle(this.currentClass + " - " + "JustIce by Enver Haase");
/*     */   }
/*     */   
/*     */   void whatisMenuItem_actionPerformed(ActionEvent e) {
/* 350 */     JOptionPane.showMessageDialog(this, "The upper four boxes to the right reflect verification passes according to The Java Virtual Machine Specification.\nThese are (in that order): Pass one, Pass two, Pass three (before data flow analysis), Pass three (data flow analysis).\nThe bottom box to the right shows (warning) messages; warnings do not cause a class to be rejected.", "JustIce by Enver Haase", 1);
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\org\apache\bcel\verifier\VerifierAppFrame.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */