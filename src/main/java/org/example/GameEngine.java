package org.example;

import org.example.minigames.*;

import java.util.Random;

public class GameEngine {

    private static final int TRAVEL_FUEL_COST = 3;
    private static final double MAX_ENCOUNTER_CHANCE = 0.75;
    private static final int MISSION_SCORE_REWARD = 20;
    private static final int SHOP_REPAIR_HP = 10;
    private static final int SHOP_REPAIR_COST = 20;
    private static final int SHOP_REFILL_FUEL = 20;
    private static final int SHOP_REFILL_COST = 15;
    private static final int SHOP_UPGRADE_DMG = 2;
    private static final int SHOP_UPGRADE_COST = 50;

    Renderer render = new Renderer();
    Player player = new Player();
    Spaceship spaceship = new Spaceship();
    GameStatus gameStatus = GameStatus.MENU;

    Input input = new Input();
    String option;

    private final MiniGameFactory miniGameFactory = new MiniGameFactory(); // Factory
    private Mission currentMission;
    private int missionsCompleted = 0;

    public void StartGame() {
        Random rnd = new Random();
        while (gameStatus != GameStatus.GAME_OVER) {
            switch (gameStatus) {
                case MENU -> handleMenu();
                case MISSION_SELECTION -> handleMissionSelection();
                case GAMEPLAY -> handleGameplay(rnd);
                case PLANET -> handlePlanet();
                case SHOP -> handleShop();
            }
        }
        System.out.println("\n\nGame Over! Final score: " + player.getScore() + ", Credits: " + player.getCredits());
        System.out.println("\nPress Enter to exit. . .");
        while(true) if(input.getScanner().equals("")) break;
    }


    private void handleMenu() {
        render.menu();
        option = input.getScanner();
        render.clear();
        switch (option) {
            case "1" -> gameStatus = GameStatus.MISSION_SELECTION;
            case "2" -> gameStatus = GameStatus.GAME_OVER;
            default -> System.out.println("Invalid option!");
        }
    }

    private void handleMissionSelection() {
        render.missionOptions();
        System.out.println("Choose difficulty for this mission (affects encounters and enemy scaling):");
        option = input.getScanner();
        render.clear();
        switch (option) {
            case "1" -> { player.setDifficultyMultiplier(0.9); currentMission = Mission.easy(player.getDifficultyMultiplier()); }
            case "2" -> { player.setDifficultyMultiplier(1.0); currentMission = Mission.normal(player.getDifficultyMultiplier()); }
            case "3" -> { player.setDifficultyMultiplier(1.15); currentMission = Mission.hard(player.getDifficultyMultiplier()); }
            default -> System.out.println("Invalid option!");
        }
        gameStatus = GameStatus.GAMEPLAY;
    }

    private void handleGameplay(Random rnd) {
        if (currentMission == null) { gameStatus = GameStatus.MISSION_SELECTION; return; }
        System.out.println("Mission: " + currentMission.getMissionName() + " | Areas: " + currentMission.getAreas());
        for (int area = 1; area <= currentMission.getAreas(); area++) {
            System.out.println("\nEntering area " + area + "/" + currentMission.getAreas());
            boolean fuelOk = spaceship.consumeFuel(TRAVEL_FUEL_COST);
            if (!fuelOk) { System.out.println("You ran out of fuel during travel! Game Over."); gameStatus = GameStatus.GAME_OVER; break; }
            double encounterChance = currentMission.getBaseEventChance() + 0.02 * missionsCompleted;
            if (encounterChance > MAX_ENCOUNTER_CHANCE) encounterChance = MAX_ENCOUNTER_CHANCE;
            if (rnd.nextDouble() < encounterChance) {
                int roll = rnd.nextInt(100);
                boolean success;
                if (roll < 55) {
                    Monster monster = createMonster(rnd);
                    MiniGame fight = miniGameFactory.createFight(monster, input, player, spaceship, render); // Factory + Polymorphism
                    success = fight.run();
                } else if (roll < 80) {
                    MiniGame solve = miniGameFactory.create(MiniGameType.SOLVE, input, player, spaceship, render);
                    success = solve.run();
                } else {
                    MiniGame dec = miniGameFactory.create(MiniGameType.DECIPHER, input, player, spaceship, render);
                    success = dec.run();
                }
                if (!success && spaceship.isDestroyed()) { gameStatus = GameStatus.GAME_OVER; break; }
            } else {
                System.out.println("Quiet sector. You proceed unchallenged.");
                try { Thread.sleep(1000); } catch (InterruptedException e) { e.printStackTrace(); }
            }
            if (spaceship.isDestroyed()) { System.out.println("Your ship can't continue. Game Over."); gameStatus = GameStatus.GAME_OVER; break; }
        }
        if (gameStatus == GameStatus.GAME_OVER) return;
        missionsCompleted++;
        player.addCredits(currentMission.getReward());
        player.addScore(MISSION_SCORE_REWARD);
        System.out.println("\nMission complete! +" + currentMission.getReward() + " credits, +" + MISSION_SCORE_REWARD + " score.");
        gameStatus = GameStatus.PLANET;
    }

