public class Calculadora {
    public int divide(int a, int b) {
        return a / b; // Problema grave: falta tratamento de divisão por zero!
    }
    public int divide(int a, int b) {
        if (b == 0) {
            throw new ArithmeticException("Divisor não pode ser zero");  # Fail fast
        }
        return a / b;
    }
}