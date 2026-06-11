# Sistema de Gestao - Auto Center Rota 381

Trabalho Pratico Avaliativo da disciplina de Desenvolvimento de
Programas Estruturados e Modularizacao (UNIVAS).

Sistema de terminal para gestao de oficina mecanica: cadastro de
mecanicos, veiculos e estoque, abertura de Ordem de Servico com
validacao cruzada e desconto automatico de estoque, relatorios
gerenciais e persistencia em arquivos CSV.

## Integrantes
- Gabriel Silva Machado
- Matheus Biagioni
- Luiz Gustavo Silva Nogueira

## Como Executar
1. Abrir o projeto no IntelliJ IDEA
2. Executar a classe Main.java
3. Os arquivos CSV sao criados automaticamente no primeiro cadastro

## Status do Projeto (Sprints)
- [x] Encontro 1: structs + menus + cadastros na memoria
- [x] Encontro 2: OS com validacao cruzada e desconto de estoque
- [x] Encontro 3: persistencia em arquivos .csv
- [x] Encontro 4: relatorios + funcionalidade diferencial

## Regras de Negocio
- Nao abre OS para placa nao cadastrada
- Nao abre OS para mecanico inexistente
- Regra de ouro: quantidade maior que o estoque bloqueia o
  lancamento; com estoque, desconta automaticamente
- A OS salva DOIS arquivos: ordens.csv e pecas.csv (o estoque
  alterado precisa persistir junto)

## Relatorios
- A) Comissao da Equipe: soma de mao de obra por mecanico
- B) Inventario Critico: pecas com quantidade zero
- C) Faturamento de Pecas: quantidade usada x preco unitario

## Funcionalidade Diferencial: Alerta de Estoque Critico em Tempo Real
O relatorio B so mostra a peca DEPOIS que ja zerou, e somente
quando o gerente pedir o relatorio. Nosso alerta avisa NA HORA
do lancamento da OS:
- Estoque chegou a zero: alerta critico de compra urgente
- Estoque ficou com 3 unidades ou menos: aviso para repor antes
  de zerar

Implementado apenas com if e comparacao de inteiros. Valor para
o negocio: o gerente repoe a peca ANTES de travar a oficina, em
vez de descobrir no fim do dia que perdeu servicos por falta de
estoque.

---

## Diario da IA

### 1. Quais ferramentas, metodos ou bibliotecas proibidas a IA tentou incluir nas primeiras tentativas?

- ArrayList e HashMap para os cadastros e agrupamentos
- Construtores com parametros e this dentro das structs
- Metodos dentro das classes de dados (toString, baixarEstoque
  dentro da propria Peca)
- Pacotes Java (package modelo; package servico;)
- BufferedReader/BufferedWriter para arquivos
- printf para formatacao de saida

Removemos tudo: structs apenas com atributos publicos, dados em
vetores fixos com contadores, logica em metodos static.

### 2. Como foi o prompt usado para obrigar a IA a refatorar?

> "Reescreva usando APENAS o conteudo da disciplina. PROIBIDO:
> package, construtor, this, metodo dentro de struct, getter,
> setter, ArrayList, HashMap, List, BufferedReader, Stream,
> lambda, printf, enum, banco de dados, SQL. PERMITIDO: classes
> so com atributos publicos, vetores fixos com contadores,
> metodos static, Scanner, FileWriter, PrintWriter, split,
> parseInt, parseDouble, if/else, for, while, do/while."

Mesmo com o prompt, a IA reintroduzia construtores em algumas
respostas. Revisamos cada arquivo gerado antes de aceitar.

### 3. Qual regra de negocio a IA se enrolou para fazer e o grupo precisou arrumar ou debugar manualmente?

Exatamente a que o professor previu: o desconto da peca no
estoque. Problemas encontrados e corrigidos:

- A primeira versao mostrava o erro de validacao mas CONTINUAVA
  pedindo os dados seguintes. Faltava return apos cada validacao.
- O desconto precisava ocorrer somente DEPOIS de todas as
  validacoes, senao o estoque mudava mesmo com OS invalida.
- Ao salvar a OS, a IA gravava apenas ordens.csv e esquecia de
  regravar pecas.csv: o estoque descontado morria ao fechar o
  programa. Corrigimos com salvamento duplo.
- Comparacao de Strings com == em vez de .equals().
- O nextDouble() quebrava com ponto decimal no Windows em
  portugues (so aceitava virgula). Trocamos por nextLine() +
  Double.parseDouble() com replace de virgula por ponto,
  aceitando os dois formatos.

O desconto funciona porque buscarPeca retorna a referencia do
objeto dentro do vetor (passagem por referencia): alterar
peca.quantidadeEstoque altera direto o vetor.

---

## Informacoes Academicas
- Disciplina: Desenvolvimento de Programas Estruturados e
  Modularizacao
- Professor: Raffael Carvalho
- Instituicao: UNIVAS
