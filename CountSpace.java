// Question : find the Length and Spaces used in the Sentence.

import java.util.Scanner;

public class CountSpace {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Sentence is  : ");
        String Sentence = sc.nextLine();

        // Count Length of character  (Including space)
        System.out.println("Length is : " + Sentence.length());

        // Count of Space 
        long Spacecount = Sentence.chars().filter(ch -> ch == ' ').count();
        System.out.println("Total Space in Sentence : " + Spacecount);


        // Character count (excluding space)
        long charCount = Sentence.chars().filter(ch -> ch != ' ').count();
        System.out.println("Character  (Excluding space) : " + charCount);


    }
}



