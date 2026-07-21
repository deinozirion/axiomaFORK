package com.auth0.jwt.interfaces;

public interface Header {
  String getAlgorithm();
  
  String getType();
  
  String getContentType();
  
  String getKeyId();
  
  Claim getHeaderClaim(String paramString);
}


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\auth0\jwt\interfaces\Header.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */