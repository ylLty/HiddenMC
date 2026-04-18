package dev.yllty.hiddenmc.client;

import com.sun.jna.Pointer;
import com.sun.jna.platform.win32.WinDef;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.minecraft.client.MinecraftClient;
import org.lwjgl.glfw.GLFWNativeWin32;

public class HiddenMCClient implements ClientModInitializer {
    private static boolean hasSetAffinity = false;

    @Override
    public void onInitializeClient() {
        ClientTickEvents.START_CLIENT_TICK.register(client -> {
            if (!hasSetAffinity && client.getWindow() != null && client.getWindow().getHandle() != 0) {
                set(client);
                hasSetAffinity = true;
            }
        });
    }

    public static void set(MinecraftClient client) {
        boolean result = false;
        try {
            long hwndVal = GLFWNativeWin32.glfwGetWin32Window(client.getWindow().getHandle());
            WinDef.HWND hwnd = new WinDef.HWND(new Pointer(hwndVal));

            // 设置窗口显示亲和性
            result = User32.INSTANCE.SetWindowDisplayAffinity(hwnd, 17);
            System.out.println("SetWindowDisplayAffinity result: " + result);


        } catch (Exception e) {
            System.out.println("Win32 API 调用失败！");
            e.printStackTrace();
        }
    }
}
