package medicare;
public class ConsolePrinter {
 private ConsolePrinter(){} public static void title(String s){System.out.println("\n========== "+s+" ==========");} public static void line(String s){System.out.println(s);} public static void success(String s){System.out.println("[SUCCESS] "+s);} public static void error(String s){System.out.println("[ERROR] "+s);}
}
