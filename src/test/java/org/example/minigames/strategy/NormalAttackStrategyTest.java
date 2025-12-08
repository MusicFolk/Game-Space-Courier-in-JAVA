package org.example.minigames.strategy;

import org.junit.Test;
import java.util.Random;
import static org.junit.Assert.*;

public class NormalAttackStrategyTest {

    // Test: Kai baseDamage yra 0, variance irgi yra 0, todėl grąžinamas baseDamage atsakymas yra 0
    @Test
    public void computeDamage_zeroBaseReturnsZero() {
        NormalAttackStrategy strat = new NormalAttackStrategy();
        int dmg = strat.computeDamage(0, new Random(42));
        assertEquals(0, dmg);
    }
}
