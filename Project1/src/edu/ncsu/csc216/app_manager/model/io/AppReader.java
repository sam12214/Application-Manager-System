package edu.ncsu.csc216.app_manager.model.io;

import java.util.List;

import edu.ncsu.csc216.app_manager.model.application.Application;

/**
 * Reads Applications from a text file and processes each Application by
 * creating an application object for each if the application's info is valid.
 * Creates a list of all applications that is in no particular order and can
 * contain duplicates.
 * 
 * @author Sam Brown
 */
public class AppReader {

	/**
	 * Reads in a specified text file and creates Application objects based on text
	 * file input. The Application objects are added to a list in the order given in
	 * the file. Duplicates can be added to the list. If any errors occur when
	 * processing file and IllegalArgumentException is thrown. If any of the
	 * Applications have invalid fields an IllegalArgumentException is thrown.
	 * 
	 * @param fileName the specified text file for input
	 * @return a list of the Application objects read in the from file, may contain
	 *         duplicates
	 * @throws IllegalArgumentException with message "Unable to load file" if any
	 *                                  errors occur when processing file. Also if
	 *                                  any fields are invalid when creating
	 *                                  Applications.
	 */
	public static List<Application> readAppsFromFile(String fileName) {
		return null;

	}

	/**
	 * Helper method for readAppsFromFile that processes each Application
	 * individually. Takes in a String that represents a single application and its
	 * notes. Creates each Application object using the Application constructor. If
	 * any fields of the Application is invalid an IllegalArgumentException is
	 * thrown.
	 * 
	 * @param line String representing a single Application to be read
	 * @return an single Application based on String input
	 * @throws IllegalArgumentException if any fields of the Application are invalid
	 */
	private Application processApp(String line) {
		return null;

	}
}