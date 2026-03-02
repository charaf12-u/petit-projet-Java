import Scanner.util.java;
public class Nomber{

    public static void main(String[] args) {
        Scanner input =new Scanner(System.in);
        System.out.println("taper un nbr de elements :");

        int nbr=input.nextInt();

        int a=0 ,b=0 ,c=0;
        for(int i=1; i<=nbr; i++){
            System.out.println("taper E "+i);
            int ele =input.nextInt();
            if(ele==0){a=a+1;}
            else if(ele<0){b=b+1;}
            else if(ele>0){c=c+1;}
            else{
                System.out.println("error ");
            }


            
        }
        
        
    }
}