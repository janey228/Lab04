import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {

        Warrior warrior = new Warrior("Arthur", 120, 15, 10);
        Mage mage = new Mage("Merlin", 80, 20, 100);
        Archer archer = new Archer("Legolas", 90, 18, 50);
        Warrior paladin = new Warrior("Joan", 110, 12, 8);
        Mage sorcerer = new Mage("Gandalf", 70, 22, 120);

        List<GameCharacter> party = new ArrayList<>();
        party.add(warrior);
        party.add(mage);
        party.add(archer);
        party.add(paladin);
        party.add(sorcerer);

        System.out.println("=== Party Roster ===");
        for (GameCharacter character : party) {
            System.out.println(character.getName() + ": " + character.describeClass());
        }
        System.out.println("\n");

        System.out.println("=== Polymorphic Actions ===");
        for (GameCharacter character : party) {
            System.out.println(character.getName() + " performs an action:");
            System.out.println("  - " + character.attack());
            System.out.println("  - " + character.rest());
            System.out.println("  Current HP: " + character.getHp());
            System.out.println("\n");
        }

        System.out.println("=== Interface-Specific Actions ===");
        int casters = 0;
        int defenders = 0;
        for (GameCharacter character : party) {
            if (character instanceof CasterAbility) {
                CasterAbility caster = (CasterAbility) character;
                System.out.println(caster.castSpell("Fireball"));
                casters++;
            }
            if (character instanceof Defendable) {
                Defendable defender = (Defendable) character;
                System.out.println(defender.block());
                System.out.println(character.getName() + "'s Defense Rating: " + defender.getDefenseRating());
                defenders++;
            }
        }
        System.out.println("\n");

        System.out.println("=== Party Summary ===");
        int totalPartySize = party.size();
        int totalHP = 0;
        int aliveMembers = 0;
        for (GameCharacter character : party) {
            totalHP += character.getHp();
            if (character.isAlive()) {
                aliveMembers++;
            }
        }

        System.out.println("Total Party Size: " + totalPartySize);
        System.out.println("Total Current HP: " + totalHP);
        System.out.println("Number of Casters: " + casters);
        System.out.println("Number of Defenders: " + defenders);
        System.out.println(
                "Party Readiness: " + (aliveMembers == totalPartySize ? "Ready for adventure!" : "Needs healing!"));
    }
}