package medicare;
import java.util.Scanner;
public class InputHelper {
 private final Scanner scanner; public InputHelper(Scanner scanner){this.scanner=scanner;}
 public String read(String prompt){System.out.print(prompt);return scanner.nextLine().trim();}
 public int readInt(String prompt){while(true){try{return Integer.parseInt(read(prompt));}catch(NumberFormatException e){System.out.println("Please enter a whole number.");}}}
 public double readDouble(String prompt){while(true){try{return Double.parseDouble(read(prompt));}catch(NumberFormatException e){System.out.println("Please enter a valid amount.");}}}
}
