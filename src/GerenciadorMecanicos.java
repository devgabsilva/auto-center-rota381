public class GerenciadorMecanicos {

    public static void menuMecanicos() {
        int opcao;
        do {
            System.out.println();
            System.out.println("--- GESTAO DE MECANICOS ---");
            System.out.println("1 - Cadastrar");
            System.out.println("2 - Listar");
            System.out.println("0 - Voltar");
            System.out.print("Opcao: ");
            opcao = Main.sc.nextInt();
            Main.sc.nextLine();

            if (opcao == 1) cadastrarMecanico();
            else if (opcao == 2) listarMecanicos();
            else if (opcao == 0) System.out.println("Voltando...");
            else System.out.println("Opcao invalida!");
        } while (opcao != 0);
    }

    public static void cadastrarMecanico() {
        if (Main.totalMecanicos >= Main.mecanicos.length) {
            System.out.println("Limite atingido!");
            return;
        }

        System.out.println();
        System.out.println("--- CADASTRO DE MECANICO ---");
        System.out.print("Codigo (ex: M01): ");
        String codigo = Main.sc.nextLine().trim().toUpperCase();

        if (buscarMecanico(codigo) != null) {
            System.out.println("ERRO: codigo ja cadastrado!");
            return;
        }

        System.out.print("Nome: ");
        String nome = Main.sc.nextLine().trim();

        System.out.print("Especialidade (Motor, Suspensao, Eletrica): ");
        String especialidade = Main.sc.nextLine().trim();

        Main.mecanicos[Main.totalMecanicos] = new Mecanico();
        Main.mecanicos[Main.totalMecanicos].codigo = codigo;
        Main.mecanicos[Main.totalMecanicos].nome = nome;
        Main.mecanicos[Main.totalMecanicos].especialidade = especialidade;
        Main.totalMecanicos++;

        Arquivos.salvarMecanicos(Main.mecanicos, Main.totalMecanicos);
        System.out.println("Mecanico cadastrado e salvo no arquivo!");
    }

    public static void listarMecanicos() {
        System.out.println();
        System.out.println("--- MECANICOS ---");
        if (Main.totalMecanicos == 0) {
            System.out.println("Nenhum mecanico.");
            return;
        }
        for (int i = 0; i < Main.totalMecanicos; i++) {
            System.out.println((i+1) + ") Cod: " + Main.mecanicos[i].codigo
                + " | " + Main.mecanicos[i].nome
                + " | " + Main.mecanicos[i].especialidade);
        }
    }

    public static Mecanico buscarMecanico(String codigo) {
        for (int i = 0; i < Main.totalMecanicos; i++) {
            if (Main.mecanicos[i].codigo.equals(codigo)) {
                return Main.mecanicos[i];
            }
        }
        return null;
    }
}
