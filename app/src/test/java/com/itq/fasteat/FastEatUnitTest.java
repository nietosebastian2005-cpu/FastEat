package com.itq.fasteat;

import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;
import com.itq.fasteat.util.GeofenceHelper;
import org.junit.Test;

public class FastEatUnitTest {
    @Test
    public void validarProximidadDentroDeCampus() {
        assertTrue(GeofenceHelper.estaDentroDeCampus(20.5940, -100.4100));
    }

    @Test
    public void validarProximidadFueraDeCampus() {
        assertFalse(GeofenceHelper.estaDentroDeCampus(20.7000, -100.5000));
    }
}