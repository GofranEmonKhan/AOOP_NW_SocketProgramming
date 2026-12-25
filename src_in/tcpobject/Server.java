package tcpobject;

import util.NetworkUtil;

import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.Scanner;

public class Server {

    private ServerSocket serverSocket;
    int clientCount = 0;

    Server(int port) {
        try {
            // Create a listening socket on the port entered in main().
            serverSocket = new ServerSocket(port);

            // The server stays active and waits for new clients indefinitely.
            while (true) {
                // accept() creates a socket for each connected client.
                Socket clientSocket = serverSocket.accept();
                serve(clientSocket);
            }
        } catch (Exception e) {
            System.out.println("Server starts:" + e);
        }
    }

    public void serve(Socket clientSocket) throws IOException {
        NetworkUtil networkUtil = new NetworkUtil(clientSocket);

        // Read and write run in separate threads for simultaneous communication.
        new ReadThread(networkUtil);
        new WriteThread(networkUtil, "Server");
    }

    public static void main(String args[]) {
        Scanner scanner = new Scanner(System.in);

        int port;
        if (args.length > 0) {
            port = Integer.parseInt(args[0]);
        } else {
            System.out.print("Enter the server port: ");
            port = Integer.parseInt(scanner.nextLine().trim());
        }

        Server server = new Server(port);
    }
}
