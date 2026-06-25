package ui;

import client.Client;
import client.ClientSession;

import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

import model.UserAccount;
import network.Request;
import network.Response;

public class LoginUI {

    public void show(Stage stage) {

        Label title = new Label("SHOE STORE SYSTEM");
        title.setStyle("-fx-font-size:18px; -fx-font-weight:bold;");

        TextField txtUser = new TextField();
        txtUser.setPromptText("Username");

        PasswordField txtPass = new PasswordField();
        txtPass.setPromptText("Password");

        Label msg = new Label();

        Button btnLogin = new Button("Login");
        Button btnRegister = new Button("Register");

        btnLogin.setOnAction(e -> {

            String username = txtUser.getText().trim();
            String password = txtPass.getText().trim();

            if (username.isEmpty() || password.isEmpty()) {
                msg.setText("Vui lòng nhập đầy đủ thông tin!");
                return;
            }

            Response res = Client.send(
                    new Request("LOGIN", username + ":" + password)
            );

            if (res.isSuccess()) {


                UserAccount user = (UserAccount) res.getData();

                ClientSession.setCurrentUser(user);

                msg.setText("Login success!");

                new MainMenuUI().show(stage);

            } else {
                msg.setText(res.getMessage());
            }
        });

        btnRegister.setOnAction(e ->
                new RegisterUI().show(stage)
        );

        VBox root = new VBox(10);
        root.setAlignment(Pos.CENTER);

        root.getChildren().addAll(
                title,
                txtUser,
                txtPass,
                btnLogin,
                btnRegister,
                msg
        );

        Scene scene = new Scene(root, 400, 300);

        stage.setTitle("Login");
        stage.setScene(scene);
        stage.show();
    }
}