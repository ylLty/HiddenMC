package dev.yllty.hiddenmc.client;

import com.sun.jna.Library;
import com.sun.jna.Native;
import com.sun.jna.platform.win32.WinDef.HWND;

public interface User32 extends Library {
    User32 INSTANCE = Native.load("user32", User32.class);

    // BOOL SetWindowDisplayAffinity(HWND hWnd, DWORD dwAffinity);
    boolean SetWindowDisplayAffinity(HWND hWnd, int dwAffinity);
}
