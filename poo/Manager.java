
public class Manager extends Personne {
    private String service;
    public Manager (String nom , String prenom ,String mail , String telephone , double salaire , String service){
        super(nom ,prenom ,mail ,telephone ,salaire);
        this.service=service;
    }
    public String toString(){
        return "le salaire de Managerr "+this.nom.toUpperCase()+this.prenom+" est :"+this.calculSalaire()+"DH, est le service"+this.service ;

    }
    public double calculSalaire(){
        return this.salaire *1.2;
    }
}