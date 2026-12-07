package edu.monmouth.shape;
//Joe Wheiler s1409757 Dec 7 FA26

import java.io.FileNotFoundException;
import java.io.PrintStream;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

public class Lab2 {

	public static void main(String[] args) {
		// verify 1 cmd line arg is present	
		final int REQUIREDARGS=1, BADARGS=1, BADREDIRECT=2;
		if(args.length != REQUIREDARGS) {
			System.err.println("Invalid number of args (must be 1: specify output filename)");
			System.exit(BADARGS);
		}
		
		// redirect stdout & stderr to smd line arg
		try {
			PrintStream redirectStream = new PrintStream(args[0]);
			System.setOut(redirectStream);
			System.setErr(redirectStream);
		} catch(FileNotFoundException ioe) {
			System.err.println("Cannot redirect stderr and stdout " + ioe.getMessage());
			ioe.printStackTrace();
			System.exit(BADREDIRECT);
		}
		
		//create circles and rectangles
		Circle c1 = new Circle("c1", 100);
		Circle c2 = new Circle("c2", 2);
		Circle c3 = new Circle("c3", 30);
		Circle c4 = new Circle("c4", 408);
		Circle c5 = new Circle("c5", 5);
		Circle c6 = new Circle("c3", 5);
		Circle c7 = new Circle("c4", 8);
		Rectangle r1 = new Rectangle("r1", 10, 12);
		Rectangle r3 = new Rectangle("r3", 3, 3);
		Rectangle r4 = new Rectangle("r4", 4, 32);
		Rectangle r5 = new Rectangle("r5", 5, 1); 
		Rectangle r0 = new Rectangle("r0", 10, 12);
		Rectangle r2 = new Rectangle("r2", 2, 20);
		
		// create List that houses Circle objects
		List<Circle> circles = new ArrayList<>();
		
		// insert Circle objects into List
		circles.add(c1); circles.add(c2); circles.add(c3); circles.add(c4); circles.add(c5); circles.add(c6); circles.add(c7); 
		
		// iterate thru List 3 ways
		System.out.println("Circles w/ enhanced for loop: ");
		for (Circle circle : circles) {
			System.out.println(circle.toString());
		}
		
		System.out.println("\nCircles w/ iterator while loop: ");
		Iterator<Circle> it = circles.listIterator();
		while (it.hasNext()) {
		 System.out.println(it.next().toString());
		}
		
		System.out.println("\nCircles w/ size(), get() and for loop: ");
		for (int i = 0; i < circles.size(); i++) {
			System.out.println(circles.get(i).toString());
		}
		
		// sort List
		Collections.sort(circles);
		
		// iterate thru List verifying Circle objects are in ascending order
		System.out.println("\nCircles after being sorted: ");
		for (Circle circle : circles) {
			System.out.println(circle.toString());
		}

		// create List that houses Rectangle objects
		List<Rectangle> rectangles = new ArrayList<>();
		
		// insert Rectangle objects into List
		rectangles.add(r1); rectangles.add(r3); rectangles.add(r4); rectangles.add(r5); rectangles.add(r0); rectangles.add(r2);
		
		// iterate thru List 3 ways
		System.out.println("\nRectangles w/ enhanced for loop: ");
		for (Rectangle rectangle : rectangles) {
			System.out.println(rectangle.toString());
		}
		
		System.out.println("\nRectangles w/ iterator while loop: ");
		Iterator<Rectangle> it2 = rectangles.listIterator();
		while (it2.hasNext()) {
		 System.out.println(it2.next().toString());
		}
		
		System.out.println("\nRectangles w/ size(), get() and for loop: ");
		for (int i = 0; i < rectangles.size(); i++) {
			System.out.println(rectangles.get(i).toString());
		}
		// sort List
		Collections.sort(rectangles);
		
		// iterate thru List verifying Rectangle objects are in ascending order
		System.out.println("\nRectangles after being sorted: ");
		for (Rectangle rectangle : rectangles) {
			System.out.println(rectangle.toString());
		}
				
		Circle findThisCircle = new Circle("cx", 98);
		Rectangle findThisRectangle = new Rectangle("r4", 4, 4);
		//Rectangle findThisRectangle = new Rectangle("r3", 3, 3); //to make sure it finds present object
		
		// using binary search algo, search their respective Lists
		// print out if they are found
		System.out.println("\nBinary search results: ");
		if (Collections.binarySearch(circles, findThisCircle) >= 0) System.out.println("findThisCircle found!");
		else System.out.println("findThisCircle not found!");
		
		if (Collections.binarySearch(rectangles, findThisRectangle) >= 0) System.out.println("findThisRectangle found!");
		else System.out.println("findThisRectangle not found!");
		
	}

}