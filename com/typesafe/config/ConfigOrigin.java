package com.typesafe.config;

import java.net.URL;
import java.util.List;

public interface ConfigOrigin {
  String description();
  
  String filename();
  
  URL url();
  
  String resource();
  
  int lineNumber();
  
  List<String> comments();
  
  ConfigOrigin withComments(List<String> paramList);
  
  ConfigOrigin withLineNumber(int paramInt);
}


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\typesafe\config\ConfigOrigin.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */