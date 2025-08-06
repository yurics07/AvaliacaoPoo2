//Classe da conta bancaria
public class contaBancaria {
    int Numero;
    Cliente cliente;
    double saldo;
    double limite;

    //metodo construtor
    public contaBancaria(int numero, Cliente cliente, double saldo, double limite) {
        this.Numero= numero;
        this.cliente = cliente;
        this.saldo = saldo;
        this.limite = limite;
    }

    //getters e setters
    public int getNumero() {
        return Numero;
    }
    public void setNumero(int numero) {
        Numero = numero;
    }
    public Cliente getCliente() {
        return cliente;
    }
    public void setCliente(Cliente cliente) {
        this.cliente = cliente;
    }
    public double getSaldo() {
        return saldo;
    }
    public void setSaldo(double saldo) {
        this.saldo = saldo;
    }
    public double getLimite() {
        return limite;
    }
    public void setLimite(double limite) {
        this.limite = limite;
    }

    //calculo do deposito da conta
    public void depositar(double valor){
        if(valor > 0);
        saldo += valor;
        System.out.println("deposito de R$ " + valor + " feita com sucesso");

    }
    //calculo do saque da conta
    public void sacar(double valor){
        if(valor > 0 && (saldo + limite) >= valor){
            saldo -= valor;
            System.out.println("saque de R$ " + valor + "realizado com sucesso");
        }
    }
    //exibir o saldo
    public void exibirSaldo(){
        System.out.println("seu saldo é de R$ " + saldo);
    }


}
