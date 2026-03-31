package dragonFight;

/**
 * Cody Reseland careseland Cis171 TuesdayPm Apr 11, 2025
 */
public class Character extends Fighter {
	private Armor armor;

	public Character(String name, Armor armor) {
		super(name, 200 + armor.getBonusHP());
		this.armor = armor;
	}

	public Armor getArmor() {
		return armor;
	}
}
