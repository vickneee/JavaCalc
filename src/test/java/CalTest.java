import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class CalTest {

    Cal cal = new Cal();

    
    @Test
    void addMe() {
        assertEquals(5, 3, 2);
    }

    @Test
    void subMe() {
        assertEquals(3, Cal.subMe(5, 3));
    }

    @Test
    void mulMe() {
        assertEquals(4, cal.mulMe(2, 2));
    }

    @Test
    void divMe() {
        assertEquals(6, cal.divMe(12, 6));
    }
}