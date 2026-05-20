import static java.lang.IO.*;

void main() {
    int soma = 0;

    for (int i = 3; i <= 100; i += 3) {
        println("Múltiplo encontrado: " + i);
        soma = soma + i;
    }

    println("Soma total dos múltiplos de 3 entre 1 e 100: " + soma);
}