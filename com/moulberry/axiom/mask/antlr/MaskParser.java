/*      */ package com.moulberry.axiom.mask.antlr;
/*      */ import java.util.List;
/*      */ import org.antlr.axiom.v4.runtime.FailedPredicateException;
/*      */ import org.antlr.axiom.v4.runtime.NoViableAltException;
/*      */ import org.antlr.axiom.v4.runtime.Parser;
/*      */ import org.antlr.axiom.v4.runtime.ParserRuleContext;
/*      */ import org.antlr.axiom.v4.runtime.RecognitionException;
/*      */ import org.antlr.axiom.v4.runtime.RuleContext;
/*      */ import org.antlr.axiom.v4.runtime.RuntimeMetaData;
/*      */ import org.antlr.axiom.v4.runtime.Token;
/*      */ import org.antlr.axiom.v4.runtime.TokenStream;
/*      */ import org.antlr.axiom.v4.runtime.Vocabulary;
/*      */ import org.antlr.axiom.v4.runtime.VocabularyImpl;
/*      */ import org.antlr.axiom.v4.runtime.atn.ATN;
/*      */ import org.antlr.axiom.v4.runtime.atn.ATNDeserializer;
/*      */ import org.antlr.axiom.v4.runtime.atn.ATNSimulator;
/*      */ import org.antlr.axiom.v4.runtime.atn.ParserATNSimulator;
/*      */ import org.antlr.axiom.v4.runtime.atn.PredictionContextCache;
/*      */ import org.antlr.axiom.v4.runtime.dfa.DFA;
/*      */ import org.antlr.axiom.v4.runtime.tree.ParseTreeListener;
/*      */ import org.antlr.axiom.v4.runtime.tree.ParseTreeVisitor;
/*      */ import org.antlr.axiom.v4.runtime.tree.RuleNode;
/*      */ import org.antlr.axiom.v4.runtime.tree.TerminalNode;
/*      */ 
/*      */ public class MaskParser extends Parser {
/*      */   protected static final DFA[] _decisionToDFA;
/*      */   
/*      */   static {
/*   29 */     RuntimeMetaData.checkVersion("4.7.1", "4.7.1");
/*      */   }
/*      */   public static final int T__0 = 1; public static final int T__1 = 2; public static final int T__2 = 3; public static final int T__3 = 4; public static final int T__4 = 5; public static final int T__5 = 6; public static final int T__6 = 7; public static final int T__7 = 8; public static final int T__8 = 9; public static final int T__9 = 10; public static final int T__10 = 11; public static final int T__11 = 12; public static final int T__12 = 13; public static final int T__13 = 14;
/*   32 */   protected static final PredictionContextCache _sharedContextCache = new PredictionContextCache();
/*      */   public static final int T__14 = 15;
/*      */   public static final int T__15 = 16;
/*      */   public static final int T__16 = 17;
/*      */   public static final int T__17 = 18;
/*      */   public static final int T__18 = 19;
/*      */   public static final int T__19 = 20;
/*      */   public static final int T__20 = 21;
/*      */   public static final int T__21 = 22;
/*      */   public static final int T__22 = 23;
/*      */   public static final int T__23 = 24;
/*      */   public static final int T__24 = 25;
/*      */   public static final int T__25 = 26;
/*      */   public static final int T__26 = 27;
/*      */   public static final int T__27 = 28;
/*   47 */   public static final String[] ruleNames = new String[] { "mask", "maskElement", "multiBiomeMatch", "multiBlockMatch", "blockMatch", "property", "near", "single", "cmpBlock", "cmpBiome", "cmpNumeric", "numeric", "identifier" }; public static final int UNSIGNED_INTEGER = 29; public static final int BLOCK = 30; public static final int BIOME = 31; public static final int IDENTIFIER_FRAGMENT = 32; public static final int POW = 33; public static final int PLUS = 34; public static final int MINUS = 35; public static final int MULTIPLY = 36; public static final int DIVIDE = 37;
/*      */   public static final int EQUALS = 38;
/*      */   public static final int LT = 39;
/*      */   public static final int LT_EQ = 40;
/*      */   public static final int GT = 41;
/*      */   public static final int GT_EQ = 42;
/*   53 */   private static final String[] _LITERAL_NAMES = new String[] { null, "'offset'", "'('", "','", "')'", "'{'", "'}'", "'!'", "'&'", "'&&'", "'and'", "'|'", "'||'", "'or'", "'['", "']'", "'#'", "'near'", "'sky'", "'selected'", "'surface'", "'above'", "'below'", "'neighbor'", "'adjacent'", "'x'", "'y'", "'z'", "'angle'", null, "'block'", "'biome'", null, null, "'+'", "'-'", "'*'", "'/'", null, "'<'", "'<='", "'>'", "'>='", "'!='" }; public static final int NOT_EQUALS = 43; public static final int WS = 44; public static final int RULE_mask = 0; public static final int RULE_maskElement = 1; public static final int RULE_multiBiomeMatch = 2; public static final int RULE_multiBlockMatch = 3; public static final int RULE_blockMatch = 4; public static final int RULE_property = 5; public static final int RULE_near = 6;
/*      */   public static final int RULE_single = 7;
/*      */   public static final int RULE_cmpBlock = 8;
/*      */   public static final int RULE_cmpBiome = 9;
/*      */   public static final int RULE_cmpNumeric = 10;
/*      */   public static final int RULE_numeric = 11;
/*      */   public static final int RULE_identifier = 12;
/*   60 */   private static final String[] _SYMBOLIC_NAMES = new String[] { null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, "UNSIGNED_INTEGER", "BLOCK", "BIOME", "IDENTIFIER_FRAGMENT", "POW", "PLUS", "MINUS", "MULTIPLY", "DIVIDE", "EQUALS", "LT", "LT_EQ", "GT", "GT_EQ", "NOT_EQUALS", "WS" };
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*   67 */   public static final Vocabulary VOCABULARY = (Vocabulary)new VocabularyImpl(_LITERAL_NAMES, _SYMBOLIC_NAMES);
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   @Deprecated
/*   75 */   public static final String[] tokenNames = new String[_SYMBOLIC_NAMES.length]; public static final String _serializedATN = "\003悋Ꜫ脳맭䅼㯧瞆奤\003.À\004\002\t\002\004\003\t\003\004\004\t\004\004\005\t\005\004\006\t\006\004\007\t\007\004\b\t\b\004\t\t\t\004\n\t\n\004\013\t\013\004\f\t\f\004\r\t\r\004\016\t\016\003\002\003\002\003\002\003\003\003\003\003\003\003\003\003\003\003\003\003\003\003\003\003\003\003\003\003\003\003\003\003\003\003\003\003\003\003\003\003\003\003\003\003\003\003\003\003\003\003\003\003\003\003\003\003\003\003\003\003\003\003\003\003\003\003\003\003\003\003\003\005\003@\n\003\003\003\003\003\003\003\003\003\003\003\003\003\007\003H\n\003\f\003\016\003K\013\003\003\004\003\004\003\004\003\004\003\004\007\004R\n\004\f\004\016\004U\013\004\003\004\005\004X\n\004\003\004\003\004\005\004\\\n\004\003\005\003\005\003\005\003\005\003\005\007\005c\n\005\f\005\016\005f\013\005\003\005\005\005i\n\005\003\005\003\005\005\005m\n\005\003\006\003\006\003\006\003\006\003\006\003\006\003\006\007\006v\n\006\f\006\016\006y\013\006\003\006\003\006\005\006}\n\006\005\006\n\006\003\007\003\007\003\007\003\007\007\007\n\007\f\007\016\007\013\007\003\007\005\007\n\007\003\b\003\b\003\b\003\b\003\b\005\b\n\b\003\t\003\t\003\n\003\n\003\n\003\n\003\n\003\n\005\n\n\n\003\013\003\013\003\f\003\f\003\r\003\r\003\r\003\r\003\r\003\r\007\r¨\n\r\f\r\016\r«\013\r\003\r\005\r®\n\r\003\r\003\r\003\r\003\r\003\r\003\r\003\r\003\r\003\r\007\r¹\n\r\f\r\016\r¼\013\r\003\016\003\016\003\016\002\004\004\030\017\002\004\006\b\n\f\016\020\022\024\026\030\032\002\n\004\002((--\003\002(-\003\002\n\f\003\002\r\017\003\002$%\003\002\024\026\003\002\033\036\003\002&'\002Ð\002\034\003\002\002\002\004?\003\002\002\002\006[\003\002\002\002\bl\003\002\002\002\n~\003\002\002\002\f\003\002\002\002\016\003\002\002\002\020\003\002\002\002\022\003\002\002\002\024\003\002\002\002\026\003\002\002\002\030­\003\002\002\002\032½\003\002\002\002\034\035\005\004\003\002\035\036\007\002\002\003\036\003\003\002\002\002\037 \b\003\001\002 !\007\003\002\002!\"\007\004\002\002\"#\005\030\r\002#$\007\005\002\002$%\005\030\r\002%&\007\005\002\002&'\005\030\r\002'(\007\006\002\002()\007\007\002\002)*\005\004\003\002*+\007\b\002\002+@\003\002\002\002,@\005\020\t\002-.\005\022\n\002./\t\002\002\002/0\005\b\005\0020@\003\002\002\00212\005\024\013\00223\t\002\002\00234\005\006\004\0024@\003\002\002\00256\005\026\f\00267\t\003\002\00278\005\030\r\0028@\003\002\002\0029:\007\t\002\002:@\005\004\003\006;<\007\004\002\002<=\005\004\003\002=>\007\006\002\002>@\003\002\002\002?\037\003\002\002\002?,\003\002\002\002?-\003\002\002\002?1\003\002\002\002?5\003\002\002\002?9\003\002\002\002?;\003\002\002\002@I\003\002\002\002AB\f\005\002\002BC\t\004\002\002CH\005\004\003\006DE\f\004\002\002EF\t\005\002\002FH\005\004\003\005GA\003\002\002\002GD\003\002\002\002HK\003\002\002\002IG\003\002\002\002IJ\003\002\002\002J\005\003\002\002\002KI\003\002\002\002L\\\005\032\016\002MN\007\020\002\002NS\005\032\016\002OP\007\005\002\002PR\005\032\016\002QO\003\002\002\002RU\003\002\002\002SQ\003\002\002\002ST\003\002\002\002TW\003\002\002\002US\003\002\002\002VX\007\005\002\002WV\003\002\002\002WX\003\002\002\002XY\003\002\002\002YZ\007\021\002\002Z\\\003\002\002\002[L\003\002\002\002[M\003\002\002\002\\\007\003\002\002\002]m\005\n\006\002^_\007\020\002\002_d\005\n\006\002`a\007\005\002\002ac\005\n\006\002b`\003\002\002\002cf\003\002\002\002db\003\002\002\002de\003\002\002\002eh\003\002\002\002fd\003\002\002\002gi\007\005\002\002hg\003\002\002\002hi\003\002\002\002ij\003\002\002\002jk\007\021\002\002km\003\002\002\002l]\003\002\002\002l^\003\002\002\002m\t\003\002\002\002no\007\022\002\002o\005\032\016\002p|\005\032\016\002qr\007\020\002\002rw\005\f\007\002st\007\005\002\002tv\005\f\007\002us\003\002\002\002vy\003\002\002\002wu\003\002\002\002wx\003\002\002\002xz\003\002\002\002yw\003\002\002\002z{\007\021\002\002{}\003\002\002\002|q\003\002\002\002|}\003\002\002\002}\003\002\002\002~n\003\002\002\002~p\003\002\002\002\013\003\002\002\002\005\032\016\002\007(\002\002\005\032\016\002\t\006\002\002\003\002\002\002\003\002\002\002\003\002\002\002\003\002\002\002\003\002\002\002\003\002\002\002\007\037\002\002\003\002\002\002\003\002\002\002\r\003\002\002\002\007\023\002\002\007\004\002\002\005\030\r\002\007\006\002\002\003\002\002\002\003\002\002\002\003\002\002\002\017\003\002\002\002\t\007\002\002\021\003\002\002\002\007 \002\002\007\027\002\002\007\030\002\002\005\016\b\002\007\031\002\002\007\032\002\002\003\002\002\002\003\002\002\002\003\002\002\002\003\002\002\002\003\002\002\002\003\002\002\002\023\003\002\002\002\007!\002\002\025\003\002\002\002 \t\b\002\002 \027\003\002\002\002¡¢\b\r\001\002¢£\007\004\002\002£¤\005\030\r\002¤¥\007\006\002\002¥®\003\002\002\002¦¨\t\006\002\002§¦\003\002\002\002¨«\003\002\002\002©§\003\002\002\002©ª\003\002\002\002ª¬\003\002\002\002«©\003\002\002\002¬®\007\037\002\002­¡\003\002\002\002­©\003\002\002\002®º\003\002\002\002¯°\f\007\002\002°±\007#\002\002±¹\005\030\r\b²³\f\006\002\002³´\t\t\002\002´¹\005\030\r\007µ¶\f\005\002\002¶·\t\006\002\002·¹\005\030\r\006¸¯\003\002\002\002¸²\003\002\002\002¸µ\003\002\002\002¹¼\003\002\002\002º¸\003\002\002\002º»\003\002\002\002»\031\003\002\002\002¼º\003\002\002\002½¾\007\"\002\002¾\033\003\002\002\002\026?GISW[dhlw|~©­¸º"; static { int i;
/*   76 */     for (i = 0; i < tokenNames.length; i++) {
/*   77 */       tokenNames[i] = VOCABULARY.getLiteralName(i);
/*   78 */       if (tokenNames[i] == null) {
/*   79 */         tokenNames[i] = VOCABULARY.getSymbolicName(i);
/*      */       }
/*      */       
/*   82 */       if (tokenNames[i] == null) {
/*   83 */         tokenNames[i] = "<INVALID>";
/*      */       }
/*      */     }  }
/*      */ 
/*      */ 
/*      */   
/*      */   @Deprecated
/*      */   public String[] getTokenNames() {
/*   91 */     return tokenNames;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public Vocabulary getVocabulary() {
/*   97 */     return VOCABULARY;
/*      */   }
/*      */   
/*      */   public String getGrammarFileName() {
/*  101 */     return "Mask.g4";
/*      */   }
/*      */   public String[] getRuleNames() {
/*  104 */     return ruleNames;
/*      */   }
/*      */   public String getSerializedATN() {
/*  107 */     return "\003悋Ꜫ脳맭䅼㯧瞆奤\003.À\004\002\t\002\004\003\t\003\004\004\t\004\004\005\t\005\004\006\t\006\004\007\t\007\004\b\t\b\004\t\t\t\004\n\t\n\004\013\t\013\004\f\t\f\004\r\t\r\004\016\t\016\003\002\003\002\003\002\003\003\003\003\003\003\003\003\003\003\003\003\003\003\003\003\003\003\003\003\003\003\003\003\003\003\003\003\003\003\003\003\003\003\003\003\003\003\003\003\003\003\003\003\003\003\003\003\003\003\003\003\003\003\003\003\003\003\003\003\003\003\003\003\005\003@\n\003\003\003\003\003\003\003\003\003\003\003\003\003\007\003H\n\003\f\003\016\003K\013\003\003\004\003\004\003\004\003\004\003\004\007\004R\n\004\f\004\016\004U\013\004\003\004\005\004X\n\004\003\004\003\004\005\004\\\n\004\003\005\003\005\003\005\003\005\003\005\007\005c\n\005\f\005\016\005f\013\005\003\005\005\005i\n\005\003\005\003\005\005\005m\n\005\003\006\003\006\003\006\003\006\003\006\003\006\003\006\007\006v\n\006\f\006\016\006y\013\006\003\006\003\006\005\006}\n\006\005\006\n\006\003\007\003\007\003\007\003\007\007\007\n\007\f\007\016\007\013\007\003\007\005\007\n\007\003\b\003\b\003\b\003\b\003\b\005\b\n\b\003\t\003\t\003\n\003\n\003\n\003\n\003\n\003\n\005\n\n\n\003\013\003\013\003\f\003\f\003\r\003\r\003\r\003\r\003\r\003\r\007\r¨\n\r\f\r\016\r«\013\r\003\r\005\r®\n\r\003\r\003\r\003\r\003\r\003\r\003\r\003\r\003\r\003\r\007\r¹\n\r\f\r\016\r¼\013\r\003\016\003\016\003\016\002\004\004\030\017\002\004\006\b\n\f\016\020\022\024\026\030\032\002\n\004\002((--\003\002(-\003\002\n\f\003\002\r\017\003\002$%\003\002\024\026\003\002\033\036\003\002&'\002Ð\002\034\003\002\002\002\004?\003\002\002\002\006[\003\002\002\002\bl\003\002\002\002\n~\003\002\002\002\f\003\002\002\002\016\003\002\002\002\020\003\002\002\002\022\003\002\002\002\024\003\002\002\002\026\003\002\002\002\030­\003\002\002\002\032½\003\002\002\002\034\035\005\004\003\002\035\036\007\002\002\003\036\003\003\002\002\002\037 \b\003\001\002 !\007\003\002\002!\"\007\004\002\002\"#\005\030\r\002#$\007\005\002\002$%\005\030\r\002%&\007\005\002\002&'\005\030\r\002'(\007\006\002\002()\007\007\002\002)*\005\004\003\002*+\007\b\002\002+@\003\002\002\002,@\005\020\t\002-.\005\022\n\002./\t\002\002\002/0\005\b\005\0020@\003\002\002\00212\005\024\013\00223\t\002\002\00234\005\006\004\0024@\003\002\002\00256\005\026\f\00267\t\003\002\00278\005\030\r\0028@\003\002\002\0029:\007\t\002\002:@\005\004\003\006;<\007\004\002\002<=\005\004\003\002=>\007\006\002\002>@\003\002\002\002?\037\003\002\002\002?,\003\002\002\002?-\003\002\002\002?1\003\002\002\002?5\003\002\002\002?9\003\002\002\002?;\003\002\002\002@I\003\002\002\002AB\f\005\002\002BC\t\004\002\002CH\005\004\003\006DE\f\004\002\002EF\t\005\002\002FH\005\004\003\005GA\003\002\002\002GD\003\002\002\002HK\003\002\002\002IG\003\002\002\002IJ\003\002\002\002J\005\003\002\002\002KI\003\002\002\002L\\\005\032\016\002MN\007\020\002\002NS\005\032\016\002OP\007\005\002\002PR\005\032\016\002QO\003\002\002\002RU\003\002\002\002SQ\003\002\002\002ST\003\002\002\002TW\003\002\002\002US\003\002\002\002VX\007\005\002\002WV\003\002\002\002WX\003\002\002\002XY\003\002\002\002YZ\007\021\002\002Z\\\003\002\002\002[L\003\002\002\002[M\003\002\002\002\\\007\003\002\002\002]m\005\n\006\002^_\007\020\002\002_d\005\n\006\002`a\007\005\002\002ac\005\n\006\002b`\003\002\002\002cf\003\002\002\002db\003\002\002\002de\003\002\002\002eh\003\002\002\002fd\003\002\002\002gi\007\005\002\002hg\003\002\002\002hi\003\002\002\002ij\003\002\002\002jk\007\021\002\002km\003\002\002\002l]\003\002\002\002l^\003\002\002\002m\t\003\002\002\002no\007\022\002\002o\005\032\016\002p|\005\032\016\002qr\007\020\002\002rw\005\f\007\002st\007\005\002\002tv\005\f\007\002us\003\002\002\002vy\003\002\002\002wu\003\002\002\002wx\003\002\002\002xz\003\002\002\002yw\003\002\002\002z{\007\021\002\002{}\003\002\002\002|q\003\002\002\002|}\003\002\002\002}\003\002\002\002~n\003\002\002\002~p\003\002\002\002\013\003\002\002\002\005\032\016\002\007(\002\002\005\032\016\002\t\006\002\002\003\002\002\002\003\002\002\002\003\002\002\002\003\002\002\002\003\002\002\002\003\002\002\002\007\037\002\002\003\002\002\002\003\002\002\002\r\003\002\002\002\007\023\002\002\007\004\002\002\005\030\r\002\007\006\002\002\003\002\002\002\003\002\002\002\003\002\002\002\017\003\002\002\002\t\007\002\002\021\003\002\002\002\007 \002\002\007\027\002\002\007\030\002\002\005\016\b\002\007\031\002\002\007\032\002\002\003\002\002\002\003\002\002\002\003\002\002\002\003\002\002\002\003\002\002\002\003\002\002\002\023\003\002\002\002\007!\002\002\025\003\002\002\002 \t\b\002\002 \027\003\002\002\002¡¢\b\r\001\002¢£\007\004\002\002£¤\005\030\r\002¤¥\007\006\002\002¥®\003\002\002\002¦¨\t\006\002\002§¦\003\002\002\002¨«\003\002\002\002©§\003\002\002\002©ª\003\002\002\002ª¬\003\002\002\002«©\003\002\002\002¬®\007\037\002\002­¡\003\002\002\002­©\003\002\002\002®º\003\002\002\002¯°\f\007\002\002°±\007#\002\002±¹\005\030\r\b²³\f\006\002\002³´\t\t\002\002´¹\005\030\r\007µ¶\f\005\002\002¶·\t\006\002\002·¹\005\030\r\006¸¯\003\002\002\002¸²\003\002\002\002¸µ\003\002\002\002¹¼\003\002\002\002º¸\003\002\002\002º»\003\002\002\002»\031\003\002\002\002¼º\003\002\002\002½¾\007\"\002\002¾\033\003\002\002\002\026?GISW[dhlw|~©­¸º";
/*      */   }
/*      */   public ATN getATN() {
/*  110 */     return _ATN;
/*      */   }
/*      */   public MaskParser(TokenStream input) {
/*  113 */     super(input);
/*  114 */     this._interp = (ATNSimulator)new ParserATNSimulator(this, _ATN, _decisionToDFA, _sharedContextCache);
/*      */   }
/*      */   
/*      */   public static class MaskContext extends ParserRuleContext { public MaskParser.MaskElementContext maskElement() {
/*  118 */       return (MaskParser.MaskElementContext)getRuleContext(MaskParser.MaskElementContext.class, 0);
/*      */     } public TerminalNode EOF() {
/*  120 */       return getToken(-1, 0);
/*      */     } public MaskContext(ParserRuleContext parent, int invokingState) {
/*  122 */       super(parent, invokingState);
/*      */     } public int getRuleIndex() {
/*  124 */       return 0;
/*      */     }
/*      */     public void enterRule(ParseTreeListener listener) {
/*  127 */       if (listener instanceof MaskListener) ((MaskListener)listener).enterMask(this); 
/*      */     }
/*      */     
/*      */     public void exitRule(ParseTreeListener listener) {
/*  131 */       if (listener instanceof MaskListener) ((MaskListener)listener).exitMask(this); 
/*      */     }
/*      */     
/*      */     public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
/*  135 */       if (visitor instanceof MaskVisitor) return ((MaskVisitor)visitor).visitMask(this); 
/*  136 */       return (T)visitor.visitChildren((RuleNode)this);
/*      */     } }
/*      */ 
/*      */   
/*      */   public final MaskContext mask() throws RecognitionException {
/*  141 */     MaskContext _localctx = new MaskContext(this._ctx, getState());
/*  142 */     enterRule(_localctx, 0, 0);
/*      */     try {
/*  144 */       enterOuterAlt(_localctx, 1);
/*      */       
/*  146 */       setState(26);
/*  147 */       maskElement(0);
/*  148 */       setState(27);
/*  149 */       match(-1);
/*      */     
/*      */     }
/*  152 */     catch (RecognitionException re) {
/*  153 */       _localctx.exception = re;
/*  154 */       this._errHandler.reportError(this, re);
/*  155 */       this._errHandler.recover(this, re);
/*      */     } finally {
/*      */       
/*  158 */       exitRule();
/*      */     } 
/*  160 */     return _localctx;
/*      */   }
/*      */   
/*      */   public static class MaskElementContext extends ParserRuleContext {
/*      */     public MaskElementContext(ParserRuleContext parent, int invokingState) {
/*  165 */       super(parent, invokingState);
/*      */     } public int getRuleIndex() {
/*  167 */       return 1;
/*      */     }
/*      */     public MaskElementContext() {}
/*      */     public void copyFrom(MaskElementContext ctx) {
/*  171 */       copyFrom(ctx);
/*      */     } }
/*      */   
/*      */   public static class MaskElementCmpBlockContext extends MaskElementContext { public Token cmp;
/*      */     
/*      */     public MaskParser.CmpBlockContext cmpBlock() {
/*  177 */       return (MaskParser.CmpBlockContext)getRuleContext(MaskParser.CmpBlockContext.class, 0);
/*      */     }
/*      */     public MaskParser.MultiBlockMatchContext multiBlockMatch() {
/*  180 */       return (MaskParser.MultiBlockMatchContext)getRuleContext(MaskParser.MultiBlockMatchContext.class, 0);
/*      */     }
/*  182 */     public TerminalNode EQUALS() { return getToken(38, 0); }
/*  183 */     public TerminalNode NOT_EQUALS() { return getToken(43, 0); } public MaskElementCmpBlockContext(MaskParser.MaskElementContext ctx) {
/*  184 */       copyFrom(ctx);
/*      */     }
/*      */     public void enterRule(ParseTreeListener listener) {
/*  187 */       if (listener instanceof MaskListener) ((MaskListener)listener).enterMaskElementCmpBlock(this); 
/*      */     }
/*      */     
/*      */     public void exitRule(ParseTreeListener listener) {
/*  191 */       if (listener instanceof MaskListener) ((MaskListener)listener).exitMaskElementCmpBlock(this); 
/*      */     }
/*      */     
/*      */     public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
/*  195 */       if (visitor instanceof MaskVisitor) return ((MaskVisitor)visitor).visitMaskElementCmpBlock(this); 
/*  196 */       return (T)visitor.visitChildren((RuleNode)this);
/*      */     } }
/*      */   
/*      */   public static class MaskElementOrContext extends MaskElementContext {
/*      */     public List<MaskParser.MaskElementContext> maskElement() {
/*  201 */       return getRuleContexts(MaskParser.MaskElementContext.class);
/*      */     }
/*      */     public MaskParser.MaskElementContext maskElement(int i) {
/*  204 */       return (MaskParser.MaskElementContext)getRuleContext(MaskParser.MaskElementContext.class, i);
/*      */     } public MaskElementOrContext(MaskParser.MaskElementContext ctx) {
/*  206 */       copyFrom(ctx);
/*      */     }
/*      */     public void enterRule(ParseTreeListener listener) {
/*  209 */       if (listener instanceof MaskListener) ((MaskListener)listener).enterMaskElementOr(this); 
/*      */     }
/*      */     
/*      */     public void exitRule(ParseTreeListener listener) {
/*  213 */       if (listener instanceof MaskListener) ((MaskListener)listener).exitMaskElementOr(this); 
/*      */     }
/*      */     
/*      */     public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
/*  217 */       if (visitor instanceof MaskVisitor) return ((MaskVisitor)visitor).visitMaskElementOr(this); 
/*  218 */       return (T)visitor.visitChildren((RuleNode)this);
/*      */     }
/*      */   }
/*      */   
/*      */   public static class MaskElementParenContext extends MaskElementContext { public MaskParser.MaskElementContext maskElement() {
/*  223 */       return (MaskParser.MaskElementContext)getRuleContext(MaskParser.MaskElementContext.class, 0);
/*      */     } public MaskElementParenContext(MaskParser.MaskElementContext ctx) {
/*  225 */       copyFrom(ctx);
/*      */     }
/*      */     public void enterRule(ParseTreeListener listener) {
/*  228 */       if (listener instanceof MaskListener) ((MaskListener)listener).enterMaskElementParen(this); 
/*      */     }
/*      */     
/*      */     public void exitRule(ParseTreeListener listener) {
/*  232 */       if (listener instanceof MaskListener) ((MaskListener)listener).exitMaskElementParen(this); 
/*      */     }
/*      */     
/*      */     public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
/*  236 */       if (visitor instanceof MaskVisitor) return ((MaskVisitor)visitor).visitMaskElementParen(this); 
/*  237 */       return (T)visitor.visitChildren((RuleNode)this);
/*      */     } }
/*      */   
/*      */   public static class MaskElementSingleContext extends MaskElementContext {
/*      */     public MaskParser.SingleContext single() {
/*  242 */       return (MaskParser.SingleContext)getRuleContext(MaskParser.SingleContext.class, 0);
/*      */     } public MaskElementSingleContext(MaskParser.MaskElementContext ctx) {
/*  244 */       copyFrom(ctx);
/*      */     }
/*      */     public void enterRule(ParseTreeListener listener) {
/*  247 */       if (listener instanceof MaskListener) ((MaskListener)listener).enterMaskElementSingle(this); 
/*      */     }
/*      */     
/*      */     public void exitRule(ParseTreeListener listener) {
/*  251 */       if (listener instanceof MaskListener) ((MaskListener)listener).exitMaskElementSingle(this); 
/*      */     }
/*      */     
/*      */     public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
/*  255 */       if (visitor instanceof MaskVisitor) return ((MaskVisitor)visitor).visitMaskElementSingle(this); 
/*  256 */       return (T)visitor.visitChildren((RuleNode)this);
/*      */     }
/*      */   }
/*      */   
/*      */   public static class MaskElementAndContext extends MaskElementContext { public List<MaskParser.MaskElementContext> maskElement() {
/*  261 */       return getRuleContexts(MaskParser.MaskElementContext.class);
/*      */     }
/*      */     public MaskParser.MaskElementContext maskElement(int i) {
/*  264 */       return (MaskParser.MaskElementContext)getRuleContext(MaskParser.MaskElementContext.class, i);
/*      */     } public MaskElementAndContext(MaskParser.MaskElementContext ctx) {
/*  266 */       copyFrom(ctx);
/*      */     }
/*      */     public void enterRule(ParseTreeListener listener) {
/*  269 */       if (listener instanceof MaskListener) ((MaskListener)listener).enterMaskElementAnd(this); 
/*      */     }
/*      */     
/*      */     public void exitRule(ParseTreeListener listener) {
/*  273 */       if (listener instanceof MaskListener) ((MaskListener)listener).exitMaskElementAnd(this); 
/*      */     }
/*      */     
/*      */     public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
/*  277 */       if (visitor instanceof MaskVisitor) return ((MaskVisitor)visitor).visitMaskElementAnd(this); 
/*  278 */       return (T)visitor.visitChildren((RuleNode)this);
/*      */     } }
/*      */   
/*      */   public static class MaskElementCmpNumericContext extends MaskElementContext { public Token cmp;
/*      */     
/*      */     public MaskParser.CmpNumericContext cmpNumeric() {
/*  284 */       return (MaskParser.CmpNumericContext)getRuleContext(MaskParser.CmpNumericContext.class, 0);
/*      */     }
/*      */     public MaskParser.NumericContext numeric() {
/*  287 */       return (MaskParser.NumericContext)getRuleContext(MaskParser.NumericContext.class, 0);
/*      */     }
/*  289 */     public TerminalNode EQUALS() { return getToken(38, 0); }
/*  290 */     public TerminalNode NOT_EQUALS() { return getToken(43, 0); }
/*  291 */     public TerminalNode LT() { return getToken(39, 0); }
/*  292 */     public TerminalNode LT_EQ() { return getToken(40, 0); }
/*  293 */     public TerminalNode GT() { return getToken(41, 0); }
/*  294 */     public TerminalNode GT_EQ() { return getToken(42, 0); } public MaskElementCmpNumericContext(MaskParser.MaskElementContext ctx) {
/*  295 */       copyFrom(ctx);
/*      */     }
/*      */     public void enterRule(ParseTreeListener listener) {
/*  298 */       if (listener instanceof MaskListener) ((MaskListener)listener).enterMaskElementCmpNumeric(this); 
/*      */     }
/*      */     
/*      */     public void exitRule(ParseTreeListener listener) {
/*  302 */       if (listener instanceof MaskListener) ((MaskListener)listener).exitMaskElementCmpNumeric(this); 
/*      */     }
/*      */     
/*      */     public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
/*  306 */       if (visitor instanceof MaskVisitor) return ((MaskVisitor)visitor).visitMaskElementCmpNumeric(this); 
/*  307 */       return (T)visitor.visitChildren((RuleNode)this);
/*      */     } }
/*      */ 
/*      */   
/*      */   public static class MaskElementOffsetContext extends MaskElementContext { public List<MaskParser.NumericContext> numeric() {
/*  312 */       return getRuleContexts(MaskParser.NumericContext.class);
/*      */     }
/*      */     public MaskParser.NumericContext numeric(int i) {
/*  315 */       return (MaskParser.NumericContext)getRuleContext(MaskParser.NumericContext.class, i);
/*      */     }
/*      */     public MaskParser.MaskElementContext maskElement() {
/*  318 */       return (MaskParser.MaskElementContext)getRuleContext(MaskParser.MaskElementContext.class, 0);
/*      */     } public MaskElementOffsetContext(MaskParser.MaskElementContext ctx) {
/*  320 */       copyFrom(ctx);
/*      */     }
/*      */     public void enterRule(ParseTreeListener listener) {
/*  323 */       if (listener instanceof MaskListener) ((MaskListener)listener).enterMaskElementOffset(this); 
/*      */     }
/*      */     
/*      */     public void exitRule(ParseTreeListener listener) {
/*  327 */       if (listener instanceof MaskListener) ((MaskListener)listener).exitMaskElementOffset(this); 
/*      */     }
/*      */     
/*      */     public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
/*  331 */       if (visitor instanceof MaskVisitor) return ((MaskVisitor)visitor).visitMaskElementOffset(this); 
/*  332 */       return (T)visitor.visitChildren((RuleNode)this);
/*      */     } }
/*      */   
/*      */   public static class MaskElementCmpBiomeContext extends MaskElementContext { public Token cmp;
/*      */     
/*      */     public MaskParser.CmpBiomeContext cmpBiome() {
/*  338 */       return (MaskParser.CmpBiomeContext)getRuleContext(MaskParser.CmpBiomeContext.class, 0);
/*      */     }
/*      */     public MaskParser.MultiBiomeMatchContext multiBiomeMatch() {
/*  341 */       return (MaskParser.MultiBiomeMatchContext)getRuleContext(MaskParser.MultiBiomeMatchContext.class, 0);
/*      */     }
/*  343 */     public TerminalNode EQUALS() { return getToken(38, 0); }
/*  344 */     public TerminalNode NOT_EQUALS() { return getToken(43, 0); } public MaskElementCmpBiomeContext(MaskParser.MaskElementContext ctx) {
/*  345 */       copyFrom(ctx);
/*      */     }
/*      */     public void enterRule(ParseTreeListener listener) {
/*  348 */       if (listener instanceof MaskListener) ((MaskListener)listener).enterMaskElementCmpBiome(this); 
/*      */     }
/*      */     
/*      */     public void exitRule(ParseTreeListener listener) {
/*  352 */       if (listener instanceof MaskListener) ((MaskListener)listener).exitMaskElementCmpBiome(this); 
/*      */     }
/*      */     
/*      */     public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
/*  356 */       if (visitor instanceof MaskVisitor) return ((MaskVisitor)visitor).visitMaskElementCmpBiome(this); 
/*  357 */       return (T)visitor.visitChildren((RuleNode)this);
/*      */     } }
/*      */   
/*      */   public static class MaskElementNotContext extends MaskElementContext {
/*      */     public MaskParser.MaskElementContext maskElement() {
/*  362 */       return (MaskParser.MaskElementContext)getRuleContext(MaskParser.MaskElementContext.class, 0);
/*      */     } public MaskElementNotContext(MaskParser.MaskElementContext ctx) {
/*  364 */       copyFrom(ctx);
/*      */     }
/*      */     public void enterRule(ParseTreeListener listener) {
/*  367 */       if (listener instanceof MaskListener) ((MaskListener)listener).enterMaskElementNot(this); 
/*      */     }
/*      */     
/*      */     public void exitRule(ParseTreeListener listener) {
/*  371 */       if (listener instanceof MaskListener) ((MaskListener)listener).exitMaskElementNot(this); 
/*      */     }
/*      */     
/*      */     public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
/*  375 */       if (visitor instanceof MaskVisitor) return ((MaskVisitor)visitor).visitMaskElementNot(this); 
/*  376 */       return (T)visitor.visitChildren((RuleNode)this);
/*      */     }
/*      */   }
/*      */   
/*      */   public final MaskElementContext maskElement() throws RecognitionException {
/*  381 */     return maskElement(0);
/*      */   }
/*      */   
/*      */   private MaskElementContext maskElement(int _p) throws RecognitionException {
/*  385 */     ParserRuleContext _parentctx = this._ctx;
/*  386 */     int _parentState = getState();
/*  387 */     MaskElementContext _localctx = new MaskElementContext(this._ctx, _parentState);
/*  388 */     MaskElementContext _prevctx = _localctx;
/*  389 */     int _startState = 2;
/*  390 */     enterRecursionRule(_localctx, 2, 1, _p);
/*      */     
/*      */     try {
/*      */       int _la;
/*  394 */       enterOuterAlt(_localctx, 1);
/*      */       
/*  396 */       setState(61);
/*  397 */       this._errHandler.sync(this);
/*  398 */       switch (this._input.LA(1)) {
/*      */         
/*      */         case 1:
/*  401 */           _localctx = new MaskElementOffsetContext(_localctx);
/*  402 */           this._ctx = _localctx;
/*  403 */           _prevctx = _localctx;
/*      */           
/*  405 */           setState(30);
/*  406 */           match(1);
/*  407 */           setState(31);
/*  408 */           match(2);
/*  409 */           setState(32);
/*  410 */           numeric(0);
/*  411 */           setState(33);
/*  412 */           match(3);
/*  413 */           setState(34);
/*  414 */           numeric(0);
/*  415 */           setState(35);
/*  416 */           match(3);
/*  417 */           setState(36);
/*  418 */           numeric(0);
/*  419 */           setState(37);
/*  420 */           match(4);
/*  421 */           setState(38);
/*  422 */           match(5);
/*  423 */           setState(39);
/*  424 */           maskElement(0);
/*  425 */           setState(40);
/*  426 */           match(6);
/*      */           break;
/*      */ 
/*      */         
/*      */         case 18:
/*      */         case 19:
/*      */         case 20:
/*  433 */           _localctx = new MaskElementSingleContext(_localctx);
/*  434 */           this._ctx = _localctx;
/*  435 */           _prevctx = _localctx;
/*  436 */           setState(42);
/*  437 */           single();
/*      */           break;
/*      */ 
/*      */         
/*      */         case 17:
/*      */         case 21:
/*      */         case 22:
/*      */         case 23:
/*      */         case 24:
/*      */         case 30:
/*  447 */           _localctx = new MaskElementCmpBlockContext(_localctx);
/*  448 */           this._ctx = _localctx;
/*  449 */           _prevctx = _localctx;
/*  450 */           setState(43);
/*  451 */           cmpBlock();
/*  452 */           setState(44);
/*  453 */           ((MaskElementCmpBlockContext)_localctx).cmp = this._input.LT(1);
/*  454 */           _la = this._input.LA(1);
/*  455 */           if (_la != 38 && _la != 43) {
/*  456 */             ((MaskElementCmpBlockContext)_localctx).cmp = this._errHandler.recoverInline(this);
/*      */           } else {
/*      */             
/*  459 */             if (this._input.LA(1) == -1) this.matchedEOF = true; 
/*  460 */             this._errHandler.reportMatch(this);
/*  461 */             consume();
/*      */           } 
/*  463 */           setState(45);
/*  464 */           multiBlockMatch();
/*      */           break;
/*      */ 
/*      */         
/*      */         case 31:
/*  469 */           _localctx = new MaskElementCmpBiomeContext(_localctx);
/*  470 */           this._ctx = _localctx;
/*  471 */           _prevctx = _localctx;
/*  472 */           setState(47);
/*  473 */           cmpBiome();
/*  474 */           setState(48);
/*  475 */           ((MaskElementCmpBiomeContext)_localctx).cmp = this._input.LT(1);
/*  476 */           _la = this._input.LA(1);
/*  477 */           if (_la != 38 && _la != 43) {
/*  478 */             ((MaskElementCmpBiomeContext)_localctx).cmp = this._errHandler.recoverInline(this);
/*      */           } else {
/*      */             
/*  481 */             if (this._input.LA(1) == -1) this.matchedEOF = true; 
/*  482 */             this._errHandler.reportMatch(this);
/*  483 */             consume();
/*      */           } 
/*  485 */           setState(49);
/*  486 */           multiBiomeMatch();
/*      */           break;
/*      */ 
/*      */         
/*      */         case 25:
/*      */         case 26:
/*      */         case 27:
/*      */         case 28:
/*  494 */           _localctx = new MaskElementCmpNumericContext(_localctx);
/*  495 */           this._ctx = _localctx;
/*  496 */           _prevctx = _localctx;
/*  497 */           setState(51);
/*  498 */           cmpNumeric();
/*  499 */           setState(52);
/*  500 */           ((MaskElementCmpNumericContext)_localctx).cmp = this._input.LT(1);
/*  501 */           _la = this._input.LA(1);
/*  502 */           if ((_la & 0xFFFFFFC0) != 0 || (1L << _la & 0xFC000000000L) == 0L) {
/*  503 */             ((MaskElementCmpNumericContext)_localctx).cmp = this._errHandler.recoverInline(this);
/*      */           } else {
/*      */             
/*  506 */             if (this._input.LA(1) == -1) this.matchedEOF = true; 
/*  507 */             this._errHandler.reportMatch(this);
/*  508 */             consume();
/*      */           } 
/*  510 */           setState(53);
/*  511 */           numeric(0);
/*      */           break;
/*      */ 
/*      */         
/*      */         case 7:
/*  516 */           _localctx = new MaskElementNotContext(_localctx);
/*  517 */           this._ctx = _localctx;
/*  518 */           _prevctx = _localctx;
/*  519 */           setState(55);
/*  520 */           match(7);
/*  521 */           setState(56);
/*  522 */           maskElement(4);
/*      */           break;
/*      */ 
/*      */         
/*      */         case 2:
/*  527 */           _localctx = new MaskElementParenContext(_localctx);
/*  528 */           this._ctx = _localctx;
/*  529 */           _prevctx = _localctx;
/*  530 */           setState(57);
/*  531 */           match(2);
/*  532 */           setState(58);
/*  533 */           maskElement(0);
/*  534 */           setState(59);
/*  535 */           match(4);
/*      */           break;
/*      */         
/*      */         default:
/*  539 */           throw new NoViableAltException(this);
/*      */       } 
/*  541 */       this._ctx.stop = this._input.LT(-1);
/*  542 */       setState(71);
/*  543 */       this._errHandler.sync(this);
/*  544 */       int _alt = ((ParserATNSimulator)getInterpreter()).adaptivePredict(this._input, 2, this._ctx);
/*  545 */       while (_alt != 2 && _alt != 0) {
/*  546 */         if (_alt == 1) {
/*  547 */           if (this._parseListeners != null) triggerExitRuleEvent(); 
/*  548 */           _prevctx = _localctx;
/*      */           
/*  550 */           setState(69);
/*  551 */           this._errHandler.sync(this);
/*  552 */           switch (((ParserATNSimulator)getInterpreter()).adaptivePredict(this._input, 1, this._ctx)) {
/*      */             
/*      */             case 1:
/*  555 */               _localctx = new MaskElementAndContext(new MaskElementContext(_parentctx, _parentState));
/*  556 */               pushNewRecursionContext(_localctx, _startState, 1);
/*  557 */               setState(63);
/*  558 */               if (!precpred((RuleContext)this._ctx, 3)) throw new FailedPredicateException(this, "precpred(_ctx, 3)"); 
/*  559 */               setState(64);
/*  560 */               _la = this._input.LA(1);
/*  561 */               if ((_la & 0xFFFFFFC0) != 0 || (1L << _la & 0x700L) == 0L) {
/*  562 */                 this._errHandler.recoverInline(this);
/*      */               } else {
/*      */                 
/*  565 */                 if (this._input.LA(1) == -1) this.matchedEOF = true; 
/*  566 */                 this._errHandler.reportMatch(this);
/*  567 */                 consume();
/*      */               } 
/*  569 */               setState(65);
/*  570 */               maskElement(4);
/*      */               break;
/*      */ 
/*      */             
/*      */             case 2:
/*  575 */               _localctx = new MaskElementOrContext(new MaskElementContext(_parentctx, _parentState));
/*  576 */               pushNewRecursionContext(_localctx, _startState, 1);
/*  577 */               setState(66);
/*  578 */               if (!precpred((RuleContext)this._ctx, 2)) throw new FailedPredicateException(this, "precpred(_ctx, 2)"); 
/*  579 */               setState(67);
/*  580 */               _la = this._input.LA(1);
/*  581 */               if ((_la & 0xFFFFFFC0) != 0 || (1L << _la & 0x3800L) == 0L) {
/*  582 */                 this._errHandler.recoverInline(this);
/*      */               } else {
/*      */                 
/*  585 */                 if (this._input.LA(1) == -1) this.matchedEOF = true; 
/*  586 */                 this._errHandler.reportMatch(this);
/*  587 */                 consume();
/*      */               } 
/*  589 */               setState(68);
/*  590 */               maskElement(3);
/*      */               break;
/*      */           } 
/*      */ 
/*      */         
/*      */         } 
/*  596 */         setState(73);
/*  597 */         this._errHandler.sync(this);
/*  598 */         _alt = ((ParserATNSimulator)getInterpreter()).adaptivePredict(this._input, 2, this._ctx);
/*      */       }
/*      */     
/*      */     }
/*  602 */     catch (RecognitionException re) {
/*  603 */       _localctx.exception = re;
/*  604 */       this._errHandler.reportError(this, re);
/*  605 */       this._errHandler.recover(this, re);
/*      */     } finally {
/*      */       
/*  608 */       unrollRecursionContexts(_parentctx);
/*      */     } 
/*  610 */     return _localctx;
/*      */   }
/*      */   
/*      */   public static class MultiBiomeMatchContext extends ParserRuleContext {
/*      */     public List<MaskParser.IdentifierContext> identifier() {
/*  615 */       return getRuleContexts(MaskParser.IdentifierContext.class);
/*      */     }
/*      */     public MaskParser.IdentifierContext identifier(int i) {
/*  618 */       return (MaskParser.IdentifierContext)getRuleContext(MaskParser.IdentifierContext.class, i);
/*      */     }
/*      */     public MultiBiomeMatchContext(ParserRuleContext parent, int invokingState) {
/*  621 */       super(parent, invokingState);
/*      */     } public int getRuleIndex() {
/*  623 */       return 2;
/*      */     }
/*      */     public void enterRule(ParseTreeListener listener) {
/*  626 */       if (listener instanceof MaskListener) ((MaskListener)listener).enterMultiBiomeMatch(this); 
/*      */     }
/*      */     
/*      */     public void exitRule(ParseTreeListener listener) {
/*  630 */       if (listener instanceof MaskListener) ((MaskListener)listener).exitMultiBiomeMatch(this); 
/*      */     }
/*      */     
/*      */     public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
/*  634 */       if (visitor instanceof MaskVisitor) return ((MaskVisitor)visitor).visitMultiBiomeMatch(this); 
/*  635 */       return (T)visitor.visitChildren((RuleNode)this);
/*      */     }
/*      */   }
/*      */   
/*      */   public final MultiBiomeMatchContext multiBiomeMatch() throws RecognitionException {
/*  640 */     MultiBiomeMatchContext _localctx = new MultiBiomeMatchContext(this._ctx, getState());
/*  641 */     enterRule(_localctx, 4, 2);
/*      */     
/*      */     try {
/*      */       int _la, _alt;
/*  645 */       setState(89);
/*  646 */       this._errHandler.sync(this);
/*  647 */       switch (this._input.LA(1)) {
/*      */         case 32:
/*  649 */           enterOuterAlt(_localctx, 1);
/*      */           
/*  651 */           setState(74);
/*  652 */           identifier();
/*      */           break;
/*      */         
/*      */         case 14:
/*  656 */           enterOuterAlt(_localctx, 2);
/*      */           
/*  658 */           setState(75);
/*  659 */           match(14);
/*  660 */           setState(76);
/*  661 */           identifier();
/*  662 */           setState(81);
/*  663 */           this._errHandler.sync(this);
/*  664 */           _alt = ((ParserATNSimulator)getInterpreter()).adaptivePredict(this._input, 3, this._ctx);
/*  665 */           while (_alt != 2 && _alt != 0) {
/*  666 */             if (_alt == 1) {
/*      */ 
/*      */               
/*  669 */               setState(77);
/*  670 */               match(3);
/*  671 */               setState(78);
/*  672 */               identifier();
/*      */             } 
/*      */ 
/*      */             
/*  676 */             setState(83);
/*  677 */             this._errHandler.sync(this);
/*  678 */             _alt = ((ParserATNSimulator)getInterpreter()).adaptivePredict(this._input, 3, this._ctx);
/*      */           } 
/*  680 */           setState(85);
/*  681 */           this._errHandler.sync(this);
/*  682 */           _la = this._input.LA(1);
/*  683 */           if (_la == 3) {
/*      */             
/*  685 */             setState(84);
/*  686 */             match(3);
/*      */           } 
/*      */ 
/*      */           
/*  690 */           setState(87);
/*  691 */           match(15);
/*      */           break;
/*      */         
/*      */         default:
/*  695 */           throw new NoViableAltException(this);
/*      */       } 
/*      */     
/*  698 */     } catch (RecognitionException re) {
/*  699 */       _localctx.exception = re;
/*  700 */       this._errHandler.reportError(this, re);
/*  701 */       this._errHandler.recover(this, re);
/*      */     } finally {
/*      */       
/*  704 */       exitRule();
/*      */     } 
/*  706 */     return _localctx;
/*      */   }
/*      */   
/*      */   public static class MultiBlockMatchContext extends ParserRuleContext {
/*      */     public List<MaskParser.BlockMatchContext> blockMatch() {
/*  711 */       return getRuleContexts(MaskParser.BlockMatchContext.class);
/*      */     }
/*      */     public MaskParser.BlockMatchContext blockMatch(int i) {
/*  714 */       return (MaskParser.BlockMatchContext)getRuleContext(MaskParser.BlockMatchContext.class, i);
/*      */     }
/*      */     public MultiBlockMatchContext(ParserRuleContext parent, int invokingState) {
/*  717 */       super(parent, invokingState);
/*      */     } public int getRuleIndex() {
/*  719 */       return 3;
/*      */     }
/*      */     public void enterRule(ParseTreeListener listener) {
/*  722 */       if (listener instanceof MaskListener) ((MaskListener)listener).enterMultiBlockMatch(this); 
/*      */     }
/*      */     
/*      */     public void exitRule(ParseTreeListener listener) {
/*  726 */       if (listener instanceof MaskListener) ((MaskListener)listener).exitMultiBlockMatch(this); 
/*      */     }
/*      */     
/*      */     public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
/*  730 */       if (visitor instanceof MaskVisitor) return ((MaskVisitor)visitor).visitMultiBlockMatch(this); 
/*  731 */       return (T)visitor.visitChildren((RuleNode)this);
/*      */     }
/*      */   }
/*      */   
/*      */   public final MultiBlockMatchContext multiBlockMatch() throws RecognitionException {
/*  736 */     MultiBlockMatchContext _localctx = new MultiBlockMatchContext(this._ctx, getState());
/*  737 */     enterRule(_localctx, 6, 3);
/*      */     
/*      */     try {
/*      */       int _la, _alt;
/*  741 */       setState(106);
/*  742 */       this._errHandler.sync(this);
/*  743 */       switch (this._input.LA(1)) {
/*      */         case 16:
/*      */         case 32:
/*  746 */           enterOuterAlt(_localctx, 1);
/*      */           
/*  748 */           setState(91);
/*  749 */           blockMatch();
/*      */           break;
/*      */         
/*      */         case 14:
/*  753 */           enterOuterAlt(_localctx, 2);
/*      */           
/*  755 */           setState(92);
/*  756 */           match(14);
/*  757 */           setState(93);
/*  758 */           blockMatch();
/*  759 */           setState(98);
/*  760 */           this._errHandler.sync(this);
/*  761 */           _alt = ((ParserATNSimulator)getInterpreter()).adaptivePredict(this._input, 6, this._ctx);
/*  762 */           while (_alt != 2 && _alt != 0) {
/*  763 */             if (_alt == 1) {
/*      */ 
/*      */               
/*  766 */               setState(94);
/*  767 */               match(3);
/*  768 */               setState(95);
/*  769 */               blockMatch();
/*      */             } 
/*      */ 
/*      */             
/*  773 */             setState(100);
/*  774 */             this._errHandler.sync(this);
/*  775 */             _alt = ((ParserATNSimulator)getInterpreter()).adaptivePredict(this._input, 6, this._ctx);
/*      */           } 
/*  777 */           setState(102);
/*  778 */           this._errHandler.sync(this);
/*  779 */           _la = this._input.LA(1);
/*  780 */           if (_la == 3) {
/*      */             
/*  782 */             setState(101);
/*  783 */             match(3);
/*      */           } 
/*      */ 
/*      */           
/*  787 */           setState(104);
/*  788 */           match(15);
/*      */           break;
/*      */         
/*      */         default:
/*  792 */           throw new NoViableAltException(this);
/*      */       } 
/*      */     
/*  795 */     } catch (RecognitionException re) {
/*  796 */       _localctx.exception = re;
/*  797 */       this._errHandler.reportError(this, re);
/*  798 */       this._errHandler.recover(this, re);
/*      */     } finally {
/*      */       
/*  801 */       exitRule();
/*      */     } 
/*  803 */     return _localctx;
/*      */   }
/*      */   
/*      */   public static class BlockMatchContext extends ParserRuleContext {
/*      */     public MaskParser.IdentifierContext identifier() {
/*  808 */       return (MaskParser.IdentifierContext)getRuleContext(MaskParser.IdentifierContext.class, 0);
/*      */     }
/*      */     public List<MaskParser.PropertyContext> property() {
/*  811 */       return getRuleContexts(MaskParser.PropertyContext.class);
/*      */     }
/*      */     public MaskParser.PropertyContext property(int i) {
/*  814 */       return (MaskParser.PropertyContext)getRuleContext(MaskParser.PropertyContext.class, i);
/*      */     }
/*      */     public BlockMatchContext(ParserRuleContext parent, int invokingState) {
/*  817 */       super(parent, invokingState);
/*      */     } public int getRuleIndex() {
/*  819 */       return 4;
/*      */     }
/*      */     public void enterRule(ParseTreeListener listener) {
/*  822 */       if (listener instanceof MaskListener) ((MaskListener)listener).enterBlockMatch(this); 
/*      */     }
/*      */     
/*      */     public void exitRule(ParseTreeListener listener) {
/*  826 */       if (listener instanceof MaskListener) ((MaskListener)listener).exitBlockMatch(this); 
/*      */     }
/*      */     
/*      */     public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
/*  830 */       if (visitor instanceof MaskVisitor) return ((MaskVisitor)visitor).visitBlockMatch(this); 
/*  831 */       return (T)visitor.visitChildren((RuleNode)this);
/*      */     }
/*      */   }
/*      */   
/*      */   public final BlockMatchContext blockMatch() throws RecognitionException {
/*  836 */     BlockMatchContext _localctx = new BlockMatchContext(this._ctx, getState());
/*  837 */     enterRule(_localctx, 8, 4);
/*      */     try {
/*      */       int _la;
/*  840 */       setState(124);
/*  841 */       this._errHandler.sync(this);
/*  842 */       switch (this._input.LA(1)) {
/*      */         case 16:
/*  844 */           enterOuterAlt(_localctx, 1);
/*      */           
/*  846 */           setState(108);
/*  847 */           match(16);
/*  848 */           setState(109);
/*  849 */           identifier();
/*      */           break;
/*      */         
/*      */         case 32:
/*  853 */           enterOuterAlt(_localctx, 2);
/*      */           
/*  855 */           setState(110);
/*  856 */           identifier();
/*  857 */           setState(122);
/*  858 */           this._errHandler.sync(this);
/*  859 */           switch (((ParserATNSimulator)getInterpreter()).adaptivePredict(this._input, 10, this._ctx)) {
/*      */             
/*      */             case 1:
/*  862 */               setState(111);
/*  863 */               match(14);
/*  864 */               setState(112);
/*  865 */               property();
/*  866 */               setState(117);
/*  867 */               this._errHandler.sync(this);
/*  868 */               _la = this._input.LA(1);
/*  869 */               while (_la == 3) {
/*      */ 
/*      */                 
/*  872 */                 setState(113);
/*  873 */                 match(3);
/*  874 */                 setState(114);
/*  875 */                 property();
/*      */ 
/*      */                 
/*  878 */                 setState(119);
/*  879 */                 this._errHandler.sync(this);
/*  880 */                 _la = this._input.LA(1);
/*      */               } 
/*  882 */               setState(120);
/*  883 */               match(15);
/*      */               break;
/*      */           } 
/*      */           
/*      */           break;
/*      */         
/*      */         default:
/*  890 */           throw new NoViableAltException(this);
/*      */       } 
/*      */     
/*  893 */     } catch (RecognitionException re) {
/*  894 */       _localctx.exception = re;
/*  895 */       this._errHandler.reportError(this, re);
/*  896 */       this._errHandler.recover(this, re);
/*      */     } finally {
/*      */       
/*  899 */       exitRule();
/*      */     } 
/*  901 */     return _localctx;
/*      */   }
/*      */   
/*      */   public static class PropertyContext extends ParserRuleContext {
/*      */     public List<MaskParser.IdentifierContext> identifier() {
/*  906 */       return getRuleContexts(MaskParser.IdentifierContext.class);
/*      */     }
/*      */     public MaskParser.IdentifierContext identifier(int i) {
/*  909 */       return (MaskParser.IdentifierContext)getRuleContext(MaskParser.IdentifierContext.class, i);
/*      */     }
/*  911 */     public TerminalNode EQUALS() { return getToken(38, 0); }
/*  912 */     public TerminalNode UNSIGNED_INTEGER() { return getToken(29, 0); } public List<TerminalNode> PLUS() {
/*  913 */       return getTokens(34);
/*      */     } public TerminalNode PLUS(int i) {
/*  915 */       return getToken(34, i);
/*      */     } public List<TerminalNode> MINUS() {
/*  917 */       return getTokens(35);
/*      */     } public TerminalNode MINUS(int i) {
/*  919 */       return getToken(35, i);
/*      */     }
/*      */     public PropertyContext(ParserRuleContext parent, int invokingState) {
/*  922 */       super(parent, invokingState);
/*      */     } public int getRuleIndex() {
/*  924 */       return 5;
/*      */     }
/*      */     public void enterRule(ParseTreeListener listener) {
/*  927 */       if (listener instanceof MaskListener) ((MaskListener)listener).enterProperty(this); 
/*      */     }
/*      */     
/*      */     public void exitRule(ParseTreeListener listener) {
/*  931 */       if (listener instanceof MaskListener) ((MaskListener)listener).exitProperty(this); 
/*      */     }
/*      */     
/*      */     public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
/*  935 */       if (visitor instanceof MaskVisitor) return ((MaskVisitor)visitor).visitProperty(this); 
/*  936 */       return (T)visitor.visitChildren((RuleNode)this);
/*      */     }
/*      */   }
/*      */   
/*      */   public final PropertyContext property() throws RecognitionException {
/*  941 */     PropertyContext _localctx = new PropertyContext(this._ctx, getState());
/*  942 */     enterRule(_localctx, 10, 5);
/*      */     try {
/*      */       int _la;
/*  945 */       enterOuterAlt(_localctx, 1);
/*      */       
/*  947 */       setState(126);
/*  948 */       identifier();
/*  949 */       setState(127);
/*  950 */       match(38);
/*  951 */       setState(136);
/*  952 */       this._errHandler.sync(this);
/*  953 */       switch (this._input.LA(1)) {
/*      */         
/*      */         case 32:
/*  956 */           setState(128);
/*  957 */           identifier();
/*      */           break;
/*      */ 
/*      */         
/*      */         case 29:
/*      */         case 34:
/*      */         case 35:
/*  964 */           setState(132);
/*  965 */           this._errHandler.sync(this);
/*  966 */           _la = this._input.LA(1);
/*  967 */           while (_la == 34 || _la == 35) {
/*      */ 
/*      */             
/*  970 */             setState(129);
/*  971 */             _la = this._input.LA(1);
/*  972 */             if (_la != 34 && _la != 35) {
/*  973 */               this._errHandler.recoverInline(this);
/*      */             } else {
/*      */               
/*  976 */               if (this._input.LA(1) == -1) this.matchedEOF = true; 
/*  977 */               this._errHandler.reportMatch(this);
/*  978 */               consume();
/*      */             } 
/*      */ 
/*      */             
/*  982 */             setState(134);
/*  983 */             this._errHandler.sync(this);
/*  984 */             _la = this._input.LA(1);
/*      */           } 
/*  986 */           setState(135);
/*  987 */           match(29);
/*      */           break;
/*      */         
/*      */         default:
/*  991 */           throw new NoViableAltException(this);
/*      */       } 
/*      */ 
/*      */     
/*  995 */     } catch (RecognitionException re) {
/*  996 */       _localctx.exception = re;
/*  997 */       this._errHandler.reportError(this, re);
/*  998 */       this._errHandler.recover(this, re);
/*      */     } finally {
/*      */       
/* 1001 */       exitRule();
/*      */     } 
/* 1003 */     return _localctx;
/*      */   }
/*      */   
/*      */   public static class NearContext extends ParserRuleContext {
/*      */     public MaskParser.NumericContext numeric() {
/* 1008 */       return (MaskParser.NumericContext)getRuleContext(MaskParser.NumericContext.class, 0);
/*      */     }
/*      */     public NearContext(ParserRuleContext parent, int invokingState) {
/* 1011 */       super(parent, invokingState);
/*      */     } public int getRuleIndex() {
/* 1013 */       return 6;
/*      */     }
/*      */     public void enterRule(ParseTreeListener listener) {
/* 1016 */       if (listener instanceof MaskListener) ((MaskListener)listener).enterNear(this); 
/*      */     }
/*      */     
/*      */     public void exitRule(ParseTreeListener listener) {
/* 1020 */       if (listener instanceof MaskListener) ((MaskListener)listener).exitNear(this); 
/*      */     }
/*      */     
/*      */     public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
/* 1024 */       if (visitor instanceof MaskVisitor) return ((MaskVisitor)visitor).visitNear(this); 
/* 1025 */       return (T)visitor.visitChildren((RuleNode)this);
/*      */     }
/*      */   }
/*      */   
/*      */   public final NearContext near() throws RecognitionException {
/* 1030 */     NearContext _localctx = new NearContext(this._ctx, getState());
/* 1031 */     enterRule(_localctx, 12, 6);
/*      */     
/*      */     try {
/* 1034 */       enterOuterAlt(_localctx, 1);
/*      */       
/* 1036 */       setState(138);
/* 1037 */       match(17);
/* 1038 */       setState(143);
/* 1039 */       this._errHandler.sync(this);
/* 1040 */       int _la = this._input.LA(1);
/* 1041 */       if (_la == 2)
/*      */       {
/* 1043 */         setState(139);
/* 1044 */         match(2);
/* 1045 */         setState(140);
/* 1046 */         numeric(0);
/* 1047 */         setState(141);
/* 1048 */         match(4);
/*      */       
/*      */       }
/*      */ 
/*      */     
/*      */     }
/* 1054 */     catch (RecognitionException re) {
/* 1055 */       _localctx.exception = re;
/* 1056 */       this._errHandler.reportError(this, re);
/* 1057 */       this._errHandler.recover(this, re);
/*      */     } finally {
/*      */       
/* 1060 */       exitRule();
/*      */     } 
/* 1062 */     return _localctx;
/*      */   }
/*      */   
/*      */   public static class SingleContext extends ParserRuleContext {
/*      */     public SingleContext(ParserRuleContext parent, int invokingState) {
/* 1067 */       super(parent, invokingState);
/*      */     } public int getRuleIndex() {
/* 1069 */       return 7;
/*      */     }
/*      */     public void enterRule(ParseTreeListener listener) {
/* 1072 */       if (listener instanceof MaskListener) ((MaskListener)listener).enterSingle(this); 
/*      */     }
/*      */     
/*      */     public void exitRule(ParseTreeListener listener) {
/* 1076 */       if (listener instanceof MaskListener) ((MaskListener)listener).exitSingle(this); 
/*      */     }
/*      */     
/*      */     public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
/* 1080 */       if (visitor instanceof MaskVisitor) return ((MaskVisitor)visitor).visitSingle(this); 
/* 1081 */       return (T)visitor.visitChildren((RuleNode)this);
/*      */     }
/*      */   }
/*      */   
/*      */   public final SingleContext single() throws RecognitionException {
/* 1086 */     SingleContext _localctx = new SingleContext(this._ctx, getState());
/* 1087 */     enterRule(_localctx, 14, 7);
/*      */     
/*      */     try {
/* 1090 */       enterOuterAlt(_localctx, 1);
/*      */       
/* 1092 */       setState(145);
/* 1093 */       int _la = this._input.LA(1);
/* 1094 */       if ((_la & 0xFFFFFFC0) != 0 || (1L << _la & 0x1C0000L) == 0L) {
/* 1095 */         this._errHandler.recoverInline(this);
/*      */       } else {
/*      */         
/* 1098 */         if (this._input.LA(1) == -1) this.matchedEOF = true; 
/* 1099 */         this._errHandler.reportMatch(this);
/* 1100 */         consume();
/*      */       }
/*      */     
/*      */     }
/* 1104 */     catch (RecognitionException re) {
/* 1105 */       _localctx.exception = re;
/* 1106 */       this._errHandler.reportError(this, re);
/* 1107 */       this._errHandler.recover(this, re);
/*      */     } finally {
/*      */       
/* 1110 */       exitRule();
/*      */     } 
/* 1112 */     return _localctx;
/*      */   }
/*      */   
/*      */   public static class CmpBlockContext extends ParserRuleContext { public TerminalNode BLOCK() {
/* 1116 */       return getToken(30, 0);
/*      */     } public MaskParser.NearContext near() {
/* 1118 */       return (MaskParser.NearContext)getRuleContext(MaskParser.NearContext.class, 0);
/*      */     }
/*      */     public CmpBlockContext(ParserRuleContext parent, int invokingState) {
/* 1121 */       super(parent, invokingState);
/*      */     } public int getRuleIndex() {
/* 1123 */       return 8;
/*      */     }
/*      */     public void enterRule(ParseTreeListener listener) {
/* 1126 */       if (listener instanceof MaskListener) ((MaskListener)listener).enterCmpBlock(this); 
/*      */     }
/*      */     
/*      */     public void exitRule(ParseTreeListener listener) {
/* 1130 */       if (listener instanceof MaskListener) ((MaskListener)listener).exitCmpBlock(this); 
/*      */     }
/*      */     
/*      */     public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
/* 1134 */       if (visitor instanceof MaskVisitor) return ((MaskVisitor)visitor).visitCmpBlock(this); 
/* 1135 */       return (T)visitor.visitChildren((RuleNode)this);
/*      */     } }
/*      */ 
/*      */   
/*      */   public final CmpBlockContext cmpBlock() throws RecognitionException {
/* 1140 */     CmpBlockContext _localctx = new CmpBlockContext(this._ctx, getState());
/* 1141 */     enterRule(_localctx, 16, 8);
/*      */     try {
/* 1143 */       setState(153);
/* 1144 */       this._errHandler.sync(this);
/* 1145 */       switch (this._input.LA(1)) {
/*      */         case 30:
/* 1147 */           enterOuterAlt(_localctx, 1);
/*      */           
/* 1149 */           setState(147);
/* 1150 */           match(30);
/*      */           break;
/*      */         
/*      */         case 21:
/* 1154 */           enterOuterAlt(_localctx, 2);
/*      */           
/* 1156 */           setState(148);
/* 1157 */           match(21);
/*      */           break;
/*      */         
/*      */         case 22:
/* 1161 */           enterOuterAlt(_localctx, 3);
/*      */           
/* 1163 */           setState(149);
/* 1164 */           match(22);
/*      */           break;
/*      */         
/*      */         case 17:
/* 1168 */           enterOuterAlt(_localctx, 4);
/*      */           
/* 1170 */           setState(150);
/* 1171 */           near();
/*      */           break;
/*      */         
/*      */         case 23:
/* 1175 */           enterOuterAlt(_localctx, 5);
/*      */           
/* 1177 */           setState(151);
/* 1178 */           match(23);
/*      */           break;
/*      */         
/*      */         case 24:
/* 1182 */           enterOuterAlt(_localctx, 6);
/*      */           
/* 1184 */           setState(152);
/* 1185 */           match(24);
/*      */           break;
/*      */         
/*      */         default:
/* 1189 */           throw new NoViableAltException(this);
/*      */       } 
/*      */     
/* 1192 */     } catch (RecognitionException re) {
/* 1193 */       _localctx.exception = re;
/* 1194 */       this._errHandler.reportError(this, re);
/* 1195 */       this._errHandler.recover(this, re);
/*      */     } finally {
/*      */       
/* 1198 */       exitRule();
/*      */     } 
/* 1200 */     return _localctx;
/*      */   }
/*      */   
/*      */   public static class CmpBiomeContext extends ParserRuleContext { public TerminalNode BIOME() {
/* 1204 */       return getToken(31, 0);
/*      */     } public CmpBiomeContext(ParserRuleContext parent, int invokingState) {
/* 1206 */       super(parent, invokingState);
/*      */     } public int getRuleIndex() {
/* 1208 */       return 9;
/*      */     }
/*      */     public void enterRule(ParseTreeListener listener) {
/* 1211 */       if (listener instanceof MaskListener) ((MaskListener)listener).enterCmpBiome(this); 
/*      */     }
/*      */     
/*      */     public void exitRule(ParseTreeListener listener) {
/* 1215 */       if (listener instanceof MaskListener) ((MaskListener)listener).exitCmpBiome(this); 
/*      */     }
/*      */     
/*      */     public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
/* 1219 */       if (visitor instanceof MaskVisitor) return ((MaskVisitor)visitor).visitCmpBiome(this); 
/* 1220 */       return (T)visitor.visitChildren((RuleNode)this);
/*      */     } }
/*      */ 
/*      */   
/*      */   public final CmpBiomeContext cmpBiome() throws RecognitionException {
/* 1225 */     CmpBiomeContext _localctx = new CmpBiomeContext(this._ctx, getState());
/* 1226 */     enterRule(_localctx, 18, 9);
/*      */     try {
/* 1228 */       enterOuterAlt(_localctx, 1);
/*      */       
/* 1230 */       setState(155);
/* 1231 */       match(31);
/*      */     
/*      */     }
/* 1234 */     catch (RecognitionException re) {
/* 1235 */       _localctx.exception = re;
/* 1236 */       this._errHandler.reportError(this, re);
/* 1237 */       this._errHandler.recover(this, re);
/*      */     } finally {
/*      */       
/* 1240 */       exitRule();
/*      */     } 
/* 1242 */     return _localctx;
/*      */   }
/*      */   
/*      */   public static class CmpNumericContext extends ParserRuleContext {
/*      */     public CmpNumericContext(ParserRuleContext parent, int invokingState) {
/* 1247 */       super(parent, invokingState);
/*      */     } public int getRuleIndex() {
/* 1249 */       return 10;
/*      */     }
/*      */     public void enterRule(ParseTreeListener listener) {
/* 1252 */       if (listener instanceof MaskListener) ((MaskListener)listener).enterCmpNumeric(this); 
/*      */     }
/*      */     
/*      */     public void exitRule(ParseTreeListener listener) {
/* 1256 */       if (listener instanceof MaskListener) ((MaskListener)listener).exitCmpNumeric(this); 
/*      */     }
/*      */     
/*      */     public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
/* 1260 */       if (visitor instanceof MaskVisitor) return ((MaskVisitor)visitor).visitCmpNumeric(this); 
/* 1261 */       return (T)visitor.visitChildren((RuleNode)this);
/*      */     }
/*      */   }
/*      */   
/*      */   public final CmpNumericContext cmpNumeric() throws RecognitionException {
/* 1266 */     CmpNumericContext _localctx = new CmpNumericContext(this._ctx, getState());
/* 1267 */     enterRule(_localctx, 20, 10);
/*      */     
/*      */     try {
/* 1270 */       enterOuterAlt(_localctx, 1);
/*      */       
/* 1272 */       setState(157);
/* 1273 */       int _la = this._input.LA(1);
/* 1274 */       if ((_la & 0xFFFFFFC0) != 0 || (1L << _la & 0x1E000000L) == 0L) {
/* 1275 */         this._errHandler.recoverInline(this);
/*      */       } else {
/*      */         
/* 1278 */         if (this._input.LA(1) == -1) this.matchedEOF = true; 
/* 1279 */         this._errHandler.reportMatch(this);
/* 1280 */         consume();
/*      */       }
/*      */     
/*      */     }
/* 1284 */     catch (RecognitionException re) {
/* 1285 */       _localctx.exception = re;
/* 1286 */       this._errHandler.reportError(this, re);
/* 1287 */       this._errHandler.recover(this, re);
/*      */     } finally {
/*      */       
/* 1290 */       exitRule();
/*      */     } 
/* 1292 */     return _localctx;
/*      */   }
/*      */   
/*      */   public static class NumericContext extends ParserRuleContext {
/*      */     public NumericContext(ParserRuleContext parent, int invokingState) {
/* 1297 */       super(parent, invokingState);
/*      */     } public int getRuleIndex() {
/* 1299 */       return 11;
/*      */     }
/*      */     public NumericContext() {}
/*      */     public void copyFrom(NumericContext ctx) {
/* 1303 */       copyFrom(ctx);
/*      */     }
/*      */   }
/*      */   
/*      */   public static class NumericPowContext extends NumericContext { public List<MaskParser.NumericContext> numeric() {
/* 1308 */       return getRuleContexts(MaskParser.NumericContext.class);
/*      */     }
/*      */     public MaskParser.NumericContext numeric(int i) {
/* 1311 */       return (MaskParser.NumericContext)getRuleContext(MaskParser.NumericContext.class, i);
/*      */     }
/* 1313 */     public TerminalNode POW() { return getToken(33, 0); } public NumericPowContext(MaskParser.NumericContext ctx) {
/* 1314 */       copyFrom(ctx);
/*      */     }
/*      */     public void enterRule(ParseTreeListener listener) {
/* 1317 */       if (listener instanceof MaskListener) ((MaskListener)listener).enterNumericPow(this); 
/*      */     }
/*      */     
/*      */     public void exitRule(ParseTreeListener listener) {
/* 1321 */       if (listener instanceof MaskListener) ((MaskListener)listener).exitNumericPow(this); 
/*      */     }
/*      */     
/*      */     public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
/* 1325 */       if (visitor instanceof MaskVisitor) return ((MaskVisitor)visitor).visitNumericPow(this); 
/* 1326 */       return (T)visitor.visitChildren((RuleNode)this);
/*      */     } }
/*      */   
/*      */   public static class NumericMultOrDivContext extends NumericContext { public Token op;
/*      */     
/*      */     public List<MaskParser.NumericContext> numeric() {
/* 1332 */       return getRuleContexts(MaskParser.NumericContext.class);
/*      */     }
/*      */     public MaskParser.NumericContext numeric(int i) {
/* 1335 */       return (MaskParser.NumericContext)getRuleContext(MaskParser.NumericContext.class, i);
/*      */     }
/* 1337 */     public TerminalNode MULTIPLY() { return getToken(36, 0); }
/* 1338 */     public TerminalNode DIVIDE() { return getToken(37, 0); } public NumericMultOrDivContext(MaskParser.NumericContext ctx) {
/* 1339 */       copyFrom(ctx);
/*      */     }
/*      */     public void enterRule(ParseTreeListener listener) {
/* 1342 */       if (listener instanceof MaskListener) ((MaskListener)listener).enterNumericMultOrDiv(this); 
/*      */     }
/*      */     
/*      */     public void exitRule(ParseTreeListener listener) {
/* 1346 */       if (listener instanceof MaskListener) ((MaskListener)listener).exitNumericMultOrDiv(this); 
/*      */     }
/*      */     
/*      */     public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
/* 1350 */       if (visitor instanceof MaskVisitor) return ((MaskVisitor)visitor).visitNumericMultOrDiv(this); 
/* 1351 */       return (T)visitor.visitChildren((RuleNode)this);
/*      */     } }
/*      */ 
/*      */   
/*      */   public static class NumericParenContext extends NumericContext { public MaskParser.NumericContext numeric() {
/* 1356 */       return (MaskParser.NumericContext)getRuleContext(MaskParser.NumericContext.class, 0);
/*      */     } public NumericParenContext(MaskParser.NumericContext ctx) {
/* 1358 */       copyFrom(ctx);
/*      */     }
/*      */     public void enterRule(ParseTreeListener listener) {
/* 1361 */       if (listener instanceof MaskListener) ((MaskListener)listener).enterNumericParen(this); 
/*      */     }
/*      */     
/*      */     public void exitRule(ParseTreeListener listener) {
/* 1365 */       if (listener instanceof MaskListener) ((MaskListener)listener).exitNumericParen(this); 
/*      */     }
/*      */     
/*      */     public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
/* 1369 */       if (visitor instanceof MaskVisitor) return ((MaskVisitor)visitor).visitNumericParen(this); 
/* 1370 */       return (T)visitor.visitChildren((RuleNode)this);
/*      */     } }
/*      */   
/*      */   public static class NumericAddOrSubtractContext extends NumericContext { public Token op;
/*      */     
/*      */     public List<MaskParser.NumericContext> numeric() {
/* 1376 */       return getRuleContexts(MaskParser.NumericContext.class);
/*      */     }
/*      */     public MaskParser.NumericContext numeric(int i) {
/* 1379 */       return (MaskParser.NumericContext)getRuleContext(MaskParser.NumericContext.class, i);
/*      */     }
/* 1381 */     public TerminalNode PLUS() { return getToken(34, 0); }
/* 1382 */     public TerminalNode MINUS() { return getToken(35, 0); } public NumericAddOrSubtractContext(MaskParser.NumericContext ctx) {
/* 1383 */       copyFrom(ctx);
/*      */     }
/*      */     public void enterRule(ParseTreeListener listener) {
/* 1386 */       if (listener instanceof MaskListener) ((MaskListener)listener).enterNumericAddOrSubtract(this); 
/*      */     }
/*      */     
/*      */     public void exitRule(ParseTreeListener listener) {
/* 1390 */       if (listener instanceof MaskListener) ((MaskListener)listener).exitNumericAddOrSubtract(this); 
/*      */     }
/*      */     
/*      */     public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
/* 1394 */       if (visitor instanceof MaskVisitor) return ((MaskVisitor)visitor).visitNumericAddOrSubtract(this); 
/* 1395 */       return (T)visitor.visitChildren((RuleNode)this);
/*      */     } }
/*      */ 
/*      */   
/* 1399 */   public static class NumericLiteralContext extends NumericContext { public TerminalNode UNSIGNED_INTEGER() { return getToken(29, 0); } public List<TerminalNode> PLUS() {
/* 1400 */       return getTokens(34);
/*      */     } public TerminalNode PLUS(int i) {
/* 1402 */       return getToken(34, i);
/*      */     } public List<TerminalNode> MINUS() {
/* 1404 */       return getTokens(35);
/*      */     } public TerminalNode MINUS(int i) {
/* 1406 */       return getToken(35, i);
/*      */     } public NumericLiteralContext(MaskParser.NumericContext ctx) {
/* 1408 */       copyFrom(ctx);
/*      */     }
/*      */     public void enterRule(ParseTreeListener listener) {
/* 1411 */       if (listener instanceof MaskListener) ((MaskListener)listener).enterNumericLiteral(this); 
/*      */     }
/*      */     
/*      */     public void exitRule(ParseTreeListener listener) {
/* 1415 */       if (listener instanceof MaskListener) ((MaskListener)listener).exitNumericLiteral(this); 
/*      */     }
/*      */     
/*      */     public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
/* 1419 */       if (visitor instanceof MaskVisitor) return ((MaskVisitor)visitor).visitNumericLiteral(this); 
/* 1420 */       return (T)visitor.visitChildren((RuleNode)this);
/*      */     } }
/*      */ 
/*      */   
/*      */   public final NumericContext numeric() throws RecognitionException {
/* 1425 */     return numeric(0);
/*      */   }
/*      */   
/*      */   private NumericContext numeric(int _p) throws RecognitionException {
/* 1429 */     ParserRuleContext _parentctx = this._ctx;
/* 1430 */     int _parentState = getState();
/* 1431 */     NumericContext _localctx = new NumericContext(this._ctx, _parentState);
/* 1432 */     NumericContext _prevctx = _localctx;
/* 1433 */     int _startState = 22;
/* 1434 */     enterRecursionRule(_localctx, 22, 11, _p);
/*      */     
/*      */     try {
/*      */       int _la;
/* 1438 */       enterOuterAlt(_localctx, 1);
/*      */       
/* 1440 */       setState(171);
/* 1441 */       this._errHandler.sync(this);
/* 1442 */       switch (this._input.LA(1)) {
/*      */         
/*      */         case 2:
/* 1445 */           _localctx = new NumericParenContext(_localctx);
/* 1446 */           this._ctx = _localctx;
/* 1447 */           _prevctx = _localctx;
/*      */           
/* 1449 */           setState(160);
/* 1450 */           match(2);
/* 1451 */           setState(161);
/* 1452 */           numeric(0);
/* 1453 */           setState(162);
/* 1454 */           match(4);
/*      */           break;
/*      */ 
/*      */         
/*      */         case 29:
/*      */         case 34:
/*      */         case 35:
/* 1461 */           _localctx = new NumericLiteralContext(_localctx);
/* 1462 */           this._ctx = _localctx;
/* 1463 */           _prevctx = _localctx;
/* 1464 */           setState(167);
/* 1465 */           this._errHandler.sync(this);
/* 1466 */           _la = this._input.LA(1);
/* 1467 */           while (_la == 34 || _la == 35) {
/*      */ 
/*      */             
/* 1470 */             setState(164);
/* 1471 */             _la = this._input.LA(1);
/* 1472 */             if (_la != 34 && _la != 35) {
/* 1473 */               this._errHandler.recoverInline(this);
/*      */             } else {
/*      */               
/* 1476 */               if (this._input.LA(1) == -1) this.matchedEOF = true; 
/* 1477 */               this._errHandler.reportMatch(this);
/* 1478 */               consume();
/*      */             } 
/*      */ 
/*      */             
/* 1482 */             setState(169);
/* 1483 */             this._errHandler.sync(this);
/* 1484 */             _la = this._input.LA(1);
/*      */           } 
/* 1486 */           setState(170);
/* 1487 */           match(29);
/*      */           break;
/*      */         
/*      */         default:
/* 1491 */           throw new NoViableAltException(this);
/*      */       } 
/* 1493 */       this._ctx.stop = this._input.LT(-1);
/* 1494 */       setState(184);
/* 1495 */       this._errHandler.sync(this);
/* 1496 */       int _alt = ((ParserATNSimulator)getInterpreter()).adaptivePredict(this._input, 19, this._ctx);
/* 1497 */       while (_alt != 2 && _alt != 0) {
/* 1498 */         if (_alt == 1) {
/* 1499 */           if (this._parseListeners != null) triggerExitRuleEvent(); 
/* 1500 */           _prevctx = _localctx;
/*      */           
/* 1502 */           setState(182);
/* 1503 */           this._errHandler.sync(this);
/* 1504 */           switch (((ParserATNSimulator)getInterpreter()).adaptivePredict(this._input, 18, this._ctx)) {
/*      */             
/*      */             case 1:
/* 1507 */               _localctx = new NumericPowContext(new NumericContext(_parentctx, _parentState));
/* 1508 */               pushNewRecursionContext(_localctx, _startState, 11);
/* 1509 */               setState(173);
/* 1510 */               if (!precpred((RuleContext)this._ctx, 5)) throw new FailedPredicateException(this, "precpred(_ctx, 5)"); 
/* 1511 */               setState(174);
/* 1512 */               match(33);
/* 1513 */               setState(175);
/* 1514 */               numeric(6);
/*      */               break;
/*      */ 
/*      */             
/*      */             case 2:
/* 1519 */               _localctx = new NumericMultOrDivContext(new NumericContext(_parentctx, _parentState));
/* 1520 */               pushNewRecursionContext(_localctx, _startState, 11);
/* 1521 */               setState(176);
/* 1522 */               if (!precpred((RuleContext)this._ctx, 4)) throw new FailedPredicateException(this, "precpred(_ctx, 4)"); 
/* 1523 */               setState(177);
/* 1524 */               ((NumericMultOrDivContext)_localctx).op = this._input.LT(1);
/* 1525 */               _la = this._input.LA(1);
/* 1526 */               if (_la != 36 && _la != 37) {
/* 1527 */                 ((NumericMultOrDivContext)_localctx).op = this._errHandler.recoverInline(this);
/*      */               } else {
/*      */                 
/* 1530 */                 if (this._input.LA(1) == -1) this.matchedEOF = true; 
/* 1531 */                 this._errHandler.reportMatch(this);
/* 1532 */                 consume();
/*      */               } 
/* 1534 */               setState(178);
/* 1535 */               numeric(5);
/*      */               break;
/*      */ 
/*      */             
/*      */             case 3:
/* 1540 */               _localctx = new NumericAddOrSubtractContext(new NumericContext(_parentctx, _parentState));
/* 1541 */               pushNewRecursionContext(_localctx, _startState, 11);
/* 1542 */               setState(179);
/* 1543 */               if (!precpred((RuleContext)this._ctx, 3)) throw new FailedPredicateException(this, "precpred(_ctx, 3)"); 
/* 1544 */               setState(180);
/* 1545 */               ((NumericAddOrSubtractContext)_localctx).op = this._input.LT(1);
/* 1546 */               _la = this._input.LA(1);
/* 1547 */               if (_la != 34 && _la != 35) {
/* 1548 */                 ((NumericAddOrSubtractContext)_localctx).op = this._errHandler.recoverInline(this);
/*      */               } else {
/*      */                 
/* 1551 */                 if (this._input.LA(1) == -1) this.matchedEOF = true; 
/* 1552 */                 this._errHandler.reportMatch(this);
/* 1553 */                 consume();
/*      */               } 
/* 1555 */               setState(181);
/* 1556 */               numeric(4);
/*      */               break;
/*      */           } 
/*      */ 
/*      */         
/*      */         } 
/* 1562 */         setState(186);
/* 1563 */         this._errHandler.sync(this);
/* 1564 */         _alt = ((ParserATNSimulator)getInterpreter()).adaptivePredict(this._input, 19, this._ctx);
/*      */       }
/*      */     
/*      */     }
/* 1568 */     catch (RecognitionException re) {
/* 1569 */       _localctx.exception = re;
/* 1570 */       this._errHandler.reportError(this, re);
/* 1571 */       this._errHandler.recover(this, re);
/*      */     } finally {
/*      */       
/* 1574 */       unrollRecursionContexts(_parentctx);
/*      */     } 
/* 1576 */     return _localctx;
/*      */   }
/*      */   
/*      */   public static class IdentifierContext extends ParserRuleContext { public TerminalNode IDENTIFIER_FRAGMENT() {
/* 1580 */       return getToken(32, 0);
/*      */     } public IdentifierContext(ParserRuleContext parent, int invokingState) {
/* 1582 */       super(parent, invokingState);
/*      */     } public int getRuleIndex() {
/* 1584 */       return 12;
/*      */     }
/*      */     public void enterRule(ParseTreeListener listener) {
/* 1587 */       if (listener instanceof MaskListener) ((MaskListener)listener).enterIdentifier(this); 
/*      */     }
/*      */     
/*      */     public void exitRule(ParseTreeListener listener) {
/* 1591 */       if (listener instanceof MaskListener) ((MaskListener)listener).exitIdentifier(this); 
/*      */     }
/*      */     
/*      */     public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
/* 1595 */       if (visitor instanceof MaskVisitor) return ((MaskVisitor)visitor).visitIdentifier(this); 
/* 1596 */       return (T)visitor.visitChildren((RuleNode)this);
/*      */     } }
/*      */ 
/*      */   
/*      */   public final IdentifierContext identifier() throws RecognitionException {
/* 1601 */     IdentifierContext _localctx = new IdentifierContext(this._ctx, getState());
/* 1602 */     enterRule(_localctx, 24, 12);
/*      */     try {
/* 1604 */       enterOuterAlt(_localctx, 1);
/*      */       
/* 1606 */       setState(187);
/* 1607 */       match(32);
/*      */     
/*      */     }
/* 1610 */     catch (RecognitionException re) {
/* 1611 */       _localctx.exception = re;
/* 1612 */       this._errHandler.reportError(this, re);
/* 1613 */       this._errHandler.recover(this, re);
/*      */     } finally {
/*      */       
/* 1616 */       exitRule();
/*      */     } 
/* 1618 */     return _localctx;
/*      */   }
/*      */   
/*      */   public boolean sempred(RuleContext _localctx, int ruleIndex, int predIndex) {
/* 1622 */     switch (ruleIndex) {
/*      */       case 1:
/* 1624 */         return maskElement_sempred((MaskElementContext)_localctx, predIndex);
/*      */       case 11:
/* 1626 */         return numeric_sempred((NumericContext)_localctx, predIndex);
/*      */     } 
/* 1628 */     return true;
/*      */   }
/*      */   private boolean maskElement_sempred(MaskElementContext _localctx, int predIndex) {
/* 1631 */     switch (predIndex) {
/*      */       case 0:
/* 1633 */         return precpred((RuleContext)this._ctx, 3);
/*      */       case 1:
/* 1635 */         return precpred((RuleContext)this._ctx, 2);
/*      */     } 
/* 1637 */     return true;
/*      */   }
/*      */   private boolean numeric_sempred(NumericContext _localctx, int predIndex) {
/* 1640 */     switch (predIndex) {
/*      */       case 2:
/* 1642 */         return precpred((RuleContext)this._ctx, 5);
/*      */       case 3:
/* 1644 */         return precpred((RuleContext)this._ctx, 4);
/*      */       case 4:
/* 1646 */         return precpred((RuleContext)this._ctx, 3);
/*      */     } 
/* 1648 */     return true;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/* 1711 */   public static final ATN _ATN = (new ATNDeserializer())
/* 1712 */     .deserialize("\003悋Ꜫ脳맭䅼㯧瞆奤\003.À\004\002\t\002\004\003\t\003\004\004\t\004\004\005\t\005\004\006\t\006\004\007\t\007\004\b\t\b\004\t\t\t\004\n\t\n\004\013\t\013\004\f\t\f\004\r\t\r\004\016\t\016\003\002\003\002\003\002\003\003\003\003\003\003\003\003\003\003\003\003\003\003\003\003\003\003\003\003\003\003\003\003\003\003\003\003\003\003\003\003\003\003\003\003\003\003\003\003\003\003\003\003\003\003\003\003\003\003\003\003\003\003\003\003\003\003\003\003\003\003\003\003\005\003@\n\003\003\003\003\003\003\003\003\003\003\003\003\003\007\003H\n\003\f\003\016\003K\013\003\003\004\003\004\003\004\003\004\003\004\007\004R\n\004\f\004\016\004U\013\004\003\004\005\004X\n\004\003\004\003\004\005\004\\\n\004\003\005\003\005\003\005\003\005\003\005\007\005c\n\005\f\005\016\005f\013\005\003\005\005\005i\n\005\003\005\003\005\005\005m\n\005\003\006\003\006\003\006\003\006\003\006\003\006\003\006\007\006v\n\006\f\006\016\006y\013\006\003\006\003\006\005\006}\n\006\005\006\n\006\003\007\003\007\003\007\003\007\007\007\n\007\f\007\016\007\013\007\003\007\005\007\n\007\003\b\003\b\003\b\003\b\003\b\005\b\n\b\003\t\003\t\003\n\003\n\003\n\003\n\003\n\003\n\005\n\n\n\003\013\003\013\003\f\003\f\003\r\003\r\003\r\003\r\003\r\003\r\007\r¨\n\r\f\r\016\r«\013\r\003\r\005\r®\n\r\003\r\003\r\003\r\003\r\003\r\003\r\003\r\003\r\003\r\007\r¹\n\r\f\r\016\r¼\013\r\003\016\003\016\003\016\002\004\004\030\017\002\004\006\b\n\f\016\020\022\024\026\030\032\002\n\004\002((--\003\002(-\003\002\n\f\003\002\r\017\003\002$%\003\002\024\026\003\002\033\036\003\002&'\002Ð\002\034\003\002\002\002\004?\003\002\002\002\006[\003\002\002\002\bl\003\002\002\002\n~\003\002\002\002\f\003\002\002\002\016\003\002\002\002\020\003\002\002\002\022\003\002\002\002\024\003\002\002\002\026\003\002\002\002\030­\003\002\002\002\032½\003\002\002\002\034\035\005\004\003\002\035\036\007\002\002\003\036\003\003\002\002\002\037 \b\003\001\002 !\007\003\002\002!\"\007\004\002\002\"#\005\030\r\002#$\007\005\002\002$%\005\030\r\002%&\007\005\002\002&'\005\030\r\002'(\007\006\002\002()\007\007\002\002)*\005\004\003\002*+\007\b\002\002+@\003\002\002\002,@\005\020\t\002-.\005\022\n\002./\t\002\002\002/0\005\b\005\0020@\003\002\002\00212\005\024\013\00223\t\002\002\00234\005\006\004\0024@\003\002\002\00256\005\026\f\00267\t\003\002\00278\005\030\r\0028@\003\002\002\0029:\007\t\002\002:@\005\004\003\006;<\007\004\002\002<=\005\004\003\002=>\007\006\002\002>@\003\002\002\002?\037\003\002\002\002?,\003\002\002\002?-\003\002\002\002?1\003\002\002\002?5\003\002\002\002?9\003\002\002\002?;\003\002\002\002@I\003\002\002\002AB\f\005\002\002BC\t\004\002\002CH\005\004\003\006DE\f\004\002\002EF\t\005\002\002FH\005\004\003\005GA\003\002\002\002GD\003\002\002\002HK\003\002\002\002IG\003\002\002\002IJ\003\002\002\002J\005\003\002\002\002KI\003\002\002\002L\\\005\032\016\002MN\007\020\002\002NS\005\032\016\002OP\007\005\002\002PR\005\032\016\002QO\003\002\002\002RU\003\002\002\002SQ\003\002\002\002ST\003\002\002\002TW\003\002\002\002US\003\002\002\002VX\007\005\002\002WV\003\002\002\002WX\003\002\002\002XY\003\002\002\002YZ\007\021\002\002Z\\\003\002\002\002[L\003\002\002\002[M\003\002\002\002\\\007\003\002\002\002]m\005\n\006\002^_\007\020\002\002_d\005\n\006\002`a\007\005\002\002ac\005\n\006\002b`\003\002\002\002cf\003\002\002\002db\003\002\002\002de\003\002\002\002eh\003\002\002\002fd\003\002\002\002gi\007\005\002\002hg\003\002\002\002hi\003\002\002\002ij\003\002\002\002jk\007\021\002\002km\003\002\002\002l]\003\002\002\002l^\003\002\002\002m\t\003\002\002\002no\007\022\002\002o\005\032\016\002p|\005\032\016\002qr\007\020\002\002rw\005\f\007\002st\007\005\002\002tv\005\f\007\002us\003\002\002\002vy\003\002\002\002wu\003\002\002\002wx\003\002\002\002xz\003\002\002\002yw\003\002\002\002z{\007\021\002\002{}\003\002\002\002|q\003\002\002\002|}\003\002\002\002}\003\002\002\002~n\003\002\002\002~p\003\002\002\002\013\003\002\002\002\005\032\016\002\007(\002\002\005\032\016\002\t\006\002\002\003\002\002\002\003\002\002\002\003\002\002\002\003\002\002\002\003\002\002\002\003\002\002\002\007\037\002\002\003\002\002\002\003\002\002\002\r\003\002\002\002\007\023\002\002\007\004\002\002\005\030\r\002\007\006\002\002\003\002\002\002\003\002\002\002\003\002\002\002\017\003\002\002\002\t\007\002\002\021\003\002\002\002\007 \002\002\007\027\002\002\007\030\002\002\005\016\b\002\007\031\002\002\007\032\002\002\003\002\002\002\003\002\002\002\003\002\002\002\003\002\002\002\003\002\002\002\003\002\002\002\023\003\002\002\002\007!\002\002\025\003\002\002\002 \t\b\002\002 \027\003\002\002\002¡¢\b\r\001\002¢£\007\004\002\002£¤\005\030\r\002¤¥\007\006\002\002¥®\003\002\002\002¦¨\t\006\002\002§¦\003\002\002\002¨«\003\002\002\002©§\003\002\002\002©ª\003\002\002\002ª¬\003\002\002\002«©\003\002\002\002¬®\007\037\002\002­¡\003\002\002\002­©\003\002\002\002®º\003\002\002\002¯°\f\007\002\002°±\007#\002\002±¹\005\030\r\b²³\f\006\002\002³´\t\t\002\002´¹\005\030\r\007µ¶\f\005\002\002¶·\t\006\002\002·¹\005\030\r\006¸¯\003\002\002\002¸²\003\002\002\002¸µ\003\002\002\002¹¼\003\002\002\002º¸\003\002\002\002º»\003\002\002\002»\031\003\002\002\002¼º\003\002\002\002½¾\007\"\002\002¾\033\003\002\002\002\026?GISW[dhlw|~©­¸º".toCharArray());
/*      */   static {
/* 1714 */     _decisionToDFA = new DFA[_ATN.getNumberOfDecisions()];
/* 1715 */     for (i = 0; i < _ATN.getNumberOfDecisions(); i++)
/* 1716 */       _decisionToDFA[i] = new DFA(_ATN.getDecisionState(i), i); 
/*      */   }
/*      */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\mask\antlr\MaskParser.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */