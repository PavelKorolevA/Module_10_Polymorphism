package hard.task;

import java.util.Random;

public class Duel {
    private final Random random;

    public Duel(Random random) {
        this.random = random;
    }

    public Hero fight(Hero player, Hero villain) {
        while (player.isAlive() && villain.isAlive()) {
            attack(player, villain);
            if (villain.isAlive()) {
                attack(villain, player);
            }
        }
        return player.isAlive() ? player : villain;
    }

    private void attack(Hero attacker, Hero opponent) {
        if (!random.nextBoolean()) {
            System.out.println(attacker.getName() + " промахивается.");
            return;
        }

        Weapon weapon = attacker.getWeapon();
        opponent.takeDamage(weapon.getDamage());
        System.out.printf("%s · %s · урон %d. Здоровье %s: %d.%n", attacker.getName(),
                weapon.getName(), weapon.getDamage(), opponent.getName(), opponent.getHealth());
    }
}
