public class GerenciadorOS {

    public static void menuOS() {
        int opcao;
        do {
            System.out.println();
            System.out.println("--- ORDEM DE SERVICO ---");
            System.out.println("1 - Abrir OS");
            System.out.println("2 - Listar OS");
            System.out.println("0 - Voltar");
            System.out.print("Opcao: ");
            opcao = Main.sc.nextInt();
            Main.sc.nextLine();

            if (opcao == 1) abrirOS();
            else if (opcao == 2) listarOS();
            else if (opcao == 0) System.out.println("Voltando...");
            else System.out.println("Opcao invalida!");
        } while (opcao != 0);
    }

    public static void abrirOS() {
        if (Main.totalOrdens >= Main.ordens.length) {
            System.out.println("Limite atingido!");
            return;
        }

        System.out.println();
        System.out.println("--- NOVA ORDEM DE SERVICO ---");

        System.out.print("Numero da OS: ");
        String numero = Main.sc.nextLine().trim().toUpperCase();

        if (buscarOS(numero) != null) {
            System.out.println("ERRO: numero de OS ja existe!");
            return;
        }

        // VALIDACAO 1: a placa esta cadastrada?
        System.out.print("Placa do carro: ");
        String placa = Main.sc.nextLine().trim().toUpperCase();
        Veiculo veiculo = GerenciadorVeiculos.buscarVeiculo(placa);
        if (veiculo == null) {
            System.out.println("ERRO: veiculo nao encontrado!");
            return;
        }
        System.out.println("  >> " + veiculo.modelo + " de " + veiculo.nomeDono);

        // VALIDACAO 2: o mecanico existe?
        System.out.print("Codigo do mecanico: ");
        String codMecanico = Main.sc.nextLine().trim().toUpperCase();
        Mecanico mecanico = GerenciadorMecanicos.buscarMecanico(codMecanico);
        if (mecanico == null) {
            System.out.println("ERRO: mecanico nao encontrado!");
            return;
        }
        System.out.println("  >> " + mecanico.nome + " (" + mecanico.especialidade + ")");

        // VALIDACAO 3: a peca existe?
        System.out.print("Codigo da peca: ");
        String codPeca = Main.sc.nextLine().trim().toUpperCase();
        Peca peca = GerenciadorEstoque.buscarPeca(codPeca);
        if (peca == null) {
            System.out.println("ERRO: peca nao encontrada!");
            return;
        }
        System.out.println("  >> " + peca.descricao + " | Estoque: " + peca.quantidadeEstoque);

        // VALIDACAO 4 (REGRA DE OURO): tem estoque suficiente?
        System.out.print("Quantidade da peca: ");
        int quantidade = Main.sc.nextInt();
        Main.sc.nextLine();

        if (quantidade <= 0) {
            System.out.println("ERRO: quantidade deve ser maior que zero!");
            return;
        }
        if (quantidade > peca.quantidadeEstoque) {
            System.out.println("ERRO: estoque insuficiente! Pedido: " + quantidade
                + " | Disponivel: " + peca.quantidadeEstoque);
            return;
        }

        System.out.print("Valor da mao de obra: ");
        // Mesmo esquema do preco: aceita ponto ou virgula
        String maoDeObraTexto = Main.sc.nextLine().trim().replace(",", ".");
        double maoDeObra = Double.parseDouble(maoDeObraTexto);

        if (maoDeObra < 0) {
            System.out.println("ERRO: valor nao pode ser negativo!");
            return;
        }

        // Passou em tudo: cria a OS
        Main.ordens[Main.totalOrdens] = new OrdemServico();
        Main.ordens[Main.totalOrdens].numero = numero;
        Main.ordens[Main.totalOrdens].placaVeiculo = placa;
        Main.ordens[Main.totalOrdens].codigoMecanico = codMecanico;
        Main.ordens[Main.totalOrdens].codigoPeca = codPeca;
        Main.ordens[Main.totalOrdens].quantidadePeca = quantidade;
        Main.ordens[Main.totalOrdens].valorMaoDeObra = maoDeObra;
        Main.totalOrdens++;

        // DESCONTA DO ESTOQUE automaticamente
        // buscarPeca retornou a referencia do objeto que esta no vetor,
        // entao alterar aqui altera direto no vetor de pecas
        peca.quantidadeEstoque = peca.quantidadeEstoque - quantidade;

        // Salva DOIS arquivos: a OS nova e o estoque alterado
        Arquivos.salvarOrdens(Main.ordens, Main.totalOrdens);
        Arquivos.salvarPecas(Main.pecas, Main.totalPecas);

        System.out.println("OS registrada e salva! Estoque de " + peca.descricao
            + " atualizado para " + peca.quantidadeEstoque + " unidades.");

        verificarAlertaEstoque(peca);
    }

    // FUNCIONALIDADE DIFERENCIAL: Alerta de Estoque Critico em Tempo Real
    // O relatorio B so mostra a peca DEPOIS que zerou, e so quando o gerente pedir.
    // Este alerta avisa NA HORA da OS: se zerou, alerta de compra urgente;
    // se ficou abaixo do limite, aviso para repor antes de zerar.
    public static final int LIMITE_ESTOQUE_BAIXO = 3;

    public static void verificarAlertaEstoque(Peca peca) {
        if (peca.quantidadeEstoque == 0) {
            System.out.println();
            System.out.println("!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!");
            System.out.println("  ALERTA CRITICO: " + peca.descricao + " (" + peca.codigo + ") ZEROU!");
            System.out.println("  Nenhuma OS com essa peca pode ser aberta.");
            System.out.println("  COMPRAR URGENTE!");
            System.out.println("!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!");
        } else if (peca.quantidadeEstoque <= LIMITE_ESTOQUE_BAIXO) {
            System.out.println();
            System.out.println("*** ATENCAO: estoque baixo de " + peca.descricao
                + " (" + peca.codigo + "): restam apenas "
                + peca.quantidadeEstoque + " unidade(s). Hora de repor! ***");
        }
    }

    public static void listarOS() {
        System.out.println();
        System.out.println("--- ORDENS DE SERVICO ---");
        if (Main.totalOrdens == 0) {
            System.out.println("Nenhuma OS.");
            return;
        }
        for (int i = 0; i < Main.totalOrdens; i++) {
            System.out.println((i+1) + ") OS: " + Main.ordens[i].numero
                + " | Placa: " + Main.ordens[i].placaVeiculo
                + " | Mec: " + Main.ordens[i].codigoMecanico
                + " | Peca: " + Main.ordens[i].codigoPeca
                + " x" + Main.ordens[i].quantidadePeca
                + " | M.O.: R$ " + Main.ordens[i].valorMaoDeObra);
        }
    }

    public static OrdemServico buscarOS(String numero) {
        for (int i = 0; i < Main.totalOrdens; i++) {
            if (Main.ordens[i].numero.equals(numero)) {
                return Main.ordens[i];
            }
        }
        return null;
    }
}
