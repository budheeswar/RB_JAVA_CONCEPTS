package com.rb;

import java.util.Scanner;

public class StringOperation {

	public static void main(String[] args) {
		
       // Method calling
		StringOperation obj = new StringOperation();
		Scanner sc=  new Scanner(System.in);
		System.out.println("Enter a Stirng : ");
		String word= sc.nextLine();
//		obj.stringReverse(word);
		//obj.findDuplicates("RAAAJEJSHHH");
		//obj.findDistinct("RAAAJEJSHHH");
		obj.findNonRepeatedChars(word);

		
	}
	public void stringReverse(String word) {
		// word = "RAMU"
		String output ="";
		for(int i=word.length()-1;i>=0;i--) {
			char c =word.charAt(i);
			output += c;
		}
		System.out.println(output);
	}
	public void findDistinct(String word) {
		// word= "RAAAJEJSHHH"
		String s="RAJESH";
		for(int i=0;i<word.length()-1;i++) {
			char c=word.charAt(i);
			if(s.indexOf(c) == -1) {
				s=s+c;
			}
		}
		System.out.println(s);
	}
	public void findNonRepeatedChars(String word) {
		// word= "RAAAJEJSHHH"
		String s="";
		for(int i=0;i<word.length()-1;i++) {
			char c=word.charAt(i);
			if(word.indexOf(c)== word.lastIndexOf(c)) {
				s=s+c;
			}
		}
		System.out.println(s);
	}
	public void findDuplicates(String word) {
		// word= "RAAAJEJSHHH"
		String s="";
		for(int i=0;i<word.length()-1;i++) {
			char c=word.charAt(i);
			if(word.indexOf(c) != word.lastIndexOf(c) && s.indexOf(c) == -1) {
				s=s+c;
			}
		}
		System.out.println(s);
	}

}
