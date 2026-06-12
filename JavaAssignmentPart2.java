
import java.util.Scanner;
import java.util.ArrayList; // ALLOW YOU TO STORE SENT MESSAGES
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class JavaAssignmentPart2 {

    private static ArrayList<String> messagesJsonList = new ArrayList<>(); //ALLOW YOU TO STORE MESSAGES AS JSON STRINGS
    private static final String JSON_FILE = "messages.json";
    private static Scanner input;

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("-------------------------------------------------"); //WELCOME MESSAGE YOU SEE IN THE BEGINNING 
        System.out.println("              Welcome to QuickChat");
        System.out.println("-------------------------------------------------");
        System.out.println("");

        System.out.println("Are you logging in or creating an account?");
        System.out.println("1) Create an account");
        System.out.println("2) Log in");
        String options = scanner.nextLine();

        if (options.equals("1")) //IF STATEMENT FOR CHOOSING YOUR 
        {
            System.out.println("-------------------------------------------------"); // IF YOU PRESS 1 IT WILL DISPLAY   
            System.out.println("Please enter your details to create an account");
            System.out.println("-------------------------------------------------");
            System.out.println("");
        } else {
            System.out.println("-------------------------------------------------"); //IF YOU PRESS 2 IT WILL DISPLAY   
            System.out.println("Please enter your details to log in");
            System.out.println("-------------------------------------------------");

        }
        
        
        
       if(options.equals("1")){
      System.out.println("Enter first name:");
        String firstName = scanner.nextLine(); //ALLOW USER TO ENTER THEIR NAME

        System.out.println("Enter last name:");
        String lastName = scanner.nextLine(); //ALLOW THE USER TO ENTER THEIR LAST NAME 

        boolean correctUsername = true;                                  
        while (correctUsername) {
            System.out.println("Enter your username(5 chars , one must be '_'):");
            String username = scanner.nextLine(); //TO ALLOW THE USER TO ENTER THE USERNAME

            boolean hasFiveChars = username.length() == 5; //CONDITIONS THE USERNAME HAS TO FOLLOW
            boolean hasUnderscore = username.contains("_");

            boolean correctUsernameFormat = hasFiveChars && hasUnderscore; //ADD THE CONDITIONS TOGETHER 
            
            
            if (correctUsernameFormat) {
                System.out.println("Username successfully captured.");
            } else {
                System.out.println("Username is not correctly formatted , please ensure "
                        + " that your username contains an underscore and is no more than five"
                        + " characters in length.");
            }
            break;
            
            }

        boolean correctPassword = true;                                 
        while (correctPassword) {
            System.out.println("Enter password(8 Chars, contain capital letter,a number and a special character):");
            String password = scanner.nextLine(); //TO ALLOW THE USER TO ENTER THEIR PASSWORD

            boolean hasEightChars = password.length() == 8; // CONDITIONS FOR THE PASSWORD
            boolean hasCapitalLetter = password.matches(".*[A-Z].*");
            boolean hasNumber = password.matches(".*\\d.*"); //ALLOW USER TO ENTER ANY NUMBER
            boolean hasSpecialCharacter = password.matches(".*[!@#$%^&*(),.?\":{}|<>].*");

            boolean correctPasswordFormat = hasEightChars && hasCapitalLetter && hasNumber && hasSpecialCharacter; //COMBINE THE CONDITIONS

            if (correctPasswordFormat) {
                System.out.println("Password successfully captured.");
            } else {
                System.out.println("Password is not correctly formatted , please ensure that the"
                        + " password contains at least eight characters , a capital latter , a "
                        + "number and a special character");
            }
            break;
        }

        boolean corectCellphoneNumber = true;                                  //CELLPHONE SECTION
        while (corectCellphoneNumber) {
            System.out.println("Enter cellphone number(+27...):");
            String cellphoneNumber = scanner.nextLine();

            boolean startsWithPlus = cellphoneNumber.matches(".*\\+27[0-9].*");

            boolean correctCellphoneNumberFormat = startsWithPlus;

            if (correctCellphoneNumberFormat) {                                       //IF STATEMNET FOT CELLPHONE NUMBER
                System.out.println("Cellphone number successfully added.");
                break;
            } else {
                System.out.println("Cellphone number is incorrectly formatted or does not");
                System.out.println("contain an international code.Please correct the");
                System.out.println("number and try again");
                System.out.println("");
            }

        }
         
       }
              else{
           
           System.out.println("Enter first name:");
        String firstName = scanner.nextLine(); 

        System.out.println("Enter last name:");
        String lastName = scanner.nextLine(); 
           
           
           
               boolean correctUsername = true;                                  
        while (correctUsername) {
            System.out.println("Enter your username(5 chars , one must be '_'):");
            String username = scanner.nextLine(); //TO ALLOW THE USER TO ENTER THE USERNAME

            boolean hasFiveChars = username.length() == 5; //CONDITIONS THE USERNAME HAS TO FOLLOW
            boolean hasUnderscore = username.contains("_");

            boolean correctUsernameFormat = hasFiveChars && hasUnderscore; //ADD THE CONDITIONS TOGETHER 

            if (correctUsernameFormat) {
                System.out.println("Username successfully captured.");
            } else {
                System.out.println("Username is not correctly formatted , please ensure "
                        + " that your username contains an underscore and is no more than five"
                        + " characters in length.");
            }
            break;
        }
       
             boolean correctPassword = true;                                 
        while (correctPassword) {
            System.out.println("Enter password(8 Chars, contain capital letter,a number and a special character):");
            String password = scanner.nextLine(); //TO ALLOW THE USER TO ENTER THEIR PASSWORD

            boolean hasEightChars = password.length() == 8; // CONDITIONS FOR THE PASSWORD
            boolean hasCapitalLetter = password.matches(".*[A-Z].*");
            boolean hasNumber = password.matches(".*\\d.*"); //ALLOW USER TO ENTER ANY NUMBER
            boolean hasSpecialCharacter = password.matches(".*[!@#$%^&*(),.?\":{}|<>].*");

            boolean correctPasswordFormat = hasEightChars && hasCapitalLetter && hasNumber && hasSpecialCharacter; //COMBINE THE CONDITIONS

            if (correctPasswordFormat) {
                System.out.println("Password successfully captured.");
                System.out.println("Welcome " + firstName + " " +  lastName + " , it is greate to see you again.");
            } else {
                System.out.println("Password is not correctly formatted , please ensure that the"
                        + " password contains at least eight characters , a capital latter , a "
                        + "number and a special character");
            }
            break;
        }
               }
        
        
        
        
        
        
        

        boolean working = true;

        ArrayList<String> sentMessages = new ArrayList<>();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
        int totalMessagesSent = 0;
        String recipient = null;
        while (working) {

            System.out.println("-------------------------------------------------");
            System.out.println("Welcome to QuickChat, please select from the menu");
            System.out.println("-------------------------------------------------");
            System.out.println("Option 1) Send message");
            System.out.println("Option 2) Show recently sent messages");
            System.out.println("Option 3) Quit");
            String options2 = scanner.nextLine();

            if(options2.equals("1")){
                
                
                    boolean corecterCellphoneNumber = true;
                    while (corecterCellphoneNumber) {
                        System.out.println("Enter recipient cell number(+27...):");
                        
                        String cellphoneNumber = scanner.nextLine();

                        boolean startsWithPlus = cellphoneNumber.matches(".*\\+27[0-9].*");

                        boolean correctCellphoneNumberFormat = startsWithPlus;

                        if (correctCellphoneNumberFormat) {                                       //IF STATEMNET FOT CELLPHONE NUMBER
                            System.out.println("Cellphone number successfully caputered");
                           break; 
                        } else {
                            System.out.println("Cellphone number is incorrectly formatted or does not");
                            System.out.println("contain an international code.Please correct the");
                            System.out.println("number and try again");
                            System.out.println("");
                        }
                        
            System.out.println("Enter name of recipient: ");
            String nameOfRecipient = scanner.nextLine();

                    }
        System.out.println("How many messages do you want to send?");
        int numberOfMessages = scanner.nextInt();
        scanner.nextLine();
        
        for(int i = 1; i <= numberOfMessages; i++)
        {
        System.out.println("Message may not exceed 250 char");
        System.out.println("Enter message " + i + ":");
        String messages = scanner.nextLine();
       
        
        if (messages.length() > 250){
        messages = messages.substring(0,250);
        System.out.println("Your message has reached 250 char");
        }
       
       System.out.println("What would you like to do with this message?");
                    System.out.println("1) Send Message");
                    System.out.println("2) Disregard Message");
                    System.out.println("3) Store Message to send later");
                    System.out.print("Choose: ");
                    String sendChoice = scanner.nextLine();

                    if (sendChoice.equals("1")) {
                        totalMessagesSent++;
            String nameOfRecipient = "Unknown";           
            String message = "";
            String messageID = "Unknown";
            String messageHash = "Unknown";
            String flag = "Sent";
                        String[] msgData = {messageID, messageHash, recipient, message, String.valueOf(i)};
                        String messageData = String.join(",", msgData);
                        sentMessages.add(messageData);
                        System.out.println("Message successfully sent");
                        System.out.println("--- Message Details ---");
                        System.out.println("Message ID:   " + messageID);
                        System.out.println("Message Hash: " + messageHash);
                        System.out.println("Recipient:    " + nameOfRecipient);
                        System.out.println("Message:      " + message);
                        

                    } else if (sendChoice.equals("2")) {
                        System.out.println("Press 0 to delete the message");
                        String confirm = scanner.nextLine();
                        if (confirm.equals("0")) {
                            System.out.println("Message discarded.");
                        }

                    } else if (sendChoice.equals("3")) {
            
        System.out.println("-------------STORED MESSAGES MENU-----------------");
        System.out.println("a. Display sender and recipient of all stored messages");
        System.out.println("b. Display the longest stored message");
        System.out.println("c. Search for a message ID and display recipient + message");
        System.out.println("d. Search for all messages stored for a particular recipient");
        System.out.println("e. Delete a message using the message hash");
        System.out.println("f. Display a report of all stored messages");
        System.out.print("Enter choice: ");
        String choice = scanner.nextLine();
        
        
        switch (choice) {
            case "a": displayAllStoredSenderRecipient(); break;
            case "b": displayLongestStoredMessage(); break;
            case "c": searchByMessageID(input); break;
            case "d": searchByRecipient(input); break;
            case "e": deleteByHash(input); break;
            case "f": displayFullReport(); break;
            default: System.out.println("Invalid choice"); break;
        }
    

    
    static void displayAllStoredSenderRecipient(){
        System.out.println("--------------- ALL STORED MESSAGES---------------");
        if (storedMessages.isEmpty()) { System.out.println("No stored messages"); return; }
        Iterable<Message> storedMessages = null;
        for (Message msg : storedMessages) {
            System.out.println("Recipient: " + msg.getRecipient() + " | Message: " + msg.getMessageText());
        }
    }

    static void displayLongestStoredMessage() {
        if (storedMessages.isEmpty()) { System.out.println("No stored messages"); return; }
        Message longest = (Message) storedMessages.get(0);
        Iterable<Message> storedMessages = null;
        for (Message msg : storedMessages) {
            if (msg.getMessageText().length() > longest.getMessageText().length()) {
                longest = msg;
            }
        }
        System.out.println("Longest Message: " + longest.getMessageText());
    }

    static void searchByMessageID(Scanner input) {
        System.out.print("Enter Message ID: ");
        String id = input.nextLine();
        Iterable<Message> storedMessages = null;
        for (Message msg : storedMessages) {
            if (msg.getMessageID().equals(id)) {
                System.out.println("Recipient: " + msg.getRecipient() + " | Message: " + msg.getMessageText());
                return;
            }
        }
        System.out.println("Message ID not found");
    }

    static void searchByRecipient(Scanner input) {
        System.out.print("Enter Recipient number: ");
        String rec = input.nextLine();
        boolean found = false;
        Iterable<Message> storedMessages = null;
        for (Message msg : storedMessages) {
            if (msg.getRecipient().contains(rec)) {
                System.out.println(msg.getMessageText());
                found = true;
            }
        }
        if (!found) System.out.println("No messages found for that recipient");
    }

    static void deleteByHash(Scanner input) {
        System.out.print("Enter Message Hash to delete: ");
        String hash = input.nextLine();
        for (int i = 0; i < storedMessages.size(); i++) {
            if (storedMessages.get(i).equals(hash)) {
                System.out.println("Message: \"" + storedMessages.get(i) + "\" successfully deleted.");
                storedMessages.remove(i);
                return;
            }
        }
        System.out.println("Hash not found");
    }

    static void displayFullReport() {
        System.out.println("-------------- FULL STORED MESSAGES REPORT---------");
        if (storedMessages.isEmpty()) { System.out.println("No stored messages"); return; }
        Iterable<Message> storedMessages = null;
        for (Message msg : storedMessages) {
            System.out.println("Message ID: " + msg.getMessageID());
            System.out.println("Message Hash: " + msg.getMessageHash());
            System.out.println("Recipient: " + msg.getRecipient());
            System.out.println("Message: " + msg.getMessageText());
            System.out.println("Flag: " + msg.getFlag());
            System.out.println("----------------------------------------------");
        }  
                        
    }              

    
    
                    
       
        }
        
        
                        
                        
        
    
}        

                    

  
}     
}
}
}