package spacerocks;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class FontsTest {

    @Test
    public void testLoad() {
        assertTrue(Fonts.HYPERSPACE.canDisplay('a'));
    }
}
