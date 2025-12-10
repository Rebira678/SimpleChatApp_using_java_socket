import java.net.*;
import javax.swing.*;
import javax.swing.border.Border;
import java.awt.*;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.io.*;

public class Client extends JFrame {

    // Networking
    Socket socket;
    BufferedReader br;
    PrintWriter out;

    // GUI Components
    private JLabel heading = new JLabel("Client Area");
    private JTextArea messageArea = new JTextArea();
    private JTextField messageInput = new JTextField();
    private Font font = new Font("Roboto", Font.PLAIN, 20);

    private String nickname;

    public Client() {

        // Ask nickname BEFORE anything
        nickname = JOptionPane.showInputDialog(
                this,
                "Enter your nickname:",
                "Nickname",
                JOptionPane.PLAIN_MESSAGE
        );

        if (nickname == null || nickname.trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Nickname required!");
            System.exit(0);
        }

        try {
            System.out.println("Sending request to Server...");
            socket = new Socket("127.0.0.1", 1234);
            System.out.println("Connected.");

            br = new BufferedReader(new InputStreamReader(socket.getInputStream()));
            out = new PrintWriter(socket.getOutputStream());

            // SEND NICKNAME AS FIRST MESSAGE
            out.println(nickname);
            out.flush();

            createGUI();
            handleEvents();
            startReading();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }


    private void createGUI() {
        this.setTitle("Chat Client - " + nickname);
        this.setSize(600, 600);
        this.setLocationRelativeTo(null);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        heading.setFont(font);
        messageArea.setFont(font);
        messageInput.setFont(font);

        heading.setHorizontalAlignment(SwingConstants.CENTER);
        heading.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        messageArea.setEditable(false);

        this.setLayout(new BorderLayout());
        this.add(heading, BorderLayout.NORTH);
        this.add(new JScrollPane(messageArea), BorderLayout.CENTER);
        this.add(messageInput, BorderLayout.SOUTH);

        this.setVisible(true);
    }


    private void handleEvents() {
        messageInput.addKeyListener(new KeyListener() {
            @Override
            public void keyTyped(KeyEvent e) { }

            @Override
            public void keyPressed(KeyEvent e) { }

            @Override
            public void keyReleased(KeyEvent e) {
                if (e.getKeyCode() == 10) {  // Enter key

                    String contentToSend = messageInput.getText();

                    // DO NOT WRITE: "Me: "
                    out.println(contentToSend);
                    out.flush();

                    messageInput.setText("");
                    messageInput.requestFocus();
                }
            }
        });
    }


    public void startReading() {

        Runnable r1 = () -> {
            System.out.println("Reader started...");

            try {
                while (true) {
                    String msg = br.readLine();

                    if (msg == null) break;

                    if (msg.equals("exit")) {
                        JOptionPane.showMessageDialog(null, "Server ended chat.");
                        messageInput.setEnabled(false);
                        socket.close();
                        break;
                    }

                    // Display incoming message
                    messageArea.append(msg + "\n");
                }

            } catch (Exception e) {
                System.out.println("Connection closed!");
            }
        };

        new Thread(r1).start();
    }


    public static void main(String[] args) {
        System.out.println("Starting Client...");
        new Client();
    }
}
