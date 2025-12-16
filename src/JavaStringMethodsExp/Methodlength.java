package JavaStringMethodsExp;

public class Methodlength
{
    public static void main(String[] args)
    {
        String password = "Admin@123";

        if(password.length() >= 8)
        {
            System.out.println("Passowrd is Valid..");
        }else
        {
            System.out.println("Password is Invalid..");
        }
    }

}
