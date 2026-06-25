package hust.soict.dsai.javafx;

import javafx.fxml.FXML;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.control.ColorPicker;
import javafx.scene.input.MouseEvent;

public class PainterController {

    @FXML
    private Canvas canvas;

    @FXML
    private ColorPicker colorPicker;

    private GraphicsContext gc;

    @FXML
    public void initialize() {

        gc =
                canvas.getGraphicsContext2D();
    }

    @FXML
    public void mouseDragged(
            MouseEvent e
    ) {

        gc.setStroke(
                colorPicker.getValue()
        );

        gc.lineTo(
                e.getX(),
                e.getY()
        );

        gc.stroke();
    }
}