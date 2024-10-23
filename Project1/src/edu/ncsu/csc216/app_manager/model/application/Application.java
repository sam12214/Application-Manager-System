package edu.ncsu.csc216.app_manager.model.application;

import java.util.ArrayList;

import edu.ncsu.csc216.app_manager.model.command.Command;
import edu.ncsu.csc216.app_manager.model.command.Command.CommandValue;
import edu.ncsu.csc216.app_manager.model.command.Command.Resolution;

//TODO: update throws in state concrete classes for IAE

/**
 * Represents and keeps track of information relating to applications. Holds
 * information for application id, summary, reviewer, notes, resolution, state,
 * application type, and whether paperwork required is processed or not.
 * Provides functionality for setting and retrieving fields and representing
 * applications and notes as Strings. Additionally allows clients to update
 * applications with commands from Command class. Represents context class for
 * the application manager's FSM. Holds AppState interface and all state
 * concrete classes that implement AppState. Contains an enumeration
 * representing the application type.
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

	/** whether or not paperwork required is processed */
	private boolean processPaperwork;

	/** the notes for an application */
	private ArrayList<String> notes;

	/** the resolution of an application */
	private Resolution resolution;

	/** the current state an application is in */
	private AppState state;

	/** represents the review state */
	private final AppState reviewState = new ReviewState();

	/** represents the interview state */
	private final AppState interviewState = new InterviewState();

	/** represents the reference check state */
	private final AppState refChkState = new RefChkState();

	/** represents the offer state */
	private final AppState offerState = new OfferState();

	/** represents the wait list state */
	private final AppState waitlistState = new WaitlistState();

	/** represents the closed state */
	private final AppState closedState = new ClosedState();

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
		if (appType == null) {
			throw new IllegalArgumentException("Application cannot be created.");
		}

		this.state = reviewState;

		setAppId(id);
		setSummary(summary);
		addNote(note);
		this.appType = appType;

		this.reviewer = null;
		this.processPaperwork = false;
		this.resolution = null;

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
		setState(state);

		setAppType(appType);

		if (this.state instanceof InterviewState || this.state instanceof RefChkState
				|| this.state instanceof OfferState) {
			if (this.appType == AppType.NEW) {
				throw new IllegalArgumentException("Application cannot be created.");
			}
		}

		if (this.state instanceof WaitlistState || this.state instanceof ClosedState) {
			if (resolution == null || resolution.equals("")) {
				throw new IllegalArgumentException("Application cannot be created.");
			}
		}

		setResolution(resolution);

		if (this.appType == AppType.NEW && this.resolution == Resolution.INTCOMPLETED) {
			throw new IllegalArgumentException("Application cannot be created.");
		}

		if ((this.state instanceof ReviewState || this.state instanceof InterviewState) && this.appType == AppType.OLD
				&& this.resolution != null) {
			throw new IllegalArgumentException("Application cannot be created.");
		}

		if ((this.state instanceof RefChkState || this.state instanceof WaitlistState)
				&& this.resolution == Resolution.REFCHKCOMPLETED) {
			throw new IllegalArgumentException("Application cannot be created.");
		}

		if (this.resolution == Resolution.INTCOMPLETED && this.state instanceof WaitlistState
				&& (reviewer == null || "".equals(reviewer))) {
			throw new IllegalArgumentException("Application cannot be created.");
		}

		if (this.state instanceof InterviewState || this.state instanceof RefChkState
				|| this.state instanceof OfferState) {
			if (reviewer == null || "".equals(reviewer)) {
				throw new IllegalArgumentException("Application cannot be created.");
			}
		} else if (this.state instanceof ReviewState) {
			if (!(reviewer == null || "".equals(reviewer))) {
				throw new IllegalArgumentException("Application cannot be created.");
			}
		}

		setReviewer(reviewer);

		/** TODO: error checking */
		setProcessPaperwork(confirmed);

		if (this.state instanceof RefChkState) {
			if (!isProcessed()) {
				throw new IllegalArgumentException("Application cannot be created.");
			}
		} else if ((this.state instanceof InterviewState || this.state instanceof ReviewState) && isProcessed()) {
			throw new IllegalArgumentException("Application cannot be created.");
		} else if ((this.state instanceof WaitlistState || this.state instanceof ClosedState)
				&& this.appType == AppType.NEW && isProcessed()) {
			throw new IllegalArgumentException("Application cannot be created.");
		}

		setAppId(id);
		setSummary(summary);
		setNotes(notes);
	}

	/**
	 * Returns the resolution of the application
	 * 
	 * @return String representing the resolution of the application
	 */
	public String getResolution() {
		if (resolution == Resolution.INTCOMPLETED) {
			return Command.R_INTCOMPLETED;
		} else if (resolution == Resolution.OFFERCOMPLETED) {
			return Command.R_OFFERCOMPLETED;
		} else if (resolution == Resolution.REFCHKCOMPLETED) {
			return Command.R_REFCHKCOMPLETED;
		} else if (resolution == Resolution.REVCOMPLETED) {
			return Command.R_REVCOMPLETED;
		}

		return null;
	}

	/**
	 * Sets the resolution of the application. Throws an IllegalArgumentException if
	 * invalid (not null, ReviewCompleted, InterviewCompleted,
	 * ReferenceCheckCompleted, or OfferCompleted).
	 * 
	 * @param resolution the resolution to set application to
	 * @throws IllegalArgumentException with message "Application cannot be
	 *                                  created." if invalid
	 */
	private void setResolution(String resolution) {
		if (resolution == null || "".equals(resolution)) {
			this.resolution = null;
		} else if (resolution.equals(Command.R_REVCOMPLETED)) {
			this.resolution = Resolution.REVCOMPLETED;
		} else if (resolution.equals(Command.R_REFCHKCOMPLETED)) {
			this.resolution = Resolution.REFCHKCOMPLETED;
		} else if (resolution.equals(Command.R_OFFERCOMPLETED)) {
			this.resolution = Resolution.OFFERCOMPLETED;
		} else if (resolution.equals(Command.R_INTCOMPLETED)) {
			this.resolution = Resolution.INTCOMPLETED;
		} else {
			throw new IllegalArgumentException("Application cannot be created.");
		}
	}

	/**
	 * Returns the application's type as a String
	 * 
	 * @return String representing the application's type
	 */
	public String getAppType() {
		if (appType == AppType.HIRED) {
			return A_HIRED;
		} else if (appType == AppType.NEW) {
			return A_NEW;
		} else {
			return A_OLD;
		}
	}

	/**
	 * Sets the application's type. Throws an IllegalArgumentException if input is
	 * null or empty or invalid (not New or Old).
	 * 
	 * @param appType the type to set the application to
	 * @throws IllegalArgumentException with message "Application cannot be
	 *                                  created." if input is null or empty or
	 *                                  invalid
	 */
	private void setAppType(String appType) {
		if (appType == null || appType.equals("")) {
			throw new IllegalArgumentException("Application cannot be created.");
		}

		if (appType.equals(A_NEW)) {
			this.appType = AppType.NEW;
		} else if (appType.equals(A_OLD)) {
			this.appType = AppType.OLD;
		} else if (appType.equals(A_HIRED)) {
			this.appType = AppType.HIRED;
		} else {
			throw new IllegalArgumentException("Application cannot be created.");
		}
	}

	/**
	 * Returns the name of the state of the application
	 * 
	 * @return String that represents the name of the state of the application
	 */
	public String getStateName() {
		return state.getStateName();
	}

	/**
	 * Sets the application's state. Throws an IllegalArgumentException if input is
	 * empty or null or invalid (not Review, Interview, Waitlist, RefCheck, Offer,
	 * or Closed).
	 * 
	 * @param state the state to set the application to
	 * @throws IllegalArgumentException with message "Application cannot be
	 *                                  created." if input is empty or null or
	 *                                  invalid
	 */
	private void setState(String state) {
		if (state == null || state.equals("")) {
			throw new IllegalArgumentException("Application cannot be created.");
		}

		if (state.equals(REVIEW_NAME)) {
			this.state = reviewState;
		} else if (state.equals(INTERVIEW_NAME)) {
			this.state = interviewState;
		} else if (state.equals(WAITLIST_NAME)) {
			this.state = waitlistState;
		} else if (state.equals(REFCHK_NAME)) {
			this.state = refChkState;
		} else if (state.equals(OFFER_NAME)) {
			this.state = offerState;
		} else if (state.equals(CLOSED_NAME)) {
			this.state = closedState;
		} else {
			throw new IllegalArgumentException("Application cannot be created.");
		}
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
	 * Sets the application id for an application. If less than 1 an
	 * IllegalArgumentException is thrown.
	 * 
	 * @param appId the id of the application to set
	 * @throws IllegalArgumentException with message "Application cannot be
	 *                                  created." if input is less than 1
	 */
	private void setAppId(int appId) {
		if (appId < 1) {
			throw new IllegalArgumentException("Application cannot be created.");
		}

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
		if (summary == null || summary.equals("")) {
			throw new IllegalArgumentException("Application cannot be created.");
		}

		this.summary = summary;
	}

	/**
	 * Returns the reviewer assigned to an application.
	 * 
	 * @return String representing reviewer for an application
	 */
	public String getReviewer() {
//		if(reviewer == null) {
//			return "";
//		}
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
		if (reviewer == null || "".equals(reviewer)) {
			this.reviewer = null;
		} else {
			this.reviewer = reviewer;
		}
//		else if (reviewer.equals("")) {
//			throw new IllegalArgumentException("Application cannot be created.");
//		}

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
	 * if input is null or there is less than one note.
	 * 
	 * @param notes the list of notes to set for an application
	 * @throws IllegalArgumentException with message "Application cannot be
	 *                                  created." if input is null or there is less
	 *                                  than one note
	 */
	private void setNotes(ArrayList<String> notes) {
		if (notes == null || notes.size() < 1) {
			throw new IllegalArgumentException("Application cannot be created.");
		}

		this.notes = notes;
	}

	/**
	 * Returns a String representation of an application's notes that align with the
	 * correct file data format.
	 * 
	 * @return a String representation of an application's notes
	 */
	public String getNotesString() {
		String notesString = "";

		for (int i = 0; i < notes.size(); i++) {
//			if (i == notes.size() - 1) {
//				notesString += "-" + notes.get(i);
//			} else {
//				notesString += "-" + notes.get(i) + "\n";
//			}
			notesString += "-" + notes.get(i) + "\n";

		}

		return notesString;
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

		String resolutionString = "";
		if (resolution != null) {
			resolutionString += getResolution();
		}

		return "*" + getAppId() + "," + getStateName() + "," + getAppType() + "," + getSummary() + "," + getReviewer()
				+ "," + isProcessed() + "," + resolutionString + "\n" + getNotesString();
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
		if (note == null || note.equals("")) {
			throw new IllegalArgumentException();
		}

		if (notes == null) {
			notes = new ArrayList<String>();
		}

		notes.add("[" + getStateName() + "] " + note);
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
		state.updateState(command);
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
			CommandValue c = command.getCommand();
			String reviewerId = command.getReviewerId();

			if (c == CommandValue.ACCEPT) {
				setReviewer(reviewerId);
				state = interviewState;
				setAppType(A_OLD);
			} else if (c == CommandValue.REJECT) {
				setReviewer(reviewerId);
				setResolution(Command.R_REVCOMPLETED);
				state = closedState;
			} else if (c == CommandValue.STANDBY && appType == AppType.NEW) {
				setReviewer(reviewerId);
				setResolution(Command.R_REVCOMPLETED);
				state = waitlistState;
			} else {
				throw new UnsupportedOperationException();
			}

			addNote(command.getNote());
		}

		/**
		 * Returns the name of review state as a String.
		 * 
		 * @return the name of the review state as a String.
		 */
		@Override
		public String getStateName() {
			return REVIEW_NAME;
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
		 * abilities of an application in interview state. An
		 * UnsupportedOperationException is thrown if the Command is not a valid action
		 * for the interview state.
		 * 
		 * @param command Command describing the action that will update the
		 *                Application's state.
		 * @throws UnsupportedOperationException if the Command is not a valid action
		 *                                       for the interview state.
		 */
		@Override
		public void updateState(Command command) {
			CommandValue c = command.getCommand();
			String reviewer = command.getReviewerId();

			if (c == CommandValue.ACCEPT) {
				if (reviewer != null) {
					setReviewer(reviewer);
				}
				state = refChkState;
				setProcessPaperwork(true);
			} else if (c == CommandValue.REJECT) {
				setReviewer(reviewer);
				setResolution(Command.R_INTCOMPLETED);
				state = closedState;
			} else if (c == CommandValue.STANDBY) {
				setReviewer(reviewer);
				setResolution(Command.R_INTCOMPLETED);
				state = waitlistState;
			} else {
				throw new UnsupportedOperationException();
			}

			addNote(command.getNote());
		}

		/**
		 * Returns the name of interview state as a String.
		 * 
		 * @return the name of the interview state as a String.
		 */
		@Override
		public String getStateName() {
			return INTERVIEW_NAME;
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
		 * abilities of an application in reference check state. An
		 * UnsupportedOperationException is thrown if the Command is not a valid action
		 * for the reference check state.
		 * 
		 * @param command Command describing the action that will update the
		 *                Application's state.
		 * @throws UnsupportedOperationException if the Command is not a valid action
		 *                                       for the reference check state.
		 */
		@Override
		public void updateState(Command command) {
			CommandValue c = command.getCommand();
			String reviewer = command.getReviewerId();

			if (c == CommandValue.ACCEPT) {
				if (reviewer != null) {
					setReviewer(reviewer);
				}
				state = offerState;
			} else if (c == CommandValue.REJECT) {
				setReviewer(reviewer);
				setResolution(Command.R_REFCHKCOMPLETED);
				state = closedState;
			} else {
				throw new UnsupportedOperationException();
			}

			addNote(command.getNote());
		}

		/**
		 * Returns the name of reference check state as a String.
		 * 
		 * @return the name of the reference check state as a String.
		 */
		@Override
		public String getStateName() {
			return REFCHK_NAME;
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
			CommandValue c = command.getCommand();
			String reviewer = command.getReviewerId();

			if (c == CommandValue.ACCEPT) {
				if (reviewer != null) {
					setReviewer(reviewer);
				}
				setAppType(A_HIRED);
				setResolution(Command.R_OFFERCOMPLETED);
				state = closedState;
			} else if (c == CommandValue.REJECT) {
				setResolution(Command.R_OFFERCOMPLETED);
				state = closedState;
				setReviewer(reviewer);
			} else {
				throw new UnsupportedOperationException();
			}

			addNote(command.getNote());
		}

		/**
		 * Returns the name of offer state as a String.
		 * 
		 * @return the name of the offer state as a String.
		 */
		@Override
		public String getStateName() {
			return OFFER_NAME;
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
		 * abilities of an application in wait list state. An
		 * UnsupportedOperationException is thrown if the Command is not a valid action
		 * for the wait list state.
		 * 
		 * @param command Command describing the action that will update the
		 *                Application's state.
		 * @throws UnsupportedOperationException if the Command is not a valid action
		 *                                       for the wait list state.
		 */
		@Override
		public void updateState(Command command) {
			CommandValue c = command.getCommand();

			if (c == CommandValue.REOPEN) {
				if (getResolution() == Command.R_INTCOMPLETED) {
					if (command.getReviewerId() != null) {
						setReviewer(command.getReviewerId());
					}
					state = refChkState;
					setProcessPaperwork(true);
					setResolution(null);
				} else if (getResolution() == Command.R_REVCOMPLETED && getAppType() == A_NEW) {
					setAppType(A_OLD);
					state = reviewState;
					setResolution(null);
				}
			} else {
				throw new UnsupportedOperationException();
			}

			addNote(command.getNote());
		}

		/**
		 * Returns the name of wait list state as a String.
		 * 
		 * @return the name of the wait list state as a String.
		 */
		@Override
		public String getStateName() {
			return WAITLIST_NAME;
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
			CommandValue c = command.getCommand();

			if (c == CommandValue.REOPEN) {
				if (getAppType() == A_NEW && getResolution() == Command.R_REVCOMPLETED) {
					setAppType(A_OLD);
					state = reviewState;
					setResolution(null);
				}
			} else {
				throw new UnsupportedOperationException();
			}

			addNote(command.getNote());
		}

		/**
		 * Returns the name of closed state as a String.
		 * 
		 * @return the name of the closed state as a String.
		 */
		@Override
		public String getStateName() {
			return CLOSED_NAME;
		}

	}
}
