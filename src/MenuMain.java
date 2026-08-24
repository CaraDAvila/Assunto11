import java.util.Scanner;

public class MenuMain {
    static void main() {
        Scanner sc = new Scanner(System.in);
        int opcao =0;

        do{

            System.out.println("0 - SAIR\n"+"1 - Insere um valor na ABB\n"+"2 - Apresenta em ordem os elementos na ABB\n");
            System.out.println("opcao: ");
            opcao= sc.nextInt();

            switch (opcao){
                case 0:
                    System.out.println("ENCERRA");
                    break;
                case 1:
                    System.out.println();
                    int valor= sc.nextInt();
                    break;
                case 2:
                    System.out.println("adsugud");

                    System.out.println();
                    break;
                default:
                    System.out.println("opçao invalida");

            }
        }while (opcao!=0);
    }
}
