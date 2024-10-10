package edu.ncsu.csc216.app_manager.model.manager;

import java.util.ArrayList;
import java.util.List;

import edu.ncsu.csc216.app_manager.model.application.Application;
import edu.ncsu.csc216.app_manager.model.application.Application.AppType;
import edu.ncsu.csc216.app_manager.model.command.Command;

/**
 * Maintains a current list of Applications for Application Manager system.
 * Keeps applications in order by id and removes duplicate applications. Holds
 * information for current greatest ID. Provides functionality for adding,
 * removing, retrieving, executing commands on, and filtering applications.
 * 
 * @author Sam Brown
 */
public class AppList {

	/** the next largest application id value */
	private int counter;

	/** the list of applications */
	private ArrayList<Application> apps;

	/**
	 * Constructs a new AppList objects. Instantiates the list of applications and
	 * resets the counter to 0.
	 */
	public AppList() {

	}

	/**
	 * Adds a single application to the list of applications in order by id. Uses
	 * Application constructor to create the new Application. If any fields for the
	 * Application are invalid an IllegalArgumentException is thrown. Updates
	 * counter to the next largest application id value.
	 * 
	 * @param appType the type of the application
	 * @param summary the summary of the application
	 * @param note    notes for the application
	 * @return integer representing the id of the application added
	 * @throws IllegalArguementException if any fields for Application are invalid.
	 */
	public int addApp(AppType appType, String summary, String note) {
		return 0;

	}

	/**
	 * Adds a collection of applications to the list. Applications are added in
	 * sorted order by id and duplicates are ignored. Updates counter to the next
	 * largest application id value.
	 * 
	 * @param apps the collection of applications to be added to the list
	 */
	public void addApps(List<Application> apps) {

	}

	/**
	 * Helper method for addApps. Takes in a single application from the collection
	 * and checks for duplicates and adds the application to the list in sorted
	 * order by id.
	 * 
	 * @param app the application to be added to the list
	 */
	private void addApp(Application app) {

	}

	/**
	 * Returns the entire list of applications.
	 * 
	 * @return the entire list of applications
	 */
	public ArrayList<Application> getApps() {
		return null;

	}

	/**
	 * Returns a sublist from the list of applications based on specified
	 * application type.
	 * 
	 * @param type the specified type of application to filter the list by
	 * @return a sublist filtered based on an application type
	 */
	public ArrayList<Application> getAppsByType(String type) {
		return null;

	}

	/**
	 * Returns a single Application based on specified id. If the application id is
	 * not in list null is returned.
	 * 
	 * @param id the specified id of the application
	 * @return the Application with the specified id, otherwise null
	 */
	public Application getAppById(int id) {
		return null;

	}

	/**
	 * Executes a specified command on an application specified by id. If the id is
	 * not in the list the internal state of the list is not changed.
	 * 
	 * @param id      the specified id of the application
	 * @param command the command to be applied to the application
	 */
	public void executeCommand(int id, Command command) {

	}

	/**
	 * Removes an application from the list using a specified id. If the id is not
	 * in the list the internal state of the list is not changed.
	 * 
	 * @param id the specified id of the application
	 */
	public void deleteAppById(int id) {

	}
}
