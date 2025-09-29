import java.util.Scanner;
public class example{
	public static void main(String[] args)
	{
	        Scanner sc = new Scanner(System.in);
                int a = sc.nextInt();
                System.out.println(a+"");
	        int b = sc.nextInt();
		System.out.println(b+"");
		System.out.println((a>b) && (b<=a));
		System.out.println((a==b)||(a!=b));
		System.out.println((a>=b));
	}
}