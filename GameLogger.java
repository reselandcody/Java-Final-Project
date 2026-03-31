package fileOutput;

import java.io.FileWriter;
import java.io.IOException;

/**
 * Cody Reseland careseland Cis171 TuesdayPm Apr 11, 2025
 */
public class GameLogger {
	public static void logResult(String message) {
		try (FileWriter writer = new FileWriter("battle_results.txt", true)) {
			writer.write(message + "\n");
		} catch (IOException e) {
			System.out.println("Error writing to file: " + e.getMessage());
		}
	}
}