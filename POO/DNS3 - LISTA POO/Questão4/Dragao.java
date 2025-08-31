import java.util.Random;
public class Dragao extends Monstro implements Colorido{
    private String cor;
    private int numero;
    private double poderDeAtaqueMax;

    public Dragao(Integer nivel){
        super(9999+(nivel/2), 999* Math.sqrt(nivel) , nivel);
        Random gerador = new Random();
        this.numero = gerador.nextInt(4);
        if(numero%4 == 0){
            esverdeado();
        }
        if(numero%4 == 1){
            amarelado();
        }
        if(numero%4 == 2){
            azulado();
        }
        if(numero%4 == 3){
            roxo();
        }
        this.poderDeAtaqueMax = getPoderDeAtaque()*1.5; 
    }
    @Override
    public void esverdeado(){
        this.cor = "Esverdeado";
        //Dragão: incrementa poder de ataque em 20%
        setPoderDeAtaque((999* Math.sqrt(nivel))*1.2);
        System.out.println("DRAGÃO VERDE CRIADO");
    }
    @Override
    public void amarelado(){
        this.cor = "Amarelado";
        //Dragão: ataca duas vezes por turno
        System.out.println("DRAGÃO AMARELO CRIADO");
    }
    @Override
    public void azulado(){
        this.cor = "Azulado";
        //Dragão: incrementa vida da criatura em 25%.
        setVida(9999+(nivel/2)*1.25);
        System.out.println("DRAGÃO AZUL CRIADO");
    }
    @Override
    public void roxo(){
        this.cor = "Roxo";
        //Dragão: incrementa poder de ataque em 50% e reduz vida em 25%
        setPoderDeAtaque((999* Math.sqrt(nivel))*1.2);
        setVida(9999+(nivel/2)*0.75);
        System.out.println("DRAGÃO ROXO CRIADO");
    }
    @Override
    public void atacar(dummy atacado) {
        int vezes = 1; // Número de ataques, inicialmente 1
    
        Random gerador = new Random();
    
        if(atacado.getEstado()=="Sangrando"||atacado.getEstado()=="Envenenado"||atacado.getEstado()=="Aterrorizado"){
            System.out.println(atacado.Estado());}

        if (this.cor.equals("Amarelado")) {
            vezes = 2; // Se for amarelado, ataca duas vezes
        }
    
        for (int i = 0; i < vezes; i++) {
            int tipoAtaque = gerador.nextInt(6);
            switch (tipoAtaque) {
                case 0: realizarAtaque("DRAGAO","MORDIDA", atacado, getPoderDeAtaque(), "Sangrando"); break;
                case 1: realizarAtaque("DRAGAO","ATERRORIZAÇÃO", atacado, 0, "Aterrorizado");break;
                case 2: realizarAtaque("DRAGAO","ARRANHÃO", atacado, 50 * getNivel(), null);break;
                case 3: realizarAtaque("DRAGAO","SANGRAMENTO", atacado, 0, "Sangrando");break;
                case 4: {
                    realizarAtaque("DRAGAO","INVESTIDA", atacado, 0, "Aterrorizado");
                    if (getPoderDeAtaque() * 1.1 < poderDeAtaqueMax) {
                        usouInvestida();
                        System.out.println("DRAGÃO AUMENTOU O PODER EM 10%");
                    } else {
                        setPoderDeAtaque(poderDeAtaqueMax);
                        System.out.println("DRAGÃO MAXIMIZOU SEU PODER DE ATAQUE");
                    }
                }break;
                case 5: realizarAtaque("DRAGAO","ENVENENAMENTO", atacado, 0, "Envenenado");break;
            }
        }
    }
}