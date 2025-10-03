/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package supplemental.practice;

import javafx.animation.KeyFrame;
import javafx.animation.KeyValue;
import javafx.animation.Timeline;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.layout.StackPane;
import javafx.stage.Stage;
import javafx.util.Duration;

/**
 *
 * @author xtian
 */
public class PressButton extends Application {

    public static void main(String[] args) {
        launch(args);
    }

    @Override
    public void start(Stage stage) throws Exception {
        Button btn = new Button("Click Me");
        btn.getStyleClass().add("red-button");

        // Timeline for fading background from red → transparent
        Timeline fadeOut = new Timeline(
                new KeyFrame(Duration.ZERO,
                        new KeyValue(btn.styleProperty(), "-fx-background-color: #A80000; -fx-text-fill: white;")),
                new KeyFrame(Duration.seconds(0.5),
                        new KeyValue(btn.styleProperty(), "-fx-background-color: transparent; -fx-text-fill: #A80000;"))
        );

        // On mouse release → play fade animation
        btn.setOnMouseReleased(e -> fadeOut.playFromStart());

        StackPane root = new StackPane(btn);
        Scene scene = new Scene(root, 300, 200);
        scene.getStylesheets().add(getClass().getResource("default-theme.css").toExternalForm());

        stage.setScene(scene);
        stage.setTitle("CSS Fade Out Button");
        stage.show();
    }
}
