
import java.util.ArrayList;
import java.util.List; 
/**
 *
 * @author emnasmida
 */
public class Panier {
     private final List<Produit> produit;  
    
     public Panier(){
         this.produit = new ArrayList<>(); 
     }
    
     public Produit ajouterProduit(Produit produit){
         this.produit.add(produit); 
         return produit;
     }
     
     public List<Produit> GetProduits(){
        return this.produit;
    }
     
     public void supprimerProduit(Produit produit){
         this.produit.remove(produit); 
     } 
     
     public void afficherPanier(){
    if (this.produit.isEmpty()) {
        System.out.println("Le panier est vide");
    } else {
        System.out.println("Les produits du panier sont : ");
        for (Produit p : this.produit) {
            p.afficherDetails();
        }
    }
}
     
     public float calculterTotal(){  
        float total = 0f;
        for (Produit p : produit) {
            total += p.GetPrix() * p.GetQuantite();
        }
        return total;

     }
}
