package edu.ncsu.csc216.app_manager.model.io;

import java.io.FileNotFoundException;
import java.io.FileInputStream;
import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Scanner;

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
	 *                                  Applications an IllegalArgumentException
	 *                                  with message "Application cannot be
	 *                                  created." is thrown.
	 */
	public static List<Application> readAppsFromFile(String fileName) {
		try {
			Scanner fileReader = new Scanner(new FileInputStream(fileName));
			List<Application> apps = new ArrayList<Application>();
			String file = "";

			while (fileReader.hasNextLine()) {
				file += fileReader.nextLine() + "\n";
			}

			Scanner parser = new Scanner(file);
			parser.useDelimiter("\\r?\\n?[*]");

			while (parser.hasNext()) {
				Application app = processApp(parser.next());
				apps.add(app);
			}

			fileReader.close();
			parser.close();
			return apps;

		} catch (FileNotFoundException e) {
			throw new IllegalArgumentException("Unable to load file.");
		}
	}

	/**
	 * Helper method for readAppsFromFile that processes each Application
	 * individually. Takes in a String that represents a single application and its
	 * notes. Creates each Application object using the Application constructor. If
	 * any fields of the Application is invalid an IllegalArgumentException is
	 * thrown or if a NoSuchElementException is thrown.
	 * 
	 * @param application String representing a single Application to be read
	 * @return an single Application based on String input
	 * @throws IllegalArgumentException with message "Application cannot be
	 *                                  created." if any fields of the Application
	 *                                  are invalid. Also an
	 *                                  IllegalArgumentException is thrown with
	 *                                  message "Unable to load file." if a
	 *                                  NoSuchElementException is thrown.
	 */
	private static Application processApp(String application) {
		try {
			String appInfo = "";
			String appNotes = "";

			Scanner appReader = new Scanner(application);
			int line = 1;

			while (appReader.hasNextLine()) {
				if (line == 1) {
					appInfo += appReader.nextLine();
					++line;
				} else {
					appNotes += appReader.nextLine();
					if (appReader.hasNextLine()) {
						appNotes += "\n";
					}
				}
			}

			Scanner infoReader = new Scanner(appInfo);
			infoReader.useDelimiter(",");

			int id = Integer.parseInt(infoReader.next());
			String state = infoReader.next();
			String appType = infoReader.next();
			String summary = infoReader.next();

			String reviewer = infoReader.next();
			if ("".equals(reviewer)) {
				reviewer = null;
			}

			boolean confirmed = Boolean.parseBoolean(infoReader.next());

			String resolution = "";
			if (infoReader.hasNext()) {
				resolution += infoReader.next();
			} else {
				resolution = null;
			}

			Scanner noteReader = new Scanner(appNotes);
			noteReader.useDelimiter("\r?\n?[-]");
			ArrayList<String> notes = new ArrayList<String>();

			while (noteReader.hasNext()) {
				notes.add(noteReader.next());
			}

			appReader.close();
			infoReader.close();
			noteReader.close();
			Application app = new Application(id, state, appType, summary, reviewer, confirmed, resolution, notes);
			return app;
		} catch (NoSuchElementException e) {
			throw new IllegalArgumentException("Unable to load file.");
		}
	}

}