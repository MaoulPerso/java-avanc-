package partie1;

interface Arme {
 String nom();
 int degats();
}

// Implémentation interne de l'Épée
class Epee implements Arme {
    @Override
    public String nom() {
        return "Epee";
    }

    @Override
    public int degats() {
        return 80; 
    }
}

// Implémentation interne de l'Arc
class Arc implements Arme {
    @Override
    public String nom() { 
        return "Arc";
    }

    @Override
    public int degats() {
        return 60;
    }
}

public abstract class Forgeron {
    // Méthode factory à implémenter par les sous-classes.
    public abstract Arme forger();

    // Méthode finale : affiche l'arme forgée. (1 pt)
    public final String presenterArme() {
        Arme arme = this.forger(); 
        return "Arme forgee : " + arme.nom() + " avec " + arme.degats() + " degats.";
    }
}

// Implémente : ForgeronEpee (Epee : 80 dégâts) (2 pts)
class ForgeronEpee extends Forgeron {
    @Override
    public Arme forger() {
        return new Epee();
    }
}

// Implémente : ForgeronArc (Arc : 60 dégâts) (2 pts)
class ForgeronArc extends Forgeron {
    @Override
    public Arme forger() {
        return new Arc();
    }
}