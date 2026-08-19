public class ContaBancaria {
    private String titular;
    private double saldo;
    private double limite;

    public ContaBancaria(String titular) {
        this.titular = titular;
        this.saldo = 0;
        this.limite = 400;
    }

    public double getLimite() {
        return limite;
    }
    public double getSaldo(){
        return saldo;
    }

    public String getTitular() {
        return titular;
    }

    public double setLimite(){
        return limite;
    }

    public String setTilular(){
        return titular;
    }

    public void deposito(double valor){
        if (valor > 0){
            saldo = saldo + valor;
        }
    }

    public void saque(double valor){
        if (valor <= saldo){
            saldo = saldo - valor;
        } else{
            IO.println("Saldo Insuficiente!!");
        }
    }



}
