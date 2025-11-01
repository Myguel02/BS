class SaldoInsuficienteException extends Exception {
    public SaldoInsuficienteException(String mensagem) {
        super(mensagem);
    }
}
class ContaBancaria{
    private double saldo = 1000;

    void sacar(double valor) throws SaldoInsuficienteException {
        if (valor > saldo) { throw new SaldoInsuficienteException("Saldo insuficiente! Seu saldo é: R$" + saldo); }
        else { saldo -= valor;
            System.out.println("Saldo realizado com sucesso!");
        }
    }
}
public class BS{
    public static void main(String[] args) {
        ContaBancaria conta = new ContaBancaria();
        try{
            conta.sacar(1200);
        }catch (SaldoInsuficienteException e){
            System.out.println("Saldo insuficiente!");
        }try{
            conta.sacar(300);
        }catch (SaldoInsuficienteException e){
            System.out.println("Saldo Realizado com sucesso!");
        }
    }
}


