import java.util.Locale;
import java.util.Scanner;

public class Main {
    public static void main (String [] args){
        Scanner sc =new Scanner(System.in);
        Pessoa pessoa = new Pessoa();
        Locale.setDefault(Locale.US);
        System.out.println("Digite o seu nome: ");
        pessoa.nome= sc.next();
        System.out.println("Digite o seu salario bruto");
        pessoa.salarioBruto = sc.nextDouble();
        System.out.println("digite o valor da taxa");
        pessoa.taxa = sc.nextDouble();

        System.out.print("Fucionario: " +  pessoa );

        System.out.println("quanto de poncetagem você vai dar?");
       double porcentagem = sc.nextDouble();
        pessoa.novoSalario(porcentagem);

        System.out.print("Fucionario: " +  pessoa );

        sc.close();

    }
}
