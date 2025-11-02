import java.util.Scanner;

public class ConsonantCount {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Input from user
        System.out.print("Enter a string: ");
        String str = sc.nextLine();

        int count = 0;
        String vowels = "aeiouAEIOU";

        // Loop through each character
        for (int i = 0; i < str.length(); i++) {
            char ch = str.charAt(i);

            // Check if character is a letter and not a vowel
            if (Character.isLetter(ch) && vowels.indexOf(ch) == -1) {
                count++;
            }
        }

        System.out.println("Number of consonants in \"" + str + "\" is: " + count);

        sc.close();
    }
}

