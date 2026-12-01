public class Lait extends DecorateurBoisson {
    private double supplement = 2.0;

    public Lait(Boisson b) {
        super(b);
    }

    @Override
    public String description() {
        return super.description() + ", Lait";
    }

    @Override
    public double cout() {
        return super.cout() + supplement;
    }
}