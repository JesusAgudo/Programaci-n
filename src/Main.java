import java.util.Scanner;
public class Main {
    public static void main(String[] args) {

        //Creo las variables
        Scanner teclado = new Scanner(System.in);
        int num1;
        int num2;

        //Leo las variables
        System.out.println("Introduce el primer número");
        num1 = teclado.nextInt();
        System.out.println("Introduce el segundo número");
        num2= teclado.nextInt();

        //Creo dos if's seguidos para separar si son iguales o cual es mayor que cual
        if(num1==num2){
            System.out.println("Los números son iguales");
        }
        else if(num1<num2){
            System.out.println(num1+" es menor que "+num2);
        }else{
            System.out.printf(num2+" es menor que "+num1);
        }
    }
}