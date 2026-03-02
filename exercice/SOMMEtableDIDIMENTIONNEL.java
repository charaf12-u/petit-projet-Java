
import java.util.Scanner;

import Scanner.util.java;
public class SOMMEtableDIDIMENTIONNEL {

    public static void main(String[] args) {
        Scanner input =new Scanner(System.in);
        System.out.println("taper nbr de M :");
        int M=input.nextInt();
        System.out.println("taper nbr de N :");
        int N=input.nextInt();
        int arr[][]=new int[M][N];
        int sum=0;
            for(int i=1; i<=M; i++){
                for(int j=1; i<=N; j++){
                    System.out.println("taper un E :");
                    int ele=input.nextInt();
                    arr[i][j]=ele;
                    sum=sum+arr[i][j];
                }
            }
            System.out.println("la somme = "+sum);
        
    }
}