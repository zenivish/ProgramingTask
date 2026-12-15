package week16;

public class Experiment1 {
    static int factorialRecrusive(int n) {
        if (n == 0) {
            return(1);
        } else {
            return (n * factorialRecrusive(n - 1));
        }
    }

    static int factorilLiterative(int n) {
        int factor = 1;
        for (int i = n; i >= 1; i--) {
            factor = factor * i;
        }
        return factor;
    }

    public static void main(String[] args) {
        System.out.println(factorialRecrusive(2));
        System.out.println(factorilLiterative(5));
    }




}