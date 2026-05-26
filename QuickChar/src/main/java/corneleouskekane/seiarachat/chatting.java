/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package corneleouskekane.seiarachat;

//import static corneleouskekane.seiarachat.SeiaraChat.sendMessage;
//import static corneleouskekane.seiarachat.SeiaraChat.showRecentMessage;
import java.io.FileWriter;
import javax.swing.JOptionPane;
import java.util.random.Random;
import java.nio.file.Path;
import java.nio.file.Files;
import java.io.IOException;
import java.io.FilterWriter;



/**
 *
 * @author corneleous
 */
public class chatting {
    
    
    
    private static final String FILE_PATH = "messages.json";
    private static int messageCount =0;
    private static JSONArray messageArray;  // my netbeans doesnt want me to import jsonArray so thus the error
    
    boolean loginSuccess = SeiaraChat.isValidEmail(email) && SeiaraChat.isValidPassword(password);
    
    
    
     boolean loginSuccess = true ;
     
         if (loginSuccess){
             JOptionPane.showMessageDialog(null, "welcome to quickchart ");
                runMenu();
                
         }else{
             JOptionPane.showMessageDialog(null,"login failed , exiting initiatedd..");
         }
         
         private static void loadMessages(){
             try{
                 if (Files.exists(Paths.get(FILE_PATH))){
                     String contents = new String(Files.readAllBytes(Paths.get(FILE_PATH)));
                     messagesArray = new JSONArray(content);                  // the following errors happen because i couldnt import
                     messageCount = messageArray.length();
                 }else {
                     messageArray= new jSONArray();
                 }
             }catch (IOException e){
                 messageArray = new JSONArray();
             }
         }
    
    
    
    
    public static void runMenu(){
           
           int choice ;
             do { 
                 String menu = "select an Option:"
                               + "1. Send a message :"
                               + "2. Show recently sent message : "
                               + "3 . Quit.";
                 String input = JOptionPane.showInputDialog(null,menu);
                 
                 // below is the if statement that will help me close 
                 if (input == null){
                     break ;
                 }
                 try {
                     choice = Integer.parseInt(input);
                     
                     switch (choice ){
                         case 1 : 
                             sendMessage();
                             break;
                         case 2 :
                             showRecentMessage();
                             break;
                         case 3 : 
                             JOptionPane.showMessageDialog(null,"Goodbye !have it lit");
                             System.exit(0);
                             break ;
                         default :           //the default i learned from youtube so that if the user enteres incorrect option it will be corrected
                             JOptionPane.showMessageDialog(null, "the information entered is invalid boii");
                     }
                 } catch (NumberFormatException e){
                     JOptionPane.showMessageDialog(null,"Please enter the correct one");
                 }
             }while (true);
       }
    public static void sendMessage (){
        //step 1
        String messageId = generateMessageID();
         //step 2 validating the reciver
            
           String recipient = JOptionPane.showInputDialog(null,"enter receivers number please");
             if (recipient == null || !SeiaraChat.isValidCellPhoneNumber(recipient)){
                 JOptionPane.showMessageDialog(null, "Invalid receipient , must have a +");
                 return;
             }
              if (message.length()> 250){
                  JOptionPane.showMessageDialog(null, " message exceeds the limit which is 250 ");
                  return;
              }
          // step 3 for the message hash 
               messageCount++;
               String messageHash = generateMessageHash(messageID, messageCount, message);
               
               // step 4 for making the json file and saving 
               JSONObject msgObj = new JSONObject();
               msgObj.put("messageID", messageId);
               msgObj.put("Recipient", recipient);
               msgObj.put("message", message);
               msgObj.put("messageHash", messageHash);
               msgObj.put("message number", messageCount);
               
               messageArray.put(msgObj);
               saveMessages();
               
               JOptionPane.showMessageDialog(null,"Message sent succesfully " + "messageId " + messageId + " " + "Message Hash "+ messageHash);
               
          
           String message = JOptionPane.showInputDialog(null,"Enter your message");
           if (message != null && !message.trim().isEmpty() ){
               JOptionPane.showMessageDialog(null, "message sent : " + message);
           }
       }
       public static void showRecentMessage(){
           JOptionPane.showMessageDialog(null, "no recent message ");  //i understand that this function is no available yet
       }
       private static String generateMessageID(){
           Random rand = new Random();
           long num = 1000000L + (long)(rand.nextDouble()*9000000L);
           return String.valueOf(num);
       }
       private static boolean validateReceipients(String recipient){
           if (!recipient.startsWith("+"))return false;
           String digits = recipient.substring(1);
           return digits.matches("\\d{1,10}");
       }
       private static String generateMessageHash (String messageID , int msgNumber, String Message){
            String firstTwo = messageID.substring(0,2);
            //String[] words = message.trim().split
            String firstword = words[0];
            String lastWod = words.length > 1?;
                    string hash = firstTwo + ":" +msgNumber +":" + firstword +lastwod;
                    return hash.toUpperCase();
                    
                    
                   
       }
       
       StringBuilder sb = new StringBuilder ("Recent Messages :");
       int start = Math.max(0, messageArray.lenth()- 5);
           for (int i = start ; i < messagesArray.length(); i ++ ){
       JSONObject msg = messageArray.getJSONObject(i);
       sb.append("To").append(msg.getString("recipient"))
               .append("Hash").append(msg.getString("messagehash"))
               .append("msg").append(msg.getString("message"))
               .append("\n\n");

           JOptionPane.showMessageDualog(null, sb.toString());
}

       
       
       private static void savemessages(){
           try (FileWriter file = new FileWriter(FILE_PATH)){
               file.write(messageArray.toString(4));
           }catch (IOException e){
               JOptionPane.showMessageDialog(null, "error saving messages" + e.getMessage());
           }
       }
             
}
