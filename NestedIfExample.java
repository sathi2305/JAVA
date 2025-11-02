public class NestedIfExample {
    public static void main(String[] args) {
        int num = 25;

        if (num > 0) {
            if (num % 2 == 0) {
                System.out.println("The number is positive and even.");
            } else {
                System.out.println("The number is positive and odd.");
            }
        } else {
            System.out.println("The number is negative.");
        }
    }
}

