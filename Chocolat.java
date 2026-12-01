public class Chocolat extends DecorateurBoisson {
    private double supplement = 3.0;

    public Chocolat(Boisson b) {
        super(b);
    }

    @Override
    public String description() {
        return super.description() + ", Chocolat";
    }

    @Override
    public double cout() {
        return super.cout() + supplement;
    }
}