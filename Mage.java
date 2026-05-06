public class Mage extends GameCharacter implements CasterAbility {
    private int mana;

    /**
     * Constructs a new Mage.
     * 
     * @param name        The name of the mage.
     * @param hp          The initial hit points of the mage.
     * @param attackPower The attack power of the mage.
     * @param mana        The initial mana points of the mage.
     */
    public Mage(String name, int hp, int attackPower, int mana) {
        super(name, hp, attackPower);
        this.mana = mana;
    }

    @Override
    public String attack() {
        return name + " casts a basic magic missile, dealing " + attackPower + " damage!";
    }

    @Override
    public String describeClass() {
        return name + " is a wise Mage, wielding powerful elemental spells.";
    }

    @Override
    public String castSpell(String spellName) {
        if (mana >= 10) { // Assume 10 mana per spell
            mana -= 10;
            return name + " casts " + spellName + "! Current Mana: " + mana;
        } else {
            return name + " tries to cast " + spellName + ", but doesn't have enough mana!";
        }
    }

    @Override
    public int getMana() {
        return mana;
    }

    public void restoreMana(int amount) {
        this.mana += amount;
    }
}