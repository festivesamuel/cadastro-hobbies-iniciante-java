import java.util.Arrays;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        /*
       ==============================================================
       Projeto: Cadastro primitivo de usuários por hobbies/gostos
       Versão: 0.1
       Descrição : Projeto Open-Source aberto pra contribuição.

       Criado por: Ruy Samuel
       ==============================================================
       Contribuidores:
       - (coloque seu nome aqui!)

       Modificações:

       Ruy Samuel - 13/04/26 (criação do código)
         */

        String[] nomes = new String[4];
        int[] idades = new int[4];

        char[] carro = new char[4];
        char[] futebol = new char[4];
        char[] basquete = new char[4];
        char[] moto = new char[4];

        Scanner scan = new Scanner(System.in);

        /*
        Observação: os arrays sempre começam do ZERO, e não do 1, perceba que
        a primeira pessoa esta arquivada no array ZERO!
         */

        // ===== PESSOA 1 =====
        System.out.print("Coloque o seu nome: ");
        nomes[0] = scan.nextLine();

        System.out.print("Coloque a sua idade: ");
        idades[0] = scan.nextInt();

        System.out.print("Você gosta de dirigir carros? (S/N): ");
        carro[0] = scan.next().charAt(0);

        System.out.print("Você joga futebol? (S/N): ");
        futebol[0] = scan.next().charAt(0);

        System.out.print("Você joga basquete? (S/N): ");
        basquete[0] = scan.next().charAt(0);

        System.out.print("Você gosta de andar de moto? (S/N): ");
        moto[0] = scan.next().charAt(0);

        scan.nextLine();

        // ===== PESSOA 2 =====
        System.out.print("Coloque o seu nome: ");
        nomes[1] = scan.nextLine();

        System.out.print("Coloque a sua idade: ");
        idades[1] = scan.nextInt();

        System.out.print("Você gosta de dirigir carros? (S/N): ");
        carro[1] = scan.next().charAt(0);

        System.out.print("Você joga futebol? (S/N): ");
        futebol[1] = scan.next().charAt(0);

        System.out.print("Você joga basquete? (S/N): ");
        basquete[1] = scan.next().charAt(0);

        System.out.print("Você gosta de andar de moto? (S/N): ");
        moto[1] = scan.next().charAt(0);


        // ===== PESSOA 3 =====
        System.out.print("Coloque o seu nome: ");
        nomes[2] = scan.nextLine();

        System.out.print("Coloque a sua idade: ");
        idades[2] = scan.nextInt();

        System.out.print("Você gosta de dirigir carros? (S/N): ");
        carro[2] = scan.next().charAt(0);

        System.out.print("Você joga futebol? (S/N): ");
        futebol[2] = scan.next().charAt(0);

        System.out.print("Você joga basquete? (S/N): ");
        basquete[2] = scan.next().charAt(0);

        System.out.print("Você gosta de andar de moto? (S/N): ");
        moto[2] = scan.next().charAt(0);


        // ===== PESSOA 4 =====
        System.out.print("Coloque o seu nome: ");
        nomes[3] = scan.nextLine();

        System.out.print("Coloque a sua idade: ");
        idades[3] = scan.nextInt();

        System.out.print("Você gosta de dirigir carros? (S/N): ");
        carro[3] = scan.next().charAt(0);

        System.out.print("Você joga futebol? (S/N): ");
        futebol[3] = scan.next().charAt(0);

        System.out.print("Você joga basquete? (S/N): ");
        basquete[3] = scan.next().charAt(0);

        System.out.print("Você gosta de andar de moto? (S/N): ");
        moto[3] = scan.next().charAt(0);


        // ===== PESSOA 5 (ultima) =====
        System.out.print("Coloque o seu nome: ");
        nomes[4] = scan.nextLine();

        System.out.print("Coloque a sua idade: ");
        idades[4] = scan.nextInt();

        System.out.print("Você gosta de dirigir carros? (S/N): ");
        carro[4] = scan.next().charAt(0);

        System.out.print("Você joga futebol? (S/N): ");
        futebol[4] = scan.next().charAt(0);

        System.out.print("Você joga basquete? (S/N): ");
        basquete[4] = scan.next().charAt(0);

        System.out.print("Você gosta de andar de moto? (S/N): ");
        moto[4] = scan.next().charAt(0);

        System.out.println("PESSOAS CADASTRADAS:"); // exibir no console todos os cadastrados

        /*
        Observação 2: Sei que poderia usar o FOR pra ajudar a fazer tarefas assim em loop, mas não sei usa-lo
        caso alguém saiba, por favor editar mandar sua versão.
         */

        // PESSOA 1

        System.out.println("Nome: "+ nomes[0]);
        System.out.println("\nIdade: " + idades[0]);
        System.out.println("\nCarro: " + carro[0]);
        System.out.println("\nFutebol: " + futebol[0]);
        System.out.println("\nBasquete:" + basquete[0]);
        System.out.println("\nMoto: " + moto[0]);

        // PESSOA 2

        System.out.println("Nome: "+ nomes[1]);
        System.out.println("\nIdade: " + idades[1]);
        System.out.println("\nCarro: " + carro[1]);
        System.out.println("\nFutebol: " + futebol[1]);
        System.out.println("\nBasquete:" + basquete[1]);
        System.out.println("\nMoto: " + moto[1]);

        // PESSOA 3

        System.out.println("Nome: "+ nomes[2]);
        System.out.println("\nIdade: " + idades[2]);
        System.out.println("\nCarro: " + carro[2]);
        System.out.println("\nFutebol: " + futebol[2]);
        System.out.println("\nBasquete:" + basquete[2]);
        System.out.println("\nMoto: " + moto[2]);

        // PESSOA 4

        System.out.println("Nome: "+ nomes[3]);
        System.out.println("\nIdade: " + idades[3]);
        System.out.println("\nCarro: " + carro[3]);
        System.out.println("\nFutebol: " + futebol[3]);
        System.out.println("\nBasquete:" + basquete[3]);
        System.out.println("\nMoto: " + moto[3]);

        // PESSOA 5


        System.out.println("Nome: "+ nomes[4]);
        System.out.println("\nIdade: " + idades[4]);
        System.out.println("\nCarro: " + carro[4]);
        System.out.println("\nFutebol: " + futebol[4]);
        System.out.println("\nBasquete:" + basquete[4]);
        System.out.println("\nMoto: " + moto[4]);

        // Mostrar gostos em comum

        System.out.println("GOSTOS EM COMUM: ");

        /*
        Comparação automática entre todos os arrays.
        */

        // Array 0 e 1
        if(carro[0] == 'S' && carro[1] == 'S') {
            System.out.println(nomes[0] + " e " + nomes[1] + " gostam de carros");
        }
        else {
            System.out.println(nomes[0] + " e " + nomes[1] + " não tem o mesmo gosto pra carros");
        }

        // Array 0 e 2
        if(carro[0] == 'S' && carro[2] == 'S') {
            System.out.println(nomes[0] + " e " + nomes[2] + " gostam de carros");
        }
        else {
            System.out.println(nomes[0] + " e " + nomes[2] + " não tem o mesmo gosto pra carros");
        }

        // Array 0 e 3
        if(carro[0] == 'S' && carro[3] == 'S') {
            System.out.println(nomes[0] + " e " + nomes[3] + " gostam de carros");
        }
        else {
            System.out.println(nomes[0] + " e " + nomes[3] + " não tem o mesmo gosto pra carros");
        }

        // Array 0 e 4
        if(carro[0] == 'S' && carro[4] == 'S') {
            System.out.println(nomes[0] + " e " + nomes[4] + " gostam de carros");
        }
        else {
            System.out.println(nomes[0] + " e " + nomes[4] + " não tem o mesmo gosto pra carros");
        }

        // Array 1 e 2
        if(carro[1] == 'S' && carro[2] == 'S') {
            System.out.println(nomes[1] + " e " + nomes[2] + " gostam de carros");
        }
        else {
            System.out.println(nomes[1] + " e " + nomes[2] + " não tem o mesmo gosto pra carros");
        }

        // Array 1 e 3
        if(carro[1] == 'S' && carro[3] == 'S') {
            System.out.println(nomes[1] + " e " + nomes[3] + " gostam de carros");
        }
        else {
            System.out.println(nomes[1] + " e " + nomes[3] + " não tem o mesmo gosto pra carros");
        }

        // Array 1 e 4
        if(carro[1] == 'S' && carro[4] == 'S') {
            System.out.println(nomes[1] + " e " + nomes[4] + " gostam de carros");
        }
        else {
            System.out.println(nomes[1] + " e " + nomes[4] + " não tem o mesmo gosto pra carros");
        }

        // Array 2 e 3
        if(carro[2] == 'S' && carro[3] == 'S') {
            System.out.println(nomes[2] + " e " + nomes[3] + " gostam de carros");
        }
        else {
            System.out.println(nomes[2] + " e " + nomes[3] + " não tem o mesmo gosto pra carros");
        }

        // Array 2 e 4
        if(carro[2] == 'S' && carro[4] == 'S') {
            System.out.println(nomes[2] + " e " + nomes[4] + " gostam de carros");
        }
        else {
            System.out.println(nomes[2] + " e " + nomes[4] + " não tem o mesmo gosto pra carros");
        }

        // Array 3 e 4
        if(carro[3] == 'S' && carro[4] == 'S') {
            System.out.println(nomes[3] + " e " + nomes[4] + " gostam de carros");
        }
        else {
            System.out.println(nomes[3] + " e " + nomes[4] + " não tem o mesmo gosto pra carros");
        }
    }
}
