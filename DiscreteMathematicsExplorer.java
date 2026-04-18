import java.util.*;

public class DiscreteMathematicsExplorer {

    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        while (true) {
            System.out.println("\n=== DISCRETE MATHEMATICS CONCEPTS EXPLORER ===");
            System.out.println("1. Proposition Evaluator");
            System.out.println("2. Logical Equivalence Checker");
            System.out.println("3. Proof Technique Demo");
            System.out.println("4. Relations Analyzer");
            System.out.println("5. Functions Validator");
            System.out.println("6. Exit");
            System.out.print("Select an option: ");

            int choice = sc.nextInt();

            switch (choice) {
                case 1: propositionEvaluator(); break;
                case 2: equivalenceChecker(); break;
                case 3: proofDemo(); break;
                case 4: relationAnalyzer(); break;
                case 5: functionValidator(); break;
                case 6: 
                    System.out.println("Program terminated.");
                    return;
                default:
                    System.out.println("Invalid input.");
            }
        }
    }

    // 1. Proposition Evaluator
    static void propositionEvaluator() {
        System.out.print("\nEnter truth value of P (true/false): ");
        boolean p = sc.nextBoolean();

        System.out.print("Enter truth value of Q (true/false): ");
        boolean q = sc.nextBoolean();

        System.out.println("\nResults:");
        System.out.println("P AND Q: " + (p && q));
        System.out.println("P OR Q: " + (p || q));
        System.out.println("NOT P: " + (!p));
        System.out.println("P -> Q (Implication): " + (!p || q));
    }

    // 2. Logical Equivalence Checker
    static void equivalenceChecker() {
        System.out.print("\nEnter truth value of P (true/false): ");
        boolean p = sc.nextBoolean();

        System.out.print("Enter truth value of Q (true/false): ");
        boolean q = sc.nextBoolean();

        boolean original = !(p && q);
        boolean demorgan = (!p || !q);

        System.out.println("\nChecking De Morgan's Law:");
        System.out.println("¬(P ∧ Q): " + original);
        System.out.println("¬P ∨ ¬Q: " + demorgan);

        if (original == demorgan) {
            System.out.println("Result: Expressions are logically equivalent.");
        } else {
            System.out.println("Result: Expressions are NOT equivalent.");
        }
    }

    // 3. Proof Technique Demo
    static void proofDemo() {
        System.out.print("\nEnter an integer: ");
        int n = sc.nextInt();

        boolean original = (n % 2 == 0);
        boolean contrapositive = !(n % 2 != 0);

        System.out.println("\nStatement: If n is even, then n^2 is even.");
        System.out.println("n is even: " + original);
        System.out.println("Contrapositive check: " + contrapositive);

        if (original == contrapositive) {
            System.out.println("Conclusion: Statement holds using contrapositive reasoning.");
        } else {
            System.out.println("Conclusion: Statement does not hold.");
        }
    }

    // 4. Relations Analyzer
    static void relationAnalyzer() {
        System.out.print("\nEnter number of elements in set: ");
        int n = sc.nextInt();

        int[][] matrix = new int[n][n];

        System.out.println("Enter adjacency matrix (0 or 1):");
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                matrix[i][j] = sc.nextInt();
            }
        }

        boolean reflexive = true;
        boolean symmetric = true;

        for (int i = 0; i < n; i++) {
            if (matrix[i][i] != 1) {
                reflexive = false;
            }
        }

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                if (matrix[i][j] != matrix[j][i]) {
                    symmetric = false;
                }
            }
        }

        System.out.println("\nRelation Properties:");
        System.out.println("Reflexive: " + reflexive);
        System.out.println("Symmetric: " + symmetric);
    }

    // 5. Function Validator
    static void functionValidator() {
        System.out.print("\nEnter number of mappings: ");
        int n = sc.nextInt();

        HashMap<Integer, Integer> map = new HashMap<>();
        boolean isFunction = true;

        for (int i = 0; i < n; i++) {
            System.out.print("Enter pair (domain codomain): ");
            int d = sc.nextInt();
            int c = sc.nextInt();

            if (map.containsKey(d) && map.get(d) != c) {
                isFunction = false;
            }

            map.put(d, c);
        }

        System.out.println("\nResult:");
        if (isFunction) {
            System.out.println("The relation is a FUNCTION.");
        } else {
            System.out.println("The relation is NOT a function.");
        }
    }
}
