public class GerenciadorEstoque {

    public static void menuEstoque() {
        int opcao;
        do {
            System.out.println();
            System.out.println("--- GESTAO DE ESTOQUE ---");
            System.out.println("1 - Cadastrar Peca");
            System.out.println("2 - Listar Estoque");
            System.out.println("0 - Voltar");
            System.out.print("Opcao: ");
            opcao = Main.sc.nextInt();
            Main.sc.nextLine();

            if (opcao == 1) cadastrarPeca();
            else if (opcao == 2) listarEstoque();
            else if (opcao == 0) System.out.println("Voltando...");
            else System.out.println("Opcao invalida!");
        } while (opcao != 0);
    }

    public static void cadastrarPeca() {
        if (Main.totalPecas >= Main.pecas.length) {
            System.out.println("Limite atingido!");
            return;
        }

        System.out.println();
        System.out.println("--- CADASTRO DE PECA ---");
        System.out.print("Codigo (ex: P01): ");
        String codigo = Main.sc.nextLine().trim().toUpperCase();

        if (buscarPeca(codigo) != null) {
            System.out.println("ERRO: codigo ja cadastrado!");
            return;
        }

        System.out.print("Descricao (ex: Pastilha de Freio): ");
        String descricao = Main.sc.nextLine().trim();

        System.out.print("Quantidade em estoque: ");
        int quantidade = Main.sc.nextInt();
        Main.sc.nextLine();

        if (quantidade < 0) {
            System.out.println("ERRO: quantidade nao pode ser negativa!");
            return;
        }

        System.out.print("Preco unitario: ");
        // Le como texto e converte com parseDouble para funcionar
        // tanto com ponto (50.00) quanto com virgula (50,00),
        // independente do idioma do Windows
        String precoTexto = Main.sc.nextLine().trim().replace(",", ".");
        double preco = Double.parseDouble(precoTexto);

        if (preco <= 0) {
            System.out.println("ERRO: preco deve ser maior que zero!");
            return;
        }

        Main.pecas[Main.totalPecas] = new Peca();
        Main.pecas[Main.totalPecas].codigo = codigo;
        Main.pecas[Main.totalPecas].descricao = descricao;
        Main.pecas[Main.totalPecas].quantidadeEstoque = quantidade;
        Main.pecas[Main.totalPecas].precoUnitario = preco;
        Main.totalPecas++;

        Arquivos.salvarPecas(Main.pecas, Main.totalPecas);
        System.out.println("Peca cadastrada e salva no arquivo!");
    }

    public static void listarEstoque() {
        System.out.println();
        System.out.println("--- ESTOQUE ---");
        if (Main.totalPecas == 0) {
            System.out.println("Nenhuma peca.");
            return;
        }
        for (int i = 0; i < Main.totalPecas; i++) {
            System.out.println((i+1) + ") Cod: " + Main.pecas[i].codigo
                + " | " + Main.pecas[i].descricao
                + " | Qtd: " + Main.pecas[i].quantidadeEstoque
                + " | R$ " + Main.pecas[i].precoUnitario);
        }
    }

    public static Peca buscarPeca(String codigo) {
        for (int i = 0; i < Main.totalPecas; i++) {
            if (Main.pecas[i].codigo.equals(codigo)) {
                return Main.pecas[i];
            }
        }
        return null;
    }
}
