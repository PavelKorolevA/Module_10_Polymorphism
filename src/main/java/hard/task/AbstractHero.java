package hard.task;

abstract class AbstractHero implements Hero {
    private final String name;
    private final Weapon weapon;
    private int health;

    protected AbstractHero(String name, Weapon weapon, int health) {
        this.name = name;
        this.weapon = weapon;
        this.health = health;
    }

    @Override
    public final String getName() {
        return name;
    }

    @Override
    public final Weapon getWeapon() {
        return weapon;
    }

    @Override
    public final int getHealth() {
        return health;
    }

    @Override
    public final void takeDamage(int damage) {
        if (damage < 0) {
            throw new IllegalArgumentException("Урон не может быть отрицательным.");
        }
        health = Math.max(0, health - damage);
    }
}
