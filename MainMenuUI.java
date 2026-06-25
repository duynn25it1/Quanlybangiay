package ui;

import client.ClientSession;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.*;
import javafx.stage.Stage;
import model.UserAccount;

public class MainMenuUI {

    private BorderPane root = new BorderPane();

    public void show(Stage stage) {

        Label title = new Label("SHOE STORE MANAGEMENT");
        title.setStyle("-fx-font-size: 20px; -fx-font-weight: bold;");

        StackPane header = new StackPane(title);
        header.setPadding(new Insets(15));

        root.setTop(header);

        VBox sidebar = new VBox(10);
        sidebar.setPadding(new Insets(10));

        Button dashboardBtn = new Button("Dashboard");
        Button productBtn = new Button("Product");
        Button customerBtn = new Button("Customer");
        Button orderBtn = new Button("Order");
        Button paymentBtn = new Button("Payment");
        Button logoutBtn = new Button("Logout");

        dashboardBtn.setMaxWidth(Double.MAX_VALUE);
        productBtn.setMaxWidth(Double.MAX_VALUE);
        customerBtn.setMaxWidth(Double.MAX_VALUE);
        orderBtn.setMaxWidth(Double.MAX_VALUE);
        paymentBtn.setMaxWidth(Double.MAX_VALUE);
        logoutBtn.setMaxWidth(Double.MAX_VALUE);

        sidebar.getChildren().addAll(
                dashboardBtn,
                productBtn,
                customerBtn,
                orderBtn,
                paymentBtn,
                logoutBtn
        );

        root.setLeft(sidebar);

        root.setCenter(new DashboardUI().getView());

        dashboardBtn.setOnAction(e ->
                root.setCenter(new DashboardUI().getView()));

        productBtn.setOnAction(e ->
                root.setCenter(new ProductUI().getView()));

        customerBtn.setOnAction(e ->
                root.setCenter(new CustomerUI().getView()));

        orderBtn.setOnAction(e ->
                root.setCenter(new OrderUI().getView()));

        paymentBtn.setOnAction(e ->
                root.setCenter(new PaymentUI().getView()));

        logoutBtn.setOnAction(e -> {
            ClientSession.clear();
            new LoginUI().show(stage);
        });


        UserAccount user = ClientSession.getCurrentUser();

        if (user == null || !"ADMIN".equalsIgnoreCase(user.getRole())) {

            productBtn.setDisable(true);
            orderBtn.setDisable(true);
            paymentBtn.setDisable(true);
        }

        Scene scene = new Scene(root, 1200, 700);

        stage.setScene(scene);
        stage.setTitle("Main Menu");
        stage.show();
    }
}