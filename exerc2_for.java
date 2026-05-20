import static java.lang.IO.*;

void main() {

    int alunos = 1; //valor inicial
    while(alunos <= 4){

        IO.print("Digite o nome do " + alunos + "º aluno: ");
        String nome = readln();

        float soma = 0;
        int notas = 1;
        while(notas <= 4){
            IO.print("Digite a " + notas + "º nota: ");
            float nota_bim = Float.parseFloat(readln());
            soma = soma + nota_bim;
            notas = notas + 1;
        }
        float media = soma / 4;
        alunos = alunos + 1;

        if(media >= 7){
            IO.println("Média = " + media + " Situação = Aprovado!\n");
        } else if (media < 5){
            IO.println("Média = " + media + " Situação = Reprovado!\n");
        } else {
            IO.println("Média = " + media + " Situação = Recuperação!\n");
        }
    }
}