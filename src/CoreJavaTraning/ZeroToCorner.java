package CoreJavaTraning;

import org.testng.annotations.Test;

@Test
public class ZeroToCorner {
	
	public void ZeroCorner() {
		
		int []  arr = {0,3,6,6,0,9};
		int j = 0; // Tracks position for non-zero

	    for (int i = 0; i < arr.length; i++) {
	        if (arr[i] != 0) {

	            // Swap arr[i] and arr[j]
	            int temp = arr[i];
	            arr[i] = arr[j];
	            arr[j] = temp;

	            j++;
	        }
	    }
	    
		
		
		
	}

}