    private void handlePlanet() {
        System.out.println("\nYou arrive at a planet. What next?\n1| Choose next mission\n2| Visit shop\n3| Quit");
        option = input.getScanner();
        render.clear();
        switch (option) {
            case "1" -> gameStatus = GameStatus.MISSION_SELECTION;
            case "2" -> gameStatus = GameStatus.SHOP;
            case "3" -> gameStatus = GameStatus.GAME_OVER;
            default -> System.out.println("Invalid option!");
        }
    }

    private void handleShop() {
        boolean inShop = true;
        while (inShop) {
            render.clear();
            System.out.println("\nSHOP — Credits: " + player.getCredits() +
                    " | Ship HP: " + spaceship.getHp() + "/" + spaceship.getMaxHp() +
                    " | Fuel: " + spaceship.getFuel() + "/" + spaceship.getMaxFuel());
            System.out.println("1| Repair " + SHOP_REPAIR_HP + " HP (" + SHOP_REPAIR_COST + " cr)\n" +
                    "2| Refill " + SHOP_REFILL_FUEL + " Fuel (" + SHOP_REFILL_COST + " cr)\n" +
                    "3| Upgrade Damage +" + SHOP_UPGRADE_DMG + " (" + SHOP_UPGRADE_COST + " cr)\n" +
                    "4| Leave");
            String pick = input.getScanner();
            render.clear();
            switch (pick) {
                case "1" -> {
                    if (player.spendCredits(SHOP_REPAIR_COST)) { spaceship.repair(SHOP_REPAIR_HP); System.out.println("Ship repaired by " + SHOP_REPAIR_HP + "."); }
                    else System.out.println("Not enough credits.");
                }
                case "2" -> {
                    if (player.spendCredits(SHOP_REFILL_COST)) { spaceship.refillFuel(SHOP_REFILL_FUEL); System.out.println("Fuel refilled by " + SHOP_REFILL_FUEL + "."); }
                    else System.out.println("Not enough credits.");
                }
                case "3" -> {
                    if (player.spendCredits(SHOP_UPGRADE_COST)) { spaceship.upgradeDamage(SHOP_UPGRADE_DMG); System.out.println("Weapons upgraded. Damage increased."); }
                    else System.out.println("Not enough credits.");
                }
                case "4" -> inShop = false;
                default -> System.out.println("Invalid option.");
            }
        }
        gameStatus = GameStatus.PLANET;
    }

    private Monster createMonster(Random rnd) {
        MonsterType[] types = MonsterType.values();
        MonsterType type = types[rnd.nextInt(types.length)];
        int baseHp;
        int baseDmg;
        int reward;
        switch (type) {
            case SPACE_KRAKEN -> { baseHp = 60; baseDmg = 14; reward = 80; }
            case DORMAMU -> { baseHp = 70; baseDmg = 12; reward = 90; }
            case SPACE_PIRATES -> { baseHp = 45; baseDmg = 10; reward = 60; }
            case CORRUPTION -> { baseHp = 55; baseDmg = 13; reward = 75; }
            default -> { baseHp = 50; baseDmg = 10; reward = 50; }
        }
        double diff = player.getDifficultyMultiplier();
        baseHp = (int) Math.round(baseHp * diff + missionsCompleted * 6);
        baseDmg = (int) Math.round(baseDmg * diff + missionsCompleted * 2);
        reward = (int) Math.round(reward * diff + missionsCompleted * 10);
        return new Monster(type, baseHp, baseDmg, reward, 1.0);
    }
}
