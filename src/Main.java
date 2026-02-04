import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Scanner scanner= new Scanner(System.in);
        System.out.println("Você consegue ser um programador contratado?");
        System.out.println("Você estudou sobre banco de dados? S(Para sim) e N(Para não)");
        char resposta1 = scanner.next().charAt(0);
        System.out.println("Você estudou sobre Spring? S(Para sim) e N(Para não)");
        char resposta2 = scanner.next().charAt(0);
        System.out.println("Você estudou sobre APIs Rest? S(Para sim) e N(Para não)");
        char resposta3 = scanner.next().charAt(0);
        System.out.println("Você fez algum projeto MSA(arquitetura de microsserviços)? S(Para sim) e N(Para não)");
        char resposta4 = scanner.next().charAt(0);

        boolean respostaFinal =
                (resposta1 == 'S' || resposta1 == 's') &&
                        (resposta2 == 'S' || resposta2 == 's') &&
                        (resposta3 == 'S' || resposta3 == 's') &&
                        (resposta4 == 'S' || resposta4 == 's');

            if (respostaFinal){
                System.out.println("Parabéns! Você tem o perfil para ser contratado!");
            } else {
                System.out.println("Ainda falta estudar alguns pontos para melhorar...");
            }



        scanner.close();




    }
    }

