package tcpsimple;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.Scanner;

// Simple TCP server that accepts one client exchange at a time.
public class Server {
    // Listening socket that accepts incoming TCP connections.
    private ServerSocket serverSocket;
    private int clientCount = 0;

    Server(int port) {
        try {
            // ServerSocket listens for clients on the selected port.
            serverSocket = new ServerSocket(port);
            System.out.println("Server is waiting ... ");

            while (true) {
                // accept() blocks until a client connects.
                Socket clientSocket = serverSocket.accept();
                System.out.println("Server accepts a client ... ");
                serve(clientSocket);
            }
        } catch (Exception e) {
            System.out.println("Server starts:" + e);
        }
    }

    public void serve(Socket clientSocket) throws IOException, ClassNotFoundException {
        clientCount++;

        // ObjectOutputStream and ObjectInputStream send and receive Java objects.
        ObjectOutputStream oos = new ObjectOutputStream(clientSocket.getOutputStream());
        ObjectInputStream ois = new ObjectInputStream(clientSocket.getInputStream());

        // readObject() blocks until the client sends an object.
        System.out.println(ois.readObject() + "," + clientCount);
        oos.writeObject("Hello Client : " + clientCount);

        // Close the socket after this request-response exchange.
        clientSocket.close();
    }

    public static void main(String args[]) {
        Scanner scanner = new Scanner(System.in);

        int port;

        // Use a command-line port when supplied; otherwise ask the user in the terminal.
        if (args.length > 0) {
            port = Integer.parseInt(args[0]);
        } else {
            System.out.print("Enter the server port: ");
            port = Integer.parseInt(scanner.nextLine().trim());
        }

        Server server = new Server(port);
    }
}
