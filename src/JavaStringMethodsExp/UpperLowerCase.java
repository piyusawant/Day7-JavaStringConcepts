package JavaStringMethodsExp;

public class UpperLowerCase
{
    public static void main(String[] args)
    {
        String country = "india"; //uppcase
        System.out.println(country.toUpperCase());

        String name = "PRIYANKA";  //lowercase
        System.out.println(name.toLowerCase());

        String admin = "  Priyanka  ";  //trim
        System.out.println("Before: '" + admin + "'");
        System.out.println("After: '" + admin.trim() + "'");

        String phone = "9876-543-210"; //replace
        System.out.println("Original String: " + phone);
        System.out.println(phone.replace("-", ""));

    }
}
