import java.util.Scanner;

public class Multiplication {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Taper le nombre pour tracer un table de multiplication :");
        int nbr = input.nextInt();
        for (int i = 1; i <=10; i++) {
            int mul =nbr*i;
            System.out.println(nbr+"*"+i+"="+mul);
        }
    }
}