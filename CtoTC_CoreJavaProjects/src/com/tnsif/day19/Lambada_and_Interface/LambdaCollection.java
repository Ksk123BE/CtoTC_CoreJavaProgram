package com.tnsif.day19.Lambada_and_Interface;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

public class LambdaCollection {

	public static void main(String[] args) {
		ArrayList<Integer> list=new ArrayList<>();
		list.add(10);
		list.add(20);
		list.add(60);
		list.add(40);
		
		for (Integer element : list) {
			System.out.println(element);
		}
		System.out.println("Traversing sing Method Ref");
		list.forEach(System.out::println);
		
		System.out.println("Original List"+list);
		
		Collections.sort(list);
		System.out.println("Sorting in Ascending Order" +list);
		
		Collections.reverse(list);
		System.out.println("Sorting in Descending Order" +list);
		
		Comparator<Integer> comp=(n1, n2) ->n2-n1;
		Collections.sort(list,comp);
		Collections.sort(list);
		System.out.println("Sorting in Descending Order using Lambda Exp" +list);
		
		
		ArrayList<Student> studentList =new ArrayList<Student>();
		Student s1 =new Student(16, "Varshini", 21);
		studentList.add(s1);
		s1 =new Student(34, "Lakshanya", 67);
		studentList.add(s1);
		s1 =new Student(22, "Kumaran", 77);
		studentList.add(s1);
		s1 =new Student(54, "Sushmitha", 56);
		studentList.add(s1);
		s1 =new Student(16, "Varshini", 21);
		studentList.add(s1);
		System.out.println(studentList);
		
		System.out.println("------------------");
		
		Comparator<Student> comp1 = (st1, st2) -> (int)(st1.getPer());
		Collections.sort(studentList,comp1);
		System.out.println("Student details in Ascending order of per:"+studentList);
		
		Collections.reverse(studentList);
		System.out.println("-------------------");
		System.out.println("Student details in Descending order of per:"+studentList);
		
		System.out.println("-------------------");
		comp1=(st1, st2)->st1.getName().compareTo(st2.getName());
		Collections.sort(studentList,comp1);
		System.out.println("Student details in Ascending order of Student Name: "+studentList);
	}
}