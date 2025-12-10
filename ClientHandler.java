import java.io.*;
import java.net.*;
import java.util.List;

public class ClientHandler implements Runnable {
    private Socket socket;
    private BufferedReader br;
    private PrintWriter out;
    private String nickname;
    private List<ClientHandler> clients;

    public ClientHandler(Socket socket, List<ClientHandler> clients) {
        try {
            this.socket = socket;
            this.clients = clients;
            this.br = new BufferedReader(new InputStreamReader(socket.getInputStream()));
            this.out = new PrintWriter(socket.getOutputStream(), true);

            // First message from client is the nickname
            this.nickname = br.readLine();
            System.out.println(nickname + " connected!");
            broadcast(nickname + " joined the chat!");
        } catch (IOException e) {
            closeEverything();
        }
    }

    @Override
    public void run() {
        String message;

        try {
            while ((message = br.readLine()) != null) {
                if (message.equalsIgnoreCase("exit")) {
                    System.out.println(nickname + " disconnected.");
                    broadcast(nickname + " left the chat!");
                    closeEverything();
                    break;
                }
                String fullMessage = nickname + ": " + message;
                System.out.println(fullMessage);
                broadcast(fullMessage);
            }
        } catch (IOException e) {
            closeEverything();
        }
    }

    public void sendMessage(String message) {
        out.println(message);
    }

    private void broadcast(String message) {
        for (ClientHandler client : clients) {
            client.sendMessage(message);
        }
    }

    private void closeEverything() {
        try {
            Server.removeClient(this);
            if (br != null) br.close();
            if (out != null) out.close();
            if (socket != null) socket.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
