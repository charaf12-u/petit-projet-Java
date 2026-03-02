
import Scanner.util.java;
public class voyelles {

    public static void main(String[] args) {
        Scanner input =new Scanner(System.in);
        System.out.println("taper un chaine :");

        String ch=input.nextLine();

        int a=0;
        if(ch!=""){
            // for(int i=0; i<ch.length; i++){
            //     if(ch.charAt(i)=="a" || ch.charAt(i)=="e" || ch.charAt(i)=="i" ||
            //        ch.charAt(i)=="o" || ch.charAt(i)=="u"){
            //          a=a+1;
            //     }
            // }
            System.out.println("le nbr de voyelles dans la chaine '"+ch+"' c'est :"+a);
            
        }
        else{
            System.out.println("chaine c'est vide");
        }
        
    }
}