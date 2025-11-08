/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package processes;

import com.mycompany.message_bus.Receive_API;
import java.io.IOException;

/**
 *
 * @author bhats
 */
public class Process_2 {
    public static int port_number = 3457;
    
    public static void main(String[] args) throws IOException {
        int send_port = 6666;
        Receive_API r = new Receive_API(send_port, port_number);
        String reply = r.listen();
        System.out.println("\nProcess_2: Reply from server: " + reply);
    }
}
