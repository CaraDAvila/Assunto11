import java.util.Scanner;

public class MenuMain {
    static void main() {
        Scanner sc = new Scanner(System.in);
        int opcao =0;
        Abb_int abb = new Abb_int();
        do{

            System.out.println("0 - SAIR\n"+"1 - Insere um valor na ABB\n"+"2 - Apresenta em ordem os elementos na ABB\n" +"3 - Conta wuantidade de nos\n");
            System.out.println("opcao: ");
            opcao= sc.nextInt();

            switch (opcao){
                case 0:
                    System.out.println("ENCERRA");
                    break;
                case 1:
                    System.out.println();
                    int valor= sc.nextInt();
                    abb.root= abb.inserir(abb.root,valor);
                    break;
                case 2:
                    System.out.println("apresenta em ordem os elementos ABB");
                    abb.mostrarEmOrdem(abb.root);
                    System.out.println();
                    break;
                case 3:
                    System.out.println("qtd. de nós:" +abb.contaNos(abb.root, 0));
                    break;
                default:
                    System.out.println("opçao invalida");

            }
        }while (opcao!=0);
    }
}
