import java.util.Scanner;

public class StringBufferExp
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter Your Name: ");
        String name = sc.nextLine();

        StringBuffer sb = new StringBuffer("Welcome ");

        sb.append(name);

        System.out.println( sb );
    }
}
