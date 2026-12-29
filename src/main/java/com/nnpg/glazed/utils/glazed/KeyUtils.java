package com.nnpg.glazed.utils.glazed;

import com.mojang.blaze3d.platform.InputConstants;
import meteordevelopment.meteorclient.utils.misc.input.Input;

public final class KeyUtils {
    private KeyUtils() {}

    public static CharSequence getKey(int key) {
        return switch (key) {
            case -1 -> "Unknown";
            case 0 -> "LMB";
            case 1 -> "RMB";
            case 2 -> "MMB";
            default -> {
                if (key >= InputConstants.KEY_F1 && key <= InputConstants.KEY_F24) {
                    yield "F" + (key - InputConstants.KEY_F1 + 1);
                }

                String name = InputConstants.Type.KEYBOARD.getOrCreate(key).getDisplayName().getString();
                yield name == null || name.isBlank() ? "None" : name;
            }
        };
    }

    public static boolean isKeyPressed(final int key) {
        if (key < 0) return false;

        // Preserve Glazed's legacy mouse indices (0=left, 1=right, 2=middle).
        return switch (key) {
            case 0 -> Input.isButtonPressed(InputConstants.MOUSE_BUTTON_LEFT);
            case 1 -> Input.isButtonPressed(InputConstants.MOUSE_BUTTON_RIGHT);
            case 2 -> Input.isButtonPressed(InputConstants.MOUSE_BUTTON_MIDDLE);
            default -> Input.isKeyPressed(key);
        };
    }
}
