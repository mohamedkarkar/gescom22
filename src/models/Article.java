package models;

public class Article {
    private int idArticle;
    private String designation;
    private double caArticle;
    private int qteStock;
    private double prix;
    private Famille uneFamille;
    private Tva uneTva;

    public Article(int idArticle, String designation, int qteStock, double prix, Tva uneTva, Famille uneFamille) {
        this.idArticle = idArticle;
        this.designation = designation;
        this.caArticle = 0;
        this.qteStock = qteStock;
        this.prix = prix;
        this.uneTva = uneTva;
        this.uneFamille = uneFamille;
    }

    public int getIdArticle() {
        return idArticle;
    }

    public String getDesignation() {
        return designation;
    }

    public double getCaArticle() {
        return caArticle;
    }

    public int getQteStock() {
        return qteStock;
    }

    public double getPrix() {
        return prix;
    }

    public Famille getUneFamille() {
        return uneFamille;
    }

    public Tva getUneTva() {
        return uneTva;
    }

    public void setCaArticle(double caArticle) {
        this.caArticle = caArticle;
    }

    public void setQteStock(int qteStock) {
        this.qteStock = qteStock;
    }
}