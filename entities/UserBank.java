package programas.novas.entities;

import programas.novas.Bank;

public class UserBank {
    private String userName;
    private int userSenha;
    private Double userSaldo = 0.0;
    private Double userDeposito = 0.0;
    private Double chequeEspecial;
    private Double depositoInicial;
    private Double userSacar;

    public void setUserName(String userName){
        this.userName = userName;
    }

    public void setUserSenha(int userSenha){
        this.userSenha = userSenha;
    }

    public String getUserName(){
        return this.userName;
    }

    public Double getUserSaldo(){
        return userSaldo + userDeposito + depositoInicial + getChequeEspecial();
    }

    public Double valorDisponivemEmConta(){
        Double valorDispSemCheque = this.userDeposito + depositoInicial;
        return  valorDispSemCheque;
    }

    public Double valorDisponivemEmContaComCHeque(){
        Double valorDispComCheque = this.userSaldo;
        return  valorDispComCheque;
    }

    public void setUserDeposito(Double deposito){
        this.userDeposito += deposito;
    }

    public Double getChequeEspecial(){
        if (this.depositoInicial <= 500){
            this.chequeEspecial = 50.00;
        } else {
            chequeEspecial = this.depositoInicial * 0.5;
        }
        return this.chequeEspecial;
    }

    public void setUserSacar(Double valorSaque){
        userSacar = valorSaque;
        if (valorSaque > this.userSaldo) {
            System.out.println("Valor Invalido!");
            System.exit(0);
        }
        else{
            if(valorSaque <= this.valorDisponivemEmConta()){
                this.userSaldo = this.userSaldo - valorSaque;
            } else if (valorSaque > this.valorDisponivemEmConta() || valorSaque <= this.valorDisponivemEmContaComCHeque()) {
                    /*this.userSaldo = this.valorDisponivemEmContaComCHeque() - valorSaque - (this.valorDisponivemEmContaComCHeque() * 0.20);*/
                Double restoValor = valorSaque - this.valorDisponivemEmConta();
                this.userSaldo = this.valorDisponivemEmContaComCHeque() - valorSaque - restoValor * 0.20;
                this.chequeEspecial = this.valorDisponivemEmContaComCHeque() - valorSaque;
                System.out.println("Você está usando seu cheque especial, será feito uma cobrança de 20% em breve.");
            }
        }
    }


    public void setDepositoInicial(Double depositoInicial){
        this.depositoInicial = depositoInicial;
    }
}
