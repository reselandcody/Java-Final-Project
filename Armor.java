package dragonFight;

/**
 * Cody Reseland careseland Cis171 TuesdayPm Apr 11, 2025
 */

public class Armor {
	private String type;
	private int bonusHP;

	public Armor(String type, int bonusHP) {
		this.type = type;
		this.bonusHP = bonusHP;
	}

	public String getType() {
		return type;
	}

	public int getBonusHP() {
		return bonusHP;
	}
}
