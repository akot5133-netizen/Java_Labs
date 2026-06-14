package org.example.lab3;

import com.drew.imaging.ImageMetadataReader;
import com.drew.metadata.Metadata;
import com.drew.metadata.exif.ExifIFD0Directory;

import javafx.animation.FadeTransition;
import javafx.animation.KeyFrame;
import javafx.animation.ScaleTransition;
import javafx.animation.Timeline;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.stage.DirectoryChooser;
import javafx.stage.Stage;
import javafx.util.Duration;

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

    private ImageIterator iterator;

    private File currentFolder;

    private Timeline slideshow;

    private boolean slideshowRunning = false;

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

        slideshowButton.setOnAction(
                event -> toggleSlideshow()
        );

        filterBox.setOnAction(
                event -> applyFilter()
        );
    }

    private void openFolder() {

        DirectoryChooser chooser =
                new DirectoryChooser();

        chooser.setTitle(
                "Выберите папку"
        );

        Stage stage =
                (Stage) openFolderButton
                        .getScene()
                        .getWindow();

        File folder =
                chooser.showDialog(stage);

        if (folder == null) {
            return;
        }

        currentFolder = folder;

        loadImages(folder);
    }

    private void loadImages(File folder) {

        images.clear();

        File[] files = folder.listFiles();

        if (files == null) {
            return;
        }

        String filter =
                filterBox.getValue();

        for (File file : files) {

            String name =
                    file.getName()
                            .toLowerCase();

            boolean addFile = false;

            if ("Все".equals(filter)) {

                addFile =
                        name.endsWith(".png")
                                || name.endsWith(".jpg")
                                || name.endsWith(".jpeg");
            }

            if ("*.jpg".equals(filter)) {

                addFile =
                        name.endsWith(".jpg")
                                || name.endsWith(".jpeg");
            }

            if ("*.png".equals(filter)) {

                addFile =
                        name.endsWith(".png");
            }

            if (addFile) {
                images.add(file);
            }
        }

        if (images.isEmpty()) {

            imageView.setImage(null);

            positionLabel.setText(
                    "0 из 0"
            );

            fileNameLabel.setText(
                    "Изображения не найдены"
            );

            fileSizeLabel.setText("");

            exifLabel.setText("");

            return;
        }

        iterator =
                new ImageIterator(images);

        showImage();
    }

    private void showImage() {

        if (iterator == null
                || iterator.size() == 0) {
            return;
        }

        File file =
                iterator.current();

        Image image =
                new Image(
                        file.toURI().toString()
                );

        imageView.setImage(image);

        FadeTransition fade =
                new FadeTransition(
                        Duration.seconds(0.5),
                        imageView
                );

        fade.setFromValue(0.0);
        fade.setToValue(1.0);

        ScaleTransition scale =
                new ScaleTransition(
                        Duration.seconds(0.5),
                        imageView
                );

        scale.setFromX(0.9);
        scale.setFromY(0.9);

        scale.setToX(1.0);
        scale.setToY(1.0);

        fade.play();
        scale.play();

        positionLabel.setText(
                (iterator.getCurrentIndex() + 1)
                        + " из "
                        + iterator.size()
        );

        fileNameLabel.setText(
                file.getName()
        );

        fileSizeLabel.setText(
                "Размер: "
                        + (file.length() / 1024)
                        + " КБ"
        );

        try {

            Metadata metadata =
                    ImageMetadataReader.readMetadata(file);

            ExifIFD0Directory directory =
                    metadata.getFirstDirectoryOfType(
                            ExifIFD0Directory.class
                    );

            if (directory != null) {

                String camera =
                        directory.getString(
                                ExifIFD0Directory.TAG_MODEL
                        );

                if (camera == null) {
                    camera = "Не указана";
                }

                exifLabel.setText(
                        "Камера: " + camera
                );

            } else {

                exifLabel.setText(
                        "EXIF данные отсутствуют"
                );
            }

        } catch (Exception e) {

            exifLabel.setText(
                    "EXIF данные отсутствуют"
            );
        }
    }

    private void nextImage() {

        if (iterator == null) {
            return;
        }

        iterator.next();

        showImage();
    }

    private void previousImage() {

        if (iterator == null) {
            return;
        }

        iterator.previous();

        showImage();
    }

    private void firstImage() {

        if (iterator == null) {
            return;
        }

        iterator.first();

        showImage();
    }

    private void lastImage() {

        if (iterator == null) {
            return;
        }

        iterator.last();

        showImage();
    }

    private void applyFilter() {

        if (currentFolder == null) {
            return;
        }

        loadImages(currentFolder);
    }

    private void toggleSlideshow() {

        if (!slideshowRunning) {

            slideshow =
                    new Timeline(
                            new KeyFrame(
                                    Duration.seconds(2),
                                    event -> nextImage()
                            )
                    );

            slideshow.setCycleCount(
                    Timeline.INDEFINITE
            );

            slideshow.play();

            slideshowRunning = true;

            slideshowButton.setText(
                    "Стоп"
            );

        } else {

            slideshow.stop();

            slideshowRunning = false;

            slideshowButton.setText(
                    "Автопросмотр"
            );
        }
    }
}