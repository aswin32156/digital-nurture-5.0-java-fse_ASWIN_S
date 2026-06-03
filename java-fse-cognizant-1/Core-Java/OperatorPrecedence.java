public class OperatorPrecedence {
    public static void main(String[] args) {
        int result1 = 10 + 5 * 2;
        System.out.println("10 + 5 * 2 = " + result1 + " (multiplication before addition)");

        int result2 = (10 + 5) * 2;
        System.out.println("(10 + 5) * 2 = " + result2 + " (parentheses override precedence)");

        int result3 = 20 - 5 + 3;
        System.out.println("20 - 5 + 3 = " + result3 + " (left-to-right for same precedence)");

        int result4 = 20 / 4 * 2;
        System.out.println("20 / 4 * 2 = " + result4 + " (left-to-right for same precedence)");

        int result5 = 10 + 20 / (2 + 3) * 2;
        System.out.println("10 + 20 / (2 + 3) * 2 = " + result5 + " (parentheses, then division/multiplication)");
    }
}
