import java.util.Scanner;

public class StringManipulation {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Input kalimat
        System.out.print("Enter a sentence: ");
        String sentence = input.nextLine();

        // Total karakter (tanpa spasi)
        int totalCharacters = sentence.replace(" ", "").length();

        // Total kata
        int totalWords = sentence.trim().split("\\s+").length;

        // Uppercase dan lowercase
        String upper = sentence.toUpperCase();
        String lower = sentence.toLowerCase();

        // Reverse sentence
        String reverse = "";
        for (int i = sentence.length() - 1; i >= 0; i--) {
            reverse += sentence.charAt(i);
        }

        // Hitung vokal dan konsonan
        int vowels = 0;
        int consonants = 0;

        for (int i = 0; i < sentence.length(); i++) {
            char ch = Character.toLowerCase(sentence.charAt(i));

            if (Character.isLetter(ch)) {
                if (ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u') {
                    vowels++;
                } else {
                    consonants++;
                }
            }
        }

        // Cek palindrome
        String clean = sentence.replaceAll("\\s+", "").toLowerCase();
        String reversedClean = "";

        for (int i = clean.length() - 1; i >= 0; i--) {
            reversedClean += clean.charAt(i);
        }

        String palindrome;
        if (clean.equals(reversedClean)) {
            palindrome = "Yes";
        } else {
            palindrome = "No";
        }

        // Output
        System.out.println("\nTotal Characters: " + totalCharacters);
        System.out.println("Total Words: " + totalWords);
        System.out.println("Uppercase: " + upper);
        System.out.println("Lowercase: " + lower);
        System.out.println("Reverse: " + reverse);
        System.out.println("Vowels: " + vowels);
        System.out.println("Consonants: " + consonants);
        System.out.println("Palindrome: " + palindrome);

        input.close();
    }
}