package udp;

import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.nio.charset.StandardCharsets;
import java.util.Scanner;

// Receives sequence-numbered UDP packets on a user-entered port.
public class DatagramClient implements Runnable {

    private int port;
    private int bufferSize;

    DatagramClient(int port, int bufferSize) {
        this.port = port;
        this.bufferSize = bufferSize;
        new Thread(this).start();
    }

    @Override
    public void run() {
        try (DatagramSocket socket = new DatagramSocket(port)) {
            byte[] buffer = new byte[bufferSize];

            System.out.println("Waiting for UDP packets on port " + port);

            // Keep one socket open and continuously receive packets.
            while (true) {
                DatagramPacket packet =
                    new DatagramPacket(buffer, buffer.length);

                socket.receive(packet);

                String packetText = new String(
                    packet.getData(),
                    0,
                    packet.getLength(),
                    StandardCharsets.UTF_8
                );

                int separator = packetText.indexOf(':');
                String sequence = packetText;
                String message = "";

                if (separator >= 0) {
                    sequence = packetText.substring(0, separator);
                    message = packetText.substring(separator + 1);
                }

                System.out.println(
                    "Received packet " + sequence
                        + " from " + packet.getAddress().getHostAddress()
                        + ":" + packet.getPort()
                        + " -> " + message
                );
            }
        } catch (Exception e) {
            System.out.println(e);
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int port;
        int bufferSize;

        // Arguments may provide listening port and receive buffer size.
        if (args.length >= 2) {
            port = Integer.parseInt(args[0]);
            bufferSize = Integer.parseInt(args[1]);
        } else {
            System.out.print("Enter listening port: ");
            port = Integer.parseInt(scanner.nextLine().trim());
            System.out.print("Enter receive buffer size: ");
            bufferSize = Integer.parseInt(scanner.nextLine().trim());
        }

        DatagramClient client = new DatagramClient(port, bufferSize);
    }
}
