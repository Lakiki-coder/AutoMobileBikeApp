import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class ZoneDriveTest {

    @Test
    public void testThatStateCanBeFound(){
        String stateToCheck = "Lagos";
        String expected = ZoneDriver.checkForState(stateToCheck);
        String actual = "SOUTHWEST";
        assertEquals(expected, actual);
    }
    @Test
    public void testThatUnknownStateCanBeFound(){
        String stateToCheck = "Califonia";
        String expected = ZoneDriver.checkForState(stateToCheck);
        String actual = "SOUTHWEST";
        assertEquals(expected, actual);
    }
}
