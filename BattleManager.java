package driver;

import java.util.Random;

import dragonFight.Character;
import dragonFight.Dragon;

/**
 * Cody Reseland careseland Cis171 TuesdayPm Apr 11, 2025
 */

public class BattleManager {
	private Character character;
	private Dragon dragon;
	private Random random = new Random();

	public BattleManager(Character character, Dragon dragon) {
		this.character = character;
		this.dragon = dragon;
	}

	public void fight() {
		System.out.println("Battle Begins Between " + character.getName() + " and Dragon!");
		while (character.isAlive() && dragon.isAlive()) { // Loop runs until one persons HP reaches zero
			displayStatus();
			int charDamage = attack("Character");
			dragon.takeDamage(charDamage);

			if (!dragon.isAlive()) {
				System.out.println("The Dragon is Defeated!");
				break;
			}

			int dragonDamage = attack("Dragon");
			character.takeDamage(dragonDamage);

			if (!character.isAlive()) {
				System.out.println("The Character is Defeated!");
				break;
			}
		}
	}

	// Does the simulaton of attacks and damage dealt
	private int attack(String attacker) {
		int damage = random.nextInt(81) + 20;
		System.out.println(attacker + " Attacks! Deals " + damage + " Damage.");
		return damage;
	}

	// Displays current health status
	private void displayStatus() {
		System.out
				.println("\n" + character.getName() + " HP: " + character.getHp() + " | Dragon HP: " + dragon.getHp());
	}
}