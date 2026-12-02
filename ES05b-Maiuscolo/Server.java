import java.io.*;
import java.net.*;

public class Server {
    public static void main(String[] args) throws IOException {
        ServerSocket server = new ServerSocket(5008);
        System.out.println("Server in attesa...");

        Socket socket = server.accept();
        System.out.println("Client connesso!");

        BufferedReader in = new BufferedReader(
            new InputStreamReader(socket.getInputStream()));

        PrintWriter out = new PrintWriter(
            socket.getOutputStream(), true);

        String messaggio = in.readLine();
        System.out.println("Messaggio ricevuto: " + messaggio);

        String maiuscolo = messaggio.toUpperCase();
        out.println(maiuscolo);

        socket.close();
        server.close();
    }
}

