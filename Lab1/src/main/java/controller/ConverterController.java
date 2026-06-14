package controller;

import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import model.ConverterModel;

import java.net.URL;
import java.util.ResourceBundle;

public class ConverterController implements Initializable {

    @FXML
    private TextField inputField;

    @FXML
    private ComboBox<String> fromBox;

    @FXML
    private ComboBox<String> toBox;

    @FXML
    private Label resultLabel;

    private final ConverterModel model =
            new ConverterModel();

    @Override
    public void initialize(URL url,
                           ResourceBundle resourceBundle) {

        fromBox.getItems().addAll(
                "RGB",
                "HEX",
                "HSL"
        );

        toBox.getItems().addAll(
                "RGB",
                "HEX",
                "HSL"
        );

        fromBox.setValue("RGB");
        toBox.setValue("HEX");
    }

    @FXML
    private void handleConvert() {

        try {

            String result =
                    model.convert(
                            inputField.getText(),
                            fromBox.getValue(),
                            toBox.getValue()
                    );

            resultLabel.setText(result);

        } catch (Exception e) {

            resultLabel.setText("Ошибка ввода");
        }
    }
}