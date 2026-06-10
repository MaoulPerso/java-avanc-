package partie1;

public class Personnage {
 private final String nom; // obligatoire
 private final String classe; // obligatoire (ex: Guerrier, Mage, Voleur)
 private int pv; // défaut : 100
 private int mana; // défaut : 50
 private String arme; // défaut : "Poings"
 private boolean estElite; // défaut : false

    // Constructeur privé — uniquement accessible via le Builder.
    private Personnage(Builder b) {
        this.nom = b.n;
        this.classe = b.cl;
        this.pv = b.p;
        this.mana = b.m;
        this.arme = b.a;
        this.estElite = b.elite;
    }

    // toString() sur Personnage affiche tous les champs.
    @Override
    public String toString() {
        return "Personnage [nom=" + nom + ", classe=" + classe + ", pv=" + pv + ", mana=" + mana + ", arme=" + arme + ", estElite=" + estElite + "]";
    }

    // Chaque setter retourne le Builder (chaining).
    public static class Builder {
        private final String n; 
        private final String cl; 
        private int p = 100; 
        private int m = 50; 
        private String a = "Poings"; 
        private boolean elite = false; 

        public Builder(String nom, String classe) {
            this.n = nom;
            this.cl = classe;
        }

        public Builder pv(int pv) {
            this.p = pv;
            return this;
        }

        public Builder mana(int mana) {
            this.m = mana;
            return this;
        }

        public Builder arme(String arme) {
            this.a = arme;
            return this;
        }

        public Builder estElite(boolean estElite) {
            this.elite = estElite;
            return this;
        }

        // build() vérifie que nom et classe ne sont pas null/vides,
        public Personnage build() {
            if (n == null || n.trim().equals("")) {
                throw new IllegalArgumentException("Erreur nom");
            }
            // sinon lance IllegalArgumentException.
            if (cl == null || cl.trim().equals("")) {
                throw new IllegalArgumentException("Erreur classe");
            }
            return new Personnage(this);
        }
    }
}
