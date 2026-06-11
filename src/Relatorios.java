public class Relatorios {

    public static final int MAX_GRUPOS = 100;
    public static final String LINHA = "------------------------------------------------------------";

    public static void menuRelatorios() {
        if (Main.totalOrdens == 0 && Main.totalPecas == 0) {
            System.out.println("Sem dados para relatorios.");
            return;
        }

        int op;
        do {
            System.out.println();
            System.out.println("--- RELATORIOS ---");
            System.out.println("A - Comissao da Equipe (mao de obra por mecanico)");
            System.out.println("B - Inventario Critico (pecas zeradas)");
            System.out.println("C - Faturamento de Pecas");
            System.out.println("T - Exibir TODOS");
            System.out.println("0 - Voltar");
            System.out.print("Opcao: ");
            String opStr = Main.sc.nextLine().trim().toUpperCase();

            if (opStr.equals("A")) { relatorioComissao(); op = 1; }
            else if (opStr.equals("B")) { relatorioInventarioCritico(); op = 1; }
            else if (opStr.equals("C")) { relatorioFaturamento(); op = 1; }
            else if (opStr.equals("T")) {
                relatorioComissao();
                relatorioInventarioCritico();
                relatorioFaturamento();
                op = 1;
            }
            else if (opStr.equals("0")) { System.out.println("Voltando..."); op = 0; }
            else { System.out.println("Opcao invalida!"); op = 1; }
        } while (op != 0);
    }

    // RELATORIO A - COMISSAO DA EQUIPE
    // Soma a mao de obra de cada mecanico usando arrays paralelos
    public static void relatorioComissao() {
        System.out.println();
        System.out.println(LINHA);
        System.out.println("  A - COMISSAO DA EQUIPE (Mao de Obra por Mecanico)");
        System.out.println(LINHA);

        if (Main.totalOrdens == 0) {
            System.out.println("  Nenhuma OS registrada.");
            return;
        }

        String[] cods = new String[MAX_GRUPOS];
        double[] tot = new double[MAX_GRUPOS];
        int q = 0;

        for (int i = 0; i < Main.totalOrdens; i++) {
            String cod = Main.ordens[i].codigoMecanico;
            int p = posicao(cods, q, cod);
            if (p >= 0) tot[p] += Main.ordens[i].valorMaoDeObra;
            else { cods[q] = cod; tot[q] = Main.ordens[i].valorMaoDeObra; q++; }
        }

        double geral = 0;
        for (int i = 0; i < q; i++) {
            Mecanico m = GerenciadorMecanicos.buscarMecanico(cods[i]);
            String nome = "(desconhecido)";
            String esp = "-";
            if (m != null) {
                nome = m.nome;
                esp = m.especialidade;
            }
            System.out.println("  Cod: " + cods[i] + " | " + nome
                + " (" + esp + ") | Total M.O.: R$ " + tot[i]);
            geral += tot[i];
        }
        System.out.println(LINHA);
        System.out.println("  TOTAL GERAL DE MAO DE OBRA: R$ " + geral);
    }

    // RELATORIO B - INVENTARIO CRITICO
    // Varre o estoque e mostra apenas pecas com quantidade ZERO
    public static void relatorioInventarioCritico() {
        System.out.println();
        System.out.println(LINHA);
        System.out.println("  B - INVENTARIO CRITICO (Pecas com Quantidade ZERO)");
        System.out.println(LINHA);

        int achou = 0;
        for (int i = 0; i < Main.totalPecas; i++) {
            if (Main.pecas[i].quantidadeEstoque == 0) {
                System.out.println("  Cod: " + Main.pecas[i].codigo
                    + " | " + Main.pecas[i].descricao
                    + " | COMPRAR!");
                achou++;
            }
        }
        if (achou == 0) {
            System.out.println("  Nenhuma peca zerada. Estoque saudavel.");
        } else {
            System.out.println(LINHA);
            System.out.println("  Total de pecas zeradas: " + achou);
        }
    }

    // RELATORIO C - FATURAMENTO DE PECAS
    // Soma (quantidade usada na OS x preco unitario da peca)
    public static void relatorioFaturamento() {
        System.out.println();
        System.out.println(LINHA);
        System.out.println("  C - FATURAMENTO DE PECAS");
        System.out.println(LINHA);

        if (Main.totalOrdens == 0) {
            System.out.println("  Nenhuma OS registrada.");
            return;
        }

        double total = 0;
        for (int i = 0; i < Main.totalOrdens; i++) {
            Peca p = GerenciadorEstoque.buscarPeca(Main.ordens[i].codigoPeca);
            if (p != null) {
                double subtotal = Main.ordens[i].quantidadePeca * p.precoUnitario;
                System.out.println("  OS " + Main.ordens[i].numero
                    + " | " + p.descricao
                    + " x" + Main.ordens[i].quantidadePeca
                    + " | R$ " + subtotal);
                total += subtotal;
            }
        }
        System.out.println(LINHA);
        System.out.println("  FATURAMENTO TOTAL EM PECAS: R$ " + total);
    }

    // Funcao auxiliar: procura um valor num vetor de chaves
    // Retorna o indice se achou, ou -1 se nao achou
    public static int posicao(String[] arr, int total, String valor) {
        for (int i = 0; i < total; i++) {
            if (arr[i].equals(valor)) return i;
        }
        return -1;
    }
}
