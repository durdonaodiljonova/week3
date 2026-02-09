import java.util.Scanner;
import java.util.Arrays;

public class problem5 {
    public static String sort(String s) {
        char[] chars = s.toCharArray();
        Arrays.sort(chars);
        return new String(chars);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a string: ");
        String text = sc.nextLine();

        String result = sort(text);
        System.out.print("Sorted string: " + result);
    }
}
