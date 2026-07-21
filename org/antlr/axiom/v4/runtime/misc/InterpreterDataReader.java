/*     */ package org.antlr.axiom.v4.runtime.misc;
/*     */ 
/*     */ import java.io.BufferedReader;
/*     */ import java.io.FileReader;
/*     */ import java.io.IOException;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ import org.antlr.axiom.v4.runtime.Vocabulary;
/*     */ import org.antlr.axiom.v4.runtime.VocabularyImpl;
/*     */ import org.antlr.axiom.v4.runtime.atn.ATN;
/*     */ import org.antlr.axiom.v4.runtime.atn.ATNDeserializer;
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class InterpreterDataReader
/*     */ {
/*     */   public static class InterpreterData
/*     */   {
/*     */     ATN atn;
/*     */     Vocabulary vocabulary;
/*     */     List<String> ruleNames;
/*     */     List<String> channels;
/*     */     List<String> modes;
/*     */   }
/*     */   
/*     */   public static InterpreterData parseFile(String fileName) {
/*  56 */     InterpreterData result = new InterpreterData();
/*  57 */     result.ruleNames = new ArrayList<>();
/*     */     
/*  59 */     try (BufferedReader br = new BufferedReader(new FileReader(fileName))) {
/*     */       
/*  61 */       List<String> literalNames = new ArrayList<>();
/*  62 */       List<String> symbolicNames = new ArrayList<>();
/*     */       
/*  64 */       String line = br.readLine();
/*  65 */       if (!line.equals("token literal names:"))
/*  66 */         throw new RuntimeException("Unexpected data entry"); 
/*  67 */       while ((line = br.readLine()) != null && 
/*  68 */         !line.isEmpty())
/*     */       {
/*  70 */         literalNames.add(line.equals("null") ? "" : line);
/*     */       }
/*     */       
/*  73 */       line = br.readLine();
/*  74 */       if (!line.equals("token symbolic names:"))
/*  75 */         throw new RuntimeException("Unexpected data entry"); 
/*  76 */       while ((line = br.readLine()) != null && 
/*  77 */         !line.isEmpty())
/*     */       {
/*  79 */         symbolicNames.add(line.equals("null") ? "" : line);
/*     */       }
/*     */       
/*  82 */       result.vocabulary = (Vocabulary)new VocabularyImpl(literalNames.<String>toArray(new String[0]), symbolicNames.<String>toArray(new String[0]));
/*     */       
/*  84 */       line = br.readLine();
/*  85 */       if (!line.equals("rule names:"))
/*  86 */         throw new RuntimeException("Unexpected data entry"); 
/*  87 */       while ((line = br.readLine()) != null && 
/*  88 */         !line.isEmpty())
/*     */       {
/*  90 */         result.ruleNames.add(line);
/*     */       }
/*     */       
/*  93 */       if (line.equals("channel names:")) {
/*  94 */         result.channels = new ArrayList<>();
/*  95 */         while ((line = br.readLine()) != null && 
/*  96 */           !line.isEmpty())
/*     */         {
/*  98 */           result.channels.add(line);
/*     */         }
/*     */         
/* 101 */         line = br.readLine();
/* 102 */         if (!line.equals("mode names:"))
/* 103 */           throw new RuntimeException("Unexpected data entry"); 
/* 104 */         result.modes = new ArrayList<>();
/* 105 */         while ((line = br.readLine()) != null && 
/* 106 */           !line.isEmpty())
/*     */         {
/* 108 */           result.modes.add(line);
/*     */         }
/*     */       } 
/*     */       
/* 112 */       line = br.readLine();
/* 113 */       if (!line.equals("atn:"))
/* 114 */         throw new RuntimeException("Unexpected data entry"); 
/* 115 */       line = br.readLine();
/* 116 */       String[] elements = line.split(",");
/* 117 */       char[] serializedATN = new char[elements.length];
/*     */       
/* 119 */       for (int i = 0; i < elements.length; i++) {
/*     */         int value;
/* 121 */         String element = elements[i];
/* 122 */         if (element.startsWith("[")) {
/* 123 */           value = Integer.parseInt(element.substring(1).trim());
/* 124 */         } else if (element.endsWith("]")) {
/* 125 */           value = Integer.parseInt(element.substring(0, element.length() - 1).trim());
/*     */         } else {
/* 127 */           value = Integer.parseInt(element.trim());
/* 128 */         }  serializedATN[i] = (char)value;
/*     */       } 
/*     */       
/* 131 */       ATNDeserializer deserializer = new ATNDeserializer();
/* 132 */       result.atn = deserializer.deserialize(serializedATN);
/*     */     }
/* 134 */     catch (IOException iOException) {}
/*     */ 
/*     */ 
/*     */     
/* 138 */     return result;
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\org\antlr\axiom\v4\runtime\misc\InterpreterDataReader.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */