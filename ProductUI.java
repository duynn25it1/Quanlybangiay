package ui;

import client.ClientSession;
import javafx.collections.FXCollections;
import javafx.geometry.Insets;
import javafx.scene.control.*;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import model.Product;
import service.ProductService;

import java.util.List;

public class ProductUI {

    public VBox getView() {

        VBox layout = new VBox(10);
        layout.setPadding(new Insets(15));

        Label title = new Label("QUẢN LÝ SẢN PHẨM");


        TableView<Product> table = new TableView<>();

        TableColumn<Product, Integer> idCol =
                new TableColumn<>("ID");

        TableColumn<Product, String> nameCol =
                new TableColumn<>("Tên");

        TableColumn<Product, String> sizeCol =
                new TableColumn<>("Size");

        TableColumn<Product, Double> priceCol =
                new TableColumn<>("Giá");

        TableColumn<Product, Integer> quantityCol =
                new TableColumn<>("Số lượng");

        table.getColumns().addAll(
                idCol, nameCol, sizeCol, priceCol, quantityCol
        );


        idCol.setCellValueFactory(c ->
                new javafx.beans.property.SimpleObjectProperty<>(
                        c.getValue().getId()));

        nameCol.setCellValueFactory(c ->
                new javafx.beans.property.SimpleStringProperty(
                        c.getValue().getName()));

        sizeCol.setCellValueFactory(c ->
                new javafx.beans.property.SimpleStringProperty(
                        c.getValue().getSize()));

        priceCol.setCellValueFactory(c ->
                new javafx.beans.property.SimpleObjectProperty<>(
                        c.getValue().getPrice()));

        quantityCol.setCellValueFactory(c ->
                new javafx.beans.property.SimpleObjectProperty<>(
                        c.getValue().getQuantity()));

        ProductService service = new ProductService();


        Runnable loadData = () -> {
            List<Product> list = service.getProducts();
            table.setItems(FXCollections.observableArrayList(list));
        };

        loadData.run();

        TextField txtSearch = new TextField();
        txtSearch.setPromptText("Tìm theo tên sản phẩm...");

        Button btnSearch = new Button("Search");
        Button btnRefresh = new Button("Refresh");

        HBox searchBox = new HBox(10, txtSearch, btnSearch, btnRefresh);

        btnSearch.setOnAction(e -> {

            String keyword = txtSearch.getText().trim();

            if (keyword.isEmpty()) {
                loadData.run();
                return;
            }

            List<Product> result =
                    service.searchProducts(keyword);

            table.setItems(
                    FXCollections.observableArrayList(result)
            );
        });

        btnRefresh.setOnAction(e -> loadData.run());

        TextField txtId = new TextField();
        TextField txtName = new TextField();
        TextField txtSize = new TextField();
        TextField txtPrice = new TextField();
        TextField txtQuantity = new TextField();

        GridPane form = new GridPane();
        form.setVgap(5);
        form.setHgap(5);

        form.add(new Label("ID"), 0, 0);
        form.add(txtId, 1, 0);

        form.add(new Label("Tên"), 0, 1);
        form.add(txtName, 1, 1);

        form.add(new Label("Size"), 0, 2);
        form.add(txtSize, 1, 2);

        form.add(new Label("Giá"), 0, 3);
        form.add(txtPrice, 1, 3);

        form.add(new Label("Số lượng"), 0, 4);
        form.add(txtQuantity, 1, 4);

        Button btnAdd = new Button("Thêm");
        Button btnUpdate = new Button("Sửa");
        Button btnDelete = new Button("Xóa");

        HBox buttons = new HBox(10,
                btnAdd, btnUpdate, btnDelete
        );

        table.setOnMouseClicked(e -> {
            Product p = table.getSelectionModel().getSelectedItem();
            if (p != null) {
                txtId.setText(String.valueOf(p.getId()));
                txtName.setText(p.getName());
                txtSize.setText(p.getSize());
                txtPrice.setText(String.valueOf(p.getPrice()));
                txtQuantity.setText(String.valueOf(p.getQuantity()));
            }
        });

        btnAdd.setOnAction(e -> {

            Product p = new Product(
                    Integer.parseInt(txtId.getText()),
                    txtName.getText(),
                    "Unknown",
                    txtSize.getText(),
                    Double.parseDouble(txtPrice.getText()),
                    Integer.parseInt(txtQuantity.getText())
            );

            service.addProduct(p);
            loadData.run();
        });

        btnUpdate.setOnAction(e -> {

            Product p = new Product(
                    Integer.parseInt(txtId.getText()),
                    txtName.getText(),
                    "Unknown",
                    txtSize.getText(),
                    Double.parseDouble(txtPrice.getText()),
                    Integer.parseInt(txtQuantity.getText())
            );

            service.updateProduct(p);
            loadData.run();
        });

        btnDelete.setOnAction(e -> {

            int id = Integer.parseInt(txtId.getText());

            service.deleteProduct(id);
            loadData.run();
        });

        layout.getChildren().addAll(
                title,
                searchBox,
                table,
                form,
                buttons
        );

        return layout;
    }
}