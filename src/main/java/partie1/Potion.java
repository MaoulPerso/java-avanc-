package partie1;

public interface Potion {
 int getPV(); // points de vie restaurés
 String getEffets(); // description des effets
}

// Implémente PotionDeBase : 50 PV, effet "Soin de base". (1 pt)
class PotionDeBase implements Potion {
    @Override
    public int getPV() {
        return 50;
    }

    @Override
    public String getEffets() {
        return "Soin de base";
    }
}

// Implémente PotionDecorator (abstract) : délègue à la Potion wrappée. (1 pt)
abstract class PotionDecorator implements Potion {
    protected Potion potionDeBase;

    public PotionDecorator(Potion potion) {
        this.potionDeBase = potion;
    }

    @Override
    public int getPV() {
        return potionDeBase.getPV();
    }

    @Override
    public String getEffets() {
        return potionDeBase.getEffets();
    }
}

// Implémente AvecAntidote extends PotionDecorator : (2 pts)
// +0 PV, ajoute l'effet "Antidote"
class AvecAntidote extends PotionDecorator {
    public AvecAntidote(Potion potion) {
        super(potion);
    }

    @Override
    public int getPV() {
        return super.getPV() + 0;
    }

    @Override
    public String getEffets() {
        return super.getEffets() + ", Antidote";
    }
}

// Implémente AvecMana extends PotionDecorator : (2 pts)
// +30 PV, ajoute l'effet "Restauration de mana"
class AvecMana extends PotionDecorator {
    public AvecMana(Potion potion) {
        super(potion);
    }

    @Override
    public int getPV() {
        return super.getPV() + 30;
    }

    @Override
    public String getEffets() {
        return super.getEffets() + ", Restauration de mana";
    }
}