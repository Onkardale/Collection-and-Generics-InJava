package CollectionChallenges;

import java.util.HashSet;
import java.util.Scanner;
import java.util.Set;

public class UniqueCharacter {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        Set<Character> unique = new HashSet<>();
        System.out.println("Enter your Strings:");
        String string = input.next();

        for (char ch : string.toCharArray()) {
            unique.add(ch);

        }
        System.out.println("Unique characters of your string: " + unique.size());

    }
}
