import java.util.Scanner;

public class Main {

    public static final int MAX_MECANICOS = 100;
    public static final int MAX_VEICULOS = 100;
    public static final int MAX_PECAS = 200;
    public static final int MAX_ORDENS = 1000;

    public static Mecanico[] mecanicos = new Mecanico[MAX_MECANICOS];
    public static Veiculo[] veiculos = new Veiculo[MAX_VEICULOS];
    public static Peca[] pecas = new Peca[MAX_PECAS];
    public static OrdemServico[] ordens = new OrdemServico[MAX_ORDENS];

    public static int totalMecanicos = 0;
    public static int totalVeiculos = 0;
    public static int totalPecas = 0;
    public static int totalOrdens = 0;

    public static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.println("Carregando dados...");
        totalMecanicos = Arquivos.carregarMecanicos(mecanicos);
        totalVeiculos = Arquivos.carregarVeiculos(veiculos);
        totalPecas = Arquivos.carregarPecas(pecas);
        totalOrdens = Arquivos.carregarOrdens(ordens);

        System.out.println("  " + totalMecanicos + " mecanico(s)");
        System.out.println("  " + totalVeiculos + " veiculo(s)");
        System.out.println("  " + totalPecas + " peca(s)");
        System.out.println("  " + totalOrdens + " ordem(ns) de servico");

        int opcao;
        do {
            System.out.println();
            System.out.println("==========================================");
            System.out.println("   AUTO CENTER ROTA 381 - SISTEMA");
            System.out.println("==========================================");
            System.out.println("  1 - Gestao de Mecanicos");
            System.out.println("  2 - Gestao de Veiculos");
            System.out.println("  3 - Gestao de Estoque");
            System.out.println("  4 - Ordem de Servico");
            System.out.println("  5 - Relatorios");
            System.out.println("  0 - Sair");
            System.out.println("==========================================");
            System.out.print("Opcao: ");
            opcao = sc.nextInt();
            sc.nextLine();

            if (opcao == 1) GerenciadorMecanicos.menuMecanicos();
            else if (opcao == 2) GerenciadorVeiculos.menuVeiculos();
            else if (opcao == 3) GerenciadorEstoque.menuEstoque();
            else if (opcao == 4) GerenciadorOS.menuOS();
            else if (opcao == 5) Relatorios.menuRelatorios();
            else if (opcao == 0) System.out.println("Encerrando...");
            else System.out.println("Opcao invalida!");
        } while (opcao != 0);

        sc.close();
    }
}
