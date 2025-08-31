
// Subclasse Bebida
public class Bebida extends Produto {
    private double volume;

    public Bebida(int id, String nome, double preco, int estoque, double volume) {
        super(id, nome, preco, estoque);
        this.volume = volume;
    }

    public double getVolume() { return volume; }

    @Override
    public String toString() {
        return super.toString() + ", Volume: " + volume + "ml";
    }
}