
import java.io.*;
import java.net.*;
import java.util.*;

public class Client {
    public static void main(String[] args) throws Exception {

        Socket socket = new Socket("localhost", 9002);
        Scanner sc = new Scanner(System.in);
        Random rand = new Random();

        System.out.print("Enter order of matrix : ");
        int n = sc.nextInt();

        int[][] matrix = new int[n][n];

        // Generate random matrix
        for (int i = 0; i < n; i++)
            for (int j = 0; j < n; j++)
                matrix[i][j] = rand.nextInt(50) + 1;

        // Select matrix type randomly
        int type = rand.nextInt(4);

        // Make the selected matrix type
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                if (type == 0 && i > j)
                    matrix[i][j] = 0;

                else if (type == 1 && i < j)
                    matrix[i][j] = 0;

                else if (type == 2 && i != j)
                    matrix[i][j] = 0;
            }
        }

        System.out.println("\nGenerated Matrix:");
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++)
                System.out.print(matrix[i][j] + " ");
            System.out.println();
        }

        // Send matrix to server
        ObjectOutputStream out =
            new ObjectOutputStream(socket.getOutputStream());

        out.writeInt(n);
        out.writeObject(matrix);
        out.flush();

        // Receive result
        DataInputStream in =
            new DataInputStream(socket.getInputStream());

        String result = in.readUTF();

        System.out.println("\nMatrix Type : " + result);

        socket.close();
    }
}
