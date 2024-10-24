package edu.ncsu.csc216.app_manager.model.application;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.ArrayList;

import org.junit.jupiter.api.Test;

import edu.ncsu.csc216.app_manager.model.application.Application.AppType;
import edu.ncsu.csc216.app_manager.model.command.Command;
import edu.ncsu.csc216.app_manager.model.command.Command.CommandValue;
import edu.ncsu.csc216.app_manager.model.command.Command.Resolution;

/**
 * Tests for Application class and inner classes.
 */
class ApplicationTest {

	/**
	 * Test method for
	 * {@link edu.ncsu.csc216.app_manager.model.application.Application#Application(int, edu.ncsu.csc216.app_manager.model.application.Application.AppType, java.lang.String, java.lang.String)}.
	 */
	@Test
	public void testApplicationShortenedConstructor() {
		Application a = new Application(1, AppType.NEW, "summary", "note");
		assertEquals(1, a.getAppId());
		assertEquals(Application.A_NEW, a.getAppType());
		assertEquals("summary", a.getSummary());
		assertEquals("-[Review] note\n", a.getNotesString());

		Exception e1 = assertThrows(IllegalArgumentException.class, () -> new Application(1, null, "summary", "note"));
		assertEquals("Application cannot be created.", e1.getMessage());

	}

	/**
	 * Test method for
	 * {@link edu.ncsu.csc216.app_manager.model.application.Application#Application(int, java.lang.String, java.lang.String, java.lang.String, java.lang.String, boolean, java.lang.String, java.util.ArrayList)}.
	 */
	@Test
	public void testApplicationFullConstructor() {
		ArrayList<String> notes1 = new ArrayList<String>();
		notes1.add("[Review] note 1");
		Application a = new Application(1, "Review", "New", "summary", "", false, "", notes1);

		assertEquals(1, a.getAppId());
		assertEquals(Application.REVIEW_NAME, a.getStateName());
		assertEquals(Application.A_NEW, a.getAppType());
		assertEquals("summary", a.getSummary());
		assertNull(a.getReviewer());
		assertFalse(a.isProcessed());
		assertNull(a.getResolution());
		assertEquals("-[Review] note 1\n", a.getNotesString());
		assertEquals(notes1, a.getNotes());

		ArrayList<String> notes2 = new ArrayList<String>();
		notes2.add("[Review] note 1");
		notes2.add("[Interview] note 2");
		Application a2 = new Application(5, "Interview", "Old", "summary", "reviewer", false, "", notes2);

		assertEquals(5, a2.getAppId());
		assertEquals(Application.INTERVIEW_NAME, a2.getStateName());
		assertEquals(Application.A_OLD, a2.getAppType());
		assertEquals("summary", a2.getSummary());
		assertEquals("reviewer", a2.getReviewer());
		assertFalse(a2.isProcessed());
		assertNull(a2.getResolution());
		assertEquals("-[Review] note 1\n" + "-[Interview] note 2\n", a2.getNotesString());
		assertEquals(notes2, a2.getNotes());

		notes2.add("[RefCheck] note 3");
		Exception e1 = assertThrows(IllegalArgumentException.class,
				() -> new Application(1, "RefCheck", "Old", "summary", "", true, "", notes2));
		assertEquals("Application cannot be created.", e1.getMessage());

		ArrayList<String> notes3 = new ArrayList<String>();
		notes3.add("[Review] note 1");
		Application a3 = new Application(42, "Closed", "Old", "summary", "", false, "InterviewCompleted", notes3);

		assertNull(a3.getReviewer());
		assertEquals(42, a3.getAppId());
		assertEquals(Application.CLOSED_NAME, a3.getStateName());
		assertEquals(Application.A_OLD, a3.getAppType());
		assertEquals("summary", a3.getSummary());
		assertNull(a3.getReviewer());
		assertFalse(a3.isProcessed());
		assertEquals("InterviewCompleted", a3.getResolution());
		assertEquals("-[Review] note 1\n", a3.getNotesString());
	}

