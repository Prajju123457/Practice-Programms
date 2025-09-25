
public class FrequencyCount {
public static void main(String[] args) {
	int[] ar = {10,20,30,20,10,10};
	for(int i=0;i<ar.length;i++) {
		boolean hasSeen = false;
		int counter = 0;	
		for(int p = 0;p<i;p++) {//To skip the duplicates
			if(ar[p]==ar[i]) {
				hasSeen = true;
				break;
			}
		}
		if(hasSeen == true)
			continue;//If this condition true it terminates and gets to next iteration of i.
		
		for(int j = 0;j<ar.length;j++) {//For incrementing
			if(ar[j]==ar[i]) {
				counter++;
			}
		}
	System.out.println("Frequency of"+ar[i]+ "appears"+counter+"times");	
	}
}
}