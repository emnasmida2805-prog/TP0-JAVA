import java.util.Scanner;

/**
 *
 * @author emnasmida
 */
public class Main {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Produit p1 = new Produit(1, "Gourde", 10.4f, 200);
        Produit p2 = new Produit(2, "Trousse", 15f, 50);
        Panier pa1 = new Panier();
        Magasin m1 = new Magasin();
        Client c1 = new Client(1, "Dupont", "dupont@gmail.com");

        m1.ajouterProduit(p1);
        m1.ajouterProduit(p2);

        int choix = 0;
        while (choix != 5) {
            System.out.println("--- Menu Magasin ---");
            System.out.println("1. Afficher les produits disponibles");
            System.out.println("2. Ajouter un produit au panier");
            System.out.println("3. Afficher le panier");
            System.out.println("4. Passer la commande");
            System.out.println("5. Quitter");
            System.out.println("Votre Choix : ");
            choix = sc.nextInt();
            sc.nextLine();

            if (choix == 1) {
                m1.afficherProduitsDisponibles();

            } else if (choix == 2) {
                System.out.print("Nom du produit : ");
                String nom = sc.next();
                Produit p = m1.trouverProduitParNom(nom);
                if (p != null) {
                    pa1.ajouterProduit(p);
                    System.out.println("Produit ajouté au panier");
                } else {
                    System.out.println("Produit introuvable");
                }

            } else if (choix == 3) {
                pa1.afficherPanier();

            } else if (choix == 4) {
                Commande cmd = new Commande(1, c1, pa1.calculterTotal());
                for (Produit prod : pa1.GetProduits()) {
                    cmd.ajouterProduit(prod);
                }
                cmd.afficherDetailsCommande();
            }
        }

        System.out.println("Au revoir !");
        sc.close();
    }
}