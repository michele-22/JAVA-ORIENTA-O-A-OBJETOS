public class Conta {
    String titular;
    int numero;
    String agencia;
    double saldo;
    String dataAbertura;

    // Método para sacar
    void saca(double valor) {
        if (valor > 0 && valor <= saldo) {
            saldo -= valor;
            System.out.println("Saque de R$" + valor + " realizado com sucesso.");
        } else {
            System.out.println("Saldo insuficiente ou valor inválido.");
        }
    }

    // Método para depositar
    void deposita(double valor) {
        if (valor > 0) {
            saldo += valor;
            System.out.println("Depósito de R$" + valor + " realizado com sucesso.");
        } else {
            System.out.println("Valor de depósito inválido.");
        }
    }

    // Método para calcular rendimento mensal
    double calculaRendimento() {
        return saldo * 0.1;
    }

    // Método para recuperar todos os dados da conta
    String recuperaDadosParaImpressao() {
        return "Titular: " + titular + "\n" +
                "Número: " + numero + "\n" +
                "Agência: " + agencia + "\n" +
                "Saldo: R$" + saldo + "\n" +
                "Data de Abertura: " + dataAbertura + "\n" +
                "Rendimento Mensal: R$" + calculaRendimento();
    }
}
