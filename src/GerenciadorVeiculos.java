public class GerenciadorVeiculos {

    public static void menuVeiculos() {
        int opcao;
        do {
            System.out.println();
            System.out.println("--- GESTAO DE VEICULOS ---");
            System.out.println("1 - Cadastrar");
            System.out.println("2 - Listar");
            System.out.println("0 - Voltar");
            System.out.print("Opcao: ");
            opcao = Main.sc.nextInt();
            Main.sc.nextLine();

            if (opcao == 1) cadastrarVeiculo();
            else if (opcao == 2) listarVeiculos();
            else if (opcao == 0) System.out.println("Voltando...");
            else System.out.println("Opcao invalida!");
        } while (opcao != 0);
    }

    public static void cadastrarVeiculo() {
        if (Main.totalVeiculos >= Main.veiculos.length) {
            System.out.println("Limite atingido!");
            return;
        }

        System.out.println();
        System.out.println("--- CADASTRO DE VEICULO ---");
        System.out.print("Placa: ");
        String placa = Main.sc.nextLine().trim().toUpperCase();

        if (buscarVeiculo(placa) != null) {
            System.out.println("ERRO: placa ja cadastrada!");
            return;
        }

        System.out.print("Nome do dono: ");
        String nomeDono = Main.sc.nextLine().trim();

        System.out.print("Modelo: ");
        String modelo = Main.sc.nextLine().trim();

        Main.veiculos[Main.totalVeiculos] = new Veiculo();
        Main.veiculos[Main.totalVeiculos].placa = placa;
        Main.veiculos[Main.totalVeiculos].nomeDono = nomeDono;
        Main.veiculos[Main.totalVeiculos].modelo = modelo;
        Main.totalVeiculos++;

        Arquivos.salvarVeiculos(Main.veiculos, Main.totalVeiculos);
        System.out.println("Veiculo cadastrado e salvo no arquivo!");
    }

    public static void listarVeiculos() {
        System.out.println();
        System.out.println("--- VEICULOS ---");
        if (Main.totalVeiculos == 0) {
            System.out.println("Nenhum veiculo.");
            return;
        }
        for (int i = 0; i < Main.totalVeiculos; i++) {
            System.out.println((i+1) + ") Placa: " + Main.veiculos[i].placa
                + " | Dono: " + Main.veiculos[i].nomeDono
                + " | Modelo: " + Main.veiculos[i].modelo);
        }
    }

    public static Veiculo buscarVeiculo(String placa) {
        for (int i = 0; i < Main.totalVeiculos; i++) {
            if (Main.veiculos[i].placa.equals(placa)) {
                return Main.veiculos[i];
            }
        }
        return null;
    }
}
