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

	/** */
	private int counter;

	/** */
	private ArrayList<Application> apps;

	/**
	 * 
	 */
	public AppList() {
		
	}
	
	/**
	 * 
	 * @param appType
	 * @param summary
	 * @param note
	 * @return
	 */
	public int addApp(AppType appType, String summary, String note) {
		return 0;

	}

	/**
	 * 
	 * @param apps
	 */
	public void addApps(List<Application> apps) {

	}

	/**
	 * 
	 * @param app
	 */
	private void addApp(Application app) {

	}

	/**
	 * 
	 * @return
	 */
	public ArrayList<Application> getApps() {
		return null;

	}

	/**
	 * 
	 * @param type
	 * @return
	 */
	public ArrayList<Application> getAppsByType(String type) {
		return null;

	}

	/**
	 * 
	 * @param id
	 * @return
	 */
	public Application getAppById(int id) {
		return null;

	}

	/**
	 * 
	 * @param id
	 * @param command
	 */
	public void executeCommand(int id, Command command) {

	}

	/**
	 * 
	 * @param id
	 */
	public void deleteAppById(int id) {

	}
}
