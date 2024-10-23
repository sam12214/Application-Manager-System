package edu.ncsu.csc216.app_manager.model.io;


import static org.junit.jupiter.api.Assertions.assertEquals;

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
	public void testReadAppsFromFile() {
		List<Application> apps = AppReader.readAppsFromFile("test-files/app1.txt");
		
		assertEquals(6, apps.size());
	}
	
	@Test
	public void testReading() {
		List<Application> apps = AppReader.readAppsFromFile("test-files/app2.txt");
		assertEquals(7, apps.size());

	}

}
