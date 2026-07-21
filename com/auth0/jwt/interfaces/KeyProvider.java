package com.auth0.jwt.interfaces;

interface KeyProvider<U extends java.security.PublicKey, R extends java.security.PrivateKey> {
  U getPublicKeyById(String paramString);
  
  R getPrivateKey();
  
  String getPrivateKeyId();
}


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\auth0\jwt\interfaces\KeyProvider.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */