import java.util.Scanner;

public class TesteComputador {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Computador[] computadores = new Computador[4];

        for (int i = 0; i < computadores.length; i++) {
            System.out.println("Digite os dados do computador " + (i + 1));
            System.out.print("Marca: ");
            String marca = sc.nextLine();
            System.out.print("Modelo: ");
            String modelo = sc.nextLine();
            System.out.print("Preço: ");
            double preco = sc.nextDouble();
            System.out.print("Memória RAM (GB): ");
            int ram = sc.nextInt();
            System.out.print("Armazenamento (GB): ");
            int armazenamento = sc.nextInt();
            sc.nextLine();

            computadores[i] = new Computador(marca, modelo, preco, ram, armazenamento);
        }

        System.out.println("\nInformações dos computadores:");
        for (Computador c : computadores) {
            System.out.println(c.exibirInfo());
        }

        System.out.println("\nDeseja alterar os dados do primeiro computador? (s/n)");
        String resposta = sc.nextLine();
        if (resposta.equalsIgnoreCase("s")) {
            System.out.print("Nova marca: ");
            computadores[0].setMarca(sc.nextLine());
            System.out.print("Novo modelo: ");
            computadores[0].setModelo(sc.nextLine());
            System.out.print("Novo preço: ");
            computadores[0].setPreco(sc.nextDouble());
            System.out.print("Nova RAM: ");
            computadores[0].setMemoriaRam(sc.nextInt());
            System.out.print("Novo armazenamento: ");
            computadores[0].setArmazenamento(sc.nextInt());
        }

        System.out.println("\nInformações atualizadas:");
        for (Computador c : computadores) {
            System.out.println(c.exibirInfo());
        }

        sc.close();
    }
}