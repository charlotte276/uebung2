package h3;

public class h3_main {
    public static void main(String[] args) {
        
        
        int i = 2;
        int j = 5;
        int k = -10;  
        
        // Definition der Ausdrücke
        boolean ausdruck1 = i > j;      
        boolean ausdruck2 = i > 200;    
        boolean ausdruck3 = j > 100;    
        
        
        if (ausdruck1 && !ausdruck2 && !ausdruck3) {
            k = 1;
        } else if (ausdruck1 && ausdruck2 && !ausdruck3) {
            k = 2;
        } else if (ausdruck1 && ausdruck2 && ausdruck3) {
            k = 3;
        } else if (!ausdruck1 && !ausdruck2 && !ausdruck3) {
            k = 4;
        } else {
            // In allen anderen Fällen bleibt k = -10
        }
        
        
        System.out.println("Werte: i=" + i + ", j=" + j);
        System.out.println("Ausdrücke: 1=" + ausdruck1 + ", 2=" + ausdruck2 + ", 3=" + ausdruck3);
        System.out.println("Endwert von k: " + k);
    }
}
