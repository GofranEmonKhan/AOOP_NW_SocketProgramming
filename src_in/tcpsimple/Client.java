package tcpsimple;

import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.net.Socket;
import java.util.Scanner;

// Simple TCP client that sends one object and waits for one response.
public class Client {
    public Client(String serverAddress, int serverPort, String message) {
        try {
            // Create a TCP connection to the user-entered server address and port.
            Socket socket = new Socket(serverAddress, serverPort);
            // The streams exchange Java objects over the socket's byte stream.
            ObjectOutputStream oos = new ObjectOutputStream(socket.getOutputStream());
            ObjectInputStream ois = new ObjectInputStream(socket.getInputStream());

            // Send the user-entered object.
            oos.writeObject(message);

            // readObject() waits for the server's response.
            System.out.println(ois.readObject());

            // Close the socket after the exchange.
            socket.close();
        } catch (Exception e) {
            System.out.println(e);
        }
    }

    public static void main(String args[]) {
        Scanner scanner = new Scanner(System.in);

        String serverAddress;
        int serverPort;
        String message;

        // Command-line arguments provide address, port, and message in that order.
        if (args.length >= 3) {
            serverAddress = args[0];
            serverPort = Integer.parseInt(args[1]);
            message = args[2];
        } else {
            System.out.print("Enter the server address: ");
            serverAddress = scanner.nextLine().trim();
            System.out.print("Enter the server port: ");
            serverPort = Integer.parseInt(scanner.nextLine().trim());
            System.out.print("Enter a message: ");
            message = scanner.nextLine();
        }

        Client client = new Client(serverAddress, serverPort, message);
    }
}
