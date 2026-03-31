package dragonFight;

import java.util.Scanner;

import driver.BattleManager;
import fileOutput.GameLogger;

/**
 * Cody Reseland careseland Cis171 TuesdayPm Apr 11, 2025
 */
public class DragonFight {
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		// Defines armor types and bonus HP given
		Armor[] armors = { new Armor("Leather", 0), new Armor("Iron", 20), new Armor("Steel", 40),
				new Armor("Gold", 60), new Armor("Diamond", 80), new Armor("Dragon Scale", 100) };

		// Gets users choice of armor
		int choice = getArmorChoice(scanner);
		Armor selectedArmor = armors[choice - 1];

		System.out.print("Enter your character's name: ");
		String name = scanner.next();

		// Create character based on selected armor and name and dragon
		Character hero = new Character(name, selectedArmor);
		Dragon dragon = new Dragon();

		System.out.println("You chose " + selectedArmor.getType() + " armor!");
		BattleManager battle = new BattleManager(hero, dragon);
		battle.fight();

		// Log to GameLogger
		GameLogger.logResult(hero.getName() + " fought the dragon using " + selectedArmor.getType() + " armor. "
				+ (hero.isAlive() ? "Character survived!" : "Character was defeated."));

		scanner.close();
	}

	private static int getArmorChoice(Scanner scanner) {
		int choice;
		do {
			// Display armor options
			System.out.print(
					"Armor Types \n1.(Leather) \n2.(Iron) \n3.(Steel) \n4.(Gold) \n5.(Diamond) \n6.(Dragon Scale)");
			System.out.println("\nChoose your armor (1-6):");
			// Make sure it is a valid input type
			while (!scanner.hasNextInt()) {
				System.out.println("Invalid input. Enter a number from 1 to 6.");
				scanner.next();
			}
			choice = scanner.nextInt();
		} while (choice < 1 || choice > 6);
		return choice;
	}
}