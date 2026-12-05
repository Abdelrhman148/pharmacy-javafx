package sample.view;

import javafx.beans.property.SimpleDoubleProperty;
import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import sample.model.Medicine;

import java.util.List;

public class ReportsView {

    private final VBox view;
    private final Button backToMedicinesButton;

    public ReportsView(List<Medicine> medicines) {
        this.view = new VBox(15);
        this.view.setPadding(new Insets(20));

        Label titleLabel = new Label("Pharmacy Reports - Low & Out of Stock");
        titleLabel.setStyle("-fx-font-size: 18px; -fx-font-weight: bold;");

        this.backToMedicinesButton = new Button("Back to Medicines");
        HBox topBar = new HBox(10, backToMedicinesButton);

        ObservableList<Medicine> lowStockList = FXCollections.observableArrayList();
        if (medicines != null) {
            for (Medicine m : medicines) {
                if (m.getQuantity() <= 10) {
                    lowStockList.add(m);
                }
            }
        }

        TableView<Medicine> table = new TableView<>(lowStockList);

        TableColumn<Medicine, String> nameCol = new TableColumn<>("Medicine");
        nameCol.setCellValueFactory(data -> new SimpleStringProperty(data.getValue().getName()));

        TableColumn<Medicine, Integer> qtyCol = new TableColumn<>("Quantity");
        qtyCol.setCellValueFactory(data -> new SimpleIntegerProperty(data.getValue().getQuantity()).asObject());

        TableColumn<Medicine, Double> priceCol = new TableColumn<>("Price");
        priceCol.setCellValueFactory(data -> new SimpleDoubleProperty(data.getValue().getPrice()).asObject());

        table.getColumns().addAll(nameCol, qtyCol, priceCol);

        Label summaryLabel = new Label("Low / Out-of-stock items count: " + lowStockList.size());

        this.view.getChildren().addAll(topBar, titleLabel, summaryLabel, table);
    }

    public VBox getView() {
        return view;
    }

    public Button getBackToMedicinesButton() {
        return backToMedicinesButton;
    }
}
