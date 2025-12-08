package org.example.minigames;

import org.example.Input;
import org.example.Player;
import org.example.Spaceship;
import org.example.Renderer;

import java.util.Random;

public class SOLVE extends AbstractMiniGame implements MiniGame {

    public SOLVE(Input input, Player player, Spaceship ship, Renderer renderer) {
        super(input, player, ship, renderer);
    }

    // Simple arithmetic puzzle. Return true if solved.
    @Override
    public boolean run() {
        Random rnd = new Random();
        int a = 5 + rnd.nextInt(15);
        int b = 5 + rnd.nextInt(15);
        int c = 1 + rnd.nextInt(9);
        int result = a + b * c; // precedence
        //renderer.clear();
        System.out.println("Engineering challenge! Solve: " + a + " + " + b + " * " + c + " = ?");
        String ansStr = input.getScanner().trim();
        //renderer.clear();
        try {
            int ans = Integer.parseInt(ansStr);
            if (ans == result) {
                int reward = 25;
                System.out.println("Correct! +" + reward + " credits and +4 score.");
                player.addCredits(reward);
                player.addScore(4);
                return true;
            } else {
                System.out.println("Incorrect. The right answer was " + result + ". Minor system strain: -5 HP.");
                ship.takeDamage(5);
                return false;
            }
        } catch (NumberFormatException e) {
            System.out.println("Invalid input. You waste time and fuel: -8 fuel.");
            ship.consumeFuel(8);
            return false;
        }
    }
}
