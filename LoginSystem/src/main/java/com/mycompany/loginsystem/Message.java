/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.loginsystem;

/**
 *
 * @author USER
 */
import java.util.Random;
import java.io.FileWriter;
import java.io.IOException;

public class Message {

    private static int totalMessages = 0;

    private String messageID;
    private String recipient;
    private String messageText;
    private String messageHash;


    // Constructor
    public Message(String recipient, String messageText) {

        this.recipient = recipient;
        this.messageText = messageText;

        messageID = generateMessageID();

        totalMessages++;

        messageHash = createMessageHash();
    }
    
    
    // Message ID
    private String generateMessageID() {

        Random random = new Random();

        String id = "";

        for (int i = 0; i < 10; i++) {

            id += random.nextInt(10);
        }

        return id;
    }
    
    
    // Message Length
    public String checkMessageLength() {

        if (messageText.length() <= 250) {

            return "Message ready to send.";

        } else {

            int excess = messageText.length() - 250;

            return "Message exceeds 250 characters by "
                    + excess;
        }
    }


    // Recipient Validation
    public boolean checkRecipientCell() {

        return recipient.matches("^\\+27[0-9]{9}$");
    }
    
    
    // Message Hash
    public String createMessageHash() {

        String[] words = messageText.split(" ");

        String firstWord = words[0].toUpperCase();

        String lastWord = words[words.length - 1].toUpperCase();

        return messageID.substring(0, 2)
                + ":"
                + totalMessages
                + ":"
                + firstWord
                + lastWord;
    }


    // Send Message
    public String sendMessage() {

        if (!checkRecipientCell()) {

            return "Cell number is incorrectly formatted.";
        }

        if (!checkMessageLength().equals("Message ready to send.")) {

            return checkMessageLength();
        }

        return """
               Message successfully sent.
               Message ID: %s
               Message Hash: %s
               Recipient: %s
               Message: %s
               """
                .formatted(messageID, messageHash,recipient, messageText);
    }


    // Total Messages
    public static int returnTotalMessages() {

        return totalMessages;
    }
    
    public String SentMessage(int choice) {

    if (!checkRecipientCell()) {
        return "Cell number is incorrectly formatted.";
    }

    if (!checkMessageLength().equals("Message ready to send.")) {
        return checkMessageLength();
    }

    switch (choice) {
        case 1:
            return sendMessage();

        case 0:
            return "Press 0 to delete the message";

        case 2:
            saveMessageToJSON();
            return "Message successfully stored.";

        default:
            return "Invalid option.";
    }
}
    
// SAVE MESSAGE TO JSON

public void saveMessageToJSON() {

    try {

        FileWriter writer = new FileWriter("messages.json", true);

        writer.write(
                "{\n" +
                "\"MessageID\": \"" + messageID + "\",\n" +
                "\"MessageHash\": \"" + messageHash + "\",\n" +
                "\"Recipient\": \"" + recipient + "\",\n" +
                "\"Message\": \"" + messageText + "\"\n" +
                "}\n\n");

        writer.close();

    } catch (IOException e) {

        System.out.println(
                "Error while writing message to file."
        );
    }
}
}