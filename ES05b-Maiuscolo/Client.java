import java.io.*;
import java.net.*;
import java.util.Scanner;

public class Client {
    public static void main(String[] args) throws IOException {
        try (Socket socket = new Socket("localhost", 5008);
             Scanner tastiera = new Scanner(System.in)) {

            BufferedReader in = new BufferedReader(
                new InputStreamReader(socket.getInputStream()));

            PrintWriter out = new PrintWriter(
                socket.getOutputStream(), true);

            System.out.print("Inserisci un messaggio: ");
            String messaggio = tastiera.nextLine();

            out.println(messaggio);

            String risposta = in.readLine();
            System.out.println("Risposta del server: " + risposta);
        }
    }
}

