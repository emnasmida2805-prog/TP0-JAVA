
/**
 *
 * @author emnasmida
 */
public class Client {
    private int id; 
    private String nom; 
    private String email; 
    
    public Client(int id, String nom, String email){
        this.id = id; 
        this.nom = nom; 
        this.email = email ; 
    }
    
    public int GetId(){
        return id; 
    }
    public String GetNom(){
        return nom; 
    }
    public String GetEmail(){
        return email; 
    }
    
    public void SetId(int id){
        this.id = id; 
    }
    
    public void SetNom(String nom){
        this.nom = nom; 
    }
    
    public void SetEmail(String email){
        this.email = email; 
    }
    
    public void afficherDetails(){
        System.out.println("Le client : " + this.nom + " \n Id : " + this.id + "  \n Mail : "+ this.email);
    }
}
