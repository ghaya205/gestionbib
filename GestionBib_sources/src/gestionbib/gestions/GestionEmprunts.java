package gestionbib.gestions;

import gestionbib.entites.Emprunt;
import java.util.ArrayList;
import java.util.List;

public class GestionEmprunts {
    private List<Emprunt> emprunts = new ArrayList<>();

    public void ajouter(Emprunt e) { emprunts.add(e); }

    public void modifier(Emprunt e) {
        for (Emprunt x : emprunts) {
            if (x.getId() == e.getId()) {
                x.setAdherent(e.getAdherent());
                x.setLivre(e.getLivre());
                x.setDate(e.getDate());
                x.setDateLimite(e.getDateLimite());
            }
        }
    }

    public void supprimer(int id) {
        emprunts.removeIf(e -> e.getId() == id);
    }

    public Emprunt chercher(int id) {
        for (Emprunt e : emprunts) if (e.getId() == id) return e;
        return null;
    }

    public List<Emprunt> getEmprunts() { return emprunts; }
}
