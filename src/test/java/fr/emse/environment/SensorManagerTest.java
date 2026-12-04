
package fr.emse.environment;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertThrows;

class SensorManagerTest {

    @Test
    void shouldRejectNullSensor() {
        SensorManager manager = new SensorManager();

        assertThrows(IllegalArgumentException.class,
                () -> manager.analyzeSensor(null));
    }
}
