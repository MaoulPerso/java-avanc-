package partie1;

public abstract class EtatPersonnage { // (1 pt)
 protected Personnage personnage;
 public abstract String attaquer(String cible);
 public abstract String recevoirPoison();
 public abstract String mourir();
}

// EtatVivant : (2 pts)
// attaquer → "X attaque Y." | recevoirPoison → passe à Empoisonné
// mourir → passe à Mort
class EtatVivant extends EtatPersonnage {
    public EtatVivant(Personnage p) {
        this.personnage = p;
    }

    @Override
    public String attaquer(String c) {
        return this.personnage + " attaque " + c + ".";
    }

    @Override
    public String recevoirPoison() {
        return "passe à Empoisonné";
    }
    @Override
    public String mourir() {
        return "passe à Mort";
    }
}

// EtatEmpoisonné : (2 pts)
// attaquer → "X attaque Y. X perd 10 PV (poison)"
// recevoirPoison → "Déjà empoisonné." | mourir → passe à Mort
class EtatEmpoisonne extends EtatPersonnage 
{
    public EtatEmpoisonne(Personnage p) {
        this.personnage = p;
    }

    @Override
    public String attaquer(String c) {
        return this.personnage + " attaque " + c + ". " + this.personnage + " perd 10 PV (poison)";
    }

    @Override
    public String recevoirPoison() {
        return "Déjà empoisonné.";
    }

    @Override
    public String mourir() {
        return "passe à Mort";
    }
}

// EtatMort : (2 pts)
// toutes les actions → "Action impossible, X est mort."
class EtatMort extends EtatPersonnage {
    public EtatMort(Personnage p) {
        this.personnage = p;
    }

    @Override
    public String attaquer(String c) {
        return "Action impossible, " + this.personnage + " est mort.";
    }

    @Override
    public String recevoirPoison() {
        return "Action impossible, " + this.personnage + " est mort.";
    }

    @Override
    public String mourir() {
        return "Action impossible, " + this.personnage + " est mort.";
    }
}