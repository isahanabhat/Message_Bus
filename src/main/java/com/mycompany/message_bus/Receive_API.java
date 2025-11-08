/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.message_bus;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;

/**
 *
 * @author bhats
 */
public class Receive_API {
    public String process_name = "Process_1";
    
    public int receiver_port;
    public int sender_port;
    
    public Receive_API(int sender_port, int receiver_port){
        this.sender_port = sender_port; // 6666
        this.receiver_port = receiver_port; // 3457
    }
    
    public Receive_API(int receiver_port){
        // this.sender_port = sender_port;
        this.receiver_port = receiver_port;
    }
    
    public String listen() {
        String reply = "";
        try {
            System.out.println("RECEIVE_API");
            // connect to server
            Socket connect = new Socket("localhost", sender_port);
            
            // start listener
            ServerSocket ss = new ServerSocket(receiver_port);
            Socket s = ss.accept();
            System.out.println("Receive_API: RECEIVER PROCEDURE STARTED");
            
            DataInputStream d_in = new DataInputStream(s.getInputStream());
            DataOutputStream d_out = new DataOutputStream(s.getOutputStream());
            
            reply = d_in.readUTF();
            
            System.out.println("Receive_API: MESSAGE RECEIVED FROM PORT NUMBER " + sender_port);
            System.out.println("Receive_API: Message: " + reply);
            System.out.println();
            
            d_out.close();
            d_in.close();
            s.close();
            
        } catch (IOException ex) {
            System.out.println("RReceive API exception: " + ex.getMessage());
        }
        return reply;
    }
}
