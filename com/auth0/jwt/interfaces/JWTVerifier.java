package com.auth0.jwt.interfaces;

import com.auth0.jwt.exceptions.JWTVerificationException;

public interface JWTVerifier {
  DecodedJWT verify(String paramString) throws JWTVerificationException;
  
  DecodedJWT verify(DecodedJWT paramDecodedJWT) throws JWTVerificationException;
}


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\auth0\jwt\interfaces\JWTVerifier.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */