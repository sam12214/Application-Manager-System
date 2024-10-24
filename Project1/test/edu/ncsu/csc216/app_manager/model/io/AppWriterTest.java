package edu.ncsu.csc216.app_manager.model.io;


import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.fail;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.List;
import java.util.Scanner;

import org.junit.jupiter.api.Test;

import edu.ncsu.csc216.app_manager.model.application.Application;

/**
 * Tests for AppWriter class
 */
class AppWriterTest {

	/**
	 * Test method for
	 * {@link edu.ncsu.csc216.app_manager.model.io.AppWriter#writeAppsToFile(java.lang.String, java.util.ArrayList)}.
	 */
	@Test
	public void testWriteAppsToFile() {
		List<Application> apps = AppReader.readAppsFromFile("test-files/app1.txt");
		assertEquals(6, apps.size());
		
		AppWriter.writeAppsToFile("test-files/actual_app1.txt", apps);
		
		checkFiles("test-files/exp_app1.txt", "test-files/actual_app1.txt");
	}
	
	/**
	 * Helper method to compare two files for the same contents
	 * 
	 * @param expFile expected output
	 * @param actFile actual output
	 */
	private void checkFiles(String expFile, String actFile) {
		try {
			Scanner expScanner = new Scanner(new FileInputStream(expFile));
			Scanner actScanner = new Scanner(new FileInputStream(actFile));

			while (expScanner.hasNextLine()) {
				assertEquals(expScanner.nextLine(), actScanner.nextLine());
			}

			expScanner.close();
			actScanner.close();
		} catch (IOException e) {
			fail("Error reading files.");
		}
	}

}
