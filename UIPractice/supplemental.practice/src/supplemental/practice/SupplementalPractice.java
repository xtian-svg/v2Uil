/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package supplemental.practice;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

/**
 *
 * @author xtian
 */
public class SupplementalPractice extends Application {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        launch(args);
    }

    @Override
    public void start(Stage stage) throws Exception {
        FXMLLoader fXMLLoader = new FXMLLoader(getClass().getResource("DocumentExpenseSupplemental.fxml"));
        Scene scene = new Scene(fXMLLoader.load(), 1000, 830);
        stage.setTitle("Supplemental UI");
        stage.setScene(scene);
        stage.setMaximized(true);
        stage.show();
    }

}
