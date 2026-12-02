package spacerocks.gamepad;

import java.util.HashSet;
import java.util.Set;

public class Gamepad {
    private final Set<Key> keys = new HashSet<>();
    // make holding not retrigger single trigger keys
    private final Set<Key> blocklist = new HashSet<>();

    public void keyPressed(Key key) {
        if (blocklist.contains(key)) {
            return;
        }
        keys.add(key);
    }

    public void keyPressed(int keyCode) {
        keyPressed(KeyMap.map(keyCode));
    }

    public void keyReleased(Key key) {
        keys.remove(key);
        blocklist.remove(key);
    }

    public void keyReleased(int keyCode) {
        keyReleased(KeyMap.map(keyCode));
    }

    public Set<Key> getKeys(){
        return keys;
    }

    public boolean isKeyPressed(Key key) {
        return keys.contains(key);
    }

    // used for keys like escape that you don't want to have activating repeatedly
    public boolean isKeyPressedSingleTrigger(Key key) {
        boolean pressed = keys.contains(key);
        keys.remove(key);
        if (pressed) blocklist.add(key);
        return pressed;
    }

    // for testing
    public void clearKeys() {
        keys.clear();
        blocklist.clear();
    }
}
