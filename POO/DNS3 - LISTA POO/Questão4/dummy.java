public class dummy {
    private double vida;
    private String estado;
    
    public void dummyestado(String estado){
        this.estado = estado;
    }
    public String Estado(){
        return "Dummy Está "+estado;
    }
    public String getEstado() {
        return estado;
    }
    public void danoSofrido(double dano){
        this.vida = this.vida - dano;
    }
    public double getvida(){
        return this.vida;
    }
    public void resete(){
        this.estado = "Normal";
        this.vida = Double.MAX_VALUE;
    }
}
