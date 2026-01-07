public class Pessoa {
    private String nome;
    private int idade;

    public Pessoa(String nome, int idade){
        this.nome = nome;
        this.idade = idade;

    }
    public void imprimir(){
        System.out.println("Nome: " + nome + ", idade: " + idade);

    }

    public int getIdade() {
        return idade;
    }

    public String getNome(){
        return nome;

    }
}
