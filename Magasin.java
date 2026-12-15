
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author emnasmida
 */
public class Magasin {
    private List<Produit> produit; 
    
    public Magasin(){
    this.produit = new ArrayList<>();
}
    
    public void ajouterProduit(Produit produit){
        this.produit.add(produit); 
    }
    
    public void afficherProduitsDisponibles(){
         System.out.println("Les produits du magasin disponibles sont : ");
         for (Produit p : this.produit) {
             p.afficherDetails();
    }
     }
    
    public Produit trouverProduitParNom(String nom){
        for (Produit p : produit) {
            if (p.GetNom().equals(nom)) {
            return p;
        }
    }
        return null;

    }
    
    
}
