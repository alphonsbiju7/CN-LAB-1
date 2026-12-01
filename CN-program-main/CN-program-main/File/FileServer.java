import java.io.*;
import java.net.*;

public class FileServer {
    public static void main(String args[]) throws Exception {

        ServerSocket server = new ServerSocket(6000);

        System.out.println("File Server Started...");

        while(true) {

            Socket socket = server.accept();

            DataInputStream in =
                    new DataInputStream(socket.getInputStream());

            DataOutputStream out =
                    new DataOutputStream(socket.getOutputStream());

            String fileName = in.readUTF();

            File file = new File(fileName);

            if(file.exists()) {

                BufferedReader fileReader =
                        new BufferedReader(
                                new FileReader(file));

                String line;

                while((line = fileReader.readLine()) != null) {
                    out.writeUTF(line);
                }

                out.writeUTF("END");

                fileReader.close();

            } else {

                out.writeUTF("File Not Found");
                out.writeUTF("END");
            }

            socket.close();
        }

    }
}
