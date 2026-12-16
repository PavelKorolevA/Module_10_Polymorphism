package hard.task;

public interface Hero {
    String getName();
    int getHealth();
    Weapon getWeapon();
    void takeDamage(int damage);

    default boolean isAlive() {
        return getHealth() > 0;
    }
}
