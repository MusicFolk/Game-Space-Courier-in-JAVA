package org.example.minigames;

import org.example.Input;
import org.example.Player;
import org.example.Renderer;
import org.example.Spaceship;

import java.util.Random;

//paveldimumas minigames klases paveldi konstruktorius
public abstract class AbstractMiniGame implements MiniGame {
    protected final Input input;
    protected final Player player;
    protected final Spaceship ship;
    protected final Renderer renderer;
    protected final Random rnd = new Random();

    protected AbstractMiniGame(Input input, Player player, Spaceship ship, Renderer renderer) {
        this.input = input;
        this.player = player;
        this.ship = ship;
        this.renderer = renderer;
    }
}
