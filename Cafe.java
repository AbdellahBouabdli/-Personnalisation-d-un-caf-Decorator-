public class Cafe implements Boisson {
    private String nom;
    private double prix;

    public Cafe() {
        this.nom = "Café";
        this.prix = 10.0;
    }

    public Cafe(String nom, double prix) {
        this.nom = nom;
        this.prix = prix;
    }

    @Override
    public String description() {
        return nom;
    }

    @Override
    public double cout() {
        return prix;
    }
}