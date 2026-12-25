//client


package udp;

import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.util.Scanner;

// Waits for and prints UDP datagrams received on a user-entered port.
public class DatagramClient implements Runnable {

    DatagramClient(int port, int bufferSize, int sleepMillis) {
        this.port = port;
        this.bufferSize = bufferSize;
        this.sleepMillis = sleepMillis;
        new Thread(this).start();
    }

    private int port;
    private int bufferSize;
    private int sleepMillis;

    public void run() {
        while (true) {
            try {
                receive();
                Thread.sleep(sleepMillis);
            } catch (Exception e) {
                System.out.println(e);
            }
        }
    }

    public void receive() throws Exception {
        // The byte array is a receive buffer that limits the size of one datagram.
        byte[] data = new byte[bufferSize];
        DatagramPacket packet = new DatagramPacket(data, data.length);

        // Listen on the user-entered UDP port.
        DatagramSocket socket = new DatagramSocket(port);

        // receive() blocks until at least one UDP datagram arrives.
        socket.receive(packet);

        // packet.getLength() avoids printing unused bytes left in the receive buffer.
        String str = new String(packet.getData(), 0, packet.getLength());
        System.out.println(str);
        socket.close();
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int port;
        int bufferSize;
        int sleepMillis;

        // Command-line arguments provide port, receive buffer size, and sleep time.
        if (args.length >= 3) {
            port = Integer.parseInt(args[0]);
            bufferSize = Integer.parseInt(args[1]);
            sleepMillis = Integer.parseInt(args[2]);
        } else {
            System.out.print("Enter UDP listening port: ");
            port = Integer.parseInt(scanner.nextLine().trim());
            System.out.print("Enter receive buffer size: ");
            bufferSize = Integer.parseInt(scanner.nextLine().trim());
            System.out.print("Enter receive sleep milliseconds: ");
            sleepMillis = Integer.parseInt(scanner.nextLine().trim());
        }

        new DatagramClient(port, bufferSize, sleepMillis);
    }
}





//server




package udp;

import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.util.Scanner;

// Sends the same text repeatedly as a UDP datagram to a user-entered destination.
public class DatagramServer implements Runnable {

    DatagramServer(String address, int port, String data) {
        this.address = address;
        this.port = port;
        this.data = data;
        new Thread(this).start();
    }

    private String address;
    private int port;
    private String data;

    public void run() {
        while (true) {
            try {
                send();
            } catch (Exception e) {
                System.out.println(e);
            }
        }
    }

    public void send() throws Exception {
        // DatagramPacket contains only the bytes and destination details, not a TCP connection.
        // Convert the user-entered text into the datagram packet bytes.
        DatagramPacket packet = new DatagramPacket(
            data.getBytes(), data.length()
        );

        // Resolve the destination name or IP address.
        InetAddress add = InetAddress.getByName(address);
        packet.setAddress(add);
        packet.setPort(port);

        // DatagramSocket sends one connectionless UDP packet.
        DatagramSocket socket = new DatagramSocket();
        socket.send(packet);
        socket.close();
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        String address;
        int port;
        String data;

        // Command-line arguments avoid prompting and use address, port, and text in that order.
        if (args.length >= 3) {
            address = args[0];
            port = Integer.parseInt(args[1]);
            data = args[2];
        } else {
            System.out.print("Enter destination address: ");
            address = scanner.nextLine().trim();
            System.out.print("Enter destination port: ");
            port = Integer.parseInt(scanner.nextLine().trim());
            System.out.print("Enter datagram message: ");
            data = scanner.nextLine();
        }

        new DatagramServer(address, port, data);
    }
}
