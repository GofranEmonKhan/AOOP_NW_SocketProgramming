package others;

import java.io.InputStream;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpHeaders;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.List;
import java.util.Map;
import java.util.Scanner;
import java.util.Set;

// Uses Java's modern java.net.http API to send a GET request.
public class TestHttpClient {
    public static void main(String[] args) throws Exception {
        Scanner scanner = new Scanner(System.in);

        String url;
        if (args.length > 0) {
            url = args[0];
        } else {
            System.out.print("Enter an HTTP or HTTPS URL: ");
            url = scanner.nextLine().trim();
        }

        // HttpClient performs the network request; no method is set, so it is GET by default.
        HttpClient httpClient = HttpClient.newHttpClient();
        HttpRequest httpRequest = HttpRequest.newBuilder(new URI(url)).build();
        HttpResponse<InputStream> httpResponse = httpClient.send(
            httpRequest, HttpResponse.BodyHandlers.ofInputStream()
        );

        System.out.println(httpResponse.statusCode());
        System.out.println(httpRequest.method());

        // Headers are maps that associate each header name with a list of values.
        HttpHeaders httpHeaders = httpResponse.headers();
        Map<String, List<String>> headerMap = httpHeaders.map();
        Set<String> headerKeys = headerMap.keySet();
        for (String key : headerKeys) {
            System.out.println(key + ", " + headerMap.get(key));
        }

        // The input stream contains the response body, such as HTML.
        InputStream inputStream = httpResponse.body();
        int c;
        while ((c = inputStream.read()) != -1) {
            System.out.print((char) c);
        }
    }
}
