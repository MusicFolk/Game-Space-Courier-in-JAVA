package org.example.minigames;

import org.example.Input;
import org.example.Player;
import org.example.Renderer;
import org.example.Spaceship;
import org.junit.Test;

import static org.junit.Assert.*;

public class SolveMiniGameInteractionTest {

    // žaidimo rezultato pasekmių tikrinimas
    @Test
    public void run_invalidInput_consumesFuelAndFails() {
        // Arrange
        Input testInput = new Input() {
            @Override
            public String getScanner() {
                return "not-a-number"; // force NumberFormatException path
            }
        };
        Player player = new Player();
        Spaceship ship = new Spaceship();
        Renderer renderer = new Renderer();
        SOLVE solve = new SOLVE(testInput, player, ship, renderer);

        int fuelBefore = ship.getFuel();

        // Act
        boolean result = solve.run();

        // Assert
        assertFalse("Mini-game should fail on invalid input", result);
        assertEquals("Fuel should decrease by 8 on invalid input", fuelBefore - 8, ship.getFuel());
    }
}
