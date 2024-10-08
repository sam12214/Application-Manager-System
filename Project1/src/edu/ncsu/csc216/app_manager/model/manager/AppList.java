package edu.ncsu.csc216.app_manager.model.manager;

import java.util.ArrayList;

import edu.ncsu.csc216.app_manager.model.application.Application;
import edu.ncsu.csc216.app_manager.model.application.Application.AppType;
import edu.ncsu.csc216.app_manager.model.command.Command;

/**
 * 
 */
public class AppList {

	/** */
	private int counter;
	
	/** */
	private ArrayList<Application> apps;
	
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
	public void addApps(ArrayList<Application> apps) {
		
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
