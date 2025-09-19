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
        return tipo.toUpperCase() + " | " + descricao + " | R$" + valor;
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
        for (Transacao t : transacoes) {
            System.out.println(t);
        }
    }
}

public class GerenciadorFinanceiro{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Usuario user = new Usuario("João");

        user.adicionarTransacao(new Transacao("Salário", 3000, "receita"));
        user.adicionarTransacao(new Transacao("Aluguel", 1200, "despesa"));
        user.adicionarTransacao(new Transacao("Mercado", 500, "despesa"));

        System.out.println("Transações:");
        user.listarTransacoes();
        System.out.println("Saldo final: R$" + user.calcularSaldo());
}
}