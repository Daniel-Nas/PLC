public class Questao1{
    public static void main(String[] args) {
        Queue<Pessoa> queue = new Queue<>(50);

        queue.push(new Crianca("Child 1", 5));
        queue.push(new Adulto("Adult 1", 30));
        queue.push(new Crianca("Child 2", 6));
        queue.push(new Adulto("Adult 2", 20));
        queue.push(new Crianca("Child 3", 8));
        
        while (!queue.isEmpty()) {
            Pessoa p = queue.pop();
            System.out.println(p);
        }
    }
}

enum Ticket{
    ADULTO,CRIANCA;
}

abstract class Pessoa{
    private String nome;
    private int idade;

    public Pessoa(String nome,int idade){
        this.nome = nome;
        this.idade = idade;
    }

    public abstract Ticket getTicketType();

    public String getName(){
        return this.nome;
    }

    public int getAge(){
        return this.idade;
    }
    @Override
    public String toString(){
        return this.nome + ":"+ this.idade + "["+getTicketType()+"]";
    }

    public int compareTo(Pessoa Comparado){
        return Comparado.idade - this.idade;
    }
}

class Adulto extends Pessoa {

    public Adulto(String nome, int idade){
        super(nome,idade);
    }
    @Override
    public Ticket getTicketType(){
        return Ticket.ADULTO;
    }
}

class Crianca extends Pessoa {

    public Crianca(String nome, int idade){
        super(nome,idade);
    }
    @Override
    public Ticket getTicketType(){
        return Ticket.CRIANCA;
    }
}

class Queue<T extends Pessoa> {
    private T[] pessoas;
    private int tamanho;

    public Queue(int capacidade) {
        this.pessoas = (T[]) new Pessoa[capacidade];
        this.tamanho = 0;
    }

    public Queue() {
        this.pessoas = (T[]) new Pessoa[10];
        this.tamanho = 0;
    }

    public void push(T pessoa) {
        int i = tamanho - 1;
        while (i >= 0 && pessoas[i].compareTo(pessoa) < 0) {
            pessoas[i + 1] = pessoas[i];
            i--;
        }
        pessoas[i + 1] = pessoa;
        tamanho++;
    }

    public T pop() {
        if (tamanho > 0) {
            return pessoas[--tamanho];
        }
        return null;
    }

    public boolean isEmpty() {
        return tamanho == 0;
    }
}