package ui;

import client.Client;
import javafx.collections.FXCollections;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import model.Order;
import network.Request;
import network.Response;

import java.util.Date;
import java.util.List;

public class OrderUI {

    public VBox getView() {

        VBox root = new VBox(10);

        TableView<Order> table = new TableView<>();

        TableColumn<Order, Integer> idCol = new TableColumn<>("ID");
        TableColumn<Order, Integer> customerCol = new TableColumn<>("CustomerID");
        TableColumn<Order, Date> dateCol = new TableColumn<>("Date");
        TableColumn<Order, Double> totalCol = new TableColumn<>("Total");

        table.getColumns().addAll(idCol, customerCol, dateCol, totalCol);

        idCol.setCellValueFactory(c ->
                new javafx.beans.property.SimpleObjectProperty<>(c.getValue().getId()));

        customerCol.setCellValueFactory(c ->
                new javafx.beans.property.SimpleObjectProperty<>(c.getValue().getCustomerId()));

        dateCol.setCellValueFactory(c ->
                new javafx.beans.property.SimpleObjectProperty<>(c.getValue().getOrderDate()));

        totalCol.setCellValueFactory(c ->
                new javafx.beans.property.SimpleObjectProperty<>(c.getValue().getTotalAmount()));

        Runnable load = () -> {

            Response res = Client.send(new Request("GET_ORDERS", null));

            if (res != null && res.isSuccess()) {

                List<Order> list = (List<Order>) res.getData();

                table.setItems(FXCollections.observableArrayList(list));
            }
        };

        load.run();

        TextField txtId = new TextField();
        TextField txtCustomerId = new TextField();
        TextField txtTotal = new TextField();

        txtId.setPromptText("ID");
        txtCustomerId.setPromptText("Customer ID");
        txtTotal.setPromptText("Total Amount");

        GridPane form = new GridPane();
        form.setHgap(10);
        form.setVgap(10);

        form.add(new Label("ID"), 0, 0);
        form.add(txtId, 1, 0);

        form.add(new Label("Customer ID"), 0, 1);
        form.add(txtCustomerId, 1, 1);

        form.add(new Label("Total"), 0, 2);
        form.add(txtTotal, 1, 2);

        Button add = new Button("Add");
        Button update = new Button("Update");
        Button delete = new Button("Delete");
        Button reload = new Button("Reload");

        HBox btnBox = new HBox(10, add, update, delete, reload);


        add.setOnAction(e -> {

            Order o = new Order(
                    0,
                    Integer.parseInt(txtCustomerId.getText()),
                    new Date(), // auto date
                    Double.parseDouble(txtTotal.getText())
            );

            Client.send(new Request("ADD_ORDER", o));
            load.run();
        });

        update.setOnAction(e -> {

            Order o = new Order(
                    Integer.parseInt(txtId.getText()),
                    Integer.parseInt(txtCustomerId.getText()),
                    new Date(),
                    Double.parseDouble(txtTotal.getText())
            );

            Client.send(new Request("UPDATE_ORDER", o));
            load.run();
        });

        delete.setOnAction(e -> {

            Client.send(new Request(
                    "DELETE_ORDER",
                    Integer.parseInt(txtId.getText())
            ));

            load.run();
        });

        reload.setOnAction(e -> load.run());

        table.setOnMouseClicked(e -> {

            Order o = table.getSelectionModel().getSelectedItem();

            if (o != null) {
                txtId.setText(String.valueOf(o.getId()));
                txtCustomerId.setText(String.valueOf(o.getCustomerId()));
                txtTotal.setText(String.valueOf(o.getTotalAmount()));
            }
        });

        root.getChildren().addAll(table, form, btnBox);

        return root;
    }
}