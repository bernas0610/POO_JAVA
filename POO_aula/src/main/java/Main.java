import java.util.Scanner;

public class Main {
    public static void main(String[] args){
        Tamagoshi t1 = new Tamagoshi("Rex",10,100,100);
        System.out.println("-----------------Antes(Tamagoshi 1)-----------------");
        System.out.println(t1.getNome());
        System.out.println(t1.getFome());
        System.out.println(t1.getIdade());
        System.out.println(t1.getSaude());
        System.out.println("----------------------------------------------------");

        Scanner entrada = new Scanner(System.in);
        System.out.println("Renomeie seu Tamagoshi 1: ");
        String nome = entrada.nextLine();
        t1.setNome(nome);


        System.out.println("De 0 a 100 como está a fome do seu Tamagoshi 1: ");
        double fome = entrada.nextDouble();
        t1.setFome(fome);

        System.out.println("Qual a idade do seu Tamagoshi 1?: ");
        int idade = entrada.nextInt();
        t1.setIdade(idade);

        System.out.println("De 0 a 100 como está a saúde do seu Tamagoshi 1?: ");
        int saude = entrada.nextInt();
        t1.setSaude(saude);

        System.out.println("-----------------Depois(Tamagoshi 1)-----------------");
        System.out.println(t1.getNome());
        System.out.println(t1.getFome());
        System.out.println(t1.getIdade());
        System.out.println(t1.getSaude());
        System.out.println("------------------------------------------------------");



        Tamagoshi t2 = new Tamagoshi("Manoel",15,90,30);
        System.out.println("-----------------Antes(Tamagoshi 2)-----------------");
        System.out.println(t2.getNome());
        System.out.println(t2.getFome());
        System.out.println(t2.getIdade());
        System.out.println(t2.getSaude());
        System.out.println("----------------------------------------------------");


        System.out.println("Renomeie seu Tamagoshi 2: ");
        entrada.nextLine();
        String nome2 = entrada.nextLine();
        t2.setNome(nome2);


        System.out.println("De 0 a 100 como está a fome do seu Tamagoshi 2: ");
        double fome2 = entrada.nextDouble();
        t2.setFome(fome2);

        System.out.println("Qual a idade do seu Tamagoshi 2?: ");
        int idade2 = entrada.nextInt();
        t2.setIdade(idade2);

        System.out.println("De 0 a 100 como está a saúde do seu Tamagoshi 2?: ");
        int saude2 = entrada.nextInt();
        t2.setSaude(saude2);

        System.out.println("-----------------Depois(Tamagoshi 2)-----------------");
        System.out.println(t2.getNome());
        System.out.println(t2.getFome());
        System.out.println(t2.getIdade());
        System.out.println(t2.getSaude());
        System.out.println("------------------------------------------------------");






    }
}
