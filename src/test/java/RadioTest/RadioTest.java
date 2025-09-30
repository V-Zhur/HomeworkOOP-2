package RadioTest;

import Radio.Radio;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class RadioTest {

    @Test
    public void testNextStation() {
        Radio radio = new Radio();

        radio.setStation(0);
        radio.next();
        Assertions.assertEquals(1, radio.getCurrentStation());

        radio.setStation(3);
        radio.next();
        Assertions.assertEquals(4, radio.getCurrentStation());

        radio.setStation(9);
        radio.next();
        Assertions.assertEquals(0, radio.getCurrentStation());

    }

    @Test
    public void testPrevStation() {
        Radio radio = new Radio();

        radio.setStation(0);
        radio.prev();
        Assertions.assertEquals(9, radio.getCurrentStation());

        radio.setStation(5);
        radio.prev();
        Assertions.assertEquals(4, radio.getCurrentStation());

        radio.setStation(9);
        radio.prev();
        Assertions.assertEquals(8, radio.getCurrentStation());
    }

    @Test
    public void testSetStation() {
        Radio radio = new Radio();

        radio.setStation(0);
        Assertions.assertEquals(0, radio.getCurrentStation());

        radio.setStation(6);
        Assertions.assertEquals(6, radio.getCurrentStation());

        radio.setStation(9);
        Assertions.assertEquals(9, radio.getCurrentStation());

        radio.setStation(10);
        Assertions.assertEquals(9, radio.getCurrentStation());

        radio.setStation(-1);
        Assertions.assertEquals(9, radio.getCurrentStation());
    }

    @Test
    public void testIncreaseVolume() {
        Radio radio = new Radio();

        radio.increaseVolume();
        Assertions.assertEquals(1, radio.getCurrentVolume());

        for (int i = 0; i < 99; i++) {
            radio.increaseVolume();
        }
        Assertions.assertEquals(100, radio.getCurrentVolume());

        radio.increaseVolume();
        Assertions.assertEquals(100, radio.getCurrentVolume());
    }

    @Test
    public void testDecreaseVolume() {
        Radio radio = new Radio();

        for (int i = 0; i < 100; i++) {
            radio.increaseVolume();
        }
        Assertions.assertEquals(100, radio.getCurrentVolume());

        radio.decreaseVolume();
        Assertions.assertEquals(99, radio.getCurrentVolume());

        for (int i = 0; i < 99; i++) {
            radio.decreaseVolume();
        }
        Assertions.assertEquals(0, radio.getCurrentVolume());

        radio.decreaseVolume();
        Assertions.assertEquals(0, radio.getCurrentVolume());
    }
}
