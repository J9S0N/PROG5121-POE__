/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */
package MessageMethod;

import com.mycompany.loginsystem.Message;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 *
 * @author USER
 */

public class TestMessage {

    // Recipient Validation Testing

    @Test
    public void testRecipientCorrectlyFormatted() {

        Message message = new Message("+27718693002", "Hi Mike, can you join us for dinner tonight?");

        assertEquals(true, message.checkRecipientCell());
    }

    @Test
    public void testRecipientIncorrectlyFormatted() {

        Message message = new Message("08575975889", "Hi Keegan, did you recieve the payment?");

        assertEquals(false, message.checkRecipientCell());
    }

    // Message Length Testing

    @Test
    public void testMessageLengthSuccess() {

        Message message = new Message("+27718693002", "Hi Mike, can you join us for dinner tonight?");

        assertEquals("Message ready to send.", message.checkMessageLength());
    }

    @Test
    public void testMessageLengthFail() {

        String longMessage = "A".repeat(260);

        Message message = new Message("+27831234567", longMessage);

        assertEquals("Message exceeds 250 characters by 10", message.checkMessageLength());
    }

    // Message Hash Testing

    @Test
    public void testMessageHashCreated() {

        Message message = new Message("+27718693002", "Hi Mike, can you join us for dinner tonight?");

        String hash = message.createMessageHash();

        assertEquals(true, hash.contains("HITONIGHT"));
    }

    // Send Message Testing

    @Test
    public void testSendMessageSuccessfully() {

        Message message = new Message("+27718693002", "Hi Mike, can you join us for dinner tonight?");

        String result = message.SentMessage(1);

        assertEquals(true, result.contains("Message successfully sent."));
    }

    @Test
    public void testDisregardMessage() {

        Message message = new Message("+27718693002", "Hi Mike, can you join us for dinner tonight?");

        assertEquals("Press 0 to delete the message", message.SentMessage(0));
    }

    @Test
    public void testStoreMessage() {

        Message message = new Message("+27718693002", "Hi Mike, can you join us for dinner tonight?");

        assertEquals("Message successfully stored.", message.SentMessage(2));
    }

    @Test
    public void testInvalidRecipientWhenSending() {

        Message message = new Message(
                "08575975889",
                "Hi Keegan, did you recieve the payment?"
        );

        assertEquals("Cell number is incorrectly formatted.", message.SentMessage(1));
    }
}