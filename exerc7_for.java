import static java.lang.IO.*;

void main() {

    float saldo = 500.00f;


    for (; ; ) {
        println("1 - Saque");
        println("2 - Depósito");
        println("3 - Saldo");
        println("0 - Sair");

        int opcao = Integer.parseInt(readln("Escolha uma opção: "));

        if (opcao == 0) {
            println("Sistema encerrado. Obrigado!");
            break;
        }

        if (opcao == 1) {
            float saque = Float.parseFloat(readln("Quanto deseja sacar? R$ "));

            if (saque <= 0) {
                println("Atenção: Valor inválido!");
            } else if (saque > saldo) {
                println("Atenção: Saldo insuficiente! (Saldo: R$ " + saldo + ")");
            } else {
                saldo = saldo - saque;
                println("Saque de R$ " + saque + " realizado!");
            }

        } else if (opcao == 2) {
            float deposito = Float.parseFloat(readln("Quanto deseja depositar? R$ "));

            if (deposito <= 0) {
                println("Atenção: Valor inválido!");
            } else {
                saldo = saldo + deposito;
                println("Depósito de R$ " + deposito + " realizado!");
            }

        } else if (opcao == 3) {
            println("Seu saldo atual é: R$ " + saldo);

        } else {
            println("Opção inexistente. Tente novamente.");
        }
    }
}