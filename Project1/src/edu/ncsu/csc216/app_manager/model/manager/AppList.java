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
	private List<Application> apps;

	/**
	 * Constructs a new AppList object. Instantiates the list of applications and
	 * resets the counter to 1.
	 */
	public AppList() {
		counter = 1;
		apps = new ArrayList<Application>();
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
		Application app = new Application(counter, appType, summary, note);

		addApp(app);

		int last = this.apps.size() - 1;
		counter = this.apps.get(last).getAppId() + 1;

		return app.getAppId();
	}

	/**
	 * Resets application list and adds a collection of applications to the list.
	 * Applications are added in sorted order by id and duplicates are ignored by
	 * using addApp helper method. Updates counter to the next largest application
	 * id value.
	 * 
	 * @param apps the collection of applications to be added to the list
	 */
	public void addApps(List<Application> apps) {
		this.apps = new ArrayList<Application>();

		for (int i = 0; i < apps.size(); i++) {
			Application a = apps.get(i);
			addApp(a);
		}

		int last = this.apps.size() - 1;
		counter = this.apps.get(last).getAppId() + 1;
	}

	/**
	 * Helper method for addApps. Takes in a single application from the collection
	 * and checks for duplicates and adds the application to the list in sorted
	 * order by id.
	 * 
	 * @param app the application to be added to the list
	 */
	private void addApp(Application app) {
		boolean duplicate = false;

		for (int i = 0; i < apps.size(); i++) {
			Application a = apps.get(i);

			if (a.getAppId() == app.getAppId()) {
				duplicate = true;
				break;
			}
		}

		if (!duplicate) {

			if (apps.size() == 0) {
				apps.add(app);
			} else {
				for (int i = 0; i < apps.size(); i++) {
					Application a = apps.get(i);

					if (app.getAppId() < a.getAppId()) {
						apps.add(i, app);
						break;
					} else if (app.getAppId() > a.getAppId() && i == apps.size() - 1) {
						apps.add(app);
						break;
					}
				}
			}
		}

	}

	/**
	 * Returns the entire list of applications.
	 * 
	 * @return the entire list of applications
	 */
	public List<Application> getApps() {
		return apps;

	}

	/**
	 * Returns a sublist from the list of applications based on specified
	 * application type. If the specified type is null an IllegalArgumentException
	 * is thrown.
	 * 
	 * @param type the specified type of application to filter the list by
	 * @return a sublist filtered based on an application type
	 * @throws IllegalArgumentException if specified type is null
	 */
	public List<Application> getAppsByType(String type) {
		if (type == null) {
			throw new IllegalArgumentException();
		}

		List<Application> filteredList = new ArrayList<Application>();

		for (int i = 0; i < apps.size(); i++) {
			Application a = apps.get(i);

			if (a.getAppType().equals(type)) {
				filteredList.add(a);
			}
		}

		return filteredList;
	}

	/**
	 * Returns a single Application based on specified id. If the application id is
	 * not in list null is returned.
	 * 
	 * @param id the specified id of the application
	 * @return the Application with the specified id, otherwise null
	 */
	public Application getAppById(int id) {
		for (int i = 0; i < apps.size(); i++) {
			Application a = apps.get(i);

			if (a.getAppId() == id) {
				return a;
			}
		}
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
		Application a = getAppById(id);

		if (a != null) {
			a.update(command);
		}
	}

	/**
	 * Removes an application from the list using a specified id. If the id is not
	 * in the list the internal state of the list is not changed.
	 * 
	 * @param id the specified id of the application
	 */
	public void deleteAppById(int id) {
		for (int i = 0; i < apps.size(); i++) {
			Application a = apps.get(i);

			if (a.getAppId() == id) {
				apps.remove(i);
			}
		}
	}
}
