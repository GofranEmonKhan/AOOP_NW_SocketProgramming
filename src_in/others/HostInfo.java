package others;

import java.net.InetAddress;
import java.net.UnknownHostException;
import java.util.Scanner;

// Demonstrates DNS resolution for a user-entered host name.
public class HostInfo {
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
            // DNS converts the user-entered name into one or more IP addresses.
            InetAddress ipAddress = InetAddress.getByName(host);
            System.out.println(ipAddress);
        } catch (UnknownHostException ex) {
            System.out.println(ex);
        }
    }
}
