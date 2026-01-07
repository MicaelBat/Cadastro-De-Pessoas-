import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner ler = new Scanner(System.in);
        ArrayList<Pessoa> pessoas = new ArrayList<>();
        String continuar;

        while (true) {
            String nome = lerNome(ler);
            int idade = lerIdade(ler);

            Pessoa p = new Pessoa(nome, idade);
            pessoas.add(p);

            System.out.println("Deseja cadastrar outra pessoa? S/N");
            continuar = ler.nextLine();

            if (continuar.equals("N")) {
                break;
            }
        }

        System.out.println("\nPessoas cadastradas: ");
        for (Pessoa p : pessoas) {
            p.imprimir(); //Lista de pessoas cadastradas
        }
        ler.close();

    }

    //Checagem do nome
    static String lerNome(Scanner ler) {
        String nome;

        while (true) {
            System.out.println("Digite o nome: ");
            nome = ler.nextLine().trim();

            if (nome.isEmpty()) {
                System.out.println("❌ O nome não pode ficar vazio.");
            } else if (nome.length() < 2) {
                System.out.println("❌ O nome digitado é muito curto.");
            } else {
                return nome;
            }
        }
    }

    //Checagem da idade
    static int lerIdade(Scanner ler) {
        while (true) {
            System.out.println("Digite a idade: ");

            try {
                int idade = Integer.parseInt(ler.nextLine());

                if (idade < 0) {
                    System.out.println("❌ A idade digitada não pode ser negativa.");
                } else if (idade > 120) {
                    System.out.println("❌ A idade digitada é inválida.");
                } else
                    return idade;
            } catch (NumberFormatException e) {

                System.out.println("❌ Digite um número válido");
            }
        }
    }
  }
