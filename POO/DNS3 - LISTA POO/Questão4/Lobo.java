import java.util.Random;
public class Lobo extends Monstro implements Colorido{
    private String cor;
    private int numero;
    private double poderDeAtaqueMax;
    private int turno;

    public Lobo(Integer nivel){
        super(5000 + (int) Math.pow(nivel, 2), 500 + nivel, nivel);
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
        this.poderDeAtaqueMax = getPoderDeAtaque()*2; 
        this.turno = 0;
    }
    @Override
    public void esverdeado(){
        this.cor = "Esverdeado";
        //LOBO: NOS DOIS PRIMEIROS TURNOS MORDIDA
        System.out.println("LOBO VERDE CRIADO");
    }
    @Override
    public void amarelado(){
        this.cor = "Amarelado";
        //LOBO: DOIS PRIMEIROS TURNOS ARANHÃO
        System.out.println("LOBO AMARELO CRIADO");
    }
    @Override
    public void azulado(){
        this.cor = "Azulado";
        //LOBO: 2 PRIMEIROS TURNOS INVESTIDA
        System.out.println("LOBO AZUL CRIADO");
    }
    @Override
    public void roxo(){
        this.cor = "Roxo";
        //LOBO: NOS 3 PRIMEIROS TURNOS REALIZAM MORDIDA INVETIDA E ARANHÃO
        System.out.println("LOBO ROXO CRIADO");
    }
    @Override
    public void atacar(dummy atacado){
        Random gerador = new Random();
        this.turno++;
        if(this.cor == "Azulado" && this.turno<2){
            if (getPoderDeAtaque() * 1.1 < poderDeAtaqueMax) {
                usouInvestida();
                System.out.println("LOBO AUMENTOU O PODER EM 10%");
            } else {
                setPoderDeAtaque(poderDeAtaqueMax);
                System.out.println("LOBO MAXIMIZOU SEU PODER DE ATAQUE");
            }
        }else if(this.cor == "Amarelado" && this.turno<2){
            realizarAtaque("LOBO","ARRANHAO", atacado, atacado.getvida() *1.2, null);
        }else if(this.cor == "Roxo" && this.turno < 3){
            switch (this.turno) {
                case 0: realizarAtaque("LOBO","MORDIDA", atacado, getPoderDeAtaque(), "Aterrorizado"); break;
                case 1:{
                    if (getPoderDeAtaque() * 1.1 < poderDeAtaqueMax) {
                        usouInvestida();
                        System.out.println("LOBO AUMENTOU O PODER EM 10%");
                    } else {
                        setPoderDeAtaque(poderDeAtaqueMax);
                        System.out.println("LOBO MAXIMIZOU SEU PODER DE ATAQUE");
                    }
                }break;
                case 2:realizarAtaque("LOBO","ARRANHAO", atacado, atacado.getvida() *1.2, null);break;
            }
        }else{
            if(atacado.getEstado()=="Sangrando"||atacado.getEstado()=="Envenenado"||atacado.getEstado()=="Aterrorizado"){
                System.out.println(atacado.Estado());}
            int tipoAtaque = gerador.nextInt(6);
            switch (tipoAtaque) {
                case 0: realizarAtaque("LOBO","MORDIDA", atacado, getPoderDeAtaque(), "Aterrorizado"); break;
                case 1: realizarAtaque("LOBO","ATERRORIZACAO", atacado, 0, "Aterrorizado");break;
                case 2: realizarAtaque("LOBO","ARRANHAO", atacado, atacado.getvida() *1.2, null);break;
                case 3: realizarAtaque("LOBO","SANGRAMENTO", atacado, 0, "Sangrando");break;
                case 4: {
                    if (getPoderDeAtaque() * 1.1 < poderDeAtaqueMax) {
                        usouInvestida();
                        System.out.println("LOBO AUMENTOU O PODER EM 10%");
                    } else {
                        setPoderDeAtaque(poderDeAtaqueMax);
                        System.out.println("LOBO MAXIMIZOU SEU PODER DE ATAQUE");
                    }
                }break;
                case 5: realizarAtaque("LOBO","ENVENENAMENTO2", atacado, 0, "Envenenado");break;
            }
        }
    }
}
