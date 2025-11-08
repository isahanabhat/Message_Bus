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
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
/**
 *
 * @author bhats
 */

class Data {
    public static String message;
}

public class Server {
    public static void main(String[] agrs) {
        try (ServerSocket to_receive = new ServerSocket(6666);) {
            String[] status = {"SEND", "RECEIVE"};
            int i = 0;
            ExecutorService executor = Executors.newCachedThreadPool();
            System.out.println("SERVER STARTED");
            
            while (true) {
                Socket s_1 = to_receive.accept();
                System.out.println("New client connected.");

                DataInputStream in_1 = new DataInputStream(s_1.getInputStream());
                DataOutputStream out_1 = new DataOutputStream(s_1.getOutputStream());
                              
                Sender send_msg = new Sender(s_1, in_1, out_1, status[i]);
                System.out.println("TYPE: " + status[i]);
                
                executor.execute(send_msg);                
                i = (i + 1) % 2;
                /*
                String msg = "";
                msg = in_1.readUTF();
                System.out.println("Process says: "+ msg);  
                out_1.writeUTF("message received, thank you :) ");  
                out_1.flush();
                */

                // out_1.close();
                // in_1.close();
                // s_1.close();
                // to_receive.close();

                /*
                ServerSocket socket_to2 = new ServerSocket(3456);            
                Socket s_2 = socket_to2.accept();
                System.out.println("New client connected.");

                DataInputStream in_from2 = new DataInputStream(s_2.getInputStream());
                DataOutputStream out_to2 = new DataOutputStream(s_2.getOutputStream());

                out_to2.writeUTF(msg);

                in_from2.close();
                out_to2.close();
                s_2.close();
                socket_to2.close();
                */

            }
        } catch (IOException ex) {
            System.out.println("EXCEPTION main(): "+ ex.getMessage());
        }
    }
}

class Sender extends Thread {
    final Socket s;
    final DataInputStream d_in;
    final DataOutputStream d_out;
    final String status;
    public Data m;
    
    Sender(Socket s, DataInputStream d_in, DataOutputStream d_out, String status) {
        this.s = s;
        this.d_in = d_in;
        this.d_out = d_out;
        this.status = status;
    }
    
    @Override
    public void run() {
        System.out.println("\nTHREAD STARTED...");
        if (status.equals("SEND")) {
            try {
                System.out.println("LISTENING...");
                m.message = d_in.readUTF();
                System.out.println("MESSAGE RECEIVED (" + m.message + ")\n");
            } catch (IOException ex) {
                System.out.println("EXCEPTION: "+ ex.getMessage());
            } catch (Exception e) {
                System.out.println("EXCEPTION: "+ e.getMessage());
            }
        } else {
            System.out.println("SENDING MESSAGE (" + m.message + ")...");
            Send_API s = new Send_API(3457);
            s.send(m.message);
            System.out.println("SENT\n");
        }
        
        try {
            this.s.close();
            this.d_in.close();
            this.d_out.close();
        } catch (Exception e) {
            System.out.println("EXCEPTION while closing: "+ e.getMessage());
        }
        System.out.println("Bye!\n");
    }
    
}
