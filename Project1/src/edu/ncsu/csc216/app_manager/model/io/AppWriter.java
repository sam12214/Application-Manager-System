package edu.ncsu.csc216.app_manager.model.io;

import java.io.IOException;
import java.io.PrintStream;
import java.io.File;
import java.util.List;

import edu.ncsu.csc216.app_manager.model.application.Application;

/**
 * Holds functionality for writing Application objects to a specified text file
 * for output based on a list of Applications.
 * 
 * @author Sam Brown
 */
public class AppWriter {

	/**
	 * Receives a list of applications to write to a specified file. Uses
	 * Application.toString() to properly format writing. If there are any errors an
	 * IllegalArgumentException is thrown.
	 * 
	 * @param fileName     the specified file name for writing to
	 * @param applications the list of applications to write
	 * @throws IllegalArgumentException with message "Unable to save file" if an
	 *                                  error occur
	 */
	public static void writeAppsToFile(String fileName, List<Application> apps) {
		try {
			PrintStream fileWriter = new PrintStream(new File(fileName));
			
			for(int i = 0; i < apps.size(); i++) {
				fileWriter.println(apps.get(i).toString());
			}
			
			fileWriter.close();
		} catch (IOException e) {
			throw new IllegalArgumentException("Unable to save file.");
		}
	}
}
