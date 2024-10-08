package edu.ncsu.csc216.app_manager.model.command;

/**
 * 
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
	 * TODO: class level
	 */
	public enum CommandValue { ACCEPT, REJECT, STANDBY, REOPEN }

	/**
	 * TODO: class level
	 */
	public enum Resolution { REVCOMPLETED, INTCOMPLETED, REFCHKCOMPLETED, OFFERCOMPLETED }

	
	
}
