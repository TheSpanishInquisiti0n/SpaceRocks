package spacerocks.gamepad;

import java.util.HashSet;
import java.util.Set;

public class Gamepad {
    private final Set<Key> keys = new HashSet<>();
    // make holding not retrigger single trigger keys
    private final Set<Key> blocklist = new HashSet<>();

    public void keyPressed(int keyCode){
        Key key = KeyMap.map(keyCode);
        if (blocklist.contains(key)) {
            return;
        }
        keys.add(key);
    }

    public void keyReleased(int keyCode){
        Key key = KeyMap.map(keyCode);
        keys.remove(key);
        blocklist.remove(key);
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
}
