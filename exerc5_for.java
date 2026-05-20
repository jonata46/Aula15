import static java.lang.IO.*;
void main() {
    float soma = 0f;
    float media = 0f;
    float maior = 0f;
    float menor = Integer.MAX_VALUE;
    float somapares = 0f;
    float somaimpares = 0f;
    int pares = 0;
    int impares = 0;

    for(int i = 1; i <= 10; i++) {
        int num = Integer.parseInt(readln("Digite um número: "));
        soma = soma + num;
        if (num > maior) {
            maior = num;
        }if (num < menor) {
            menor = num;
        }if (num % 2 == 0){
            somapares = somapares + num;
            pares = pares + 1;
        } if (num % 2 != 0){
            somaimpares = somaimpares += num;
            impares = impares + 1;
        }


    }
    media = soma / 5;
    println("soma = " + soma);
    println("media = " + media);
    println("Maior = " + maior);
    println("Menor = " + menor);
    println("soma dos números pares = " + somapares);
    println("soma dos números impares = " + somaimpares);
    println("Números pares = " + pares);
    println("Números impares = " + impares);
}