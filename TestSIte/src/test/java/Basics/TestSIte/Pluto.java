package Basics.TestSIte;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Set;

import org.openqa.selenium.Keys;

import com.google.inject.Key;

public class Pluto {
	
	public static int  SumofDigits(int num) {
		
		int sum=0;
		while(num!=0) {
			int temp = num%10;
			sum = sum+temp;
			num = num/10;
		}
		return sum;
		
	}
	
	public static boolean Prime(int no) {
		
		if(no<=1) {
			return false;
		}
		for(int w =2;w<no;w++) {
			if(no%w==0) {
				return false;
			}
			
		}
		return true;
	}
	
	public static void CountCharacters(String name) {
		
		HashMap<Character, Integer> obj = new HashMap<>();
		char[] ch = name.toCharArray();
		for(char c: ch) {
			if(obj.containsKey(c)) {
				obj.put(c, obj.get(c)+1);
			}
			else {
				obj.put(c, 1);
			}
		}
		System.out.println(obj);
		
		//Write a Java Program to find the duplicates of a given String.
		
		Set<Character> keys = obj.keySet();
		for(char c:keys) {
			if(obj.get(c)>1) {
				System.out.println(c+"->"+obj.get(c));
			}
		}
		
	}
	
	public static void main(String[] args) {
	
		//write a Java Program to reverse a String.
		String actual = "Alphabet";
		String reverse ="";
		for(int q =actual.length()-1;q>=0;q--) {
			reverse = reverse+actual.charAt(q);
		}
		System.out.println(reverse);
		
		//Write a Java Program to swap two given Strings
		String s1 = "BA";
		String s2 ="AB";
		String s3=s1;
		s1=s2;
		s2=s3;
		System.out.println(s1);
		System.out.println(s2);
		
		//Write a Java Program to print the Fibonacci Series.
		int a=0,b=1;
		for(int w=0;w<10;w++) {
			System.out.println(a);
			int c=a+b;
			a=b;
			b=c;
		}
		
	//Write a Java Program to print the sum of digits of a given integer.
		System.out.println("Sum of digit = "+SumofDigits(444));
	
	//Write a Java Program to check if a number is Prime or not.
		System.out.println(Prime(4));

	// Write a Java Program to count the number of characters in a given String.
		
	CountCharacters("Balaji");
	
	//Write a Java Program to reverse an array?
			char[] array = {'a','b','c','d','e'};
			for(int e = array.length-1;e>=0;e--) {
				System.out.println(array[e]);
			}
			
	//Write a Java Program to get the count of Capitalized words in a String.
			String Capital = "AlpHabet";
			for(int r=0;r<Capital.length()-1;r++) {
				if(Capital.charAt(r)>='A' && Capital.charAt(r)<='Z' ) {
					System.out.println("Capital Word = "+Capital.charAt(r));
				}
			}
			
	//Write a Java Program to find the longest consecutive occurrence of integers in a given array.
			
	int[] longCons = {1,2,3,4,8,6};	
	int max=0;
	int count=0;
	for(int i=0;i<longCons.length-1;i++) {
		if(longCons[i]+1==longCons[i+1]) {
			count++;
		}
		else {
			count =0;
		}
		max= Math.max(max, count+1);
	}
	System.out.println(max);
	
	//sum of first 10 numbers
	int t=0;
	for(int y=1;y<=10;y++) {
		t=t+y;
	}
	System.out.println("sum of first 10 numbers = " +t);
	
	//Print all elements of an array.
	int[] numbers = { 9, 2, 6, 16, 15 };
	for(int s= 0;s<numbers.length;s++) {
		System.out.println(numbers[s]);
	}
	
	//Find the largest/smallest element in an array.
	int[] larsm = {1,2,3,4,5};
	int ns = larsm[0];
	
	for(int d=0;d<larsm.length;d++) {
		if(larsm[d]<ns) {
			ns=larsm[d];	
		}
	}
	System.out.println("larges/ smallest no = "+ns);
	
	//Count occurrences of a number/character in an array/string.
	int[] occurrences = {2,3,4,3,4,5};
	for(int f = 0;f<occurrences.length;f++) {
		for(int g =f+1;g<occurrences.length;g++) {
			if(occurrences[f]==occurrences[g]) {
				System.out.println(occurrences[f]);
			}
		}
	}
	
	//Function to calculate factorial.
	int j=1;
	for(int h=1;h<=5;h++) {
		j=j*h;
	}
	System.out.println("fact = "+j);
	
	//Function to check if a string is a palindrome.
	String palindrome ="racecar";
	String palin ="";
	for(int k = palindrome.length()-1;k>=0;k--) {
		palin= palin+palindrome.charAt(k);
	}
	System.out.println(palin.equals(palindrome));
	
	//Question - Reverse Words in a Sentence (Java)
	String Input= "I am working as automation tester";
	String put="";
	String[] out = Input.split(" ");
	for(int l=out.length-1;l>=0;l--) {
		put=put+out[l]+" ";
		
	}
	System.out.println(put.trim());
	
	//Question - generate int array in ascending order and descending order
	Integer[] ar = {1,3,2,5,4,6};
	Arrays.sort(ar);
	System.out.println(Arrays.toString(ar));
	Arrays.sort(ar, Collections.reverseOrder());
	System.out.println(Arrays.toString(ar));
	
	
	//take charcter alone from given string
	String data = "1a2b3c4D";
	String tak = data.replaceAll("[^0-9]", "");
	System.out.println(tak);
	
	ArrayList<String> al = new ArrayList<String>();
	al.add("Balaji");
	al.add("Prem");
	al.add("Nidheesh");
	System.out.println(al);
	System.out.println(al.get(2));
	System.out.println(al.contains("Prem"));
	
	HashMap<Character, Integer> hm = new HashMap<>();
	hm.put('B', 2);
	hm.put('E', 3);
	System.out.println(hm);
	System.out.println(hm.get('B'));
	System.out.println(hm.replace('B',4));
	
	//jhsvjsh
	
	
	
	
	}

}
