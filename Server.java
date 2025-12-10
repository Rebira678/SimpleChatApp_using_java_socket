import java.io.*;
import java.net.*;
import java.util.*;

public class Server {
    private static final int PORT = 1234;
    private static final List<ClientHandler> clients = new ArrayList<>();

    public static void main(String[] args) throws IOException {
        ServerSocket serverSocket = new ServerSocket(PORT);
        System.out.println("💠 Server running on port " + PORT);

        while (true) {
            Socket socket = serverSocket.accept();
            ClientHandler handler = new ClientHandler(socket, clients);
            clients.add(handler);
            new Thread(handler).start();
        }
    }

    // Remove client from list
    public static void removeClient(ClientHandler client) {
        clients.remove(client);
    }
}
