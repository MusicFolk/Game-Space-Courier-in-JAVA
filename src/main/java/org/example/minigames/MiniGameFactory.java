package org.example.minigames;

import org.example.Input;
import org.example.Player;
import org.example.Renderer;
import org.example.Spaceship;

//Factory pattern
public class MiniGameFactory {

    public MiniGame create(MiniGameType type, Input input, Player player, Spaceship ship, Renderer renderer) {
        return switch (type) {
            case FIGHT -> throw new IllegalArgumentException("FIGHT requires a Monster. Use overloaded create.");
            case SOLVE -> new SOLVE(input, player, ship, renderer);
            case DECIPHER -> new DECIPHER(input, player, ship, renderer);
        };
    }

    public MiniGame createFight(Monster monster, Input input, Player player, Spaceship ship, Renderer renderer) {
        return new FIGHT(monster, player, ship, input, renderer);
    }
}
