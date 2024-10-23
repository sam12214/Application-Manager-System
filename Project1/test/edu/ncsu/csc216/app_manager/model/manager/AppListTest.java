package edu.ncsu.csc216.app_manager.model.manager;


import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.fail;

import java.util.List;

import org.junit.jupiter.api.Test;

import edu.ncsu.csc216.app_manager.model.application.Application;
import edu.ncsu.csc216.app_manager.model.application.Application.AppType;
import edu.ncsu.csc216.app_manager.model.io.AppReader;

/**
 * Tests for AppList class
 */
class AppListTest {

	/**
	 * Test method for
	 * {@link edu.ncsu.csc216.app_manager.model.manager.AppList#addApp(edu.ncsu.csc216.app_manager.model.application.Application.AppType, java.lang.String, java.lang.String)}.
	 */
	@Test
	public void testAddApp() {
		AppList l = new AppList();
		l.addApp(AppType.NEW, "summary", "note");
		l.addApp(AppType.NEW, "summary", "note");
		
		List<Application> appList = l.getApps();
		
		assertEquals(1, appList.get(0).getAppId());
		assertEquals(2, appList.get(1).getAppId());
		
		List<Application> apps = AppReader.readAppsFromFile("test-files/act_app_closed.txt");
		l.addApps(apps);
		
		List<Application> appList2 = l.getApps();

		assertEquals(4, appList2.get(2).getAppId());
		l.addApp(AppType.NEW, "summary", "note");
		
		List<Application> appList3 = l.getApps();

		assertEquals(5, appList3.get(3).getAppId());

	}

	/**
	 * Test method for
	 * {@link edu.ncsu.csc216.app_manager.model.manager.AppList#addApps(java.util.ArrayList)}.
	 */
	@Test
	public void testAddApps() {
		AppList l = new AppList();
		List<Application> apps = AppReader.readAppsFromFile("test-files/app1.txt");
		
		l.addApps(apps);
		List<Application> appList = l.getApps();
		assertEquals(6, appList.size());
		assertEquals(1, appList.get(0).getAppId());
		assertEquals(3, appList.get(1).getAppId());
		assertEquals(7, appList.get(2).getAppId());
		assertEquals(14, appList.get(3).getAppId());
		assertEquals(15, appList.get(4).getAppId());
		assertEquals(16, appList.get(5).getAppId());
	}

	/**
	 * Test method for
	 * {@link edu.ncsu.csc216.app_manager.model.manager.AppList#getApps()}.
	 */
	@Test
	public void testGetApps() {
		fail("Not yet implemented");
	}

	/**
	 * Test method for
	 * {@link edu.ncsu.csc216.app_manager.model.manager.AppList#getAppsByType(java.lang.String)}.
	 */
	@Test
	public void testGetAppsByType() {
		AppList list = new AppList();
		List<Application> apps = AppReader.readAppsFromFile("test-files/app1.txt");
		list.addApps(apps);
		
		List<Application> filteredApps = list.getAppsByType("New");
		assertEquals(2, filteredApps.size());
	}
	
	@Test
	public void testGetAppsByType2() {
		AppList list = new AppList();
		List<Application> apps = AppReader.readAppsFromFile("test-files/app2.txt");
		list.addApps(apps);
		
		List<Application> filteredApps = list.getAppsByType("New");
		assertEquals(2, filteredApps.size());
	}

	/**
	 * Test method for
	 * {@link edu.ncsu.csc216.app_manager.model.manager.AppList#getAppById(int)}.
	 */
	@Test
	public void testGetAppById() {
		fail("Not yet implemented");
	}

	/**
	 * Test method for
	 * {@link edu.ncsu.csc216.app_manager.model.manager.AppList#executeCommand(int, edu.ncsu.csc216.app_manager.model.command.Command)}.
	 */
	@Test
	public void testExecuteCommand() {
		fail("Not yet implemented");
	}

	/**
	 * Test method for
	 * {@link edu.ncsu.csc216.app_manager.model.manager.AppList#deleteAppById(int)}.
	 */
	@Test
	public void testDeleteAppById() {
		fail("Not yet implemented");
	}
	
	@Test
	public void testAddingApps() {
		AppList list = new AppList();
		List<Application> apps = AppReader.readAppsFromFile("test-files/app2.txt");
		list.addApps(apps);
		
		assertEquals(6, list.getApps().size());
	}
	

}
