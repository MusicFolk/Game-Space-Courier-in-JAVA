package org.example.minigames.strategy;

import org.junit.Test;

import java.util.Random;

import static org.junit.Assert.*;

public class BerserkAttackStrategyTest {

    // Test: BerserkAttackStrategy triggers 1.5x damage when nextInt(100) < 20 (forced via custom Random)
    @Test
    public void computeDamage_triggersBonus() {
        AttackStrategy strat = new BerserkAttackStrategy();
        int baseDamage = 100;
        Random forceBonus = new Random() {
            @Override
            public int nextInt(int bound) {
                if (bound == 100) return 0; // ensures < 20, trigger bonus
                return super.nextInt(bound);
            }
        };
        int dmg = strat.computeDamage(baseDamage, forceBonus);
        assertEquals(150, dmg);
    }

}
