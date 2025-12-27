package com.example.simpleapi.model;

public class Mensaje {

    private String mensaje;
    private String autor;
    private int version;

    public Mensaje(String mensaje, String autor, int version) {
        this.mensaje = mensaje;
        this.autor = autor;
        this.version = version;
    }

    public String getMensaje() {
        return mensaje;
    }

    public String getAutor() {
        return autor;
    }

    public int getVersion() {
        return version;
    }
}
