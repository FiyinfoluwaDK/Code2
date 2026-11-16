import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class TVTest {

    @Test
    public void testNextChannel() {
        TV tv = new TV();

        tv.nextChannel();

        assertEquals(2, tv.getCurrentChannel());
    }

    @Test
    public void testPreviousChannel() {
        TV tv = new TV();

        tv.inputChannel(5);
        tv.previousChannel();

        assertEquals(4, tv.getCurrentChannel());
    }

    @Test
    public void testNextChannelAtMaximum() {
        TV tv = new TV();

        tv.inputChannel(13);
        tv.nextChannel();

        assertEquals(1, tv.getCurrentChannel());
    }

    @Test
    public void testPreviousChannelAtMinimum() {
        TV tv = new TV();

        tv.inputChannel(1);
        tv.previousChannel();

        assertEquals(13, tv.getCurrentChannel());
    }

    @Test
    public void testInputValidChannel() {
        TV tv = new TV();

        boolean result = tv.inputChannel(8);

        assertTrue(result);
        assertEquals(8, tv.getCurrentChannel());
    }

    @Test
    public void testRejectInvalidChannel() {
        TV tv = new TV();

        boolean result = tv.inputChannel(14);

        assertFalse(result);
        assertEquals(1, tv.getCurrentChannel());
    }

    @Test
    public void testRandomChannel() {
        TV tv = new TV();

        int channel = tv.randomChannel();

        assertTrue(channel >= 1 && channel <= 13);
        assertEquals(channel, tv.getCurrentChannel());
    }

    @Test
    public void testInitialChannel() {
        TV tv = new TV();

        assertEquals(1, tv.getCurrentChannel());
    }
}