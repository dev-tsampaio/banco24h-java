import java.util.Scanner;

public class App {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Conta conta = new Conta();

        String msg = """
                ---------------------------
                    CAIXA ELETRÔNICO 24H   
                ---------------------------
                1 - Extrato da conta
                2 - Depositar
                3 - Sacar
                4 - Sair
                ---------------------------
                """;

        while (true) {
            System.out.println(msg);
            System.out.print("Escolha uma opção: ");
            int opcao = sc.nextInt();

            if (opcao == 4) {
                System.out.println("Obrigado por usar nosso sistema!");
                break;
            } else if (opcao < 1 || opcao > 4) {
                System.out.println("Opção inválida! Tente novamente.");
                continue;
            }

            switch (opcao) {
                case 1:
                    System.out.printf("Saldo atual: R$ %.2f%n", conta.getSaldo());
                    System.out.println();
                    break;
                case 2:
                    System.out.print("Digite o valor para depositar: R$ ");
                    double deposito = sc.nextDouble();
                    if (conta.depositar(deposito)) {
                        System.out.println();
                        System.out.printf("Depósito de R$ %.2f realizado com sucesso.%n", deposito);
                        System.err.println("Novo saldo em conta R$ " + conta.getSaldo());
                        System.err.println();

                    } else {
                        System.out.println("Valor inválido para depósito.");
                    }
                    break;
                case 3:
                    System.out.print("Digite o valor para sacar: R$ ");
                    double saque = sc.nextDouble();
                    if (conta.sacar(saque)) {
                        System.out.println();
                        System.out.printf("Saque de R$ %.2f realizado com sucesso.%n", saque);
                        System.err.println("Novo saldo em conta R$ " + conta.getSaldo());
                        System.err.println();
                    } else {
                        System.out.println("Saldo insuficiente ou valor inválido para saque.");
                    }
                    break;
            }
        }

        sc.close();
    }
}