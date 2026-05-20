import static java.lang.IO.*;

void main() {

    String senha = "4321";
    String msg = "";

    for(int tentativas = 1; tentativas <= 3; tentativas++){
        IO.print("Digite uma senha: ");
        String senha_fornecida = readln();

        if (senha_fornecida.equals(senha)) {
            msg = "Acesso liberado!";
            break;

        } else {
            msg = "Acesso Negado!";
        }
    }
    IO.println(msg);
    IO.print("Fim do programa!");
}