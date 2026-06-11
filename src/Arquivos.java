import java.io.File;
import java.io.FileWriter;
import java.io.PrintWriter;
import java.util.Scanner;

public class Arquivos {

    public static final String ARQ_MECANICOS = "mecanicos.csv";
    public static final String ARQ_VEICULOS = "veiculos.csv";
    public static final String ARQ_PECAS = "pecas.csv";
    public static final String ARQ_ORDENS = "ordens.csv";

    public static void salvarMecanicos(Mecanico[] m, int total) {
        try {
            FileWriter arq = new FileWriter(ARQ_MECANICOS);
            PrintWriter g = new PrintWriter(arq);
            for (int i = 0; i < total; i++) {
                g.println(m[i].codigo + ";" + m[i].nome + ";" + m[i].especialidade);
            }
            g.close();
        } catch (Exception e) {
            System.out.println("Erro ao salvar mecanicos: " + e.getMessage());
        }
    }

    public static void salvarVeiculos(Veiculo[] v, int total) {
        try {
            FileWriter arq = new FileWriter(ARQ_VEICULOS);
            PrintWriter g = new PrintWriter(arq);
            for (int i = 0; i < total; i++) {
                g.println(v[i].placa + ";" + v[i].nomeDono + ";" + v[i].modelo);
            }
            g.close();
        } catch (Exception e) {
            System.out.println("Erro ao salvar veiculos: " + e.getMessage());
        }
    }

    public static void salvarPecas(Peca[] p, int total) {
        try {
            FileWriter arq = new FileWriter(ARQ_PECAS);
            PrintWriter g = new PrintWriter(arq);
            for (int i = 0; i < total; i++) {
                g.println(p[i].codigo + ";" + p[i].descricao + ";"
                    + p[i].quantidadeEstoque + ";" + p[i].precoUnitario);
            }
            g.close();
        } catch (Exception e) {
            System.out.println("Erro ao salvar pecas: " + e.getMessage());
        }
    }

    public static void salvarOrdens(OrdemServico[] o, int total) {
        try {
            FileWriter arq = new FileWriter(ARQ_ORDENS);
            PrintWriter g = new PrintWriter(arq);
            for (int i = 0; i < total; i++) {
                g.println(o[i].numero + ";" + o[i].placaVeiculo + ";"
                    + o[i].codigoMecanico + ";" + o[i].codigoPeca + ";"
                    + o[i].quantidadePeca + ";" + o[i].valorMaoDeObra);
            }
            g.close();
        } catch (Exception e) {
            System.out.println("Erro ao salvar ordens: " + e.getMessage());
        }
    }

    public static int carregarMecanicos(Mecanico[] m) {
        int c = 0;
        try {
            Scanner l = new Scanner(new File(ARQ_MECANICOS));
            while (l.hasNextLine() && c < m.length) {
                String linha = l.nextLine();
                if (linha.length() == 0) continue;
                String[] d = linha.split(";");
                if (d.length == 3) {
                    m[c] = new Mecanico();
                    m[c].codigo = d[0];
                    m[c].nome = d[1];
                    m[c].especialidade = d[2];
                    c++;
                }
            }
            l.close();
        } catch (Exception e) {}
        return c;
    }

    public static int carregarVeiculos(Veiculo[] v) {
        int c = 0;
        try {
            Scanner l = new Scanner(new File(ARQ_VEICULOS));
            while (l.hasNextLine() && c < v.length) {
                String linha = l.nextLine();
                if (linha.length() == 0) continue;
                String[] d = linha.split(";");
                if (d.length == 3) {
                    v[c] = new Veiculo();
                    v[c].placa = d[0];
                    v[c].nomeDono = d[1];
                    v[c].modelo = d[2];
                    c++;
                }
            }
            l.close();
        } catch (Exception e) {}
        return c;
    }

    public static int carregarPecas(Peca[] p) {
        int c = 0;
        try {
            Scanner l = new Scanner(new File(ARQ_PECAS));
            while (l.hasNextLine() && c < p.length) {
                String linha = l.nextLine();
                if (linha.length() == 0) continue;
                String[] d = linha.split(";");
                if (d.length == 4) {
                    p[c] = new Peca();
                    p[c].codigo = d[0];
                    p[c].descricao = d[1];
                    p[c].quantidadeEstoque = Integer.parseInt(d[2]);
                    p[c].precoUnitario = Double.parseDouble(d[3]);
                    c++;
                }
            }
            l.close();
        } catch (Exception e) {}
        return c;
    }

    public static int carregarOrdens(OrdemServico[] o) {
        int c = 0;
        try {
            Scanner l = new Scanner(new File(ARQ_ORDENS));
            while (l.hasNextLine() && c < o.length) {
                String linha = l.nextLine();
                if (linha.length() == 0) continue;
                String[] d = linha.split(";");
                if (d.length == 6) {
                    o[c] = new OrdemServico();
                    o[c].numero = d[0];
                    o[c].placaVeiculo = d[1];
                    o[c].codigoMecanico = d[2];
                    o[c].codigoPeca = d[3];
                    o[c].quantidadePeca = Integer.parseInt(d[4]);
                    o[c].valorMaoDeObra = Double.parseDouble(d[5]);
                    c++;
                }
            }
            l.close();
        } catch (Exception e) {}
        return c;
    }
}
