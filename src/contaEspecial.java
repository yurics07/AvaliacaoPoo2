//Classe da conta especial com extends (herança) da conta bancaria
public class contaEspecial extends contaBancaria{
    private double taxaJuros = 1.5;


    //get e set
    public double getTaxaJuros() {
        return taxaJuros;
    }

    public void setTaxaJuros(double taxaJuros) {
        this.taxaJuros = taxaJuros;
    }

    //Metodo construtor
    public contaEspecial(int numero, Cliente cliente, double saldo, double limite) {
            super(numero, cliente, saldo, limite);

            this.taxaJuros = taxaJuros;

    }
    //calculo da aplicação de juros
    public void aplicarJuros(double taxaJuros){
        double juros = getSaldo() * taxaJuros / 100;
        depositar(juros);
        System.out.println("juros aplicado");
    }
}
