package edu.ncsu.csc216.app_manager.model.application;

import java.util.ArrayList;

import edu.ncsu.csc216.app_manager.model.command.Command;

/**
 * Represents and keeps track of information relating to applications. Holds
 * information for application id, summary, reviewer, notes, resolution, state,
 * application type, and whether is not to process paperwork. Provides
 * functionality for setting and retrieving fields and representing applications
 * and notes as Strings. Additionally allows clients to update applications with
 * commands from Command class. Represents context class for the application
 * manager's FSM. Holds AppState interface and all state concrete classes that
 * implement AppState. Contains an enumeration representing the application
 * type.
 * 
 * @author Sam Brown
 */
public class Application {

	/** */
	public static final String A_NEW = "New";

	/** */
	public static final String A_OLD = "Old";

	/** */
	public static final String A_HIRED = "Hired";

	/** */
	private int appId;

	/** */
	private String summary;

	/** */
	private String reviewer;

	/** */
	private boolean processPaperwork;

	/** */
	private ArrayList<String> notes;

	/** */
	private String resolution;

	/** */
	private String state;

	/** */
	private final AppState reviewState;

	/** */
	private final AppState interviewState;

	/** */
	private final AppState refChkState;

	/** */
	private final AppState offerState;

	/** */
	private final AppState waitlistState;

	/** */
	private final AppState closedState;

	/** */
	private String appType;

	/** */
	public static final String REVIEW_NAME = "Review";

	/** */
	public static final String INTERVIEW_NAME = "Interview";

	/** */
	public static final String REFCHK_NAME = "RefCheck";

	/** */
	public static final String OFFER_NAME = "Offer";

	/** */
	public static final String WAITLIST_NAME = "Waitlist";

	/** */
	public static final String CLOSED_NAME = "Closed";

	/**
	 * 
	 * @param id
	 * @param appType
	 * @param summary
	 * @param note
	 */
	public Application(int id, AppType appType, String summary, String note) {
		this.reviewState = null;
		this.interviewState = null;
		this.refChkState = null;
		this.offerState = null;
		this.waitlistState = null;
		this.closedState = null;

	}

	/**
	 * 
	 * @param id
	 * @param state
	 * @param appType
	 * @param summary
	 * @param reviewer
	 * @param confirmed
	 * @param resolution
	 * @param notes
	 */
	public Application(int id, String state, String appType, String summary, String reviewer, boolean confirmed,
			String resolution, ArrayList<String> notes) {
		this.reviewState = null;
		this.interviewState = null;
		this.refChkState = null;
		this.offerState = null;
		this.waitlistState = null;
		this.closedState = null;

	}

	/**
	 * @return the resolution
	 */
	public String getResolution() {
		return resolution;
	}

	/**
	 * @param resolution the resolution to set
	 */
	private void setResolution(String resolution) {
		this.resolution = resolution;
	}

	/**
	 * @return the appType
	 */
	public String getAppType() {
		return appType;
	}

	/**
	 * @param appType the appType to set
	 */
	private void setAppType(String appType) {
		this.appType = appType;
	}

	/**
	 * @return the state
	 */
	public String getStateName() {
		return state;
	}

	/**
	 * @param state the state to set
	 */
	private void setState(String state) {
		this.state = state;
	}

	/**
	 * @return the appId
	 */
	public int getAppId() {
		return appId;
	}

	/**
	 * @param appId the appId to set
	 */
	private void setAppId(int appId) {
		this.appId = appId;
	}

	/**
	 * @return the summary
	 */
	public String getSummary() {
		return summary;
	}

	/**
	 * @param summary the summary to set
	 */
	private void setSummary(String summary) {
		this.summary = summary;
	}

	/**
	 * @return the reviewer
	 */
	public String getReviewer() {
		return reviewer;
	}

	/**
	 * @param reviewer the reviewer to set
	 */
	private void setReviewer(String reviewer) {
		this.reviewer = reviewer;
	}

	/**
	 * @return the processPaperwork
	 */
	public boolean isProcessed() {
		return processPaperwork;
	}

	/**
	 * @param processPaperwork the processPaperwork to set
	 */
	private void setProcessPaperwork(boolean processPaperwork) {
		this.processPaperwork = processPaperwork;
	}

	/**
	 * @return the notes
	 */
	public ArrayList<String> getNotes() {
		return notes;
	}

