package h2;

public class H2_main {
	public static void main(String[] args)
	{int i=64;
	int j=4;
	int k=8;
	int min;
	int max;
	

	if (i < j && i < k) {
        min = i;
    } else if (j < i && j < k) {
        min = j;
    } else {
        min = k;
    }
     
        if (i > j && i > k) {
            max = i;
        } else if (j > i && j > k) {
            max = j;
        } else {
            max = k;
        }
        
            System.out.println("Werte: i=" + i + ", j=" + j + ", k=" + k);
            System.out.println("Minimum: " + min);  // Sollte 4 sein
            System.out.println("Maximum: " + max);  // Sollte 64 sein
        	}
	
        }
    


