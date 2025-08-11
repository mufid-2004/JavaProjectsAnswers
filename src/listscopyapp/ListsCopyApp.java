package listscopyapp;

import javafx.application.Application;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class ListsCopyApp extends Application {

    @Override
    public void start(Stage stage) {
        ListView<String> list1 = new ListView<>();
        ListView<String> list2 = new ListView<>();

        ObservableList<String> data = FXCollections.observableArrayList(
                "Apple", "Banana", "Orange", "Grapes", "Watermelon"
        );
        list1.setItems(data);

        list1.getSelectionModel().setSelectionMode(SelectionMode.MULTIPLE);

        Button copyBtn = new Button("Copy >>>");
        copyBtn.setPrefWidth(110);
        copyBtn.setMinWidth(110);
       

        copyBtn.setOnAction(e -> {
            ObservableList<String> selected = list1.getSelectionModel().getSelectedItems();
            if (selected.isEmpty()) {
                Alert a = new Alert(Alert.AlertType.WARNING);
                a.setTitle("Warning");
                a.setHeaderText(null);
                a.setContentText("No item selections");
                a.showAndWait();
            } else {
                list2.getItems().addAll(selected);
            }
        });

        VBox v1 = new VBox(5, new Label("List 1"), list1);
        VBox v2 = new VBox(5, new Label("List 2"), list2);

        
        VBox vbBtn = new VBox(copyBtn);
        vbBtn.setAlignment(Pos.CENTER);
        vbBtn.setPadding(new Insets(0, 5, 0, 5));
        vbBtn.setPrefWidth(130); 

        HBox root = new HBox(10, v1, vbBtn, v2);
        root.setPadding(new Insets(10));

        HBox.setHgrow(list1, Priority.ALWAYS);
        HBox.setHgrow(list2, Priority.ALWAYS);
        list1.setPrefWidth(180);
        list2.setPrefWidth(180);

        Scene sc = new Scene(root, 600, 350);
        stage.setScene(sc);
        stage.setTitle("List Copy");
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
