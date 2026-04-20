package View;

import Model.Operador;

import java.util.InputMismatchException;
import java.util.Scanner;

public class MainCadastroOperador {
    static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        boolean sair = true;
        while (sair){
            try {
                System.out.println("Para cadastrar um novo operador digite os campos a seguir!!");
                System.out.println("Nome do operador: ");
                String tempNomeOp = scan.nextLine();
                System.out.println("Numero do CPF: teste");
                Long tempCpf = scan.nextLong();
                scan.nextLine();
                String tempSenha = "";
                String tempSenhaConfirm = "";
                Boolean confirmarSenha = false;
                while (!confirmarSenha) {
                    System.out.println("Digite a senha:");
                    tempSenha = scan.nextLine();
                    System.out.println("Confirme a senha:");
                    tempSenhaConfirm = scan.nextLine();
                    if (tempSenha.equals(tempSenhaConfirm)) {
                        System.out.println("Senha confirmada com sucesso");
                        confirmarSenha = true;
                    } else {
                        System.out.println("As senhas não coincidem, por favor digite novamente");
                    }
                }
                Operador novoOpereador = new Operador(tempNomeOp, tempCpf, tempSenha);
                System.out.println("Operador cadastrado com sucesso, deseja continuar a cadastrar ? ");
                String confirmacao = scan.nextLine();
                if (confirmacao.equalsIgnoreCase("N")) {
                    sair = false;
                }
            }catch (InputMismatchException e) {
                System.out.println("Erro: o CPF deve conter apenas numeros");
                scan.nextLine();
            }catch (Exception e){
                System.out.println("Erro inesperado" + e.getMessage());
            }
        }
    }
}
