package models;

import java.util.ArrayList;
import java.util.List;

public class Representant {
    private int idRepresentant;
    private String nom;
    private String prenom;
    private double caRepresentant;
    private List<Client> lesClients;

    public Representant(int idRepresentant, String nom, String prenom, List<Client> lesClients) {
        this.idRepresentant = idRepresentant;
        this.nom = nom;
        this.prenom = prenom;
        this.caRepresentant = 0;
        this.lesClients = lesClients;
    }

    public Client getClientById(int idClient) {
        if (lesClients != null) {
            for (Client unClient : lesClients) {
                if (unClient.getIdClient() == idClient) {
                    return unClient;
                }
            }
        }
        return null;
    }

    public List<Client> getLesClients() {
        return lesClients;
    }

    public void setLesClients(List<Client> lesClients) {
        this.lesClients = lesClients;
    }

    public int getIdRepresentant() {
        return idRepresentant;
    }

    public String getNom() {
        return nom;
    }

    public String getPrenom() {
        return prenom;
    }

    public double getCaRepresentant() {
        return caRepresentant;
    }

    public void setCaRepresentant(double caRepresentant) {
        this.caRepresentant = caRepresentant;
    }
}