package org.example.minigames.strategy;

import org.junit.Test;

import java.util.Random;

import static org.junit.Assert.*;

public class BerserkAttackStrategyTest {


    @Test
    public void computeDamage_triggersBonus() {
        AttackStrategy strat = new BerserkAttackStrategy();
        int base = 100;
        Random forceBonus = new Random() {
            @Override
            public int nextInt(int bound) {
                if (bound == 100) return 0; //
                return super.nextInt(bound);
            }
        };
        int dmg = strat.computeDamage(base, forceBonus);
        assertEquals(150, dmg);
    }


}
