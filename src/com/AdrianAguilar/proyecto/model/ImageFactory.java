package com.AdrianAguilar.proyecto.model;

import javafx.scene.image.Image;

import java.util.Objects;

public class ImageFactory {
    public static Image load(Imagenes img) {
        return new Image(
                Objects.requireNonNull( ImageFactory.class.getResourceAsStream(img.getRuta()) )
        );
    }
}
