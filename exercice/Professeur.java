public class Professeur extends Personne{
    private String specialit;

    public Professeur(String nom , String prenom ,double salair , String specialit){
        super(nom,prenom,salair);
        this.specialit=specialit;
    }
    public String toString(){
        return super.toString()+" ma specialite est :"+this.specialit ;
    }
}