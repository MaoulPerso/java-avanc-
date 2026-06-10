package partie2;
import java.util.List;
import java.util.NoSuchElementException;

public class OutilsGeneriques {

    /** (2 pts) Retourne le max d'une List où T est Comparable.
     * Lève NoSuchElementException si la liste est vide. */
    public static <T extends Comparable<T>> T max(List<T> liste) {
        if (liste == null || liste.isEmpty()) {
            throw new NoSuchElementException();
        }
        T m = liste.get(0);
        for (int i = 1; i < liste.size(); i++) {
            T v = liste.get(i);
            if (v.compareTo(m) > 0) {
                m = v;
            }
        }
        return m;
    }

    /** (1 pt) Concatène les éléments d'une List séparés par sep. */
    public static <T> String concat(List<T> liste, String sep) {
        if (liste == null || liste.isEmpty()) {
            return "";
        }
        String res = "";
        for (int i = 0; i < liste.size(); i++) {
            res += liste.get(i);
            if (i < liste.size() - 1) {
                res += sep;
            }
        }
        return res;
    }
}
