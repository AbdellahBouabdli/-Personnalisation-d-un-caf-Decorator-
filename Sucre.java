public class Sucre extends DecorateurBoisson {
    private double supplement = 1.0;

    public Sucre(Boisson b) {
        super(b);
    }

    @Override
    public String description() {
        return super.description() + ", Sucre";
    }

    @Override
    public double cout() {
        return super.cout() + supplement;
    }
}