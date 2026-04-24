package models;

public class Ligne {
    private int qteCommande;
    private Article unArticle;

    public Ligne(int qteCommande, Article unArticle) {
        this.qteCommande = qteCommande;
        this.unArticle = unArticle;
    }

    public int getQteCommande() {
        return qteCommande;
    }

    public void setQteCommande(int qteCommande) {
        this.qteCommande = qteCommande;
    }

    public Article getUnArticle() {
        return unArticle;
    }

    public void setUnArticle(Article unArticle) {
        this.unArticle = unArticle;
    }
}