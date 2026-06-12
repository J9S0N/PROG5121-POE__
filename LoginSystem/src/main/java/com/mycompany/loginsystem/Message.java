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

    //message count
    private static int totalMessages = 0;

    private String messageID;
    private String recipient;
    private String messageText;
    private String messageHash;
    private String sender;
    
    //sent message storage structure
    private static String[] sentMessageIDs = new String[100];
    private static String[] sentRecipients = new String[100];
    private static String[] sentMessageHashes = new String[100];
    private static String[] sentMessages = new String[100];
    
    private static int sentCounter = 0;

    
    //Stored storage structure
    private static String[] storedMessages = new String[100];
    private static String[] storedRecipients = new String[100];
    private static String[] storedMessageHashes = new String[100];
    private static String[] storedMessageIDs = new String[100];
    private static String[] storedSenders = new String [100];
        
    private static int storedCounter = 0;
        
    //disregarded message storage
    private static String[] disregardedMessages = new String[100];
    private static int disregardedCounter = 0;
    

    // Message Constructor
    public Message(String recipient, String messageText, String sender) {

        this.recipient = recipient;
        this.messageText = messageText;
        this.sender = sender;

        messageID = generateMessageID();

        totalMessages++;

        messageHash = createMessageHash();
    }
    
    
    // Message ID generator
    private String generateMessageID() {

        Random random = new Random();

        String id = "";

        for (int i = 0; i < 10; i++) {

            id += random.nextInt(10);
        }

        return id;
    }
    
    
    // Message Length checker
    public String checkMessageLength() {

        if (messageText.length() <= 250) {

            return "Message ready to send.";

        } else {

            int excess = messageText.length() - 250;

            return "Message exceeds 250 characters by "
                    + excess;
        }
    }


    // Recipient cellphone  Validation
    public boolean checkRecipientCell() {

        return recipient.matches("^\\+27[0-9]{9}$");
    }
    
    
    // Message Hash Creator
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
            
            //Storing user sent message
            sentMessages[sentCounter] = messageText;
            sentMessageHashes[sentCounter] = messageHash;
            sentMessageIDs[sentCounter] = messageID;
            sentRecipients[sentCounter] = recipient;
            
            sentCounter++;
            
            return sendMessage();

        case 0:
            //storing disregarded messages
            disregardedMessages[disregardedCounter] = messageText;
            
            disregardedCounter++;
            
            return "Press 0 to delete the message";

        case 2:

            storedMessages[storedCounter] = messageText;

            storedRecipients[storedCounter] = recipient;

            storedMessageHashes[storedCounter] = messageHash;

            storedMessageIDs[storedCounter] = messageID;
            
            storedSenders[storedCounter] = sender;

            storedCounter++;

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

public static String displayStoredSenderAndRecipients(){
    
    //checks if message are stored    
    if(storedCounter == 0){
            return"No stored messages found.";
        }
        String result = "";
        
        for(int i = 0; i < storedCounter; i++){
            result += "Sender: " + storedSenders[i] + "|| Recipient: " + storedRecipients[i];
        }
        return result;
    }

    public static String displayLongestMessage(){
        
        //checks if message are stored
        if(storedCounter == 0){
            return"No stored messages found.";
            
        }
        //message to compare
        String longest = storedMessages[0];
        
        //i = 1, prevents comparing longest with itself
        for(int i = 1; i < storedCounter; i++){
            
            if(storedMessages[i].length()>longest.length()){
                longest = storedMessages[i];
                
            }
        }
        
        //Display longest message
        return "Longest Message: " + longest;
    }
    
    public static String searchMessageID(String searchID){
        
        //search and return relevant message
        for(int i = 0; i < storedCounter; i++){
            if(storedMessageIDs[i].equals(searchID)){
                
                return "Recipient: " + storedRecipients[i] + "\nMessage: " + storedMessages[i];
            }
            
        }
        //if ID not available
        return "Message ID not found";
    }
    
    public static String searchUsingPhoneNum(String recipient){
        
        String result = "";
        //searching phone number
        for(int i = 0; i < storedCounter; i++){
            if(storedRecipients[i].equals(recipient)){
                
                result += "Recipient: " + storedRecipients[i] + "\nMessage: " + storedMessages[i]; 
            }
        }
        
        if(result.equals("")){
            return "No messages found for recipient";
        }
        
        return result;
    }
    
    public static String deleteUsingHash(String hash){
        
        //looping through array
        for(int i = 0; i < storedCounter; i++){
            //shifting elements to the left to cover deleted message
            if(storedMessageHashes[i].equals(hash)){
                for(int j = i; j < storedCounter - 1; j++){
                    
                    //for every element on 'stored' arrays
                    storedMessages[j] = storedMessages[j + 1];
                    storedRecipients[j] = storedRecipients[j + 1];
                    storedSenders[j] = storedSenders[j + 1];
                    storedMessageHashes[j] = storedMessageHashes[j + 1];
                    
                    
                }
                storedCounter --;
                
                return"Message succesfully deleted.";
            }
        }
        
        return"Mesasge hash not found.";
    }
    
    public static String displayStoredMessage(){
        //no stored messages
        if(storedCounter == 0){
            return "No stored messages.";
        }
        
        String display = "";
        
        for(int i = 0; i < storedCounter; i++){
            
            display += "\n==========================" +
                    "\nSender: " + storedSenders[i] +
                    "\nRecipient: " + storedRecipients[i]+
                    "\nMessage ID: " + storedMessageIDs[i]+
                    "\nMessage hash: " + storedMessageHashes[i]+
                    "\nMessage: " + storedMessages[i]+
                    "\n==========================";
        }
        return display;
    }
    
    //***********************
    //additional methods for enabling proper testing
    //***********************
    
    //Geters (for testing) as the j unit test won't be able to access private variables
    
    public static String[] getStoredMessageIDs(){//for stored massage IDs
        return storedMessageIDs;
    }
    
    public static String[] getStoredMessageHashes(){//for stored message hashes
        return storedMessageHashes;
    }
    
    public static String[] getSentMessages(){//for sent mesages
        return sentMessages;
    }
    
    public static String[] getDisregardedMessages(){//for disregarded messages
        return disregardedMessages;
    }
    
    //Reseting the arrays for every individual test
    
    public static void resetArrays()
{
    sentMessages = new String[100];

    sentMessageIDs = new String[100];

    sentMessageHashes = new String[100];

    sentRecipients = new String[100];

    storedMessages = new String[100];

    storedRecipients = new String[100];

    storedSenders = new String[100];

    storedMessageIDs = new String[100];

    storedMessageHashes = new String[100];

    disregardedMessages = new String[100];

    sentCounter = 0;

    storedCounter = 0;

    disregardedCounter = 0;

    totalMessages = 0;
}
    
}
