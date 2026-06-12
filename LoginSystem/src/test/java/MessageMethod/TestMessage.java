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

    @Test
    public void testRecipientCorrectlyFormatted() {

        Message message =
                new Message(
                        "J_y",
                        "+27718693002",
                        "Hi Mike, can you join us for dinner tonight?"
                );

        assertEquals(
                true,
                message.checkRecipientCell()
        );
    }

    @Test
    public void testRecipientIncorrectlyFormatted() {

        Message message =
                new Message(
                        "J_y",
                        "08575975889",
                        "Hi Keegan, did you recieve the payment?"
                );

        assertEquals(
                false,
                message.checkRecipientCell()
        );
    }

    @Test
    public void testMessageLengthSuccess() {

        Message message =
                new Message(
                        "J_y",
                        "+27718693002",
                        "Hi Mike, can you join us for dinner tonight?"
                );

        assertEquals(
                "Message ready to send.",
                message.checkMessageLength()
        );
    }

    @Test
    public void testMessageLengthFail() {

        String longMessage = "A".repeat(260);

        Message message =
                new Message(
                        "J_y",
                        "+27831234567",
                        longMessage
                );

        assertEquals(
                "Message exceeds 250 characters by 10",
                message.checkMessageLength()
        );
    }

    @Test
    public void testMessageHashCreated() {

        Message message =
                new Message(
                        "J_y",
                        "+27718693002",
                        "Hi Mike, can you join us for dinner tonight?"
                );

        String hash = message.createMessageHash();

        assertEquals(
                true,
                hash.contains("HITONIGHT")
        );
    }

    @Test
    public void testSendMessageSuccessfully() {

        Message message =
                new Message(
                        "J_y",
                        "+27718693002",
                        "Hi Mike, can you join us for dinner tonight?"
                );

        String result = message.SentMessage(1);

        assertEquals(
                true,
                result.contains("Message successfully sent.")
        );
    }

    @Test
    public void testDisregardMessage() {

        Message message =
                new Message(
                        "J_y",
                        "+27718693002",
                        "Hi Mike, can you join us for dinner tonight?"
                );

        assertEquals(
                "Press 0 to delete the message",
                message.SentMessage(0)
        );
    }

    @Test
    public void testStoreMessage() {

        Message message =
                new Message(
                        "J_y",
                        "+27718693002",
                        "Hi Mike, can you join us for dinner tonight?"
                );

        assertEquals(
                "Message successfully stored.",
                message.SentMessage(2)
        );
    }

    @Test
    public void testInvalidRecipientWhenSending() {

        Message message =
                new Message(
                        "J_y",
                        "08575975889",
                        "Hi Keegan, did you recieve the payment?"
                );

        assertEquals(
                "Cell number is incorrectly formatted.",
                message.SentMessage(1)
        );
    }

    
    //\/\/\/\//\/\/\/\/\/\/\
    //PART 3
    //\/\/\/\/\/\/\/\/\/\/\
    private void populateArrays() {

        new Message("J_y", "+27834567890", "Did you get the cake?").SentMessage(1);

        new Message("J_y", "+27838884567", "Where are you? You are late! I have asked you to be on time.").SentMessage(2);

        new Message("J_y", "+27838884567", "Yohoooo, I am at your gate.").SentMessage(0);

        //customised invalidation according to my project
        
        Message invalid = new Message("J_y", "08575975889", "It is dinner time!");

        assertEquals("Cell number is incorrectly formatted.", invalid.SentMessage(1));

        new Message("J_y", "+27838884567", "Ok, I am leaving without you.").SentMessage(2);
    }

    @Test
    public void testDisplayStoredSendersAndRecipients() {

        populateArrays();

        assertEquals("Sender: J_y, Recipient: +27838884567\n"
                + "Sender: J_y, Recipient: +27838884567",
                Message.displayStoredSenderAndRecipients());
    }

    @Test
    public void testDisplayLongestMessage() {

        populateArrays();

        assertEquals( "Where are you? You are late! I have asked you to be on time.", Message.displayLongestMessage());
    }

    @Test
    public void testSearchMessageID() {

        populateArrays();

        String id = Message.getStoredMessageIDs()[0];

        assertEquals("Recipient: +27838884567, Message: "
                + "Where are you? You are late! I have asked you to be on time.",
                Message.searchMessageID(id));
    }

    @Test
    public void testSearchByRecipient() {

        populateArrays();

        assertEquals(
                "Recipient: +27838884567, Message: "
                + "Where are you? You are late! I have asked you to be on time.\n"
                + "Recipient: +27838884567, Message: "
                + "Ok, I am leaving without you.",
                Message.searchUsingPhoneNum("+27838884567"));
    }

    @Test
    public void testDeleteMessageByHash() {

        populateArrays();

        String hash = Message.getStoredMessageHashes()[0];

        assertEquals( "Message successfully deleted.", Message.deleteUsingHash(hash));
    }

    @Test
    public void testDisplayStoredMessageReport() {

        populateArrays();

        String report = Message.displayStoredMessage();

        assertEquals(true,report.contains("Where are you? You are late! I have asked you to be on time."));

        assertEquals(true,report.contains("Ok, I am leaving without you."));
    }
}