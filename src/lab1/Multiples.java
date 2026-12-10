package lab1;

public class Multiples {
    static void main() {

        int count = multiples(1000, 3, 5);
        int countOverload = multiples();
        System.out.println(count);
        System.out.println(countOverload);
    }

    static int multiples() {
        int temp = 0;
        for (int i = 1; i < 1000; i++) {
            if (i % 3 == 0 || i % 5 == 0){
                temp++;
            }
        }
        return temp;
    }

    static int multiples(int n, int a, int b) {
        int temp = 0;
        for (int i = 1; i < n; i++) {
            if (i % a == 0 || i % b == 0){
                temp++;
            }
        }
        return temp;
    }
}
