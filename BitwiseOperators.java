public class BitwiseOperators {
    public static void main(String[] args) {
        int a = 5;  // 0101 in binary
        int b = 3;  // 0011 in binary

        System.out.println("a & b : " + (a & b));   // AND → 0001 = 1
        System.out.println("a | b : " + (a | b));   // OR  → 0111 = 7
        System.out.println("a ^ b : " + (a ^ b));   // XOR → 0110 = 6
        System.out.println("~a : " + (~a));         // NOT → -(a+1) = -6
        System.out.println("a << 1 : " + (a << 1)); // Left Shift → 10
        System.out.println("a >> 1 : " + (a >> 1)); // Right Shift → 2
    }
}

