package udp;

import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.nio.charset.StandardCharsets;
import java.util.Scanner;

// Sends a sequence-numbered UDP packet repeatedly to a user-entered destination.
public class DatagramServer implements Runnable {

    private String address;
    private int port;
    private String data;
    private int intervalMillis;

    DatagramServer(String address, int port, String data, int intervalMillis) {
        this.address = address;
        this.port = port;
        this.data = data;
        this.intervalMillis = intervalMillis;
        new Thread(this).start();
    }

    @Override
    public void run() {
        try (DatagramSocket socket = new DatagramSocket()) {
            InetAddress destination = InetAddress.getByName(address);
            int sequenceNumber = 1;

            // One socket sends every packet; the interval controls the sending rate.
            while (true) {
                String packetText = sequenceNumber + ":" + data;
                byte[] bytes = packetText.getBytes(StandardCharsets.UTF_8);

                DatagramPacket packet = new DatagramPacket(
                    bytes, bytes.length, destination, port
                );

                socket.send(packet);
                System.out.println("Sent packet " + sequenceNumber);

                sequenceNumber++;
                Thread.sleep(intervalMillis);
            }
        } catch (Exception e) {
            System.out.println(e);
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        String address;
        int port;
        String data;
        int intervalMillis;

        // Arguments may provide address, port, message, and interval in that order.
        if (args.length >= 4) {
            address = args[0];
            port = Integer.parseInt(args[1]);
            data = args[2];
            intervalMillis = Integer.parseInt(args[3]);
        } else {
            System.out.print("Enter receiver IP address: ");
            address = scanner.nextLine().trim();
            System.out.print("Enter receiver port: ");
            port = Integer.parseInt(scanner.nextLine().trim());
            System.out.print("Enter message: ");
            data = scanner.nextLine();
            System.out.print("Enter sending interval in milliseconds: ");
            intervalMillis = Integer.parseInt(scanner.nextLine().trim());
        }

        DatagramServer server =
            new DatagramServer(address, port, data, intervalMillis);
    }
}
