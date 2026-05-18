package gestionbib.gestions;

import gestionbib.entites.Livre;
import java.util.ArrayList;
import java.util.List;

public class GestionLivres {
    private List<Livre> livres = new ArrayList<>();

    public void ajouter(Livre livre) { livres.add(livre); }

    public void modifier(Livre livre) {
        for (Livre l : livres) {
            if (l.getId() == livre.getId()) {
                l.setNbPages(livre.getNbPages());
                l.setTitre(livre.getTitre());
                l.setContenu(livre.getContenu());
                l.setDispo(livre.isDispo());
            }
        }
    }

    public void supprimer(int id) {
        livres.removeIf(l -> l.getId() == id);
    }

    public Livre chercher(int id) {
        for (Livre l : livres) if (l.getId() == id) return l;
        return null;
    }

    public List<Livre> getLivres() { return livres; }
}