	/**
	 * Test method for
	 * {@link edu.ncsu.csc216.app_manager.model.application.Application#getNotesString()}.
	 */
	@Test
	public void testGetNotesString() {
		ArrayList<String> notes = new ArrayList<String>();
		notes.add("[Review] Note 1\r\n"
				+ "that goes on a new line");
		Application a = new Application(1, "Review", "New", "summary", "", false, "", notes);
		
		assertEquals("-[Review] Note 1\r\n"
				+ "that goes on a new line\n", a.getNotesString());
		
		
	}

	/**
	 * Test method for
	 * {@link edu.ncsu.csc216.app_manager.model.application.Application#toString()}.
	 */
	@Test
	public void testToString() {
		ArrayList<String> notes = new ArrayList<String>();
		notes.add("[Review] Note 1\r\n"
				+ "that goes on a new line");
		Application a = new Application(1, "Review", "New", "summary", "", false, "", notes);
		
		assertEquals("*1,Review,New,summary,null,false,\n"
				+ "-[Review] Note 1\r\n"
				+ "that goes on a new line\n", a.toString());
	}

	/**
	 * Test method for
	 * {@link edu.ncsu.csc216.app_manager.model.application.Application#update(edu.ncsu.csc216.app_manager.model.command.Command)}.
	 */
	@Test
	public void testFSM() {
		ArrayList<String> notes = new ArrayList<String>();
		notes.add("[Review] note 1");
		Application a = new Application(1, "Review", "New", "summary", "", false, "", notes);

		assertEquals(Application.REVIEW_NAME, a.getStateName());

		Command c1 = new Command(CommandValue.ACCEPT, "reviewer", null, "note 2");

		a.update(c1);

		assertEquals(Application.INTERVIEW_NAME, a.getStateName());
		assertEquals("reviewer", a.getReviewer());

		Command c2 = new Command(CommandValue.STANDBY, null, Resolution.INTCOMPLETED, "note 3");

		a.update(c2);

		assertEquals(Application.WAITLIST_NAME, a.getStateName());
		assertNull(a.getReviewer());

		Command c3 = new Command(CommandValue.REOPEN, null, null, "note 4");

		a.update(c3);

		assertEquals(Application.REFCHK_NAME, a.getStateName());
		assertNull(a.getReviewer());
		assertTrue(a.isProcessed());

		Command c4 = new Command(CommandValue.ACCEPT, "reviewer", null, "note 5");

		a.update(c4);

		assertEquals(Application.OFFER_NAME, a.getStateName());
		assertEquals("reviewer", a.getReviewer());
		assertTrue(a.isProcessed());

		Command c5 = new Command(CommandValue.REJECT, a.getReviewer(), Resolution.OFFERCOMPLETED, "note 6");

		a.update(c5);

		assertEquals(Application.CLOSED_NAME, a.getStateName());
		assertEquals(Command.R_OFFERCOMPLETED, a.getResolution());

	}

	/**
	 * Tests ReviewC FSM pathway
	 */
	@Test
	public void testReviewC() {
		ArrayList<String> notes = new ArrayList<String>();
		notes.add("[Review] note 1");
		Application a = new Application(1, "Review", "New", "summary", "", false, "", notes);

		assertEquals(Application.REVIEW_NAME, a.getStateName());
		assertNull(a.getReviewer());
		assertFalse(a.isProcessed());
		assertNull(a.getResolution());

		Command c = new Command(CommandValue.REJECT, null, Resolution.REVCOMPLETED, "note 2");

		a.update(c);

		assertEquals(Application.CLOSED_NAME, a.getStateName());
		assertNull(a.getReviewer());
		assertFalse(a.isProcessed());
		assertEquals("ReviewCompleted", a.getResolution());
	}

	/**
	 * Tests InterviewA FSM pathway
	 */
	@Test
	public void testInterviewA() {
		ArrayList<String> notes = new ArrayList<String>();
		notes.add("[Review] note 1");
		Application a = new Application(1, "Review", "New", "summary", "", false, "", notes);

		assertEquals(Application.REVIEW_NAME, a.getStateName());

		Command c = new Command(CommandValue.ACCEPT, "1", null, "note 2");

		a.update(c);

		assertEquals(Application.INTERVIEW_NAME, a.getStateName());

		Command c2 = new Command(CommandValue.ACCEPT, "1", null, "note 3");

		a.update(c2);

		assertEquals(Application.REFCHK_NAME, a.getStateName());
		assertTrue(a.isProcessed());
	}

