package medicare;
import java.util.concurrent.atomic.AtomicInteger;
public class IdGenerator {
 private static final AtomicInteger NEXT=new AtomicInteger(1001);
 private IdGenerator(){} public static String next(String prefix){return prefix+NEXT.getAndIncrement();}
}
