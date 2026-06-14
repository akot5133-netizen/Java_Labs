package org.example.lab3;

import java.io.File;
import java.util.List;

public class ImageIterator {

    private final List<File> images;

    private int currentIndex = 0;

    public ImageIterator(List<File> images) {
        this.images = images;
    }

    public File next() {

        currentIndex++;

        if (currentIndex >= images.size()) {
            currentIndex = 0;
        }

        return images.get(currentIndex);
    }

    public File previous() {

        currentIndex--;

        if (currentIndex < 0) {
            currentIndex = images.size() - 1;
        }

        return images.get(currentIndex);
    }

    public File first() {

        currentIndex = 0;

        return images.get(currentIndex);
    }

    public File last() {

        currentIndex = images.size() - 1;

        return images.get(currentIndex);
    }

    public File current() {
        return images.get(currentIndex);
    }

    public int getCurrentIndex() {
        return currentIndex;
    }

    public int size() {
        return images.size();
    }
}