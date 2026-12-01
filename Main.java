public class Main {
    public static void main(String[] args) {
        // 1. Simple coffee
        Boisson b1 = new Cafe();
        System.out.println(b1.description() + " : " + b1.cout() + " DH");

        // 2. Coffee with milk
        Boisson b2 = new Lait(new Cafe());
        System.out.println(b2.description() + " : " + b2.cout() + " DH");

        // 3. Coffee with chocolate
        Boisson b3 = new Chocolat(new Cafe());
        System.out.println(b3.description() + " : " + b3.cout() + " DH");

        // 4. Coffee with milk and chocolate
        Boisson b4 = new Chocolat(new Lait(new Cafe()));
        System.out.println(b4.description() + " : " + b4.cout() + " DH");

        // 5. Coffee with milk, chocolate, and sugar
        Boisson b5 = new Sucre(new Chocolat(new Lait(new Cafe())));
        System.out.println(b5.description() + " : " + b5.cout() + " DH");
    }
}