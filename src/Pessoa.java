public class Pessoa {
    public String nome;
    public double salarioBruto;
    public double taxa;


    public double salarioLiquido(){
        return salarioBruto - taxa;
    }

    public void novoSalario(double porcentagem){
           salarioBruto += salarioBruto * porcentagem / 100;
    }

    public String toString(){
        return nome + ",$" + salarioLiquido();
    }
}
