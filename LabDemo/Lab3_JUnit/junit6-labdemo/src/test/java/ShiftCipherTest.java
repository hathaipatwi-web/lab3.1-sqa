import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;

import com.example.ShiftCipher;

class ShiftCipherTest {

    private final ShiftCipher cipher = new ShiftCipher();

    @Test
    void testUppercaseSoftware() {
        assertEquals("ZVMADHYL", cipher.shift("SOFTWARE", 3));
    }


    @Test
    void testLowercaseSoftware() {
        assertEquals("zvmadhyl", cipher.shift("software", 3));
    }

    @Test
    void testPositiveWrapAround() {
        assertEquals("ABC123", cipher.shift("XYZ123", 3));
    }


    @Test
    void testNegativeInvalidCharacter() {
        assertEquals("PLCLVXD", cipher.shift("MIZISUA", 3));
    }

}