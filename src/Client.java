import java.io.*;
import java.net.*;

public class Client {
    private static final String HOST = "localhost";
    private static final int PORT = 5000;

    public static void main(String[] args) throws IOException, InterruptedException {
        Socket socket = new Socket(HOST, PORT);
        PrintWriter output = new PrintWriter(socket.getOutputStream(), true);
        BufferedReader input = new BufferedReader(new InputStreamReader(socket.getInputStream()));

        IO.println("[Client] Connected to server.");

        String[] events = {
                "ORDER:Table3:2xPizza:$250",
                "TICKET:Table3:Total$250",
                "PAYMENT:Table3:Cash:$300:Change$50"
        };

        for (String event : events) {
            IO.println("[Client] Sending: " + event);
            output.println(event);
            String response = input.readLine();
            IO.println("[Client] Response: " + response);
            Thread.sleep(500);
        }

        socket.close();
        IO.println("[Client] Connection closed.");
    }
}