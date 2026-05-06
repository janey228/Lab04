public class Warrior extends GameCharacter implements Defendable {
    private int armorRating;

    /**
     * Constructs a new Warrior.
     * 
     * @param name        The name of the warrior.
     * @param hp          The initial hit points of the warrior.
     * @param attackPower The attack power of the warrior.
     * @param armorRating The armor rating of the warrior.
     */
    public Warrior(String name, int hp, int attackPower, int armorRating) {
        super(name, hp, attackPower);
        this.armorRating = armorRating;
    }

    @Override
    public String attack() {
        return name + " swings a mighty sword, dealing " + attackPower + " damage!";
    }

    @Override
    public String describeClass() {
        return name + " is a fierce Warrior, specializing in close combat and defense.";
    }

    @Override
    public String block() {
        return name + " raises their shield, blocking incoming attacks!";
    }

    @Override
    public int getDefenseRating() {
        return armorRating;
    }

    public int getArmorRating() {
        return armorRating;
    }
}