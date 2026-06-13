package hust.soict.hedspi.javafx;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.scene.control.RadioButton;
import javafx.scene.shape.Circle;

public class PainterController {

    @FXML
    private Pane drawingArea;

    @FXML
    private RadioButton penButton;

    @FXML
    private RadioButton eraserButton;

    @FXML
    void clearButtonPressed(ActionEvent event) {
        drawingArea.getChildren().clear();
    }

    @FXML
    void drawingAreaMouseDragged(MouseEvent event) {

        Color color = Color.BLACK;

        if (eraserButton.isSelected()) {
            color = Color.WHITE;
        }

        Circle newCircle = new Circle(
                event.getX(),
                event.getY(),
                4,
                color);

        drawingArea.getChildren().add(newCircle);
    }
}