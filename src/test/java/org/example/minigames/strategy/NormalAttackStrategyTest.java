package org.example.minigames.strategy;

import org.junit.Test;
import java.util.Random;
import static org.junit.Assert.*;

public class NormalAttackStrategyTest {


    @Test
    public void computeDamage_withinVarianceBounds() {
        NormalAttackStrategy strat = new NormalAttackStrategy();
        int base = 100; // variance = base/5 = 20
        for (int i = 0; i < 50; i++) {
            int dmg = strat.computeDamage(base, new Random(i));
            assertTrue("Damage should be >= 80 but was " + dmg, dmg >= 80);
            assertTrue("Damage should be <= 120 but was " + dmg, dmg <= 120);
        }
    }


    @Test
    public void computeDamage_zeroBaseReturnsZero() {
        NormalAttackStrategy strat = new NormalAttackStrategy();
        int dmg = strat.computeDamage(0, new Random(42));
        assertEquals(0, dmg);
    }
}
