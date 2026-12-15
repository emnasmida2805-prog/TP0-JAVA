
/**
 *
 * @author emnasmida
 */
public class Produit {
    private int id; 
    private String nom; 
    private float prix;
    private int quantite; 
    
    public Produit(int id, String nom, float prix, int quantite){
        this.id = id ; 
        this.nom = nom; 
        this.prix = prix; 
        this.quantite = quantite; 
    }
    
    public int GetId(){
        return id; 
    }
    public String GetNom(){
        return nom; 
    }
    public float GetPrix(){
        return prix; 
    }
    public int GetQuantite(){
        return quantite; 
    }
    
    public void SetId(int id){
        this.id = id; 
    }
    
    public void SetNom(String nom){
        this.nom = nom; 
    }
    
    public void SetPrix(float prix){
        this.prix = prix; 
    }
    
    public void SetQuantite(int quantite){
        this.quantite = quantite; 
    }
    
    public void afficherDetails(){
        System.out.println("Le produit : " + this.nom + " numero : " + this.id + " coute : "+ this.prix + " La quantité est : " + this.quantite);
    }

   
    
}
