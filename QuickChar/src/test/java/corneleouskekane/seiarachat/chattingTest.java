/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */
package corneleouskekane.seiarachat;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 *
 * @author corneleous
 */
public class chattingTest {
    
    public chattingTest() {
        void reset(){
        chatting.messageArray = new org.jdon.JsonArray();
        chatting.messageCount= 0;
        
    }
    }
    
    @BeforeAll
    public static void setUpClass() {
    }
    
    @AfterAll
    public static void tearDownClass() {
    }
    void testMessageLengthWithinlimitToReturnSuccess (){
        String shortMsg = "Hello my friend ";
        int result = chatting.sendMessageLogic("+278877886907",shortMsg);
        assertTrue(results > 0 ,"messsage will be sent successfully");
    }
    
    void testMessagelengthOverLimitReturnFailure (){
        String longMsg = "a".repeat(251);
        
        int result = chatting.sendMessageLogic("+278877886907",longMsg);
        assertTrue(results > 0 ,"messsage will not be sent successfully please retype");
    }
    
    void testMessageHashReturnSuccess (){
        String hash = chatting.generateMessageHash ("1234567890",1,"hello world");
        assertEquals("12:1:hello_World",hash);
        
        String hashSingleword = chatting .generateMessageHash("9876543210",2,"Test");
        assertEquals("98:2:Test_Test,hashSingleword");
    }
    @BeforeEach
    public void setUp() {
    }
    
    @AfterEach
    public void tearDown() {
    }

    /**
     * Test of runMenu method, of class chatting.
     */
    @Test
    public void testRunMenu() {
        System.out.println("runMenu");
        chatting.runMenu();
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of sendMessage method, of class chatting.
     */
    @Test
    public void testSendMessage() {
        System.out.println("sendMessage");
        chatting.sendMessage();
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of showRecentMessage method, of class chatting.
     */
    @Test
    public void testShowRecentMessage() {
        System.out.println("showRecentMessage");
        chatting.showRecentMessage();
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }
    
}
