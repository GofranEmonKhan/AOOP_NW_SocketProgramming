package tcpobject;

import java.io.IOException;
import java.util.Scanner;

import util.NetworkUtil;

// This thread continuously reads keyboard input and sends Data objects.
public class WriteThread implements Runnable {

    // Holds the separate thread used to run this object's run() method.
    private Thread thr;
    private NetworkUtil networkUtil;
    String name;

    public WriteThread(NetworkUtil networkUtil, String name) {
        this.networkUtil = networkUtil;
        this.name = name;
        this.thr = new Thread(this);
        thr.start();
    }

    public void run() {
        try {
            int i = 1;
            Scanner input = new Scanner(System.in);

            // Keep accepting and sending messages until the process is stopped.
            while (true) {
                // nextLine() waits for the user to enter a message.
                System.out.println("Enter a message to send: ");
                String s = input.nextLine();

                // Store the message number and text in one serializable object.
                Data d = new Data();
                d.setId(i);
                d.setValue(s);
                // write() serializes and sends the Data object over the TCP connection.
                networkUtil.write(d);
                i++;
            }
        } catch (Exception e) {
            System.out.println(e);
        } finally {
            try {
                networkUtil.closeConnection();
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }
}
