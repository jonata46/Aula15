import static java.lang.IO.*;

void main() {

    int joao = 0;
    int maria = 0;
    int nulo = 0;

    println("Vote: 1 para João | 2 para Maria | Outro para Nulo");

    for (int i = 1; i <= 10; i++) {
        int voto = Integer.parseInt(readln("Eleitor " + i + ", digite seu voto: "));

        if (voto == 1) {
            joao++;
        } else if (voto == 2) {
            maria++;
        } else {
            nulo++;
        }
    }

    println("João: " + joao + " votos");
    println("Maria: " + maria + " votos");
    println("Nulos: " + nulo + " votos");


    if (joao > maria) {
        println("Vencedor: JOÃO!");
    } else if (maria > joao) {
        println("Vencedor: MARIA!");
    } else {
        println("EMPATE entre João e Maria!");
    }
}