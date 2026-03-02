import java.util.Scanner;

public class Moyenne {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Taper le nombre d'étudiants :");
        int nbr = input.nextInt();
        int sum = 0;
        for (int i = 0; i < nbr; i++) {
            System.out.println("Taper la note de l'étudiant " + (i + 1) + " : ");
            int note = input.nextInt();
            sum = sum + note;
        }
        int moyenne = sum / nbr;
        System.out.println("La moyenne des notes est de " + moyenne);
    }
}