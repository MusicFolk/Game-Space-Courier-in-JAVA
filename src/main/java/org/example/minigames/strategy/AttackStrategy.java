package org.example.minigames.strategy;

import java.util.Random;


// computeDamage abstrakcija kuria naudojasi AttackStrategy klases
public interface AttackStrategy {
    int computeDamage(int baseDamage, Random rnd);
}
