/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package processes;

import com.mycompany.message_bus.Send_API;

/**
 *
 * @author bhats
 */
public class Process_1 {
    public static int port_number = 3456;
    
    public static void main(String[] args) {
        String msg = "hello its p1";
        int rec_port = 6666;
        Send_API s = new Send_API(rec_port);
        s.send(msg);
    }
}
