import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class CalTest {

    Cal cal = new Cal();

    @Test
    void addMe() {
        assertEquals(5, cal.addMe(2, 3));
    }

    @Test
    void subMe() {
        assertEquals(2, cal.subMe(5, 3));
    }

    @Test
    void mulMe() {
        assertEquals(4, cal.mulMe(2, 2));
    }

    @Test
    void divMe() {
        assertEquals(6, cal.divMe(12, 2));
    }
}