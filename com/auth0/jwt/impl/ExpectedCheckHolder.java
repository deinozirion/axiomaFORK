package com.auth0.jwt.impl;

import com.auth0.jwt.interfaces.Claim;
import com.auth0.jwt.interfaces.DecodedJWT;

public interface ExpectedCheckHolder {
  String getClaimName();
  
  boolean verify(Claim paramClaim, DecodedJWT paramDecodedJWT);
}


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\auth0\jwt\impl\ExpectedCheckHolder.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */