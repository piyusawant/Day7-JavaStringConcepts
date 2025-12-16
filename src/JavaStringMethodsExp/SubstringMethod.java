package JavaStringMethodsExp;

public class SubstringMethod
{
    public static void main(String[] args)
    {
        String email = "admin@123gmail.com";
        String username = email.substring(0, email.indexOf("@"));
        System.out.println("Username: " + username);
    }
}
