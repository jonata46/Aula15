import static java.lang.IO.*;

void main() {

    float valorTotal = 0f;
    int qtdProdutos = 0;


    println("Digite o valor do produto ou 0 para encerrar:");


    for (; ; ) {
        float valor = Float.parseFloat(readln("Produto " + (qtdProdutos + 1) + ": R$ "));


        if (valor == 0) {
            break;
        }

        if (valor > 0) {
            valorTotal += valor;
            qtdProdutos++;
        } else {
            println("Valor inválido ignorado.");
        }
    }


    println("Total de itens: " + qtdProdutos);
    println("Valor total: R$ " + valorTotal);