	/**
	 * Tests OfferA FSM pathway
	 */
	@Test
	public void testOfferA() {
		ArrayList<String> notes = new ArrayList<String>();
		notes.add("[Review] note 1");
		Application a = new Application(1, "Review", "New", "summary", "", false, "", notes);

		assertEquals(Application.REVIEW_NAME, a.getStateName());

		Command c = new Command(CommandValue.ACCEPT, "1", null, "note 2");

		a.update(c);

		assertEquals(Application.INTERVIEW_NAME, a.getStateName());
		assertEquals("1", a.getReviewer());

		Command c2 = new Command(CommandValue.ACCEPT, "1", null, "note 3");

		a.update(c2);

		assertEquals(Application.REFCHK_NAME, a.getStateName());
		assertTrue(a.isProcessed());

		Command c3 = new Command(CommandValue.ACCEPT, "1", null, "note 4");

		a.update(c3);

		assertEquals(Application.OFFER_NAME, a.getStateName());

		Command c4 = new Command(CommandValue.ACCEPT, "1", Resolution.OFFERCOMPLETED, "note 5");

		a.update(c4);

		assertEquals(Application.CLOSED_NAME, a.getStateName());

	}

	/**
	 * Tests ClosedA FSM pathway
	 */
	@Test
	public void testClosedA() {
		ArrayList<String> notes = new ArrayList<String>();
		notes.add("[Review] note 1");
		Application a = new Application(1, "Review", "New", "summary", "", false, "", notes);

		assertEquals(Application.REVIEW_NAME, a.getStateName());

		Command c = new Command(CommandValue.REJECT, null, Resolution.REVCOMPLETED, "note 2");

		a.update(c);

		assertEquals(Application.CLOSED_NAME, a.getStateName());
		assertEquals(Application.A_NEW, a.getAppType());

		Command c2 = new Command(CommandValue.REOPEN, null, null, "note 3");

		a.update(c2);

		assertEquals(Application.REVIEW_NAME, a.getStateName());
		assertEquals(Application.A_OLD, a.getAppType());
	}

	/**
	 * Tests WaitlistB FSM pathway
	 */
	@Test
	public void testWaitlistB() {
		ArrayList<String> notes = new ArrayList<String>();
		notes.add("[Review] note 1");
		Application a = new Application(1, "Review", "New", "summary", "", false, "", notes);

		assertEquals(Application.REVIEW_NAME, a.getStateName());

		Command c = new Command(CommandValue.STANDBY, null, Resolution.REVCOMPLETED, "note 2");

		a.update(c);

		assertEquals("ReviewCompleted", a.getResolution());
		assertEquals(Application.WAITLIST_NAME, a.getStateName());

		Command c2 = new Command(CommandValue.REOPEN, null, null, "note 3");

		a.update(c2);

		assertEquals(Application.REVIEW_NAME, a.getStateName());
		assertEquals(Application.A_OLD, a.getAppType());
		assertNull(a.getResolution());
	}

	/**
	 * Tests ReferenceCheckB FSM pathway
	 */
	@Test
	public void testReferenceCheckB() {
		ArrayList<String> notes = new ArrayList<String>();
		notes.add("[Review] note 1");
		Application a = new Application(1, "Review", "New", "summary", "", false, "", notes);

		assertEquals(Application.REVIEW_NAME, a.getStateName());

		Command c1 = new Command(CommandValue.ACCEPT, "reviewer", null, "note 2");

		a.update(c1);

		assertEquals(Application.INTERVIEW_NAME, a.getStateName());
		assertEquals("reviewer", a.getReviewer());

		Command c2 = new Command(CommandValue.ACCEPT, "reviewer", null, "note 3");

		a.update(c2);

		assertEquals(Application.REFCHK_NAME, a.getStateName());
		assertEquals("reviewer", a.getReviewer());
		assertTrue(a.isProcessed());

		Command c3 = new Command(CommandValue.REJECT, null, Resolution.REFCHKCOMPLETED, "note 4");

		a.update(c3);

		assertEquals(Application.CLOSED_NAME, a.getStateName());
		assertNull(a.getReviewer());
		assertEquals("ReferenceCheckCompleted", a.getResolution());

	}

}
