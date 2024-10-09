package edu.ncsu.csc216.app_manager.model.command;

/**
 * Holds information about user commands that would lead to a change in
 * transition for an application. Contains enumerations for commands and
 * resolutions used for applications. Provides functionality for creating
 * commands so they can used for applications. Also provides functionality for
 * retrieving information about commands and applications. Holds information for
 * reviewer id, note, command, and resolutions.
 * 
 * @author Sam Brown
 */
public class Command {

	/** */
	public static final String R_REVCOMPLETED = "ReviewCompleted";

	/** */
	public static final String R_INTCOMPLETED = "InterviewCompleted";

	/** */
	public static final String R_REFCHKCOMPLETED = "ReferenceCheckCompleted";

	/** */
	public static final String R_OFFERCOMPLETED = "OfferCompleted";

	/** */
	private String reviewerId;

	/** */
	private String note;

	/** */
	private CommandValue c;

	/** */
	private Resolution resolution;

	/**
	 * TODO
	 */
	public Command(CommandValue c, String reviewId, Resolution r, String note) {

	}

	/**
	 *
	 * @return
	 */
	public CommandValue getCommand() {
		return c;
	}

	/**
	 * 
	 * @return
	 */
	public String getReviewerId() {
		return "";
	}

	/**
	 * 
	 * @return
	 */
	public Resolution getResolution() {
		return resolution;
	}

	/**
	 * 
	 * @return
	 */
	public String getNote() {
		return "";
	}

	/**
	 * Represents the four possible commands a user can make for an application.
	 * Contained in Command class.
	 */
	public enum CommandValue {
		ACCEPT, REJECT, STANDBY, REOPEN
	}

	/**
	 * Represents the four possible ways a user can resolve an application.
	 * Contained in Command class.
	 */
	public enum Resolution {
		REVCOMPLETED, INTCOMPLETED, REFCHKCOMPLETED, OFFERCOMPLETED
	}

}
