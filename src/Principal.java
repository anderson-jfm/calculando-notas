import java.util.Scanner;

public class Principal {

    public static void main(String[] args) {

        Scanner entrada = new Scanner(System.in);

        System.out.print("Quantos alunos deseja cadastrar? ");
        int quantidadeAlunos = entrada.nextInt();

        System.out.print("Quantas provas foram realizadas no ano? ");
        int quantidadeProvas = entrada.nextInt();

        if (quantidadeAlunos <= 0 || quantidadeProvas <= 0) {
            System.out.println("Quantidade inválida!");
            entrada.close();
            return;
        }

        entrada.nextLine();

        Aluno[] alunos = new Aluno[quantidadeAlunos];

        for (int i = 0; i < quantidadeAlunos; i++) {

            System.out.println("\nCadastro do aluno " + (i + 1));

            System.out.print("Nome do aluno: ");
            String nome = entrada.nextLine();

            alunos[i] = new Aluno(nome, quantidadeProvas);

            for (int j = 0; j < quantidadeProvas; j++) {

                double nota;

                do {
                    System.out.print("Digite a nota da prova "
                            + (j + 1) + ": ");

                    nota = entrada.nextDouble();

                    if (nota < 0 || nota > 10) {
                        System.out.println(
                                "Nota inválida! Digite uma nota entre 0 e 10."
                        );
                    }

                } while (nota < 0 || nota > 10);

                alunos[i].getNotas()[j] = nota;
            }

            entrada.nextLine();
        }

        System.out.println("\n===== RELATÓRIO DE NOTAS =====");

        for (int i = 0; i < quantidadeAlunos; i++) {
            alunos[i].exibirDados();
        }

        entrada.close();
    }
}