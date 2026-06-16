package util;
import java.util.Scanner;
public class InputUtil {
    private static final Scanner sc = new Scanner(System.in);
    public static int leerInt(){
        while(true){
            try{
                return Integer.parseInt(sc.nextLine());
            }catch(Exception e){
                System.out.print("Ingrese un numero valido: ");
            }
        }
    }
    public static String leerTexto(){
        return sc.nextLine();
    }
}
