import java.util.ArrayList;
import java.util.Scanner;

public class desafioninja2_batismo_java {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        //Tenho que conseguir criar um array "maleavel" que nao tenha um tamanho fixo
        ArrayList<String> listaNinja = new ArrayList<>();


        int opcoesNinja;

        //um menu que fique repetindo para adicionar aos arrays

        do {
            System.out.println("\n===== Bem vindo a aldeia da Folha =====");
            System.out.println("Escolha uma opção: ");
            System.out.println("1. Cadastrar Ninja");
            System.out.println("2. Exibir Lista de Ninjas");
            System.out.println("3. Sair");
            opcoesNinja = scanner.nextInt();
            scanner.nextLine();

        switch (opcoesNinja){
            case 1:
            //tenho que fazer conseguir adicionar elementos ao array
                System.out.print("Nome do ninja que vai ser cadastrado na aldeia: ");
                listaNinja.add(scanner.nextLine());

                break;

            case 2:
                //tenho que conseguir que mostre o elementos que tem no array
                System.out.println("Listando nomes...");
                for (int i = 0; i < listaNinja.size(); i++) {
                    System.out.println(listaNinja.get(i));
                }
                //Quando for declarar um array que está feito em String, utilizar isEmpty
                if (listaNinja.isEmpty()){
                    System.out.println("Não tem nenhum ninja cadastrado aqui.");
                }
                break;

            case 3:
                //tenho que conseguir que saia do loop para encerrar o programa
                System.out.println("Saindo do programa...");
                break;

            default:
                System.out.println("Opção inválida!");
        }


               // }


        } while (opcoesNinja != 3);


        scanner.close();

    }
}
