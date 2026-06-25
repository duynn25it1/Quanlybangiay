package ui;

import javafx.geometry.Insets;
import javafx.scene.control.Label;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.VBox;

public class DashboardUI {

    public VBox getView() {

        VBox root = new VBox(20);
        root.setPadding(new Insets(20));

        Label title = new Label("DASHBOARD");
        title.setStyle("-fx-font-size: 24px; -fx-font-weight: bold;");

        GridPane stats = new GridPane();
        stats.setHgap(20);
        stats.setVgap(20);

        stats.add(new Label("👟 Tổng sản phẩm: 0"), 0, 0);
        stats.add(new Label("👤 Tổng khách hàng: 0"), 1, 0);

        stats.add(new Label("📦 Tổng đơn hàng: 0"), 0, 1);
        stats.add(new Label("💰 Doanh thu: 0 VNĐ"), 1, 1);

        root.getChildren().addAll(title, stats);

        return root;
    }
}