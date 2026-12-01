public abstract class DecorateurBoisson implements Boisson {
    private Boisson boisson;

    public DecorateurBoisson(Boisson b) {
        this.boisson = b;
    }

    @Override
    public String description() {
        return boisson.description();
    }

    @Override
    public double cout() {
        return boisson.cout();
    }
}