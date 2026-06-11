package quickchat;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for the Message class.
 * Tests cover message length, recipient validation, message hash creation,
 * message ID generation, and send/discard/store operations.
 */
public class MessageTest {

    private Message message1;
    private Message message2;

    @BeforeEach
    public void setUp() {
        Message.resetAll();

        message1 = new Message(1, "+27718693002", "Hi Mike, can you join us for dinner tonight?");
        message2 = new Message(2, "08575975889", "Hi Keegan, did you receive the payment?");
    }

    // ===== Message Length Tests =====

    @Test
    public void testMessageWithinLengthLimit() {
        assertEquals("Message ready to send.", message1.checkMessageLength("Hi Mike, can you join us for dinner tonight?"));
    }

    @Test
    public void testMessageExceedsLengthLimit() {
        String longMessage = "A".repeat(260);
        String result = message1.checkMessageLength(longMessage);
        assertTrue(result.contains("Message exceeds 250 characters by 10"));
    }

    @Test
    public void testMessageExactly250Characters() {
        String exactMessage = "A".repeat(250);
        assertEquals("Message ready to send.", message1.checkMessageLength(exactMessage));
    }

    @Test
    public void testMessageExceedsBy1Character() {
        String overMessage = "A".repeat(251);
        String result = message1.checkMessageLength(overMessage);
        assertTrue(result.contains("Message exceeds 250 characters by 1"));
    }

    @Test
    public void testMessageLengthSuccessReturn() {
        String result = message1.checkMessageLength("Short message.");
        assertEquals("Message ready to send.", result);
    }

    @Test
    public void testMessageLengthFailureReturn() {
        String longMessage = "B".repeat(255);
        String result = message1.checkMessageLength(longMessage);
        assertTrue(result.startsWith("Message exceeds 250 characters by"));
    }

    // ===== Recipient Cell Number Tests =====

    @Test
    public void testRecipientNumberCorrectlyFormatted() {
        assertEquals("Cell phone number successfully captured.", message1.checkRecipientCell());
    }

    @Test
    public void testRecipientNumberIncorrectlyFormatted() {
        assertEquals("Cell phone number is incorrectly formatted or does not contain an international code. Please correct the number and try again.", message2.checkRecipientCell());
    }

    @Test
    public void testRecipientWithPlusCode() {
        Message msg = new Message(1, "+27831234567", "Test message");
        assertEquals("Cell phone number successfully captured.", msg.checkRecipientCell());
    }

    @Test
    public void testRecipientWithoutCode() {
        Message msg = new Message(1, "0831234567", "Test message");
        assertEquals("Cell phone number is incorrectly formatted or does not contain an international code. Please correct the number and try again.", msg.checkRecipientCell());
    }

    // ===== Message Hash Tests =====

    @Test
    public void testMessageHashCorrectForMessage1() {
        String hash = message1.getMessageHash();
        assertTrue(hash.endsWith(":HITONIGHT") || hash.contains(":1:HITONIGHT"),
                "Hash should end with HITONIGHT. Actual: " + hash);
    }

    @Test
    public void testMessageHashIsAllCaps() {
        String hash = message1.getMessageHash();
        assertEquals(hash.toUpperCase(), hash);
    }

    @Test
    public void testMessageHashContainsColon() {
        String hash = message1.getMessageHash();
        assertTrue(hash.contains(":"));
    }

    @Test
    public void testMessageHashForAllMessages() {
        Message[] messages = {message1, message2};
        for (Message msg : messages) {
            String hash = msg.getMessageHash();
            assertNotNull(hash);
            assertFalse(hash.isEmpty());
            assertEquals(hash.toUpperCase(), hash);
        }
    }

    // ===== Message ID Tests =====

    @Test
    public void testMessageIDIsGenerated() {
        assertNotNull(message1.getMessageID());
        assertFalse(message1.getMessageID().isEmpty());
        System.out.println("Message ID generated: " + message1.getMessageID());
    }

    @Test
    public void testMessageIDWithinTenCharacters() {
        assertTrue(message1.checkMessageID());
    }

    @Test
    public void testMessageIDIsNumeric() {
        String id = message1.getMessageID();
        assertTrue(id.matches("[0-9]+"), "Message ID should be numeric. Actual: " + id);
    }

    @Test
    public void testMessageIDIsTenDigits() {
        String id = message1.getMessageID();
        assertEquals(10, id.length(), "Message ID should be 10 digits. Actual: " + id);
    }

    // ===== Send / Discard / Store Tests =====

    @Test
    public void testSendMessage() {
        assertEquals("Message successfully sent.", message1.sentMessage(1));
    }

    @Test
    public void testDisregardMessage() {
        assertEquals("Press 0 to delete the message.", message1.sentMessage(2));
    }

    @Test
    public void testStoreMessage() {
        assertEquals("Message successfully stored.", message1.sentMessage(3));
    }

    @Test
    public void testSendMessageIncrementsTotalSent() {
        int before = Message.returnTotalMessages();
        message1.sentMessage(1);
        assertEquals(before + 1, Message.returnTotalMessages());
    }

    @Test
    public void testDisregardMessageDoesNotIncrementTotalSent() {
        int before = Message.returnTotalMessages();
        message1.sentMessage(2);
        assertEquals(before, Message.returnTotalMessages());
    }

    @Test
    public void testTotalMessagesAfterSending() {
        message1.sentMessage(1);
        assertEquals(1, Message.returnTotalMessages());
    }

    @Test
    public void testMessage2IsDiscarded() {
        String result = message2.sentMessage(2);
        assertEquals("Press 0 to delete the message.", result);
    }

    // ===== Total Messages Test =====

    @Test
    public void testReturnTotalMessages() {
        message1.sentMessage(1);
        assertTrue(Message.returnTotalMessages() >= 1);
    }
}
