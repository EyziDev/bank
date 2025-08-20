package programas.novas;

import programas.novas.entities.UserBank;

import java.util.Scanner;

public class Bank {
    public static void main(String[] args){
        var sc = new Scanner(System.in);
        var userbank = new UserBank();
        String op;

        System.out.println("Bem-vindo ao sistema de criação de contas!");
        System.out.print("Digite seu nome completo: ");
        userbank.setUserName(sc.nextLine());
        System.out.println("Crie sua senha: ");
        for(int i = 0; i < 3; i++){
            int userSenha = sc.nextInt();
            userbank.setUserSenha(userSenha);
            if(userSenha <= 99999 || userSenha >= 1000000){
                System.out.print("\nA senha precisa ter 6 digitos, por-favor, tente novamente: \n");
            } else {
                break;
            }
            if (i == 2){
                System.out.print("A tentativa falhou, tente denovo mais tarde");
                System.exit(0);
            }
        }

        System.out.println("Digite o valor que deseja depositar: ");
        Double depositoInicial = sc.nextDouble();
        userbank.setDepositoInicial(depositoInicial);

        do {
            int opPainel = 0;
            System.out.println("Seja Bem-vindo ao Eyzi Bank! \n1 Consultar Saldo. \n2 Consultar Cheque Especial. \n3 Depositar Dinheiro. \n4 Sacar Dinheiro. \n5 Pagar Boleto.");
            opPainel = sc.nextInt();
            if (opPainel == 1){
                System.out.printf("%.2f. sendo: %.2f de Cheque especial", userbank.getUserSaldo(), userbank.getChequeEspecial());
            } else if (opPainel == 2) {
                System.out.printf("%.2f", userbank.getChequeEspecial());
            } else if (opPainel == 3) {
                System.out.print("Valor que deseja depositar:\n");
                Double userDeposito = sc.nextDouble();
                userbank.setUserDeposito(userDeposito);
            } else if (opPainel == 4) {
                System.out.println("Valor que deseja sacar: ");
                var valorSaque = sc.nextDouble();
                userbank.setUserSacar(valorSaque);
            }
            sc.nextLine();
            System.out.print("\nDeseja Voltar ao inicio? Digite (s) ou (n)");
            op = sc.nextLine();
        } while (op.equals("s"));

        sc.close();
    }
}
