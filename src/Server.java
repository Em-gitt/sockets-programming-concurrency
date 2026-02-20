import java.io.*;
import java.net.*;

public class Server {
    private static final int PORT = 5000;

    public static void main(String[] args) throws IOException {
        ServerSocket serverSocket = new ServerSocket(PORT);
        IO.println("[Server] Listening on port " + PORT);

        while (true) {
            Socket client = serverSocket.accept();
            IO.println("[Server] Client connected: " + client.getInetAddress());
            new Thread(new ClientHandler(client)).start();
        }
    }
}

class ClientHandler implements Runnable {
    private Socket socket;

    public ClientHandler(Socket socket) {
        this.socket = socket;
    }

    @Override
    public void run() {
        try (
                BufferedReader input = new BufferedReader(new InputStreamReader(socket.getInputStream()));
                PrintWriter output = new PrintWriter(socket.getOutputStream(), true)
        ) {
            String message;
            while ((message = input.readLine()) != null) {
                IO.println("[Server] Event received: " + message);
                String ack = processEvent(message);
                output.println(ack);
                IO.println("[Server] ACK sent: " + ack);
            }
        } catch (IOException e) {
            IO.println("[Server] Client disconnected.");
        }
    }

    private String processEvent(String event) {
        if (event.startsWith("ORDER"))  return "ACK:ORDER_RECEIVED";
        if (event.startsWith("TICKET")) return "ACK:TICKET_PROCESSED";
        if (event.startsWith("PAYMENT")) return "ACK:PAYMENT_CONFIRMED";
        return "ACK:UNKNOWN_EVENT";
    }
}