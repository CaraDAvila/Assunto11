import java.util.Scanner;

public class MenuMain {
    static void main() {
        Scanner sc = new Scanner(System.in);
        int opcao =0;
        Abb_int abb = new Abb_int();
        do{

            System.out.println("0 - SAIR\n"+"1 - Insere um valor na ABB\n"+"2 - Apresenta em ordem os elementos na ABB\n" +"3 - Conta quantidade de nos\n"+"4 - Consulta se um valor esta presente \n"+"5 - apresenta numero de comparacoes para pesquisar um valor na ABB \n" +"6 - Remove um valor da ABB \n"+"7 - Apresenta maximo valor presente na ABB \n");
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
                case 4:
                    System.out.println("informe valor a ser pesquisado");
                    int pesquisa= sc.nextInt();
                    if (abb.consulta(abb.root, pesquisa)) {
                        System.out.println("valor foi encontrado");
                    }else{
                        System.out.println("[!| Valor nao encontrado]");
                    }
                    break;
                case 5:
                    System.out.println("informe valor a ser pesquisado");
                    int pesquisado= sc.nextInt();
                    System.out.println("Quantidade de comparacoes: "+abb.contaConsulta(abb.root, pesquisado,0));

                case 6:
                    System.out.println("informe valor a ser removido");
                    int removido = sc.nextInt();
                    abb.root= abb.remove(abb.root, removido);
                    break;

                case 7:
                    Integer v = abb.encontraMaximo();
                    if (v == null) {
                        System.out.println("[!| ABB vazia]");
                    }else {
                        System.out.println("maximo valor:" + v);
                    }
                    break;

                default:
                    System.out.println("[!| Opçao invalida]");

            }
        }while (opcao!=0);
    }
}
