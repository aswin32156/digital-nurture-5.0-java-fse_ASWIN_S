import java.io.*;
import java.net.*;

public class TCPClientServerChat {
    public static void main(String[] args) {
        if (args.length < 1) {
            System.out.println("Usage: java TCPClientServerChat <server|client> [port]");
            return;
        }

        int port = args.length > 1 ? Integer.parseInt(args[1]) : 8080;

        if (args[0].equalsIgnoreCase("server")) {
            startServer(port);
        } else if (args[0].equalsIgnoreCase("client")) {
            startClient(port);
        } else {
            System.out.println("Invalid mode. Use 'server' or 'client'.");
        }
    }

    private static void startServer(int port) {
        try (ServerSocket serverSocket = new ServerSocket(port)) {
            System.out.println("Server listening on port " + port);
            Socket socket = serverSocket.accept();
            System.out.println("Client connected: " + socket.getInetAddress());

            BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
            PrintWriter out = new PrintWriter(socket.getOutputStream(), true);
            BufferedReader console = new BufferedReader(new InputStreamReader(System.in));

            String inputLine;
            while (true) {
                if (in.ready() && (inputLine = in.readLine()) != null) {
                    System.out.println("Client: " + inputLine);
                }
                if (console.ready()) {
                    String msg = console.readLine();
                    out.println(msg);
                    if (msg.equalsIgnoreCase("bye")) break;
                }
            }
        } catch (IOException e) {
            System.out.println("Server error: " + e.getMessage());
        }
    }

    private static void startClient(int port) {
        try (Socket socket = new Socket("localhost", port)) {
            System.out.println("Connected to server.");

            BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
            PrintWriter out = new PrintWriter(socket.getOutputStream(), true);
            BufferedReader console = new BufferedReader(new InputStreamReader(System.in));

            String inputLine;
            while (true) {
                if (console.ready()) {
                    String msg = console.readLine();
                    out.println(msg);
                    if (msg.equalsIgnoreCase("bye")) break;
                }
                if (in.ready() && (inputLine = in.readLine()) != null) {
                    System.out.println("Server: " + inputLine);
                }
            }
        } catch (IOException e) {
            System.out.println("Client error: " + e.getMessage());
        }
    }
}
