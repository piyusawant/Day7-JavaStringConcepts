package JavaStringMethodsExp;

public class IndexMethods
{
    public static void main(String[] args)
    {
        //indexOf method
        String message = "Welcome to India";

        if (message.indexOf("India") != -1) {
            System.out.println("Keyword found");
        }

        // lastIndeOf Method
        String fileName = "resume.pdf";

        String extension = fileName.substring(fileName.lastIndexOf(".") + 1);
        System.out.println("Extension: " + extension);
    }
}
