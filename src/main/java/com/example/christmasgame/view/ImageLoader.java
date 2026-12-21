package com.example.christmasgame.view;

import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;

public final class ImageLoader {
    private ImageLoader() {
    }

    public static BufferedImage load(String fileName) throws IOException {
        String resourceName = "/assets/" + fileName;
        try (InputStream input = ImageLoader.class.getResourceAsStream(resourceName)) {
            if (input != null) {
                return ImageIO.read(input);
            }
        }

        File[] possibleFiles = {
                new File("assets", fileName),
                new File("src/main/resources/assets", fileName),
                new File(fileName)
        };

        for (File file : possibleFiles) {
            if (file.isFile()) {
                return ImageIO.read(file);
            }
        }

        throw new IOException("Липсва изображение: " + fileName);
    }
}
