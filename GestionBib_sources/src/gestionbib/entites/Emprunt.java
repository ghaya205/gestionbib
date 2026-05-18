package gestionbib.entites;

import java.util.Date;

public class Emprunt {
    public static int inc = 1;
    private int id;
    private Adherent adherent;
    private Livre livre;
    private Date date;
    private Date dateLimite;

    public Emprunt() { this.id = inc++; }

    public Emprunt(Adherent adherent, Livre livre, Date date, Date dateLimite) {
        this.id = inc++;
        this.adherent = adherent;
        this.livre = livre;
        this.date = date;
        this.dateLimite = dateLimite;
    }

    public Adherent getAdherent() { return adherent; }
    public Livre getLivre() { return livre; }
    public Date getDate() { return date; }
    public Date getDateLimite() { return dateLimite; }
    public void setAdherent(Adherent adherent) { this.adherent = adherent; }
    public void setLivre(Livre livre) { this.livre = livre; }
    public void setDate(Date date) { this.date = date; }
    public void setDateLimite(Date dateLimite) { this.dateLimite = dateLimite; }
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    @Override
    public String toString() {
        String adh = adherent != null ? adherent.getNom() + " " + adherent.getPrenom() : "?";
        String liv = livre != null ? livre.getTitre() : "?";
        return "ID:" + id + " | " + adh + " → " + liv + " | Limite: " + (dateLimite != null ? dateLimite : "?");
    }
}
