import java.io.*;
import java.net.*;

public class ChatServer {
    public static void main(String args[]) throws Exception {

        ServerSocket server = new ServerSocket(5000);

        System.out.println("Chat Server Started...");

        Socket socket = server.accept();

        BufferedReader in =
                new BufferedReader(
                        new InputStreamReader(socket.getInputStream()));

        PrintWriter out =
                new PrintWriter(socket.getOutputStream(), true);

        String msg;

        while((msg = in.readLine()) != null) {

            System.out.println("Client: " + msg);

            out.println("Server Received: " + msg);
        }

        socket.close();
        server.close();
    }
}
