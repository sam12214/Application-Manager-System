package edu.ncsu.csc216.app_manager.model.manager;

import edu.ncsu.csc216.app_manager.model.application.Application;
import edu.ncsu.csc216.app_manager.model.application.Application.AppType;
import edu.ncsu.csc216.app_manager.model.command.Command;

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

	/** */
	private AppList appList;

	/** */
	private static AppManager singleton;

	/**
	 * 
	 */
	private AppManager() {
		
	}
	
	/**
	 * 
	 * @return
	 */
	public static AppManager getInstance() {
		return null;

	}

	/**
	 * 
	 * @param fileName
	 */
	public void saveAppsToFile(String fileName) {

	}

	/**
	 * 
	 * @param fileName
	 */
	public void loadAppsFromFile(String fileName) {

	}

	/**
	 * 
	 */
	public void createNewAppList() {

	}

	/**
	 * 
	 * @return
	 */
	public Object[][] getAppListAsArray() {
		return null;

	}

	/**
	 * 
	 * @return
	 */
	public Object[][] getAppListAsArrayByAppType(String appType) {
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

	/**
	 * 
	 * @param appType
	 * @param summary
	 * @param note
	 */
	public void addAppToList(AppType appType, String summary, String note) {

	}
}
