import java.net.*;

public class TimeClient {
    public static void main(String args[]) throws Exception {

        DatagramSocket socket = new DatagramSocket();

        InetAddress ip = InetAddress.getByName("localhost");

        String requestMsg = "TIME_REQUEST";

        byte[] sendData = requestMsg.getBytes();

        DatagramPacket sendPacket =
                new DatagramPacket(sendData,
                                   sendData.length,
                                   ip,
                                   9876);

        socket.send(sendPacket);

        byte[] receiveData = new byte[1024];

        DatagramPacket receivePacket =
                new DatagramPacket(receiveData,
                                   receiveData.length);

        socket.receive(receivePacket);

        String time =
                new String(receivePacket.getData(),
                           0,
                           receivePacket.getLength());

        System.out.println("Current Time: " + time);

        socket.close();
    }
}
