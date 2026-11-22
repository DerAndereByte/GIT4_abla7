import java.util.*;

public class StapelVerteiler {
    
    public static void main(String[] args) {
        Stack<Integer> stapel1 = new Stack<>();
        Stack<Integer> stapel2 = new Stack<>();
        Stack<Integer> stapel3 = new Stack<>();

        int[] zahlen = {3, 18, 27, 44, 51, 62, 79, 80, 93, 10, 0};
        for(int zahl : zahlen) {
            stapel1.push(zahl);
        }

        StapelVerteiler verteiler = new StapelVerteiler();
        verteiler.verteileZahlen(stapel1, stapel2, stapel3);

        System.out.println("Gerade Zahlen: " + stapel2);
        System.out.println("Ungerade Zahlen: " + stapel3);
    }
    
    public void verteileZahlen(Stack<Integer> stapel1, Stack<Integer> stapel2, Stack<Integer> stapel3) {
        if(!stapel1.isEmpty()) {
            if(stapel1.getLast() % 2 == 0 || stapel1.getLast() == 0) {
                stapel2.push(stapel1.getLast());
                stapel1.pop();
                verteileZahlen(stapel1, stapel2, stapel3);
            }
            else {
                stapel3.push(stapel1.getLast());
                stapel1.pop();
                verteileZahlen(stapel1, stapel2, stapel3);
            }
        }
    }
}