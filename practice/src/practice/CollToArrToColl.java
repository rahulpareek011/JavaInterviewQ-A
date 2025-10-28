package practice;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class CollToArrToColl {

	// How to convert Array to Collection & Collection to Array
	public static void main(String[] args) {
		// array
		String arr[] = { "java", "python", "c++" };
		// 1. Array to collection

		// a. Array to List
		// Using Arrays.asList()
		List<String> list = Arrays.asList(arr);// returns ArrayList of type string
		// it returns fixed size list, so you can't add or remove element
		// list.add("HTML");//UnsupportedOperationException
		System.out.println("List: " + list);

		// For modifiable list
		List<String> list2 = new ArrayList(Arrays.asList(arr));
		list2.add("HTML");
		System.out.println(list2);

		// b. Array to set
		String arr2[] = {"A","B","A","C"};
		
		Set<String> set = new HashSet<>(Arrays.asList(arr2));
		System.out.println("Set: "+set);//Returns unique elements
		
		
		//2. Collection to array
		
		//a. List to Array
		List<String> l1 = new ArrayList<>(List.of("java","python","cpp"));
		String arr3[] = l1.toArray(new String[0]);//add comment for using this -> new String[0]
		System.out.println(Arrays.toString(arr3));
		
		//b.Set to Array
		Set<Integer> s1 = new HashSet<>(Set.of(10,20,30,40,50));
		System.out.println(s1);
		
		//convert to array
		Integer[] arr4 = s1.toArray(new Integer[0]);
		System.out.println(Arrays.toString(arr4));
		

	}

};