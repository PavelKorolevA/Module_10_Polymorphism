package hard.task;

public enum WeaponType implements Weapon {
    SWORD("Меч", 30),
    SPEAR("Копьё", 25),
    MAGIC("Магическая сфера", 35);

    private final String name;
    private final int damage;

    WeaponType(String name, int damage) {
        this.name = name;
        this.damage = damage;
    }

    @Override
    public String getName() {
        return name;
    }

    @Override
    public int getDamage() {
        return damage;
    }
}
