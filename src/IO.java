import java.util.Scanner;

public class IO {
    public static void print(String text){
        System.out.println(text);
    }

    public static String stringInput(){
        Scanner intInputScanner = new Scanner(System.in);
        return(intInputScanner.nextLine());
    }

}
