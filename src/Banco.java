void main() {
    ContaBancaria julia = new ContaBancaria("Julia");

    julia.deposito(100);
    IO.println(julia.getSaldo());

    julia.saque(600);
    IO.println(julia.getSaldo());


}