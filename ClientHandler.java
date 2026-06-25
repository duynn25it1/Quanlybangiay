package server;

import dao.UserDAO;
import model.UserAccount;
import network.Request;
import network.Response;
import security.PasswordUtils;

import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.net.Socket;

public class ClientHandler implements Runnable {

    private Socket socket;
    private UserDAO userDAO = new UserDAO();

    public ClientHandler(Socket socket) {
        this.socket = socket;
    }

    @Override
    public void run() {

        try (
                ObjectOutputStream out =
                        new ObjectOutputStream(socket.getOutputStream());

                ObjectInputStream in =
                        new ObjectInputStream(socket.getInputStream())
        ) {

            // ✅ FIX: đúng package
            Request req = (Request) in.readObject();

            Response res = handle(req);

            out.writeObject(res);
            out.flush();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private Response handle(Request req) {

        switch (req.getAction()) {

            case "LOGIN": {

                String[] data =
                        ((String) req.getData()).split(":");

                UserAccount user =
                        userDAO.login(data[0], data[1]);

                if (user != null) {

                    // ✅ FIX ORDER: success, message, data
                    return new Response(
                            true,
                            "Login success",
                            user
                    );
                }

                return new Response(
                        false,
                        "Sai tài khoản",
                        null
                );
            }

            case "REGISTER": {

                String[] data =
                        ((String) req.getData()).split(":");

                if (userDAO.existsUsername(data[0])) {

                    return new Response(
                            false,
                            "Username đã tồn tại",
                            null
                    );
                }

                UserAccount newUser = new UserAccount(
                        0,
                        data[0],
                        PasswordUtils.hashPassword(data[1]),
                        "USER"
                );

                userDAO.insertUser(newUser);

                return new Response(
                        true,
                        "Register success",
                        null
                );
            }

            default:
                return new Response(
                        false,
                        "Unknown action",
                        null
                );
        }
    }
}