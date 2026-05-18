package gestionbib.gestions;

import gestionbib.entites.Adherent;
import java.util.ArrayList;
import java.util.List;

public class GestionAdherents {
    private List<Adherent> adherents = new ArrayList<>();

    public void ajouter(Adherent a) { adherents.add(a); }

    public void modifier(Adherent a) {
        for (Adherent x : adherents) {
            if (x.getId() == a.getId()) {
                x.setNom(a.getNom());
                x.setPrenom(a.getPrenom());
                x.setAge(a.getAge());
            }
        }
    }

    public void supprimer(int id) {
        adherents.removeIf(a -> a.getId() == id);
    }

    public Adherent chercher(int id) {
        for (Adherent a : adherents) if (a.getId() == id) return a;
        return null;
    }

    public List<Adherent> getAdherents() { return adherents; }
}
