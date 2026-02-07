import java.util.Scanner;

public class desafioninja1_batismo_java {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);


        System.out.println("Digite o nome do primeiro ninja: ");
        String nomeNinja1 = scanner.nextLine();
        System.out.println("Digite o nome do segundo ninja: ");
        String nomeNinja2 = scanner.nextLine();
        System.out.println("Digite o nome do terceiro ninja: ");
        String nomeNinja3 = scanner.nextLine();




        System.out.println("Digite a idade do primeiro ninja: ");
        int idadeNinja1 = scanner.nextInt();
        System.out.println("Digite a idade do segundo ninja: ");
        int idadeNinja2 = scanner.nextInt();
        System.out.println("Digite a idade do terceiro ninja: ");
        int idadeNinja3 = scanner.nextInt();


        System.out.println("Digite o nível da missão do primeiro ninja: ");
        char nivelMissaoNinja1 = scanner.next().charAt(0);
        System.out.println("Digite o nível da missão do segundo ninja: ");
        char nivelMissaoNinja2 = scanner.next().charAt(0);
        System.out.println("Digite o nível da missão do terceiro ninja: ");
        char nivelMissaoNinja3 = scanner.next().charAt(0);

        String espaco = scanner.nextLine();

        System.out.println("Digite o nome da missão do primeiro ninja: ");
        String nomeMissaoNinja1 = scanner.nextLine();
        System.out.println("Digite o nome da missão do segundo ninja: ");
        String nomeMissaoNinja2 = scanner.nextLine();
        System.out.println("Digite o nome da missão do terceiro ninja: ");
        String nomeMissaoNinja3 = scanner.nextLine();

        if((nivelMissaoNinja1 == 'C' || nivelMissaoNinja1 == 'D' || nivelMissaoNinja1 == 'A' || nivelMissaoNinja1 == 'B') && idadeNinja1 >= 15){
            System.out.println("Parabéns " + nomeNinja1 + ", conseguiu concluir a missão.");
            System.out.println("Missão: " + nomeMissaoNinja1 + " concluída.");
        } else if ((nivelMissaoNinja1 == 'C' || nivelMissaoNinja1 == 'D' ) && idadeNinja1 < 15){
            System.out.println("Parabéns " + nomeNinja1 + ", conseguiu concluir a missão com dificuldades.");
            System.out.println("Missão: " + nomeMissaoNinja1 + " concluída.");
        } else if ((nivelMissaoNinja1 == 'B' || nivelMissaoNinja1 == 'A' ) && idadeNinja1 < 15){
            System.out.println("Esse ninja não é capaz de concluir essa missão...");
        }
        else if (nivelMissaoNinja1 != 'C' && nivelMissaoNinja1 != 'D' && nivelMissaoNinja1 != 'A' && nivelMissaoNinja1 != 'B' ) {
            System.out.println("Nível de missão inválida.");
        }

        if((nivelMissaoNinja2 == 'C' || nivelMissaoNinja2 == 'D' || nivelMissaoNinja2 == 'A' || nivelMissaoNinja2 == 'B') && idadeNinja2 >= 15){
            System.out.println("Parabéns " + nomeNinja2 + ", conseguiu concluir a missão.");
            System.out.println("Missão: " + nomeMissaoNinja2 + "concluída.");
        } else if ((nivelMissaoNinja2 == 'C' || nivelMissaoNinja2 == 'D' ) && idadeNinja2 < 15){
            System.out.println("Parabéns " + nomeNinja2 + ", conseguiu concluir a missão com dificuldades.");
            System.out.println("Missão: " + nomeMissaoNinja2 + "concluída.");
        } else if (nivelMissaoNinja2 != 'C' && nivelMissaoNinja2 != 'D' && nivelMissaoNinja2 != 'A' && nivelMissaoNinja2 != 'B') {
            System.out.println("Nível de missão inválida.");
        }
        else if ((nivelMissaoNinja2 == 'B' || nivelMissaoNinja2 == 'A' ) && idadeNinja2 < 15){
            System.out.println("Esse ninja não é capaz de concluir essa missão...");
        }

        if((nivelMissaoNinja3 == 'C' || nivelMissaoNinja3 == 'D' || nivelMissaoNinja3 == 'A' || nivelMissaoNinja3 == 'B') && idadeNinja3 >= 15){
            System.out.println("Parabéns " + nomeNinja3 + ", conseguiu concluir a missão.");
            System.out.println("Missão: " + nomeMissaoNinja3 + "concluída.");
        } else if ((nivelMissaoNinja3 == 'C' || nivelMissaoNinja3 == 'D' ) && idadeNinja3 < 15){
            System.out.println("Parabéns " + nomeNinja3 + ", conseguiu concluir a missão com dificuldades.");
            System.out.println("Missão: " + nomeMissaoNinja3 + "concluída.");
        } else if (nivelMissaoNinja3 != 'C' && nivelMissaoNinja3 != 'D' && nivelMissaoNinja3 != 'A' && nivelMissaoNinja3 != 'B') {
            System.out.println("Nível de missão inválida.");
        }
        else if ((nivelMissaoNinja3 == 'B' || nivelMissaoNinja3 == 'A' ) && idadeNinja3 < 15){
            System.out.println("Esse ninja não é capaz de concluir essa missão...");
        }










    }
}
