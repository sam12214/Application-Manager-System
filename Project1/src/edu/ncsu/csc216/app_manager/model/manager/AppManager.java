package edu.ncsu.csc216.app_manager.model.manager;

import edu.ncsu.csc216.app_manager.model.application.Application;
import edu.ncsu.csc216.app_manager.model.application.Application.AppType;
import edu.ncsu.csc216.app_manager.model.command.Command;

/**
 * 
 */
public class AppManager {

	/** */
	private AppList appList;
	
	/** */
	private static AppManager singleton;
	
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
