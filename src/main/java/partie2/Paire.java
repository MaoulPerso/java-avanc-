package partie2;

public class Paire<X, Y> {
    // 1. Attributs + constructeur (1 pt)
    private X f;
    private Y s;
    public Paire(X first, Y second) {
        this.f = first;
        this.s = second;
    }


    // 2. getters getFirst(), getSecond() (1 pt)
    public X getFirst() { 
        return this.f; 
    }

    public Y getSecond() {
        return this.s;
    }

    // 3. swap() — retourne une Paire avec les valeurs inversées (2 pts)
    public Paire<Y, X> swap() {
        Paire<Y, X> p = new Paire<Y, X>(this.s, this.f);
        return p;
    }

    // 4. toString() (1 pt)
    @Override
    public String toString() 
    {
        return "Paire[" + f + ", " + s + "]";
    }
}
