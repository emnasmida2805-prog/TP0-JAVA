
import java.util.ArrayList;
import java.util.List;


/**
 *
 * @author emnasmida
 */
public class Commande {
    private int idCommande; 
    private Client client; 
    private List<Produit> produitsCommande; 
    private float total; 
    
    public Commande(int idC,Client client,float total){
        this.idCommande= idC; 
        this.client = client; 
        this.produitsCommande = new ArrayList<>(); 
        this.total = total;  
    }
    
    public void ajouterProduit(Produit p){
    this.produitsCommande.add(p);
}

    public void afficherDetailsCommande(){
        System.out.println("Le detail de la commande numero : " + this.idCommande);
        this.client.afficherDetails();
        for (Produit p : this.produitsCommande) {
            p.afficherDetails();
        }
        System.out.println("Total : " + this.total + " €");
}
    
    
    
}
