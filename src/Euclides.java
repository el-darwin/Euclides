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
        System.out.println("Resultado en MAIN, RAMA-A y RAMA-B: " + mcd(48, 18));
    }
}