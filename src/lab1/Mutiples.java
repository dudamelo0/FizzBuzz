package lab1;

public class Mutiples {
    static void main() {

        int multiples = 0;

        for (int i = 1; i <= 1000; i++) {
            boolean isMultiple3 = i % 3 == 0;
            boolean isMultiple5 = i % 5 == 0;

            if (isMultiple3 || isMultiple5) {
                multiples++;
            }

        }
        System.out.println(multiples);
    }

}
