import java.util.Scanner;

public class Exerc3 { 

    private static double[] lerNotas(int quantidade, int valorMaximo, Scanner sc, String tipo) {
        double[] notas = new double[quantidade];
        for (int i = 0; i < notas.length; i++) {
            System.out.println("Digite a nota " + (i + 1) + " do tipo " + tipo + ": ");
            notas[i] = Double.parseDouble(sc.nextLine());
            if(notas[i] > valorMaximo){
                notas[i] = valorMaximo;
            }
        }
        return notas;
    }

    private static double calcMediaPonderada(double[] notas, double valorMaximo, double peso) {
        double soma = 0d;
        for (int i = 0; i < notas.length; i++) {
            soma += notas[i];
        }
        double media = soma / valorMaximo;
        double proporcao = media / peso;
        return proporcao * peso;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        
        double[] exercicios = lerNotas(4,10, sc, "exercicio");
        double[] provas = lerNotas(2,100, sc, "prova");
        double[] trabalhos = lerNotas(1,20, sc, "trabalho");
        
        double notaExercicio = calcMediaPonderada(exercicios, 10, 0.2);
        double notaProva = calcMediaPonderada(provas, 100, 0.6);
        double notaTrabalho = calcMediaPonderada(trabalhos, 20, 0.2);
        
        double notaFinal = notaExercicio + notaProva + notaTrabalho * 100;

        double media = (notaExercicio + notaProva + notaTrabalho) / 3 ;
        
        System.out.println("A média do aluno é: " + media);
        System.out.printf("A nota final do aluno é %.2f: ", notaFinal);

    }

    
}
