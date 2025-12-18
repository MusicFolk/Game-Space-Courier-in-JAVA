package org.example;

public class Spaceship {
    private int hp = 100;
    private int maxHp = 100;
    private int shield = 0;
    private int fuel = 100;
    private int maxFuel = 100;
    private int damage = 10;

    public int getHp() {
        return hp;
    }

    public int getMaxHp() {
        return maxHp;
    }

    public int getFuel() {
        return fuel;
    }

    public int getMaxFuel() {
        return maxFuel;
    }

    public int getDamage() {
        return damage;
    }

    public void upgradeDamage(int amount) {
        if (amount > 0) this.damage += amount;
    }

    public void takeDamage(int amount) {
        if (amount <= 0) return;
        int remaining = amount;
        if (shield > 0) {
            int absorb = Math.min(shield, remaining);
            shield -= absorb;
            remaining -= absorb;
        }
        if (remaining > 0) {
            hp = Math.max(0, hp - remaining);
        }
    }

    public void repair(int amount) {
        if (amount <= 0) return;
        hp = Math.min(maxHp, hp + amount);
    }

    public void refillFuel(int amount) {
        if (amount <= 0) return;
        fuel = Math.min(maxFuel, fuel + amount);
    }

    public boolean consumeFuel(int amount) {
        if (amount <= 0) return true;
        if (fuel >= amount) {
            fuel -= amount;
            return true;
        }
        fuel = 0;
        return false;
    }

    public boolean isDestroyed() {
        return hp <= 0 || fuel <= 0;
    }
}
