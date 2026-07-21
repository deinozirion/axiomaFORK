package com.moulberry.axiom.editor.palette;

import java.util.List;

@FunctionalInterface
public interface EditorPaletteConsumer {
  void accept(String paramString, List<CustomBlockStateOrTombstone> paramList);
}


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\editor\palette\EditorPalette$EditorPaletteConsumer.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */