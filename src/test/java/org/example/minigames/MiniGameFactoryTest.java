package org.example.minigames;

import org.example.Input;
import org.example.Player;
import org.example.Renderer;
import org.example.Spaceship;
import org.junit.Test;

import static org.junit.Assert.*;

public class MiniGameFactoryTest {

    // Test: MiniGameFactory sukuria SOLVE ir DECIPHER
    public void create_nonFightGamesAndFightThrows() {
        MiniGameFactory factory = new MiniGameFactory();
        Input input = new Input();
        Player player = new Player();
        Spaceship ship = new Spaceship();
        Renderer renderer = new Renderer();

        // SOLVE instance should be created
        MiniGame solve = factory.create(MiniGameType.SOLVE, input, player, ship, renderer);
        assertNotNull(solve);
        assertTrue(solve instanceof SOLVE);

        // DECIPHER instance should be created
        MiniGame decipher = factory.create(MiniGameType.DECIPHER, input, player, ship, renderer);
        assertNotNull(decipher);
        assertTrue(decipher instanceof DECIPHER);

    }
}
