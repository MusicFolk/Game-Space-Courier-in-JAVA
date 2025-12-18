package org.example.minigames;

import org.example.Input;
import org.example.Player;
import org.example.Renderer;
import org.example.Spaceship;
import org.junit.Test;

import static org.junit.Assert.*;

public class MiniGameFactoryTest {


    @Test
    public void create_nonFightGamesAndFightThrows() {
        MiniGameFactory factory = new MiniGameFactory();
        Input input = new Input();
        Player player = new Player();
        Spaceship ship = new Spaceship();
        Renderer renderer = new Renderer();


        MiniGame solve = factory.create(MiniGameType.SOLVE, input, player, ship, renderer);
        assertNotNull(solve);
        assertTrue(solve instanceof SOLVE);


        MiniGame decipher = factory.create(MiniGameType.DECIPHER, input, player, ship, renderer);
        assertNotNull(decipher);
        assertTrue(decipher instanceof DECIPHER);


        try {
            factory.create(MiniGameType.FIGHT, input, player, ship, renderer);
            fail("Expected IllegalArgumentException for FIGHT without monster");
        } catch (IllegalArgumentException expected) {

        }
    }
}
