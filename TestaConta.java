public class TestaConta {
    public static void main(String[] args) {

        // ==========================
        // Teste básico com c1
        // ==========================
        Conta c1 = new Conta();
        c1.titular = "João Silva";
        c1.numero = 12345;
        c1.agencia = "001";
        c1.saldo = 1000.0;
        c1.dataAbertura = "15/08/2025";

        System.out.println("--- Dados iniciais de c1 ---");
        System.out.println(c1.recuperaDadosParaImpressao());

        c1.deposita(500);
        c1.saca(300);

        System.out.println("\n--- Dados de c1 após operações ---");
        System.out.println(c1.recuperaDadosParaImpressao());

        // ==========================
        // Exercício 4 - Comparando objetos diferentes com mesmos atributos
        // ==========================
        Conta contaA = new Conta();
        contaA.titular = "Danilo";
        contaA.saldo = 100;

        Conta contaB = new Conta();
        contaB.titular = "Danilo";
        contaB.saldo = 100;

        System.out.println("\nComparando contaA e contaB:");
        if (contaA == contaB) {
            System.out.println("iguais");
        } else {
            System.out.println("diferentes"); // esperado: diferentes
        }

        // ==========================
        // Exercício 5 - Duas referências para o mesmo objeto
        // ==========================
        Conta contaC = new Conta();
        contaC.titular = "Hugo";
        contaC.saldo = 100;

        Conta contaD = contaC; // agora contaD e contaC apontam para o mesmo objeto

        System.out.println("\nComparando contaC e contaD:");
        if (contaC == contaD) {
            System.out.println("iguais"); // esperado: iguais
        } else {
            System.out.println("diferentes");
        }
    }
}
