
public class Test {
    public static void main(String[] args) {
        Devlopeur devlopeurs[]=new Devlopeur[2];
        Manager managers[]=new Manager[2];

        devlopeurs[0]=new Devlopeur("karim","Ahmed","karim@gmail.com","060000000",10000,"PHP");
        devlopeurs[1]=new Devlopeur("mounir","basma","basma@gmail.com","050600000",9000,"java");

        managers[0]=new Manager("hatim","mohamed","mohamed@gmail.com","050000000",5000,"mat");
        managers[1]=new Manager("alaoui","siham","siham@gmail.com","070000000",7000,"informatique");


        for(Devlopeur d: devlopeurs){
            System.out.println(d);
        }
        for(Manager m: managers){
            System.out.println(m);
        }


        



    }
}