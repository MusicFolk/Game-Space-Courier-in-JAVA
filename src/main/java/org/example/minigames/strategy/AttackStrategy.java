package org.example.minigames.strategy;

import java.util.Random;

//astrakcija
public interface AttackStrategy {
    int computeDamage(int baseDamage, Random rnd);
}
