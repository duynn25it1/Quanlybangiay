package client;

import network.Request;
import network.Response;

import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.net.Socket;

public class Client {

    private static final String HOST = "localhost";
    private static final int PORT = 9000;

    public static Response send(Request req) {

        try (Socket socket = new Socket(HOST, PORT)) {

            ObjectOutputStream out =
                    new ObjectOutputStream(socket.getOutputStream());

            ObjectInputStream in =
                    new ObjectInputStream(socket.getInputStream());

            out.writeObject(req);
            out.flush();

            return (Response) in.readObject();

        } catch (Exception e) {
            return new Response(false, null, "Server error");
        }
    }


}