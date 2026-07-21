package org.luaj.vm2.server;

import java.io.InputStream;
import java.io.Reader;

public interface Launcher {
  Object[] launch(String paramString, Object[] paramArrayOfObject);
  
  Object[] launch(InputStream paramInputStream, Object[] paramArrayOfObject);
  
  Object[] launch(Reader paramReader, Object[] paramArrayOfObject);
}


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\org\luaj\vm2\server\Launcher.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */