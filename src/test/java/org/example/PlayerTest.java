package org.example;

import org.junit.Test;
import static org.junit.Assert.*;

public class PlayerTest {

    // Turimų žaidėjo pinigų testai
    @Test
    public void credits_addAndSpend_calculatesBalanceCorrectly() {
        Player p = new Player();

        // pradžioje
        assertEquals(0, p.getCredits());

        //  gauna pinigų
        p.addCredits(100);
        assertEquals(100, p.getCredits());

        // išleidžiami pinigai, kai jų užtenka
        boolean ok = p.spendCredits(30);
        assertTrue(ok);
        assertEquals(70, p.getCredits());

        // išleidžiamas 0
        ok = p.spendCredits(0);
        assertTrue(ok);
        assertEquals(70, p.getCredits());

        // gavimas neigiamų pinigų skaičius turi neatimti nuo turimų
        p.addCredits(-50);
        assertEquals(70, p.getCredits());

        // išleidžiami pinigai, kai pinigų neužtenka
        ok = p.spendCredits(100);
        assertFalse(ok);
        assertEquals(70, p.getCredits());
    }
}
