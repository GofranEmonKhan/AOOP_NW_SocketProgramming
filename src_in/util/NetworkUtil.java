package util;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.net.Socket;

// This helper keeps socket and object-stream operations in one class.
public class NetworkUtil {
    private Socket socket;
    private ObjectOutputStream oos;
    private ObjectInputStream ois;

    // Client constructor: create a socket and connect to a user-provided address and port.
    // getOutputStream() and getInputStream() provide the socket byte streams.
    public NetworkUtil(String s, int port) throws IOException {
        this.socket = new Socket(s, port);
        oos = new ObjectOutputStream(socket.getOutputStream());
        ois = new ObjectInputStream(socket.getInputStream());
    }

    // Server constructor: wrap the socket created by ServerSocket.accept().
    public NetworkUtil(Socket s) throws IOException {
        this.socket = s;
        oos = new ObjectOutputStream(socket.getOutputStream());
        ois = new ObjectInputStream(socket.getInputStream());
    }

    // Read one complete Java object from the network.
    public Object read() throws IOException, ClassNotFoundException {
        return ois.readUnshared();
    }

    // Send one Java object to the remote computer.
    public void write(Object o) throws IOException {
        // writeUnshared() sends a fresh serialization instead of reusing an old object copy.
        oos.writeUnshared(o);
    }

    // Close both streams used by this connection.
    public void closeConnection() throws IOException {
        // Closing the streams releases the socket and network resources.
        ois.close();
        oos.close();
    }
}
