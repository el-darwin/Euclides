public class Euclides {
    static int mcd(int a, int b) {
        while (b != 0) {
            int r = a % b;
            a = b;
            b = r;
        }
        return a;
    }
    public static void main(String[] args) {
        // System.out.println("MCD(48,18) = " + mcd(48, 18));
        // LINEA CAMBIADA POR:
        System.out.println("Resultado en MAIN: " + mcd(48, 18));
    }
}