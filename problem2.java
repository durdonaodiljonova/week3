import java.util.Scanner;

public class problem2 {
    public static int count(String str, char a) {
        int c = 0;

        for (int i = 0; i < str.length(); i++) {
            if (str.charAt(i) == a) {
                c++;
            }
        }
        return c;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a string followed by a character: ");
        String word = sc.nextLine();
        char ch = sc.next().charAt(0);

        int result = count(word, ch);
        System.out.println("Count = " + result);

        sc.close();
    }
}
