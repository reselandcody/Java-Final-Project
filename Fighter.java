package dragonFight;

/**
 * Cody Reseland careseland Cis171 TuesdayPm Apr 11, 2025
 */
public class Fighter {
	protected String name;
	protected int hp;

	public Fighter(String name, int hp) {
		this.name = name;
		this.hp = hp;
	}

	public String getName() {
		return name;
	}

	public int getHp() {
		return hp;
	}

	public void takeDamage(int damage) {
		hp -= damage;
		if (hp < 0)
			hp = 0;
	}

	public boolean isAlive() {
		return hp > 0;
	}
}