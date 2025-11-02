public class StringImmutability {
    public static void main(String[] args) {
        String s1 = "Hello";
        String s2 = s1;

        s1 = s1 + " World"; // new object created

        System.out.println("s1: " + s1);
        System.out.println("s2: " + s2);
    }
}

