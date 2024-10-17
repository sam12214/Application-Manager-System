package edu.ncsu.csc216.app_manager.model.command;


import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

import edu.ncsu.csc216.app_manager.model.command.Command.CommandValue;
import edu.ncsu.csc216.app_manager.model.command.Command.Resolution;

/**
 * Tests for Command class
 */
class CommandTest {

	/**
	 * Test method for
	 * {@link edu.ncsu.csc216.app_manager.model.command.Command#Command(edu.ncsu.csc216.app_manager.model.command.Command.CommandValue, java.lang.String, edu.ncsu.csc216.app_manager.model.command.Command.Resolution, java.lang.String)}.
	 */
	@Test
	public void testCommand() {
		Command c = new Command(CommandValue.ACCEPT, "1", Resolution.REVCOMPLETED, "note 1");

		assertEquals(CommandValue.ACCEPT, c.getCommand());
		assertEquals("1", c.getReviewerId());
		assertEquals(Resolution.REVCOMPLETED, c.getResolution());
		assertEquals("note 1", c.getNote());

		Exception e1 = assertThrows(IllegalArgumentException.class,
				() -> new Command(null, "1", Resolution.REVCOMPLETED, "note 1"));
		assertEquals("Invalid information.", e1.getMessage());

		Exception e2 = assertThrows(IllegalArgumentException.class,
				() -> new Command(CommandValue.ACCEPT, "1", Resolution.REVCOMPLETED, null));
		assertEquals("Invalid information.", e2.getMessage());

		Exception e3 = assertThrows(IllegalArgumentException.class,
				() -> new Command(CommandValue.ACCEPT, "1", Resolution.REVCOMPLETED, ""));
		assertEquals("Invalid information.", e3.getMessage());

		Exception e4 = assertThrows(IllegalArgumentException.class,
				() -> new Command(CommandValue.ACCEPT, null, Resolution.REVCOMPLETED, "note 1"));
		assertEquals("Invalid information.", e4.getMessage());

		Exception e5 = assertThrows(IllegalArgumentException.class,
				() -> new Command(CommandValue.STANDBY, "1", null, "note 1"));
		assertEquals("Invalid information.", e5.getMessage());

		Exception e6 = assertThrows(IllegalArgumentException.class,
				() -> new Command(CommandValue.REJECT, "1", null, "note 1"));
		assertEquals("Invalid information.", e6.getMessage());

	}

	/**
	 * Test method for
	 * {@link edu.ncsu.csc216.app_manager.model.command.Command#getCommand()}.
	 */
	@Test
	public void testGetCommand() {
		Command c = new Command(CommandValue.STANDBY, null, Resolution.REVCOMPLETED, "note 1");

		CommandValue command = c.getCommand();

		assertEquals(CommandValue.STANDBY, command);
	}

	/**
	 * Test method for
	 * {@link edu.ncsu.csc216.app_manager.model.command.Command#getReviewerId()}.
	 */
	@Test
	public void testGetReviewerId() {
		Command c = new Command(CommandValue.ACCEPT, "1", null, "note 1");

		String id = c.getReviewerId();

		assertEquals("1", id);
	}

	/**
	 * Test method for
	 * {@link edu.ncsu.csc216.app_manager.model.command.Command#getResolution()}.
	 */
	@Test
	public void testGetResolution() {
		Command c = new Command(CommandValue.REOPEN, null, null, "note 1");

		Resolution r = c.getResolution();

		assertNull(r);
	}

	/**
	 * Test method for
	 * {@link edu.ncsu.csc216.app_manager.model.command.Command#getNote()}.
	 */
	@Test
	public void testGetNote() {
		Command c = new Command(CommandValue.STANDBY, null, Resolution.REVCOMPLETED, "note 1");

		String note = c.getNote();

		assertEquals("note 1", note);
	}

}
