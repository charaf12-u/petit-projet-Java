public abstract class Personne{
    protected int id ;
    protected String nom , prenom , mail , telephone ;
    protected double salaire ;
    public static int count=0 ;

    public Personne (int id , String nom , String prenom ,String mail , String telephone , double salaire){
        this.id=++count ;
        this.nom=nom;
        this.prenom=prenom;
        this.mail=mail;
        this.telephone=telephone;
        this.salaire=salaire;
    }
    public abstract double calculSalaire();


}