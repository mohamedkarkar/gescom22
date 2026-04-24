package models;

public class Categorie {
    private int idCategorie;
    private String libCategorie;

    public Categorie(int idCategorie, String libCategorie) {
        this.idCategorie = idCategorie;
        this.libCategorie = libCategorie;
    }

    public int getIdCategorie() {
        return idCategorie;
    }

    public String getLibCategorie() {
        return libCategorie;
    }
}