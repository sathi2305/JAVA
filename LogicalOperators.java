public class LogicalOperators {
    public static void main(String[] args) {
        int x = 10, y = 20;

        System.out.println("(x < y) && (y > 15): " + ((x < y) && (y > 15)));
        System.out.println("(x < y) || (y < 15): " + ((x < y) || (y < 15)));
        System.out.println("!(x < y): " + (!(x < y)));
    }
}

