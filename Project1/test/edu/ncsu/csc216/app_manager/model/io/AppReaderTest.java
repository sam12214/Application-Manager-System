package edu.ncsu.csc216.app_manager.model.io;


import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.List;

import org.junit.jupiter.api.Test;

import edu.ncsu.csc216.app_manager.model.application.Application;

/**
 * Tests for AppReader class
 */
class AppReaderTest {

	/**
	 * Test method for
	 * {@link edu.ncsu.csc216.app_manager.model.io.AppReader#readAppsFromFile(java.lang.String)}.
	 */
	@Test
	public void testValidReadAppsFromFile() {
		List<Application> apps = AppReader.readAppsFromFile("test-files/app1.txt");
		
		assertEquals(6, apps.size());
		assertEquals(1, apps.get(0).getAppId());
		assertEquals(3, apps.get(1).getAppId());
		assertEquals(7, apps.get(2).getAppId());
		assertEquals(14, apps.get(3).getAppId());
		assertEquals(16, apps.get(4).getAppId());
		assertEquals(15, apps.get(5).getAppId());
		
		List<Application> apps2 = AppReader.readAppsFromFile("test-files/app2.txt");
		
		assertEquals(7, apps2.size());
		assertEquals(15, apps2.get(0).getAppId());
		assertEquals(7, apps2.get(1).getAppId());
		assertEquals(15, apps2.get(2).getAppId());
		assertEquals(1, apps2.get(3).getAppId());
		assertEquals(14, apps2.get(4).getAppId());
		assertEquals(3, apps2.get(5).getAppId());
		assertEquals(16, apps2.get(6).getAppId());

	}
	
	/**
	 * Tests invalid input for readAppsFromFile
	 */
	@Test
	public void testInvalidReadAppsFromFile() {
		assertThrows(IllegalArgumentException.class, () -> AppReader.readAppsFromFile("test-files/app3.txt"));
		assertThrows(IllegalArgumentException.class, () -> AppReader.readAppsFromFile("test-files/app4.txt"));
		assertThrows(IllegalArgumentException.class, () -> AppReader.readAppsFromFile("test-files/app5.txt"));
		assertThrows(IllegalArgumentException.class, () -> AppReader.readAppsFromFile("test-files/app6.txt"));
		assertThrows(IllegalArgumentException.class, () -> AppReader.readAppsFromFile("test-files/app7.txt"));
		assertThrows(IllegalArgumentException.class, () -> AppReader.readAppsFromFile("test-files/app8.txt"));
		assertThrows(IllegalArgumentException.class, () -> AppReader.readAppsFromFile("test-files/app9.txt"));
		assertThrows(IllegalArgumentException.class, () -> AppReader.readAppsFromFile("test-files/app10.txt"));
		assertThrows(IllegalArgumentException.class, () -> AppReader.readAppsFromFile("test-files/app11.txt"));
		assertThrows(IllegalArgumentException.class, () -> AppReader.readAppsFromFile("test-files/app12.txt"));
		assertThrows(IllegalArgumentException.class, () -> AppReader.readAppsFromFile("test-files/app13.txt"));
		assertThrows(IllegalArgumentException.class, () -> AppReader.readAppsFromFile("test-files/app14.txt"));
		assertThrows(IllegalArgumentException.class, () -> AppReader.readAppsFromFile("test-files/app15.txt"));
		assertThrows(IllegalArgumentException.class, () -> AppReader.readAppsFromFile("test-files/app16.txt"));
		assertThrows(IllegalArgumentException.class, () -> AppReader.readAppsFromFile("test-files/app17.txt"));
		assertThrows(IllegalArgumentException.class, () -> AppReader.readAppsFromFile("test-files/app18.txt"));

	}

}
