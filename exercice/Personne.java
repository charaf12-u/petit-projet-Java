public class Personne {
    protected int id;
    protected String nom ,prenom;
    public static int count=0;

    public Personne( String nom , String prenom){
        this.id=++count;
        this.nom=nom;
        this.prenom=prenom;
    }
    public String toString(){
        return " je suis "+this.nom.toUpperCase()+" "+this.prenom+"";
    }
}
