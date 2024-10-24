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

	/** Represents the review completed resolution */
	public static final String R_REVCOMPLETED = "ReviewCompleted";

	/** Represents the interview completed resolution */
	public static final String R_INTCOMPLETED = "InterviewCompleted";

	/** Represents the reference check completed resolution */
	public static final String R_REFCHKCOMPLETED = "ReferenceCheckCompleted";

	/** Represents the offer completed resolution */
	public static final String R_OFFERCOMPLETED = "OfferCompleted";

	/** the reviewer id for the reviewer that is assigned to an application */
	private String reviewerId;

	/** note for each user command decision */
	private String note;

	/** the command a user makes */
	private CommandValue c;

	/** the resolution of the application */
	private Resolution resolution;

	/**
	 * Constructs a command object with information for the user command value, the
	 * reviewer id, application resolution, and note. Not all fields need to have
	 * information for all command values. If the CommandValue is null, reviewerID
	 * is null or empty when CommandValue is ACCEPT, resolution is null when
	 * CommandValue is STANDBY or REJECT, or the note is null an
	 * IllegalArgumentException is thrown.
	 * 
	 * @param c          the CommandValue representing the users actions on the
	 *                   application
	 * @param reviewerId the id of the reviewer assigned to the application
	 * @param r          the resolution of the application
	 * @param note       the note for the application at the current state
	 * @throws IllegalArgumentException with message "Invalid information" if any
	 *                                  fields are invalid as specified above.
	 */
	public Command(CommandValue c, String reviewerId, Resolution r, String note) {
		if (c == null) {
			throw new IllegalArgumentException("Invalid information.");
		}
		if (note == null || "".equals(note)) {
			throw new IllegalArgumentException("Invalid information.");
		}
		if ((reviewerId == null || "".equals(reviewerId)) && c == CommandValue.ACCEPT) {
			throw new IllegalArgumentException("Invalid information.");
		}
		if ((c == CommandValue.STANDBY || c == CommandValue.REJECT) && r == null) {
			throw new IllegalArgumentException("Invalid information.");
		}

		this.c = c;
		this.reviewerId = reviewerId;
		this.resolution = r;
		this.note = note;

	}

	/**
	 * Returns the CommandValue of the Command.
	 *
	 * @return a CommandValue representing one of the four user commands
	 */
	public CommandValue getCommand() {
		return c;
	}

	/**
	 * Returns the reviewer id of the reviewer associated with the Command.
	 * 
	 * @return String representing the reviewer id
	 */
	public String getReviewerId() {
		return reviewerId;
	}

	/**
	 * Returns the resolution of the application associated with the Command.
	 * 
	 * @return a Resolution representing one of the four application resolutions
	 */
	public Resolution getResolution() {
		return resolution;
	}

	/**
	 * Returns the note of the Command
	 * 
	 * @return String representing the note of the Command
	 */
	public String getNote() {
		return note;
	}

	/**
	 * Represents the four possible commands a user can make for an application.
	 * Contained in Command class.
	 */
	public enum CommandValue {
		
		/** Accept user action */
		ACCEPT, 
		
		/** Reject user action */
		REJECT, 
		
		/** Standby user action */
		STANDBY, 
		
		/** Reopen user action */
		REOPEN
	}

	/**
	 * Represents the four possible ways a user can resolve an application.
	 * Contained in Command class.
	 */
	public enum Resolution {
		
		/** Review completed resolution */
		REVCOMPLETED, 
		
		/** Interview completed resolution */
		INTCOMPLETED, 
		
		/** Reference check completed resolution */
		REFCHKCOMPLETED, 
		
		/** Offer completed resolution */
		OFFERCOMPLETED
	}

}
