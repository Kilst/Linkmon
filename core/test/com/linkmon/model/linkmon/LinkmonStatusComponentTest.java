package com.linkmon.model.linkmon;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

import org.junit.Test;

import com.linkmon.model.linkmon.LinkmonStatusComponent;

public class LinkmonStatusComponentTest {

    @Test
    public void hungerCannotGoBelowZero() {
        LinkmonStatusComponent status = new LinkmonStatusComponent(null);

        status.addHungerLevel(-200);

        assertEquals(0, status.getHungerLevel());
    }

    @Test
    public void hungerCannotGoAboveOneHundred() {
        LinkmonStatusComponent status = new LinkmonStatusComponent(null);

        status.addHungerLevel(200);

        assertEquals(100, status.getHungerLevel());
    }

    @Test
    public void linkmonIsHungryBelowThreshold() {
        LinkmonStatusComponent status = new LinkmonStatusComponent(null);

        status.setHungerLevel(29);

        assertTrue(status.isHungry());
    }

    @Test
    public void linkmonIsNotHungryAtThreshold() {
        LinkmonStatusComponent status = new LinkmonStatusComponent(null);

        status.setHungerLevel(30);

        assertFalse(status.isHungry());
    }
    
    @Test
    public void exhaustionCannotGoBelowZero() {
        LinkmonStatusComponent status = new LinkmonStatusComponent(null);

        status.setExhaustionLevel(-200);

        assertEquals(0, status.getExhaustionLevel());
    }

    @Test
    public void exhaustionCannotGoAboveOneHundred() {
        LinkmonStatusComponent status = new LinkmonStatusComponent(null);

        status.setExhaustionLevel(200);

        assertEquals(100, status.getExhaustionLevel());
    }

    @Test
    public void linkmonIsExhaustedBelowThreshold() {
        LinkmonStatusComponent status = new LinkmonStatusComponent(null);

        status.setExhaustionLevel(10);

        assertTrue(status.isExhausted());
    }

    @Test
    public void linkmonIsNotExhaustedAtThreshold() {
        LinkmonStatusComponent status = new LinkmonStatusComponent(null);

        status.setExhaustionLevel(11);

        assertFalse(status.isExhausted());
    }
}