package tcpobject;

import util.NetworkUtil;

import java.util.Scanner;

public class Client {

    public Client(String serverAddress, int serverPort) {
        try {
            // Connect to the server and share streams through NetworkUtil.
            NetworkUtil networkUtil = new NetworkUtil(serverAddress, serverPort);

            // Read incoming Data objects and accept keyboard input concurrently.
            new ReadThread(networkUtil);
            new WriteThread(networkUtil, "Client");
        } catch (Exception e) {
            System.out.println(e);
        }
    }

    public static void main(String args[]) {
        Scanner scanner = new Scanner(System.in);

        String serverAddress;
        int serverPort;

        if (args.length >= 2) {
            serverAddress = args[0];
            serverPort = Integer.parseInt(args[1]);
        } else {
            System.out.print("Enter the server address: ");
            serverAddress = scanner.nextLine().trim();
            System.out.print("Enter the server port: ");
            serverPort = Integer.parseInt(scanner.nextLine().trim());
        }

        Client client = new Client(serverAddress, serverPort);
    }
}
