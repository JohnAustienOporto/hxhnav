package com.example.demo;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.layout.StackPane;
import javafx.stage.Stage;

public class HelloController {

    @FXML private StackPane cardEnhancer;
    @FXML private StackPane cardEmitter;
    @FXML private StackPane cardManipulator;
    @FXML private StackPane cardConjurer;
    @FXML private StackPane cardTransmuter;
    @FXML private StackPane cardSpecialist;

    @FXML
    public void initialize() {

        cardEnhancer.setOnMouseClicked(e -> openPage("enhancer-page.fxml", "Enhancer"));
        cardEmitter.setOnMouseClicked(e -> openPage("emitter-page.fxml", "Emitter"));
        cardManipulator.setOnMouseClicked(e -> openPage("manipulator-page.fxml", "Manipulator"));
        cardConjurer.setOnMouseClicked(e -> openPage("conjurer-page.fxml", "Conjurer"));
        cardTransmuter.setOnMouseClicked(e -> openPage("transmuter-page.fxml", "Transmuter"));
        cardSpecialist.setOnMouseClicked(e -> openPage("specialist-page.fxml", "Specialist"));
    }

    private void openPage(String fxmlFile, String title) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource(fxmlFile));
            Stage stage = new Stage();
            stage.setScene(new Scene(loader.load(), 450, 500));
            stage.setTitle(title);
            stage.show();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
