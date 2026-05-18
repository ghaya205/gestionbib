package gestionbib.entites;

public class Livre {
    public static int inc = 1;
    private int id;
    private int nbPages;
    private String titre;
    private String contenu;
    private boolean dispo;

    public Livre() { this.id = inc++; }

    public Livre(int nbPages, String titre, String contenu, boolean dispo) {
        this.id = inc++;
        this.nbPages = nbPages;
        this.titre = titre;
        this.contenu = contenu;
        this.dispo = dispo;
    }

    public int getNbPages() { return nbPages; }
    public String getTitre() { return titre; }
    public String getContenu() { return contenu; }
    public boolean isDispo() { return dispo; }
    public void setNbPages(int nbPages) { this.nbPages = nbPages; }
    public void setTitre(String titre) { this.titre = titre; }
    public void setContenu(String contenu) { this.contenu = contenu; }
    public void setDispo(boolean dispo) { this.dispo = dispo; }
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    @Override
    public String toString() {
        return "ID:" + id + " | " + titre + " (" + nbPages + " pages) | " + (dispo ? "Disponible" : "Emprunté");
    }
}
