package tests;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import dragonFight.Armor;
import dragonFight.Character;
import dragonFight.Dragon;
import dragonFight.Fighter;

/**
 * Cody Reseland careseland Cis171 TuesdayPm May 1, 2025
 */
class DragonFightTest {

	// Test Armor options and getters
	@Test
	public void testArmor() {
		Armor leather = new Armor("Leather", 0);
		Armor diamond = new Armor("Diamond", 80);

		assertEquals("Leather", leather.getType());
		assertEquals(0, leather.getBonusHP());

		assertEquals("Diamond", diamond.getType());
		assertEquals(80, diamond.getBonusHP());
	}

	// Test basic Fighter functionality
	@Test
	public void testFighterDamageAndAliveStatus() {
		Fighter fighter = new Fighter("TestFighter", 100);

		assertEquals(100, fighter.getHp());
		assertEquals(true, fighter.isAlive());

		fighter.takeDamage(30);
		assertEquals(70, fighter.getHp());

		fighter.takeDamage(80); // This should not go below 0
		assertEquals(0, fighter.getHp());
		assertEquals(false, fighter.isAlive());
	}

	// Test Character creation and armor effect
	@Test
	public void testCharacterCreationWithArmor() {
		Armor gold = new Armor("Gold", 60);
		Character hero = new Character("Cody", gold);

		assertEquals("Cody", hero.getName());
		assertEquals(260, hero.getHp()); // 200 base HP + 60 from armor type
		assertEquals("Gold", hero.getArmor().getType());
	}

	// Test Dragon creation
	@Test
	public void testDragonCreation() {
		Dragon dragon = new Dragon();

		assertEquals("Dragon", dragon.getName());
		assertEquals(375, dragon.getHp());
		assertEquals(true, dragon.isAlive());
	}

	// Simulate a controlled fight
	@Test
	public void testFightDamageApplication() {
		Character hero = new Character("Cody", new Armor("Iron", 20)); // Set to be 220 HP
		Dragon dragon = new Dragon(); // 375 HP

		// Simulate attacks
		dragon.takeDamage(100); // Dragon: 275
		assertEquals(275, dragon.getHp());

		hero.takeDamage(50); // Hero: 170
		assertEquals(170, hero.getHp());
	}

	// Damage exceeds remaning HP
	@Test
	public void testOverkillDamage() {
		Fighter fighter = new Fighter("Edge", 50);
		fighter.takeDamage(200);
		assertEquals(0, fighter.getHp());
		assertEquals(false, fighter.isAlive());
	}
}
