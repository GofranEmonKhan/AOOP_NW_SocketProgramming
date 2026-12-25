package others;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.Scanner;

// Uses the older HttpURLConnection API to download a user-entered URL.
public class TestHttpURL {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        String urlText;
        if (args.length > 0) {
            urlText = args[0];
        } else {
            System.out.print("Enter an HTTP or HTTPS URL: ");
            urlText = scanner.nextLine().trim();
        }

        HttpURLConnection connection = null;
        try {
            // URL represents the address and HttpURLConnection performs the HTTP connection.
            URL url = new URL(urlText);
            connection = (HttpURLConnection) url.openConnection();
            connection.connect();

            // Read the response body as text line by line.
            InputStream is = connection.getInputStream();
            BufferedReader br = new BufferedReader(new InputStreamReader(is));

            String s;
            // readLine() returns null after the last line has been read.
            while (true) {
                s = br.readLine();
                if (s == null) break;
                System.out.println(s);
            }
        } catch (MalformedURLException e1) {
            e1.printStackTrace();
        } catch (IOException e1) {
            e1.printStackTrace();
        } finally {
            // Always disconnect the HTTP connection when processing finishes.
            if (null != connection) {
                connection.disconnect();
            }
        }
    }
}
