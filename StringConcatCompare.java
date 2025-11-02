public class StringConcatCompare {
    public static void main(String[] args) {
        String s1 = "Hello";
        String s2 = "World";

        // Concatenation
        String result = s1 + " " + s2;
        System.out.println("Concatenated: " + result);

        // Comparison
        System.out.println("Equals: " + s1.equals("Hello"));
        System.out.println("Equals Ignore Case: " + s1.equalsIgnoreCase("hello"));
        System.out.println("CompareTo: " + s1.compareTo(s2)); // lexicographic
    }
}

