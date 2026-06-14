package org.example.lab3;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.stage.DirectoryChooser;
import javafx.stage.Stage;

import java.io.File;
import java.util.ArrayList;
import java.util.List;

public class MainController {

    @FXML
    private ImageView imageView;

    @FXML
    private Button firstButton;

    @FXML
    private Button previousButton;

    @FXML
    private Button nextButton;

    @FXML
    private Button lastButton;

    @FXML
    private Button slideshowButton;

    @FXML
    private Button openFolderButton;

    @FXML
    private ComboBox<String> filterBox;

    @FXML
    private Label positionLabel;

    @FXML
    private Label fileNameLabel;

    @FXML
    private Label fileSizeLabel;

    @FXML
    private Label exifLabel;

    private final List<File> images = new ArrayList<>();

    private int currentIndex = 0;

    @FXML
    public void initialize() {

        filterBox.getItems().addAll(
                "Все",
                "*.jpg",
                "*.png"
        );

        filterBox.setValue("Все");

        positionLabel.setText("0 из 0");
        fileNameLabel.setText("Файл не выбран");
        fileSizeLabel.setText("");
        exifLabel.setText("");

        openFolderButton.setOnAction(event -> openFolder());

        nextButton.setOnAction(event -> nextImage());

        previousButton.setOnAction(event -> previousImage());

        firstButton.setOnAction(event -> firstImage());

        lastButton.setOnAction(event -> lastImage());
    }

    private void openFolder() {

        DirectoryChooser chooser = new DirectoryChooser();
        chooser.setTitle("Выберите папку");

        Stage stage =
                (Stage) openFolderButton.getScene().getWindow();

        File folder = chooser.showDialog(stage);

        if (folder == null) {
            return;
        }

        loadImages(folder);
    }

    private void loadImages(File folder) {

        images.clear();

        File[] files = folder.listFiles();

        if (files == null) {
            return;
        }

        for (File file : files) {

            String name = file.getName().toLowerCase();

            if (name.endsWith(".png")
                    || name.endsWith(".jpg")
                    || name.endsWith(".jpeg")) {

                images.add(file);
            }
        }

        if (images.isEmpty()) {

            imageView.setImage(null);

            positionLabel.setText("0 из 0");
            fileNameLabel.setText("Изображения не найдены");
            fileSizeLabel.setText("");
            exifLabel.setText("");

            return;
        }

        currentIndex = 0;

        showImage();
    }

    private void showImage() {

        File file = images.get(currentIndex);

        Image image =
                new Image(file.toURI().toString());

        imageView.setImage(image);

        positionLabel.setText(
                (currentIndex + 1)
                        + " из "
                        + images.size()
        );

        fileNameLabel.setText(
                file.getName()
        );

        fileSizeLabel.setText(
                "Размер: "
                        + (file.length() / 1024)
                        + " КБ"
        );
    }

    private void nextImage() {

        if (images.isEmpty()) {
            return;
        }

        currentIndex++;

        if (currentIndex >= images.size()) {
            currentIndex = 0;
        }

        showImage();
    }

    private void previousImage() {

        if (images.isEmpty()) {
            return;
        }

        currentIndex--;

        if (currentIndex < 0) {
            currentIndex = images.size() - 1;
        }

        showImage();
    }

    private void firstImage() {

        if (images.isEmpty()) {
            return;
        }

        currentIndex = 0;

        showImage();
    }

    private void lastImage() {

        if (images.isEmpty()) {
            return;
        }

        currentIndex = images.size() - 1;

        showImage();
    }
}