	/**
	 * @param notes the notes to set
	 */
	private void setNotes(ArrayList<String> notes) {
		this.notes = notes;
	}

	/**
	 * 
	 * @return
	 */
	public String getNotesString() {
		return "";
	}

	/**
	 * 
	 */
	@Override
	public String toString() {
		return "Application [appId=" + appId + ", summary=" + summary + ", reviewer=" + reviewer + ", processPaperwork="
				+ processPaperwork + ", notes=" + notes + ", resolution=" + resolution + "]";
	}

	/**
	 * 
	 * @param note
	 */
	private void addNote(String note) {

	}

	/**
	 * 
	 * @param command
	 */
	public void update(Command command) {

	}

	/**
	 * Represents the three possible Application types of new, old and hired.
	 * Contained in Application class.
	 */
	public enum AppType {
		NEW, OLD, HIRED
	}

	/**
	 * Interface for states in the Application State Pattern. All concrete
	 * application states must implement the AppState interface. The AppState
	 * interface should be a private interface of the Application class.
	 * 
	 * @author Dr. Sarah Heckman (sarah_heckman@ncsu.edu)
	 * @author Dr. Chandrika Satyavolu (jsatyav@ncsu.edu)
	 */
	private interface AppState {

		/**
		 * Update the Application based on the given Command. An
		 * UnsupportedOperationException is thrown if the Command is not a valid action
		 * for the given state.
		 * 
		 * @param command Command describing the action that will update the
		 *                Application's state.
		 * @throws UnsupportedOperationException if the Command is not a valid action
		 *                                       for the given state.
		 */
		void updateState(Command command);

		/**
		 * Returns the name of the current state as a String.
		 * 
		 * @return the name of the current state as a String.
		 */
		String getStateName();

	}

	/**
	 * Represents the review state of the application FSM. Update state and
	 * retrieving state actions are specific to review state. Implements AppState
	 * and is an inner private class of Application.
	 * 
	 * @author Sam Brown
	 */
	private class ReviewState implements AppState {
		
		@Override
		public void updateState(Command command) {
			// TODO Auto-generated method stub

		}

		@Override
		public String getStateName() {
			// TODO Auto-generated method stub
			return null;
		}

	}

	/**
	 * Represents the interview state of the application FSM. Update state and
	 * retrieving state actions are specific to interview state. Implements AppState
	 * and is an inner private class of Application.
	 * 
	 * @author Sam Brown
	 */
	private class InterviewState implements AppState {

		@Override
		public void updateState(Command command) {
			// TODO Auto-generated method stub

		}

		@Override
		public String getStateName() {
			// TODO Auto-generated method stub
			return null;
		}

	}

	/**
	 * Represents the reference check state of the application FSM. Update state and
	 * retrieving state actions are specific to reference check state. Implements
	 * AppState and is an inner private class of Application.
	 * 
	 * @author Sam Brown
	 */
	private class RefChkState implements AppState {

		@Override
		public void updateState(Command command) {
			// TODO Auto-generated method stub

		}

		@Override
		public String getStateName() {
			// TODO Auto-generated method stub
			return null;
		}

	}

	/**
	 * Represents the offer state of the application FSM. Update state and
	 * retrieving state actions are specific to offer state. Implements AppState and
	 * is an inner private class of Application.
	 * 
	 * @author Sam Brown
	 */
	private class OfferState implements AppState {

		@Override
		public void updateState(Command command) {
			// TODO Auto-generated method stub

		}

		@Override
		public String getStateName() {
			// TODO Auto-generated method stub
			return null;
		}

	}

	/**
	 * Represents the waitlist state of the application FSM. Update state and
	 * retrieving state actions are specific to waitlist state. Implements AppState
	 * and is an inner private class of Application.
	 * 
	 * @author Sam Brown
	 */
	private class WaitlistState implements AppState {

		@Override
		public void updateState(Command command) {
			// TODO Auto-generated method stub

		}

		@Override
		public String getStateName() {
			// TODO Auto-generated method stub
			return null;
		}

	}

	/**
	 * Represents the closed state of the application FSM. Update state and
	 * retrieving state actions are specific to closed state. Implements AppState
	 * and is an inner private class of Application.
	 * 
	 * @author Sam Brown
	 */
	private class ClosedState implements AppState {

		@Override
		public void updateState(Command command) {
			// TODO Auto-generated method stub

		}

		@Override
		public String getStateName() {
			// TODO Auto-generated method stub
			return null;
		}

	}
}
