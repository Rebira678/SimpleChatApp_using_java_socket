---

# SimpleChatApp

A Java-based multi-client chat application with GUI using Swing and sockets. Users can connect to the server, choose a nickname, and chat in real-time with multiple clients.

---

## Features

* Multi-client support
* GUI with Swing (`JFrame`, `JTextArea`, `JTextField`)
* Nickname support for each client
* Join/leave notifications
* Broadcast messages to all connected clients

---

## Requirements

* Java JDK 17 or above
* IDE (IntelliJ IDEA, Eclipse, etc.)
* Optional: `cc.png` and `ss.png` icons for client/server GUI

---

## Project Structure

```
SimpleChatApp/
│
├── src/
│   ├── Server.java
│   ├── ClientHandler.java
│   └── Client.java
```

---

## How to Run

1. **Start the Server**

   * Run `Server.java`
   * The server will start on port `1234`

2. **Start Clients**

   * Run `Client.java`
   * Enter a nickname when prompted
   * You can run multiple instances to chat with different users

3. **Chatting**

   * Type your message in the input field and press **Enter**
   * All connected clients will see the messages
   * Type `exit` to leave the chat

---

## Notes

* Make sure the server is running before starting any client.
* All clients must connect to the same server IP and port (`127.0.0.1:1234` by default).
* The GUI is simple but can be enhanced with colors, emojis, or notifications.

---

