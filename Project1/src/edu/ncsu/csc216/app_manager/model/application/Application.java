package edu.ncsu.csc216.app_manager.model.application;

import java.util.ArrayList;

import edu.ncsu.csc216.app_manager.model.command.Command;
import edu.ncsu.csc216.app_manager.model.command.Command.Resolution;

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

	/** Represents the new type for applications */
	public static final String A_NEW = "New";

	/** Represents the old type for applications */
	public static final String A_OLD = "Old";

	/** Represents the hired type for applications */
	public static final String A_HIRED = "Hired";

	/** the application's id */
	private int appId;

	/** the summary for the application */
	private String summary;

	/** the reviewer of the application */
	private String reviewer;

	/** whether or not to process paperwork for the application */
	private boolean processPaperwork;

	/** the notes for an application */
	private ArrayList<String> notes;

	/** the resolution of an application */
	private Resolution resolution;

	/** the current state an application is in */
	private AppState state;

	/** represents the review state */
	private final AppState reviewState;

	/** represents the interview state */
	private final AppState interviewState;

	/** represents the reference check state */
	private final AppState refChkState;

	/** represents the offer state */
	private final AppState offerState;

	/** represents the wait list state */
	private final AppState waitlistState;

	/** represents the closed state */
	private final AppState closedState;

	/** the type of the application */
	private AppType appType;

	/** String representation of review state name */
	public static final String REVIEW_NAME = "Review";

	/** String representation of interview state name */
	public static final String INTERVIEW_NAME = "Interview";

	/** String representation of reference check state name */
	public static final String REFCHK_NAME = "RefCheck";

	/** String representation of offer state name */
	public static final String OFFER_NAME = "Offer";

	/** String representation of wait list state name */
	public static final String WAITLIST_NAME = "Waitlist";

	/** String representation of closed state name */
	public static final String CLOSED_NAME = "Closed";

	/**
	 * Constructs an Application object with information for id, application type,
	 * summary, and notes using private setter methods. If any fields are invalid an
	 * IllegalArgumentException is thrown. The rest of the Application fields are
	 * set to zero equivalent values. Note is added to a constructed list of notes.
	 * 
	 * @param id      unique id of the application to set
	 * @param appType application type to set the application to
	 * @param summary summary of the application to set
	 * @param note    note of the application to add to list
	 * @throws IllegalArgumentException with message "Application cannot be
	 *                                  created." if any fields are invalid.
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
	 * Constructs an Application object with information for id, state, application
	 * type, summary, reviewer, whether or not to process paperwork, resolution, and
	 * notes using private setter methods. This constructor should primarily be
	 * using to read in file input where all information would be available. If any
	 * fields are invalid an IllegalArgumentException is thrown.
	 * 
	 * @param id         unique id of the application to set
	 * @param state      state of the application to set
	 * @param appType    application type to set the application to
	 * @param summary    summary of the application to set
	 * @param reviewer   reviewer to set to the application
	 * @param confirmed  value to set processPaperwork to
	 * @param resolution resolution to set the application to
	 * @param notes      list notes to add to the application
	 * @throws IllegalArgumentException with message "Application cannot be
	 *                                  created." if any fields are invalid.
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
	 * Returns the resolution of the application
	 * 
	 * @return String representing the resolution of the application
	 */
	public String getResolution() {
		return resolution.toString();
	}

	/**
	 * Sets the resolution of the application. Throws an IllegalArgumentException if
	 * null when the state of the application is closed or waitlisted or if empty.
	 * 
	 * @param resolution the resolution to set application to
	 * @throws IllegalArgumentException with message "Application cannot be
	 *                                  created." if resolution is null for closed
	 *                                  or waitlisted states or if empty.
	 */
	private void setResolution(String resolution) {

	}

	/**
	 * Returns the application's type as a String
	 * 
	 * @return String representing the application's type
	 */
	public String getAppType() {
		return appType.toString();
	}

	/**
	 * Sets the application's type. Throws an IllegalArgumentException if input is
	 * null or empty.
	 * 
	 * @param appType the type to set the application to
	 * @throws IllegalArgumentException with message "Application cannot be
	 *                                  created." if input is null or empty
	 */
	private void setAppType(String appType) {
	}

	/**
	 * Returns the name of the state of the application
	 * 
	 * @return String that represents the name of the state of the application
	 */
	public String getStateName() {
		return state.toString();
	}

	/**
	 * Sets the application's state. Throws an IllegalArgumentException if input is
	 * empty or null.
	 * 
	 * @param state the state to set the application to
	 * @throws IllegalArgumentException with message "Application cannot be
	 *                                  created." if input is empty or null
	 */
	private void setState(String state) {
	}

	/**
	 * Returns the application id for an application.
	 * 
	 * @return integer representing application id for an application
	 */
	public int getAppId() {
		return appId;
	}

	/**
	 * Sets the application id for an application. If null or less than 1 an
	 * IllegalArgumentException is thrown.
	 * 
	 * @param appId the id of the application to set
	 * @throws IllegalArgumentException with message "Application cannot be
	 *                                  created." if input is null or less than 1
	 */
	private void setAppId(int appId) {
		this.appId = appId;
	}

	/**
	 * Returns the summary for an application.
	 * 
	 * @return String representing the summary for an application
	 */
	public String getSummary() {
		return summary;
	}

	/**
	 * Sets the summary for an application. If null or empty an
	 * IllegalArgumentException is thrown.
	 * 
	 * @param summary the summary to set for an application
	 * @throws IllegalArgumentException with message "Application cannot be
	 *                                  created." if input is null or empty
	 */
	private void setSummary(String summary) {
		this.summary = summary;
	}

	/**
	 * Returns the reviewer assigned to an application.
	 * 
	 * @return String representing reviewer for an application
	 */
	public String getReviewer() {
		return reviewer;
	}

	/**
	 * Sets a reviewer id to an application. If empty an IllegalArgumentException is
	 * thrown.
	 * 
	 * @param reviewer the id of the reviewer assigned to the application
	 * @throws IllegalArgumentException with message "Application cannot be
	 *                                  created." if input is empty
	 */
	private void setReviewer(String reviewer) {
		this.reviewer = reviewer;
	}

	/**
	 * Returns whether or not application is being processed or not.
	 * 
	 * @return true if application is processed, otherwise false
	 */
	public boolean isProcessed() {
		return processPaperwork;
	}

	/**
	 * Sets whether or not application paperwork is being processed or not. If null
	 * or true and if the application does not fit into the criteria: is old and the
	 * application is accepted in the interview, reference check and offer states or
	 * if an interview completed application in waitlist is reopened, an
	 * IllegalArgumentException is thrown.
	 * 
	 * @param processPaperwork true or false value to set processPaperwork to
	 * @throws IllegalArgumentException with message "Application cannot be
	 *                                  created." if input is null or if true and
	 *                                  application does not meet criteria above
	 */
	private void setProcessPaperwork(boolean processPaperwork) {
		this.processPaperwork = processPaperwork;
	}

	/**
	 * Returns the list of notes for an application
	 * 
	 * @return the list of notes for an application
	 */
	public ArrayList<String> getNotes() {
		return notes;
	}

	/**
	 * Sets the list of notes for an application. Throw an IllegalArgumentException
	 * if input is null or if any notes are null or empty.
	 * 
	 * @param notes the list of notes to set for an application
	 * @throws IllegalArgumentException with message "Application cannot be
	 *                                  created." if input is null or if any notes
	 *                                  are null or empty
	 */
	private void setNotes(ArrayList<String> notes) {
		this.notes = notes;
	}

	/**
	 * Returns a String representation of an application's notes that align with the
	 * correct file data format.
	 * 
	 * @return a String representation of an application's notes
	 */
	public String getNotesString() {
		return "";
	}

	/**
	 * Returns a String representation of an application that aligns with the
	 * correct file data format. Uses getNotesString() to correctly format notes
	 * list.
	 * 
	 * @return a String representation of an application
	 */
	@Override
	public String toString() {
		return "Application [appId=" + appId + ", summary=" + summary + ", reviewer=" + reviewer + ", processPaperwork="
				+ processPaperwork + ", notes=" + notes + ", resolution=" + resolution + "]";
	}

	/**
	 * Adds notes to the application's list of notes. If the note has contents the
	 * application's state is prepended to the note in brackets. If null or empty an
	 * IllegalArgumentException is thrown.
	 * 
	 * @param note the note to be added to the application's list of notes
	 * @throws IllegalArgumentException if note is empty of null
	 */
	private void addNote(String note) {

	}

	/**
	 * Sends a user command to the appropriate AppState.updateState() depending on
	 * what the current state of the application is. State and application are
	 * updated based on specified command. If the transition that the command causes
	 * is not appropriate for the current state an UnsupportedOperationException is
	 * thrown.
	 * 
	 * @param command specified command that the user inputs to initiate an edit on
	 *                an application
	 * @throws UnsupportedOperationException with message "Invalid information" if
	 *                                       the command input is not appropriate
	 *                                       for the current state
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

		/**
		 * Update the Application based on the given Command depending on specific
		 * abilities of an application in review state. An UnsupportedOperationException
		 * is thrown if the Command is not a valid action for the review state.
		 * 
		 * @param command Command describing the action that will update the
		 *                Application's state.
		 * @throws UnsupportedOperationException if the Command is not a valid action
		 *                                       for the review state.
		 */
		@Override
		public void updateState(Command command) {
			// TODO Auto-generated method stub

		}

		/**
		 * Returns the name of review state as a String.
		 * 
		 * @return the name of the review state as a String.
		 */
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

		/**
		 * Update the Application based on the given Command depending on specific
		 * abilities of an application in interview state. An UnsupportedOperationException
		 * is thrown if the Command is not a valid action for the interview state.
		 * 
		 * @param command Command describing the action that will update the
		 *                Application's state.
		 * @throws UnsupportedOperationException if the Command is not a valid action
		 *                                       for the interview state.
		 */
		@Override
		public void updateState(Command command) {
			// TODO Auto-generated method stub

		}
		
		/**
		 * Returns the name of interview state as a String.
		 * 
		 * @return the name of the interview state as a String.
		 */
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

		/**
		 * Update the Application based on the given Command depending on specific
		 * abilities of an application in reference check state. An UnsupportedOperationException
		 * is thrown if the Command is not a valid action for the reference check state.
		 * 
		 * @param command Command describing the action that will update the
		 *                Application's state.
		 * @throws UnsupportedOperationException if the Command is not a valid action
		 *                                       for the reference check state.
		 */
		@Override
		public void updateState(Command command) {
			// TODO Auto-generated method stub

		}

		/**
		 * Returns the name of reference check state as a String.
		 * 
		 * @return the name of the reference check state as a String.
		 */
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

		/**
		 * Update the Application based on the given Command depending on specific
		 * abilities of an application in offer state. An UnsupportedOperationException
		 * is thrown if the Command is not a valid action for the offer state.
		 * 
		 * @param command Command describing the action that will update the
		 *                Application's state.
		 * @throws UnsupportedOperationException if the Command is not a valid action
		 *                                       for the offer state.
		 */
		@Override
		public void updateState(Command command) {
			// TODO Auto-generated method stub

		}
		
		/**
		 * Returns the name of offer state as a String.
		 * 
		 * @return the name of the offer state as a String.
		 */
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

		/**
		 * Update the Application based on the given Command depending on specific
		 * abilities of an application in wait list state. An UnsupportedOperationException
		 * is thrown if the Command is not a valid action for the wait list state.
		 * 
		 * @param command Command describing the action that will update the
		 *                Application's state.
		 * @throws UnsupportedOperationException if the Command is not a valid action
		 *                                       for the wait list state.
		 */
		@Override
		public void updateState(Command command) {
			// TODO Auto-generated method stub

		}

		/**
		 * Returns the name of wait list state as a String.
		 * 
		 * @return the name of the wait list state as a String.
		 */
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

		/**
		 * Update the Application based on the given Command depending on specific
		 * abilities of an application in closed state. An UnsupportedOperationException
		 * is thrown if the Command is not a valid action for the closed state.
		 * 
		 * @param command Command describing the action that will update the
		 *                Application's state.
		 * @throws UnsupportedOperationException if the Command is not a valid action
		 *                                       for the closed state.
		 */
		@Override
		public void updateState(Command command) {
			// TODO Auto-generated method stub

		}

		/**
		 * Returns the name of closed state as a String.
		 * 
		 * @return the name of the closed state as a String.
		 */
		@Override
		public String getStateName() {
			// TODO Auto-generated method stub
			return null;
		}

	}
}
