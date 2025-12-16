package JavaStringMethodsExp;

public class SplitMethod
{
    public static void main(String[] args)
    {
        String data = "Java,Python,C++"; //split

        String[] courses = data.split(",");

        for (String course : courses)
        {
            System.out.println(course);
        }

        String message = "Welcome "; // concat
        String name = "Priyanka";

        String result = message.concat(name);
        System.out.println(result);
    }
}
