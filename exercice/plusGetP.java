import java.util.Scanner;

public class plusGetP {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Taper le nombre de element :");
        int nbr = input.nextInt();
        int arr[] = new int[nbr];
        int min=0 ,max=0 ;
        for (int i = 0; i < nbr; i++) {
            System.out.println("ajouter E "+(1+i));
            int ele =input.nextInt();
            arr[i]=ele;
            if(max<=arr[i]){
                max=arr[i];
            }if(min>=arr[i]){
                min=arr[i];
            }
        }
        System.out.println("le min "+min);
        System.out.println("le max "+max);
    }
}