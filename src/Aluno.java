public class Aluno {

    private String nome;
    private double[] notas;

    public Aluno(String nome, int quantidadeProvas) {
        this.nome = nome;
        this.notas = new double[quantidadeProvas];
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public double[] getNotas() {
        return notas;
    }

    public void setNotas(double[] notas) {
        this.notas = notas;
    }

    public double calcularMedia() {
        double soma = 0;

        for (int i = 0; i < notas.length; i++) {
            soma += notas[i];
        }

        return soma / notas.length;
    }

    public void exibirDados() {
        System.out.println("\nAluno: " + nome);

        System.out.print("Notas: ");

        for (int i = 0; i < notas.length; i++) {
            System.out.print(notas[i] + " ");
        }

        System.out.printf("\nMédia: %.2f%n", calcularMedia());
    }
}