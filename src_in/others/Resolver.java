package others;

import java.net.InetAddress;
import java.net.UnknownHostException;
import java.util.Scanner;

// Resolves a user-entered host name to an InetAddress.
public class Resolver {
    public static void main(String args[]) {
        Scanner scanner = new Scanner(System.in);

        String host;
        if (args.length > 0) {
            host = args[0];
        } else {
            System.out.print("Enter a host name: ");
            host = scanner.nextLine().trim();
        }

        try {
            // getByName() resolves the user-entered host name through DNS.
            InetAddress ipAddress = InetAddress.getByName(host);
            System.out.println(ipAddress);
        } catch (UnknownHostException ex) {
            System.out.println(ex);
        }
    }
}
