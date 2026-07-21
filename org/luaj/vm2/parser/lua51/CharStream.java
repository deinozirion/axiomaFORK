package org.luaj.vm2.parser.lua51;

import java.io.IOException;

public interface CharStream {
  char readChar() throws IOException;
  
  int getBeginColumn();
  
  int getBeginLine();
  
  int getEndColumn();
  
  int getEndLine();
  
  void backup(int paramInt);
  
  char beginToken() throws IOException;
  
  String getImage();
  
  char[] getSuffix(int paramInt);
  
  void done();
  
  int getTabSize();
  
  void setTabSize(int paramInt);
  
  boolean isTrackLineColumn();
  
  void setTrackLineColumn(boolean paramBoolean);
}


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\org\luaj\vm2\parser\lua51\CharStream.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */