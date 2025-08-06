//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        //Clientes e suas respectivas caracteristicas
        Cliente cliente1 = new Cliente();

        cliente1.nome = "Yuri";
        cliente1.cpf = "12712022281";
        cliente1.cnpj = "13.772.046/0002-33";

        Cliente cliente2 = new Cliente();

        cliente2.nome = "Felipe";
        cliente2.cpf  = "12345678910";
        cliente2.cnpj = "13.374.384/4832-34";

        Cliente cliente3 = new Cliente();
        cliente3.nome = "Eduardo";
        cliente3.cpf  = "13213285943";
        cliente3.cnpj = "84.173.658/5238-52";



        contaEspecial contaEspecialYuri = new contaEspecial(1001, cliente1, 5000, 6000);

        contaEspecial contaEspecialFelipe = new contaEspecial(3000, cliente2, 7000, 9000);

        contaEspecial contaEspecialEduardo = new contaEspecial(2000, cliente3, 3999.2, 6849);

        //exibir as contas

        System.out.println(" ");
        System.out.println("Conta Especial YURI");
        contaEspecialYuri.exibirSaldo();
        contaEspecialYuri.depositar(100);
        contaEspecialYuri.sacar(333);
        contaEspecialYuri.aplicarJuros(1.5);
        contaEspecialYuri.exibirSaldo();
        System.out.println(" ");

        System.out.println(" ");
        System.out.println("Conta Especial FELIPE");
        contaEspecialFelipe.exibirSaldo();
        contaEspecialFelipe.depositar(400);
        contaEspecialFelipe.sacar(500);
        contaEspecialFelipe.aplicarJuros(1.5);
        contaEspecialFelipe.exibirSaldo();
        System.out.println(" ");

        System.out.println(" ");
        System.out.println("Conta Especial EDUARDO");
        contaEspecialEduardo.exibirSaldo();
        contaEspecialEduardo.depositar(900);
        contaEspecialEduardo.sacar(100);
        contaEspecialEduardo.aplicarJuros(1.5);
        contaEspecialEduardo.exibirSaldo();
    }


    }
