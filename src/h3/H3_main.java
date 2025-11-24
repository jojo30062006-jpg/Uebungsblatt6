package h3;

public class H3_main {
	
	public static boolean compareArraysVal (int [] a, int [] b) {
		
		if (a.length != b.length) {
			return false;
			}
		
		int i = 0;
		int zahl = 0;
		int anzahlA = 0;
		int anzahlB = 0;
	
		while (i<a.length) {
			zahl = a[i];
			//System.out.println ("zahl " + zahl);
			
			for (int j=0; j<a.length; j++) {
				if (zahl == a[j]) {
					anzahlA ++;
					}
				}
			//System.out.println ("AnzahlA " + anzahlA);
			
			for (int k=0; k<b.length; k++) {
				if (zahl == b[k]) {
					anzahlB ++;
					}
				}
			//System.out.println ("AnzahlB " + anzahlB);
			
			if (anzahlA != anzahlB) {
				return false;
				}
			
			i++;
			anzahlA = 0;
			anzahlB = 0;
			}
		
		return true;
		}
	
	
	public static void main(String[] args) {
		
		int [] a = {1,2,3,2};
		int [] b = {1,3,3,2};
		
		System.out.println (compareArraysVal (a,b));
	}

}
