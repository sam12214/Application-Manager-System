package edu.ncsu.csc216.app_manager.model.manager;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.fail;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Scanner;

import org.junit.jupiter.api.Test;

import edu.ncsu.csc216.app_manager.model.application.Application;

/**
 * Tests for AppManager class
 */
class AppManagerTest {

	/**
	 * Test method for
	 * {@link edu.ncsu.csc216.app_manager.model.manager.AppManager#getInstance()}.
	 */
	@Test
	public void testGetInstance() {
		AppManager m = AppManager.getInstance();
		m.createNewAppList();
		m.loadAppsFromFile("test-files/app1.txt");

		AppManager m2 = AppManager.getInstance();

		assertEquals(m.getAppById(1), m2.getAppById(1));

	}

	/**
	 * Test method for
	 * {@link edu.ncsu.csc216.app_manager.model.manager.AppManager#saveAppsToFile(java.lang.String)}.
	 */
	@Test
	public void testSaveAppsToFile() {
		AppManager m = AppManager.getInstance();
		m.createNewAppList();
		m.loadAppsFromFile("test-files/act_app_interview.txt");
		
		Application a = m.getAppById(5);

		assertEquals(Application.INTERVIEW_NAME, a.getStateName());

		m.saveAppsToFile("test-files/actual_interview.txt");

		checkFiles("test-files/act_app_interview.txt", "test-files/actual_interview.txt");
	}

	/**
	 * Test method for
	 * {@link edu.ncsu.csc216.app_manager.model.manager.AppManager#loadAppsFromFile(java.lang.String)}.
	 */
	@Test
	public void testLoadAppsFromFile() {
		AppManager m = AppManager.getInstance();
		m.createNewAppList();
		m.loadAppsFromFile("test-files/act_app_closed.txt");

		Application a = m.getAppById(4);

		assertEquals(Application.CLOSED_NAME, a.getStateName());
	}

	/**
	 * Test method for
	 * {@link edu.ncsu.csc216.app_manager.model.manager.AppManager#createNewAppList()}.
	 */
	@Test
	public void testCreateNewAppList() {
		fail("Not yet implemented");
	}

	/**
	 * Test method for
	 * {@link edu.ncsu.csc216.app_manager.model.manager.AppManager#getAppListAsArray()}.
	 */
	@Test
	public void testGetAppListAsArray() {
		AppManager m = AppManager.getInstance();
		m.createNewAppList();
		m.loadAppsFromFile("test-files/app1.txt");
		Object[][] list = m.getAppListAsArray();

		assertEquals(1, list[0][0]);
		assertEquals(Application.REVIEW_NAME, list[0][1]);
		assertEquals(Application.A_NEW, list[0][2]);
		assertEquals("Application summary", list[0][3]);
	}

	/**
	 * Test method for
	 * {@link edu.ncsu.csc216.app_manager.model.manager.AppManager#getAppListAsArrayByAppType(java.lang.String)}.
	 */
	@Test
	public void testGetAppListAsArrayByAppType() {
		AppManager m = AppManager.getInstance();
		m.createNewAppList();
		m.loadAppsFromFile("test-files/app1.txt");
		Object[][] list = m.getAppListAsArrayByAppType("Old");

		assertEquals(3, list[0][0]);
		assertEquals(Application.INTERVIEW_NAME, list[0][1]);
		assertEquals(Application.A_OLD, list[0][2]);
		assertEquals("Application summary", list[0][3]);
	}

	/**
	 * Test method for
	 * {@link edu.ncsu.csc216.app_manager.model.manager.AppManager#getAppById(int)}.
	 */
	@Test
	public void testGetAppById() {
		fail("Not yet implemented");
	}

	/**
	 * Test method for
	 * {@link edu.ncsu.csc216.app_manager.model.manager.AppManager#executeCommand(int, edu.ncsu.csc216.app_manager.model.command.Command)}.
	 */
	@Test
	public void testExecuteCommand() {
		fail("Not yet implemented");
	}

	/**
	 * Test method for
	 * {@link edu.ncsu.csc216.app_manager.model.manager.AppManager#deleteAppById(int)}.
	 */
	@Test
	public void testDeleteAppById() {
		fail("Not yet implemented");
	}

	/**
	 * Test method for
	 * {@link edu.ncsu.csc216.app_manager.model.manager.AppManager#addAppToList(edu.ncsu.csc216.app_manager.model.application.Application.AppType, java.lang.String, java.lang.String)}.
	 */
	@Test
	public void testAddAppToList() {
		fail("Not yet implemented");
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
