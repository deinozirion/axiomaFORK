/*    */ package com.ezylang.axiom.evalex;
/*    */ 
/*    */ import lombok.Generated;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class BaseException
/*    */   extends Exception
/*    */ {
/*    */   private final int startPosition;
/*    */   private final int endPosition;
/*    */   private final String tokenString;
/*    */   private final String message;
/*    */   
/*    */   @Generated
/*    */   public boolean equals(Object o) {
/* 23 */     if (o == this) return true;  if (!(o instanceof BaseException)) return false;  BaseException other = (BaseException)o; if (!other.canEqual(this)) return false;  if (getStartPosition() != other.getStartPosition()) return false;  if (getEndPosition() != other.getEndPosition()) return false;  Object this$tokenString = getTokenString(), other$tokenString = other.getTokenString(); if ((this$tokenString == null) ? (other$tokenString != null) : !this$tokenString.equals(other$tokenString)) return false;  Object this$message = getMessage(), other$message = other.getMessage(); return !((this$message == null) ? (other$message != null) : !this$message.equals(other$message)); } @Generated protected boolean canEqual(Object other) { return other instanceof BaseException; } @Generated public int hashCode() { int PRIME = 59; result = 1; result = result * 59 + getStartPosition(); result = result * 59 + getEndPosition(); Object $tokenString = getTokenString(); result = result * 59 + (($tokenString == null) ? 43 : $tokenString.hashCode()); Object $message = getMessage(); return result * 59 + (($message == null) ? 43 : $message.hashCode()); } @Generated
/* 24 */   public String toString() { return "BaseException(startPosition=" + getStartPosition() + ", endPosition=" + getEndPosition() + ", tokenString=" + getTokenString() + ", message=" + getMessage() + ")"; }
/*    */   
/*    */   @Generated
/* 27 */   public int getStartPosition() { return this.startPosition; } @Generated
/* 28 */   public int getEndPosition() { return this.endPosition; } @Generated
/* 29 */   public String getTokenString() { return this.tokenString; } @Generated
/* 30 */   public String getMessage() { return this.message; }
/*    */   
/*    */   public BaseException(int startPosition, int endPosition, String tokenString, String message) {
/* 33 */     super(message);
/* 34 */     this.startPosition = startPosition;
/* 35 */     this.endPosition = endPosition;
/* 36 */     this.tokenString = tokenString;
/* 37 */     this.message = super.getMessage();
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\ezylang\axiom\evalex\BaseException.class
 * Java compiler version: 11 (55.0)
 * JD-Core Version:       1.1.3
 */