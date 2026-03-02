import java.util.Scanner;

public class Invercer {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Taper le nombre de element :");
        int nbr = input.nextInt();
        int arr[] = new int[nbr];
        for (int i = 0; i < nbr; i++) {
            System.out.println("ajouter E "+(1+i));
            int ele =input.nextInt();
            arr[i]=ele;
        }
        for (int i=nbr; i> 0; i--) {
            System.out.print(arr[i-1] + " ");
        }
    }
}