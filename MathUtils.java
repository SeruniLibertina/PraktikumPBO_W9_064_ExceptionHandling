public class MathUtils {
    // Returns the factorial of the argument given
    public static int factorial(int n) throws IllegalArgumentException {
        // Instruksi: Throw exception untuk angka negatif 
        if (n < 0) {
            throw new IllegalArgumentException("Factorial is not defined for negative integers.");
        }
        // Instruksi: Throw exception untuk angka > 16 [cite: 109]
        if (n > 16) {
            throw new IllegalArgumentException("Arithmetic Overflow: Number too large.");
        }

        int fac = 1;
        for (int i = n; i > 0; i--)
            fac *= i;
        return fac;
    }
}