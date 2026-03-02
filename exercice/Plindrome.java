import Scanner.util.java;
public class Plindrome {

    public static void main(String[] args) {
        Scanner input =new Scanner(System.in);
        System.out.println("taper un chaine :");
        String ch=input.nextLine();
        int pos =ch.length();
        if(ch!=""){
            int a=0;
            for(int i=0; i<ch.length(); i++){
                pos=pos-1;
                if(ch.charAt(i)!=ch.charAt(pos)){
                     a=-1;
                     break;
                }
            } 
            if(a==0){
                System.out.println("plindrom");
            }else if(a==-1){
                System.out.println("Nooo plindrom");
            }
        }
        else{
            System.out.println("chaine c'est vide");
        }
        
    }
}