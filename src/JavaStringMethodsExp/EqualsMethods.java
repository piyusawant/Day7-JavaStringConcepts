package JavaStringMethodsExp;

public class EqualsMethods
{
    public static void main(String [] args)
    {
        String str1 = "Piyu";
        String str2 = "Piyu";

        if (str1.equals(str2)) {
            System.out.println("Strings Matched");
        } else {
            System.out.println("Strings Not Matched");
        }

        String dbUser = "User";
        String inputUser = "user";

        if (dbUser.equalsIgnoreCase(inputUser)) {
            System.out.println("User matched");
        }
    }

}
