import java.io.*;
import java.net.*;
import java.util.Scanner;

public class ChatClient {
    public static void main(String args[]) throws Exception {

        Socket socket = new Socket("localhost", 5000);

        BufferedReader in =
                new BufferedReader(
                        new InputStreamReader(socket.getInputStream()));

        PrintWriter out =
                new PrintWriter(socket.getOutputStream(), true);

        Scanner sc = new Scanner(System.in);

        while(true) {

            System.out.print("Enter Message: ");

            String msg = sc.nextLine();

            out.println(msg);

            String reply = in.readLine();

            System.out.println(reply);
        }
    }
}
