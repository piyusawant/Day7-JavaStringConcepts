import java.util.Scanner;

public class StringBuilderMethods
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the Sentence: ");
        String input = sc.nextLine();

        StringBuilder sb = new StringBuilder(input);

        // append() method
        sb.append(" Java ");
        System.out.println("After append(): " + sb);

        //insert() method
        sb.insert(0, "Welcome ");
        System.out.println("After Insert(): " + sb);

        //delete() method
        if(sb.length() >= 8)
        {
            sb.delete(0,8);
        }
        System.out.println("After Delete(): " + sb);

        //reverse() method
        sb.reverse();
        System.out.println("After Reverse(): " + sb);

        //Capacity() method
        System.out.println("Capacity is: " + sb.capacity());

    }
}
