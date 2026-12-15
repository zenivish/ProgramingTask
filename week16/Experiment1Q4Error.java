package week16;

public class Experiment1Q4Error {
    static int factorialRecursive(int n) {
        if (n == 0) {
            return (1);
        } else {
            return (n * factorialRecursive(n + 1));
        }
    }

    public static void main(String[] args) {
        System.out.println(factorialRecursive(5));
    }
}
