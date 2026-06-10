package partie2;
import java.util.function.Function;

public class LambdaFactory {

    /** (2 pts) Retourne une Transformation qui met en majuscules
     * et préfixe avec ">> " */
    public static Transformation<String> majusculeEtPrefixe() {
        return s -> ">> " + s.toUpperCase();
    }

    /** (2 pts) Retourne une Transformation qui calcule n! (factorielle)
    */
    public static Transformation<Integer> factorielle() {
        return n -> {
            int res = 1;
            for (int i = 1; i <= n; i++) {
                res *= i;
            }
            return res;
        };
    }

    /** (3 pts) Retourne une Function qui retourne
     * le n-ième terme de Fibonacci (F(0)=0, F(1)=1). */
    public static Function<Integer, Integer> fibonacci() {
        return n -> {
            if (n <= 0) return 0;
            if (n == 1) return 1;
            
            int a = 0;
            int b = 1;
            for (int i = 2; i <= n; i++) {
                int tmp = a + b;
                a = b;
                b = tmp;
            }
            return b;
        };
    }
}