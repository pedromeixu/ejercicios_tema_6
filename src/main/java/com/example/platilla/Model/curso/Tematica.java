package com.example.platilla.Model.curso;

public enum Tematica {
    PROGRAMACION("Programación"),
    REDES("Redes"),
    SISTEMAS("Sistemas"),
    OTROS("Otros");

    private final String displayName;

    Tematica(String displayName) {
        this.displayName = displayName;
    }

    public String getDisplayName() {
        return displayName;
    }
}
