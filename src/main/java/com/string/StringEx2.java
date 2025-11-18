package com.string;

public class StringEx2 {

	public static void main(String[] args) {
		// StringEx2.wordsCount();
		//StringEx2.characterCount();
		//StringEx2.methods();
		boolean b = true;
		if(b == true) {
			//System.out.println("TRUE");
		}else {
			//System.out.println("FALSE");
		}
		System.out.println(b ?"TRUE":"FLASE");
		//TERMIANRY OPERATION
		//<Condition> ? Outcome if condition true : outcome if conditon false
		
		
		
		

	}

	public static void wordsCount() {

		String s = "I LOVE MY COUNTRY";
		System.out.println("Words Count " + s.split(" ").length);
	}

	public static void characterCount() {
		String s = "I LOVE MY COUNTRY"; // indexr of I = 0 index of O=3 O = 11
		String distinct = "";
		for (int i = 0; i < s.length(); i++) { // Case 1 = i=0 [I] Case 2 i=1 [Space]
			char c = s.charAt(i);

			if (distinct.indexOf(c) == -1) {
				distinct = distinct + c;
				int count = 0;
				for (int j = 0; j < s.length(); j++) {
					char d = s.charAt(j);
					if (s.charAt(j) == c) {
						count += 1;
					}
				}
				System.out.println(c + " = " + count);
			}

		}

	}
	// Reverse Each word and Print the sentence = I EVOL YM YRT
	// Remove the Duplicates and Print the Sentence
	// Count of Vowels in the given String Vowels Count  = 5
	// Prnt the Duplicated Elements 
	public static void methods() {
		String s ="DEVA";
//		System.out.println(s.charAt(0));
//		System.out.println(s.concat(" RAJU").concat(" RAJOLLA"));
//		System.out.println(s.contains("I"));
//		System.out.println(s.contentEquals("DEVA"));
//		System.out.println(s.endsWith("EA"));
		System.out.println(s.equalsIgnoreCase("deva"));
		System.out.println(s.equals("deva"));
		System.out.println(s.indexOf('E'));
		System.out.println(s.indexOf("VA"));
		System.out.println(s.indexOf(65)); // converts 65 into ASCII values of Character i.e,  A
		
		// ASCII VALUES
		// A =65 B=66 C =67
		// a =97 b =98   100 =d  ! @ # $
		int a = 'A';
		char b = '1';
		System.out.println("ASCII VALUES OF 1 = "+a);
		char c = 25;
		s = "ESWAR";
		System.out.println(s);
		
		
		
	}
	
	
	

}
