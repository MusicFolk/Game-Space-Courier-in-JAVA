package org.example.minigames;

import org.example.Input;
import org.example.Player;
import org.example.Spaceship;
import org.example.Renderer;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Random;
import java.util.stream.Collectors;

public class DECIPHER extends AbstractMiniGame implements MiniGame {

    public DECIPHER(Input input, Player player, Spaceship ship, Renderer renderer) {
        super(input, player, ship, renderer);
    }

    // Scrambled word minigame. Returns true if succeeded, false otherwise.
    @Override
    public boolean run() {
        String[] words = {"STAR", "NOVA", "ION", "PLASMA", "ORBIT", "COMET"};
        Random rnd = new Random();
        String plain = words[rnd.nextInt(words.length)];
        // scramble letters
        List<Character> chars = plain.chars().mapToObj(c -> (char) c).collect(Collectors.toList());
        do {
            Collections.shuffle(chars, rnd);
        } while (chars.stream().map(String::valueOf).collect(Collectors.joining()).equals(plain)); // ensure not same
        String scrambled = chars.stream().map(String::valueOf).collect(Collectors.joining());

        //renderer.clear();
        System.out.println("Signal intercepted! Unscramble the word.");
        System.out.println("Scrambled: " + scrambled);
        System.out.print("Your guess (UPPERCASE word): ");
        String ans = input.getScanner().trim().toUpperCase();
       // renderer.clear();
        if (ans.equals(plain)) {
            int reward = 30;
            System.out.println("Correct! You gained +" + reward + " credits and +5 score.");
            player.addCredits(reward);
            player.addScore(5);
            return true;
        } else {
            System.out.println("Wrong! The correct answer was " + plain + ". You lose 10 fuel.");
            ship.consumeFuel(10);
            return false;
        }
    }
}
