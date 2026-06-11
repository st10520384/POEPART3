package quickchat;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for the MessageManager class.
 * Tests cover array population, longest message search, ID search,
 * recipient search, hash delete, and report display for Part 3 of the PoE.
 */
public class MessageManagerTest {

    private MessageManager manager;

    @BeforeEach
    public void setUp() {
        Message.resetAll();
        manager = new MessageManager();

        // Test Data Message 1: Sent
        Message msg1 = new Message(1, "+27834557896", "Did you get the cake?");
        msg1.sentMessage(1);

        // Test Data Message 2: Stored
        Message msg2 = new Message(2, "+27838884567", "Where are you? You are late! I have asked you to be on time.");
        msg2.sentMessage(3);

        // Test Data Message 3: Disregard
        Message msg3 = new Message(3, "+27834484567", "Yohoooo, I am at your gate.");
        msg3.sentMessage(2);

        // Test Data Message 4: Sent (note: uses non standard number for test search by ID)
        Message msg4 = new Message(4, "0838884567", "It is dinner time !");
        Message.addToSentMessages(msg4);

        // Test Data Message 5: Stored
        Message msg5 = new Message(5, "+27838884567", "Ok, I am leaving without you.");
        msg5.sentMessage(3);
    }

    // ===== Sent Messages Array Test =====

    @Test
    public void testSentMessagesArrayCorrectlyPopulated() {
        boolean hasMessage1 = false;
        boolean hasMessage4 = false;
        for (Message msg : Message.getSentMessages()) {
            if ("Did you get the cake?".equals(msg.getMessageText())) {
                hasMessage1 = true;
            }
            if ("It is dinner time !".equals(msg.getMessageText())) {
                hasMessage4 = true;
            }
        }
        assertTrue(hasMessage1, "Sent messages should contain: Did you get the cake?");
        assertTrue(hasMessage4, "Sent messages should contain: It is dinner time!");
    }

    // ===== Longest Message Test =====

    @Test
    public void testDisplayLongestMessage() {
        String longest = manager.displayLongestMessage();
        assertEquals("Where are you? You are late! I have asked you to be on time.", longest);
    }

    // ===== Search by Message ID Test =====

    @Test
    public void testSearchByMessageIDForMessage4() {
        String targetID = null;
        for (Message msg : Message.getSentMessages()) {
            if ("It is dinner time !".equals(msg.getMessageText())) {
                targetID = msg.getMessageID();
                break;
            }
        }
        assertNotNull(targetID, "Should find message 4 in sent messages");
        String result = manager.searchByMessageID(targetID);
        assertEquals("It is dinner time !", result);
    }

    @Test
    public void testSearchByMessageIDNotFound() {
        String result = manager.searchByMessageID("0000000000");
        assertEquals("Message ID not found.", result);
    }

    // ===== Search by Recipient Test =====

    @Test
    public void testSearchByRecipientReturnsAllMessages() {
        String result = manager.searchByRecipient("+27838884567");
        assertTrue(result.contains("Where are you? You are late! I have asked you to be on time."),
                "Result should contain message 2");
        assertTrue(result.contains("Ok, I am leaving without you."),
                "Result should contain message 5");
    }

    @Test
    public void testSearchByRecipientNotFound() {
        String result = manager.searchByRecipient("+27999999999");
        assertTrue(result.startsWith("No messages found for recipient"));
    }

    // ===== Delete Message by Hash Test =====

    @Test
    public void testDeleteMessageByHash() {
        String hashToDelete = null;
        for (Message msg : Message.getStoredMessages()) {
            if ("Where are you? You are late! I have asked you to be on time.".equals(msg.getMessageText())) {
                hashToDelete = msg.getMessageHash();
                break;
            }
        }
        assertNotNull(hashToDelete, "Hash for message 2 should be found");
        String result = manager.deleteMessageByHash(hashToDelete);
        assertTrue(result.contains("successfully deleted"),
                "Result should confirm deletion. Actual: " + result);
    }

    @Test
    public void testDeleteByHashNotFound() {
        String result = manager.deleteMessageByHash("FAKEHASH999");
        assertEquals("Message hash not found.", result);
    }

    // ===== Display Report Test =====

    @Test
    public void testDisplayReportContainsSentMessages() {
        String report = manager.displayReport();
        assertTrue(report.contains("Did you get the cake?"), "Report should contain message 1");
    }

    @Test
    public void testDisplayReportContainsAllRequiredFields() {
        String report = manager.displayReport();
        assertTrue(report.contains("Message Hash"), "Report should contain Message Hash field");
        assertTrue(report.contains("Recipient"), "Report should contain Recipient field");
        assertTrue(report.contains("Message"), "Report should contain Message field");
    }

    @Test
    public void testDisplayReportIsNotEmpty() {
        String report = manager.displayReport();
        assertFalse(report.isEmpty());
        assertNotEquals("No messages to display in report.", report);
    }

    // ===== Array Population Tests =====

    @Test
    public void testMessageHashesArrayPopulated() {
        assertFalse(Message.getMessageHashes().isEmpty(), "Message hashes array should be populated");
    }

    @Test
    public void testMessageIDsArrayPopulated() {
        assertFalse(Message.getMessageIDs().isEmpty(), "Message IDs array should be populated");
    }

    @Test
    public void testStoredMessagesArrayPopulated() {
        assertFalse(Message.getStoredMessages().isEmpty(), "Stored messages array should be populated");
    }

    @Test
    public void testDisregardedMessagesArrayPopulated() {
        assertFalse(Message.getDisregardedMessages().isEmpty(), "Disregarded messages array should be populated");
    }

    @Test
    public void testSentMessagesCountIsCorrect() {
        assertTrue(Message.getSentMessages().size() >= 2,
                "Should have at least 2 sent messages");
    }
}
