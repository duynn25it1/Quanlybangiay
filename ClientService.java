package client;

import shared.Request;
import shared.Response;

public class ClientService {

    private ClientConnection connection = new ClientConnection();

    public Response login(String u, String p) {
        return connection.sendRequest(
                new Request("LOGIN", u + ":" + p)
        );
    }

    public Response register(String u, String p) {
        return connection.sendRequest(
                new Request("REGISTER", u + ":" + p)
        );
    }
}