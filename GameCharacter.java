public abstract class GameCharacter {
    protected String name;
    protected int hp;
    protected int attackPower;

    public GameCharacter(String name, int hp, int attackPower) {
        this.name = name;
        this.hp = hp;
        this.attackPower = attackPower;
    }

    public String rest() {
        int hpRestored = 20;
        this.hp += hpRestored;
        return name + " rests and restores " + hpRestored + " HP. Current HP: " + hp;
    }

    public abstract String attack();

    public abstract String describeClass();

    public String getName() {
        return name;
    }

    public int getHp() {
        return hp;
    }

    public int getAttackPower() {
        return attackPower;
    }

    public void takeDamage(int damage) {
        this.hp = Math.max(0, this.hp - damage);
    }

    public boolean isAlive() {
        return hp > 0;
    }

    @Override
    public String toString() {
        return name + " (HP: " + hp + ", Attack: " + attackPower + ")";
    }
}