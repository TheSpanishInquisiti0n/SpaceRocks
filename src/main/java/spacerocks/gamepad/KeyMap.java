package spacerocks.gamepad;

import java.awt.event.KeyEvent;

import static spacerocks.gamepad.Key.*;

public class KeyMap {
    public static Key map(int keycode) {
        return switch (keycode) {
            case KeyEvent.VK_UP -> UP;
            case KeyEvent.VK_W -> UP;
            case KeyEvent.VK_LEFT -> LEFT;
            case KeyEvent.VK_A -> LEFT;
            case KeyEvent.VK_RIGHT -> RIGHT;
            case KeyEvent.VK_D -> RIGHT;
            case KeyEvent.VK_SPACE -> SHOOT;
            case KeyEvent.VK_ESCAPE -> ESCAPE;
            case KeyEvent.VK_ENTER -> ENTER;
            case KeyEvent.VK_R -> RESTART;
            case KeyEvent.VK_C -> CONTROLS;
            case KeyEvent.VK_SEMICOLON -> EGG;
            case KeyEvent.VK_H -> HITBOXES;
            default -> UNKNOWN;
        };
    }
}
