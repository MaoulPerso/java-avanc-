package partie2;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class BoutiqueService {
    private final List<Produit> produits;

    public BoutiqueService(List<Produit> produits) {
            this.produits = produits;
        }

    /** (2 pts) Produits en stock (stock > 0), triés par prix croissant. */
    public List<Produit> getProduitsDisponibles() {
            return produits.stream()
                    .filter(p -> p.stock() > 0)
                    .sorted((p1, p2) -> Double.compare(p1.prix(), p2.prix()))
                    .collect(Collectors.toList());
        }
    
    /** (2 pts) Prix moyen des produits d'une catégorie donnée.
     * Retourne 0.0 si la catégorie est vide. */
    public double getPrixMoyen(String categorie) {
        return produits.stream()
                .filter(p -> p.categorie().equals(categorie))
                .mapToDouble(p -> p.prix())
                .average()
                .orElse(0.0);
    }

    /** (3 pts) Map : catégorie → liste de noms de produits (triés alpha). */
    public Map<String, List<String>> getNomsParCategorie() {
        return produits.stream()
                .collect(Collectors.groupingBy(
                        p -> p.categorie(),
                        Collectors.mapping(
                                p -> p.nom(),
                                Collectors.filtering(
                                        n -> n != null,
                                        Collectors.toList()
                                )
                        )
                )).entrySet().stream()
                .collect(Collectors.toMap(
                        e -> e.getKey(),
                        e -> e.getValue().stream().sorted().collect(Collectors.toList())
                ));
    }

    /** (3 pts) Produits dont le stock est en dessous du seuil,
     * par catégorie : Map<categorie, nb de produits en rupture>. */
    public Map<String, List<Produit>> getAlertesRupture(int seuil) {
        return produits.stream()
                .filter(p -> p.stock() < seuil)
                .collect(Collectors.groupingBy(p -> p.categorie()));
    }

    /** (2 pts) Optional<Produit> : le produit le plus cher de la boutique.
     * Utilise Stream + max(). */
    public double getValeurTotaleStock() {
        return produits.stream()
                .mapToDouble(p -> p.prix() * p.stock())
                .sum();
    }
}
