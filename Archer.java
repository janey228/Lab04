public class Archer extends GameCharacter {
    private int arrowCount;

    /**
     * Constructs a new Archer.
     * 
     * @param name        The name of the archer.
     * @param hp          The initial hit points of the archer.
     * @param attackPower The attack power of the archer.
     * @param arrowCount  The initial number of arrows the archer has.
     */
    public Archer(String name, int hp, int attackPower, int arrowCount) {
        super(name, hp, attackPower);
        this.arrowCount = arrowCount;
    }

    @Override
    public String attack() {
        if (arrowCount > 0) {
            arrowCount--;
            return name + " fires an arrow with precision, dealing " + attackPower + " damage! Arrows left: "
                    + arrowCount;
        } else {
            return name + " tries to fire an arrow, but is out of arrows!";
        }
    }

    @Override
    public String describeClass() {
        return name + " is a nimble Archer, skilled in ranged combat.";
    }

    public int getArrowCount() {
        return arrowCount;
    }

    public void addArrows(int amount) {
        this.arrowCount += amount;
    }
}