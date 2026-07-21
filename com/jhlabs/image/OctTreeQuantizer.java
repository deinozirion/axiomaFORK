/*     */ package com.jhlabs.image;
/*     */ 
/*     */ import java.io.PrintStream;
/*     */ import java.util.Vector;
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
/*     */ public class OctTreeQuantizer
/*     */   implements Quantizer
/*     */ {
/*     */   static final int MAX_LEVEL = 5;
/*     */   
/*     */   class OctTreeNode
/*     */   {
/*     */     int children;
/*     */     int level;
/*     */     OctTreeNode parent;
/*     */     OctTreeNode[] leaf;
/*     */     boolean isLeaf;
/*     */     int count;
/*     */     int totalRed;
/*     */     int totalGreen;
/*     */     int totalBlue;
/*     */     int index;
/*     */     private final OctTreeQuantizer this$0;
/*     */     
/*     */     OctTreeNode(OctTreeQuantizer this$0) {
/*  39 */       this.this$0 = this$0;
/*     */ 
/*     */ 
/*     */       
/*  43 */       this.leaf = new OctTreeNode[8];
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     public void list(PrintStream s, int level) {
/*     */       int i;
/*  55 */       for (i = 0; i < level; i++)
/*  56 */         System.out.print(' '); 
/*  57 */       if (this.count == 0) {
/*  58 */         System.out.println(this.index + ": count=" + this.count);
/*     */       } else {
/*  60 */         System.out.println(this.index + ": count=" + this.count + " red=" + (this.totalRed / this.count) + " green=" + (this.totalGreen / this.count) + " blue=" + (this.totalBlue / this.count));
/*  61 */       }  for (i = 0; i < 8; i++) {
/*  62 */         if (this.leaf[i] != null)
/*  63 */           this.leaf[i].list(s, level + 2); 
/*     */       } 
/*     */     }
/*     */   }
/*  67 */   private int nodes = 0;
/*     */   private OctTreeNode root;
/*     */   private int reduceColors;
/*     */   private int maximumColors;
/*  71 */   private int colors = 0;
/*     */   private Vector[] colorList;
/*     */   
/*     */   public OctTreeQuantizer() {
/*  75 */     setup(256);
/*  76 */     this.colorList = new Vector[6];
/*  77 */     for (int i = 0; i < 6; i++)
/*  78 */       this.colorList[i] = new Vector(); 
/*  79 */     this.root = new OctTreeNode(this);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setup(int numColors) {
/*  87 */     this.maximumColors = numColors;
/*  88 */     this.reduceColors = Math.max(512, numColors * 2);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void addPixels(int[] pixels, int offset, int count) {
/*  98 */     for (int i = 0; i < count; i++) {
/*  99 */       insertColor(pixels[i + offset]);
/* 100 */       if (this.colors > this.reduceColors)
/* 101 */         reduceTree(this.reduceColors); 
/*     */     } 
/*     */   }
/*     */   
/*     */   public int getIndexForColor(int rgb) {
/* 106 */     int red = rgb >> 16 & 0xFF;
/* 107 */     int green = rgb >> 8 & 0xFF;
/* 108 */     int blue = rgb & 0xFF;
/*     */     
/* 110 */     OctTreeNode node = this.root;
/*     */     
/* 112 */     for (int level = 0; level <= 5; level++) {
/*     */       
/* 114 */       int bit = 128 >> level;
/*     */       
/* 116 */       int index = 0;
/* 117 */       if ((red & bit) != 0)
/* 118 */         index += 4; 
/* 119 */       if ((green & bit) != 0)
/* 120 */         index += 2; 
/* 121 */       if ((blue & bit) != 0) {
/* 122 */         index++;
/*     */       }
/* 124 */       OctTreeNode child = node.leaf[index];
/*     */       
/* 126 */       if (child == null)
/* 127 */         return node.index; 
/* 128 */       if (child.isLeaf) {
/* 129 */         return child.index;
/*     */       }
/* 131 */       node = child;
/*     */     } 
/* 133 */     System.out.println("getIndexForColor failed");
/* 134 */     return 0;
/*     */   }
/*     */   
/*     */   private void insertColor(int rgb) {
/* 138 */     int red = rgb >> 16 & 0xFF;
/* 139 */     int green = rgb >> 8 & 0xFF;
/* 140 */     int blue = rgb & 0xFF;
/*     */     
/* 142 */     OctTreeNode node = this.root;
/*     */ 
/*     */     
/* 145 */     for (int level = 0; level <= 5; level++) {
/*     */       
/* 147 */       int bit = 128 >> level;
/*     */       
/* 149 */       int index = 0;
/* 150 */       if ((red & bit) != 0)
/* 151 */         index += 4; 
/* 152 */       if ((green & bit) != 0)
/* 153 */         index += 2; 
/* 154 */       if ((blue & bit) != 0) {
/* 155 */         index++;
/*     */       }
/* 157 */       OctTreeNode child = node.leaf[index];
/*     */       
/* 159 */       if (child == null)
/* 160 */       { node.children++;
/*     */         
/* 162 */         child = new OctTreeNode(this);
/* 163 */         child.parent = node;
/* 164 */         node.leaf[index] = child;
/* 165 */         node.isLeaf = false;
/* 166 */         this.nodes++;
/* 167 */         this.colorList[level].addElement(child);
/*     */         
/* 169 */         if (level == 5) {
/* 170 */           child.isLeaf = true;
/* 171 */           child.count = 1;
/* 172 */           child.totalRed = red;
/* 173 */           child.totalGreen = green;
/* 174 */           child.totalBlue = blue;
/* 175 */           child.level = level;
/* 176 */           this.colors++;
/*     */           
/*     */           return;
/*     */         } 
/* 180 */         node = child; }
/* 181 */       else { if (child.isLeaf) {
/* 182 */           child.count++;
/* 183 */           child.totalRed += red;
/* 184 */           child.totalGreen += green;
/* 185 */           child.totalBlue += blue;
/*     */           return;
/*     */         } 
/* 188 */         node = child; }
/*     */     
/* 190 */     }  System.out.println("insertColor failed");
/*     */   }
/*     */   
/*     */   private void reduceTree(int numColors) {
/* 194 */     for (int level = 4; level >= 0; level--) {
/* 195 */       Vector v = this.colorList[level];
/* 196 */       if (v != null && v.size() > 0) {
/* 197 */         for (int j = 0; j < v.size(); j++) {
/* 198 */           OctTreeNode node = v.elementAt(j);
/* 199 */           if (node.children > 0) {
/* 200 */             for (int i = 0; i < 8; i++) {
/* 201 */               OctTreeNode child = node.leaf[i];
/* 202 */               if (child != null) {
/* 203 */                 if (!child.isLeaf)
/* 204 */                   System.out.println("not a leaf!"); 
/* 205 */                 node.count += child.count;
/* 206 */                 node.totalRed += child.totalRed;
/* 207 */                 node.totalGreen += child.totalGreen;
/* 208 */                 node.totalBlue += child.totalBlue;
/* 209 */                 node.leaf[i] = null;
/* 210 */                 node.children--;
/* 211 */                 this.colors--;
/* 212 */                 this.nodes--;
/* 213 */                 this.colorList[level + 1].removeElement(child);
/*     */               } 
/*     */             } 
/* 216 */             node.isLeaf = true;
/* 217 */             this.colors++;
/* 218 */             if (this.colors <= numColors) {
/*     */               return;
/*     */             }
/*     */           } 
/*     */         } 
/*     */       }
/*     */     } 
/* 225 */     System.out.println("Unable to reduce the OctTree");
/*     */   }
/*     */   
/*     */   public int[] buildColorTable() {
/* 229 */     int[] table = new int[this.colors];
/* 230 */     buildColorTable(this.root, table, 0);
/* 231 */     return table;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void buildColorTable(int[] inPixels, int[] table) {
/* 238 */     int count = inPixels.length;
/* 239 */     this.maximumColors = table.length;
/* 240 */     for (int i = 0; i < count; i++) {
/* 241 */       insertColor(inPixels[i]);
/* 242 */       if (this.colors > this.reduceColors)
/* 243 */         reduceTree(this.reduceColors); 
/*     */     } 
/* 245 */     if (this.colors > this.maximumColors)
/* 246 */       reduceTree(this.maximumColors); 
/* 247 */     buildColorTable(this.root, table, 0);
/*     */   }
/*     */   
/*     */   private int buildColorTable(OctTreeNode node, int[] table, int index) {
/* 251 */     if (this.colors > this.maximumColors) {
/* 252 */       reduceTree(this.maximumColors);
/*     */     }
/* 254 */     if (node.isLeaf) {
/* 255 */       int count = node.count;
/* 256 */       table[index] = 0xFF000000 | node.totalRed / count << 16 | node.totalGreen / count << 8 | node.totalBlue / count;
/*     */ 
/*     */ 
/*     */       
/* 260 */       node.index = index++;
/*     */     } else {
/* 262 */       for (int i = 0; i < 8; i++) {
/* 263 */         if (node.leaf[i] != null) {
/* 264 */           node.index = index;
/* 265 */           index = buildColorTable(node.leaf[i], table, index);
/*     */         } 
/*     */       } 
/*     */     } 
/* 269 */     return index;
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\jhlabs\image\OctTreeQuantizer.class
 * Java compiler version: 1 (45.3)
 * JD-Core Version:       1.1.3
 */