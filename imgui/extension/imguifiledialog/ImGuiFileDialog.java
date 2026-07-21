package imgui.extension.imguifiledialog;

import imgui.extension.imguifiledialog.callback.ImGuiFileDialogPaneFun;
import java.util.HashMap;

public final class ImGuiFileDialog {
  public static native void openDialog(String paramString1, String paramString2, String paramString3, String paramString4, String paramString5, int paramInt1, long paramLong, int paramInt2);
  
  public static native void openModal(String paramString1, String paramString2, String paramString3, String paramString4, String paramString5, int paramInt1, long paramLong, int paramInt2);
  
  public static native void openModal(String paramString1, String paramString2, String paramString3, String paramString4, int paramInt1, long paramLong, int paramInt2);
  
  public static native void openModal(String paramString1, String paramString2, String paramString3, String paramString4, String paramString5, ImGuiFileDialogPaneFun paramImGuiFileDialogPaneFun, float paramFloat, int paramInt1, long paramLong, int paramInt2);
  
  public static native void openModal(String paramString1, String paramString2, String paramString3, String paramString4, ImGuiFileDialogPaneFun paramImGuiFileDialogPaneFun, float paramFloat, int paramInt1, long paramLong, int paramInt2);
  
  public static native boolean display(String paramString, int paramInt, float paramFloat1, float paramFloat2, float paramFloat3, float paramFloat4);
  
  public static native void close();
  
  public static native boolean wasOpenedThisFrame(String paramString);
  
  public static native boolean wasOpenedThisFrame();
  
  public static native boolean isOpened(String paramString);
  
  public static native boolean isOpened();
  
  public static native String getOpenedKey();
  
  public static native boolean isOk();
  
  public static native HashMap<String, String> getSelection();
  
  public static native String getFilePathName();
  
  public static native String getCurrentFileName();
  
  public static native String getCurrentPath();
  
  public static native String getCurrentFilter();
  
  public static native long getUserDatas();
}


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\imgui\extension\imguifiledialog\ImGuiFileDialog.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */