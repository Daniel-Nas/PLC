public class main {
    public static void main(String[]args){
        // inicie uma nova instância de Dummy
        dummy heroi = new dummy();
        // gere um novo monstro, certifique-se de o monstro ter uma cor aleatória
        Monstro monster = new Rato(100);
        //setei a vida descontada
        double vidaDescontada = monster.getVida()/10;
        //para simular uma batalha execute um laço de até 10 turnos
        for(int i = 0;i<10;i++){
            System.out.println("------INICIO RODADA:"+(i+1));
            monster.atacar(heroi);
            System.out.println("------FIM DA RODADA:"+(i+1));
            //ATAQUE DOS 10%, SEMPRE VAI MATAR NO 10° CONTUDO SE BOTAR NESSA MESMA FUNÇÃO ABAIXO PRA DESCONTAR PODEMOS SIMULAR UM ATACK DO DUMMY
            monster.setVida(monster.getVida() - vidaDescontada);
            if(!monster.aindaVive()){i=10;System.out.println("O Monstro foi de comes e bebes!");}
        }
    }
}