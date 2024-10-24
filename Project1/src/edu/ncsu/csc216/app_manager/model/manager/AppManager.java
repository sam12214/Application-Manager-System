package edu.ncsu.csc216.app_manager.model.manager;

import java.util.List;

import edu.ncsu.csc216.app_manager.model.application.Application;
import edu.ncsu.csc216.app_manager.model.application.Application.AppType;
import edu.ncsu.csc216.app_manager.model.command.Command;
import edu.ncsu.csc216.app_manager.model.io.AppReader;
import edu.ncsu.csc216.app_manager.model.io.AppWriter;

/**
 * Maintains the AppList application list and handles Commands from GUI.
 * Provides functionality for saving and loading applications from file i/o.
 * Also allows creation of a new AppList and retrieving the AppList and parts of
 * AppList. Can retrieve, delete, add, and execute commands on applications.
 * Uses Singleton design pattern to ensure that only one instance can exist.
 * 
 * @author Sam Brown
 */
public class AppManager {

	/** the maintenance controller for the list of applications */
	private AppList appList;

	/** the single instance of AppManager */
	private static AppManager singleton;

	/**
	 * Constructs the AppManager object. Instantiates the appList.
	 */
	private AppManager() {
		appList = new AppList();
	}

	/**
	 * Returns the single instance of AppManager. If the instance has not been
	 * instantiated yet it is instantiated.
	 * 
	 * @return the single instance of AppManager
	 */
	public static AppManager getInstance() {
		if (singleton == null) {
			singleton = new AppManager();
		}
		return singleton;
	}

	/**
	 * Saves applications to a specified file by writing them with
	 * AppWriter.writeAppsToFile(). If there are any errors writing to file, an
	 * IllegalArgumentException if thrown.
	 * 
	 * @param fileName the specified file name to write to
	 * @throws IllegalArgumentException if there are any errors writing to file.
	 */
	public void saveAppsToFile(String fileName) {
		AppWriter.writeAppsToFile(fileName, appList.getApps());
	}

	/**
	 * Loads applications from a specified file and creates a list of applications
	 * using AppReader.readAppsFromFile(). If any errors occur when reading the file
	 * or any fields are invalid when creating Application objects an
	 * IllegalArgumentException is thrown.
	 * 
	 * @param fileName the specified file name to read from
	 * @throws IllegalArgumentException if any errors occur when reading the file
	 */
	public void loadAppsFromFile(String fileName) {
		List<Application> apps = AppReader.readAppsFromFile(fileName);
		appList.addApps(apps);
	}

	/**
	 * Updates the application list by creating a new AppList object for appList to
	 * point to.
	 */
	public void createNewAppList() {
		appList = new AppList();
	}

	/**
	 * Returns an Object array that represents the entire list of applications.
	 * Array has information for id, state, type, and summary. Every row represents
	 * an individual application.
	 * 
	 * @return a 2d object array that represents the entire list of applications.
	 */
	public Object[][] getAppListAsArray() {
		List<Application> apps = appList.getApps();
		Object[][] appListArray = new Object[apps.size()][4];

		for (int i = 0; i < apps.size(); i++) {
			Application a = apps.get(i);

			appListArray[i][0] = a.getAppId();
			appListArray[i][1] = a.getStateName();
			appListArray[i][2] = a.getAppType();
			appListArray[i][3] = a.getSummary();
		}

		return appListArray;
	}

	/**
	 * Returns an Object array that represents the a filtered list of applications
	 * based on specified application type. Array has information for id, state,
	 * type, and summary. Every row represents an individual application. If appType
	 * is null an IllegalArgumentException is thrown. If the appType String is not
	 * valid an empty array of Applications is returned.
	 * 
	 * @param appType the specified application type to filter by
	 * @return a 2d object array that represents a filtered list of applications
	 * @throws IllegalArgumentException if appType is null
	 */
	public Object[][] getAppListAsArrayByAppType(String appType) {
		if (appType == null) {
			throw new IllegalArgumentException();
		}

		List<Application> apps = appList.getAppsByType(appType);
		Object[][] appListArray = new Object[apps.size()][4];

		for (int i = 0; i < apps.size(); i++) {
			Application a = apps.get(i);

			appListArray[i][0] = a.getAppId();
			appListArray[i][1] = a.getStateName();
			appListArray[i][2] = a.getAppType();
			appListArray[i][3] = a.getSummary();
		}

		return appListArray;

	}

	/**
	 * Returns a single Application based on specified id using AppList
	 * functionality. If the application id is not in list null is returned.
	 * 
	 * @param id the specified id of the application
	 * @return the Application with the specified id, otherwise null
	 */
	public Application getAppById(int id) {
		return appList.getAppById(id);
	}

	/**
	 * Executes a specified command on an application specified by id using AppList
	 * functionality. If the id is not in the list the internal state of the list is
	 * not changed.
	 * 
	 * @param id      the specified id of the application
	 * @param command the command to be applied to the application
	 */
	public void executeCommand(int id, Command command) {
		appList.executeCommand(id, command);
	}

	/**
	 * Removes an application from the list using a specified id using AppList
	 * functionality. If the id is not in the list the internal state of the list is
	 * not changed.
	 * 
	 * @param id the specified id of the application
	 */
	public void deleteAppById(int id) {
		appList.deleteAppById(id);
	}

	/**
	 * Adds a single application to the list of applications in order by id using
	 * AppList functionality. If any fields for the Application are invalid an
	 * IllegalArgumentException is thrown.
	 * 
	 * @param appType the type of the application
	 * @param summary the summary of the application
	 * @param note    notes for the application
	 * @throws IllegalArguementException if any fields for Application are invalid.
	 */
	public void addAppToList(AppType appType, String summary, String note) {
		appList.addApp(appType, summary, note);
	}
}
