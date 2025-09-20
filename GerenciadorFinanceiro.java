import java.util.ArrayList;
import java.util.Scanner;

class Transacao {
    String descricao;
    double valor;
    String tipo; // "receita" ou "despesa"

    Transacao(String descricao, double valor, String tipo) {
        this.descricao = descricao;
        this.valor = valor;
        this.tipo = tipo;
    }

    @Override
    public String toString() {
        return tipo.toUpperCase() + " | " + descricao + " | R$" + String.format("%.2f", valor);
    }
}

class Usuario {
    String nome;
    ArrayList<Transacao> transacoes = new ArrayList<>();

    Usuario(String nome) {
        this.nome = nome;
    }

    void adicionarTransacao(Transacao t) {
        transacoes.add(t);
    }

    double calcularSaldo() {
        double saldo = 0;
        for (Transacao t : transacoes) {
            if (t.tipo.equalsIgnoreCase("receita")) {
                saldo += t.valor;
            } else {
                saldo -= t.valor;
            }
        }
        return saldo;
    }

    void listarTransacoes() {
        if (transacoes.isEmpty()) {
            System.out.println("Nenhuma transação registrada ainda.");
            return;
        }
        System.out.println("\n=== Histórico de Transações ===");
        for (Transacao t : transacoes) {
            System.out.println(t);
        }
    }
}

public class GerenciadorFinanceiro {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Digite o nome do usuário: ");
        String nomeUsuario = sc.nextLine();
        Usuario user = new Usuario(nomeUsuario);

        int opcao;
        do {
            System.out.println("\n=== Gerenciador de Finanças ===");
            System.out.println("1 - Adicionar Receita");
            System.out.println("2 - Adicionar Despesa");
            System.out.println("3 - Listar Transações");
            System.out.println("4 - Ver Saldo");
            System.out.println("0 - Sair");
            System.out.print("Escolha uma opção: ");
            opcao = sc.nextInt();
            sc.nextLine(); // limpar buffer

            switch (opcao) {
                case 1:
                    System.out.print("Descrição da receita: ");
                    String descReceita = sc.nextLine();
                    System.out.print("Valor da receita: R$");
                    double valReceita = sc.nextDouble();
                    sc.nextLine();
                    user.adicionarTransacao(new Transacao(descReceita, valReceita, "receita"));
                    System.out.println("Receita adicionada com sucesso!");
                    break;

                case 2:
                    System.out.print("Descrição da despesa: ");
                    String descDespesa = sc.nextLine();
                    System.out.print("Valor da despesa: R$");
                    double valDespesa = sc.nextDouble();
                    sc.nextLine();
                    user.adicionarTransacao(new Transacao(descDespesa, valDespesa, "despesa"));
                    System.out.println("Despesa adicionada com sucesso!");
                    break;

                case 3:
                    user.listarTransacoes();
                    break;

                case 4:
                    System.out.printf("Saldo atual: R$%.2f%n", user.calcularSaldo());
                    break;

                case 0:
                    System.out.println("Saindo... Até logo!");
                    break;

                default:
                    System.out.println("Opção inválida, tente novamente.");
            }
        } while (opcao != 0);

        sc.close();
}
}