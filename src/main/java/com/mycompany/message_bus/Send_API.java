/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.message_bus;

/**
 *
 * @author bhats
 */

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.net.Socket;
import org.json.JSONObject;
/**
 *
 * @author bhats
 */
public class Send_API {
    public static JSONObject payload;
    public String process_name = "Process_1";
    
    public int sender_port;
    public int receiver_port;
    
    public Send_API(int sender_port, int receiver_port){
        this.sender_port = sender_port;
        this.receiver_port = receiver_port;
        
        payload = new JSONObject();
        payload.put("name", "sender");
        payload.put("message", "sending a message");
    }
    
    public Send_API(int sender_port){
        this.sender_port = sender_port;
        
        payload = new JSONObject();
        payload.put("name", "sender");
        payload.put("message", "sending a message");
    }
    
    public void send(String msg) {
        try {
            Socket s = new Socket("localhost", sender_port);
            System.out.println("Send_API: SENDER PROCEDURE STARTED");
            
            DataInputStream d_in = new DataInputStream(s.getInputStream());
            DataOutputStream d_out = new DataOutputStream(s.getOutputStream());
            
            d_out.writeUTF(msg);
            d_out.flush();
            System.out.println("Send_API: MESSAGE SENT TO PORT NUMBER " + sender_port);
            System.out.println();
            
            d_out.close();
            d_in.close();
            s.close();
        } catch (IOException ex) {
            System.out.println("Send API exception: " + ex.getMessage());
        }
        
    }
}