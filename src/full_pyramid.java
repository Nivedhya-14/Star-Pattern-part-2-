import java.util.Scanner;
public class full_pyramid {
    public static void main(String[] args){
        Scanner s=new Scanner(System.in);
        System.out.println("enter the value of n:");
        int n=s.nextInt();
        pattern(n);
    }
    static void pattern(int n)
    {
        for(int i=0;i<n;i++){
            for(int k=0;k<=n-i;k++){
                System.out.print("  ");
            }
            for(int j=0;j<=2*i;j++){
                System.out.print("* ");
            }
            System.out.println();
        }
    }
}
