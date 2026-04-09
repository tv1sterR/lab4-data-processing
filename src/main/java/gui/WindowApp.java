package gui;

import core.DataProcessor;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

import java.util.Arrays;

public class WindowApp extends Application {

    @Override
    public void start(Stage stage) {
        TextArea inputArea = new TextArea();
        inputArea.setPromptText("Введите числа, по одному на строку...");

        Button processButton = new Button("Обработать");

        ListView<String> outputList = new ListView<>();

        processButton.setOnAction(e -> {
            String text = inputArea.getText();
            String[] lines = text.split("\\R");
            String[] result = DataProcessor.processPipeline(lines);
            outputList.getItems().setAll(Arrays.asList(result));
        });

        VBox root = new VBox(10,
                new Label("Входные данные:"),
                inputArea,
                processButton,
                new Label("Результат:"),
                outputList
        );
        root.setPrefSize(600, 400);
        root.setStyle("-fx-padding: 10; -fx-font-family: 'Segoe UI';");

        stage.setTitle("Lab4 – Data Processing (Variant 7)");
        stage.setScene(new Scene(root));
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
