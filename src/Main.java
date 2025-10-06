import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        //creo variables
        Scanner teclado = new Scanner(System.in);
        int num1=1;
        int num2=3;
        if(num1<num2){
            System.out.println(num1+" es menor que "+num2);
        }else{
            System.out.printf(num2+" es menor que "+num1);
        }
    }
}