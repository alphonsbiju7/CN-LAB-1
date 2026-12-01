import java.net.*;
import java.util.Date;

public class TimeServer {
    public static void main(String args[]) throws Exception {

        DatagramSocket socket = new DatagramSocket(9876);

        byte[] receiveData = new byte[1024];

        System.out.println("Time Server Started...");

        while(true) {

            DatagramPacket receivePacket =
                    new DatagramPacket(receiveData,
                                       receiveData.length);

            socket.receive(receivePacket);

            String request =
                    new String(receivePacket.getData(),
                               0,
                               receivePacket.getLength());

            System.out.println("Received: " + request);

            String time = new Date().toString();

            byte[] sendData = time.getBytes();

            DatagramPacket sendPacket =
                    new DatagramPacket(sendData,
                                       sendData.length,
                                       receivePacket.getAddress(),
                                       receivePacket.getPort());

            socket.send(sendPacket);

            System.out.println("Time Sent");
        }
    }
}
