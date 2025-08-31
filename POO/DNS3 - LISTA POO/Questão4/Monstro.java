public abstract class Monstro implements MonstroI{
    protected  double vida;
    protected  String estado;
    protected  double poderDeAtaque;
    protected  Integer nivel;

    public Monstro(double vida,double poderDeAtaque,Integer nivel){
        this.vida = vida;
        this.poderDeAtaque = poderDeAtaque;
        this.nivel = nivel;
    }
    public void usouInvestida(){
        this.poderDeAtaque = this.poderDeAtaque * 1.1;
    }
    public void setPoderDeAtaque(double poderDeAtaqueMax){
        this.poderDeAtaque = poderDeAtaqueMax;
    }
    public void setVida(double vida) {
        this.vida = vida;
    }
    public Monstro(String estado){
        this.estado = estado;
    }

    public String getEstado() {
        return estado;
    }
    public double getVida() {
        return vida;
    }
    public Integer getNivel() {
        return nivel;
    }
    public double getPoderDeAtaque() {
        return poderDeAtaque;
    }

    public void atacar(dummy atacado){}
    @Override
    public boolean aindaVive(){
        if(vida>=0.0000001){return true;}else return false;
    }
    //MINHAS CLASSES RATO/LOBO/DRAGÃO ESTAVMA MUITO SUJA CRIEI UMA CLASSE PARA FAZER TODO O ATAQUE E PRINTAR O TEXTO
    protected void realizarAtaque(String monstro,String tipo, dummy alvo, double dano, String estado) {
        System.out.println(monstro +" EXECUTOU: " + tipo);
        if (estado != null) alvo.dummyestado(estado);
        if (dano > 0) alvo.danoSofrido(dano);
    }
    @Override
    public void mordida(){estado = "Vai Morder";}
    @Override
    public void arranhao(){estado = "Vai Morder";}
    @Override
    public void investida(){estado = "Vai Morder";}
    @Override
    public void sangra(){estado = "Sangramento";}
    @Override
    public void aterroriza(){estado = "Aterrorizante";}
    @Override
    public void envenena(){estado = "Venenoso";}
}