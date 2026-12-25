package tcpobject;

import util.NetworkUtil;

import java.io.IOException;
import java.net.Socket;

// This thread continuously receives objects so reading does not block keyboard input.
public class ReadThread implements Runnable {
    // Holds the separate thread used to run this object's run() method.
    private Thread thr;
    private NetworkUtil networkUtil;

    public ReadThread(NetworkUtil networkUtil) {
        this.networkUtil = networkUtil;
        this.thr = new Thread(this);
        thr.start();
    }

    public void run() {
        try {
            // read() blocks until another object arrives.
            while (true) {
                Object o = networkUtil.read();
                if (o instanceof Data) {
                    Data obj = (Data) o;
                    System.out.println("Received: " + ", " + obj.getValue());
                }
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
