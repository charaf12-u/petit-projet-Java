public class Employer extends Personne{
    protected double salair;

    public Employer(string nom,String prenom , double salair){
        super(nom,prenom);
        this.salair=salair;

    }
    public String toString(){
        return super.toString()+" mon salaire et : "+this.salair+" DH ";
    }
}