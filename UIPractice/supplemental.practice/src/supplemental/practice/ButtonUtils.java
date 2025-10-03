/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package supplemental.practice;

import javafx.animation.TranslateTransition;
import javafx.scene.control.Button;
import javafx.util.Duration;

/**
 *
 * @author xtian
 */
public class ButtonUtils {

    public static void addClickAnimation(Button button) {
        button.setOnMousePressed(e -> {
            TranslateTransition moveDown = new TranslateTransition(Duration.millis(120), button);
            moveDown.setToY(2);
            moveDown.play();
        });

        button.setOnMouseReleased(e -> {
            TranslateTransition moveUp = new TranslateTransition(Duration.millis(120), button);
            moveUp.setToY(0);
            moveUp.play();
        });
    }
}
