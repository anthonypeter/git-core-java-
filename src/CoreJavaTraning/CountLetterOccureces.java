package CoreJavaTraning;

import org.testng.annotations.Test;

@Test
public class CountLetterOccureces {
	
	public void CountOccurence() {
		
		 String str = "Anthonynnyyddooaa";
	        boolean[] visited = new boolean[str.length()];

	        for (int i = 0; i < str.length(); i++) {

	            if (visited[i]) {
	                continue;   // Skip already counted characters
	            }

	            char ch = str.charAt(i);
	            int count = 1;  // Start with 1 (current character)

	            for (int j = i + 1; j < str.length(); j++) {

	                if (str.charAt(j) == ch) {
	                    visited[j] = true;  // Mark as counted
	                    count++;
	                }
	            }

	            System.out.println(ch + " = " + count);
	        }
	    }
	}