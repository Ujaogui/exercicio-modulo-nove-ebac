import java.util.Scanner;

public class EstruturaRepeticao {
    public static void main(String[] args) {
        // usuario insere um numero, calcula a tabuada do numero usando lloop while
        //menu de opçõpes usando do-while (1- continuar/ 2- sair)
        //caso "continuar", peça para escrever palavra ou frase
        //imprimir no console
        //caso "sair" agradecer por usar o programa e encerrar

        Scanner scanner = new Scanner(System.in);

        String escrita;

        System.out.println("Digite um numero: ");
        int num = scanner.nextInt();
        scanner.nextLine();
        int decisao = 0;

        int tabuada = 0;
        int resultado;

        while (tabuada <= 10) {
           resultado = num * tabuada;
            System.out.println(num + " X " + tabuada + " = " + resultado);
            tabuada++;
        }
        System.out.println("Digite 1 para continuar e 2 para sair");
        decisao = scanner.nextInt();
        scanner.nextLine();
        while (decisao == 1){
            System.out.println("Escreva alguma coisa: ");
            escrita = scanner.nextLine();
            System.out.println(escrita);
            System.out.println("Digite 1 para continuar e 2 para sair");
            decisao = scanner.nextInt();
            scanner.nextLine();

            if  (decisao == 2){
                break;
            }else {
                System.out.println("Opçao invalida!");
            }
        }


    }
}
