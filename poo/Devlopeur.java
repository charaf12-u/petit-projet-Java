
public class Devlopeur extends Personne {
    private String specialite ;
    public Devlopeur (String nom , String prenom , String email , String telephone , double salaire , String specialite){
        super(nom,prenom,email,telephone,salaire);
        this.specialite=specialite;
    }
    public String toString(){
        return "le salaire de duvlopeur "+this.nom.toUpperCase()+this.prenom+" est :"+this.calculSalaire()+"DH, est le specialite"+this.specialite ;
    }


    public double calculSalaire(){
        return this.salaire *1.2;
    }



}