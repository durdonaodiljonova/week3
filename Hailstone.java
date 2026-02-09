import java.util.Scanner;

public class Hailstone {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter a positive integer: ");
        int n=sc.nextInt();
        int step=0;
        while (n!=1){
            if (n%2==0){
                n=n/2;
            } else{
                n=3*n+1;
            }
            step+=1;
        }
        System.out.print("Total steps: "+ step);
        sc.close();
    }

}
