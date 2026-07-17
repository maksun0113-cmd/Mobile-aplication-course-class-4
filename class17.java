import java.util.Scanner;
public class class17 {
    public static void main(String[]args){
        Scanner sc = new
        Scanner( System.in);
        System.out.print("Enter firstnumber:");
        int firstnumber = sc.nextInt();
         System.out.print("Enter secondnumber:");
      int secondnumber = sc.nextInt();
        System.out.print("Enter an operator (+, -, *, /): ");
        char operator = sc.next().charAt(0);
 System.out.print(firstnumber + secondnumber);
    }
}