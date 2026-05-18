package gestionbib.entites;

public class Adherent {
    public static int inc = 1;
    private int id;
    private String nom;
    private String prenom;
    private int age;

    public Adherent() { this.id = inc++; }

    public Adherent(String nom, String prenom, int age) {
        this.id = inc++;
        this.nom = nom;
        this.prenom = prenom;
        this.age = age;
    }

    public String getNom() { return nom; }
    public void setNom(String nom) { this.nom = nom; }
    public String getPrenom() { return prenom; }
    public void setPrenom(String prenom) { this.prenom = prenom; }
    public int getAge() { return age; }
    public void setAge(int age) { this.age = age; }
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    @Override
    public String toString() {
        return "ID:" + id + " | " + nom + " " + prenom + " (" + age + " ans)";
    }
}
