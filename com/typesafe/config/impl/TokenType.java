/*    */ package com.typesafe.config.impl;
/*    */ 
/*    */ 
/*    */ 
/*    */ enum TokenType
/*    */ {
/*  7 */   START,
/*  8 */   END,
/*  9 */   COMMA,
/* 10 */   EQUALS,
/* 11 */   COLON,
/* 12 */   OPEN_CURLY,
/* 13 */   CLOSE_CURLY,
/* 14 */   OPEN_SQUARE,
/* 15 */   CLOSE_SQUARE,
/* 16 */   VALUE,
/* 17 */   NEWLINE,
/* 18 */   UNQUOTED_TEXT,
/* 19 */   IGNORED_WHITESPACE,
/* 20 */   SUBSTITUTION,
/* 21 */   PROBLEM,
/* 22 */   COMMENT,
/* 23 */   PLUS_EQUALS;
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\typesafe\config\impl\TokenType.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */