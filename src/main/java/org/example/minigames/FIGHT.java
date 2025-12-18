package org.example.minigames;

import org.example.*;

import java.util.Random;

public class FIGHT extends AbstractMiniGame implements MiniGame {
    private final Monster monster;
    public Color color = new Color();
    private final org.example.minigames.strategy.AttackStrategy attackStrategy;

    public FIGHT(Monster monster, Player player, Spaceship ship, Input input, Renderer renderer) {
        super(input, player, ship, renderer);
        this.monster = monster;

        switch (monster.getMonsterType()) {
            case DORMAMU -> this.attackStrategy = new org.example.minigames.strategy.BerserkAttackStrategy();
            default -> this.attackStrategy = new org.example.minigames.strategy.NormalAttackStrategy();
        }
    }

    @Override
    public boolean run() {
        boolean escaped = false;
        Random rnd = new Random();
        System.out.println(color.getColor("PURPLE") + "Encounter! You are attacked by: " + monster.getMonsterType() + color.getColor("RESET"));
        // Show some art for fun
        switch (monster.getMonsterType()) {
            case SPACE_KRAKEN -> renderer.kraken();
            case DORMAMU -> renderer.dormamu();
            case SPACE_PIRATES -> renderer.pirate();
            case CORRUPTION -> renderer.corruption();
        }
        boolean playerTurn = true;
        while (!monster.isDead() && !ship.isDestroyed() && !escaped) {
            //renderer.clear();
            System.out.println("Your HP: " + ship.getHp() + " | Fuel: " + ship.getFuel() + " | Enemy HP: " + monster.getHp());
            if (playerTurn) {
                System.out.println("""
                        Choose action: 1) Attack
                                       2) Evade (50% avoid dmg, +5 fuel cost)
                                       3) Charge (+3 dmg this fight, costs 5 fuel)
                                       4) Run away (50% chance, 20 fuel cost)
                        """);

                String choice = input.getScanner();
                switch (choice) {
                    case "1" -> {
                        System.out.println(color.getColor("GREEN") + "You fire! Dealt " + ship.getDamage() + " damage." + color.getColor("RESET"));
                        monster.takeDamage(ship.getDamage());
                    }
                    case "2" -> {
                        ship.consumeFuel(5);
                        boolean evade = rnd.nextBoolean();
                        System.out.println(evade ? color.getColor("GREEN") + "You prepare to evade the next attack!" + color.getColor("RESET") : color.getColor("RED") + "Evade failed." + color.getColor("RESET"));

                        playerTurn = false;
                        if (evade) {

                            int enemyDmg = monster.getDamage();
                            System.out.println(color.getColor("GREEN") + "Enemy attacks but you evade!" + color.getColor("RESET"));
                            // no damage this round
                            playerTurn = true; // back to player
                            continue;
                        }
                    }
                    case "3" -> {
                        ship.consumeFuel(5);
                        System.out.println(color.getColor("GREEN") + "You overcharge weapons! +3 damage for this fight." + color.getColor("RESET"));
                        ship.upgradeDamage(3);
                    }
                    case "4" -> {
                        ship.consumeFuel(20);
                        boolean runAway = rnd.nextBoolean();
                        System.out.println(runAway ? color.getColor("GREEN") + "You prepare to run away!" + color.getColor("RESET") : color.getColor("RED") + "Run away failed." + color.getColor("RESET"));
                        escaped = runAway;
                    }
                    default -> {
                        System.out.println(color.getColor("RED") + "Invalid input!" + color.getColor("RESET") + " You hesitate...");
                        choice = "";
                    }
                }
                if(!choice.isEmpty()) playerTurn = false;

            } else {

                int dmg = attackStrategy.computeDamage(monster.getDamage(), rnd);
                System.out.println(color.getColor("RED") + "Enemy attacks for " + dmg + "." + color.getColor("RESET"));
                ship.takeDamage(dmg);
                playerTurn = true;
            }
        }
        renderer.clear();
        if (monster.isDead()) {
            System.out.println(color.getColor("GREEN") + "Enemy defeated!" + color.getColor("RESET") + " Reward: +" + monster.getReward() + " credits, +" + (10) + " score.");
            player.addCredits(monster.getReward());
            player.addScore(10);
            try {
                Thread.sleep(1000); // 1000 ms = 1 second
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
            return true;
        } else if(ship.isDestroyed()){
            System.out.println(color.getColor("RED") + "Your ship was destroyed! Mission failed." + color.getColor("RESET"));
            try {
                Thread.sleep(3000); // 1000 ms = 1 second
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
            return false;
        }else{
            System.out.println(color.getColor("GREEN") + "You escaped!" + color.getColor("RESET"));
            return true;
        }
    }
}
