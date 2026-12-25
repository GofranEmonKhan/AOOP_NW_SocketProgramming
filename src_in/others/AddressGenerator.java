package others;

import java.net.InetAddress;
import java.net.UnknownHostException;
import java.util.Scanner;

// Builds an InetAddress from four user-entered IPv4 bytes.
public class AddressGenerator {
    public static void main(String args[]) {
        Scanner scanner = new Scanner(System.in);
        byte address[] = new byte[4];

        // IPv4 contains exactly four bytes, often shown from 0.0.0.0 to 255.255.255.255.
        for (int i = 0; i < 4; i++) {
            int value;

            if (args.length == 4) {
                value = Integer.parseInt(args[i]);
            } else {
                System.out.print("Enter IPv4 byte " + (i + 1) + " (0-255): ");
                value = Integer.parseInt(scanner.nextLine().trim());
            }

            // Java byte values are signed, so the cast stores 192-255 correctly.
            address[i] = (byte) value;
        }

        try {
            // Convert the four-byte array into Java's InetAddress representation.
            InetAddress ipAddress = InetAddress.getByAddress(address);
            System.out.println(ipAddress);
        } catch (UnknownHostException ex) {
            System.out.println(ex);
        }
    }
}
