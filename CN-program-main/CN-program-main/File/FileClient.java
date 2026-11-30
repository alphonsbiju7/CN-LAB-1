import java.io.*;
import java.net.*;
import java.util.Scanner;

public class FileClient {
    public static void main(String args[]) throws Exception {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Server IP: ");
        String ip = sc.nextLine();

        System.out.print("Enter Port Number: ");
        int port = Integer.parseInt(sc.nextLine());

        Socket socket = new Socket(ip, port);

        DataInputStream in =
                new DataInputStream(socket.getInputStream());

        DataOutputStream out =
                new DataOutputStream(socket.getOutputStream());

        System.out.print("Enter File Name: ");
        String fileName = sc.nextLine();

        out.writeUTF(fileName);

        System.out.println("\nFile Contents:");

        String line;

        while(true) {

            line = in.readUTF();

            if(line.equals("END"))
                break;

            System.out.println(line);
        }

        socket.close();
        sc.close();
    }
}
