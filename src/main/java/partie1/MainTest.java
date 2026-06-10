// generer completement par IA !

// package partie1;

// public class MainTest {
//     public static void main(String[] args) {
//         System.out.println("=== TEST SINGLETON ===");
//         GameServer s1 = GameServer.getInstance();
//         GameServer s2 = GameServer.getInstance();
//         s1.connect();
//         s2.connect();
//         System.out.println("Players s1: " + s1.getConnectedPlayers());
//         System.out.println("Meme instance ? " + (s1 == s2));

//         System.out.println("\n=== TEST BUILDER ===");
//         Personnage p = new Personnage.Builder("Conan", "Guerrier")
//             .pv(150)
//             .arme("Hache")
//             .build();
//         System.out.println(p.toString());

//         System.out.println("\n=== TEST FACTORY ===");
//         Forgeron f1 = new ForgeronEpee();
//         Forgeron f2 = new ForgeronArc();
//         System.out.println(f1.presenterArme());
//         System.out.println(f2.presenterArme());

//         System.out.println("\n=== TEST DECORATOR ===");
//         Potion pot = new AvecMana(new AvecAntidote(new PotionDeBase()));
//         System.out.println("PV: " + pot.getPV());
//         System.out.println("Effets: " + pot.getEffets());

//         System.out.println("\n=== TEST BRIDGE ===");
//         Notification n1 = new NotificationUrgente(new CanalEmail());
//         Notification n2 = new NotificationNormale(new CanalSMS());
//         n1.notifier("admin@test.com", "Serveur en panne");
//         n2.notifier("0612345678", "Salut ca va");
//     }
// }

package partie1;

import partie2.*;
import java.util.Arrays;
import java.util.List;

public class MainTest {
    public static void main(String[] args) {
        System.out.println("=== PARTIE 1 : PATTERNS ===");
        GameServer s1 = GameServer.getInstance();
        GameServer s2 = GameServer.getInstance();
        s1.connect();
        s2.connect();
        System.out.println("Meme instance ? " + (s1 == s2));

        Personnage p = new Personnage.Builder("Conan", "Guerrier").pv(150).arme("Hache").build();
        System.out.println(p.toString());

        Forgeron f1 = new ForgeronEpee();
        System.out.println(f1.presenterArme());

        Potion pot = new AvecMana(new AvecAntidote(new PotionDeBase()));
        System.out.println("Effets Potion: " + pot.getEffets());

        System.out.println("\n=== PARTIE 2 : GENERICS, LAMBDAS & STREAMS ===");
        
        // 1. Test Paire
        Paire<String, Integer> paire = new Paire<>("Ynov", 2026);
        System.out.println("Base : " + paire);
        System.out.println("Swap : " + paire.swap());

        // 2. Test OutilsGeneriques
        List<Integer> listInt = Arrays.asList(10, 45, 22, 89, 3);
        System.out.println("Max : " + OutilsGeneriques.max(listInt));
        System.out.println("Concat : " + OutilsGeneriques.concat(Arrays.asList("Java", "C++", "Python"), " / "));

        // 3. Test Lambdas
        System.out.println("Lambda Maj : " + LambdaFactory.majusculeEtPrefixe().appliquer("hello"));
        System.out.println("Lambda Fact(5) : " + LambdaFactory.factorielle().appliquer(5));
        System.out.println("Lambda Fibo(6) : " + LambdaFactory.fibonacci().apply(6));

        // 4. Test Boutique / Streams
        List<Produit> stock = Arrays.asList(
            new Produit("1", "Clavier", 80.0, "Tech", 10),
            new Produit("2", "Souris", 40.0, "Tech", 0), // Rupture
            new Produit("3", "Bureau", 250.0, "Meuble", 2),
            new Produit("4", "Chaise", 120.0, "Meuble", 15)
        );
        BoutiqueService boutique = new BoutiqueService(stock);
        System.out.println("Dispos (tri croissant) : " + boutique.getProduitsDisponibles().size() + " produits");
        System.out.println("Prix moyen Meuble : " + boutique.getPrixMoyen("Meuble") + "€");
        System.out.println("Alertes rupture (seuil 5) : " + boutique.getAlertesRupture(5));
        System.out.println("Total valeur stock : " + boutique.getValeurTotaleStock() + "€");
    }
}
