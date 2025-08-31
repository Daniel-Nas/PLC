import java.util.Random;
public class Rato extends Monstro implements Colorido{
    private String cor;
    private int numero;
    private double poderDeAtaqueMax;

    public Rato(Integer nivel){
        super(1000+nivel, 100 + nivel^2 , nivel);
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
        //Rato: primeiro a atacar no início do combate (NÃO JA ERA O PRIMEIRO?)
        System.out.println("RATO VERDE CRIADO");
    }
    @Override
    public void amarelado(){
        this.cor = "Amarelado";
        //Rato: capaz de aterrorizar a equipe no próximo ataque.
        System.out.println("RATO AMARELO CRIADO");
    }
    @Override
    public void azulado(){
        this.cor = "Azulado";
        //Rato: capaz de envenenar a equipe no próximo ataque.
        System.out.println("RATO AZUL CRIADO");
    }
    @Override
    public void roxo(){
        this.cor = "Roxo";
        //Rato: ataca 3 vezes por turno
        System.out.println("RATO ROXO CRIADO");
    }
    @Override
    public void atacar(dummy atacado){
        int vezes = 1;
        Random gerador = new Random();

        if(this.cor == "Azulado"){
            this.numero = gerador.nextInt(2);
            if(this.numero == 1){
                realizarAtaque("RATO","ENVENENAMENTO1", atacado, 0, "Envenenado");
            }
        }

        if(this.cor == "Amarelado"){
            this.numero = gerador.nextInt(2);
            if(this.numero == 1){
                realizarAtaque("RATO","ATERRORIZAÇÃO", atacado, 0, "Aterrorizado");
            }
        }
        if(this.cor == "Roxo"){vezes = 3;}

        if(atacado.getEstado()=="Sangrando"||atacado.getEstado()=="Envenenado"||atacado.getEstado()=="Aterrorizado"){
            System.out.println(atacado.Estado());}
            
        boolean atacouDuasVezes = false;
        for (int i = 0; i < vezes; i++) {
            int tipoAtaque = gerador.nextInt(6);
            switch (tipoAtaque) {
                case 0: realizarAtaque("RATO","MORDIDA", atacado, getPoderDeAtaque(), "Envenenado"); break;
                case 1: realizarAtaque("RATO","ATERRORIZACAO", atacado, 0, "Aterrorizado");break;
                case 2: realizarAtaque("RATO","ARRANHAO", atacado, 10 * getNivel(), null);break;
                case 3: realizarAtaque("RATO","SANGRAMENTO", atacado, 0, "Sangrando");break;
                case 4: {
                    realizarAtaque("RATO","INVESTIDA", atacado, 0, "Aterrorizado");
                    if (!atacouDuasVezes) {
                        vezes++;
                    }
                }break;
                case 5: realizarAtaque("RATO","ENVENENAMENTO2", atacado, 0, "Envenenado");break;
            }
        }
    }
}
