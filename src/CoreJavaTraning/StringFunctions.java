package CoreJavaTraning;

public class StringFunctions {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		//String : it is one of the prebuilt class in java
		/* 1.String literal
		2.by creating object of string*/

		String a= " Anthony Peter";//string 

		System.out.println(a.charAt(2));
		System.out.println(a.indexOf("e"));
		System.out.println(a.substring(3, 6));
		System.out.println(a.substring(5));
		System.out.println(a.concat(" Lawrence"));
		System.out.println(a.length());
		System.out.println(a.trim());
		System.out.println(a.toUpperCase());
		System.out.println(a.toLowerCase());
		//split
		String arr[]=a.split("P");
		System.out.println(arr[0]);
		System.out.println(arr[1]);
		System.out.println(a.replace("e", "o"));








		}


		

	}

