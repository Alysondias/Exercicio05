import java.util.Scanner;
public class Main {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double salarioB, salarioL, imposto;
        
        System.out.println("Digite o valor do salario bruto: ");
        salarioB = sc.nextDouble();
        System.out.println("Digite o valor do imposto: ");
        imposto = sc.nextDouble();
        
        salarioL = salarioB - salarioB*imposto/100;
                
        System.out.printf("O Valor do Salario Liquido é : %.2f", salarioL);
    }
}
