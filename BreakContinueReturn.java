public class BreakContinueReturn {
    public static void main(String[] args) {
        for (int i = 1; i <= 10; i++) {

            if (i == 5) {
                System.out.println("Skip number 5 using continue");
                continue;  // skips this iteration
            }

            if (i == 8) {
                System.out.println("Stop loop at 8 using break");
                break;  // exits the loop
            }

            System.out.println("Number: " + i);
        }

        // Example of return
        System.out.println("Program ended using return.");
        return; // exits the main method
    }
}

