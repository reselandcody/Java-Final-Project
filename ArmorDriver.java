package driver;

import dragonFight.Armor;

/**
 * Cody Reseland careseland Cis171 TuesdayPm Apr 18, 2025
 */
public class ArmorDriver {
	public static void main(String[] args) {
		Armor armor = new Armor("Gold", 60);
		System.out.println("Armor Type: " + armor.getType());
		System.out.println("Bonus HP: " + armor.getBonusHP());
	}
}

//Questions
//1. Do we need to create Junit tests for each class in our final project?
//2. How much are you grading on whitespace orginazation and commented code for the final?
